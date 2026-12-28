package net.egorplaytv.caf.datagen;

import com.simibubi.create.AllItems;
import net.egorplaytv.caf.CreateAndFood;
import net.egorplaytv.caf.block.CAFBlocks;
import net.egorplaytv.caf.item.CAFItems;
import net.egorplaytv.caf.util.CAFTags;
import net.minecraft.core.Registry;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.tags.*;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.data.ExistingFileHelper;
import vectorwing.farmersdelight.common.tag.ModTags;

public class CAFItemTagsProvider extends TagsProvider<Item> {
    public CAFItemTagsProvider(DataGenerator pGenerator, ExistingFileHelper existingFileHelper) {
        super(pGenerator, Registry.ITEM, CreateAndFood.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags() {
        // Minecraft Tags
        this.tag(CAFTags.Items.DEAD_CORALS)
                .add(Items.DEAD_BRAIN_CORAL).add(Items.DEAD_BUBBLE_CORAL)
                .add(Items.DEAD_FIRE_CORAL).add(Items.DEAD_HORN_CORAL)
                .add(Items.DEAD_TUBE_CORAL).add(Items.DEAD_BRAIN_CORAL_FAN)
                .add(Items.DEAD_BUBBLE_CORAL_FAN).add(Items.DEAD_FIRE_CORAL_FAN)
                .add(Items.DEAD_HORN_CORAL_FAN).add(Items.DEAD_TUBE_CORAL_FAN);
        this.tag(ItemTags.DOORS).add(CAFBlocks.ALMOND_DOOR.get().asItem()).add(CAFBlocks.STEEL_DOOR.get().asItem());
        this.tag(CAFTags.Items.FENCE_GATES).add(CAFBlocks.ALMOND_FENCE_GATE.get().asItem());
        this.tag(ItemTags.FOX_FOOD).addTag(CAFTags.Items.BERRIES);
        this.tag(ItemTags.LEAVES).add(CAFBlocks.ALMOND_LEAVES.get().asItem());
        this.tag(ItemTags.LOGS_THAT_BURN).addTag(CAFTags.Items.ALMOND_LOGS);
        this.tag(ItemTags.PLANKS).add(CAFBlocks.ALMOND_PLANKS.get().asItem());
        this.tag(ItemTags.SAPLINGS).add(CAFBlocks.ALMOND_SAPLING.get().asItem());
        this.tag(ItemTags.SIGNS).add(CAFBlocks.ALMOND_SIGN.get().asItem());
        this.tag(ItemTags.WOODEN_BUTTONS).add(CAFBlocks.ALMOND_BUTTON.get().asItem());
        this.tag(ItemTags.WOODEN_DOORS).add(CAFBlocks.ALMOND_DOOR.get().asItem());
        this.tag(ItemTags.WOODEN_FENCES).add(CAFBlocks.ALMOND_FENCE.get().asItem());
        this.tag(ItemTags.WOODEN_PRESSURE_PLATES).add(CAFBlocks.ALMOND_PRESSURE_PLATE.get().asItem());
        this.tag(ItemTags.WOODEN_SLABS).add(CAFBlocks.ALMOND_SLAB.get().asItem());
        this.tag(ItemTags.WOODEN_STAIRS).add(CAFBlocks.ALMOND_STAIRS.get().asItem());
        this.tag(ItemTags.WOODEN_TRAPDOORS).add(CAFBlocks.ALMOND_TRAPDOOR.get().asItem());
        this.tag(Tags.Items.BARRELS_WOODEN).addTag(CAFTags.Items.BARRELS);
        this.tag(Tags.Items.CROPS).addTag(CAFTags.Items.CROPS_RICE).addTag(CAFTags.Items.CROPS_RYE);
        this.tag(CAFTags.Items.CHAINS)
                .addTag(CAFTags.Items.CHAINS_IRON).addTag(CAFTags.Items.CHAINS_SOUL)
                .addTag(CAFTags.Items.CHAINS_STEEL);
        this.tag(CAFTags.Items.DUSTS)
                .addTag(CAFTags.Items.DUSTS_COAL).addTag(CAFTags.Items.DUSTS_IRON)
                .addTag(CAFTags.Items.DUSTS_STEEL);
        this.tag(CAFTags.Items.INGOTS)
                .addTag(CAFTags.Items.INGOTS_COPPER).addTag(CAFTags.Items.INGOTS_GOLD)
                .addTag(CAFTags.Items.INGOTS_IRON).addTag(CAFTags.Items.INGOTS_NETHERITE)
                .addTag(CAFTags.Items.INGOTS_STEEL).addTag(CAFTags.Items.INGOTS_TANTALUM)
                .addTag(CAFTags.Items.INGOTS_TUNGSTEN).addTag(CAFTags.Items.INGOTS_ALUMINUM)
                .addTag(CAFTags.Items.INGOTS_LEAD).addTag(CAFTags.Items.INGOTS_NICKEL)
                .addTag(CAFTags.Items.INGOTS_OSMIUM).addTag(CAFTags.Items.INGOTS_SILVER)
                .addTag(CAFTags.Items.INGOTS_TIN).addTag(CAFTags.Items.INGOTS_URANIUM)
                .addTag(CAFTags.Items.INGOTS_BRONZE).addTag(CAFTags.Items.INGOTS_CONSTANTAN)
                .addTag(CAFTags.Items.INGOTS_ELECTRUM).addTag(CAFTags.Items.INGOTS_INVAR);
//                .addTag(CAFTags.Items.INGOTS_BRASS).addTag(CAFTags.Items.INGOTS_ZINC);
        this.tag(CAFTags.Items.NUGGETS)
                .addTag(CAFTags.Items.NUGGETS_COPPER).addTag(CAFTags.Items.NUGGETS_GOLD)
                .addTag(CAFTags.Items.NUGGETS_IRON).addTag(CAFTags.Items.NUGGETS_STEEL)
                .addTag(CAFTags.Items.NUGGETS_TANTALUM).addTag(CAFTags.Items.NUGGETS_TUNGSTEN)
                .addTag(CAFTags.Items.NUGGETS_ALUMINUM).addTag(CAFTags.Items.NUGGETS_LEAD)
                .addTag(CAFTags.Items.NUGGETS_NICKEL).addTag(CAFTags.Items.NUGGETS_OSMIUM)
                .addTag(CAFTags.Items.NUGGETS_SILVER).addTag(CAFTags.Items.NUGGETS_TIN)
                .addTag(CAFTags.Items.NUGGETS_URANIUM).addTag(CAFTags.Items.NUGGETS_BRONZE)
                .addTag(CAFTags.Items.NUGGETS_CONSTANTAN).addTag(CAFTags.Items.NUGGETS_ELECTRUM)
                .addTag(CAFTags.Items.NUGGETS_INVAR);
//                .addTag(CAFTags.Items.NUGGETS_BRASS).addTag(CAFTags.Items.NUGGETS_ZINC);
        this.tag(CAFTags.Items.PLATES).addTag(CAFTags.Items.PLATES_BRASS).addTag(CAFTags.Items.PLATES_STEEL);
        this.tag(CAFTags.Items.SMALL_BASE).addTag(CAFTags.Items.SMALL_BASE_CHOCOLATE).addTag(CAFTags.Items.SMALL_BASE_HONEY);
        this.tag(CAFTags.Items.STRIPPED_LOGS).add(CAFBlocks.STRIPPED_ALMOND_LOG.get().asItem());
        this.tag(CAFTags.Items.STRIPPED_WOOD).add(CAFBlocks.STRIPPED_ALMOND_WOOD.get().asItem());
        this.tag(CAFTags.Items.TONGS).addTag(CAFTags.Items.TONGS_WOOD);
        this.tag(CAFTags.Items.TOOLS).addTag(CAFTags.Items.TOOLS_KNIVES);
        this.tag(CAFTags.Items.TORCHES).addTag(CAFTags.Items.TORCHES_SOUL).addTag(CAFTags.Items.TORCHES_TORCH);

        // Create And Food Tags
        this.tag(CAFTags.Items.ALMOND_LOGS)
                .add(CAFBlocks.ALMOND_WOOD.get().asItem()).add(CAFBlocks.ALMOND_LOG.get().asItem())
                .add(CAFBlocks.STRIPPED_ALMOND_WOOD.get().asItem()).add(CAFBlocks.STRIPPED_ALMOND_LOG.get().asItem());
        this.tag(CAFTags.Items.BARRELS)
                .add(CAFBlocks.ACACIA_BARREL.get().asItem()).add(CAFBlocks.ALMOND_BARREL.get().asItem())
                .add(CAFBlocks.BIRCH_BARREL.get().asItem()).add(CAFBlocks.CRIMSON_BARREL.get().asItem())
                .add(CAFBlocks.DARK_OAK_BARREL.get().asItem()).add(CAFBlocks.JUNGLE_BARREL.get().asItem())
                .add(CAFBlocks.OAK_BARREL.get().asItem()).add(CAFBlocks.SPRUCE_BARREL.get().asItem())
                .add(CAFBlocks.WARPED_BARREL.get().asItem());
        this.tag(CAFTags.Items.MOD_BERRIES)
                .add(CAFItems.BLUEBERRY.get()).add(CAFItems.CRANBERRY.get())
                .add(CAFItems.BLUE_GRAPE.get()).add(CAFItems.GREEN_GRAPE.get())
                .add(CAFItems.PURPLE_GRAPE.get()).add(CAFItems.RED_GRAPE.get())
                .add(CAFItems.SWEET_BERRIES.get());
        this.tag(CAFTags.Items.BERRIES).addTag(CAFTags.Items.MOD_BERRIES);
        this.tag(CAFTags.Items.CREATIVE_FUEL).add(AllItems.CREATIVE_BLAZE_CAKE.get());
        this.tag(CAFTags.Items.CUTTING_BOARDS)
                .add(CAFBlocks.ACACIA_CUTTING_BOARD.get().asItem()).add(CAFBlocks.ALMOND_CUTTING_BOARD.get().asItem())
                .add(CAFBlocks.BIRCH_CUTTING_BOARD.get().asItem()).add(CAFBlocks.CRIMSON_CUTTING_BOARD.get().asItem())
                .add(CAFBlocks.DARK_OAK_CUTTING_BOARD.get().asItem()).add(CAFBlocks.JUNGLE_CUTTING_BOARD.get().asItem())
                .add(CAFBlocks.OAK_CUTTING_BOARD.get().asItem()).add(CAFBlocks.SPRUCE_CUTTING_BOARD.get().asItem())
                .add(CAFBlocks.WARPED_CUTTING_BOARD.get().asItem());
        this.tag(CAFTags.Items.EGG).add(Items.EGG);
        this.tag(CAFTags.Items.SPAWN_EGGS)
                .add(Items.AXOLOTL_SPAWN_EGG).add(Items.BAT_SPAWN_EGG)
                .add(Items.BEE_SPAWN_EGG).add(Items.BLAZE_SPAWN_EGG)
                .add(Items.CAT_SPAWN_EGG).add(Items.CAVE_SPIDER_SPAWN_EGG)
                .add(Items.CHICKEN_SPAWN_EGG).add(Items.COD_SPAWN_EGG)
                .add(Items.COW_SPAWN_EGG).add(Items.CREEPER_SPAWN_EGG)
                .add(Items.DOLPHIN_SPAWN_EGG).add(Items.DONKEY_SPAWN_EGG)
                .add(Items.DROWNED_SPAWN_EGG).add(Items.ELDER_GUARDIAN_SPAWN_EGG)
                .add(Items.ENDERMAN_SPAWN_EGG).add(Items.ENDERMITE_SPAWN_EGG)
                .add(Items.EVOKER_SPAWN_EGG).add(Items.FOX_SPAWN_EGG)
                .add(Items.GHAST_SPAWN_EGG).add(Items.GLOW_SQUID_SPAWN_EGG)
                .add(Items.GOAT_SPAWN_EGG).add(Items.GUARDIAN_SPAWN_EGG)
                .add(Items.HOGLIN_SPAWN_EGG).add(Items.HORSE_SPAWN_EGG)
                .add(Items.HUSK_SPAWN_EGG).add(Items.LLAMA_SPAWN_EGG)
                .add(Items.MAGMA_CUBE_SPAWN_EGG).add(Items.MOOSHROOM_SPAWN_EGG)
                .add(Items.MULE_SPAWN_EGG).add(Items.OCELOT_SPAWN_EGG)
                .add(Items.PANDA_SPAWN_EGG).add(Items.PARROT_SPAWN_EGG)
                .add(Items.PHANTOM_SPAWN_EGG).add(Items.PIG_SPAWN_EGG)
                .add(Items.PIGLIN_SPAWN_EGG).add(Items.PIGLIN_BRUTE_SPAWN_EGG)
                .add(Items.PILLAGER_SPAWN_EGG).add(Items.POLAR_BEAR_SPAWN_EGG)
                .add(Items.PUFFERFISH_SPAWN_EGG).add(Items.RABBIT_SPAWN_EGG)
                .add(Items.RAVAGER_SPAWN_EGG).add(Items.SALMON_SPAWN_EGG)
                .add(Items.SHEEP_SPAWN_EGG).add(Items.SHULKER_SPAWN_EGG)
                .add(Items.SILVERFISH_SPAWN_EGG).add(Items.SKELETON_SPAWN_EGG)
                .add(Items.SKELETON_HORSE_SPAWN_EGG).add(Items.SLIME_SPAWN_EGG)
                .add(Items.SPIDER_SPAWN_EGG).add(Items.SQUID_SPAWN_EGG)
                .add(Items.STRAY_SPAWN_EGG).add(Items.STRIDER_SPAWN_EGG)
                .add(Items.TRADER_LLAMA_SPAWN_EGG).add(Items.TROPICAL_FISH_SPAWN_EGG)
                .add(Items.TURTLE_SPAWN_EGG).add(Items.VEX_SPAWN_EGG)
                .add(Items.VILLAGER_SPAWN_EGG).add(Items.VINDICATOR_SPAWN_EGG)
                .add(Items.WANDERING_TRADER_SPAWN_EGG).add(Items.WITCH_SPAWN_EGG)
                .add(Items.WITHER_SKELETON_SPAWN_EGG).add(Items.WOLF_SPAWN_EGG)
                .add(Items.ZOGLIN_SPAWN_EGG).add(Items.ZOMBIE_SPAWN_EGG)
                .add(Items.ZOMBIE_HORSE_SPAWN_EGG).add(Items.ZOMBIE_VILLAGER_SPAWN_EGG)
                .add(Items.ZOMBIFIED_PIGLIN_SPAWN_EGG);
        this.tag(CAFTags.Items.TURTLE_EGG).add(Items.TURTLE_EGG);
        this.tag(CAFTags.Items.EGGS).addTag(CAFTags.Items.EGG).addTag(CAFTags.Items.SPAWN_EGGS).addTag(CAFTags.Items.TURTLE_EGG);
        this.tag(CAFTags.Items.FUEL_WOOD)
                .addTag(ItemTags.WOODEN_DOORS).addTag(ItemTags.WOODEN_BUTTONS)
                .addTag(ItemTags.WOODEN_FENCES).addTag(ItemTags.WOODEN_SLABS)
                .addTag(ItemTags.WOODEN_STAIRS).addTag(ItemTags.WOODEN_PRESSURE_PLATES)
                .addTag(ItemTags.WOODEN_TRAPDOORS).addTag(ItemTags.LOGS_THAT_BURN)
                .addTag(ItemTags.PLANKS).addTag(Tags.Items.FENCE_GATES)
                .addTag(ItemTags.SIGNS).addTag(ItemTags.BOATS)
                .addTag(Tags.Items.CHESTS_WOODEN).add(Items.LADDER)
                .add(Items.STICK).add(Items.BOWL)
                .add(Items.BOW).add(Items.WOODEN_AXE)
                .add(Items.WOODEN_HOE).add(Items.WOODEN_PICKAXE)
                .add(Items.WOODEN_SHOVEL).add(Items.WOODEN_SWORD)
                .add(Items.FISHING_ROD).addTag(ItemTags.SAPLINGS)
                .add(Items.BAMBOO).add(Items.DEAD_BUSH)
                .add(Items.SCAFFOLDING).addTag(Tags.Items.BOOKSHELVES)
                .add(Items.DRIED_KELP_BLOCK).add(Items.CRAFTING_TABLE)
                .add(Items.JUKEBOX).add(Items.LOOM)
                .add(Items.COMPOSTER).addTag(Tags.Items.BARRELS_WOODEN)
                .add(Items.CARTOGRAPHY_TABLE).add(Items.FLETCHING_TABLE)
                .add(Items.SMITHING_TABLE).add(Items.LECTERN)
                .add(Items.DAYLIGHT_DETECTOR).add(Items.NOTE_BLOCK);
        this.tag(CAFTags.Items.FUEL_WOOL)
                .addTag(ItemTags.BANNERS).addTag(ItemTags.WOOL)
                .addTag(ItemTags.CARPETS);
        this.tag(CAFTags.Items.FUEL_COAL)
                .addTag(ItemTags.COALS).addTag(CAFTags.Items.DUSTS_COAL)
                .add(Items.COAL_BLOCK).add(CAFItems.ALLOY_SOULS_NUGGET.get())
                .add(CAFItems.ALLOY_SOULS.get()).add(CAFItems.ALLOY_SOULS_INGOT.get())
                .add(CAFItems.ALLOY_SOULS_SHEET.get()).add(AllItems.BLAZE_CAKE.get());
        this.tag(CAFTags.Items.FUEL)
                .addTag(CAFTags.Items.FUEL_WOOD).addTag(CAFTags.Items.FUEL_WOOL)
                .addTag(CAFTags.Items.FUEL_COAL).addTag(CAFTags.Items.CREATIVE_FUEL);
        this.tag(CAFTags.Items.GRAPES_RED_JUICE)
                .add(CAFItems.BLUE_GRAPE.get()).add(CAFItems.PURPLE_GRAPE.get())
                .add(CAFItems.RED_GRAPE.get());
        this.tag(CAFTags.Items.GRAPES_WHITE_JUICE).add(CAFItems.GREEN_GRAPE.get());
        this.tag(CAFTags.Items.GRAPES).addTag(CAFTags.Items.GRAPES_RED_JUICE).addTag(CAFTags.Items.GRAPES_WHITE_JUICE);
        this.tag(CAFTags.Items.TERRACES)
                .add(CAFBlocks.ACACIA_TERRACE.get().asItem()).add(CAFBlocks.ACACIA_TERRACE_STAIRS.get().asItem())
                .add(CAFBlocks.ALMOND_TERRACE.get().asItem()).add(CAFBlocks.ALMOND_TERRACE_STAIRS.get().asItem())
                .add(CAFBlocks.BIRCH_TERRACE.get().asItem()).add(CAFBlocks.BIRCH_TERRACE_STAIRS.get().asItem())
                .add(CAFBlocks.CRIMSON_TERRACE.get().asItem()).add(CAFBlocks.CRIMSON_TERRACE_STAIRS.get().asItem())
                .add(CAFBlocks.DARK_OAK_TERRACE.get().asItem()).add(CAFBlocks.DARK_OAK_TERRACE_STAIRS.get().asItem())
                .add(CAFBlocks.JUNGLE_TERRACE.get().asItem()).add(CAFBlocks.JUNGLE_TERRACE_STAIRS.get().asItem())
                .add(CAFBlocks.OAK_TERRACE.get().asItem()).add(CAFBlocks.OAK_TERRACE_STAIRS.get().asItem())
                .add(CAFBlocks.SPRUCE_TERRACE.get().asItem()).add(CAFBlocks.SPRUCE_TERRACE_STAIRS.get().asItem())
                .add(CAFBlocks.WARPED_TERRACE.get().asItem()).add(CAFBlocks.WARPED_TERRACE_STAIRS.get().asItem());
        this.tag(CAFTags.Items.BANNER_PATTERNS)
                .add(Items.CREEPER_BANNER_PATTERN).add(Items.FLOWER_BANNER_PATTERN)
                .add(Items.GLOBE_BANNER_PATTERN).add(Items.MOJANG_BANNER_PATTERN)
                .add(Items.PIGLIN_BANNER_PATTERN).add(Items.SKULL_BANNER_PATTERN);
        this.tag(CAFTags.Items.BOTTLES).add(Items.POTION).add(Items.HONEY_BOTTLE);
        this.tag(CAFTags.Items.CROPS_RICE).add(CAFBlocks.RICE_CROP.get().asItem());
        this.tag(CAFTags.Items.CROPS_RYE).add(CAFBlocks.RYE_PLANT.get().asItem());
        this.tag(CAFTags.Items.CHAINS_IRON).add(Items.CHAIN);
        this.tag(CAFTags.Items.CHAINS_SOUL).add(CAFItems.TORN_SOUL_CHAIN.get());
        this.tag(CAFTags.Items.CHAINS_STEEL).add(CAFItems.STEEL_CHAIN.get());
        this.tag(CAFTags.Items.CUT_TOOLS).addTag(CAFTags.Items.TOOLS_KNIVES).add(Items.SHEARS);
        this.tag(CAFTags.Items.DUSTS_COAL).add(CAFItems.COAL_DUST.get());
        this.tag(CAFTags.Items.DUSTS_IRON).add(CAFItems.IRON_DUST.get());
        this.tag(CAFTags.Items.DUSTS_STEEL).add(CAFItems.STEEL_DUST.get());
        this.tag(CAFTags.Items.INGOTS_ALUMINUM).add(CAFItems.ALUMINUM_INGOT.get());
        this.tag(CAFTags.Items.INGOTS_COPPER).add(CAFItems.COPPER_INGOT.get());
        this.tag(CAFTags.Items.INGOTS_GOLD).add(CAFItems.GOLD_INGOT.get());
        this.tag(CAFTags.Items.INGOTS_LEAD).add(CAFItems.LEAD_INGOT.get());
        this.tag(CAFTags.Items.INGOTS_NICKEL).add(CAFItems.NICKEL_INGOT.get());
        this.tag(CAFTags.Items.INGOTS_OSMIUM).add(CAFItems.OSMIUM_INGOT.get());
        this.tag(CAFTags.Items.INGOTS_SILVER).add(CAFItems.SILVER_INGOT.get());
        this.tag(CAFTags.Items.INGOTS_TIN).add(CAFItems.TIN_INGOT.get());
        this.tag(CAFTags.Items.INGOTS_URANIUM).add(CAFItems.URANIUM_INGOT.get());
        this.tag(CAFTags.Items.INGOTS_BRONZE).add(CAFItems.BRONZE_INGOT.get());
        this.tag(CAFTags.Items.INGOTS_CONSTANTAN).add(CAFItems.CONSTANTAN_INGOT.get());
        this.tag(CAFTags.Items.INGOTS_ELECTRUM).add(CAFItems.ELECTRUM_INGOT.get());
        this.tag(CAFTags.Items.INGOTS_INVAR).add(CAFItems.INVAR_INGOT.get());
        this.tag(CAFTags.Items.INGOTS_IRON).add(CAFItems.IRON_INGOT.get());
        this.tag(CAFTags.Items.INGOTS_NETHERITE).add(CAFItems.NETHERITE_INGOT.get());
        this.tag(CAFTags.Items.INGOTS_STEEL).add(CAFItems.STEEL_INGOT.get());
        this.tag(CAFTags.Items.INGOTS_TANTALUM).add(CAFItems.TANTALUM_INGOT.get());
        this.tag(CAFTags.Items.INGOTS_TUNGSTEN).add(CAFItems.TUNGSTEN_INGOT.get());
        this.tag(CAFTags.Items.MACARONI)
                .add(CAFItems.MACARONI.get()).add(CAFItems.RED_MACARONI.get())
                .add(CAFItems.WHITE_MACARONI.get()).add(CAFItems.PINK_MACARONI.get());
        this.tag(CAFTags.Items.NUGGETS_ALUMINUM).add(CAFItems.ALUMINUM_NUGGET.get());
        this.tag(CAFTags.Items.NUGGETS_COPPER).add(CAFItems.COPPER_NUGGET.get());
        this.tag(CAFTags.Items.NUGGETS_GOLD).add(CAFItems.GOLD_NUGGET.get());
        this.tag(CAFTags.Items.NUGGETS_LEAD).add(CAFItems.LEAD_NUGGET.get());
        this.tag(CAFTags.Items.NUGGETS_NICKEL).add(CAFItems.NICKEL_NUGGET.get());
        this.tag(CAFTags.Items.NUGGETS_OSMIUM).add(CAFItems.OSMIUM_NUGGET.get());
        this.tag(CAFTags.Items.NUGGETS_SILVER).add(CAFItems.SILVER_NUGGET.get());
        this.tag(CAFTags.Items.NUGGETS_TIN).add(CAFItems.TIN_NUGGET.get());
        this.tag(CAFTags.Items.NUGGETS_URANIUM).add(CAFItems.URANIUM_NUGGET.get());
        this.tag(CAFTags.Items.NUGGETS_BRONZE).add(CAFItems.BRONZE_NUGGET.get());
        this.tag(CAFTags.Items.NUGGETS_CONSTANTAN).add(CAFItems.CONSTANTAN_NUGGET.get());
        this.tag(CAFTags.Items.NUGGETS_ELECTRUM).add(CAFItems.ELECTRUM_NUGGET.get());
        this.tag(CAFTags.Items.NUGGETS_INVAR).add(CAFItems.INVAR_NUGGET.get());
        this.tag(CAFTags.Items.NUGGETS_IRON).add(CAFItems.IRON_NUGGET.get());
        this.tag(CAFTags.Items.NUGGETS_STEEL).add(CAFItems.STEEL_NUGGET.get());
        this.tag(CAFTags.Items.NUGGETS_TANTALUM).add(CAFItems.TANTALUM_NUGGET.get());
        this.tag(CAFTags.Items.NUGGETS_TUNGSTEN).add(CAFItems.TUNGSTEN_NUGGET.get());
        this.tag(CAFTags.Items.PLATES_BRASS).add(CAFItems.GLOWING_BRASS_SHEET.get());
        this.tag(CAFTags.Items.PLATES_STEEL).add(CAFItems.STEEL_SHEET.get());
        this.tag(CAFTags.Items.SMALL_BASE_CHOCOLATE).add(CAFItems.SMALL_DOUGH_BASE_WHiH_CHOCOLATE.get());
        this.tag(CAFTags.Items.SMALL_BASE_HONEY).add(CAFItems.SMALL_DOUGH_BASE_WHiH_HONEY.get());
        this.tag(CAFTags.Items.TONGS_WOOD).add(Items.STICK);
        this.tag(CAFTags.Items.TOOLS_KNIVES).addTag(ModTags.KNIVES);
        this.tag(CAFTags.Items.TORCHES_SOUL).add(Items.SOUL_TORCH);
        this.tag(CAFTags.Items.TORCHES_TORCH).add(Items.TORCH);
        this.tag(CAFTags.Items.KEYS).addTag(CAFTags.Items.KEYS_ALUMINUM)
                .addTag(CAFTags.Items.KEYS_ANDESITE).addTag(CAFTags.Items.KEYS_BRASS)
                .addTag(CAFTags.Items.KEYS_BRONZE).addTag(CAFTags.Items.KEYS_COPPER)
                .addTag(CAFTags.Items.KEYS_GOLDEN).addTag(CAFTags.Items.KEYS_IRON)
                .addTag(CAFTags.Items.KEYS_SILVER).addTag(CAFTags.Items.KEYS_STEEL);
        this.tag(CAFTags.Items.KEYS_ALUMINUM).add(CAFItems.ALUMINUM_KEY.get());
        this.tag(CAFTags.Items.KEYS_ANDESITE).add(CAFItems.ANDESITE_KEY.get());
        this.tag(CAFTags.Items.KEYS_BRASS).add(CAFItems.BRASS_KEY.get());
        this.tag(CAFTags.Items.KEYS_BRONZE).add(CAFItems.BRONZE_KEY.get());
        this.tag(CAFTags.Items.KEYS_COPPER).add(CAFItems.COPPER_KEY.get());
        this.tag(CAFTags.Items.KEYS_GOLDEN).add(CAFItems.GOLDEN_KEY.get());
        this.tag(CAFTags.Items.KEYS_IRON).add(CAFItems.IRON_KEY.get());
        this.tag(CAFTags.Items.KEYS_SILVER).add(CAFItems.SILVER_KEY.get());
        this.tag(CAFTags.Items.KEYS_STEEL).add(CAFItems.STEEL_KEY.get());
        this.tag(CAFTags.Items.KEY_BLANKS).addTag(CAFTags.Items.KEY_BLANKS_ALUMINUM)
                .addTag(CAFTags.Items.KEY_BLANKS_ANDESITE).addTag(CAFTags.Items.KEY_BLANKS_BRASS)
                .addTag(CAFTags.Items.KEY_BLANKS_BRONZE).addTag(CAFTags.Items.KEY_BLANKS_COPPER)
                .addTag(CAFTags.Items.KEY_BLANKS_GOLDEN).addTag(CAFTags.Items.KEY_BLANKS_IRON)
                .addTag(CAFTags.Items.KEY_BLANKS_SILVER).addTag(CAFTags.Items.KEY_BLANKS_STEEL);
        this.tag(CAFTags.Items.KEY_BLANKS_ALUMINUM).add(CAFItems.ALUMINUM_KEY_BLANK.get());
        this.tag(CAFTags.Items.KEY_BLANKS_ANDESITE).add(CAFItems.ANDESITE_KEY_BLANK.get());
        this.tag(CAFTags.Items.KEY_BLANKS_BRASS).add(CAFItems.BRASS_KEY_BLANK.get());
        this.tag(CAFTags.Items.KEY_BLANKS_BRONZE).add(CAFItems.BRONZE_KEY_BLANK.get());
        this.tag(CAFTags.Items.KEY_BLANKS_COPPER).add(CAFItems.COPPER_KEY_BLANK.get());
        this.tag(CAFTags.Items.KEY_BLANKS_GOLDEN).add(CAFItems.GOLDEN_KEY_BLANK.get());
        this.tag(CAFTags.Items.KEY_BLANKS_IRON).add(CAFItems.IRON_KEY_BLANK.get());
        this.tag(CAFTags.Items.KEY_BLANKS_SILVER).add(CAFItems.SILVER_KEY_BLANK.get());
        this.tag(CAFTags.Items.KEY_BLANKS_STEEL).add(CAFItems.STEEL_KEY_BLANK.get());

    }

    @Override
    public String getName() {
        return "Create and Food Item Tags";
    }
}
