package com.caverock.androidsvg.utils;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;

import static org.junit.Assert.assertEquals;

public class CSSFontVariationSettingsTest
{
   private Locale originalLocale;

   @Before
   public void saveLocale()
   {
      originalLocale = Locale.getDefault();
   }

   @After
   public void restoreLocale()
   {
      Locale.setDefault(originalLocale);
   }

   @Test
   public void arabicLocaleUsesAsciiAxisValues()
   {
      Locale arabic = Locale.forLanguageTag("ar");
      Locale.setDefault(arabic);
      CSSFontVariationSettings settings = new CSSFontVariationSettings();
      settings.addSetting("wdth", 100f);
      settings.addSetting("wght", 700f);

      assertEquals(new HashSet<>(Arrays.asList("'wdth' 100", "'wght' 700")),
                   new HashSet<>(Arrays.asList(settings.toString().split(","))));
      assertEquals(arabic, Locale.getDefault());
   }

   @Test
   public void decimalCommaLocaleKeepsAsciiFractionalAndNegativeValues()
   {
      Locale.setDefault(Locale.FRANCE);
      CSSFontVariationSettings settings = new CSSFontVariationSettings();
      settings.addSetting("wdth", 87.5f);
      settings.addSetting("slnt", -14.25f);

      assertEquals(new HashSet<>(Arrays.asList("'wdth' 87.5", "'slnt' -14.25")),
                   new HashSet<>(Arrays.asList(settings.toString().split(","))));
      assertEquals(Locale.FRANCE, Locale.getDefault());
   }

   @Test
   public void parsedSettingsRoundTripInArabicWithoutChangingEnglishOutput()
   {
      CSSFontVariationSettings settings = CSSFontVariationSettings.parseFontVariationSettings(
         "'wdth' 87.5, 'wght' 625.25, 'slnt' -14.25");
      Locale.setDefault(Locale.US);
      String english = settings.toString();
      Locale arabic = Locale.forLanguageTag("ar");
      Locale.setDefault(arabic);

      assertEquals(english, settings.toString());
      assertEquals(arabic, Locale.getDefault());
   }
}
