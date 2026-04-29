package io.agora.rtc2.video;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class WatermarkOptions {
    public boolean visibleInPreview = true;
    public Rectangle positionInLandscapeMode = new Rectangle();
    public Rectangle positionInPortraitMode = new Rectangle();

    public static class Rectangle {
        public int height;
        public int width;

        /* renamed from: x */
        public int f129554x;

        /* renamed from: y */
        public int f129555y;

        public Rectangle() {
            this.f129554x = 0;
            this.f129555y = 0;
            this.width = 0;
            this.height = 0;
        }

        public Rectangle(int x_, int y_, int width_, int height_) {
            this.f129554x = x_;
            this.f129555y = y_;
            this.width = width_;
            this.height = height_;
        }
    }
}
