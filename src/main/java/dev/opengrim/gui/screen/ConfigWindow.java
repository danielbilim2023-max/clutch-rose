package dev.opengrim.gui.screen;

import java.nio.file.Path;
import java.util.List;

import dev.opengrim.config.ConfigProfile;
import dev.opengrim.config.ConfigStore;
import dev.opengrim.gui.ui.ColorF;
import dev.opengrim.gui.ui.GuiDraw;
import dev.opengrim.gui.ui.MouseButton;
import dev.opengrim.gui.ui.MsdfFont;
import dev.opengrim.gui.ui.Popup;
import dev.opengrim.gui.ui.Theme;
import dev.opengrim.gui.ui.Widget;
import dev.opengrim.gui.ui.widgets.ActionWidget;
import dev.opengrim.gui.ui.widgets.ModeWidget;
import dev.opengrim.gui.ui.widgets.TextFieldWidget;
import dev.opengrim.gui.ui.widgets.ToggleWidget;

/**
 * Config editor panel (improvise where the original {@code c}/{@code aW}
 * natives are unrecovered).
 *
 * <p>The original editor is the native {@code aW} panel inside the configs
 * screen {@code c}: one text field with the recovered placeholder
 * <b>"Enter description"</b>, a visibility selector (PUBLIC/PRIVATE/UNLISTED
 * from {@code iL}), a favourite toggle and Delete/Update actions. This port
 * keeps those surfaces in a self-contained popup and adds the local Store
 * actions (save, load, delete, export) that replace the account API. The
 * original Settings/Stats blocks are not reproduced (their native bodies and
 * literals are unrecovered).
 */
public class ConfigWindow extends Popup {
	private static final float PANEL_W = 210.0f;
	private static final float PANEL_H = 176.0f;
	private static final float PAD = 8.0f;

	private final TextFieldWidget nameField = new TextFieldWidget("Config name");
	private final TextFieldWidget descField = new TextFieldWidget("Enter description");
	private final ModeWidget visibility = new ModeWidget("Visibility",
			List.of("PUBLIC", "PRIVATE", "UNLISTED"), "PRIVATE");
	private final ToggleWidget favorite = new ToggleWidget("Favourite", false);
	private final ActionWidget saveButton = new ActionWidget("Save");
	private final ActionWidget loadButton = new ActionWidget("Load");
	private final ActionWidget exportButton = new ActionWidget("Export");
	private final ActionWidget deleteButton = new ActionWidget("Delete");

	private ConfigProfile profile;
	private boolean isNew;
	private String originalName = "";
	private String status = "";

	public ConfigWindow() {
		super(0.0f, 0.0f, PANEL_W, PANEL_H);
		setVisible(false);
		saveButton.onClick(this::save);
		loadButton.onClick(this::load);
		exportButton.onClick(this::export);
		deleteButton.onClick(this::delete);
	}

	public void openFor(ConfigProfile profile, boolean isNew, float atX, float atY) {
		this.profile = profile;
		this.isNew = isNew || profile == null;
		this.originalName = profile == null ? "" : profile.name;
		this.status = profile != null && profile.publicProfile ? "Read-only"
				: profile != null && profile.metadataOnly ? "Metadata only" : "";
		nameField.setText(isNew || profile == null || profile.name == null ? "" : profile.name);
		descField.setText(isNew || profile == null || profile.description == null ? "" : profile.description);
		visibility.setModeSilently(isNew || profile == null || profile.visibility == null
				? "PRIVATE" : profile.visibility);
		favorite.setStateSilently(!isNew && profile != null && profile.favorite);
		at(Math.max(0.0f, atX), Math.max(0.0f, atY));
		setVisible(true);
		setOpen(true);
	}

	public void close() {
		setOpen(false);
		setVisible(false);
	}

	public ConfigProfile profile() {
		return profile;
	}

	private void layout() {
		float left = x + PAD;
		float width = w - PAD * 2.0f;
		nameField.bounds(left, y + 32.0f, width, 16.0f);
		descField.bounds(left, y + 53.0f, width, 16.0f);
		visibility.bounds(left, y + 73.0f, width, 16.0f);
		favorite.bounds(left, y + 93.0f, width, 16.0f);
		saveButton.bounds(left, y + 116.0f, 92.0f, 16.0f);
		loadButton.bounds(left + 98.0f, y + 116.0f, 92.0f, 16.0f);
		exportButton.bounds(left, y + 136.0f, 92.0f, 16.0f);
		deleteButton.bounds(left + 98.0f, y + 136.0f, 92.0f, 16.0f);
	}

	@Override
	protected void drawWidget(GuiDraw draw) {
		layout();
		Theme theme = Theme.get();
		MsdfFont semibold = MsdfFont.of(MsdfFont.SEMIBOLD);
		MsdfFont regular = MsdfFont.regular();
		ColorF text = theme.text();
		ColorF muted = theme.text().withAlphaScale(0.5f);

		draw.fillRounded(x, y, w, h, 7.0f, theme.background().lerp(theme.panelColor(), 0.3f));
		draw.strokeRounded(x, y, w, h, 7.0f, theme.text().withAlphaScale(0.08f));
		draw.text(semibold, isNew ? "New Config" : "Config", x + PAD + 1.0f, y + 10.0f, 8.0f, text);
		draw.text(semibold, "x", x + w - 18.0f, y + 10.0f, 7.0f, muted);

		draw.text(regular, "Name", x + PAD, y + 25.0f, 6.0f, muted);
		draw.text(regular, "Description", x + PAD, y + 46.0f, 6.0f, muted);
		nameField.render(draw);
		descField.render(draw);
		visibility.render(draw);
		favorite.render(draw);
		if (!readOnly()) {
			saveButton.render(draw);
		}
		if (!isNew) {
			loadButton.render(draw);
		}
		exportButton.render(draw);
		if (!isNew && profile != null && !profile.publicProfile) {
			deleteButton.render(draw);
		}
		if (!status.isEmpty()) {
			draw.text(regular, status, x + PAD, y + h - 10.0f, 6.0f, muted);
		}
	}

	private boolean childMouseDown(double mx, double my, MouseButton button) {
		layout();
		Widget[] children = isNew
				? new Widget[]{nameField, descField, visibility, favorite, saveButton, exportButton}
				: readOnly()
						? new Widget[]{nameField, descField, visibility, favorite, loadButton, exportButton}
						: new Widget[]{nameField, descField, visibility, favorite, saveButton, loadButton,
								exportButton, deleteButton};
		for (Widget child : children) {
			if (child.contains(mx, my) && child.onMouseDown(mx, my, button)) {
				return true;
			}
		}
		return false;
	}

	@Override
	public boolean onMouseDown(double mx, double my, MouseButton button) {
		if (!contains(mx, my)) {
			return false;
		}
		if (mx >= x + w - 24.0f && my <= y + 24.0f) {
			close();
			return true;
		}
		boolean onField = nameField.contains(mx, my) || descField.contains(mx, my);
		if (nameField.contains(mx, my)) {
			descField.blur();
		} else if (descField.contains(mx, my)) {
			nameField.blur();
		} else {
			nameField.blur();
			descField.blur();
		}
		if (childMouseDown(mx, my, button)) {
			return true;
		}
		return super.onMouseDown(mx, my, button);
	}

	@Override
	public boolean onMouseUp(double mx, double my, MouseButton button) {
		return super.onMouseUp(mx, my, button);
	}

	@Override
	public boolean onCharTyped(char c) {
		if (!visible) {
			return false;
		}
		return nameField.onCharTyped(c) || descField.onCharTyped(c);
	}

	@Override
	public boolean onKeyPressed(int key, int scancode, int modifiers) {
		if (!visible) {
			return false;
		}
		return nameField.onKeyPressed(key, scancode, modifiers)
				|| descField.onKeyPressed(key, scancode, modifiers);
	}

	private boolean readOnly() {
		return profile != null && profile.publicProfile;
	}

	private void save() {
		if (readOnly()) {
			status = "Public configs are read-only";
			return;
		}
		String name = nameField.text().trim();
		if (name.isEmpty()) {
			status = "Name required";
			return;
		}
		String description = descField.text();
		ConfigStore store = ConfigStore.get();
		if (profile == null || isNew) {
			if (store.nameOrFileTaken(name)) {
				status = "Name already exists";
				return;
			}
			profile = store.saveAs(name, description, visibility.mode(), favorite.state());
			if (profile == null) {
				status = "Save failed";
				return;
			}
			originalName = profile.name;
			nameField.setText(profile.name);
			isNew = false;
			status = "Saved";
		} else {
			boolean active = profile.name.equalsIgnoreCase(store.activeName());
			if (active && !profile.metadataOnly) {
				store.captureInto(profile);
			}
			profile.name = name;
			profile.description = description;
			profile.visibility = visibility.mode();
			profile.favorite = favorite.state();
			profile.publicProfile = false;
			if (!store.saveProfile(profile, originalName)) {
				status = "Save failed";
				return;
			}
			originalName = profile.name;
			nameField.setText(profile.name);
			status = "Updated";
		}
	}

	private void load() {
		if (profile == null) {
			return;
		}
		if (ConfigStore.get().load(profile)) {
			status = "Loaded";
			close();
		} else {
			status = "Load failed";
		}
	}

	private void export() {
		if (profile == null) {
			save();
		}
		if (profile == null) {
			return;
		}
		Path path = ConfigStore.get().exportOriginal(profile);
		if (path == null) {
			status = "Export failed";
			return;
		}
		status = "Exported: " + path.getFileName();
	}

	private void delete() {
		if (profile == null || profile.publicProfile) {
			return;
		}
		if (ConfigStore.get().deleteByName(profile.name)) {
			close();
		} else {
			status = "Delete failed";
		}
	}
}
