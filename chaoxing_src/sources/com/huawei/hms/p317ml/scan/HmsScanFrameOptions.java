package com.huawei.hms.p317ml.scan;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class HmsScanFrameOptions {
    private boolean multiMode;
    private boolean parseResult;
    private boolean photoMode;
    private int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Creator {
        private int type = 0;
        private boolean multiMode = false;
        private boolean photoMode = false;
        private boolean parseResult = true;

        public HmsScanFrameOptions create() {
            return new HmsScanFrameOptions(this.type, this.photoMode, this.multiMode, this.parseResult);
        }

        public Creator setHmsScanTypes(int i11, int... iArr) {
            this.type = i11;
            if (iArr != null && iArr.length > 0) {
                for (int i12 : iArr) {
                    this.type = i12 | this.type;
                }
            }
            return this;
        }

        public Creator setMultiMode(boolean z11) {
            this.multiMode = z11;
            return this;
        }

        public Creator setParseResult(boolean z11) {
            this.parseResult = z11;
            return this;
        }

        public Creator setPhotoMode(boolean z11) {
            this.photoMode = z11;
            return this;
        }
    }

    private HmsScanFrameOptions(int i11, boolean z11, boolean z12, boolean z13) {
        this.type = i11;
        this.photoMode = z11;
        this.multiMode = z12;
        this.parseResult = z13;
    }

    public int getType() {
        return this.type;
    }

    public boolean isMultiMode() {
        return this.multiMode;
    }

    public boolean isParseResult() {
        return this.parseResult;
    }

    public boolean isPhotoMode() {
        return this.photoMode;
    }
}
