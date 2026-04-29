package io.agora.rtc2.video;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ContentInspectConfig {
    public static final int CONTENT_INSPECT_TYPE_IMAGE_MODERATION = 3;
    public static final int CONTENT_INSPECT_TYPE_INVALID = 0;

    @Deprecated
    public static final int CONTENT_INSPECT_TYPE_MODERATION = 1;
    public static final int CONTENT_INSPECT_TYPE_SUPERVISE = 2;
    public static final int MAX_CONTENT_INSPECT_MODULE_COUNT = 32;
    public String extraInfo;
    public int moduleCount;
    public ContentInspectModule[] modules = new ContentInspectModule[32];

    public static class ContentInspectModule {
        public int type = 0;
        public int interval = 0;
    }

    public ContentInspectConfig() {
        for (int i11 = 0; i11 < 32; i11++) {
            this.modules[i11] = new ContentInspectModule();
        }
        this.moduleCount = 0;
    }
}
