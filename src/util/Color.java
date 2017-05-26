package util;

/** Classe Color. */
public final class Color {

    private static final int RED_MASK = 0xff0000;
    private static final int GREEN_MASK = 0xff00;
    private static final int BLUE_MASK = 0xff;
    private static final int MAX_RGB = 255;

    private Color() {

    }

    /**
     * Funzione utilizzate per effettuare aplha blending tra il colore passato
     * come parametro ed il colore nero.
     * 
     * @param color
     *            Colore a cui applicare alpha blending.
     * @param alpha
     *            Valore di trasparenza del colore.
     * @param intensity
     *            Moltiplicatore del valore di trasparenza.
     * @return Colore a cui è stato applicato alpha blending con il colore nero
     */

    public static int alphaBlending(final int color, final int alpha, final double intensity) {

        if (intensity > 1.0 || intensity < 0.0) {
            throw new IllegalArgumentException("L'intensità deve essere compresa tra 0.0 e 1.0");
        }

        if (alpha > MAX_RGB || alpha < 0) {
            throw new IllegalArgumentException("Il valore alpha deve essere compreso tra 0 e 255");
        }

        final int rColor = (color & RED_MASK) >> 16;
        final int gColor = (color & GREEN_MASK) >> 8;
        final int bColor = (color & BLUE_MASK);

        final int a = (int) (alpha * intensity);

        if (a == 0) {
            return rColor << 16 | gColor << 8 | bColor;
        }

        final int r = ((rColor * (MAX_RGB - a))) >> 8;
        final int g = ((gColor * (MAX_RGB - a))) >> 8;
        final int b = ((bColor * (MAX_RGB - a))) >> 8;

        return r << 16 | g << 8 | b;
    }

    /**
     * Funzione utilizzate per effettuare aplha blending tra il colore passato
     * come parametro ed un altro colore passato come parametro.
     * 
     * @param color
     *            Colore a cui applicare alpha blending.
     * @param alpha
     *            Valore di trasparenza del colore.
     * @param lightColor
     *            Colore base alphaBlending.
     * @return Colore a cui è stato applicato alpha blending con il passato come
     *         parametro
     */
    public static int alphaBlendingSelect(final int color, final int alpha, final int lightColor) {

        if (alpha > MAX_RGB || alpha < 0) {
            throw new IllegalArgumentException("Il valore alpha deve essere compreso tra 0 e 255");
        }

        final int rColor = (color & RED_MASK) >> 16;
        final int gColor = (color & GREEN_MASK) >> 8;
        final int bColor = (color & BLUE_MASK);

        if (alpha == 0) {
            return rColor << 16 | gColor << 8 | bColor;
        }

        final int r = ((lightColor * alpha) + (rColor * (MAX_RGB - alpha))) >> 8;
        final int g = ((lightColor * alpha) + (gColor * (MAX_RGB - alpha))) >> 8;
        final int b = ((lightColor * alpha) + (bColor * (MAX_RGB - alpha))) >> 8;

        return r << 16 | g << 8 | b;
    }

}
