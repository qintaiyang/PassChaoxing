package com.panoramagl.structs;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLRotation implements PLIStruct<PLRotation> {
    public float pitch;
    public float roll;
    public float yaw;

    public PLRotation() {
        this(0.0f, 0.0f, 0.0f);
    }

    public static PLRotation PLRotationMake() {
        return new PLRotation();
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof PLRotation)) {
            if (this == obj) {
                return true;
            }
            PLRotation pLRotation = (PLRotation) obj;
            if (this.pitch == pLRotation.pitch && this.yaw == pLRotation.yaw && this.roll == pLRotation.roll) {
                return true;
            }
        }
        return false;
    }

    public PLRotation(PLRotation pLRotation) {
        this(pLRotation.pitch, pLRotation.yaw, pLRotation.roll);
    }

    public static PLRotation PLRotationMake(PLRotation pLRotation) {
        return new PLRotation(pLRotation);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.panoramagl.structs.PLIStruct
    public PLRotation clone() {
        return new PLRotation(this.pitch, this.yaw, this.roll);
    }

    @Override // com.panoramagl.structs.PLIStruct
    public boolean isResetted() {
        return this.pitch == 0.0f && this.yaw == 0.0f && this.roll == 0.0f;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.panoramagl.structs.PLIStruct
    public PLRotation reset() {
        this.roll = 0.0f;
        this.yaw = 0.0f;
        this.pitch = 0.0f;
        return this;
    }

    @Override // com.panoramagl.structs.PLIStruct
    public PLRotation setValues(PLRotation pLRotation) {
        this.pitch = pLRotation.pitch;
        this.yaw = pLRotation.yaw;
        this.roll = pLRotation.roll;
        return this;
    }

    public PLRotation(float f11, float f12, float f13) {
        this.pitch = f11;
        this.yaw = f12;
        this.roll = f13;
    }

    public static PLRotation PLRotationMake(float f11, float f12, float f13) {
        return new PLRotation(f11, f12, f13);
    }

    public PLRotation setValues(float f11, float f12, float f13) {
        this.pitch = f11;
        this.yaw = f12;
        this.roll = f13;
        return this;
    }
}
