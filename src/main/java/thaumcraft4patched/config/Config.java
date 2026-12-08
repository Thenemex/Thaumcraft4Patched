package thaumcraft4patched.config;

import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import nemexlib.config.AConfig;
import thaumcraft4patched.Thaumcraft4Patched;

public class Config extends AConfig {

    public static boolean mcEnabled, oakWoodenSlabBuggedRecipePatchEnabled, villagerTradeStackMatchingPatchEnabled;
    public static boolean angelicaEnabled, angelicaSignEditorCompatibilityPatchEnabled;
    public static boolean mgckEnabled, opaqueFogNetherDarkShrineJava25PatchEnabled,
            endlessDarkShrineFoundationPatchEnabled, golemDecorationIconBoundsPatchEnabled;
    public static boolean mtEnabled, mineTweakerServerCommandRollbackPatchEnabled;
    public static int mgckEntropyFogIntensity, mgckEntropyFogCloseness, mgckDarkShrineFoundationDepthLimit;
    public static boolean hlcEnabled, excavationFocusHlcCompatibilityPatchEnabled,
            primalCrusherHlcCompatibilityPatchEnabled, neighborDropsHlcCompatibilityPatchEnabled;
    public static boolean netherQuartzHlcCompatibilityPatchEnabled;
    public static boolean fldEnabled, thaumcraftMagicalLeavesFastDecayPatchEnabled, taintedMagicWarpwoodLeavesFastDecayPatchEnabled;
    public static boolean tcclmEnabled, thaumaturgeWitcheryGuardNonAggressionPatchEnabled;
    public static boolean hideVengefulGolemAggroMessage;
    public static boolean tc4Enabled, boneBowResearchPatchEnabled,
            golemLumberCoreWoodHardnessPatchEnabled, nullResearchParentsPatchEnabled,
            thaumonomiconRecipeLightingPatchEnabled,
            eldritchRingLakeProtectionPatchEnabled, shamblingHuskItemDropsPatchEnabled;
    public static boolean witcheryEnabled, witcheryRaiseLandBedrockProtectionPatchEnabled;
    public static boolean gravestoneEnabled, deathNoteKeepInventoryPatchEnabled;
    public static boolean gravestoneHungryNodeProtection;
    public static boolean tbEnabled, missingPrereqs_ThaumiumBracelet, missingPrereqs_VoidBracelet, missingPrereqs_VoidWandCore, entityDeconstructorPlayerCastPatchEnabled;
    public static boolean wgEnabled, missingPrereqs_WitchingWearables;
    public static boolean txEnabled, blackFloatingCandleRecipePatchEnabled,
            removeNecroInfusionRecipe, oblivionJarHarvestPatchEnabled;
    public static boolean ttEnabled, elementalFireIgnoresDoFireTickPatchEnabled;
    public static boolean hideXPTalismanWisp;
    public static boolean thEnabled, alchemiteExplosionClaimProtectionPatchEnabled;
    public static boolean madThaumaturgeMountingPatchEnabled;
    public static boolean fmEnabled, forbiddenMagicImpactClaimProtectionPatchEnabled;
    public static boolean saiEnabled, specialAIShamblingHuskBlacklistPatchEnabled;
    public static boolean specialAITamedHorsePatchEnabled;
    public static boolean ieEnabled, crusherDoubleChestOutputPatchEnabled;
    public static boolean nodeTrackerMountedHudPatchEnabled;

    public Config(FMLPreInitializationEvent event) {
        super(Thaumcraft4Patched.modName, event, "1.19");
    }

    protected void loadConfig() {
        String mods = "Mods", mc = "Minecraft", angelica = "Angelica", mgck = "Magic-Cookies", hlc = "Harvest-Level-Config", tc4 = "Thaumcraft-4", tb = "Thaumic-Bases",
                tx = "Thaumic-Exploration", wg = "Witching-Gadgets", fld = "Fast-Leaf-Decay", tcon = "Thaumic-Concilium", witchery = "Witchery", mt = "MineTweaker-3",
                gravestone = "Gravestone", tt = "Thaumic-Tinkerer", th = "Thaumic-Horizons", fm = "Forbidden-Magic", sai = "Special-AI", ie = "Immersive-Engineering";
        comment(mods, "You can turn off bug-patches for whole mods here");
        mcEnabled = newEntry(mods, "Minecraft");
        angelicaEnabled = newEntry(mods, "Angelica");
        mgckEnabled = newEntry(mods, "Magic Cookies");
        mtEnabled = newEntry(mods, "MineTweaker 3");
        hlcEnabled = newEntry(mods, "Harvest Level Config");
        fldEnabled = newEntry(mods, "Fast Leaf Decay");
        tcclmEnabled = newEntry(mods, "Thaumic Concilium");
        witcheryEnabled = newEntry(mods, "Witchery");
        gravestoneEnabled = newEntry(mods, "Gravestone");
        tc4Enabled = newEntry(mods, "Thaumcraft 4");
        tbEnabled = newEntry(mods, "Thaumic Bases");
        txEnabled = newEntry(mods, "Thaumic Exploration");
        wgEnabled = newEntry(mods, "Witching Gadgets");
        ttEnabled = newEntry(mods, "Thaumic Tinkerer");
        thEnabled = newEntry(mods, "Thaumic Horizons");
        fmEnabled = newEntry(mods, "Forbidden Magic");
        saiEnabled = newEntry(mods, "Special AI");
        ieEnabled = newEntry(mods, "Immersive Engineering");
        nodeTrackerMountedHudPatchEnabled = newEntry("Thaumcraft-Node-Tracker", "MountedHUD",
                "Keeps the node tracking HUD visible while riding a horse");

        comment(ie, "You can disable/enable bug patches for Immersive Engineering here");
        crusherDoubleChestOutputPatchEnabled = newEntry(ie, "CrusherDoubleChestOutput",
                "Allows the Crusher to insert output into either half of a vanilla double chest");

        comment(mc, "You can disable/enable bug patches for vanilla Minecraft here");
        oakWoodenSlabBuggedRecipePatchEnabled = newEntry(mc, "OakWoodenSlab",
                "Removes the recipe that overtake over all other wooden slabs, allowing to make only oak wooden slabs");
        villagerTradeStackMatchingPatchEnabled = newEntry(mc, "VillagerTradeStackMatching",
                "Makes villager trade inputs respect subtype metadata and required NBT while preserving wildcard metadata");
        comment(angelica, "You can disable/enable compatibility patches for Angelica here");
        angelicaSignEditorCompatibilityPatchEnabled = newEntry(angelica, "SignEditorCompatibility",
                "Prevents Angelica's cached sign rendering from corrupting the vanilla sign editor while preserving cached sign rendering outside the editor");

        comment(mgck, "You can disable/enable bug patches for Magic Cookies here");
        comment(mt, "You can disable/enable bug patches for MineTweaker 3 here");

        mineTweakerServerCommandRollbackPatchEnabled = newEntry(mt, "ServerCommandRollback",
                "Prevents stale MineTweaker server command rollback from crashing when switching between singleplayer and multiplayer");
        golemDecorationIconBoundsPatchEnabled = newEntry(mgck, "GolemDecorationIconBounds",
                "Prevents invalid Golem Decoration metadata from crashing icon lookups used by NEI and other mods");
        opaqueFogNetherDarkShrineJava25PatchEnabled = newEntry(mgck, "OpaqueFogNetherDarkShrineJava25",
                "Removes the opaque fog inside the Dark Shrine, when using higher Java version");
        mgckEntropyFogIntensity = newEntry(mgck, "EntropyFogIntensity", 4, 0, 10,
                "Controls the Dark Shrine entropy fog intensity. 0 is the lightest, 4 is the recommended default, and 10 is the strongest.");
        mgckEntropyFogCloseness = newEntry(mgck, "EntropyFogCloseness", 5, 0, 10,
                "Controls how close the Dark Shrine entropy fog appears around the player. 0 keeps the fog furthest away, 5 preserves the normal patched distance, and 10 brings the fog closest.");
        endlessDarkShrineFoundationPatchEnabled = newEntry(mgck, "EndlessDarkShrineFoundation",
                "Gives the Dark Shrine foundation a floor. Without it the world generator can fill air forever when a nearby chunk is not generated yet, which holds the server thread at full load with no crash and no log line.");
        mgckDarkShrineFoundationDepthLimit = newEntry(mgck, "DarkShrineFoundationDepthLimit", 20, 8, 128,
                "How far the Dark Shrine foundation can reach under the shrine, in blocks. The foundation starts 8 blocks under the shrine, so 20 gives 12 layers of fill.");

        comment(hlc, "You can disable/enable compatibility patches for Harvest Level Config here");
        excavationFocusHlcCompatibilityPatchEnabled = newEntry(hlc, "ExcavationFocusDiamondTools",
                "While the Excavation Focus magic is actively mining, treats it as a diamond/Thaumium-level pickaxe, axe, and shovel for Harvest Level Config and compatible tool checks. Physically mining with the wand itself remains equivalent to using an empty hand.");
        primalCrusherHlcCompatibilityPatchEnabled = newEntry(hlc, "PrimalCrusherTools",
                "Makes the Thaumcraft Primal Crusher correctly count as a level-5 pickaxe and shovel for blocks edited by Harvest Level Config");

        neighborDropsHlcCompatibilityPatchEnabled = newEntry(hlc, "NeighborDrops",
                "Prevents Harvest Level Config from clearing drops from attached blocks when they break before the block being harvested");

        netherQuartzHlcCompatibilityPatchEnabled = newEntry(hlc, "NetherQuartzOverrideDrops",
                "Prevents duplicate Nether Quartz Ore drops with Nether Ores quartz override while keeping Harvest Level Config mining requirements");

        comment(fld, "You can disable/enable compatibility patches for Fast Leaf Decay here");
        thaumcraftMagicalLeavesFastDecayPatchEnabled = newEntry(fld, "ThaumcraftMagicalLeaves",
                "Makes Greatwood and Silverwood leaves use Fast Leaf Decay's configured decay speed");
        taintedMagicWarpwoodLeavesFastDecayPatchEnabled = newEntry(fld, "TaintedMagicWarpwoodLeaves",
                "Makes Tainted Magic Warpwood leaves use Fast Leaf Decay's configured decay speed");

        comment(tcon, "You can disable/enable compatibility patches for Thaumic Concilium here");
        thaumaturgeWitcheryGuardNonAggressionPatchEnabled = newEntry(tcon, "WitcheryGuardNonAggression",
                "Stops Thaumic Concilium Thaumaturges and Witchery Village Guards from fighting each other");
        hideVengefulGolemAggroMessage = newEntry(tcon, "HideVengefulGolemAggroMessage", false,
                "Hides the Vengeful Golem's combat taunts in chat. Set on the server for multiplayer.");

        comment(witchery, "You can disable/enable bug patches for Witchery here");
        witcheryRaiseLandBedrockProtectionPatchEnabled = newEntry(witchery, "RaiseLandBedrockProtection",
                "Prevents the Raise Land brew from moving or duplicating bedrock while preserving its normal behaviour for other blocks");

        comment(gravestone, "You can disable/enable bug patches for Gravestone here");
        deathNoteKeepInventoryPatchEnabled = newEntry(gravestone, "DeathNoteFollowsConfig",
                "Makes the death note follow the \"enable_death_note\" entry of Gravestone while the keepInventory game rule is on. Without it the mod gives a note after every death, whatever that entry holds.");
        gravestoneHungryNodeProtection = newEntry(gravestone, "HungryNodeProtection",
                "Prevents Thaumcraft Hungry Nodes from breaking Gravestone graves while leaving normal mining unchanged");

        comment(tc4, "You can disable/enable bug patches for Thaumcraft 4 here");
        boneBowResearchPatchEnabled = newEntry(tc4,"HiddenBoneBowResearch",
                "Removes the hidden property of the research -> it will be unlocked when the player discover the Telum aspect");
        golemLumberCoreWoodHardnessPatchEnabled = newEntry(tc4, "GolemLumberBlockHardness",
                "This patches the issue when Golem with Lumber core cannot drop wood blocks that are too hard to be broken by hand (compatible with HLC)");
        nullResearchParentsPatchEnabled = newEntry(tc4, "NullResearchParentsPatchedEnabled", false,
                "Special tweak that will replace any parents/parentsHidden that are Null with an empty array, iterating on all researches registered");
        thaumonomiconRecipeLightingPatchEnabled = newEntry(tc4, "ThaumonomiconRecipeLighting",
                "Corrects dark 3D item models on Thaumonomicon recipe pages");
        eldritchRingLakeProtectionPatchEnabled = newEntry(tc4, "EldritchRingLakeProtection",
                "Prevents vanilla lakes from generating through existing Eldritch Rings");
        shamblingHuskItemDropsPatchEnabled = newEntry(tc4, "ShamblingHuskItemDrops",
                "Restores guaranteed-drop equipment carried by Shambling Husks when they die, without changing normal armour drops");

        comment(tb, "You can disable/enable bug patches for Thaumcraft 4 here");
        missingPrereqs_ThaumiumBracelet = newEntry(tb,"MissingPrereqs_ThaumiumBracelet",
                "Adds the missing prereq(s) for the \"Thaumium Bracelet\" research");
        missingPrereqs_VoidBracelet = newEntry(tb,"MissingPrereqs_VoidBracelet",
                "Adds the missing prereq(s) for the \"Void Bracelet\" research");
        missingPrereqs_VoidWandCore = newEntry(tb, "MissingPrereqs_VoidWandCore",
                "Adds the missing prereq(s) for the \"Void Wand Core\" research");
        entityDeconstructorPlayerCastPatchEnabled = newEntry(tb, "EntityDeconstructorPlayerCast",
                "Prevents the Entity Deconstructor from casting non-player entities to EntityPlayerMP");

        comment(tx, "You can disable/enable bug patches for Thaumic Exploration here");
        blackFloatingCandleRecipePatchEnabled = newEntry(tx, "BlackFloatingCandle",
                "This patches the crash caused by trying to craft a Black Floating Candle");

        oblivionJarHarvestPatchEnabled = newEntry(tx, "OblivionJarHarvest",
                "Allows the Oblivion Jar to be harvested and recovered instead of dropping nothing");

        comment(wg, "You can disable/enable bug patches for Witching Gadgets addon here");
        missingPrereqs_WitchingWearables = newEntry(wg, "MissingPrereqs_WitchingWearables",
                "Adds the missing prereq(s) for the \"Witching Wearables\" research");

        comment(tt, "You can disable/enable bug patches for Thaumic Tinkerer here");
        hideXPTalismanWisp = newEntry(tt, "HideXPTalismanWisp", false,
                "Hides the green wisp created when the Talisman of Withhold absorbs XP; XP collection and sound remain unchanged");
        elementalFireIgnoresDoFireTickPatchEnabled = newEntry(tt, "ElementalFireIgnoresDoFireTick",
                "Lets Thaumic Tinkerer's six elemental fires tick and transmute neighbor blocks when the doFireTick game rule is off. Vanilla fire is unchanged.");

        comment(th, "You can disable/enable compatibility patches for Thaumic Horizons here");
        alchemiteExplosionClaimProtectionPatchEnabled = newEntry(th, "AlchemiteExplosionClaimProtection",
                "Makes Alchemite explosions fire Forge's normal detonation event so claim and protection mods can filter affected blocks");

        comment(fm, "You can disable/enable compatibility patches for Forbidden Magic here");
        forbiddenMagicImpactClaimProtectionPatchEnabled = newEntry(fm, "ImpactClaimProtection",
                "Makes Impact 3x3 Chameleon tool mining respect Forge block-break protection events for every extra block");

        comment(sai, "You can disable/enable compatibility patches for Special AI here");
        specialAITamedHorsePatchEnabled = newEntry(sai, "TamedHorseNonAggression",
                "Prevents tamed horses with Special AI attack tasks from targeting and attacking other entities");
        specialAIShamblingHuskBlacklistPatchEnabled = newEntry(sai, "ShamblingHuskBlacklist",
                "Prevents Special AI from applying extra behaviours to Thaumcraft Shambling Husks");

        madThaumaturgeMountingPatchEnabled = newEntry("Thaumic-Concilium", "MadThaumaturgeMounting",
                "Prevents Mad Thaumaturges from mounting and riding their attack targets");
    }
}
