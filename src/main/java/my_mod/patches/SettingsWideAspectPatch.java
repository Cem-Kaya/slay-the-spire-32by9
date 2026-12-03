package my_mod.patches;

import com.evacipated.cardcrawl.modthespire.lib.LineFinder;
import com.evacipated.cardcrawl.modthespire.lib.Matcher;
import com.evacipated.cardcrawl.modthespire.lib.SpireInsertLocator;
import com.evacipated.cardcrawl.modthespire.lib.SpireInsertPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.patcher.PatchingException;
import com.megacrit.cardcrawl.core.Settings;
import javassist.CannotCompileException;
import javassist.CtBehavior;
import my_mod.MyMod;

@SpirePatch(clz = Settings.class, method = "initializeDisplay")
public class SettingsWideAspectPatch
{
    @SpireInsertPatch(locator = Locator.class)
    public static void Insert()
    {
        if (!MyMod.isWiderThanVanillaLimit(Settings.WIDTH, Settings.HEIGHT)) {
            return;
        }

        Settings.isLetterbox = false;
        Settings.VERT_LETTERBOX_AMT = 0;
        Settings.HORIZ_LETTERBOX_AMT = 0;

        MyMod.logger.info(String.format(
            "Bypassing vanilla ultrawide clamp for %dx%d (aspect %s)",
            Settings.WIDTH,
            Settings.HEIGHT,
            MyMod.describeAspect(Settings.WIDTH, Settings.HEIGHT)
        ));
    }

    private static class Locator extends SpireInsertLocator
    {
        @Override
        public int[] Locate(CtBehavior ctBehavior) throws CannotCompileException, PatchingException
        {
            Matcher matcher = new Matcher.FieldAccessMatcher(Settings.class, "isLetterbox");
            int[] matches = LineFinder.findAllInOrder(ctBehavior, matcher);
            if (matches.length < 2) {
                throw new PatchingException(ctBehavior, "Could not locate the final isLetterbox branch in Settings.initializeDisplay()");
            }
            return new int[] { matches[1] };
        }
    }
}
