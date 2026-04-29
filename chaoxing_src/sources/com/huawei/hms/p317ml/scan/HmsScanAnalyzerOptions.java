package com.huawei.hms.p317ml.scan;

import com.huawei.hms.scankit.p319p.C27795w7;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class HmsScanAnalyzerOptions {
    public final boolean errorCheck;
    public final int mode;
    public final boolean parseResult;
    public final boolean photoMode;
    public final boolean showGuide;
    public final int viewType;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Creator {
        private int type = 0;
        private boolean photoMode = false;
        private int viewType = 0;
        private boolean errorCheck = false;
        private boolean parseResult = true;
        private boolean showGuide = false;

        public HmsScanAnalyzerOptions create() {
            return new HmsScanAnalyzerOptions(this.type, this.photoMode, this.viewType, this.errorCheck, this.parseResult, this.showGuide);
        }

        public Creator setErrorCheck(boolean z11) {
            this.errorCheck = z11;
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

        public Creator setShowGuide(boolean z11) {
            this.showGuide = z11;
            return this;
        }

        public Creator setViewType(int i11) {
            this.viewType = i11;
            return this;
        }

        public Creator setHmsScanTypes(int i11, int... iArr) {
            int iM112287a = C27795w7.m112287a(i11);
            this.type = iM112287a;
            if (iArr != null && iArr.length > 0) {
                this.type = C27795w7.m112311b(iM112287a);
                for (int i12 : iArr) {
                    this.type = C27795w7.m112311b(i12) | this.type;
                }
            }
            return this;
        }
    }

    private HmsScanAnalyzerOptions(int i11, boolean z11, int i12, boolean z12, boolean z13, boolean z14) {
        this.mode = i11;
        this.photoMode = z11;
        this.viewType = i12;
        this.errorCheck = z12;
        this.parseResult = z13;
        this.showGuide = z14;
    }

    public boolean equals(Object obj) {
        return obj == this;
    }

    public int hashCode() {
        return super.hashCode();
    }
}
