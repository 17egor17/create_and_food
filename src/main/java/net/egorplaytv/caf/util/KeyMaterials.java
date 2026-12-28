package net.egorplaytv.caf.util;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;

public enum KeyMaterials {
    ALUMINUM("aluminum", Metals.ALUMINUM),
    ANDESITE("andesite", Metals.ANDESITE_ALLOY),
    BRASS("brass", Metals.BRASS),
    BRONZE("bronze", Metals.BRONZE),
    COPPER("copper", Metals.COPPER),
    GOLD("gold", Metals.GOLD),
    IRON("iron", Metals.IRON),
    SILVER("silver", Metals.SILVER),
    STEEL("steel", Metals.STEEL)

    ;

    private final String material;
    private final Metals metal;

    KeyMaterials(String material, Metals metal) {
        this.material = material;
        this.metal = metal;
    }

    public Component getMaterial() {
        return TextUtils.getKeyMaterialTranslation(this.material).withStyle(ChatFormatting.GOLD);
    }

    public Metals getMetal() {
        return this.metal;
    }
}
