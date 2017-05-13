package util;

public class Color {

    public static int alphaBlending(final int color, final int alpha, final double intensity) {

        int rColor = (color & 0xff0000) >> 16;
        int gColor = (color & 0xff00) >> 8;
        int bColor = (color & 0xff);

        int a = (int) (alpha * intensity);

        if (a == 0) {
            return rColor << 16 | gColor << 8 | bColor;
        }

        int r = ((rColor * (255 - a))) >> 8;
        int g = ((gColor * (255 - a))) >> 8;
        int b = ((bColor * (255 - a))) >> 8;

        return r << 16 | g << 8 | b;
    }

    public static int alphaBlendingSelect(final int color, final int alpha, final int lightColor) {

        int rColor = (color & 0xff0000) >> 16;
        int gColor = (color & 0xff00) >> 8;
        int bColor = (color & 0xff);

        if (alpha == 0) {
            return rColor << 16 | gColor << 8 | bColor;
        }

        int r = ((lightColor * alpha) + (rColor * (255 - alpha))) >> 8;
        int g = ((lightColor * alpha) + (gColor * (255 - alpha))) >> 8;
        int b = ((lightColor * alpha) + (bColor * (255 - alpha))) >> 8;

        return r << 16 | g << 8 | b;
    }

}
