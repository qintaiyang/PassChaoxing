package p1079xa;

import java.nio.FloatBuffer;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xa.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41347d extends C41349f {

    /* renamed from: A */
    public FloatBuffer f150270A;

    public C41347d() {
    }

    /* renamed from: T */
    public void m167380T(GL10 gl2) {
        gl2.glDrawArrays(6, 0, 4);
    }

    /* renamed from: U */
    public void m167381U(float x11, float y11) {
        float f11 = -x11;
        float f12 = -y11;
        this.f150270A = C41349f.m167389Q(new float[]{x11, y11, f11, y11, f11, f12, x11, f12});
    }

    public C41347d(float x11, float y11) {
        m167381U(x11, y11);
    }

    @Override // p1079xa.C41349f
    /* renamed from: z */
    public void mo24649z(GL10 gl2) {
        super.mo24649z(gl2);
        gl2.glEnableClientState(32884);
        gl2.glVertexPointer(2, 5126, 0, this.f150270A);
        m167380T(gl2);
        gl2.glDisableClientState(32884);
    }
}
