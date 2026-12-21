package com.snakesteak.collectionlogpopupenhanced.sound;

import static org.junit.Assert.assertEquals;
import com.snakesteak.collectionlogpopupenhanced.rarity.RarityTier;
import org.junit.Test;

public class SoundManagerTest
{
	@Test
	public void uniquePerTierPlaysEachTiersOwnSound()
	{
		assertEquals("common.wav", SoundManager.filenameFor(RarityTier.COMMON, SoundChoice.UNIQUE));
		assertEquals("uncommon.wav", SoundManager.filenameFor(RarityTier.UNCOMMON, SoundChoice.UNIQUE));
		assertEquals("rare.wav", SoundManager.filenameFor(RarityTier.RARE, SoundChoice.UNIQUE));
		assertEquals("very_rare.wav", SoundManager.filenameFor(RarityTier.VERY_RARE, SoundChoice.UNIQUE));
		assertEquals("pet.wav", SoundManager.filenameFor(RarityTier.PET, SoundChoice.UNIQUE));
	}

	@Test
	public void aSingleChoicePlaysThatSoundForEveryTier()
	{
		for (RarityTier tier : new RarityTier[]{RarityTier.COMMON, RarityTier.UNCOMMON, RarityTier.RARE, RarityTier.VERY_RARE, RarityTier.PET})
		{
			assertEquals("rare.wav", SoundManager.filenameFor(tier, SoundChoice.RARE_ONLY));
		}
	}
}
