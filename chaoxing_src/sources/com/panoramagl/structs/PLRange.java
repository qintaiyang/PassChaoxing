package com.panoramagl.structs;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLRange implements PLIStruct<PLRange> {
    public float max;
    public float min;

    public PLRange() {
        this(0.0f, 0.0f);
    }

    public static PLRange PLRangeMake() {
        return new PLRange();
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof PLRange)) {
            if (this == obj) {
                return true;
            }
            PLRange pLRange = (PLRange) obj;
            if (this.min == pLRange.min && this.max == pLRange.max) {
                return true;
            }
        }
        return false;
    }

    public PLRange(PLRange pLRange) {
        this(pLRange.min, pLRange.max);
    }

    public static PLRange PLRangeMake(PLRange pLRange) {
        return new PLRange(pLRange.min, pLRange.max);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.panoramagl.structs.PLIStruct
    public PLRange clone() {
        return new PLRange(this.min, this.max);
    }

    @Override // com.panoramagl.structs.PLIStruct
    public boolean isResetted() {
        return this.min == 0.0f && this.max == 0.0f;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.panoramagl.structs.PLIStruct
    public PLRange reset() {
        this.max = 0.0f;
        this.min = 0.0f;
        return this;
    }

    @Override // com.panoramagl.structs.PLIStruct
    public PLRange setValues(PLRange pLRange) {
        this.min = pLRange.min;
        this.max = pLRange.max;
        return this;
    }

    public PLRange(float f11, float f12) {
        this.min = f11;
        this.max = f12;
    }

    public static PLRange PLRangeMake(float f11, float f12) {
        return new PLRange(f11, f12);
    }

    public PLRange setValues(float f11, float f12) {
        this.min = f11;
        this.max = f12;
        return this;
    }
}
