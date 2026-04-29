package com.chaoxing.library.app.swipeback;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.chaoxing.android.log.C6335d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.library.app.swipeback.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8126h {

    /* renamed from: A */
    public static final int f26429A = 2;

    /* renamed from: B */
    public static final int f26430B = 1;

    /* renamed from: C */
    public static final int f26431C = 2;

    /* renamed from: D */
    public static final int f26432D = 4;

    /* renamed from: E */
    public static final int f26433E = 8;

    /* renamed from: F */
    public static final int f26434F = 15;

    /* renamed from: G */
    public static final int f26435G = 1;

    /* renamed from: H */
    public static final int f26436H = 2;

    /* renamed from: I */
    public static final int f26437I = 3;

    /* renamed from: J */
    public static final int f26438J = 20;

    /* renamed from: K */
    public static final int f26439K = 256;

    /* renamed from: L */
    public static final int f26440L = 600;

    /* renamed from: M */
    public static final Interpolator f26441M = new a();

    /* renamed from: w */
    public static final String f26442w = "ViewDragHelper";

    /* renamed from: x */
    public static final int f26443x = -1;

    /* renamed from: y */
    public static final int f26444y = 0;

    /* renamed from: z */
    public static final int f26445z = 1;

    /* renamed from: a */
    public int f26446a;

    /* renamed from: b */
    public int f26447b;

    /* renamed from: d */
    public float[] f26449d;

    /* renamed from: e */
    public float[] f26450e;

    /* renamed from: f */
    public float[] f26451f;

    /* renamed from: g */
    public float[] f26452g;

    /* renamed from: h */
    public int[] f26453h;

    /* renamed from: i */
    public int[] f26454i;

    /* renamed from: j */
    public int[] f26455j;

    /* renamed from: k */
    public int f26456k;

    /* renamed from: l */
    public VelocityTracker f26457l;

    /* renamed from: m */
    public float f26458m;

    /* renamed from: n */
    public float f26459n;

    /* renamed from: o */
    public int f26460o;

    /* renamed from: p */
    public int f26461p;

    /* renamed from: q */
    public OverScroller f26462q;

    /* renamed from: r */
    public final c f26463r;

    /* renamed from: s */
    public View f26464s;

    /* renamed from: t */
    public boolean f26465t;

    /* renamed from: u */
    public final ViewGroup f26466u;

    /* renamed from: c */
    public int f26448c = -1;

    /* renamed from: v */
    public final Runnable f26467v = new b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.library.app.swipeback.h$a */
    public class a implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float t11) {
            float f11 = t11 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.library.app.swipeback.h$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8126h.this.m31157Q(0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: K */
    public boolean m31151K(@Nullable View view, int x11, int y11) {
        return view != null && x11 >= view.getLeft() && x11 < view.getRight() && y11 >= view.getTop() && y11 < view.getBottom();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.chaoxing.library.app.swipeback.h$c] */
    /* renamed from: N */
    public final void m31154N(float f11, float f12, int i11) {
        boolean zM31170e = m31170e(f11, f12, i11, 1);
        boolean z11 = zM31170e;
        if (m31170e(f12, f11, i11, 4)) {
            z11 = (zM31170e ? 1 : 0) | 4;
        }
        boolean z12 = z11;
        if (m31170e(f11, f12, i11, 2)) {
            z12 = (z11 ? 1 : 0) | 2;
        }
        ?? r02 = z12;
        if (m31170e(f12, f11, i11, 8)) {
            r02 = (z12 ? 1 : 0) | 8;
        }
        if (r02 != 0) {
            int[] iArr = this.f26454i;
            iArr[i11] = iArr[i11] | r02;
            this.f26463r.mo31102g(r02, i11);
        }
    }

    /* renamed from: c */
    public void m31168c() {
        this.f26448c = -1;
        m31176k();
        VelocityTracker velocityTracker = this.f26457l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f26457l = null;
        }
    }

    /* renamed from: h */
    public final boolean m31173h(View child, float dx2, float dy2) {
        if (child == null) {
            return false;
        }
        boolean z11 = this.f26463r.mo31099d(child) > 0;
        boolean z12 = this.f26463r.mo31100e(child) > 0;
        if (!z11 || !z12) {
            return z11 ? Math.abs(dx2) > ((float) this.f26447b) : z12 && Math.abs(dy2) > ((float) this.f26447b);
        }
        float f11 = (dx2 * dx2) + (dy2 * dy2);
        int i11 = this.f26447b;
        return f11 > ((float) (i11 * i11));
    }

    /* renamed from: r */
    public final void m31181r(float xvel, float yvel) {
        this.f26465t = true;
        this.f26463r.mo31104m(this.f26464s, xvel, yvel);
        this.f26465t = false;
        if (this.f26446a == 1) {
            m31157Q(0);
        }
    }

    /* renamed from: q */
    public static C8126h m31140q(@NonNull ViewGroup forParent, @NonNull c cb2) {
        return new C8126h(forParent.getContext(), forParent, cb2);
    }

    /* renamed from: A */
    public int m31141A() {
        return this.f26460o;
    }

    /* renamed from: B */
    public final int m31142B(int x11, int y11) {
        int i11 = x11 < this.f26466u.getLeft() + this.f26460o ? 1 : 0;
        if (y11 < this.f26466u.getTop() + this.f26460o) {
            i11 |= 4;
        }
        if (x11 > this.f26466u.getRight() - this.f26460o) {
            i11 |= 2;
        }
        return y11 > this.f26466u.getBottom() - this.f26460o ? i11 | 8 : i11;
    }

    /* renamed from: C */
    public float m31143C() {
        return this.f26459n;
    }

    /* renamed from: D */
    public int m31144D() {
        return this.f26447b;
    }

    /* renamed from: E */
    public int m31145E() {
        return this.f26446a;
    }

    /* renamed from: F */
    public boolean m31146F(int x11, int y11) {
        return m31151K(this.f26464s, x11, y11);
    }

    /* renamed from: G */
    public boolean m31147G(int edges) {
        int length = this.f26453h.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (m31148H(edges, i11)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: I */
    public boolean m31149I(int pointerId) {
        return ((1 << pointerId) & this.f26456k) != 0;
    }

    /* renamed from: M */
    public final void m31153M() {
        this.f26457l.computeCurrentVelocity(1000, this.f26458m);
        m31181r(m31174i(this.f26457l.getXVelocity(this.f26448c), this.f26459n, this.f26458m), m31174i(this.f26457l.getYVelocity(this.f26448c), this.f26459n, this.f26458m));
    }

    /* renamed from: Q */
    public void m31157Q(int state) {
        this.f26466u.removeCallbacks(this.f26467v);
        if (this.f26446a != state) {
            this.f26446a = state;
            this.f26463r.m31195k(state);
            if (this.f26446a == 0) {
                this.f26464s = null;
            }
        }
    }

    /* renamed from: R */
    public void m31158R(int edgeFlags) {
        this.f26461p = edgeFlags;
    }

    /* renamed from: S */
    public void m31159S(float maxVel) {
        this.f26458m = maxVel;
    }

    /* renamed from: T */
    public void m31160T(float minVel) {
        this.f26459n = minVel;
    }

    /* renamed from: U */
    public void m31161U(Context context, float sensitivity) {
        this.f26447b = (int) (ViewConfiguration.get(context).getScaledTouchSlop() * (1.0f / Math.max(0.0f, Math.min(1.0f, sensitivity))));
    }

    /* renamed from: V */
    public boolean m31162V(int finalLeft, int finalTop) {
        if (this.f26465t) {
            return m31187x(finalLeft, finalTop, (int) this.f26457l.getXVelocity(this.f26448c), (int) this.f26457l.getYVelocity(this.f26448c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0101  */
    /* renamed from: W */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m31163W(@NonNull MotionEvent ev2) {
        View viewM31185v;
        int actionMasked = ev2.getActionMasked();
        int actionIndex = ev2.getActionIndex();
        if (actionMasked == 0) {
            m31168c();
        }
        if (this.f26457l == null) {
            this.f26457l = VelocityTracker.obtain();
        }
        this.f26457l.addMovement(ev2);
        if (actionMasked == 0) {
            float x11 = ev2.getX();
            float y11 = ev2.getY();
            int pointerId = ev2.getPointerId(0);
            m31155O(x11, y11, pointerId);
            View viewM31185v2 = m31185v((int) x11, (int) y11);
            if (viewM31185v2 == this.f26464s && this.f26446a == 2) {
                m31165Y(viewM31185v2, pointerId);
            }
            int i11 = this.f26453h[pointerId];
            int i12 = this.f26461p;
            if ((i11 & i12) != 0) {
                this.f26463r.m31193i(i11 & i12, pointerId);
            }
        } else if (actionMasked == 1) {
            m31168c();
        } else if (actionMasked != 2) {
            if (actionMasked != 3) {
                if (actionMasked == 5) {
                    int pointerId2 = ev2.getPointerId(actionIndex);
                    float x12 = ev2.getX(actionIndex);
                    float y12 = ev2.getY(actionIndex);
                    m31155O(x12, y12, pointerId2);
                    int i13 = this.f26446a;
                    if (i13 == 0) {
                        int i14 = this.f26453h[pointerId2];
                        int i15 = this.f26461p;
                        if ((i14 & i15) != 0) {
                            this.f26463r.m31193i(i14 & i15, pointerId2);
                        }
                    } else if (i13 == 2 && (viewM31185v = m31185v((int) x12, (int) y12)) == this.f26464s) {
                        m31165Y(viewM31185v, pointerId2);
                    }
                } else if (actionMasked == 6) {
                    m31177l(ev2.getPointerId(actionIndex));
                }
            }
        } else if (this.f26449d != null && this.f26450e != null) {
            int pointerCount = ev2.getPointerCount();
            for (int i16 = 0; i16 < pointerCount; i16++) {
                int pointerId3 = ev2.getPointerId(i16);
                if (m31150J(pointerId3)) {
                    float x13 = ev2.getX(i16);
                    float y13 = ev2.getY(i16);
                    float f11 = x13 - this.f26449d[pointerId3];
                    float f12 = y13 - this.f26450e[pointerId3];
                    View viewM31185v3 = m31185v((int) x13, (int) y13);
                    boolean z11 = viewM31185v3 != null && m31173h(viewM31185v3, f11, f12);
                    if (z11) {
                        int left = viewM31185v3.getLeft();
                        int i17 = (int) f11;
                        int iMo31098a = this.f26463r.mo31098a(viewM31185v3, left + i17, i17);
                        int top2 = viewM31185v3.getTop();
                        int i18 = (int) f12;
                        int iM31190b = this.f26463r.m31190b(viewM31185v3, top2 + i18, i18);
                        int iMo31099d = this.f26463r.mo31099d(viewM31185v3);
                        int iMo31100e = this.f26463r.mo31100e(viewM31185v3);
                        if ((iMo31099d == 0 || (iMo31099d > 0 && iMo31098a == left)) && (iMo31100e == 0 || (iMo31100e > 0 && iM31190b == top2))) {
                            break;
                        }
                        m31154N(f11, f12, pointerId3);
                        if (this.f26446a == 1 || (z11 && m31165Y(viewM31185v3, pointerId3))) {
                            break;
                        }
                    }
                }
            }
            m31156P(ev2);
        }
        return this.f26446a == 1;
    }

    /* renamed from: X */
    public boolean m31164X(@NonNull View child, int finalLeft, int finalTop) {
        this.f26464s = child;
        this.f26448c = -1;
        boolean zM31187x = m31187x(finalLeft, finalTop, 0, 0);
        if (!zM31187x && this.f26446a == 0 && this.f26464s != null) {
            this.f26464s = null;
        }
        return zM31187x;
    }

    /* renamed from: Y */
    public boolean m31165Y(View toCapture, int pointerId) {
        if (toCapture == this.f26464s && this.f26448c == pointerId) {
            return true;
        }
        if (toCapture == null || !this.f26463r.mo31105n(toCapture, pointerId)) {
            return false;
        }
        this.f26448c = pointerId;
        m31169d(toCapture, pointerId);
        return true;
    }

    /* renamed from: b */
    public boolean m31167b(@NonNull View v11, boolean checkV, int dx2, int dy2, int x11, int y11) {
        int i11;
        if (v11 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) v11;
            int scrollX = v11.getScrollX();
            int scrollY = v11.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i12 = x11 + scrollX;
                if (i12 >= childAt.getLeft() && i12 < childAt.getRight() && (i11 = y11 + scrollY) >= childAt.getTop() && i11 < childAt.getBottom() && m31167b(childAt, true, dx2, dy2, i12 - childAt.getLeft(), i11 - childAt.getTop())) {
                    return true;
                }
            }
        }
        if (checkV) {
            return v11.canScrollHorizontally(-dx2) || v11.canScrollVertically(-dy2);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m31171f(int directions) {
        int length = this.f26449d.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (m31172g(directions, i11)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: k */
    public final void m31176k() {
        float[] fArr = this.f26449d;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.f26450e, 0.0f);
        Arrays.fill(this.f26451f, 0.0f);
        Arrays.fill(this.f26452g, 0.0f);
        Arrays.fill(this.f26453h, 0);
        Arrays.fill(this.f26454i, 0);
        Arrays.fill(this.f26455j, 0);
        this.f26456k = 0;
    }

    /* renamed from: l */
    public final void m31177l(int pointerId) {
        if (this.f26449d == null || !m31149I(pointerId)) {
            return;
        }
        this.f26449d[pointerId] = 0.0f;
        this.f26450e[pointerId] = 0.0f;
        this.f26451f[pointerId] = 0.0f;
        this.f26452g[pointerId] = 0.0f;
        this.f26453h[pointerId] = 0;
        this.f26454i[pointerId] = 0;
        this.f26455j[pointerId] = 0;
        this.f26456k = (~(1 << pointerId)) & this.f26456k;
    }

    /* renamed from: m */
    public final int m31178m(int delta, int velocity, int motionRange) {
        if (delta == 0) {
            return 0;
        }
        int width = this.f26466u.getWidth();
        float f11 = width / 2;
        float fM31182s = f11 + (m31182s(Math.min(1.0f, Math.abs(delta) / width)) * f11);
        int iAbs = Math.abs(velocity);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fM31182s / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(delta) / motionRange) + 1.0f) * 256.0f), 600);
    }

    /* renamed from: n */
    public final int m31179n(View child, int dx2, int dy2, int xvel, int yvel) {
        float f11;
        float f12;
        float f13;
        float f14;
        int iM31175j = m31175j(xvel, (int) this.f26459n, (int) this.f26458m);
        int iM31175j2 = m31175j(yvel, (int) this.f26459n, (int) this.f26458m);
        int iAbs = Math.abs(dx2);
        int iAbs2 = Math.abs(dy2);
        int iAbs3 = Math.abs(iM31175j);
        int iAbs4 = Math.abs(iM31175j2);
        int i11 = iAbs3 + iAbs4;
        int i12 = iAbs + iAbs2;
        if (iM31175j != 0) {
            f11 = iAbs3;
            f12 = i11;
        } else {
            f11 = iAbs;
            f12 = i12;
        }
        float f15 = f11 / f12;
        if (iM31175j2 != 0) {
            f13 = iAbs4;
            f14 = i11;
        } else {
            f13 = iAbs2;
            f14 = i12;
        }
        return (int) ((m31178m(dx2, iM31175j, this.f26463r.mo31099d(child)) * f15) + (m31178m(dy2, iM31175j2, this.f26463r.mo31100e(child)) * (f13 / f14)));
    }

    /* renamed from: o */
    public boolean m31180o(boolean deferCallbacks) {
        if (this.f26446a == 2) {
            boolean zComputeScrollOffset = this.f26462q.computeScrollOffset();
            int currX = this.f26462q.getCurrX();
            int currY = this.f26462q.getCurrY();
            int left = currX - this.f26464s.getLeft();
            int top2 = currY - this.f26464s.getTop();
            if (left != 0) {
                ViewCompat.offsetLeftAndRight(this.f26464s, left);
            }
            if (top2 != 0) {
                ViewCompat.offsetTopAndBottom(this.f26464s, top2);
            }
            if (left != 0 || top2 != 0) {
                this.f26463r.mo31103l(this.f26464s, currX, currY, left, top2);
            }
            if (zComputeScrollOffset && currX == this.f26462q.getFinalX() && currY == this.f26462q.getFinalY()) {
                this.f26462q.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                if (deferCallbacks) {
                    this.f26466u.post(this.f26467v);
                } else {
                    m31157Q(0);
                }
            }
        }
        return this.f26446a == 2;
    }

    /* renamed from: s */
    public final float m31182s(float f11) {
        return (float) Math.sin((f11 - 0.5f) * 0.47123894f);
    }

    /* renamed from: t */
    public final void m31183t(int left, int top2, int dx2, int dy2) {
        int left2 = this.f26464s.getLeft();
        int top3 = this.f26464s.getTop();
        if (dx2 != 0) {
            left = this.f26463r.mo31098a(this.f26464s, left, dx2);
            if (this.f26463r.mo31101f()) {
                ViewCompat.offsetLeftAndRight(this.f26464s, left - left2);
            }
        }
        int i11 = left;
        if (dy2 != 0) {
            top2 = this.f26463r.m31190b(this.f26464s, top2, dy2);
            if (this.f26463r.mo31101f()) {
                ViewCompat.offsetTopAndBottom(this.f26464s, top2 - top3);
            }
        }
        int i12 = top2;
        if (dx2 == 0 && dy2 == 0) {
            return;
        }
        this.f26463r.mo31103l(this.f26464s, i11, i12, i11 - left2, i12 - top3);
    }

    /* renamed from: u */
    public final void m31184u(int pointerId) {
        float[] fArr = this.f26449d;
        if (fArr == null || fArr.length <= pointerId) {
            int i11 = pointerId + 1;
            float[] fArr2 = new float[i11];
            float[] fArr3 = new float[i11];
            float[] fArr4 = new float[i11];
            float[] fArr5 = new float[i11];
            int[] iArr = new int[i11];
            int[] iArr2 = new int[i11];
            int[] iArr3 = new int[i11];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f26450e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f26451f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f26452g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f26453h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f26454i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f26455j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f26449d = fArr2;
            this.f26450e = fArr3;
            this.f26451f = fArr4;
            this.f26452g = fArr5;
            this.f26453h = iArr;
            this.f26454i = iArr2;
            this.f26455j = iArr3;
        }
    }

    @Nullable
    /* renamed from: v */
    public View m31185v(int x11, int y11) {
        for (int childCount = this.f26466u.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f26466u.getChildAt(this.f26463r.m31191c(childCount));
            if (x11 >= childAt.getLeft() && x11 < childAt.getRight() && y11 >= childAt.getTop() && y11 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: w */
    public void m31186w(int minLeft, int minTop, int maxLeft, int maxTop) {
        if (!this.f26465t) {
            throw new IllegalStateException("Cannot flingCapturedView outside of a call to Callback#onViewReleased");
        }
        this.f26462q.fling(this.f26464s.getLeft(), this.f26464s.getTop(), (int) this.f26457l.getXVelocity(this.f26448c), (int) this.f26457l.getYVelocity(this.f26448c), minLeft, maxLeft, minTop, maxTop);
        m31157Q(2);
    }

    /* renamed from: x */
    public final boolean m31187x(int finalLeft, int finalTop, int xvel, int yvel) {
        int left = this.f26464s.getLeft();
        int top2 = this.f26464s.getTop();
        int i11 = finalLeft - left;
        int i12 = finalTop - top2;
        if (i11 == 0 && i12 == 0) {
            this.f26462q.abortAnimation();
            m31157Q(0);
            return false;
        }
        this.f26462q.startScroll(left, top2, i11, i12, m31179n(this.f26464s, i11, i12, xvel, yvel));
        m31157Q(2);
        return true;
    }

    /* renamed from: y */
    public int m31188y() {
        return this.f26448c;
    }

    @Nullable
    /* renamed from: z */
    public View m31189z() {
        return this.f26464s;
    }

    public C8126h(@NonNull Context context, @NonNull ViewGroup forParent, @NonNull c cb2) {
        if (forParent != null) {
            if (cb2 != null) {
                this.f26466u = forParent;
                this.f26463r = cb2;
                ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
                this.f26460o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
                this.f26447b = viewConfiguration.getScaledTouchSlop();
                this.f26458m = viewConfiguration.getScaledMaximumFlingVelocity();
                this.f26459n = viewConfiguration.getScaledMinimumFlingVelocity();
                this.f26462q = new OverScroller(context, f26441M);
                return;
            }
            throw new IllegalArgumentException("Callback may not be null");
        }
        throw new IllegalArgumentException("Parent view may not be null");
    }

    /* renamed from: p */
    public static C8126h m31139p(@NonNull ViewGroup forParent, float sensitivity, @NonNull c cb2) {
        C8126h c8126hM31140q = m31140q(forParent, cb2);
        c8126hM31140q.f26447b = (int) (c8126hM31140q.f26447b * (1.0f / sensitivity));
        return c8126hM31140q;
    }

    /* renamed from: H */
    public boolean m31148H(int edges, int pointerId) {
        if (m31149I(pointerId) && (edges & this.f26453h[pointerId]) != 0) {
            return true;
        }
        return false;
    }

    /* renamed from: J */
    public final boolean m31150J(int pointerId) {
        if (!m31149I(pointerId)) {
            C6335d.m22919d().mo22907e("ViewDragHelper", "Ignoring pointerId=" + pointerId + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
            return false;
        }
        return true;
    }

    /* renamed from: L */
    public void m31152L(@NonNull MotionEvent ev2) {
        int i11;
        int actionMasked = ev2.getActionMasked();
        int actionIndex = ev2.getActionIndex();
        if (actionMasked == 0) {
            m31168c();
        }
        if (this.f26457l == null) {
            this.f26457l = VelocityTracker.obtain();
        }
        this.f26457l.addMovement(ev2);
        int i12 = 0;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                int pointerId = ev2.getPointerId(actionIndex);
                                if (this.f26446a == 1 && pointerId == this.f26448c) {
                                    int pointerCount = ev2.getPointerCount();
                                    while (true) {
                                        if (i12 < pointerCount) {
                                            int pointerId2 = ev2.getPointerId(i12);
                                            if (pointerId2 != this.f26448c) {
                                                View viewM31185v = m31185v((int) ev2.getX(i12), (int) ev2.getY(i12));
                                                View view = this.f26464s;
                                                if (viewM31185v == view && m31165Y(view, pointerId2)) {
                                                    i11 = this.f26448c;
                                                    break;
                                                }
                                            }
                                            i12++;
                                        } else {
                                            i11 = -1;
                                            break;
                                        }
                                    }
                                    if (i11 == -1) {
                                        m31153M();
                                    }
                                }
                                m31177l(pointerId);
                                return;
                            }
                            return;
                        }
                        int pointerId3 = ev2.getPointerId(actionIndex);
                        float x11 = ev2.getX(actionIndex);
                        float y11 = ev2.getY(actionIndex);
                        m31155O(x11, y11, pointerId3);
                        if (this.f26446a == 0) {
                            m31165Y(m31185v((int) x11, (int) y11), pointerId3);
                            int i13 = this.f26453h[pointerId3];
                            int i14 = this.f26461p;
                            if ((i13 & i14) != 0) {
                                this.f26463r.m31193i(i13 & i14, pointerId3);
                                return;
                            }
                            return;
                        }
                        if (m31146F((int) x11, (int) y11)) {
                            m31165Y(this.f26464s, pointerId3);
                            return;
                        }
                        return;
                    }
                    if (this.f26446a == 1) {
                        m31181r(0.0f, 0.0f);
                    }
                    m31168c();
                    return;
                }
                if (this.f26446a == 1) {
                    if (m31150J(this.f26448c)) {
                        int iFindPointerIndex = ev2.findPointerIndex(this.f26448c);
                        float x12 = ev2.getX(iFindPointerIndex);
                        float y12 = ev2.getY(iFindPointerIndex);
                        float[] fArr = this.f26451f;
                        int i15 = this.f26448c;
                        int i16 = (int) (x12 - fArr[i15]);
                        int i17 = (int) (y12 - this.f26452g[i15]);
                        m31183t(this.f26464s.getLeft() + i16, this.f26464s.getTop() + i17, i16, i17);
                        m31156P(ev2);
                        return;
                    }
                    return;
                }
                int pointerCount2 = ev2.getPointerCount();
                while (i12 < pointerCount2) {
                    int pointerId4 = ev2.getPointerId(i12);
                    if (m31150J(pointerId4)) {
                        float x13 = ev2.getX(i12);
                        float y13 = ev2.getY(i12);
                        float f11 = x13 - this.f26449d[pointerId4];
                        float f12 = y13 - this.f26450e[pointerId4];
                        m31154N(f11, f12, pointerId4);
                        if (this.f26446a != 1) {
                            View viewM31185v2 = m31185v((int) x13, (int) y13);
                            if (m31173h(viewM31185v2, f11, f12) && m31165Y(viewM31185v2, pointerId4)) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    i12++;
                }
                m31156P(ev2);
                return;
            }
            if (this.f26446a == 1) {
                m31153M();
            }
            m31168c();
            return;
        }
        float x14 = ev2.getX();
        float y14 = ev2.getY();
        int pointerId5 = ev2.getPointerId(0);
        View viewM31185v3 = m31185v((int) x14, (int) y14);
        m31155O(x14, y14, pointerId5);
        m31165Y(viewM31185v3, pointerId5);
        int i18 = this.f26453h[pointerId5];
        int i19 = this.f26461p;
        if ((i18 & i19) != 0) {
            this.f26463r.m31193i(i18 & i19, pointerId5);
        }
    }

    /* renamed from: O */
    public final void m31155O(float x11, float y11, int pointerId) {
        m31184u(pointerId);
        float[] fArr = this.f26449d;
        this.f26451f[pointerId] = x11;
        fArr[pointerId] = x11;
        float[] fArr2 = this.f26450e;
        this.f26452g[pointerId] = y11;
        fArr2[pointerId] = y11;
        this.f26453h[pointerId] = m31142B((int) x11, (int) y11);
        this.f26456k |= 1 << pointerId;
    }

    /* renamed from: P */
    public final void m31156P(MotionEvent ev2) {
        int pointerCount = ev2.getPointerCount();
        for (int i11 = 0; i11 < pointerCount; i11++) {
            int pointerId = ev2.getPointerId(i11);
            if (m31150J(pointerId)) {
                float x11 = ev2.getX(i11);
                float y11 = ev2.getY(i11);
                this.f26451f[pointerId] = x11;
                this.f26452g[pointerId] = y11;
            }
        }
    }

    /* renamed from: a */
    public void m31166a() {
        m31168c();
        if (this.f26446a == 2) {
            int currX = this.f26462q.getCurrX();
            int currY = this.f26462q.getCurrY();
            this.f26462q.abortAnimation();
            int currX2 = this.f26462q.getCurrX();
            int currY2 = this.f26462q.getCurrY();
            this.f26463r.mo31103l(this.f26464s, currX2, currY2, currX2 - currX, currY2 - currY);
        }
        m31157Q(0);
    }

    /* renamed from: d */
    public void m31169d(@NonNull View childView, int activePointerId) {
        if (childView.getParent() == this.f26466u) {
            this.f26464s = childView;
            this.f26448c = activePointerId;
            this.f26463r.m31194j(childView, activePointerId);
            m31157Q(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f26466u + ")");
    }

    /* renamed from: e */
    public final boolean m31170e(float delta, float odelta, int pointerId, int edge) {
        float fAbs = Math.abs(delta);
        float fAbs2 = Math.abs(odelta);
        if ((this.f26453h[pointerId] & edge) == edge && (this.f26461p & edge) != 0 && (this.f26455j[pointerId] & edge) != edge && (this.f26454i[pointerId] & edge) != edge) {
            int i11 = this.f26447b;
            if (fAbs > i11 || fAbs2 > i11) {
                if (fAbs < fAbs2 * 0.5f && this.f26463r.m31192h(edge)) {
                    int[] iArr = this.f26455j;
                    iArr[pointerId] = iArr[pointerId] | edge;
                    return false;
                }
                if ((this.f26454i[pointerId] & edge) == 0 && fAbs > this.f26447b) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: g */
    public boolean m31172g(int directions, int pointerId) {
        boolean z11;
        boolean z12;
        if (!m31149I(pointerId)) {
            return false;
        }
        if ((directions & 1) == 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        if ((directions & 2) == 2) {
            z12 = true;
        } else {
            z12 = false;
        }
        float f11 = this.f26451f[pointerId] - this.f26449d[pointerId];
        float f12 = this.f26452g[pointerId] - this.f26450e[pointerId];
        if (z11 && z12) {
            float f13 = (f11 * f11) + (f12 * f12);
            int i11 = this.f26447b;
            if (f13 <= i11 * i11) {
                return false;
            }
            return true;
        }
        if (z11) {
            if (Math.abs(f11) <= this.f26447b) {
                return false;
            }
            return true;
        }
        if (!z12 || Math.abs(f12) <= this.f26447b) {
            return false;
        }
        return true;
    }

    /* renamed from: i */
    public final float m31174i(float value, float absMin, float absMax) {
        float fAbs = Math.abs(value);
        if (fAbs < absMin) {
            return 0.0f;
        }
        if (fAbs > absMax) {
            if (value > 0.0f) {
                return absMax;
            }
            return -absMax;
        }
        return value;
    }

    /* renamed from: j */
    public final int m31175j(int value, int absMin, int absMax) {
        int iAbs = Math.abs(value);
        if (iAbs < absMin) {
            return 0;
        }
        if (iAbs > absMax) {
            if (value > 0) {
                return absMax;
            }
            return -absMax;
        }
        return value;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.library.app.swipeback.h$c */
    public static abstract class c {
        /* renamed from: a */
        public int mo31098a(@NonNull View child, int left, int dx2) {
            return 0;
        }

        /* renamed from: b */
        public int m31190b(@NonNull View child, int top2, int dy2) {
            return 0;
        }

        /* renamed from: d */
        public int mo31099d(@NonNull View child) {
            return 0;
        }

        /* renamed from: e */
        public int mo31100e(@NonNull View child) {
            return 0;
        }

        /* renamed from: f */
        public abstract boolean mo31101f();

        /* renamed from: h */
        public boolean m31192h(int edgeFlags) {
            return false;
        }

        /* renamed from: n */
        public abstract boolean mo31105n(@NonNull View child, int pointerId);

        /* renamed from: c */
        public int m31191c(int index) {
            return index;
        }

        /* renamed from: k */
        public void m31195k(int state) {
        }

        /* renamed from: g */
        public void mo31102g(int edgeFlags, int pointerId) {
        }

        /* renamed from: i */
        public void m31193i(int edgeFlags, int pointerId) {
        }

        /* renamed from: j */
        public void m31194j(@NonNull View capturedChild, int activePointerId) {
        }

        /* renamed from: m */
        public void mo31104m(@NonNull View releasedChild, float xvel, float yvel) {
        }

        /* renamed from: l */
        public void mo31103l(@NonNull View changedView, int left, int top2, int dx2, int dy2) {
        }
    }
}
