package com.panoramagl.structs;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLVertex implements PLIStruct<PLVertex> {

    /* renamed from: x */
    public float f113219x;

    /* renamed from: y */
    public float f113220y;

    /* renamed from: z */
    public float f113221z;

    public PLVertex() {
        this(0.0f, 0.0f, 0.0f);
    }

    public static PLVertex PLVertexMake() {
        return new PLVertex();
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof PLVertex)) {
            if (this == obj) {
                return true;
            }
            PLVertex pLVertex = (PLVertex) obj;
            if (this.f113219x == pLVertex.f113219x && this.f113220y == pLVertex.f113220y && this.f113221z == pLVertex.f113221z) {
                return true;
            }
        }
        return false;
    }

    public PLVertex(PLVertex pLVertex) {
        this(pLVertex.f113219x, pLVertex.f113220y, pLVertex.f113221z);
    }

    public static PLVertex PLVertexMake(PLVertex pLVertex) {
        return new PLVertex(pLVertex);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.panoramagl.structs.PLIStruct
    public PLVertex clone() {
        return new PLVertex(this.f113219x, this.f113220y, this.f113221z);
    }

    @Override // com.panoramagl.structs.PLIStruct
    public boolean isResetted() {
        return this.f113219x == 0.0f && this.f113220y == 0.0f && this.f113221z == 0.0f;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.panoramagl.structs.PLIStruct
    public PLVertex reset() {
        this.f113221z = 0.0f;
        this.f113220y = 0.0f;
        this.f113219x = 0.0f;
        return this;
    }

    @Override // com.panoramagl.structs.PLIStruct
    public PLVertex setValues(PLVertex pLVertex) {
        this.f113219x = pLVertex.f113219x;
        this.f113220y = pLVertex.f113220y;
        this.f113221z = pLVertex.f113221z;
        return this;
    }

    public PLVertex(float f11, float f12, float f13) {
        this.f113219x = f11;
        this.f113220y = f12;
        this.f113221z = f13;
    }

    public static PLVertex PLVertexMake(float f11, float f12, float f13) {
        return new PLVertex(f11, f12, f13);
    }

    public PLVertex setValues(float f11, float f12, float f13) {
        this.f113219x = f11;
        this.f113220y = f12;
        this.f113221z = f13;
        return this;
    }
}
