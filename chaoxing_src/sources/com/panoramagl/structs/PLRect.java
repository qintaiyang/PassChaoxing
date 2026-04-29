package com.panoramagl.structs;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLRect implements PLIStruct<PLRect> {
    public PLPosition leftTop;
    public PLPosition rightBottom;

    public PLRect() {
        this(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
    }

    public static PLRect PLRectMake() {
        return new PLRect();
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof PLRect)) {
            if (this == obj) {
                return true;
            }
            PLRect pLRect = (PLRect) obj;
            if (this.leftTop.equals(pLRect.leftTop) && this.rightBottom.equals(pLRect.rightBottom)) {
                return true;
            }
        }
        return false;
    }

    public void finalize() throws Throwable {
        this.leftTop = null;
        this.rightBottom = null;
        super.finalize();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PLRect(PLRect pLRect) {
        PLPosition pLPosition = pLRect.leftTop;
        float f11 = pLPosition.f113216x;
        float f12 = pLPosition.f113217y;
        float f13 = pLPosition.f113218z;
        PLPosition pLPosition2 = pLRect.rightBottom;
        this(f11, f12, f13, pLPosition2.f113216x, pLPosition2.f113217y, pLPosition2.f113218z);
    }

    public static PLRect PLRectMake(PLRect pLRect) {
        return new PLRect(pLRect);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.panoramagl.structs.PLIStruct
    public PLRect clone() {
        PLPosition pLPosition = this.leftTop;
        float f11 = pLPosition.f113216x;
        float f12 = pLPosition.f113217y;
        float f13 = pLPosition.f113218z;
        PLPosition pLPosition2 = this.rightBottom;
        return new PLRect(f11, f12, f13, pLPosition2.f113216x, pLPosition2.f113217y, pLPosition2.f113218z);
    }

    @Override // com.panoramagl.structs.PLIStruct
    public boolean isResetted() {
        return this.leftTop.isResetted() && this.rightBottom.isResetted();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.panoramagl.structs.PLIStruct
    public PLRect reset() {
        this.leftTop.reset();
        this.rightBottom.reset();
        return this;
    }

    @Override // com.panoramagl.structs.PLIStruct
    public PLRect setValues(PLRect pLRect) {
        this.leftTop.setValues(pLRect.leftTop);
        this.rightBottom.setValues(pLRect.rightBottom);
        return this;
    }

    public PLRect(float f11, float f12, float f13, float f14, float f15, float f16) {
        this.leftTop = PLPosition.PLPositionMake(f11, f12, f13);
        this.rightBottom = PLPosition.PLPositionMake(f14, f15, f16);
    }

    public static PLRect PLRectMake(float f11, float f12, float f13, float f14, float f15, float f16) {
        return new PLRect(f11, f12, f13, f14, f15, f16);
    }

    public PLRect setValues(float f11, float f12, float f13, float f14, float f15, float f16) {
        this.leftTop.setValues(f11, f12, f13);
        this.rightBottom.setValues(f14, f15, f16);
        return this;
    }
}
