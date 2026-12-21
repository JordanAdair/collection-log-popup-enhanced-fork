package com.snakesteak.collectionlogpopupenhanced.sound;

import com.snakesteak.collectionlogpopupenhanced.rarity.RarityTier;

/**
 * Which sound the tiers play: each its own, or one tier's sound for all of them.
 * Each tier's on/off switch and volume still apply either way.
 */
public enum SoundChoice
{
	UNIQUE("Unique per tier", null),
	COMMON_ONLY("Common only", RarityTier.COMMON),
	UNCOMMON_ONLY("Uncommon only", RarityTier.UNCOMMON),
	RARE_ONLY("Rare only", RarityTier.RARE),
	VERY_RARE_ONLY("Very rare only", RarityTier.VERY_RARE),
	PET_ONLY("Pet only", RarityTier.PET);

	private final String label;
	private final RarityTier soundTier;

	SoundChoice(String label, RarityTier soundTier)
	{
		this.label = label;
		this.soundTier = soundTier;
	}

	/** The tier whose sound every tier plays, or null when each plays its own. */
	public RarityTier getSoundTier()
	{
		return soundTier;
	}

	@Override
	public String toString()
	{
		return label;
	}
}
