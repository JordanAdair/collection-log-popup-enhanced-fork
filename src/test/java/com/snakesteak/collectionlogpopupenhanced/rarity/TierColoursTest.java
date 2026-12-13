package com.snakesteak.collectionlogpopupenhanced.rarity;

import com.snakesteak.collectionlogpopupenhanced.CollectionLogPopupEnhancedConfig;
import java.awt.Color;
import net.runelite.client.config.ConfigManager;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class TierColoursTest
{
	private final ConfigManager configManager = mock(ConfigManager.class);

	private static CollectionLogPopupEnhancedConfig config(boolean useGroundItems)
	{
		return new CollectionLogPopupEnhancedConfig()
		{
			@Override
			public boolean useGroundItemsColours()
			{
				return useGroundItems;
			}

			@Override
			public Color colourRareTier()
			{
				return Color.RED;
			}

			@Override
			public Color colourPetTier()
			{
				return Color.CYAN;
			}
		};
	}

	@Test
	public void toggleOffUsesOwnColours()
	{
		when(configManager.getConfiguration("grounditems", "highValueColor", Color.class)).thenReturn(Color.GREEN);
		TierColours colours = new TierColours(configManager, config(false));
		assertEquals(Color.RED, colours.colourFor(RarityTier.RARE));
	}

	@Test
	public void unsetGroundItemsColoursFallBackToItsDefaults()
	{
		TierColours colours = new TierColours(configManager, config(true));
		assertEquals(Color.decode("#66B2FF"), colours.colourFor(RarityTier.COMMON));
		assertEquals(Color.decode("#99FF99"), colours.colourFor(RarityTier.UNCOMMON));
		assertEquals(Color.decode("#FF9600"), colours.colourFor(RarityTier.RARE));
		assertEquals(Color.decode("#FF66B2"), colours.colourFor(RarityTier.VERY_RARE));
	}

	@Test
	public void customGroundItemsColoursAreUsed()
	{
		when(configManager.getConfiguration("grounditems", "insaneValueColor", Color.class)).thenReturn(Color.ORANGE);
		TierColours colours = new TierColours(configManager, config(true));
		assertEquals(Color.ORANGE, colours.colourFor(RarityTier.VERY_RARE));
	}

	// Ground Items has no pet colour, so the toggle never touches it.
	@Test
	public void petKeepsOwnColour()
	{
		TierColours colours = new TierColours(configManager, config(true));
		assertEquals(Color.CYAN, colours.colourFor(RarityTier.PET));
	}
}
