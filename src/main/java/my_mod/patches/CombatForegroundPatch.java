package my_mod.patches;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpireReturn;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.scenes.TheBeyondScene;
import com.megacrit.cardcrawl.scenes.TheBottomScene;
import com.megacrit.cardcrawl.scenes.TheCityScene;
import com.megacrit.cardcrawl.scenes.TheEndingScene;
import my_mod.MyMod;

public class CombatForegroundPatch
{
    private static SpireReturn<Void> suppressIfTooWide()
    {
        if (MyMod.isWiderThanVanillaLimit(Settings.WIDTH, Settings.HEIGHT)) {
            return SpireReturn.Return(null);
        }
        return SpireReturn.Continue();
    }

    // Combat foreground props assume <=21:9 and can cover the battlefield at 32:9.
    @SpirePatch(clz = TheBottomScene.class, method = "renderCombatRoomFg")
    public static class BottomScenePatch
    {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(TheBottomScene __instance, SpriteBatch sb)
        {
            return suppressIfTooWide();
        }
    }

    @SpirePatch(clz = TheCityScene.class, method = "renderCombatRoomFg")
    public static class CityScenePatch
    {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(TheCityScene __instance, SpriteBatch sb)
        {
            return suppressIfTooWide();
        }
    }

    @SpirePatch(clz = TheBeyondScene.class, method = "renderCombatRoomFg")
    public static class BeyondScenePatch
    {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(TheBeyondScene __instance, SpriteBatch sb)
        {
            return suppressIfTooWide();
        }
    }

    @SpirePatch(clz = TheEndingScene.class, method = "renderCombatRoomFg")
    public static class EndingScenePatch
    {
        @SpirePrefixPatch
        public static SpireReturn<Void> Prefix(TheEndingScene __instance, SpriteBatch sb)
        {
            return suppressIfTooWide();
        }
    }
}
