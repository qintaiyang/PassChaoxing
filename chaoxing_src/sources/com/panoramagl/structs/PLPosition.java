package com.panoramagl.structs;

import com.panoramagl.ios.structs.UIAcceleration;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLPosition implements PLIStruct<PLPosition> {

    /* renamed from: x */
    public float f113216x;

    /* renamed from: y */
    public float f113217y;

    /* renamed from: z */
    public float f113218z;

    public PLPosition() {
        this(0.0f, 0.0f, 0.0f);
    }

    public static PLPosition PLPositionMake() {
        return new PLPosition();
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof PLPosition)) {
            if (this == obj) {
                return true;
            }
            PLPosition pLPosition = (PLPosition) obj;
            if (this.f113216x == pLPosition.f113216x && this.f113217y == pLPosition.f113217y && this.f113218z == pLPosition.f113218z) {
                return true;
            }
        }
        return false;
    }

    public PLPosition(PLPosition pLPosition) {
        this(pLPosition.f113216x, pLPosition.f113217y, pLPosition.f113218z);
    }

    public static PLPosition PLPositionMake(PLPosition pLPosition) {
        return new PLPosition(pLPosition);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.panoramagl.structs.PLIStruct
    public PLPosition clone() {
        return new PLPosition(this.f113216x, this.f113217y, this.f113218z);
    }

    @Override // com.panoramagl.structs.PLIStruct
    public boolean isResetted() {
        return this.f113216x == 0.0f && this.f113217y == 0.0f && this.f113218z == 0.0f;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.panoramagl.structs.PLIStruct
    public PLPosition reset() {
        this.f113218z = 0.0f;
        this.f113217y = 0.0f;
        this.f113216x = 0.0f;
        return this;
    }

    @Override // com.panoramagl.structs.PLIStruct
    public PLPosition setValues(PLPosition pLPosition) {
        this.f113216x = pLPosition.f113216x;
        this.f113217y = pLPosition.f113217y;
        this.f113218z = pLPosition.f113218z;
        return this;
    }

    public PLPosition(float f11, float f12, float f13) {
        this.f113216x = f11;
        this.f113217y = f12;
        this.f113218z = f13;
    }

    public static PLPosition PLPositionMake(float f11, float f12, float f13) {
        return new PLPosition(f11, f12, f13);
    }

    public PLPosition setValues(UIAcceleration uIAcceleration) {
        this.f113216x = uIAcceleration.f113213x;
        this.f113217y = uIAcceleration.f113214y;
        this.f113218z = uIAcceleration.f113215z;
        return this;
    }

    public PLPosition setValues(float[] fArr) {
        this.f113216x = fArr[0];
        this.f113217y = fArr[1];
        this.f113218z = fArr[2];
        return this;
    }

    public PLPosition setValues(float f11, float f12, float f13) {
        this.f113216x = f11;
        this.f113217y = f12;
        this.f113218z = f13;
        return this;
    }
}
