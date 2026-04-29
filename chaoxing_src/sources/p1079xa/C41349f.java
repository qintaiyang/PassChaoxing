package p1079xa;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.view.animation.AnimationUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;
import javax.microedition.khronos.opengles.GL10;
import p1079xa.C41352i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"WrongCall"})
/* renamed from: xa.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41349f {

    /* renamed from: q */
    public static final int f150272q = 1;

    /* renamed from: r */
    public static final int f150273r = 2;

    /* renamed from: s */
    public static final int f150274s = 16;

    /* renamed from: t */
    public static final int f150275t = 32;

    /* renamed from: u */
    public static final int f150276u = 64;

    /* renamed from: v */
    public static final int f150277v = 112;

    /* renamed from: w */
    public static final int f150278w = 0;

    /* renamed from: x */
    public static final int f150279x = 256;

    /* renamed from: y */
    public static final int f150280y = 512;

    /* renamed from: z */
    public static final int f150281z = 768;

    /* renamed from: k */
    public AbstractC41344a f150292k;

    /* renamed from: l */
    public a f150293l;

    /* renamed from: m */
    public C41354k f150294m;

    /* renamed from: n */
    public C41352i f150295n;

    /* renamed from: p */
    public GL10 f150297p;

    /* renamed from: a */
    public C41355l f150282a = new C41355l(0.0f, 0.0f, 0.0f);

    /* renamed from: b */
    public float f150283b = 0.0f;

    /* renamed from: c */
    public float f150284c = 0.0f;

    /* renamed from: d */
    public float f150285d = 0.0f;

    /* renamed from: e */
    public float f150286e = 0.0f;

    /* renamed from: f */
    public float f150287f = 0.0f;

    /* renamed from: g */
    public float f150288g = 0.0f;

    /* renamed from: h */
    public float f150289h = 1.0f;

    /* renamed from: i */
    public float f150290i = 1.0f;

    /* renamed from: j */
    public float f150291j = 1.0f;

    /* renamed from: o */
    public int f150296o = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xa.f$a */
    public interface a {
        /* renamed from: a */
        void m167430a(C41349f glShape);

        /* renamed from: b */
        void m167431b(C41349f glShape);

        /* renamed from: c */
        void m167432c(C41349f glShape, int width, int height);
    }

    /* renamed from: P */
    public static ByteBuffer m167388P(byte[] data) {
        ByteBuffer byteBufferM167393e = m167393e(data.length);
        byteBufferM167393e.put(data);
        byteBufferM167393e.position(0);
        return byteBufferM167393e;
    }

    /* renamed from: Q */
    public static FloatBuffer m167389Q(float[] data) {
        FloatBuffer floatBufferM167394i = m167394i(data.length);
        floatBufferM167394i.put(data);
        floatBufferM167394i.position(0);
        return floatBufferM167394i;
    }

    /* renamed from: R */
    public static IntBuffer m167390R(int[] data) {
        IntBuffer intBufferM167395q = m167395q(data.length);
        intBufferM167395q.put(data);
        intBufferM167395q.position(0);
        return intBufferM167395q;
    }

    /* renamed from: S */
    public static ShortBuffer m167391S(short[] data) {
        ShortBuffer shortBufferM167387L = m167387L(data.length);
        shortBufferM167387L.put(data);
        shortBufferM167387L.position(0);
        return shortBufferM167387L;
    }

    /* renamed from: c */
    public void m167410c(Bitmap[] textures) {
        m167409b(0, textures, null);
    }

    /* renamed from: L */
    public static ShortBuffer m167387L(int length) {
        return m167392a(length * 2).asShortBuffer();
    }

    /* renamed from: a */
    public static ByteBuffer m167392a(int length) {
        return ByteBuffer.allocateDirect(length * 2).order(ByteOrder.nativeOrder());
    }

    /* renamed from: i */
    public static FloatBuffer m167394i(int length) {
        return m167392a(length * 4).asFloatBuffer();
    }

    /* renamed from: q */
    public static IntBuffer m167395q(int length) {
        return m167392a(length * 4).asIntBuffer();
    }

    /* renamed from: C */
    public void m167397C(float rx2, float ry2, float rz2) {
        this.f150286e = rx2;
        this.f150287f = ry2;
        this.f150288g = rz2;
    }

    /* renamed from: D */
    public void m167398D(float s11) {
        this.f150289h = s11;
        this.f150290i = s11;
        this.f150291j = s11;
    }

    /* renamed from: E */
    public void m167399E(float sx2, float sy2, float sz2) {
        this.f150289h = sx2;
        this.f150290i = sy2;
        this.f150291j = sz2;
    }

    /* renamed from: F */
    public void m167400F(AbstractC41344a anim) {
        this.f150292k = anim;
    }

    /* renamed from: G */
    public void m167401G(float x11, float y11, float z11) {
        C41355l c41355l = this.f150282a;
        c41355l.f150314a = x11;
        c41355l.f150315b = y11;
        c41355l.f150316c = z11;
    }

    /* renamed from: H */
    public void m167402H(a renderListener) {
        this.f150293l = renderListener;
    }

    /* renamed from: I */
    public void m167403I(C41352i textureLoader) {
        if ((this.f150296o & 2) == 2) {
            throw new IllegalStateException("setTextureLoader MUST be called before GLShape#onCreate.");
        }
        this.f150295n = textureLoader;
    }

    /* renamed from: J */
    public void m167404J(C41354k vboLoader) {
        if ((this.f150296o & 2) == 2) {
            throw new IllegalStateException("setVBOLoader MUST be called before GLShape#onCreate.");
        }
        this.f150294m = vboLoader;
    }

    /* renamed from: K */
    public void m167405K(int visibility) {
        this.f150296o = (visibility & 768) | (this.f150296o & (-769));
    }

    /* renamed from: M */
    public void mo167406M() {
        AbstractC41344a abstractC41344a = this.f150292k;
        if (abstractC41344a != null) {
            if (m167412f()) {
                abstractC41344a.m167353c();
            }
            if (!abstractC41344a.m167365o()) {
                abstractC41344a.mo167364n(this);
            }
            this.f150296o |= 1;
            m167428x();
        }
    }

    /* renamed from: O */
    public void m167408O(float x11, float y11, float z11) {
        this.f150283b = x11;
        this.f150284c = y11;
        this.f150285d = z11;
    }

    /* renamed from: b */
    public void m167409b(int start, Bitmap[] textures, C41352i.a textureConfig) {
        C41352i c41352i = this.f150295n;
        if (c41352i == null) {
            throw new IllegalStateException("textureLoader is null , sets the textureLoader with GLShape.setTextureLoader");
        }
        c41352i.m167438f(start, textures, textureConfig);
    }

    /* renamed from: d */
    public void m167411d(ByteBuffer vertexBuff, ByteBuffer indexBuff) {
        C41354k c41354k = this.f150294m;
        if (c41354k == null) {
            throw new IllegalStateException("vboLoader is null , sets the vboLoader with GLShape.setVBOLoader");
        }
        c41354k.m167449f(vertexBuff, indexBuff);
    }

    /* renamed from: f */
    public boolean m167412f() {
        return (this.f150296o & 1) == 1;
    }

    /* renamed from: g */
    public void m167413g() {
        AbstractC41344a abstractC41344a = this.f150292k;
        if (abstractC41344a != null) {
            abstractC41344a.m167353c();
        }
    }

    /* renamed from: h */
    public final void m167414h(GL10 gl2) {
        if ((this.f150296o & 768) != 0) {
            return;
        }
        C41354k c41354k = this.f150294m;
        if (c41354k != null && c41354k.mo167383b()) {
            this.f150294m.m167384c(gl2);
        }
        C41352i c41352i = this.f150295n;
        if (c41352i != null && c41352i.mo167383b()) {
            this.f150295n.m167384c(gl2);
        }
        a aVar = this.f150293l;
        if (aVar != null) {
            aVar.m167431b(this);
        }
        if (m167412f()) {
            if (!this.f150292k.mo167361k(AnimationUtils.currentAnimationTimeMillis(), this)) {
                this.f150296o &= -2;
                m167427w();
            }
        }
        if ((this.f150296o & 16) == 0) {
            gl2.glTranslatef(this.f150283b, this.f150284c, this.f150285d);
        }
        if ((this.f150296o & 32) == 0) {
            gl2.glScalef(this.f150289h, this.f150290i, this.f150291j);
        }
        if ((this.f150296o & 64) == 0) {
            gl2.glRotatef(this.f150286e, 1.0f, 0.0f, 0.0f);
            gl2.glRotatef(this.f150287f, 0.0f, 1.0f, 0.0f);
            gl2.glRotatef(this.f150288g, 0.0f, 0.0f, 1.0f);
        }
        C41355l c41355l = this.f150282a;
        gl2.glTranslatef(c41355l.f150314a, c41355l.f150315b, c41355l.f150316c);
        mo24649z(gl2);
    }

    /* renamed from: j */
    public AbstractC41344a m167415j() {
        return this.f150292k;
    }

    /* renamed from: k */
    public GL10 m167416k() {
        return this.f150297p;
    }

    /* renamed from: l */
    public final C41352i m167417l() {
        return this.f150295n;
    }

    /* renamed from: m */
    public final int m167418m(int k11) {
        return this.f150295n.m167441i(k11);
    }

    /* renamed from: n */
    public final C41354k m167419n() {
        return this.f150294m;
    }

    /* renamed from: o */
    public final int m167420o() {
        return this.f150294m.m167450g();
    }

    /* renamed from: p */
    public final int m167421p() {
        return this.f150294m.m167451h();
    }

    /* renamed from: r */
    public void m167422r(int flag) {
        this.f150296o = (flag & 112) | (this.f150296o & (-113));
    }

    /* renamed from: s */
    public void m167423s(boolean b11) {
        if (b11) {
            this.f150296o |= 64;
        } else {
            this.f150296o &= -65;
        }
    }

    /* renamed from: t */
    public void m167424t(boolean b11) {
        if (b11) {
            this.f150296o |= 32;
        } else {
            this.f150296o &= -33;
        }
    }

    /* renamed from: u */
    public void m167425u(boolean b11) {
        if (b11) {
            this.f150296o |= 16;
        } else {
            this.f150296o &= -17;
        }
    }

    /* renamed from: y */
    public void mo167429y(GL10 gl2) {
        C41354k c41354k = this.f150294m;
        if (c41354k != null) {
            c41354k.mo167385d(gl2);
        }
        C41352i c41352i = this.f150295n;
        if (c41352i != null) {
            c41352i.mo167385d(gl2);
        }
        a aVar = this.f150293l;
        if (aVar != null) {
            aVar.m167430a(this);
        }
        this.f150297p = gl2;
        this.f150296o |= 2;
    }

    /* renamed from: e */
    public static ByteBuffer m167393e(int length) {
        return m167392a(length);
    }

    /* renamed from: N */
    public void m167407N(AbstractC41344a anim) {
        m167400F(anim);
        mo167406M();
    }

    /* renamed from: v */
    public final void m167426v(GL10 gl2, int width, int height) {
        mo167396A(gl2, width, height);
        a aVar = this.f150293l;
        if (aVar != null) {
            aVar.m167432c(this, width, height);
        }
    }

    /* renamed from: z */
    public void mo24649z(GL10 gl2) {
    }

    /* renamed from: w */
    public void m167427w() {
    }

    /* renamed from: x */
    public void m167428x() {
    }

    /* renamed from: B */
    public void mo24909B(int width, int height) {
    }

    /* renamed from: A */
    public void mo167396A(GL10 gl2, int width, int height) {
    }
}
