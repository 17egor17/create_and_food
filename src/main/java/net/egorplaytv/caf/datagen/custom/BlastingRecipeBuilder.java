package net.egorplaytv.caf.datagen.custom;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.egorplaytv.caf.item.custom.MetalItem;
import net.egorplaytv.caf.recipe.MarbleFurnaceRecipe;
import net.minecraft.advancements.CriterionTriggerInstance;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraftforge.common.crafting.conditions.ICondition;
import net.minecraftforge.common.crafting.conditions.ModLoadedCondition;
import net.minecraftforge.common.crafting.conditions.NotCondition;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class BlastingRecipeBuilder implements RecipeBuilder {
    private final List<Ingredient> ingredients = Lists.newArrayList();
    private final Item result;
    private final List<Map.Entry<String, String>> stringValueNBT = Lists.newArrayList();
    private final List<Map.Entry<String, Float>> floatValueNBT = Lists.newArrayList();
    private final int count;
    private final int blastingTime;
    private final float blastingDeg;
    private final float experience;
    private final List<ICondition> recipeConditions = new ArrayList<>();

    public BlastingRecipeBuilder(Item result, int count, int time, float degree, float experience, boolean hasResultDegNBT) {
        this.result = result;
        this.count = count;
        this.blastingTime = time;
        this.blastingDeg = degree;
        this.experience = experience;
        if (hasResultDegNBT)
            this.addResultFValueNBT(Maps.immutableEntry("deg", (Math.round((degree - 50) * 100) / 100F)));
    }

    public static BlastingRecipeBuilder blastingRecipe(Item result, int count, int time, float degree, float experience, boolean hasResultDegNBT) {
        return new BlastingRecipeBuilder(result, count, time, degree, experience, hasResultDegNBT);
    }

    public static BlastingRecipeBuilder blastingRecipe(Item result, int count, int time, float degree, boolean hasResultDegNBT) {
        return new BlastingRecipeBuilder(result, count, time, degree, 0.0F, hasResultDegNBT);
    }

    public static BlastingRecipeBuilder blastingRecipe(Item result, int time, float degree, float experience, boolean hasResultDegNBT) {
        return new BlastingRecipeBuilder(result, 1, time, degree, experience, hasResultDegNBT);
    }

    public static BlastingRecipeBuilder blastingRecipe(Item result, int time, float degree, boolean hasResultDegNBT) {
        return new BlastingRecipeBuilder(result, 1, time, degree, 0.0F, hasResultDegNBT);
    }

    public static BlastingRecipeBuilder blastingRecipe(Item result, int count, boolean hasResultDegNBT) {
        return new BlastingRecipeBuilder(result, count, 200, 100, 0.0F, hasResultDegNBT);
    }

    public static BlastingRecipeBuilder blastingRecipe(Item result, boolean hasResultDegNBT) {
        return new BlastingRecipeBuilder(result, 1, 200, 100, 0.0F, hasResultDegNBT);
    }

    public static BlastingRecipeBuilder blastingRecipe(Item result, int count, int time, float degree, float experience) {
        return new BlastingRecipeBuilder(result, count, time, degree, experience, result instanceof MetalItem);
    }

    public static BlastingRecipeBuilder blastingRecipe(Item result, int count, int time, float degree) {
        return new BlastingRecipeBuilder(result, count, time, degree, 0.0F, result instanceof MetalItem);
    }

    public static BlastingRecipeBuilder blastingRecipe(Item result, int time, float degree, float experience) {
        return new BlastingRecipeBuilder(result, 1, time, degree, experience, result instanceof MetalItem);
    }

    public static BlastingRecipeBuilder blastingRecipe(Item result, int time, float degree) {
        return new BlastingRecipeBuilder(result, 1, time, degree, 0.0F, result instanceof MetalItem);
    }

    public static BlastingRecipeBuilder blastingRecipe(Item result, int count) {
        return new BlastingRecipeBuilder(result, count, 200, 100, 0.0F, result instanceof MetalItem);
    }

    public static BlastingRecipeBuilder blastingRecipe(Item result) {
        return new BlastingRecipeBuilder(result, 1, 200, 100, 0.0F, result instanceof MetalItem);
    }

    public BlastingRecipeBuilder addResultFValueNBT(Map.Entry<String, Float> nbt) {
        this.floatValueNBT.add(nbt);
        return this;
    }

    public BlastingRecipeBuilder addResultFValueNBT(Map.Entry<String, Float>... nbt) {
        this.floatValueNBT.addAll(Arrays.asList(nbt));
        return this;
    }

    public BlastingRecipeBuilder addResultSValueNBT(Map.Entry<String, String> nbt) {
        this.stringValueNBT.add(nbt);
        return this;
    }

    public BlastingRecipeBuilder addResultSValueNBT(Map.Entry<String, String>... nbt) {
        this.stringValueNBT.addAll(Arrays.asList(nbt));
        return this;
    }


    public BlastingRecipeBuilder addIngredient(TagKey<Item> tagIn) {
        return this.addIngredient(Ingredient.of(tagIn));
    }

    public BlastingRecipeBuilder addIngredient(ItemLike itemIn) {
        return this.addIngredient((ItemLike)itemIn, 1);
    }

    public BlastingRecipeBuilder addIngredient(ItemLike itemIn, int quantity) {
        for(int i = 0; i < quantity; ++i) {
            this.addIngredient(Ingredient.of(new ItemLike[]{itemIn}));
        }

        return this;
    }

    public BlastingRecipeBuilder addIngredient(Ingredient ingredientIn) {
        return this.addIngredient((Ingredient)ingredientIn, 1);
    }

    public BlastingRecipeBuilder addIngredient(Ingredient ingredientIn, int quantity) {
        for(int i = 0; i < quantity; ++i) {
            this.ingredients.add(ingredientIn);
        }

        return this;
    }

    public BlastingRecipeBuilder whenModLoaded(String modid) {
        withCondition(new ModLoadedCondition(modid));
        return this;
    }

    public BlastingRecipeBuilder whenModMissing(String modid) {
        withCondition(new NotCondition(new ModLoadedCondition(modid)));
        return this;
    }

    public BlastingRecipeBuilder withCondition(ICondition condition) {
        this.recipeConditions.add(condition);
        return this;
    }


    @Override
    public RecipeBuilder unlockedBy(String pCriterionName, CriterionTriggerInstance pCriterionTrigger) {
        return null;
    }

    @Override
    public RecipeBuilder group(@Nullable String pGroupName) {
        return this;
    }

    @Override
    public Item getResult() {
        return result;
    }

    @Override
    public void save(Consumer<FinishedRecipe> pFinishedRecipeConsumer, ResourceLocation pRecipeId) {
        pFinishedRecipeConsumer.accept(new BlastingRecipeBuilder.Result(pRecipeId, this.result, this.floatValueNBT, this.stringValueNBT, this.count, this.blastingTime,
                this.blastingDeg, this.experience, this.ingredients, this.recipeConditions));
    }

    public static class Result implements FinishedRecipe {
        private final ResourceLocation id;
        private final List<Ingredient> ingredients;
        private final Item result;
        private final List<Map.Entry<String, String>> stringValueNBT;
        private final List<Map.Entry<String, Float>> floatValueNBT;
        private final int count;
        private int blastingTime;
        private float blastingDeg;
        private final float experience;
        private final List<ICondition> recipeConditions;

        public Result(ResourceLocation pId, Item pResult, List<Map.Entry<String, Float>> floatNBT, List<Map.Entry<String, String>> stringNBT, int pCount, int pTime, float pDeg, float pExperience,
                      List<Ingredient> ingredients, List<ICondition> recipeConditions) {
            this.id = pId;
            this.result = pResult;
            this.stringValueNBT = stringNBT;
            this.floatValueNBT = floatNBT;
            this.count = pCount;
            this.blastingTime = pTime;
            this.blastingDeg = pDeg;
            this.experience = pExperience;
            this.ingredients = ingredients;
            this.recipeConditions = recipeConditions;
        }

        @Override
        public void serializeRecipeData(JsonObject pJson) {
            JsonArray jsonarray = new JsonArray();

            for (int i = 0; i < ingredients.size(); ++i) {
                Ingredient ingredient = ingredients.get(i);
                if (!ingredients.isEmpty()) {
                jsonarray.add(ingredient.toJson());
                }
            }
            pJson.add("ingredients", jsonarray);
            JsonObject jsonobject = new JsonObject();
            jsonobject.addProperty("item", this.result.getRegistryName().toString());
            if (this.count > 1) {
                jsonobject.addProperty("count", this.count);
            }
            if (!this.stringValueNBT.isEmpty())
                for (int j = 0; j <= (this.stringValueNBT.size() - 1); j++) {
                    JsonObject nbt = new JsonObject();
                    nbt.addProperty(this.stringValueNBT.get(j).getKey(), this.stringValueNBT.get(j).getValue());
                    jsonobject.add("nbt", nbt);
                }
            if (!this.floatValueNBT.isEmpty())
                for (int j = 0; j <= (this.floatValueNBT.size() - 1); j++) {
                    JsonObject nbt = new JsonObject();
                    nbt.addProperty(this.floatValueNBT.get(j).getKey(), this.floatValueNBT.get(j).getValue());
                    jsonobject.add("nbt", nbt);
                }
            pJson.add("result", jsonobject);
            if (this.blastingTime >= 200) {
                pJson.addProperty("comment_time", "min 200 time");
                pJson.addProperty("time", this.blastingTime);
            } else {
                this.blastingTime = 200;
                pJson.addProperty("comment_time", "min 200 time");
                pJson.addProperty("time", this.blastingTime);
            }
            if (this.blastingDeg >= 100 && this.blastingDeg <= 5000) {
                pJson.addProperty("comment", "min 100 deg, max 5000 deg");
                pJson.addProperty("degree", this.blastingDeg);
            } else if (this.blastingDeg > 5000){
                this.blastingDeg = 5000;
                pJson.addProperty("comment", "min 100 deg, max 5000 deg");
                pJson.addProperty("degree", this.blastingDeg);
            } else {
                this.blastingDeg = 100;
                pJson.addProperty("comment", "min 100 deg, max 5000 deg");
                pJson.addProperty("degree", this.blastingDeg);
            }
            if (this.experience > 0.0F) {
                pJson.addProperty("experience", this.experience);
            }

            if (!this.recipeConditions.isEmpty()) {
                JsonArray conds = new JsonArray();
                this.recipeConditions.forEach(c -> conds.add(CraftingHelper.serialize(c)));
                pJson.add("conditions", conds);
            }

        }

        @Override
        public ResourceLocation getId() {
            return this.id;
        }

        @Override
        public RecipeSerializer<?> getType() {
            return MarbleFurnaceRecipe.Serializer.INSTANCE;
        }

        @javax.annotation.Nullable
        public JsonObject serializeAdvancement() {
            return null;
        }

        @javax.annotation.Nullable
        public ResourceLocation getAdvancementId() {
            return null;
        }
    }

}
