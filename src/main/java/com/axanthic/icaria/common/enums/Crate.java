package com.axanthic.icaria.common.enums;

import com.axanthic.icaria.annotation.MethodsReturnNonnullByDefault;
import com.axanthic.icaria.annotation.ParametersAreNonnullByDefault;

import net.minecraft.util.StringRepresentable;

@MethodsReturnNonnullByDefault
@ParametersAreNonnullByDefault

public enum Crate implements StringRepresentable {
	ANTHRACITE("anthracite"),
	EMPTY("empty"),
	FRUIT("fruit"),
	GRAINEL("grainel"),
	LIGNITE("lignite"),
	LOAM("loam"),
	NETHER_WART("nether_wart"),
	ORICHALCUM("orichalcum"),
	ROT("rot"),
	ROTTEN_FRUIT("rotten_fruit"),
	SILKSAND("silksand"),
	SPELT("spelt"),
	VEGETABLE("vegetable"),
	VINE_REED("vine_reed");

	public final String name;

	Crate(String pName) {
		this.name = pName;
	}

	@Override
	public String getSerializedName() {
		return this.name;
	}

	@Override
	public String toString() {
		return this.name;
	}
}
