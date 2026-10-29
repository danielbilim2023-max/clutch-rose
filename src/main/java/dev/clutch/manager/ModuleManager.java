package dev.clutch.manager;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import dev.clutch.module.impl.movement.Freecam;
import dev.clutch.module.impl.movement.InventoryMove;
import dev.clutch.module.impl.movement.BoatFly;
import dev.clutch.module.impl.misc.ActivityInspector;
import dev.clutch.module.impl.player.AespirahFinder;
import dev.clutch.module.impl.player.HamasDetector;
import dev.clutch.module.impl.donut.AreaAnomalySignal;
import dev.clutch.module.impl.donut.AntiVanish;
import dev.clutch.module.impl.donut.Bypass;
import dev.clutch.module.impl.donut.HoleESP;
import dev.clutch.module.impl.donut.LightFinder;
import dev.clutch.module.impl.donut.NetheriteFinder;
import dev.clutch.module.impl.donut.AutoHomeMethod;
import dev.clutch.module.impl.donut.SchematicBuilder;
import dev.clutch.module.impl.donut.PanicPay;
import dev.clutch.module.impl.donut.SpawnerProtect;
import dev.clutch.module.impl.donut.SpawnerFinder;
import dev.clutch.module.impl.donut.SpawnerNametags;
import dev.clutch.module.impl.player.StorageESP;
import dev.clutch.module.impl.player.BlockEntityDebug;
import dev.clutch.module.impl.render.ItemInspect;
import dev.clutch.module.impl.render.SeeHands;
import dev.clutch.module.impl.render.Glow;
import dev.clutch.event.EventTarget;
import dev.clutch.auth.StrDec;
import dev.clutch.Client;
import dev.clutch.module.impl.combat.TriggerBot;
import dev.clutch.module.impl.combat.AimAssist;
import dev.clutch.module.impl.combat.AntiBot;
import dev.clutch.module.impl.combat.AttackAura;
import dev.clutch.module.impl.combat.AutoInvisibleTotem;
import dev.clutch.module.impl.combat.AutoTotemPlus;
import dev.clutch.module.impl.combat.AutoSwap;
import dev.clutch.module.impl.combat.AutoTotem;
import dev.clutch.module.impl.combat.Criticals;
import dev.clutch.module.impl.combat.DoubleAnchor;
import dev.clutch.module.impl.combat.KeyPearl;
import dev.clutch.module.impl.combat.CrystalAura;
import dev.clutch.module.impl.combat.CrystalOptimizer;
import dev.clutch.module.impl.combat.AutoHitCrystal;
import dev.clutch.module.impl.combat.AutoSafeAnchor;
import dev.clutch.module.impl.combat.HitBoxes;
import dev.clutch.module.impl.combat.MaceHelper;
import dev.clutch.module.impl.combat.NoFriendDamage;
import dev.clutch.module.impl.combat.NoSlotChange;
import dev.clutch.module.impl.combat.AimBot;
import dev.clutch.module.impl.combat.TargetPearl;
import dev.clutch.module.impl.combat.UseTracker;
import dev.clutch.module.impl.render.ClickGui;
import dev.clutch.module.impl.render.Arrows;
import dev.clutch.module.impl.render.InterFace;
import dev.clutch.module.impl.movement.Speed;
import dev.clutch.module.impl.movement.AirStuck;
import dev.clutch.module.impl.movement.NoSlow;
import dev.clutch.module.impl.movement.NoWeb;
import dev.clutch.module.impl.movement.Spider;
import dev.clutch.module.impl.movement.Sprint;
import dev.clutch.module.impl.movement.TargetStrafe;
import dev.clutch.module.impl.render.Emotions;
import dev.clutch.module.impl.render.FOVChanger;
import dev.clutch.module.impl.render.GlassHands;
import dev.clutch.module.impl.render.NameTag;
import dev.clutch.module.impl.render.Particles;
import dev.clutch.module.impl.render.EchoForm;
import dev.clutch.module.impl.render.KillEffect;
import dev.clutch.module.impl.render.Trails;
import dev.clutch.module.impl.render.EntityEsp;
import dev.clutch.module.impl.render.NoRender;
import dev.clutch.module.impl.render.FireFlies;
import dev.clutch.module.impl.render.Optimization;
import dev.clutch.module.impl.render.Trajectories;
import dev.clutch.module.impl.render.ij;
import dev.clutch.module.impl.render.Rains;
import dev.clutch.module.impl.render.Gamma;
import dev.clutch.module.impl.render.GazeThreads;
import dev.clutch.module.impl.render.WorldCubes;
import dev.clutch.module.impl.render.WorldTweaks;
import dev.clutch.module.impl.render.GlassBlock;
import dev.clutch.module.impl.render.ScanWorld;
import dev.clutch.module.impl.render.Hands;
import dev.clutch.module.impl.render.ThreeDHands;
import dev.clutch.module.impl.render.ShaderESP;
import dev.clutch.module.impl.render.HealthAlert;
import dev.clutch.module.impl.render.ShaderSky;
import dev.clutch.module.impl.render.Atmosphere;
import dev.clutch.module.impl.render.HoldMyItems;
import dev.clutch.module.impl.render.SoulChain;
import dev.clutch.module.impl.render.BladeStorm;
import dev.clutch.module.impl.render.HorizonLines;
import dev.clutch.module.impl.render.AntiTrap;
import dev.clutch.module.impl.render.BlockESP;
import dev.clutch.module.impl.render.ItemPhysics;
import dev.clutch.module.impl.render.SoulSwarm;
import dev.clutch.module.impl.render.ChinaHat;
import dev.clutch.module.impl.render.JumpCircle;
import dev.clutch.module.impl.render.Svetoch;
import dev.clutch.module.impl.render.ColorGrade;
import dev.clutch.module.impl.render.CrossHair;
import dev.clutch.module.impl.render.SwingAnimation;
import dev.clutch.module.impl.render.JumpCube;
import dev.clutch.module.impl.render.TargetEsp;
import dev.clutch.module.impl.render.DiscordRPC;
import dev.clutch.module.impl.render.TotemGhost;
import dev.clutch.module.impl.misc.AutoStorage;
import dev.clutch.module.impl.misc.ChestStealer;
import dev.clutch.module.impl.misc.DanjHelper;
import dev.clutch.module.impl.misc.FakePlayer;
import dev.clutch.module.impl.misc.GlassFarmer;
import dev.clutch.module.impl.misc.ItemScroller;
import dev.clutch.module.impl.misc.NameProtect;
import dev.clutch.module.impl.misc.PotionFarmer;
import dev.clutch.module.impl.misc.AppleFarmer;
import dev.clutch.module.impl.misc.ReportHelper;
import dev.clutch.module.impl.misc.SPJoiner;
import dev.clutch.module.impl.misc.AuraCrafter;
import dev.clutch.module.impl.misc.UnHook;
import dev.clutch.module.impl.misc.WardenHelper;
import dev.clutch.module.impl.misc.AutoClanUpgrade;
import dev.clutch.module.impl.misc.AutoDuel;
import dev.clutch.module.impl.misc.AutoInvest;
import dev.clutch.module.impl.misc.AutoMsg;
import dev.clutch.module.impl.misc.AutoPotion;
import dev.clutch.module.impl.misc.AutoResell;
import dev.clutch.module.impl.misc.AutoTool;
import dev.clutch.module.impl.misc.AutoReplenish;
import dev.clutch.module.impl.misc.PacketDetector;
import dev.clutch.module.impl.misc.FakeStats;
import dev.clutch.module.impl.misc.SkinProtect;
import dev.clutch.module.impl.misc.FastPlace;
import dev.clutch.module.impl.misc.PlacementOptimizer;
import dev.clutch.event.impl.EventPostMotion;

import dev.clutch.module.Category;
import dev.clutch.module.Module;
@Environment(EnvType.CLIENT)
public final class ModuleManager extends LinkedHashMap<Class<? extends Module>, Module> {
   public void addSorted(Module... modules) {
      Arrays.stream(modules).forEach(module -> {
         this.put((Class<? extends Module>)module.getClass(), module);

         
      });
   }

   public <T extends Module> T get(String name) {
      Object result = this.values().stream().filter(module -> {
         String var10000x = module.getName();

         return var10000x.equalsIgnoreCase(name);
      }).map(module -> {

         return (Module)module;
      }).findFirst().orElse(null);

      return (T)result;
   }

   public Module getModule(String name) {
      Module result = this.values().stream().filter(module -> {

         String var10000x = module.getName();

         return var10000x.equalsIgnoreCase(name);
      }).findFirst().orElse(null);

      return result;
   }

   @EventTarget
   public void onKeyboardPress(EventPostMotion event) {
      this.values().stream().filter(module -> {
         int var10000x = module.getKey();
         int temp1 = event.getKey();

         return var10000x == temp1;
      }).forEach(Module::toggle);
      
   }

   public <T extends Module> T get(Class<T> clazz) {
      Module result = this.values().stream().filter(module -> {

         return clazz.isAssignableFrom(module.getClass());
      }).map(clazz::cast).findFirst().orElse(null);

      return (T)result;
   }

   @Override
   public Collection<Module> values() {
      return super.values().stream().sorted(Comparator.comparing(Module::getName, String.CASE_INSENSITIVE_ORDER)).collect(Collectors.toList());
   }

   public void unregister(Module... modules) {
      Stream result = Arrays.stream(modules);

      result.forEach(module -> {

         this.remove(module.getClass());
      });
   }

   public List<Module> get(Category category) {
      List result = this.values().stream().filter(module -> {
         boolean var10000x;
         if (module.getCategory() == category) {
            var10000x = true;
            
         } else {
            var10000x = false;
         }

         return var10000x;
      }).collect(Collectors.toList());

      return result;
   }

   public void init() {
      // Registered modules are initialized below.
      Module[] temp1 = new Module[104];
      temp1[0] = new AttackAura();
      temp1[1] = new AutoSwap();
      temp1[2] = new AimBot();
      temp1[3] = new HitBoxes();
      temp1[4] = new Criticals();
      temp1[5] = new AntiBot();
      temp1[6] = new TriggerBot();
      temp1[7] = new UseTracker();
      temp1[8] = new MaceHelper();
      temp1[9] = new Sprint();
      temp1[10] = new Speed();
      temp1[11] = new AirStuck();
      temp1[12] = new ClickGui();
      temp1[13] = new Optimization();
      temp1[14] = new TargetEsp();
      temp1[15] = new EntityEsp();
      temp1[16] = new NameTag();
      temp1[17] = new NoRender();
      temp1[18] = new SwingAnimation();
      temp1[19] = new Emotions();
      temp1[20] = new ItemPhysics();
      temp1[21] = new GlassHands();
      temp1[22] = new GlassBlock();
      temp1[23] = new ShaderESP();
      temp1[24] = new ShaderSky();
      temp1[25] = new WorldTweaks();
      temp1[26] = new Atmosphere();
      temp1[27] = new Gamma();
      temp1[28] = new Particles();
      temp1[29] = new BlockESP();
      temp1[30] = new ChinaHat();
      temp1[31] = new JumpCircle();
      temp1[32] = new JumpCube();
      temp1[33] = new CrossHair();
      temp1[34] = new Trails();
      temp1[35] = new HorizonLines();
      temp1[36] = new WorldCubes();
      temp1[37] = new Trajectories();
      temp1[38] = new BladeStorm();
      temp1[39] = new Svetoch();
      temp1[40] = new ij();
      temp1[41] = new Rains();
      temp1[42] = new TotemGhost();
      temp1[43] = new KillEffect();
      temp1[44] = new SoulChain();
      temp1[45] = new EchoForm();
      temp1[46] = new Hands();
      temp1[47] = new HoldMyItems();
      temp1[48] = new FOVChanger();
      temp1[49] = new InterFace();
      temp1[50] = new ReportHelper();
      temp1[51] = new DiscordRPC();
      temp1[52] = new AppleFarmer();
      temp1[53] = new UnHook();
      temp1[54] = new NameProtect();
      temp1[55] = new GlassFarmer();
      temp1[56] = new FakePlayer();
      temp1[57] = new AutoStorage();
      temp1[58] = new WardenHelper();
      temp1[59] = new AuraCrafter();
      temp1[60] = new AutoResell();
      temp1[61] = new ItemScroller();
      temp1[62] = new DanjHelper();
      temp1[63] = new AutoMsg();
      temp1[64] = new TargetStrafe();
      temp1[65] = new AespirahFinder();
      temp1[66] = new Freecam();
      temp1[67] = new StorageESP();
      temp1[68] = new Glow();
      temp1[69] = new BlockEntityDebug();
      temp1[70] = new ItemInspect();
      temp1[71] = new SeeHands();
      temp1[72] = new AutoTotem();
      temp1[73] = new AutoTotemPlus();
      temp1[74] = new AutoTool();
      temp1[75] = new FakeStats();
      temp1[76] = new SkinProtect();
      temp1[77] = new FastPlace();
      temp1[78] = new BoatFly();
      temp1[79] = new ActivityInspector();
      temp1[80] = new HamasDetector();
      temp1[81] = new AreaAnomalySignal();
      temp1[82] = new SpawnerFinder();
      temp1[83] = new SpawnerNametags();
      temp1[84] = new CrystalOptimizer();
      temp1[85] = new AutoSafeAnchor();
      temp1[86] = new AutoHitCrystal();
      temp1[87] = new PlacementOptimizer();
      temp1[88] = new AutoReplenish();
      temp1[89] = new PacketDetector();
      temp1[90] = new LightFinder();
      temp1[91] = new HoleESP();
      temp1[92] = new NetheriteFinder();
      temp1[93] = new SpawnerProtect();
      temp1[94] = new AntiVanish();
      temp1[95] = new PanicPay();
      temp1[96] = new AntiTrap();
      temp1[97] = new SchematicBuilder();
      temp1[98] = new DoubleAnchor();
      temp1[99] = new AutoHomeMethod();
      temp1[100] = new AutoInvisibleTotem();
      temp1[101] = new KeyPearl();
      temp1[102] = new ThreeDHands();
      temp1[103] = new Bypass();
     this.addSorted(temp1);
      this.values().stream().filter(Module::isAutoEnabled).forEach(module -> {
         module.setEnabled(true, false);
      });
      Client.eventHandler().subscribe(this);
   }

   
}
