package com.panoramagl.ios.structs;

import com.panoramagl.structs.PLIStruct;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UIAcceleration implements PLIStruct<UIAcceleration> {

    /* renamed from: x */
    public float f113213x;

    /* renamed from: y */
    public float f113214y;

    /* renamed from: z */
    public float f113215z;

    public UIAcceleration() {
        this.f113215z = 0.0f;
        this.f113214y = 0.0f;
        this.f113213x = 0.0f;
    }

    public static UIAcceleration UIAccelerationMake() {
        return new UIAcceleration();
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof UIAcceleration)) {
            if (this == obj) {
                return true;
            }
            UIAcceleration uIAcceleration = (UIAcceleration) obj;
            if (this.f113213x == uIAcceleration.f113213x && this.f113214y == uIAcceleration.f113214y && this.f113215z == uIAcceleration.f113215z) {
                return true;
            }
        }
        return false;
    }

    public static UIAcceleration UIAccelerationMake(UIAcceleration uIAcceleration) {
        return new UIAcceleration(uIAcceleration.f113213x, uIAcceleration.f113214y, uIAcceleration.f113215z);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.panoramagl.structs.PLIStruct
    public UIAcceleration clone() {
        return new UIAcceleration(this);
    }

    @Override // com.panoramagl.structs.PLIStruct
    public boolean isResetted() {
        return this.f113213x == 0.0f && this.f113214y == 0.0f && this.f113215z == 0.0f;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.panoramagl.structs.PLIStruct
    public UIAcceleration reset() {
        this.f113215z = 0.0f;
        this.f113214y = 0.0f;
        this.f113213x = 0.0f;
        return this;
    }

    @Override // com.panoramagl.structs.PLIStruct
    public UIAcceleration setValues(UIAcceleration uIAcceleration) {
        this.f113213x = uIAcceleration.f113213x;
        this.f113214y = uIAcceleration.f113214y;
        this.f113215z = uIAcceleration.f113215z;
        return this;
    }

    public UIAcceleration(UIAcceleration uIAcceleration) {
        this.f113213x = uIAcceleration.f113213x;
        this.f113214y = uIAcceleration.f113214y;
        this.f113215z = uIAcceleration.f113215z;
    }

    public static UIAcceleration UIAccelerationMake(float[] fArr) {
        return new UIAcceleration(fArr);
    }

    public static UIAcceleration UIAccelerationMake(float f11, float f12, float f13) {
        return new UIAcceleration(f11, f12, f13);
    }

    public UIAcceleration setValues(float[] fArr) {
        this.f113213x = -fArr[0];
        this.f113214y = -fArr[1];
        this.f113215z = -fArr[2];
        return this;
    }

    public UIAcceleration(float[] fArr) {
        this(fArr[0], fArr[1], fArr[2]);
    }

    public UIAcceleration(float f11, float f12, float f13) {
        this.f113213x = -f11;
        this.f113214y = -f12;
        this.f113215z = -f13;
    }

    public UIAcceleration setValues(float f11, float f12, float f13) {
        this.f113213x = -f11;
        this.f113214y = -f12;
        this.f113215z = -f13;
        return this;
    }
}
