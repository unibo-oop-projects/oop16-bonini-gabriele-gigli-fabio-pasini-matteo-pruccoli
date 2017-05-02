package util;

public class Color {

    public static int alphaBlending(int color, int alpha, double intensity) {

        int rColor = (color & 0xff0000) >> 16;
        int gColor = (color & 0xff00) >> 8;
        int bColor = (color & 0xff);

        alpha *= intensity;

        if (alpha == 0) {
            return rColor << 16 | gColor << 8 | bColor;
        }

        int r = ((rColor * (255 - alpha))) >> 8;
        int g = ((gColor * (255 - alpha))) >> 8;
        int b = ((bColor * (255 - alpha))) >> 8;

        return r << 16 | g << 8 | b;
    }
}
