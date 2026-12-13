package com.snakesteak.collectionlogpopupenhanced.rarity;

import com.snakesteak.collectionlogpopupenhanced.CollectionLogPopupEnhancedConfig;
import java.awt.Color;
import javax.inject.Inject;
import javax.inject.Singleton;
import net.runelite.client.config.ConfigManager;

/**
 * The panel colour for each tier: the Ground Items plugin's value colours, or this plugin's own when that is off.
 */
@Singleton
public class TierColours
{
	private final ConfigManager configManager;
	private final CollectionLogPopupEnhancedConfig config;

	@Inject
	public TierColours(ConfigManager configManager, CollectionLogPopupEnhancedConfig config)
	{
		this.configManager = configManager;
		this.config = config;
	}

	/**
	 * Read on every call, so a colour changed in either plugin applies on the next frame. Pets have
	 * no Ground Items equivalent and always keep this plugin's colour.
	 */
	public Color colourFor(RarityTier tier)
	{
		if (config.useGroundItemsColours() && tier != RarityTier.PET)
		{
			return groundItemsColour(groundItemsTierFor(tier));
		}
		switch (tier)
		{
			case UNCOMMON:
				return config.colourUncommonTier();
			case RARE:
				return config.colourRareTier();
			case VERY_RARE:
				return config.colourVeryRareTier();
			case PET:
				return config.colourPetTier();
			default:
				return config.colourCommonTier();
		}
	}

	// One step down, as the value cutoffs map them: medium is uncommon, so low is common.
	private static GroundItemsTier groundItemsTierFor(RarityTier tier)
	{
		switch (tier)
		{
			case UNCOMMON:
				return GroundItemsTier.MEDIUM;
			case RARE:
				return GroundItemsTier.HIGH;
			case VERY_RARE:
				return GroundItemsTier.INSANE;
			default:
				return GroundItemsTier.LOW;
		}
	}

	// An unset key reads null rather than that plugin's default.
	private Color groundItemsColour(GroundItemsTier tier)
	{
		Color colour = configManager.getConfiguration(GroundItemsTier.CONFIG_GROUP, tier.getColourKey(), Color.class);
		return colour != null ? colour : tier.getDefaultColour();
	}
}
