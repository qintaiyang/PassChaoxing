package com.fanzhou.loader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ImageSize {
    private static final String SEPARATOR = "x";
    private static final int TO_STRING_MAX_LENGHT = 9;
    private final int height;
    private final int rotation;
    private final int width;

    public ImageSize(int width, int height) {
        this.width = width;
        this.height = height;
        this.rotation = 0;
    }

    public int getHeight() {
        return this.height;
    }

    public int getRotation() {
        return this.rotation;
    }

    public int getWidth() {
        return this.width;
    }

    public ImageSize scale(float scale) {
        return new ImageSize((int) (this.width * scale), (int) (this.height * scale));
    }

    public ImageSize scaleDown(int sampleSize) {
        return new ImageSize(this.width / sampleSize, this.height / sampleSize);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(9);
        sb2.append(this.width);
        sb2.append("x");
        sb2.append(this.height);
        return sb2.toString();
    }

    public ImageSize(int width, int height, int rotation) {
        this.rotation = rotation;
        if (rotation % 180 == 0) {
            this.width = width;
            this.height = height;
        } else {
            this.width = height;
            this.height = width;
        }
    }
}
