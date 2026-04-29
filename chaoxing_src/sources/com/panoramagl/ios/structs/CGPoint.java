package com.panoramagl.ios.structs;

import com.panoramagl.structs.PLIStruct;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CGPoint implements PLIStruct<CGPoint> {

    /* renamed from: x */
    public float f113209x;

    /* renamed from: y */
    public float f113210y;

    public CGPoint() {
        this(0.0f, 0.0f);
    }

    public static CGPoint CGPointMake() {
        return new CGPoint();
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof CGPoint)) {
            if (this == obj) {
                return true;
            }
            CGPoint cGPoint = (CGPoint) obj;
            if (this.f113209x == cGPoint.f113209x && this.f113210y == cGPoint.f113210y) {
                return true;
            }
        }
        return false;
    }

    public CGPoint(CGPoint cGPoint) {
        this(cGPoint.f113209x, cGPoint.f113210y);
    }

    public static CGPoint CGPointMake(CGPoint cGPoint) {
        return new CGPoint(cGPoint);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.panoramagl.structs.PLIStruct
    public CGPoint clone() {
        return new CGPoint(this.f113209x, this.f113210y);
    }

    @Override // com.panoramagl.structs.PLIStruct
    public boolean isResetted() {
        return this.f113209x == 0.0f && this.f113210y == 0.0f;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.panoramagl.structs.PLIStruct
    public CGPoint reset() {
        this.f113210y = 0.0f;
        this.f113209x = 0.0f;
        return this;
    }

    @Override // com.panoramagl.structs.PLIStruct
    public CGPoint setValues(CGPoint cGPoint) {
        this.f113209x = cGPoint.f113209x;
        this.f113210y = cGPoint.f113210y;
        return this;
    }

    public CGPoint(float f11, float f12) {
        this.f113209x = f11;
        this.f113210y = f12;
    }

    public static CGPoint CGPointMake(float f11, float f12) {
        return new CGPoint(f11, f12);
    }

    public CGPoint setValues(float f11, float f12) {
        this.f113209x = f11;
        this.f113210y = f12;
        return this;
    }
}
