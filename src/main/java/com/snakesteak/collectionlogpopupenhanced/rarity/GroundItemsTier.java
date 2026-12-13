package com.snakesteak.collectionlogpopupenhanced.rarity;

import java.awt.Color;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * The Ground Items plugin's value tiers, with that plugin's config keys and defaults for each.
 */
@Getter
@RequiredArgsConstructor
public enum GroundItemsTier
{
	LOW("lowValuePrice", 20_000, "lowValueColor", Color.decode("#66B2FF")),
	MEDIUM("mediumValuePrice", 100_000, "mediumValueColor", Color.decode("#99FF99")),
	HIGH("highValuePrice", 1_000_000, "highValueColor", Color.decode("#FF9600")),
	INSANE("insaneValuePrice", 10_000_000, "insaneValueColor", Color.decode("#FF66B2"));

	// GroundItemsConfig's group, keys and defaults, verified against client 1.13.9.
	static final String CONFIG_GROUP = "grounditems";

	private final String priceKey;
	private final int defaultPrice;
	private final String colourKey;
	private final Color defaultColour;
}
