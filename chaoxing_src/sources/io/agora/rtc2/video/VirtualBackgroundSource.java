package io.agora.rtc2.video;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class VirtualBackgroundSource {
    public static final int BACKGROUND_BLUR = 3;
    public static final int BACKGROUND_COLOR = 1;
    public static final int BACKGROUND_IMG = 2;
    public static final int BLUR_DEGREE_HIGH = 3;
    public static final int BLUR_DEGREE_LOW = 1;
    public static final int BLUR_DEGREE_MEDIUM = 2;
    public int backgroundSourceType;
    public int blurDegree;
    public int color;
    public String source;

    public VirtualBackgroundSource() {
        this.backgroundSourceType = 1;
        this.color = 16777215;
        this.source = "";
        this.blurDegree = 3;
    }

    public VirtualBackgroundSource(int backgroundSourceType, int color, String source, int blurDegree) {
        this.backgroundSourceType = backgroundSourceType;
        this.color = color;
        this.source = source;
        this.blurDegree = blurDegree;
    }
}
