package p1079xa;

import android.opengl.GLSurfaceView;
import android.opengl.GLU;
import com.alibaba.android.arouter.utils.C3734b;
import com.p457uc.crashsdk.export.LogType;
import com.umeng.analytics.pro.C30847q;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xa.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41351h implements GLSurfaceView.Renderer {

    /* renamed from: a */
    public C41349f f150299a;

    /* renamed from: c */
    public void m167436c(GL10 gl2, int width, int height) {
        gl2.glViewport(0, 0, width, height);
        gl2.glMatrixMode(5889);
        gl2.glLoadIdentity();
        GLU.gluPerspective(gl2, 45.0f, 1.0f, 0.01f, 100.0f);
        gl2.glMatrixMode(5888);
        gl2.glLoadIdentity();
    }

    /* renamed from: a */
    public void mo24913a(GL10 gl2, EGLConfig config) {
        gl2.glFrontFace(2305);
        gl2.glShadeModel(7425);
        gl2.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        gl2.glClearDepthf(1.0f);
        gl2.glEnable(2929);
        gl2.glDepthFunc(515);
        gl2.glEnable(2884);
        gl2.glCullFace(1029);
        gl2.glHint(3152, C30847q.a.f118637m);
    }

    /* renamed from: b */
    public void mo24914b(GL10 gl2) {
        gl2.glClear(LogType.UNEXP_RESTART);
        gl2.glLoadIdentity();
    }

    /* renamed from: d */
    public void m167437d(C41349f glShape) {
        this.f150299a = glShape;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onDrawFrame(GL10 gl2) {
        mo24914b(gl2);
        C41349f c41349f = this.f150299a;
        if (c41349f != null) {
            c41349f.m167414h(gl2);
        }
        int iGlGetError = gl2.glGetError();
        if (iGlGetError == 0) {
            return;
        }
        throw new RuntimeException("Opengl got a error(" + iGlGetError + ") " + GLU.gluErrorString(iGlGetError) + C3734b.f7400h);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 gl2, int width, int height) {
        m167436c(gl2, width, height);
        C41349f c41349f = this.f150299a;
        if (c41349f != null) {
            c41349f.m167426v(gl2, width, height);
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceCreated(GL10 gl2, EGLConfig config) {
        mo24913a(gl2, config);
        C41349f c41349f = this.f150299a;
        if (c41349f != null) {
            c41349f.mo167429y(gl2);
        }
    }
}
