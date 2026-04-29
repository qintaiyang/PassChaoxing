package com.chaoxing.core.opengl;

import java.nio.FloatBuffer;
import javax.microedition.khronos.opengles.GL10;
import p1079xa.C41349f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class GLCube extends C41349f {

    /* renamed from: A */
    public FloatBuffer[] f20979A;

    public GLCube() {
    }

    /* renamed from: T */
    public void mo24647T(GL10 gl2, Plane plane) {
        gl2.glDrawArrays(6, 0, 4);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Plane {
        Top(0, 0),
        Bottom(1, 1),
        Front(2, 0),
        Back(3, 1),
        Left(4, 0),
        Right(5, 1);

        public final int index;
        public final int order;

        Plane(int index, int order) {
            this.index = index;
            this.order = order;
        }
    }

    public GLCube(float x11, float y11, float z11) {
        m24648U(x11, y11, z11);
    }

    /* renamed from: U */
    public void m24648U(float x11, float y11, float z11) {
        float f11 = -z11;
        float f12 = -x11;
        float f13 = -y11;
        float[][] fArr = {new float[]{x11, y11, f11, f12, y11, f11, f12, y11, z11, x11, y11, z11}, new float[]{x11, f13, z11, f12, f13, z11, f12, f13, f11, x11, f13, f11}, new float[]{x11, y11, z11, f12, y11, z11, f12, f13, z11, x11, f13, z11}, new float[]{x11, f13, f11, f12, f13, f11, f12, y11, f11, x11, y11, f11}, new float[]{f12, y11, z11, f12, y11, f11, f12, f13, f11, f12, f13, z11}, new float[]{x11, y11, f11, x11, y11, z11, x11, f13, z11, x11, f13, f11}};
        this.f20979A = new FloatBuffer[6];
        for (int i11 = 0; i11 < 6; i11++) {
            this.f20979A[i11] = C41349f.m167389Q(fArr[i11]);
        }
    }

    @Override // p1079xa.C41349f
    /* renamed from: z */
    public void mo24649z(GL10 gl2) {
        super.mo24649z(gl2);
        if (this.f20979A != null) {
            for (Plane plane : Plane.values()) {
                gl2.glEnableClientState(32884);
                gl2.glVertexPointer(3, 5126, 0, this.f20979A[plane.index]);
                mo24647T(gl2, plane);
                gl2.glDisableClientState(32884);
            }
        }
    }
}
