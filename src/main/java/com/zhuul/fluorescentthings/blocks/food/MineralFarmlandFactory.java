package com.zhuul.fluorescentthings.blocks.food;

import com.zhuul.fluorescentthings.Config;
import com.zhuul.fluorescentthings.utils.MineralColor;

/**
 * Factory class for creating mineral farmland blocks.
 * Each mineral type has a different growth boost (configurable):
 * - Autunite: x2 speed (1 bonus tick, ~15min growth)
 * - Wernerite: x2 speed (1 bonus tick, ~15min growth)
 * - Scheelite: x6 speed (5 bonus ticks, ~5min growth)
 * - Agrellite: x12 speed (11 bonus ticks, ~2.5min growth)
 */
public class MineralFarmlandFactory {

    /**
     * Autunite Farmland - x2 growth speed (1 bonus tick)
     */
    public static class AutuniteFarmland extends GrowthBoostFarmlandBlock {

        public AutuniteFarmland(Properties properties) {
            super(MineralColor.AUTUNITE, properties);
        }

        @Override
        protected int getConfiguredBonusTicks() {
            return Config.AUTUNITE_FARMLAND_BONUS_TICKS.get();
        }
    }

    /**
     * Wernerite Farmland - x2 growth speed (1 bonus tick)
     */
    public static class WerneriteFarmland extends GrowthBoostFarmlandBlock {

        public WerneriteFarmland(Properties properties) {
            super(MineralColor.WERNERITE, properties);
        }

        @Override
        protected int getConfiguredBonusTicks() {
            return Config.WERNERITE_FARMLAND_BONUS_TICKS.get();
        }
    }

    /**
     * Scheelite Farmland - x6 growth speed (5 bonus ticks)
     */
    public static class ScheeliteFarmland extends GrowthBoostFarmlandBlock {

        public ScheeliteFarmland(Properties properties) {
            super(MineralColor.SCHEELITE, properties);
        }

        @Override
        protected int getConfiguredBonusTicks() {
            return Config.SCHEELITE_FARMLAND_BONUS_TICKS.get();
        }
    }

    /**
     * Agrellite Farmland - x12 growth speed (11 bonus ticks)
     */
    public static class AgrelliteFarmland extends GrowthBoostFarmlandBlock {

        public AgrelliteFarmland(Properties properties) {
            super(MineralColor.AGRELLITE, properties);
        }

        @Override
        protected int getConfiguredBonusTicks() {
            return Config.AGRELLITE_FARMLAND_BONUS_TICKS.get();
        }
    }
}
