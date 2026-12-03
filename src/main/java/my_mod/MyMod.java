package my_mod;

import java.util.Locale;

import com.evacipated.cardcrawl.modthespire.lib.SpireInitializer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@SpireInitializer
public class MyMod
{
    public static final String MOD_ID = "cem_32by9_compatibility";
    public static final String MOD_NAME = "32 by 9 Compatibility Mod";
    public static final Logger logger = LogManager.getLogger(MyMod.class.getName());

    public static final float VANILLA_ULTRAWIDE_LIMIT = 2.34f;
    public static final float THIRTY_TWO_BY_NINE_MIN = 3.50f;
    public static final float THIRTY_TWO_BY_NINE_MAX = 3.60f;

    public static void initialize()
    {
        new MyMod();
    }

    private MyMod()
    {
        logger.info(MOD_NAME + " initialized");
    }

    public static float aspectOf(int width, int height)
    {
        if (height <= 0) {
            return 0.0f;
        }
        return (float) width / (float) height;
    }

    public static boolean isWiderThanVanillaLimit(int width, int height)
    {
        return aspectOf(width, height) > VANILLA_ULTRAWIDE_LIMIT;
    }

    public static boolean isThirtyTwoByNine(int width, int height)
    {
        float aspect = aspectOf(width, height);
        return aspect >= THIRTY_TWO_BY_NINE_MIN && aspect <= THIRTY_TWO_BY_NINE_MAX;
    }

    public static String describeAspect(int width, int height)
    {
        return String.format(Locale.ROOT, "%.4f", aspectOf(width, height));
    }
}
