package net.egorplaytv.caf.block.praperties;

import net.egorplaytv.caf.block.custom.shingles.ShingleShape;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

public class CAFBlockStateProperties {
    public static final EnumProperty<ShingleShape> SHINGLE_SHAPE =
            EnumProperty.create("shape", ShingleShape.class);

    public static final EnumProperty<LanternAttachType> LANTERN_ATTACHMENT =
            EnumProperty.create("attachment", LanternAttachType.class);

    public static final EnumProperty<TerraceAttachType> TERRACE_ATTACHMENT =
            EnumProperty.create("attachment", TerraceAttachType.class);

    public static final EnumProperty<WorktableType> WORKTABLE_TYPE =
            EnumProperty.create("type", WorktableType.class);

    public static final int MAX_AGE_14 = 14;
    public static final IntegerProperty AGE_14 = IntegerProperty.create("age",0,14);

    public static final IntegerProperty COUNT = IntegerProperty.create("count", 0, 5);

    public static final BooleanProperty LOCKED = BooleanProperty.create("locked");

    public static final BooleanProperty ASSEMBLED = BooleanProperty.create("assembled");
    public static final IntegerProperty SLOT = IntegerProperty.create("slot", 0, 15);
}
