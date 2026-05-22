package com.magistumod.entity;

public enum EnumFactions {
	UNDEFINED,
	// Allied Faction
	USA,
	BRITAIN,
	SOVIET,
	// Axis Faction
	GERMANY,
	ITALY,
	JAPAN;

	/**
	 * Get faction from string name
	 */
	public static EnumFactions getFaction(String s) {
		if (s == null) return UNDEFINED;
		
		switch (s.toUpperCase()) {
			case "USA":
				return USA;
			case "BRITAIN":
				return BRITAIN;
			case "SOVIET":
				return SOVIET;
			case "GERMANY":
				return GERMANY;
			case "ITALY":
				return ITALY;
			case "JAPAN":
				return JAPAN;
			default:
				return UNDEFINED;
		}
	}

	/**
	 * Check if this faction is allied with another
	 */
	public boolean isAlliedWith(EnumFactions other) {
		if (other == null || this == UNDEFINED || other == UNDEFINED)
			return false;
		
		return this.isAlliedFaction() == other.isAlliedFaction() && this != other;
	}

	/**
	 * Check if this faction is part of the Allied coalition (USA, Britain, Soviet)
	 */
	public boolean isAlliedFaction() {
		return this == USA || this == BRITAIN || this == SOVIET;
	}

	/**
	 * Check if this faction is part of the Axis coalition (Germany, Italy, Japan)
	 */
	public boolean isAxisFaction() {
		return this == GERMANY || this == ITALY || this == JAPAN;
	}

	/**
	 * Check if this faction is an enemy of another
	 */
	public boolean isEnemyOf(EnumFactions other) {
		if (other == null || this == UNDEFINED || other == UNDEFINED)
			return false;
		
		boolean thisIsAllied = this.isAlliedFaction();
		boolean otherIsAllied = other.isAlliedFaction();
		
		return (thisIsAllied && other.isAxisFaction()) || (!thisIsAllied && other.isAlliedFaction());
	}
}
