package com.chaoxing.core.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.chaoxing.core.opengl.GLCube;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.nio.FloatBuffer;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import p1079xa.AbstractC41344a;
import p1079xa.AbstractC41353j;
import p1079xa.C41349f;
import p1079xa.C41351h;
import p1079xa.C41352i;
import p1079xa.C41355l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class GLViewSwitcher extends FrameLayout implements AbstractC41344a.a {

    /* renamed from: n */
    public static final int f21123n = 1;

    /* renamed from: o */
    public static final int f21124o = 4;

    /* renamed from: p */
    public static final int f21125p = 8;

    /* renamed from: q */
    public static final int f21126q = 16;

    /* renamed from: r */
    public static final int f21127r = 200;

    /* renamed from: s */
    public static final int f21128s = 700;

    /* renamed from: t */
    public static final FloatBuffer f21129t = C41349f.m167389Q(new float[]{0.0f, 0.0f, 0.0f, 1.0f});

    /* renamed from: a */
    public int f21130a;

    /* renamed from: b */
    public int f21131b;

    /* renamed from: c */
    public C41355l f21132c;

    /* renamed from: d */
    public GLSurfaceView f21133d;

    /* renamed from: e */
    public C6803h f21134e;

    /* renamed from: f */
    public C41349f f21135f;

    /* renamed from: g */
    public AbstractC41344a f21136g;

    /* renamed from: h */
    public AbstractC41344a f21137h;

    /* renamed from: i */
    public volatile int f21138i;

    /* renamed from: j */
    public View f21139j;

    /* renamed from: k */
    public int f21140k;

    /* renamed from: l */
    public int f21141l;

    /* renamed from: m */
    public float f21142m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.core.widget.GLViewSwitcher$a */
    public class RunnableC6796a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC6796a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            View childAt = GLViewSwitcher.this.getChildAt(1);
            if (childAt != null) {
                childAt.setVisibility(8);
                GLViewSwitcher.this.removeViewInLayout(childAt);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.core.widget.GLViewSwitcher$b */
    public class RunnableC6797b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC6797b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            GLViewSwitcher.this.f21139j.setVisibility(0);
            if (GLViewSwitcher.this.f21139j != GLViewSwitcher.this.getChildAt(1)) {
                GLViewSwitcher gLViewSwitcher = GLViewSwitcher.this;
                gLViewSwitcher.addView(gLViewSwitcher.f21139j);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.core.widget.GLViewSwitcher$c */
    public class RunnableC6798c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC6798c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            GLViewSwitcher.this.m24901r();
            GLViewSwitcher.m24887f(GLViewSwitcher.this, -2);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.core.widget.GLViewSwitcher$d */
    public class RunnableC6799d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC6799d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            View childAt = GLViewSwitcher.this.getChildAt(1);
            if (childAt != null) {
                childAt.setVisibility(8);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.widget.GLViewSwitcher$f */
    public static class C6801f extends GLCube {

        /* renamed from: B */
        public FloatBuffer[] f21144B;

        /* renamed from: C */
        public FloatBuffer[] f21145C;

        /* renamed from: D */
        public C41352i f21146D;

        @Override // com.chaoxing.core.opengl.GLCube
        /* renamed from: T */
        public void mo24647T(GL10 gl2, GLCube.Plane plane) {
            FloatBuffer[] floatBufferArr;
            int i11 = C6800e.f21143a[plane.ordinal()];
            if (i11 != 3 && i11 != 4) {
                if (i11 == 5 || i11 == 6) {
                    gl2.glEnableClientState(32886);
                    gl2.glColorPointer(4, 5126, 0, this.f21145C[plane.order]);
                    super.mo24647T(gl2, plane);
                    gl2.glDisableClientState(32886);
                    return;
                }
                return;
            }
            C41352i c41352i = this.f21146D;
            if (c41352i == null || !c41352i.mo167382a() || (floatBufferArr = this.f21144B) == null || floatBufferArr[plane.order] == null) {
                super.mo24647T(gl2, plane);
                return;
            }
            gl2.glEnable(3553);
            gl2.glBindTexture(3553, m167418m(plane.order));
            gl2.glEnableClientState(32888);
            gl2.glTexCoordPointer(2, 5126, 0, this.f21144B[plane.order]);
            super.mo24647T(gl2, plane);
            gl2.glDisableClientState(32888);
            gl2.glDisable(3553);
        }

        public C6801f(float x11, float y11, float z11) {
            super(x11, y11, z11);
            float[][] fArr = {new float[]{0.97f, 0.84f, 0.59f, 1.0f, 0.46f, 0.3f, 0.18f, 1.0f, 0.62f, 0.4f, 0.24f, 1.0f, 0.97f, 0.84f, 0.59f, 1.0f}, new float[]{0.46f, 0.3f, 0.18f, 1.0f, 0.97f, 0.84f, 0.59f, 1.0f, 0.97f, 0.84f, 0.59f, 1.0f, 0.62f, 0.4f, 0.24f, 1.0f}};
            FloatBuffer[] floatBufferArr = new FloatBuffer[2];
            this.f21145C = floatBufferArr;
            floatBufferArr[GLCube.Plane.Left.order] = C41349f.m167389Q(fArr[0]);
            this.f21145C[GLCube.Plane.Right.order] = C41349f.m167389Q(fArr[1]);
            C41352i c41352i = new C41352i(2);
            this.f21146D = c41352i;
            m167403I(c41352i);
        }

        @Override // p1079xa.C41349f
        /* renamed from: B */
        public void mo24909B(int width, int height) {
            super.mo24909B(width, height);
            m24910V(width, height);
        }

        /* renamed from: V */
        public void m24910V(int width, int height) {
            float fM167448e = width / AbstractC41353j.m167448e(width);
            float fM167448e2 = height / AbstractC41353j.m167448e(height);
            float[][] fArr = {new float[]{fM167448e, 0.0f, 0.0f, 0.0f, 0.0f, fM167448e2, fM167448e, fM167448e2}, new float[]{0.0f, fM167448e2, fM167448e, fM167448e2, fM167448e, 0.0f, 0.0f, 0.0f}};
            FloatBuffer[] floatBufferArr = new FloatBuffer[2];
            this.f21144B = floatBufferArr;
            floatBufferArr[GLCube.Plane.Front.order] = C41349f.m167389Q(fArr[0]);
            this.f21144B[GLCube.Plane.Back.order] = C41349f.m167389Q(fArr[1]);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.widget.GLViewSwitcher$g */
    public interface InterfaceC6802g {
        /* renamed from: a */
        AbstractC41344a m24911a(AbstractC41344a anim, boolean next);

        /* renamed from: b */
        boolean m24912b(AbstractC41344a anim, boolean next);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.widget.GLViewSwitcher$h */
    public class C6803h extends C41351h {
        public C6803h() {
        }

        public /* synthetic */ C6803h(GLViewSwitcher gLViewSwitcher, RunnableC6796a runnableC6796a) {
            this();
        }

        @Override // p1079xa.C41351h
        /* renamed from: a */
        public void mo24913a(GL10 gl2, EGLConfig config) {
            super.mo24913a(gl2, config);
            gl2.glFogfv(2918, GLViewSwitcher.f21129t);
            gl2.glFogf(2914, 1.0f);
            gl2.glHint(3156, 4352);
            gl2.glFogf(2915, -GLViewSwitcher.this.f21132c.f150316c);
            gl2.glFogf(2916, (-GLViewSwitcher.this.f21132c.f150316c) + 1.0f);
            gl2.glFogx(2917, 9729);
            gl2.glEnable(2912);
        }

        @Override // p1079xa.C41351h
        /* renamed from: b */
        public void mo24914b(GL10 gl2) {
            super.mo24914b(gl2);
            gl2.glTranslatef(GLViewSwitcher.this.f21132c.f150314a, GLViewSwitcher.this.f21132c.f150315b, GLViewSwitcher.this.f21132c.f150316c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.widget.GLViewSwitcher$i */
    public static class C6804i extends AbstractC41344a {

        /* renamed from: l */
        public static final int f21148l = 180;

        /* renamed from: m */
        public static final float f21149m = 0.5f;

        /* renamed from: k */
        public boolean f21150k;

        @Override // p1079xa.AbstractC41344a
        /* renamed from: a */
        public void mo24915a(float interpolatedTime, C41349f target) {
            if (this.f21150k) {
                target.f150287f = (-180.0f) * interpolatedTime;
                target.f150285d = ((float) Math.sin(interpolatedTime * 3.141592653589793d)) * (-0.5f);
            } else {
                target.f150287f = 180.0f * interpolatedTime;
                target.f150285d = ((float) Math.sin(interpolatedTime * 3.141592653589793d)) * (-0.5f);
            }
        }

        public C6804i(boolean n11) {
            this.f21150k = n11;
        }
    }

    public GLViewSwitcher(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f21130a = 200;
        this.f21132c = new C41355l(0.0f, 0.0f, -1.26f);
        this.f21138i = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C25727R.styleable.GLViewSwitcher, defStyle, 0);
        this.f21131b = typedArrayObtainStyledAttributes.getInt(C25727R.styleable.GLViewSwitcher_animationDuration, 700);
        if (typedArrayObtainStyledAttributes.getBoolean(C25727R.styleable.GLViewSwitcher_dynamic, false)) {
            this.f21138i |= 4;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(C25727R.styleable.GLViewSwitcher_zOrderOnTop, false)) {
            this.f21138i |= 8;
        }
        this.f21142m = typedArrayObtainStyledAttributes.getFloat(C25727R.styleable.GLViewSwitcher_zdeep, 0.04f);
        this.f21132c.f150316c = typedArrayObtainStyledAttributes.getFloat(C25727R.styleable.GLViewSwitcher_originZ, -1.26f);
        typedArrayObtainStyledAttributes.recycle();
        this.f21134e = new C6803h(this, null);
    }

    /* renamed from: u */
    public boolean m24904u(View v11) {
        return m24905v(v11, null);
    }

    /* renamed from: w */
    public boolean m24906w(View v11) {
        return m24907x(v11, null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.widget.GLViewSwitcher$e */
    public static /* synthetic */ class C6800e {

        /* renamed from: a */
        public static final /* synthetic */ int[] f21143a;

        static {
            int[] iArr = new int[GLCube.Plane.values().length];
            f21143a = iArr;
            try {
                iArr[GLCube.Plane.Top.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21143a[GLCube.Plane.Bottom.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21143a[GLCube.Plane.Front.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21143a[GLCube.Plane.Back.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f21143a[GLCube.Plane.Left.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f21143a[GLCube.Plane.Right.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* renamed from: f */
    public static /* synthetic */ int m24887f(GLViewSwitcher gLViewSwitcher, int i11) {
        int i12 = i11 & gLViewSwitcher.f21138i;
        gLViewSwitcher.f21138i = i12;
        return i12;
    }

    @Override // p1079xa.AbstractC41344a.a
    /* renamed from: a */
    public void mo24888a(AbstractC41344a animation) {
        animation.mo167371u(0L);
        animation.m167370t(false);
        post(new RunnableC6797b());
        postDelayed(new RunnableC6798c(), this.f21130a);
    }

    public C41349f getGLShape() {
        if (this.f21135f == null) {
            this.f21135f = mo24893j();
        }
        return this.f21135f;
    }

    public AbstractC41344a getNextAnimation() {
        if (this.f21136g == null) {
            this.f21136g = mo24894k();
        }
        return this.f21136g;
    }

    public AbstractC41344a getPreviousAnimation() {
        if (this.f21137h == null) {
            this.f21137h = mo24895l();
        }
        return this.f21137h;
    }

    public float getZdeep() {
        return this.f21142m;
    }

    /* renamed from: h */
    public final GLSurfaceView m24891h() {
        GLSurfaceView gLSurfaceView;
        if ((this.f21138i & 4) == 0 && (gLSurfaceView = this.f21133d) != null) {
            gLSurfaceView.setVisibility(0);
            return this.f21133d;
        }
        GLSurfaceView gLSurfaceView2 = new GLSurfaceView(getContext());
        if ((this.f21138i & 8) == 8) {
            gLSurfaceView2.setZOrderOnTop(true);
        }
        gLSurfaceView2.setRenderer(this.f21134e);
        gLSurfaceView2.setLayoutParams(generateDefaultLayoutParams());
        addView(gLSurfaceView2, 0);
        return gLSurfaceView2;
    }

    /* renamed from: i */
    public void m24892i() {
        this.f21138i &= -2;
    }

    /* renamed from: j */
    public C41349f mo24893j() {
        return new C6801f(0.5f, 0.5f, this.f21142m);
    }

    /* renamed from: k */
    public AbstractC41344a mo24894k() {
        return new C6804i(true);
    }

    /* renamed from: l */
    public AbstractC41344a mo24895l() {
        return new C6804i(false);
    }

    /* renamed from: m */
    public boolean m24896m() {
        return (this.f21138i & 1) == 0;
    }

    /* renamed from: o */
    public void m24898o() {
        GLSurfaceView gLSurfaceView = this.f21133d;
        if (gLSurfaceView != null) {
            gLSurfaceView.onPause();
        }
    }

    /* renamed from: p */
    public void m24899p() {
        GLSurfaceView gLSurfaceView = this.f21133d;
        if (gLSurfaceView != null) {
            gLSurfaceView.onResume();
        }
    }

    /* renamed from: q */
    public boolean m24900q() {
        if ((this.f21138i & 1) != 0) {
            return false;
        }
        this.f21133d = m24891h();
        this.f21138i |= 1;
        postDelayed(new RunnableC6799d(), 200L);
        return true;
    }

    /* renamed from: r */
    public final void m24901r() {
        if (this.f21133d == null) {
            return;
        }
        if ((this.f21138i & 4) == 0) {
            this.f21133d.setVisibility(8);
        } else {
            removeViewInLayout(this.f21133d);
        }
    }

    /* renamed from: s */
    public void m24902s(AbstractC41344a next, AbstractC41344a previous) {
        this.f21136g = next;
        this.f21137h = previous;
    }

    public void setAnimationDuration(int t11) {
        this.f21131b = t11;
        AbstractC41344a abstractC41344a = this.f21136g;
        if (abstractC41344a != null) {
            abstractC41344a.mo167368r(t11);
        }
        AbstractC41344a abstractC41344a2 = this.f21137h;
        if (abstractC41344a2 != null) {
            abstractC41344a2.mo167368r(this.f21131b);
        }
    }

    public void setGlShape(C41349f glShape) {
        this.f21135f = glShape;
    }

    public void setShortDelay(int t11) {
        this.f21130a = t11;
    }

    public void setZdeep(float zdeep) {
        this.f21142m = zdeep;
    }

    /* renamed from: t */
    public void m24903t(float x11, float y11, float z11) {
        this.f21132c.m167458f(x11, y11, z11);
    }

    /* renamed from: v */
    public boolean m24905v(View v11, InterfaceC6802g configer) {
        if ((this.f21138i & 1) != 0) {
            return false;
        }
        m24908y(v11, true, configer);
        return true;
    }

    /* renamed from: x */
    public boolean m24907x(View v11, InterfaceC6802g configer) {
        if ((this.f21138i & 1) != 0) {
            return false;
        }
        m24908y(v11, false, configer);
        return true;
    }

    /* renamed from: y */
    public void m24908y(View decorView, boolean next, InterfaceC6802g configer) {
        AbstractC41344a abstractC41344aM24911a;
        if (decorView == null) {
            throw new IllegalArgumentException();
        }
        AbstractC41344a abstractC41344a = next ? this.f21136g : this.f21137h;
        if (abstractC41344a != null) {
            abstractC41344a.mo167372v(-1L);
        }
        boolean zM24912b = configer != null ? configer.m24912b(abstractC41344a, next) : true;
        View view = this.f21139j;
        boolean z11 = view == decorView;
        if (view == null) {
            this.f21133d = m24891h();
            if (decorView.getVisibility() != 0) {
                decorView.setVisibility(0);
            }
            addView(decorView);
            m24901r();
        } else if (configer == null || zM24912b) {
            this.f21133d = m24891h();
            this.f21138i |= 1;
            if (!z11) {
                Bitmap[] bitmapArr = {m24897n(this.f21139j), m24897n(decorView)};
                mo24890g(bitmapArr, next);
                this.f21135f.m167410c(bitmapArr);
            }
            if (configer != null && (abstractC41344aM24911a = configer.m24911a(abstractC41344a, next)) != null) {
                abstractC41344a = abstractC41344aM24911a;
            }
            this.f21135f.m167413g();
            this.f21135f.m167400F(abstractC41344a);
            this.f21135f.mo167406M();
            if (!z11) {
                postDelayed(new RunnableC6796a(), 200L);
            }
        } else {
            view.setVisibility(8);
            removeViewInLayout(this.f21139j);
            if (decorView.getVisibility() != 0) {
                decorView.setVisibility(0);
            }
            addView(decorView);
        }
        this.f21139j = decorView;
    }

    /* renamed from: n */
    public Bitmap m24897n(View v11) {
        return AbstractC41353j.m167446c(v11, getMeasuredWidth(), getMeasuredHeight(), this.f21140k, this.f21141l);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top2, int right, int bottom) {
        super.onLayout(changed, left, top2, right, bottom);
        if ((this.f21138i & 16) == 0) {
            this.f21138i |= 16;
            this.f21135f = getGLShape();
            this.f21136g = getNextAnimation();
            this.f21137h = getPreviousAnimation();
            this.f21136g.mo167368r(this.f21131b);
            this.f21136g.m167367q(this);
            this.f21137h.mo167368r(this.f21131b);
            this.f21137h.m167367q(this);
            this.f21134e.m167437d(this.f21135f);
        }
        if (changed) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            this.f21135f.mo24909B(measuredWidth, measuredHeight);
            this.f21140k = AbstractC41353j.m167448e(measuredWidth);
            this.f21141l = AbstractC41353j.m167448e(measuredHeight);
        }
    }

    public GLViewSwitcher(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public GLViewSwitcher(Context context) {
        this(context, null);
    }

    @Override // p1079xa.AbstractC41344a.a
    /* renamed from: b */
    public void mo24889b(AbstractC41344a animation) {
    }

    /* renamed from: g */
    public void mo24890g(Bitmap[] bitmap, boolean next) {
    }
}
