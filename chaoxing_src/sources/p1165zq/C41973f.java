package p1165zq;

import android.content.Context;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: zq.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41973f {

    /* renamed from: A */
    public static final float f152492A = 0.5f;

    /* renamed from: B */
    public static final int f152493B = 0;

    /* renamed from: C */
    public static final int f152494C = 1;

    /* renamed from: D */
    public static final int f152495D = 2;

    /* renamed from: y */
    public static final String f152496y = "ScaleGestureDetectorApi27";

    /* renamed from: z */
    public static final long f152497z = 128;

    /* renamed from: a */
    public final Context f152498a;

    /* renamed from: b */
    public final b f152499b;

    /* renamed from: c */
    public float f152500c;

    /* renamed from: d */
    public float f152501d;

    /* renamed from: e */
    public boolean f152502e;

    /* renamed from: f */
    public boolean f152503f;

    /* renamed from: g */
    public float f152504g;

    /* renamed from: h */
    public float f152505h;

    /* renamed from: i */
    public float f152506i;

    /* renamed from: j */
    public float f152507j;

    /* renamed from: k */
    public float f152508k;

    /* renamed from: l */
    public float f152509l;

    /* renamed from: m */
    public float f152510m;

    /* renamed from: n */
    public long f152511n;

    /* renamed from: o */
    public long f152512o;

    /* renamed from: p */
    public boolean f152513p;

    /* renamed from: q */
    public int f152514q;

    /* renamed from: r */
    public int f152515r;

    /* renamed from: s */
    public final Handler f152516s;

    /* renamed from: t */
    public float f152517t;

    /* renamed from: u */
    public float f152518u;

    /* renamed from: v */
    public int f152519v;

    /* renamed from: w */
    public GestureDetector f152520w;

    /* renamed from: x */
    public boolean f152521x;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: zq.f$a */
    public class a extends GestureDetector.SimpleOnGestureListener {
        public a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent e11) {
            C41973f.this.f152517t = e11.getX();
            C41973f.this.f152518u = e11.getY();
            C41973f.this.f152519v = 1;
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: zq.f$b */
    public interface b {
        /* renamed from: a */
        void mo169997a(C41973f var1);

        /* renamed from: b */
        boolean mo169998b(C41973f var1);

        /* renamed from: c */
        boolean mo169999c(C41973f var1);
    }

    public C41973f(Context context, b listener) {
        this(context, listener, null);
    }

    public C41973f(Context context, b listener, Handler handler) {
        this.f152519v = 0;
        this.f152498a = context;
        this.f152499b = listener;
        this.f152514q = ViewConfiguration.get(context).getScaledTouchSlop() * 2;
        context.getResources();
        this.f152515r = 1;
        this.f152516s = handler;
        int i11 = context.getApplicationInfo().targetSdkVersion;
        if (i11 > 18) {
            m169994w(true);
        }
        if (i11 > 22) {
            m169996y(true);
        }
    }

    /* renamed from: d */
    public float m169975d() {
        return this.f152504g;
    }

    /* renamed from: e */
    public float m169976e() {
        return this.f152507j;
    }

    /* renamed from: f */
    public float m169977f() {
        return this.f152508k;
    }

    /* renamed from: g */
    public long m169978g() {
        return this.f152511n;
    }

    /* renamed from: h */
    public float m169979h() {
        return this.f152500c;
    }

    /* renamed from: i */
    public float m169980i() {
        return this.f152501d;
    }

    /* renamed from: j */
    public int m169981j() {
        return this.f152515r;
    }

    /* renamed from: k */
    public float m169982k() {
        return this.f152505h;
    }

    /* renamed from: l */
    public float m169983l() {
        return this.f152509l;
    }

    /* renamed from: m */
    public float m169984m() {
        return this.f152510m;
    }

    /* renamed from: o */
    public int m169986o() {
        return this.f152514q;
    }

    /* renamed from: p */
    public long m169987p() {
        return this.f152511n - this.f152512o;
    }

    /* renamed from: q */
    public final boolean m169988q() {
        return this.f152519v != 0;
    }

    /* renamed from: r */
    public boolean m169989r() {
        return this.f152513p;
    }

    /* renamed from: s */
    public boolean m169990s() {
        return this.f152502e;
    }

    /* renamed from: t */
    public boolean m169991t() {
        return this.f152503f;
    }

    /* renamed from: u */
    public boolean m169992u(MotionEvent event) {
        float f11;
        float f12;
        this.f152511n = event.getEventTime();
        int actionMasked = event.getActionMasked();
        if (this.f152502e) {
            this.f152520w.onTouchEvent(event);
        }
        int pointerCount = event.getPointerCount();
        boolean z11 = (event.getButtonState() & 32) != 0;
        boolean z12 = this.f152519v == 2 && !z11;
        boolean z13 = actionMasked == 1 || actionMasked == 3 || z12;
        float fAbs = 0.0f;
        if (actionMasked == 0 || z13) {
            if (this.f152513p) {
                this.f152499b.mo169997a(this);
                this.f152513p = false;
                this.f152506i = 0.0f;
                this.f152519v = 0;
            } else if (m169988q() && z13) {
                this.f152513p = false;
                this.f152506i = 0.0f;
                this.f152519v = 0;
            }
            if (z13) {
                return true;
            }
        }
        if (!this.f152513p && this.f152503f && !m169988q() && !z13 && z11) {
            this.f152517t = event.getX();
            this.f152518u = event.getY();
            this.f152519v = 2;
            this.f152506i = 0.0f;
        }
        boolean z14 = actionMasked == 0 || actionMasked == 6 || actionMasked == 5 || z12;
        boolean z15 = actionMasked == 6;
        int actionIndex = z15 ? event.getActionIndex() : -1;
        int i11 = z15 ? pointerCount - 1 : pointerCount;
        if (m169988q()) {
            f12 = this.f152517t;
            f11 = this.f152518u;
            if (event.getY() < f11) {
                this.f152521x = true;
            } else {
                this.f152521x = false;
            }
        } else {
            float x11 = 0.0f;
            float y11 = 0.0f;
            for (int i12 = 0; i12 < pointerCount; i12++) {
                if (actionIndex != i12) {
                    x11 += event.getX(i12);
                    y11 += event.getY(i12);
                }
            }
            float f13 = i11;
            float f14 = x11 / f13;
            f11 = y11 / f13;
            f12 = f14;
        }
        float fAbs2 = 0.0f;
        for (int i13 = 0; i13 < pointerCount; i13++) {
            if (actionIndex != i13) {
                fAbs += Math.abs(event.getX(i13) - f12);
                fAbs2 += Math.abs(event.getY(i13) - f11);
            }
        }
        float f15 = i11;
        float f16 = (fAbs / f15) * 2.0f;
        float f17 = (fAbs2 / f15) * 2.0f;
        float fHypot = m169988q() ? f17 : (float) Math.hypot(f16, f17);
        boolean z16 = this.f152513p;
        this.f152500c = f12;
        this.f152501d = f11;
        if (!m169988q() && this.f152513p && (fHypot < this.f152515r || z14)) {
            this.f152499b.mo169997a(this);
            this.f152513p = false;
            this.f152506i = fHypot;
        }
        if (z14) {
            this.f152507j = f16;
            this.f152509l = f16;
            this.f152508k = f17;
            this.f152510m = f17;
            this.f152504g = fHypot;
            this.f152505h = fHypot;
            this.f152506i = fHypot;
        }
        int i14 = m169988q() ? this.f152514q : this.f152515r;
        if (!this.f152513p && fHypot >= i14 && (z16 || Math.abs(fHypot - this.f152506i) > this.f152514q)) {
            this.f152507j = f16;
            this.f152509l = f16;
            this.f152508k = f17;
            this.f152510m = f17;
            this.f152504g = fHypot;
            this.f152505h = fHypot;
            this.f152512o = this.f152511n;
            this.f152513p = this.f152499b.mo169998b(this);
        }
        if (actionMasked == 2) {
            this.f152507j = f16;
            this.f152508k = f17;
            this.f152504g = fHypot;
            if (this.f152513p ? this.f152499b.mo169999c(this) : true) {
                this.f152509l = this.f152507j;
                this.f152510m = this.f152508k;
                this.f152505h = this.f152504g;
                this.f152512o = this.f152511n;
            }
        }
        return true;
    }

    /* renamed from: v */
    public void m169993v(int minSpan) {
        this.f152515r = minSpan;
    }

    /* renamed from: w */
    public void m169994w(boolean scales) {
        this.f152502e = scales;
        if (scales && this.f152520w == null) {
            this.f152520w = new GestureDetector(this.f152498a, new a(), this.f152516s);
        }
    }

    /* renamed from: x */
    public void m169995x(int spanSlop) {
        this.f152514q = spanSlop;
    }

    /* renamed from: y */
    public void m169996y(boolean scales) {
        this.f152503f = scales;
    }

    /* renamed from: n */
    public float m169985n() {
        boolean z11;
        if (!m169988q()) {
            float f11 = this.f152505h;
            if (f11 <= 0.0f) {
                return 1.0f;
            }
            return this.f152504g / f11;
        }
        boolean z12 = this.f152521x;
        if ((z12 && this.f152504g < this.f152505h) || (!z12 && this.f152504g > this.f152505h)) {
            z11 = true;
        } else {
            z11 = false;
        }
        float fAbs = Math.abs(1.0f - (this.f152504g / this.f152505h)) * 0.5f;
        if (this.f152505h <= 0.0f) {
            return 1.0f;
        }
        if (z11) {
            return fAbs + 1.0f;
        }
        return 1.0f - fAbs;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: zq.f$c */
    public static class c implements ScaleGestureDetector.OnScaleGestureListener {
        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector detector) {
            return false;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector detector) {
            return true;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector detector) {
        }
    }
}
