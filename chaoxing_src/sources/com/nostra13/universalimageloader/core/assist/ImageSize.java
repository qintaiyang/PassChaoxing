package com.nostra13.universalimageloader.core.assist;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ImageSize {
    private static final String SEPARATOR = "x";
    private static final int TO_STRING_MAX_LENGHT = 9;
    private final int height;
    private final int width;

    public ImageSize(int i11, int i12) {
        this.width = i11;
        this.height = i12;
    }

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }

    public ImageSize scale(float f11) {
        return new ImageSize((int) (this.width * f11), (int) (this.height * f11));
    }

    public ImageSize scaleDown(int i11) {
        return new ImageSize(this.width / i11, this.height / i11);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(9);
        sb2.append(this.width);
        sb2.append("x");
        sb2.append(this.height);
        return sb2.toString();
    }

    public ImageSize(int i11, int i12, int i13) {
        if (i13 % 180 == 0) {
            this.width = i11;
            this.height = i12;
        } else {
            this.width = i12;
            this.height = i11;
        }
    }
}
