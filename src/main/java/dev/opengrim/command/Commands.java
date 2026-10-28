package dev.opengrim.command;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;

import dev.opengrim.config.ConfigManager;
import dev.opengrim.config.ConfigProfile;
import dev.opengrim.config.ConfigStore;
import dev.opengrim.gui.GuiManager;
import dev.opengrim.gui.EmoteWheelScreen;
import dev.opengrim.gui.WheelEntry;
import dev.opengrim.keybind.KeybindManager;
import dev.opengrim.module.Module;
import dev.opengrim.module.ModuleManager;
import dev.opengrim.modules.utility.FakePlayer;
import dev.opengrim.settings.GroupSetting;
import dev.opengrim.settings.Setting;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;

/**
 * Port of the recovered client command layer ({@code sixtwo.hZ}, {@code hL},
 * {@code hN}–{@code hV}).
 *
 * <p>Names and parameters were extracted by reflecting on the original
 * command factories under the Wine payload harness:
 * <ul>
 *   <li>{@code /vclip <distance>}</li>
 *   <li>{@code /hclip <distance>}</li>
 *   <li>{@code /ui}</li>
 *   <li>{@code /reset}</li>
 *   <li>{@code /marketui}</li>
 *   <li>{@code /inventory|inv|invsee <player>}</li>
 *   <li>{@code /fakeplayer|fp spawn [name] | remove | setslot <slot> <item> [count] | use <mode> [hand] | status}</li>
 *   <li>{@code /emote|e <id>}</li>
 * </ul>
 *
 * <p>The native command bodies are VM-resident. The implementations below use
 * the natural client action for each recovered name/parameter; the gaps are
 * recorded in PARITY.md Wave 14. {@code /marketui} has no counterpart yet
 * because the port has no market editor surface.
 */
public final class Commands {
	private Commands() {
	}

	public static void init() {
		ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
			dispatcher.register(vclip());
			dispatcher.register(hclip());
			dispatcher.register(configCommand("config"));
			dispatcher.register(configCommand("cfg"));
			dispatcher.register(ClientCommandManager.literal("ui").executes(context -> {
				GuiManager.open();
				return 1;
			}));
			dispatcher.register(ClientCommandManager.literal("reset").executes(context -> {
				resetAll();
				context.getSource().sendFeedback(Text.literal("OpenGrim: reset modules and settings."));
				return 1;
			}));
			dispatcher.register(ClientCommandManager.literal("marketui").executes(context -> {
				Module market = ModuleManager.get().byId("auto_market");
				if (market == null) {
					context.getSource().sendError(Text.literal("OpenGrim: Auto Market is not registered."));
					return 0;
				}
				GuiManager.openFor(market);
				return 1;
			}));
			for (String alias : new String[] {"inventory", "inv", "invsee"}) {
				dispatcher.register(inventory(alias));
			}
			for (String alias : new String[] {"fakeplayer", "fp"}) {
				dispatcher.register(fakeplayer(alias));
			}
			for (String alias : new String[] {"emote", "e"}) {
				dispatcher.register(ClientCommandManager.literal(alias)
						.then(ClientCommandManager.argument("id", StringArgumentType.word())
								.executes(context -> {
									String id = StringArgumentType.getString(context, "id");
									Module module = ModuleManager.get().byId(id);
									if (module == null) {
										for (Module candidate : ModuleManager.get().getModules()) {
											if (candidate.getName().equalsIgnoreCase(id)) {
												module = candidate;
												break;
											}
										}
									}
									if (module == null) {
										context.getSource().sendError(Text.literal("OpenGrim: unknown emote."));
										return 0;
									}
									Module target = module;
									EmoteWheelScreen.openWith(List.of(WheelEntry.actionable(
											target.getId(), target.getName(), target::toggle)));
									return 1;
								})));
			}
		});
	}

	private static LiteralArgumentBuilder<FabricClientCommandSource> vclip() {
		return ClientCommandManager.literal("vclip")
				.then(ClientCommandManager.argument("distance", DoubleArgumentType.doubleArg())
						.executes(context -> {
							ClientPlayerEntity player = context.getSource().getPlayer();
							double distance = DoubleArgumentType.getDouble(context, "distance");
							player.requestTeleport(player.getX(), player.getY() + distance, player.getZ());
							return 1;
						}));
	}

	private static LiteralArgumentBuilder<FabricClientCommandSource> hclip() {
		return ClientCommandManager.literal("hclip")
				.then(ClientCommandManager.argument("distance", DoubleArgumentType.doubleArg())
						.executes(context -> {
							ClientPlayerEntity player = context.getSource().getPlayer();
							double distance = DoubleArgumentType.getDouble(context, "distance");
							double radians = Math.toRadians(player.getYaw());
							double dx = -Math.sin(radians) * distance;
							double dz = Math.cos(radians) * distance;
							player.requestTeleport(player.getX() + dx, player.getY(), player.getZ() + dz);
							return 1;
						}));
	}

	private static LiteralArgumentBuilder<FabricClientCommandSource> inventory(String name) {
		return ClientCommandManager.literal(name)
				.then(ClientCommandManager.argument("player", StringArgumentType.word())
						.executes(Commands::inventory));
	}

	private static LiteralArgumentBuilder<FabricClientCommandSource> fakeplayer(String name) {
		return ClientCommandManager.literal(name)
				.then(ClientCommandManager.literal("spawn")
						.executes(context -> spawnFake(context.getSource(), ""))
						.then(ClientCommandManager.argument("name", StringArgumentType.word())
								.executes(context -> spawnFake(context.getSource(),
										StringArgumentType.getString(context, "name")))))
				.then(ClientCommandManager.literal("remove").executes(context -> {
					FakePlayer fake = fakePlayer();
					if (fake != null) {
						fake.setEnabled(false);
					}
					return 1;
				}))
				.then(ClientCommandManager.literal("setslot")
						.then(ClientCommandManager.argument("slot", IntegerArgumentType.integer(0, 45))
								.then(ClientCommandManager.argument("item", StringArgumentType.word())
										.executes(context -> setFakeSlot(context.getSource(), context, 1))
										.then(ClientCommandManager.argument("count", IntegerArgumentType.integer(1, 64))
												.executes(context -> setFakeSlot(context.getSource(), context,
														IntegerArgumentType.getInteger(context, "count")))))))
				.then(ClientCommandManager.literal("use")
						.then(ClientCommandManager.argument("mode", StringArgumentType.word())
								.executes(context -> useFake(context.getSource(), context, "main"))
								.then(ClientCommandManager.argument("hand", StringArgumentType.word())
										.executes(context -> useFake(context.getSource(), context,
												StringArgumentType.getString(context, "hand"))))))
				.then(ClientCommandManager.literal("status").executes(context -> {
					FakePlayer fake = fakePlayer();
					context.getSource().sendFeedback(Text.literal(fake != null && fake.exists()
							? "OpenGrim: fake player exists (" + fake.getUseMode() + ")."
							: "OpenGrim: no fake player."));
					return 1;
				}));
	}

	private static int spawnFake(FabricClientCommandSource source, String name) {
		FakePlayer fake = fakePlayer();
		if (fake == null) {
			return 0;
		}
		if (!name.isEmpty()) {
			fake.setName(name);
		}
		fake.setEnabled(true);
		source.sendFeedback(Text.literal("OpenGrim: fake player spawned."));
		return 1;
	}

	private static int setFakeSlot(FabricClientCommandSource source, com.mojang.brigadier.context.CommandContext<FabricClientCommandSource> context,
			int count) {
		FakePlayer fake = fakePlayer();
		if (fake == null || !fake.exists()) {
			source.sendError(Text.literal("OpenGrim: no fake player."));
			return 0;
		}
		Identifier id = Identifier.tryParse(StringArgumentType.getString(context, "item"));
		Item item = id == null ? null : Registries.ITEM.get(id);
		if (item == null) {
			source.sendError(Text.literal("OpenGrim: unknown item."));
			return 0;
		}
		int slot = IntegerArgumentType.getInteger(context, "slot");
		fake.setSlot(slot, new ItemStack(item, count));
		return 1;
	}

	private static int useFake(FabricClientCommandSource source,
			com.mojang.brigadier.context.CommandContext<FabricClientCommandSource> context, String handName) {
		FakePlayer fake = fakePlayer();
		if (fake == null || !fake.exists()) {
			source.sendError(Text.literal("OpenGrim: no fake player."));
			return 0;
		}
		String modeName = StringArgumentType.getString(context, "mode").toUpperCase();
		FakePlayer.UseMode mode;
		try {
			mode = FakePlayer.UseMode.valueOf(modeName);
		} catch (IllegalArgumentException e) {
			source.sendError(Text.literal("OpenGrim: mode must be idle, shield or custom."));
			return 0;
		}
		fake.setUseMode(mode, "off".equalsIgnoreCase(handName) ? Hand.OFF_HAND : Hand.MAIN_HAND);
		return 1;
	}

	private static int inventory(com.mojang.brigadier.context.CommandContext<FabricClientCommandSource> context) {
		String name = StringArgumentType.getString(context, "player");
		MinecraftClient client = context.getSource().getClient();
		if (client.world == null) {
			return 0;
		}
		for (net.minecraft.client.network.AbstractClientPlayerEntity candidate : client.world.getPlayers()) {
			if (candidate.getGameProfile().name().equalsIgnoreCase(name)) {
				client.setScreen(new InventoryScreen(candidate));
				return 1;
			}
		}
		context.getSource().sendError(Text.literal("OpenGrim: player not found."));
		return 0;
	}

	private static FakePlayer fakePlayer() {
		Module module = ModuleManager.get().byId("fake_player");
		return module instanceof FakePlayer fake ? fake : null;
	}

	/**
	 * {@code /config} — named-config management (the rebuild's equivalent of
	 * the original configs screen's actions: My/Favourite/Public lists, create,
	 * load, delete, import, export).
	 */
	private static LiteralArgumentBuilder<FabricClientCommandSource> configCommand(String root) {
		return ClientCommandManager.literal(root)
				.executes(Commands::configList)
				.then(ClientCommandManager.literal("list").executes(Commands::configList))
				.then(ClientCommandManager.literal("info").executes(context -> {
					ConfigStore store = ConfigStore.get();
					context.getSource().sendFeedback(Text.literal(
							"OpenGrim configs: active=\"" + store.activeName() + "\", profiles="
									+ store.listProfiles().size() + ", public="
									+ store.listPublicProfiles().size()));
					context.getSource().sendFeedback(Text.literal("Folder: " + store.baseDir()));
					return 1;
				}))
				.then(ClientCommandManager.literal("dir").executes(context -> {
					context.getSource().sendFeedback(Text.literal(
							"OpenGrim config folder: " + ConfigStore.get().baseDir()));
					return 1;
				}))
				.then(ClientCommandManager.literal("save")
						.then(ClientCommandManager.argument("name", StringArgumentType.string())
								.executes(context -> configSave(context, ""))
								.then(ClientCommandManager.argument("description", StringArgumentType.greedyString())
										.executes(context -> configSave(context,
												StringArgumentType.getString(context, "description"))))))
				.then(ClientCommandManager.literal("create")
						.then(ClientCommandManager.argument("name", StringArgumentType.string())
								.executes(context -> configSave(context, ""))))
				.then(ClientCommandManager.literal("load")
						.then(ClientCommandManager.argument("name", StringArgumentType.string())
								.executes(Commands::configLoad)))
				.then(ClientCommandManager.literal("delete")
						.then(ClientCommandManager.argument("name", StringArgumentType.string())
								.executes(context -> {
									String name = StringArgumentType.getString(context, "name");
									ConfigProfile target = ConfigStore.get().findByName(name);
									if (target != null && target.publicProfile) {
										context.getSource().sendError(Text.literal(
												"OpenGrim: public configs are read-only."));
										return 0;
									}
									if (ConfigStore.get().deleteByName(name)) {
										context.getSource().sendFeedback(Text.literal(
												"OpenGrim: deleted config \"" + name + "\"."));
										return 1;
									}
									context.getSource().sendError(Text.literal(
											"OpenGrim: no config named \"" + name + "\"."));
									return 0;
								})))
				.then(ClientCommandManager.literal("rename")
						.then(ClientCommandManager.argument("old", StringArgumentType.string())
								.then(ClientCommandManager.argument("new", StringArgumentType.string())
										.executes(context -> {
											String oldName = StringArgumentType.getString(context, "old");
											String newName = StringArgumentType.getString(context, "new");
											if (ConfigStore.get().rename(oldName, newName)) {
												context.getSource().sendFeedback(Text.literal(
														"OpenGrim: renamed \"" + oldName + "\" to \""
																+ newName + "\"."));
												return 1;
											}
											context.getSource().sendError(Text.literal(
													"OpenGrim: rename failed (missing or duplicate name)."));
											return 0;
										}))))
				.then(ClientCommandManager.literal("favorite")
						.then(ClientCommandManager.argument("name", StringArgumentType.string())
								.executes(context -> {
									String name = StringArgumentType.getString(context, "name");
									if (ConfigStore.get().toggleFavorite(name)) {
										context.getSource().sendFeedback(Text.literal(
												"OpenGrim: toggled favourite for \"" + name + "\"."));
										return 1;
									}
									context.getSource().sendError(Text.literal(
											"OpenGrim: no config named \"" + name + "\"."));
									return 0;
								})))
				.then(ClientCommandManager.literal("export")
						.then(ClientCommandManager.argument("name", StringArgumentType.string())
								.executes(context -> {
									String name = StringArgumentType.getString(context, "name");
									ConfigProfile profile = ConfigStore.get().findByName(name);
									if (profile == null) {
										context.getSource().sendError(Text.literal(
												"OpenGrim: no config named \"" + name + "\"."));
										return 0;
									}
									Path path = ConfigStore.get().exportOriginal(profile);
									if (path == null) {
										context.getSource().sendError(Text.literal(
												"OpenGrim: export failed: " + ConfigStore.get().lastError()));
										return 0;
									}
									context.getSource().sendFeedback(Text.literal(
											"OpenGrim: exported original-format config to " + path));
									return 1;
								})))
				.then(ClientCommandManager.literal("import")
						.then(ClientCommandManager.argument("path", StringArgumentType.greedyString())
								.executes(context -> configImport(context,
										StringArgumentType.getString(context, "path"), true))))
				.then(ClientCommandManager.literal("importpublic")
						.then(ClientCommandManager.argument("path", StringArgumentType.greedyString())
								.executes(context -> configImport(context,
										StringArgumentType.getString(context, "path"), false))))
				.then(ClientCommandManager.literal("importdir")
						.then(ClientCommandManager.argument("path", StringArgumentType.greedyString())
								.executes(Commands::configImportDirectory)))
				.then(ClientCommandManager.literal("reload").executes(context -> {
					if (ConfigStore.get().reloadActive()) {
						context.getSource().sendFeedback(Text.literal(
								"OpenGrim: reloaded config \"" + ConfigStore.get().activeName() + "\"."));
						return 1;
					}
					context.getSource().sendError(Text.literal("OpenGrim: no active config to reload."));
					return 0;
				}));
	}

	private static int configList(CommandContext<FabricClientCommandSource> context) {
		ConfigStore store = ConfigStore.get();
		store.invalidate();
		List<ConfigProfile> profiles = store.listProfiles();
		if (profiles.isEmpty()) {
			context.getSource().sendFeedback(Text.literal(
					"OpenGrim: no configs yet. Use /config save <name>."));
			return 1;
		}
		context.getSource().sendFeedback(Text.literal("OpenGrim configs (" + profiles.size() + "):"));
		for (ConfigProfile profile : profiles) {
			String mark = profile.name.equalsIgnoreCase(store.activeName()) ? "*" : " ";
			String fav = profile.favorite ? " [favourite]" : "";
			String desc = profile.description == null || profile.description.isBlank()
					? ""
					: " - " + profile.description;
			context.getSource().sendFeedback(Text.literal(
					" " + mark + " " + profile.name + fav + desc));
		}
		if (!store.listPublicProfiles().isEmpty()) {
			context.getSource().sendFeedback(Text.literal(
					"Public/imported: " + store.listPublicProfiles().size() + " (in "
							+ store.publicDir() + ")"));
		}
		return 1;
	}

	private static int configSave(CommandContext<FabricClientCommandSource> context, String description) {
		String name = StringArgumentType.getString(context, "name");
		ConfigProfile profile = ConfigStore.get().saveAs(name, description);
		if (profile == null) {
			context.getSource().sendError(Text.literal(
					"OpenGrim: save failed: " + ConfigStore.get().lastError()));
			return 0;
		}
		context.getSource().sendFeedback(Text.literal(
				"OpenGrim: saved config \"" + profile.name + "\" (" + profile.modules.size()
						+ " modules)."));
		return 1;
	}

	private static int configLoad(CommandContext<FabricClientCommandSource> context) {
		String name = StringArgumentType.getString(context, "name");
		if (ConfigStore.get().loadByName(name)) {
			context.getSource().sendFeedback(Text.literal(
					"OpenGrim: loaded config \"" + name + "\"."));
			return 1;
		}
		context.getSource().sendError(Text.literal("OpenGrim: no config named \"" + name + "\"."));
		return 0;
	}

	private static int configImport(CommandContext<FabricClientCommandSource> context, String rawPath,
			boolean makeActive) {
		try {
			Path path = resolveImportPath(rawPath);
			if (Files.isDirectory(path)) {
				List<ConfigProfile> imported = makeActive
						? ConfigStore.get().importDirectory(path, true)
						: ConfigStore.get().importPublicDirectory(path);
				if (imported.isEmpty()) {
					context.getSource().sendError(Text.literal(
							"OpenGrim: no configs imported from " + path + " ("
									+ ConfigStore.get().lastError() + ")"));
					return 0;
				}
				context.getSource().sendFeedback(Text.literal(
						"OpenGrim: imported " + imported.size() + " configs from " + path + "."));
				return 1;
			}
			ConfigProfile profile = makeActive
					? ConfigStore.get().importFile(path, true)
					: ConfigStore.get().importPublic(path);
			if (profile == null) {
				context.getSource().sendError(Text.literal(
						"OpenGrim: could not import " + path + " (" + ConfigStore.get().lastError() + ")"));
				return 0;
			}
			String warning = profile.importWarning == null || profile.importWarning.isBlank()
					? ""
					: " [" + profile.importWarning + "]";
			context.getSource().sendFeedback(Text.literal(
					"OpenGrim: imported config \"" + profile.name + "\" (" + profile.modules.size()
							+ " modules)" + (makeActive ? " and loaded it." : " into Public Configs.")
							+ warning));
			return 1;
		} catch (RuntimeException ex) {
			context.getSource().sendError(Text.literal("OpenGrim: import failed: " + ex.getMessage()));
			return 0;
		}
	}

	private static int configImportDirectory(CommandContext<FabricClientCommandSource> context) {
		try {
			Path path = resolveImportPath(StringArgumentType.getString(context, "path"));
			List<ConfigProfile> imported = ConfigStore.get().importDirectory(path, false);
			if (imported.isEmpty()) {
				context.getSource().sendError(Text.literal(
						"OpenGrim: no configs imported from " + path + " ("
								+ ConfigStore.get().lastError() + ")"));
				return 0;
			}
			context.getSource().sendFeedback(Text.literal(
					"OpenGrim: imported " + imported.size() + " configs from " + path + "."));
			return 1;
		} catch (RuntimeException ex) {
			context.getSource().sendError(Text.literal("OpenGrim: importdir failed: " + ex.getMessage()));
			return 0;
		}
	}

	private static Path resolveImportPath(String rawPath) {
		Path path = Path.of(rawPath.trim().replace("\"", ""));
		if (!path.isAbsolute()) {
			Path candidate = ConfigStore.get().baseDir().resolve(path);
			if (!Files.exists(candidate)) {
				candidate = ConfigStore.get().baseDir().getParent().resolve(path);
			}
			if (!Files.exists(candidate)) {
				candidate = MinecraftClient.getInstance().runDirectory.toPath().resolve(path);
			}
			path = candidate;
		}
		return path;
	}

	private static void resetAll() {
		for (Module module : ModuleManager.get().getModules()) {
			module.setEnabled(false);
			KeybindManager.setBind(module, -999);
			module.setShownInArrayList(true);
			module.setShowKeybindInArrayList(false);
			resetSettings(module.getSettings());
		}
		new ConfigManager().save();
	}

	private static void resetSettings(java.util.List<Setting<?>> settings) {
		for (Setting<?> setting : settings) {
			if (setting instanceof GroupSetting group) {
				resetSettings(group.getChildren());
			} else {
				setting.reset();
			}
		}
	}
}
