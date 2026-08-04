package io.github.lzm222.mc.mylearningmod;

public class Utils {
    public static String IDForm(String ID) {
        return "%s:%s".formatted(MyLearningMod.MODID, ID);
    }
}
