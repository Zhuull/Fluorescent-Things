package com.zhuul.fluorescentthings.common;

import java.time.LocalDate;
import java.time.Month;

public class SeasonalEvents {
    private static SeasonType currentSeason = null;
    private static int lastCheckedDay = -1;

    public enum SeasonType {
        NONE, CHRISTMAS, HALLOWEEN, APRIL_FOOLS, VALENTINE, NEW_YEAR
    }

    // Cache the result and check 1 time per day only
    public static SeasonType getCurrentSeason() {
        LocalDate now = LocalDate.now();
        int today = now.getDayOfYear();

        if (lastCheckedDay != today) {
            lastCheckedDay = today;
            currentSeason = calculateSeason(now);
        }

        return currentSeason;
    }

    private static SeasonType calculateSeason(LocalDate date) {
        Month month = date.getMonth();
        int day = date.getDayOfMonth();

        if ((month == Month.DECEMBER && day == 31) || (month == Month.JANUARY && day == 1)) return SeasonType.NEW_YEAR;
        if (month == Month.FEBRUARY && day >= 10 && day <= 14) return SeasonType.VALENTINE;
        if (month == Month.APRIL && day == 1) return SeasonType.APRIL_FOOLS;
        if (month == Month.OCTOBER && day >= 25) return SeasonType.HALLOWEEN;
        if (month == Month.DECEMBER && day >= 15 && day <= 26) return SeasonType.CHRISTMAS;
        return SeasonType.NONE;
    }

    public static boolean isNewYear() { return getCurrentSeason() == SeasonType.NEW_YEAR; }
    public static boolean isValentine() { return getCurrentSeason() == SeasonType.VALENTINE; }
    public static boolean isAprilfools() { return getCurrentSeason() == SeasonType.APRIL_FOOLS; }
    public static boolean isHalloween() { return getCurrentSeason() == SeasonType.HALLOWEEN; }
    public static boolean isChristmas() { return getCurrentSeason() == SeasonType.CHRISTMAS; }

    /*
    Idées noel :
    - Message dans le chat au login
    - Quoll : Porte un petit bonnet de Noël
    - Torches fluorescentes : Clignotent doucement (tempo random) comme des guirlandes (voir si c'est faisable avec une texture animée)
     */
    /*
    Idées Halloween :
    - Message dans le chat au login
    - Quoll : changer leurs sons pour quelque chose de plus inquiétant
    - Effet "Fluo" : Renommé temporairement en "Ghostly Glow" avec une icône différente
     */
    /*
    Idées Saint valentin :
    - Message dans le chat au login
    - Arc fluorescent : Les flèches ont une traînée de cœurs roses
    - Armure d'agrellite : Renommé temporairement en "Love armor" et émet des particules de coeurs ou particules roses
    - Texture du pain fluo -> un pain en forme de coeur avec une lumière rose
     */
    /*
    Idées 1er avril :
    - Message dans le chat au login (humour)
    - Knives : Font un son de "BOING" au lieu du whoosh normal
    - Effet "Fluo" : Renommé temporairement en "Ghostly Glow" avec une icône différente
     */
    /*
    Idées nouvel an :
    - Message dans le chat au login
     */
}
