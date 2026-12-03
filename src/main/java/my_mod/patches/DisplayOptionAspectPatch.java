package my_mod.patches;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.screens.DisplayOption;
import my_mod.MyMod;

public class DisplayOptionAspectPatch
{
    @SpirePatch(
        clz = DisplayOption.class,
        method = SpirePatch.CONSTRUCTOR,
        paramtypez = { int.class, int.class, boolean.class }
    )
    public static class ConstructorPatch
    {
        @SpirePostfixPatch
        public static void Postfix(DisplayOption __instance, int width, int height, boolean includeAspectRatio)
        {
            if (includeAspectRatio && MyMod.isThirtyTwoByNine(width, height)) {
                __instance.aspectRatio = " (32:9)";
            }
        }
    }

    @SpirePatch(clz = DisplayOption.class, method = "uiString")
    public static class UiStringPatch
    {
        @SpirePostfixPatch
        public static String Postfix(String __result, DisplayOption __instance)
        {
            if (MyMod.isThirtyTwoByNine(__instance.width, __instance.height)) {
                return __instance.width + " x " + __instance.height + " (32:9)";
            }
            return __result;
        }
    }
}
