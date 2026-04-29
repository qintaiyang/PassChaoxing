package com.panoramagl.computation;

import com.panoramagl.structs.PLIStruct;
import com.panoramagl.structs.PLPosition;
import com.panoramagl.structs.PLVertex;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLVector3 implements PLIStruct<PLVector3> {

    /* renamed from: x */
    public float f113206x;

    /* renamed from: y */
    public float f113207y;

    /* renamed from: z */
    public float f113208z;

    public PLVector3() {
        this.f113208z = 0.0f;
        this.f113207y = 0.0f;
        this.f113206x = 0.0f;
    }

    public static PLVector3 vector3() {
        return new PLVector3();
    }

    public PLVector3 add(PLVector3 pLVector3) {
        return new PLVector3(this.f113206x + pLVector3.f113206x, this.f113207y + pLVector3.f113207y, this.f113208z + pLVector3.f113208z);
    }

    public PLVector3 crossProduct(PLVector3 pLVector3) {
        float f11 = this.f113207y;
        float f12 = pLVector3.f113208z;
        float f13 = this.f113208z;
        float f14 = pLVector3.f113207y;
        float f15 = (f11 * f12) - (f13 * f14);
        float f16 = pLVector3.f113206x;
        float f17 = this.f113206x;
        return new PLVector3(f15, (f13 * f16) - (f12 * f17), (f17 * f14) - (f11 * f16));
    }

    public PLVector3 div(PLVector3 pLVector3) {
        return new PLVector3(this.f113206x / pLVector3.f113206x, this.f113207y / pLVector3.f113207y, this.f113208z / pLVector3.f113208z);
    }

    public PLVector3 divf(float f11) {
        float f12 = 1.0f / f11;
        return new PLVector3(this.f113206x * f12, this.f113207y * f12, this.f113208z * f12);
    }

    public boolean equals(PLVector3 pLVector3) {
        return this.f113206x == pLVector3.f113206x && this.f113207y == pLVector3.f113207y && this.f113208z == pLVector3.f113208z;
    }

    public PLVector3 minus() {
        return new PLVector3(-this.f113206x, -this.f113207y, -this.f113208z);
    }

    public PLVector3 mult(PLVector3 pLVector3) {
        return new PLVector3(this.f113206x * pLVector3.f113206x, this.f113207y * pLVector3.f113207y, this.f113208z * pLVector3.f113208z);
    }

    public PLVector3 multf(float f11) {
        return new PLVector3(this.f113206x * f11, this.f113207y * f11, this.f113208z * f11);
    }

    public PLVector3 sub(PLVector3 pLVector3) {
        return new PLVector3(this.f113206x - pLVector3.f113206x, this.f113207y - pLVector3.f113207y, this.f113208z - pLVector3.f113208z);
    }

    public static PLVector3 vector3(PLVertex pLVertex) {
        return new PLVector3(pLVertex);
    }

    public PLVector3 add(PLVector3 pLVector3, boolean z11) {
        if (z11) {
            return add(pLVector3);
        }
        this.f113206x += pLVector3.f113206x;
        this.f113207y += pLVector3.f113207y;
        this.f113208z += pLVector3.f113208z;
        return this;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.panoramagl.structs.PLIStruct
    public PLVector3 clone() {
        return new PLVector3(this.f113206x, this.f113207y, this.f113208z);
    }

    public PLVector3 crossProduct(PLVector3 pLVector3, boolean z11) {
        if (z11) {
            return crossProduct(pLVector3);
        }
        float f11 = this.f113207y;
        float f12 = pLVector3.f113208z;
        float f13 = this.f113208z;
        float f14 = pLVector3.f113207y;
        float f15 = (f11 * f12) - (f13 * f14);
        float f16 = pLVector3.f113206x;
        float f17 = this.f113206x;
        this.f113208z = (f17 * f14) - (f11 * f16);
        this.f113206x = f15;
        this.f113207y = (f13 * f16) - (f12 * f17);
        return this;
    }

    public float distance(PLVector3 pLVector3) {
        float f11 = this.f113206x - pLVector3.f113206x;
        float f12 = this.f113207y - pLVector3.f113207y;
        float f13 = this.f113208z - pLVector3.f113208z;
        return (float) Math.sqrt((f11 * f11) + (f12 * f12) + (f13 * f13));
    }

    public PLVector3 div(PLVector3 pLVector3, boolean z11) {
        if (z11) {
            return div(pLVector3);
        }
        this.f113206x /= pLVector3.f113206x;
        this.f113207y /= pLVector3.f113207y;
        this.f113208z /= pLVector3.f113208z;
        return this;
    }

    public PLVector3 divf(float f11, boolean z11) {
        if (z11) {
            return divf(f11);
        }
        float f12 = 1.0f / f11;
        this.f113206x *= f12;
        this.f113207y *= f12;
        this.f113208z *= f12;
        return this;
    }

    public float dot(PLVector3 pLVector3) {
        return (this.f113206x * pLVector3.f113206x) + (this.f113207y * pLVector3.f113207y) + (this.f113208z * pLVector3.f113208z);
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof PLVector3) {
            return equals((PLVector3) obj);
        }
        return false;
    }

    public PLPosition getPosition(PLPosition pLPosition) {
        return pLPosition.setValues(this.f113206x, this.f113207y, this.f113208z);
    }

    @Override // com.panoramagl.structs.PLIStruct
    public boolean isResetted() {
        return this.f113206x == 0.0f && this.f113207y == 0.0f && this.f113208z == 0.0f;
    }

    public float magnitude() {
        float f11 = this.f113206x;
        float f12 = this.f113207y;
        float f13 = (f11 * f11) + (f12 * f12);
        float f14 = this.f113208z;
        return (float) Math.sqrt(f13 + (f14 * f14));
    }

    public PLVector3 minus(boolean z11) {
        if (z11) {
            return minus();
        }
        this.f113206x = -this.f113206x;
        this.f113207y = -this.f113207y;
        this.f113208z = -this.f113208z;
        return this;
    }

    public PLVector3 mult(PLVector3 pLVector3, boolean z11) {
        if (z11) {
            return mult(pLVector3);
        }
        this.f113206x *= pLVector3.f113206x;
        this.f113207y *= pLVector3.f113207y;
        this.f113208z *= pLVector3.f113208z;
        return this;
    }

    public PLVector3 multf(float f11, boolean z11) {
        if (z11) {
            return multf(f11);
        }
        this.f113206x *= f11;
        this.f113207y *= f11;
        this.f113208z *= f11;
        return this;
    }

    public void normalize() {
        float f11 = this.f113206x;
        float f12 = this.f113207y;
        float f13 = (f11 * f11) + (f12 * f12);
        float f14 = this.f113208z;
        float f15 = f13 + (f14 * f14);
        if (f15 == 0.0f) {
            return;
        }
        float fSqrt = 1.0f / ((float) Math.sqrt(f15));
        this.f113206x *= fSqrt;
        this.f113207y *= fSqrt;
        this.f113208z *= fSqrt;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.panoramagl.structs.PLIStruct
    public PLVector3 reset() {
        this.f113208z = 0.0f;
        this.f113207y = 0.0f;
        this.f113206x = 0.0f;
        return this;
    }

    @Override // com.panoramagl.structs.PLIStruct
    public PLVector3 setValues(PLVector3 pLVector3) {
        this.f113206x = pLVector3.f113206x;
        this.f113207y = pLVector3.f113207y;
        this.f113208z = pLVector3.f113208z;
        return this;
    }

    public PLVector3 sub(PLVector3 pLVector3, boolean z11) {
        if (z11) {
            return sub(pLVector3);
        }
        this.f113206x -= pLVector3.f113206x;
        this.f113207y -= pLVector3.f113207y;
        this.f113208z -= pLVector3.f113208z;
        return this;
    }

    public PLVector3(PLVertex pLVertex) {
        this(pLVertex.f113219x, pLVertex.f113220y, pLVertex.f113221z);
    }

    public static PLVector3 vector3(PLPosition pLPosition) {
        return new PLVector3(pLPosition);
    }

    public PLVector3(PLPosition pLPosition) {
        this(pLPosition.f113216x, pLPosition.f113217y, pLPosition.f113218z);
    }

    public static PLVector3 vector3(PLVector3 pLVector3) {
        return new PLVector3(pLVector3);
    }

    public PLVector3(PLVector3 pLVector3) {
        this(pLVector3.f113206x, pLVector3.f113207y, pLVector3.f113208z);
    }

    public static PLVector3 vector3(float f11, float f12, float f13) {
        return new PLVector3(f11, f12, f13);
    }

    public PLVector3 setValues(float[] fArr) {
        this.f113206x = fArr[0];
        this.f113207y = fArr[1];
        this.f113208z = fArr[2];
        return this;
    }

    public PLVector3(float f11, float f12, float f13) {
        this.f113206x = f11;
        this.f113207y = f12;
        this.f113208z = f13;
    }

    public PLVector3 setValues(float f11, float f12, float f13) {
        this.f113206x = f11;
        this.f113207y = f12;
        this.f113208z = f13;
        return this;
    }
}
