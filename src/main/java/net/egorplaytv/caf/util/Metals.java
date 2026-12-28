package net.egorplaytv.caf.util;

import net.egorplaytv.caf.units.degree.CAFDegreeUnits;

public enum Metals {
    DEFAULT(0),


    ALLOY_SOULS(1400F),
    ALUMINUM(660F),
    ANDESITE_ALLOY(1125F),
    BRASS(950F),
    BRONZE(1140F),
    CONSTANTAN(1260F),
    COPPER(1083.4F),
    ELECTRUM(960F),
    GOLD(1064.18F),
    INVAR(1425F),
    IRON(1538F),
    LEAD(327F),
    NETHERITE(3133F),
    NICKEL(1455F),
    OSMIUM(3030F),
    SILVER(961.93F),
    STEEL(1520F),
    TANTALUM(3020F),
    TIN(231.9F),
    TUNGSTEN(3420F),
    URANIUM(1135F),
    ZINC(420F)
    ;

    private final CAFDegreeUnits meltingPoint;

    Metals(float meltingPoint) {
        this.meltingPoint = new CAFDegreeUnits(meltingPoint);
    }

    public CAFDegreeUnits getMeltingPoint() {
        return this.meltingPoint;
    }
}
