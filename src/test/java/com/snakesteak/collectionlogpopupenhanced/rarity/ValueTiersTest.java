package com.snakesteak.collectionlogpopupenhanced.rarity;

import com.snakesteak.collectionlogpopupenhanced.CollectionLogPopupEnhancedConfig;
import net.runelite.client.config.ConfigManager;
import org.junit.Test;

import static org.junit.Assert.assertArrayEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class ValueTiersTest
{
	private final ConfigManager configManager = mock(ConfigManager.class);

	private static CollectionLogPopupEnhancedConfig config(boolean useGroundItems)
	{
		return new CollectionLogPopupEnhancedConfig()
		{
			@Override
			public boolean useGroundItemsValueTiers()
			{
				return useGroundItems;
			}

			@Override
			public int valueUncommonThreshold()
			{
				return 5;
			}

			@Override
			public int valueRareThreshold()
			{
				return 50;
			}

			@Override
			public int valueVeryRareThreshold()
			{
				return 500;
			}
		};
	}

	@Test
	public void unsetGroundItemsFallsBackToItsDefaults()
	{
		ValueTiers tiers = new ValueTiers(configManager, config(true));
		assertArrayEquals(new int[]{100_000, 1_000_000, 10_000_000}, tiers.clogThresholds());
	}

	@Test
	public void customGroundItemsPricesAreUsed()
	{
		when(configManager.getConfiguration("grounditems", "mediumValuePrice", Integer.class)).thenReturn(200_000);
		when(configManager.getConfiguration("grounditems", "highValuePrice", Integer.class)).thenReturn(2_000_000);
		when(configManager.getConfiguration("grounditems", "insaneValuePrice", Integer.class)).thenReturn(20_000_000);
		ValueTiers tiers = new ValueTiers(configManager, config(true));
		assertArrayEquals(new int[]{200_000, 2_000_000, 20_000_000}, tiers.clogThresholds());
	}

	@Test
	public void toggleOffUsesOwnCutoffs()
	{
		when(configManager.getConfiguration("grounditems", "mediumValuePrice", Integer.class)).thenReturn(200_000);
		ValueTiers tiers = new ValueTiers(configManager, config(false));
		assertArrayEquals(new int[]{5, 50, 500}, tiers.clogThresholds());
	}
}
