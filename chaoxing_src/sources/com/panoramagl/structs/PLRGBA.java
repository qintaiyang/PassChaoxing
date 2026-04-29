package com.panoramagl.structs;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLRGBA implements PLIStruct<PLRGBA> {
    public float alpha;
    public float blue;
    public float green;
    public float red;

    public PLRGBA() {
        this(0.0f, 0.0f, 0.0f, 1.0f);
    }

    public static PLRGBA PLRGBAMake() {
        return new PLRGBA();
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof PLRGBA)) {
            if (this == obj) {
                return true;
            }
            PLRGBA plrgba = (PLRGBA) obj;
            if (this.red == plrgba.red && this.green == plrgba.green && this.blue == plrgba.blue && this.alpha == plrgba.alpha) {
                return true;
            }
        }
        return false;
    }

    public PLRGBA(PLRGBA plrgba) {
        this(plrgba.red, plrgba.green, plrgba.blue, plrgba.alpha);
    }

    public static PLRGBA PLRGBAMake(PLRGBA plrgba) {
        return new PLRGBA(plrgba);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.panoramagl.structs.PLIStruct
    public PLRGBA clone() {
        return new PLRGBA(this.red, this.green, this.blue, this.alpha);
    }

    @Override // com.panoramagl.structs.PLIStruct
    public boolean isResetted() {
        return this.red == 0.0f && this.green == 0.0f && this.blue == 0.0f && this.alpha == 1.0f;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.panoramagl.structs.PLIStruct
    public PLRGBA reset() {
        this.blue = 0.0f;
        this.green = 0.0f;
        this.red = 0.0f;
        this.alpha = 1.0f;
        return this;
    }

    @Override // com.panoramagl.structs.PLIStruct
    public PLRGBA setValues(PLRGBA plrgba) {
        this.red = plrgba.red;
        this.green = plrgba.green;
        this.blue = plrgba.blue;
        this.alpha = plrgba.alpha;
        return this;
    }

    public PLRGBA(float f11, float f12, float f13, float f14) {
        this.red = f11;
        this.green = f12;
        this.blue = f13;
        this.alpha = f14;
    }

    public static PLRGBA PLRGBAMake(float f11, float f12, float f13, float f14) {
        return new PLRGBA(f11, f12, f13, f14);
    }

    public PLRGBA setValues(float f11, float f12, float f13, float f14) {
        this.red = f11;
        this.green = f12;
        this.blue = f13;
        this.alpha = f14;
        return this;
    }
}
