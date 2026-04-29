package com.osfans.trime.ime.keyboard;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import bd.C2943a;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.osfans.trime.core.Rime;
import com.osfans.trime.ime.enums.KeyEventType;
import gd.C33337d;
import id.C33954b;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import p1067wz.C41252a;
import p1067wz.C41253b;
import p1067wz.C41254c;
import p1067wz.C41256e;
import p1067wz.InterfaceC41255d;
import p1152zc.C41920a;
import p1152zc.C41921b;
import p1152zc.C41922c;
import p1152zc.C41923d;
import p1152zc.C41924e;
import p574fd.C33041a;
import p951t.C40111a;
import sv.C40097a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class KeyboardView extends View implements View.OnClickListener {

    /* renamed from: b1 */
    public static final boolean f113133b1 = false;

    /* renamed from: c1 */
    public static final int f113134c1 = -1;

    /* renamed from: d1 */
    public static final int f113135d1 = 1;

    /* renamed from: e1 */
    public static final int f113136e1 = 2;

    /* renamed from: f1 */
    public static final int f113137f1 = 3;

    /* renamed from: g1 */
    public static final int f113138g1 = 4;

    /* renamed from: h1 */
    public static final int f113139h1 = 0;

    /* renamed from: i1 */
    public static final int f113140i1 = 70;

    /* renamed from: j1 */
    public static final int f113141j1 = 70;

    /* renamed from: k1 */
    public static final int f113142k1 = 12;

    /* renamed from: A */
    public boolean f113143A;

    /* renamed from: B */
    public final int[] f113144B;

    /* renamed from: C */
    public GestureDetector f113145C;

    /* renamed from: C0 */
    public String f113146C0;

    /* renamed from: D */
    public int f113147D;

    /* renamed from: E */
    public boolean f113148E;

    /* renamed from: F */
    public C41253b f113149F;

    /* renamed from: G */
    public final Rect f113150G;

    /* renamed from: H */
    public final C41256e f113151H;

    /* renamed from: I */
    public boolean f113152I;

    /* renamed from: J */
    public int f113153J;

    /* renamed from: K */
    public final int[] f113154K;

    /* renamed from: L */
    public int f113155L;

    /* renamed from: M */
    public boolean f113156M;

    /* renamed from: N */
    public final int[] f113157N;

    /* renamed from: O */
    public int f113158O;

    /* renamed from: P */
    public long f113159P;

    /* renamed from: P0 */
    public Paint f113160P0;

    /* renamed from: Q */
    public boolean f113161Q;

    /* renamed from: R */
    public boolean f113162R;

    /* renamed from: S */
    public final Rect f113163S;

    /* renamed from: T */
    public Bitmap f113164T;

    /* renamed from: U */
    public boolean f113165U;

    /* renamed from: V */
    public Canvas f113166V;

    /* renamed from: V0 */
    public Paint f113167V0;

    /* renamed from: W */
    public boolean f113168W;

    /* renamed from: W0 */
    public C33954b f113169W0;

    /* renamed from: X0 */
    public final C41922c f113170X0;

    /* renamed from: Y0 */
    public InterfaceC41255d f113171Y0;

    /* renamed from: Z0 */
    public final PopupWindow.OnDismissListener f113172Z0;

    /* renamed from: a */
    public C41254c f113173a;

    /* renamed from: a0 */
    public boolean f113174a0;

    /* renamed from: a1 */
    public final HandlerC29843c f113175a1;

    /* renamed from: b */
    public int f113176b;

    /* renamed from: b0 */
    public Map<String, String> f113177b0;

    /* renamed from: c */
    public View f113178c;

    /* renamed from: c0 */
    public int f113179c0;

    /* renamed from: d */
    public C41253b[] f113180d;

    /* renamed from: e */
    public int f113181e;

    /* renamed from: f */
    public int f113182f;

    /* renamed from: g */
    public int f113183g;

    /* renamed from: h */
    public int f113184h;

    /* renamed from: i */
    public int f113185i;

    /* renamed from: j */
    public int f113186j;

    /* renamed from: k */
    public int f113187k;

    /* renamed from: l */
    public int f113188l;

    /* renamed from: m */
    public boolean f113189m;

    /* renamed from: n */
    public boolean f113190n;

    /* renamed from: o */
    public Rect f113191o;

    /* renamed from: p */
    public long f113192p;

    /* renamed from: q */
    public long f113193q;

    /* renamed from: r */
    public int f113194r;

    /* renamed from: s */
    public int f113195s;

    /* renamed from: t */
    public int f113196t;

    /* renamed from: u */
    public int f113197u;

    /* renamed from: v */
    public int f113198v;

    /* renamed from: w */
    public long f113199w;

    /* renamed from: x */
    public long f113200x;

    /* renamed from: y */
    public long f113201y;

    /* renamed from: z */
    public boolean f113202z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.osfans.trime.ime.keyboard.KeyboardView$a */
    public class C29841a implements PopupWindow.OnDismissListener {
        public C29841a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() throws IOException {
            C41252a c41252aM137103d = KeyboardView.this.f113169W0.m137103d();
            if (c41252aM137103d != null) {
                if (KeyboardView.this.f113171Y0 != null) {
                    KeyboardView.this.f113171Y0.mo28747e(c41252aM137103d);
                }
                KeyboardView.this.m120804Y(c41252aM137103d.m166823c());
            }
            KeyboardView.this.m120815j0(-1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.osfans.trime.ime.keyboard.KeyboardView$b */
    public class C29842b extends GestureDetector.SimpleOnGestureListener {
        public C29842b() {
        }

        /* JADX WARN: Removed duplicated region for block: B:68:0x0121  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x0153 A[RETURN] */
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) throws IOException {
            KeyEventType keyEventType;
            KeyEventType keyEventType2;
            boolean z11;
            if (KeyboardView.this.f113161Q) {
                return false;
            }
            float fAbs = Math.abs(f11);
            float fAbs2 = Math.abs(f12);
            float x11 = motionEvent2.getX() - motionEvent.getX();
            float y11 = motionEvent2.getY() - motionEvent.getY();
            int iM169569w = (KeyboardView.this.f113202z && KeyboardView.this.f113143A) ? KeyboardView.getPrefs().m169507b().m169569w() : KeyboardView.getPrefs().m169507b().m169568v();
            int iM169570x = (KeyboardView.this.f113202z && KeyboardView.this.f113143A) ? KeyboardView.getPrefs().m169507b().m169570x() : KeyboardView.getPrefs().m169507b().m169571y();
            KeyboardView.this.f113151H.m166951d(10);
            float fM166953f = KeyboardView.this.f113151H.m166953f();
            float fM166954g = KeyboardView.this.f113151H.m166954g();
            KeyEventType keyEventType3 = KeyEventType.CLICK;
            float f13 = iM169569w;
            if ((x11 <= f13 && f11 <= iM169570x) || fAbs2 >= fAbs) {
                float f14 = -iM169569w;
                if ((x11 < f14 || f11 < (-iM169570x)) && fAbs2 < fAbs) {
                    if (!KeyboardView.this.f113152I || fM166953f <= f11 / 4.0f) {
                        return true;
                    }
                    keyEventType = KeyEventType.SWIPE_LEFT;
                } else if ((y11 < f14 || f12 < (-iM169570x)) && fAbs < fAbs2) {
                    if (!KeyboardView.this.f113152I || fM166954g <= f12 / 4.0f) {
                        return true;
                    }
                    keyEventType = KeyEventType.SWIPE_UP;
                } else {
                    if ((y11 <= f13 && f12 <= iM169570x) || fAbs >= fAbs2) {
                        keyEventType2 = keyEventType3;
                        z11 = false;
                        if (z11) {
                            return false;
                        }
                        KeyboardView.this.m120815j0(-1);
                        KeyboardView keyboardView = KeyboardView.this;
                        keyboardView.m120816k0(keyboardView.f113198v, keyEventType2.ordinal());
                        KeyboardView keyboardView2 = KeyboardView.this;
                        keyboardView2.m120823y(keyboardView2.f113198v, KeyboardView.this.f113185i, KeyboardView.this.f113186j, motionEvent.getEventTime(), keyEventType2);
                        KeyboardView.this.f113143A = false;
                        return true;
                    }
                    if (!KeyboardView.this.f113152I || fM166954g >= f12 / 4.0f) {
                        return true;
                    }
                    keyEventType = KeyEventType.SWIPE_DOWN;
                }
            } else {
                if (!KeyboardView.this.f113152I || fM166953f >= f11 / 4.0f) {
                    return true;
                }
                keyEventType = KeyEventType.SWIPE_RIGHT;
            }
            keyEventType2 = keyEventType;
            z11 = true;
            if (z11) {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.osfans.trime.ime.keyboard.KeyboardView$c */
    public static class HandlerC29843c extends Handler {
        private KeyboardView mKeyboardView;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC29843c(@NonNull KeyboardView keyboardView) {
            this.mKeyboardView = keyboardView;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) throws IOException {
            NBSRunnableInstrumentation.preRunMethod(this);
            KeyboardView keyboardView = this.mKeyboardView;
            if (keyboardView == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            int i11 = message.what;
            if (i11 != 3) {
                if (i11 == 4) {
                    keyboardView.m120802W((MotionEvent) message.obj);
                }
            } else if (keyboardView.m120806a0()) {
                sendMessageDelayed(Message.obtain(this, 3), KeyboardView.getPrefs().m169507b().m169560n());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public KeyboardView(Context context) {
        this(context, null);
    }

    /* renamed from: d0 */
    public final void m120809d0() {
        this.f113158O = -1;
        this.f113159P = -1L;
    }

    /* renamed from: j0 */
    public final void m120815j0(int i11) throws IOException {
        m120816k0(i11, 0);
    }

    /* renamed from: s */
    public final void m120817s(long j11, int i11) {
        if (i11 == -1) {
            return;
        }
        if (j11 > this.f113159P + getPrefs().m169507b().m169555k() || i11 != this.f113158O) {
            m120809d0();
        }
    }

    /* renamed from: y */
    public final void m120823y(int i11, int i12, int i13, long j11, KeyEventType keyEventType) {
        if (i11 != -1) {
            C41253b[] c41253bArr = this.f113180d;
            if (i11 < c41253bArr.length) {
                C41253b c41253b = c41253bArr[i11];
                if (!C41253b.m166838Q(c41253b.m166869c()) || c41253b.m166858T(keyEventType.ordinal())) {
                    if (c41253b.m166867b().m166835q()) {
                        if (keyEventType.ordinal() > KeyEventType.CLICK.ordinal()) {
                            this.f113148E = true;
                        }
                        if (!c41253b.m166849J(keyEventType.ordinal())) {
                            return;
                        }
                    }
                    InterfaceC41255d interfaceC41255d = this.f113171Y0;
                    if (interfaceC41255d != null) {
                        interfaceC41255d.mo28747e(c41253b.m166878i(keyEventType.ordinal()));
                    }
                    m120804Y(c41253b.m166871d(keyEventType.ordinal()));
                    m120803X();
                } else {
                    m120813h0(c41253b);
                }
                this.f113158O = i11;
                this.f113159P = j11;
            }
        }
    }

    public KeyboardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f113176b = -1;
        this.f113190n = true;
        this.f113197u = -1;
        this.f113198v = -1;
        this.f113144B = new int[12];
        this.f113147D = -1;
        this.f113150G = new Rect(0, 0, 0, 0);
        this.f113151H = new C41256e();
        this.f113152I = true;
        this.f113153J = 1;
        this.f113154K = new int[10];
        this.f113155L = 0;
        this.f113156M = false;
        this.f113157N = new int[12];
        this.f113163S = new Rect();
        this.f113168W = true;
        this.f113174a0 = true;
        this.f113146C0 = "";
        this.f113170X0 = new C41922c();
        this.f113172Z0 = new C29841a();
        this.f113175a1 = new HandlerC29843c(this);
        m120786G();
        m120809d0();
        m120787H();
    }

    /* renamed from: C */
    public final void m120782C(C41253b c41253b, int[] iArr, float f11, float f12) {
        String strM166892x = c41253b.m166892x(this.f113173a.m166899E(), this.f113173a.m166933l());
        if ("enter_labels".equals(strM166892x)) {
            strM166892x = this.f113146C0;
        }
        if (TextUtils.isEmpty(strM166892x)) {
            return;
        }
        this.f113160P0.setColor(c41253b.m166845F(iArr));
        this.f113160P0.setTextSize(c41253b.m166890v().intValue() * this.f113173a.m166927f());
        Canvas canvas = this.f113166V;
        float fM166888t = f11 + (c41253b.m166888t() * this.f113173a.m166927f());
        int iM166880k = c41253b.m166880k();
        Rect rect = this.f113191o;
        canvas.drawText(strM166892x, fM166888t, (((iM166880k - rect.top) - rect.bottom) / 2.0f) + ((this.f113160P0.getTextSize() - this.f113160P0.descent()) / 2.0f) + f12 + (c41253b.m166889u() * this.f113173a.m166927f()), this.f113160P0);
    }

    /* renamed from: D */
    public final void m120783D(C41253b c41253b, int[] iArr, float f11, float f12) {
        if (this.f113174a0) {
            String strM166843D = c41253b.m166843D(this.f113173a.m166899E(), this.f113173a.m166933l());
            if (TextUtils.isEmpty(strM166843D)) {
                return;
            }
            this.f113167V0.setColor(c41253b.m166842C(iArr));
            this.f113167V0.setTextSize(c41253b.m166844E().intValue() * this.f113173a.m166927f());
            this.f113166V.drawText(strM166843D, f11 + (c41253b.m166886r() * this.f113173a.m166927f()), (this.f113191o.top - this.f113167V0.getFontMetrics().top) + f12 + (c41253b.m166887s() * this.f113173a.m166927f()), this.f113167V0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003d A[PHI: r9
  0x003d: PHI (r9v3 int) = (r9v2 int), (r9v4 int) binds: [B:13:0x003b, B:10:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m120784E(int i11, int i12, int[] iArr) {
        int iM166874e0;
        int i13 = i11;
        C41253b[] c41253bArr = this.f113180d;
        int i14 = this.f113182f + 1;
        Arrays.fill(this.f113157N, Integer.MAX_VALUE);
        int[] iArrM166934m = this.f113173a.m166934m(i13, i12);
        int length = iArrM166934m.length;
        int i15 = 0;
        int i16 = -1;
        int i17 = -1;
        while (i15 < length) {
            int i18 = iArrM166934m[i15];
            C41253b c41253b = c41253bArr[i18];
            boolean zM166850K = c41253b.m166850K(i13, i12);
            if (zM166850K) {
                i16 = i18;
            }
            if (this.f113190n) {
                iM166874e0 = c41253b.m166874e0(i13, i12);
                if (iM166874e0 < this.f113182f) {
                    if (iM166874e0 < i14) {
                        i14 = iM166874e0;
                        i17 = i18;
                    }
                    if (iArr != null) {
                        int i19 = 0;
                        while (true) {
                            int[] iArr2 = this.f113157N;
                            if (i19 >= iArr2.length) {
                                break;
                            }
                            if (iArr2[i19] > iM166874e0) {
                                int i21 = i19 + 1;
                                System.arraycopy(iArr2, i19, iArr2, i21, (iArr2.length - i19) - 1);
                                System.arraycopy(iArr, i19, iArr, i21, (iArr.length - i19) - 1);
                                iArr[i19] = c41253b.m166869c();
                                this.f113157N[i19] = iM166874e0;
                                break;
                            }
                            i19++;
                        }
                    }
                }
                i15++;
                i13 = i11;
            } else {
                iM166874e0 = 0;
            }
            if (zM166850K) {
            }
            i15++;
            i13 = i11;
        }
        return i16 == -1 ? i17 : i16;
    }

    /* renamed from: F */
    public boolean m120785F() {
        C41254c c41254c = this.f113173a;
        if (c41254c != null) {
            return c41254c.m166946y();
        }
        return false;
    }

    /* renamed from: G */
    public final void m120786G() {
        Paint paint = new Paint();
        this.f113160P0 = paint;
        paint.setAntiAlias(true);
        Paint paint2 = this.f113160P0;
        Paint.Align align = Paint.Align.CENTER;
        paint2.setTextAlign(align);
        Paint paint3 = new Paint();
        this.f113167V0 = paint3;
        paint3.setAntiAlias(true);
        this.f113167V0.setTextAlign(align);
        this.f113167V0.setTextSize(C41921b.m169608x("symbol_text_size", 10));
        this.f113178c = this;
        this.f113191o = new Rect(0, 0, 0, 0);
        this.f113181e = C41921b.m169607w("vertical_correction");
        this.f113190n = C41921b.m169587c("proximity_correction");
        this.f113177b0 = C41924e.m169615b().m169620e();
        this.f113179c0 = C41921b.m169601q("enter_label_mode");
        C33954b c33954b = new C33954b(getContext());
        this.f113169W0 = c33954b;
        c33954b.setOnDismissListener(this.f113172Z0);
    }

    /* renamed from: H */
    public final void m120787H() {
        GestureDetector gestureDetector = new GestureDetector(getContext(), new C29842b());
        this.f113145C = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
    }

    /* renamed from: I */
    public void m120788I() {
        this.f113163S.union(0, 0, getWidth(), getHeight());
        this.f113162R = true;
        invalidate();
    }

    /* renamed from: J */
    public final void m120789J(int i11) throws IOException {
        C41253b[] c41253bArr = this.f113180d;
        if (c41253bArr != null && i11 >= 0 && i11 < c41253bArr.length) {
            C41253b c41253b = c41253bArr[i11];
            this.f113149F = c41253b;
            C41254c c41254c = this.f113173a;
            int paddingLeft = c41254c == null ? getPaddingLeft() : c41254c.m166937p();
            C41254c c41254c2 = this.f113173a;
            int paddingTop = c41254c2 == null ? getPaddingTop() : c41254c2.m166939r();
            this.f113163S.union(c41253b.m166847H() + paddingLeft, c41253b.m166848I() + paddingTop, c41253b.m166847H() + c41253b.m166846G() + paddingLeft, c41253b.m166848I() + c41253b.m166880k() + paddingTop);
            m120799T();
            invalidate(c41253b.m166847H() + paddingLeft, c41253b.m166848I() + paddingTop, c41253b.m166847H() + c41253b.m166846G() + paddingLeft, c41253b.m166848I() + c41253b.m166880k() + paddingTop);
        }
    }

    /* renamed from: K */
    public final void m120790K(List<C41253b> list) throws IOException {
        if (list == null || list.size() == 0) {
            return;
        }
        C41254c c41254c = this.f113173a;
        int paddingLeft = c41254c == null ? getPaddingLeft() : c41254c.m166937p();
        C41254c c41254c2 = this.f113173a;
        int paddingTop = c41254c2 == null ? getPaddingTop() : c41254c2.m166939r();
        for (C41253b c41253b : list) {
            this.f113163S.union(c41253b.m166847H() + paddingLeft, c41253b.m166848I() + paddingTop, c41253b.m166847H() + c41253b.m166846G() + paddingLeft, c41253b.m166848I() + c41253b.m166880k() + paddingTop);
        }
        m120799T();
        invalidate();
    }

    /* renamed from: L */
    public boolean m120791L() {
        C41254c c41254c = this.f113173a;
        if (c41254c == null || c41254c.m166925d() == null) {
            return false;
        }
        return this.f113173a.m166925d().m166852M();
    }

    /* renamed from: M */
    public boolean m120792M() {
        C41254c c41254c = this.f113173a;
        if (c41254c == null || c41254c.m166940s() == null) {
            return false;
        }
        return this.f113173a.m166940s().m166852M();
    }

    /* renamed from: N */
    public boolean m120793N() {
        C41254c c41254c = this.f113173a;
        if (c41254c == null || c41254c.m166926e() == null) {
            return false;
        }
        return this.f113173a.m166926e().m166852M();
    }

    /* renamed from: O */
    public final boolean m120794O() {
        if (this.f113149F != null && this.f113166V.getClipBounds(this.f113150G)) {
            int iM166937p = this.f113173a.m166937p();
            int iM166939r = this.f113173a.m166939r();
            if ((this.f113149F.m166847H() + iM166937p) - 1 <= this.f113150G.left && (this.f113149F.m166848I() + iM166939r) - 1 <= this.f113150G.top && this.f113149F.m166847H() + this.f113149F.m166846G() + iM166937p + 1 >= this.f113150G.right && this.f113149F.m166848I() + this.f113149F.m166880k() + iM166939r + 1 >= this.f113150G.bottom) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: P */
    public boolean m120795P() {
        C41254c c41254c = this.f113173a;
        if (c41254c == null || c41254c.m166932k() == null) {
            return false;
        }
        return this.f113173a.m166932k().m166852M();
    }

    /* renamed from: Q */
    public boolean m120796Q() {
        C41254c c41254c = this.f113173a;
        if (c41254c == null || c41254c.m166940s() == null) {
            return false;
        }
        return this.f113173a.m166940s().m166852M();
    }

    /* renamed from: R */
    public boolean m120797R() {
        C41254c c41254c = this.f113173a;
        if (c41254c != null) {
            return c41254c.m166900F();
        }
        return false;
    }

    /* renamed from: S */
    public boolean m120798S() {
        C41254c c41254c = this.f113173a;
        if (c41254c == null || c41254c.m166941t() == null) {
            return false;
        }
        return this.f113173a.m166941t().m166852M();
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0104 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x010e  */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m120801V(@NonNull MotionEvent motionEvent, boolean z11) throws IOException {
        long j11;
        MotionEvent motionEvent2;
        int i11;
        int actionIndex = motionEvent.getActionIndex();
        C41254c c41254c = this.f113173a;
        int paddingLeft = c41254c == null ? getPaddingLeft() : c41254c.m166937p();
        C41254c c41254c2 = this.f113173a;
        int paddingTop = c41254c2 == null ? getPaddingTop() : c41254c2.m166939r();
        int x11 = ((int) motionEvent.getX(actionIndex)) - paddingLeft;
        int y11 = ((int) motionEvent.getY(actionIndex)) - paddingTop;
        int i12 = this.f113181e;
        if (y11 >= (-i12)) {
            y11 += i12;
        }
        int actionMasked = motionEvent.getActionMasked();
        long eventTime = motionEvent.getEventTime();
        int iM120784E = m120784E(x11, y11, null);
        this.f113161Q = z11;
        if (actionMasked == 0) {
            this.f113151H.m166950c();
        }
        this.f113151H.m166948a(motionEvent);
        boolean z12 = true;
        if (this.f113148E && actionMasked != 0 && actionMasked != 3) {
            C33954b c33954b = this.f113169W0;
            if (c33954b != null && c33954b.isShowing()) {
                this.f113169W0.m137109j(this.f113187k);
                this.f113169W0.m137107h(motionEvent);
            }
            return true;
        }
        if (getPrefs().m169507b().m169566t() && this.f113145C.onTouchEvent(motionEvent)) {
            m120815j0(-1);
            this.f113175a1.removeMessages(3);
            this.f113175a1.removeMessages(4);
            return true;
        }
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                m120805Z();
                this.f113201y = eventTime;
                if (iM120784E == this.f113197u) {
                    this.f113200x += eventTime - this.f113193q;
                } else {
                    m120809d0();
                    this.f113194r = this.f113197u;
                    this.f113199w = (this.f113200x + eventTime) - this.f113193q;
                    this.f113197u = iM120784E;
                    this.f113200x = 0L;
                }
                if (getPrefs().m169507b().m169566t()) {
                    int i13 = x11 - this.f113187k;
                    int i14 = y11 - this.f113188l;
                    int iAbs = Math.abs(i13);
                    int iAbs2 = Math.abs(i14);
                    int iM169569w = (this.f113202z && this.f113143A) ? getPrefs().m169507b().m169569w() : getPrefs().m169507b().m169568v();
                    if (Math.max(iAbs2, iAbs) > iM169569w && this.f113189m) {
                        KeyEventType keyEventType = KeyEventType.CLICK;
                        KeyEventType keyEventType2 = iAbs < iAbs2 ? i14 > iM169569w ? KeyEventType.SWIPE_DOWN : KeyEventType.SWIPE_UP : i13 > iM169569w ? KeyEventType.SWIPE_RIGHT : KeyEventType.SWIPE_LEFT;
                        m120815j0(-1);
                        this.f113175a1.removeMessages(3);
                        this.f113175a1.removeMessages(4);
                        m120823y(this.f113198v, this.f113185i, this.f113186j, motionEvent.getEventTime(), keyEventType2);
                        this.f113143A = false;
                        return true;
                    }
                }
                long j12 = this.f113200x;
                if (j12 < this.f113199w && j12 < 70 && (i11 = this.f113194r) != -1) {
                    this.f113197u = i11;
                    x11 = this.f113195s;
                    y11 = this.f113196t;
                }
                int i15 = y11;
                int i16 = x11;
                m120815j0(-1);
                Arrays.fill(this.f113144B, -1);
                if (this.f113147D != -1 && !this.f113148E) {
                    m120806a0();
                }
                if (this.f113147D == -1 && !this.f113148E) {
                    m120823y(this.f113197u, i16, i15, eventTime, (this.f113153J > 1 || this.f113156M) ? KeyEventType.COMBO : KeyEventType.CLICK);
                    this.f113143A = true;
                }
                m120789J(iM120784E);
                this.f113147D = -1;
                x11 = i16;
                y11 = i15;
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    m120805Z();
                    this.f113148E = true;
                    m120815j0(-1);
                    m120789J(this.f113197u);
                } else if (actionMasked == 5) {
                    j11 = eventTime;
                    motionEvent2 = motionEvent;
                } else if (actionMasked == 6) {
                }
            } else if (iM120784E == -1) {
                z12 = false;
                if (!this.f113156M && !z12) {
                    this.f113175a1.removeMessages(4);
                    if (iM120784E != -1) {
                        this.f113175a1.sendMessageDelayed(this.f113175a1.obtainMessage(4, motionEvent), getPrefs().m169507b().m169555k());
                    }
                }
                m120815j0(this.f113197u);
                this.f113193q = eventTime;
            } else {
                int i17 = this.f113197u;
                if (i17 == -1) {
                    this.f113197u = iM120784E;
                    this.f113200x = eventTime - this.f113192p;
                } else if (iM120784E == i17) {
                    this.f113200x += eventTime - this.f113193q;
                    if (!this.f113156M) {
                        this.f113175a1.removeMessages(4);
                        if (iM120784E != -1) {
                        }
                    }
                    m120815j0(this.f113197u);
                    this.f113193q = eventTime;
                } else {
                    if (this.f113147D == -1) {
                        m120809d0();
                        this.f113194r = this.f113197u;
                        this.f113195s = this.f113183g;
                        this.f113196t = this.f113184h;
                        this.f113199w = (this.f113200x + eventTime) - this.f113193q;
                        this.f113197u = iM120784E;
                        this.f113200x = 0L;
                    }
                    z12 = false;
                    if (!this.f113156M) {
                    }
                    m120815j0(this.f113197u);
                    this.f113193q = eventTime;
                }
                z12 = false;
                if (!this.f113156M) {
                }
                m120815j0(this.f113197u);
                this.f113193q = eventTime;
            }
            this.f113183g = x11;
            this.f113184h = y11;
            return true;
        }
        j11 = eventTime;
        motionEvent2 = motionEvent;
        this.f113187k = x11;
        this.f113188l = y11;
        this.f113189m = true;
        this.f113148E = false;
        this.f113185i = x11;
        this.f113186j = y11;
        this.f113195s = x11;
        this.f113196t = y11;
        this.f113199w = 0L;
        this.f113200x = 0L;
        this.f113194r = -1;
        this.f113197u = iM120784E;
        this.f113198v = iM120784E;
        long eventTime2 = motionEvent2.getEventTime();
        this.f113192p = eventTime2;
        this.f113193q = eventTime2;
        this.f113189m = false;
        if (actionMasked != 5) {
            m120817s(j11, iM120784E);
            InterfaceC41255d interfaceC41255d = this.f113171Y0;
            if (interfaceC41255d != null) {
                interfaceC41255d.onPress(iM120784E != -1 ? this.f113180d[iM120784E].m166869c() : 0);
            }
            int i18 = this.f113197u;
            if (i18 < 0 || !this.f113180d[i18].m166867b().m166835q()) {
                if (this.f113197u != -1) {
                    this.f113175a1.sendMessageDelayed(this.f113175a1.obtainMessage(4, motionEvent2), getPrefs().m169507b().m169555k());
                }
                m120816k0(iM120784E, 0);
            } else {
                this.f113147D = this.f113197u;
                this.f113175a1.sendMessageDelayed(this.f113175a1.obtainMessage(3), getPrefs().m169507b().m169555k() + 1);
                if (this.f113148E) {
                    this.f113147D = -1;
                }
            }
        }
        this.f113183g = x11;
        this.f113184h = y11;
        return true;
    }

    /* renamed from: W */
    public final boolean m120802W(MotionEvent motionEvent) throws IOException {
        int i11 = this.f113197u;
        if (i11 < 0 || i11 >= this.f113180d.length) {
            return false;
        }
        m120815j0(-1);
        m120816k0(this.f113197u, KeyEventType.LONG_CLICK.ordinal());
        boolean zM120800U = m120800U(this.f113180d[this.f113197u]);
        if (zM120800U) {
            this.f113148E = true;
            m120815j0(-1);
        }
        return zM120800U;
    }

    /* renamed from: X */
    public final void m120803X() {
        C41254c c41254c = this.f113173a;
        if (c41254c == null || !c41254c.m166903I()) {
            return;
        }
        m120788I();
    }

    /* renamed from: Y */
    public final void m120804Y(int i11) {
        if (this.f113156M) {
            if (this.f113155L > 9) {
                this.f113155L = 9;
            }
            int[] iArr = this.f113154K;
            int i12 = this.f113155L;
            this.f113155L = i12 + 1;
            iArr[i12] = i11;
            return;
        }
        InterfaceC41255d interfaceC41255d = this.f113171Y0;
        if (interfaceC41255d != null) {
            interfaceC41255d.onRelease(i11);
        }
        if (this.f113155L > 0) {
            for (int i13 = 0; i13 < this.f113155L; i13++) {
                InterfaceC41255d interfaceC41255d2 = this.f113171Y0;
                if (interfaceC41255d2 != null) {
                    interfaceC41255d2.onRelease(this.f113154K[i13]);
                }
            }
            this.f113155L = 0;
        }
    }

    /* renamed from: Z */
    public final void m120805Z() {
        this.f113175a1.removeMessages(3);
        this.f113175a1.removeMessages(4);
        this.f113175a1.removeMessages(1);
    }

    /* renamed from: a0 */
    public final boolean m120806a0() {
        C41253b c41253b = this.f113180d[this.f113147D];
        m120822x(this.f113197u, c41253b.m166847H(), c41253b.m166848I(), this.f113159P);
        return true;
    }

    /* renamed from: b0 */
    public void m120807b0() {
        this.f113146C0 = this.f113177b0.get("default");
    }

    /* renamed from: c0 */
    public final boolean m120808c0() {
        C41254c c41254c = this.f113173a;
        if (c41254c == null || !c41254c.m166903I()) {
            return false;
        }
        m120788I();
        return true;
    }

    /* renamed from: e0 */
    public final boolean m120810e0() {
        C41254c c41254c = this.f113173a;
        if (c41254c == null || !c41254c.m166906L()) {
            return false;
        }
        m120788I();
        return true;
    }

    /* renamed from: f0 */
    public void m120811f0(int i11, CharSequence charSequence) {
        int i12 = this.f113179c0;
        if (i12 == 1) {
            if (charSequence == null || charSequence.length() <= 0) {
                this.f113146C0 = this.f113177b0.get("default");
                return;
            } else {
                this.f113146C0 = charSequence.toString();
                return;
            }
        }
        if (i12 == 2 && charSequence != null && charSequence.length() > 0) {
            this.f113146C0 = charSequence.toString();
            return;
        }
        switch (i11) {
            case 1:
                this.f113146C0 = this.f113177b0.get("none");
                break;
            case 2:
                this.f113146C0 = this.f113177b0.get("go");
                return;
            case 3:
                this.f113146C0 = this.f113177b0.get(C40097a.c.f146144f);
                return;
            case 4:
                this.f113146C0 = this.f113177b0.get("send");
                return;
            case 5:
                this.f113146C0 = this.f113177b0.get("next");
                return;
            case 6:
                this.f113146C0 = this.f113177b0.get("done");
                return;
            case 7:
                this.f113146C0 = this.f113177b0.get(C40111a.f146203m);
                return;
        }
        if (this.f113179c0 != 3 || charSequence == null || charSequence.length() <= 0) {
            this.f113146C0 = this.f113177b0.get("default");
        } else {
            this.f113146C0 = charSequence.toString();
        }
    }

    /* renamed from: g0 */
    public final void m120812g0() {
        C41254c c41254c = this.f113173a;
        if (c41254c != null) {
            setBackground(c41254c.f149888r);
        }
    }

    public C41254c getKeyboard() {
        return this.f113173a;
    }

    /* renamed from: h0 */
    public boolean m120813h0(C41253b c41253b) {
        if (this.f113173a == null) {
            return false;
        }
        if (!Rime.isComposing() && !Rime.isEnAsciiMode()) {
            return true;
        }
        if (!this.f113173a.m166923b(c41253b.m166854O(), C2943a.m4190a(c41253b))) {
            return false;
        }
        m120788I();
        return true;
    }

    /* renamed from: i0 */
    public boolean m120814i0(boolean z11, boolean z12) {
        if (this.f113173a == null || !Rime.isEnAsciiMode() || !this.f113173a.m166918X(z11, z12)) {
            return false;
        }
        m120788I();
        return true;
    }

    /* renamed from: k0 */
    public final void m120816k0(int i11, int i12) throws IOException {
        int i13 = this.f113176b;
        this.f113176b = i11;
        C41253b[] c41253bArr = this.f113180d;
        if (i13 != i11) {
            if (i13 != -1 && c41253bArr.length > i13) {
                c41253bArr[i13].m166857S(i11 == -1);
                m120789J(i13);
            }
            int i14 = this.f113176b;
            if (i14 == -1 || c41253bArr.length <= i14) {
                return;
            }
            c41253bArr[i14].m166856R();
            m120789J(this.f113176b);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        C41254c c41254c = this.f113173a;
        if (c41254c == null) {
            setMeasuredDimension(getPaddingLeft() + getPaddingRight(), getPaddingTop() + getPaddingBottom());
            return;
        }
        int iM166943v = c41254c.m166943v();
        if (View.MeasureSpec.getSize(i11) < iM166943v + 10) {
            iM166943v = View.MeasureSpec.getSize(i11);
        }
        setMeasuredDimension(iM166943v, this.f113173a.m166942u());
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) throws IOException {
        boolean zM120801V;
        int actionIndex = motionEvent.getActionIndex();
        int pointerCount = motionEvent.getPointerCount();
        int actionMasked = motionEvent.getActionMasked();
        long eventTime = motionEvent.getEventTime();
        this.f113156M = false;
        if (actionMasked == 0 || actionMasked == 3) {
            this.f113155L = 0;
            if (getPrefs().m169507b().m169551i()) {
                this.f113202z = ((long) getPrefs().m169507b().m169567u()) > motionEvent.getEventTime() - this.f113201y;
            } else {
                this.f113202z = false;
            }
        } else if (pointerCount > 1 || actionMasked == 5 || actionMasked == 6) {
            this.f113156M = true;
        }
        if (actionMasked == 6 || (this.f113153J > 1 && actionMasked == 1)) {
            MotionEvent motionEventObtain = MotionEvent.obtain(eventTime, eventTime, 5, motionEvent.getX(actionIndex), motionEvent.getY(actionIndex), motionEvent.getMetaState());
            m120801V(motionEventObtain, false);
            motionEventObtain.recycle();
        }
        if (actionMasked == 5) {
            MotionEvent motionEventObtain2 = MotionEvent.obtain(eventTime, eventTime, 0, motionEvent.getX(actionIndex), motionEvent.getY(actionIndex), motionEvent.getMetaState());
            zM120801V = m120801V(motionEventObtain2, false);
            motionEventObtain2.recycle();
        } else {
            zM120801V = m120801V(motionEvent, false);
        }
        if (actionMasked != 2) {
            this.f113153J = pointerCount;
        }
        performClick();
        return zM120801V;
    }

    public void setKeyboard(C41254c c41254c) throws IOException {
        if (this.f113173a != null) {
            m120815j0(-1);
        }
        m120805Z();
        this.f113147D = -1;
        this.f113173a = c41254c;
        this.f113180d = (C41253b[]) c41254c.m166931j().toArray(new C41253b[0]);
        m120812g0();
        requestLayout();
        this.f113165U = true;
        m120788I();
        m120820v(c41254c);
        this.f113148E = true;
    }

    public void setOnKeyboardActionListener(InterfaceC41255d interfaceC41255d) {
        this.f113171Y0 = interfaceC41255d;
    }

    public void setPopupParent(View view) {
        this.f113178c = view;
    }

    /* renamed from: t */
    public void m120818t() {
        this.f113170X0.m169611a();
    }

    /* renamed from: u */
    public void m120819u() {
        C33954b c33954b = this.f113169W0;
        if (c33954b != null && c33954b.isShowing()) {
            this.f113169W0.dismiss();
        }
        m120805Z();
        this.f113164T = null;
        this.f113166V = null;
    }

    /* renamed from: v */
    public final void m120820v(C41254c c41254c) {
        C41253b[] c41253bArr;
        if (c41254c == null || (c41253bArr = this.f113180d) == null) {
            return;
        }
        int length = c41253bArr.length;
        int iMin = 0;
        for (C41253b c41253b : c41253bArr) {
            iMin += Math.min(c41253b.m166846G(), c41253b.m166880k()) + c41253b.m166879j();
        }
        if (iMin < 0 || length == 0) {
            return;
        }
        int i11 = (int) ((iMin * C41254c.f149848d0) / length);
        this.f113182f = i11 * i11;
    }

    /* renamed from: w */
    public final void m120821w() {
        Bitmap bitmap = this.f113164T;
        if (bitmap == null || this.f113165U) {
            if (bitmap == null || bitmap.getWidth() != getWidth() || this.f113164T.getHeight() != getHeight()) {
                Bitmap bitmap2 = this.f113164T;
                if (bitmap2 != null && !bitmap2.isRecycled()) {
                    this.f113164T.recycle();
                }
                this.f113164T = Bitmap.createBitmap(Math.max(1, getWidth()), Math.min(C33041a.m134260f(), getHeight()), Bitmap.Config.ARGB_8888);
                this.f113166V = new Canvas(this.f113164T);
            }
            m120788I();
            this.f113165U = false;
        }
    }

    /* renamed from: x */
    public final void m120822x(int i11, int i12, int i13, long j11) {
        m120823y(i11, i12, i13, j11, KeyEventType.CLICK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public static C41920a getPrefs() {
        return C41920a.m169506a();
    }

    /* renamed from: A */
    public final void m120780A(C41253b c41253b, int[] iArr, float f11) throws IOException {
        Drawable drawableM169613a;
        if (c41253b.m166851L(iArr)) {
            if (!TextUtils.isEmpty(c41253b.m166885q())) {
                drawableM169613a = this.f113170X0.m169612b(c41253b.m166885q());
            } else {
                drawableM169613a = C41923d.m169613a(c41253b.m166865a());
            }
        } else {
            drawableM169613a = C41923d.m169613a(c41253b.m166881l());
        }
        if (drawableM169613a == null) {
            return;
        }
        if (drawableM169613a instanceof GradientDrawable) {
            ((GradientDrawable) drawableM169613a).setCornerRadius(c41253b.m166840A().floatValue());
        }
        Rect bounds = drawableM169613a.getBounds();
        if (c41253b.m166846G() != bounds.right || c41253b.m166880k() != bounds.bottom) {
            float f12 = 2.0f * f11;
            drawableM169613a.setBounds(0, 0, (int) (c41253b.m166846G() + f12), (int) (c41253b.m166880k() + f12));
        }
        this.f113166V.translate((c41253b.m166847H() + this.f113173a.m166937p()) - f11, (c41253b.m166848I() + this.f113173a.m166939r()) - f11);
        drawableM169613a.draw(this.f113166V);
    }

    /* renamed from: B */
    public final void m120781B(C41253b c41253b, float f11, float f12) throws IOException {
        Drawable drawableM169612b = this.f113170X0.m169612b(c41253b.m166884o(m120796Q()));
        if (drawableM169612b instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawableM169612b;
            int width = bitmapDrawable.getBitmap().getWidth();
            int height = bitmapDrawable.getBitmap().getHeight();
            float fM166880k = ((c41253b.m166880k() - height) / 2.0f) + c41253b.m166889u() + f12;
            bitmapDrawable.setBounds(0, 0, width, height);
            this.f113166V.save();
            this.f113166V.translate(f11 - (width / 2.0f), fM166880k);
            bitmapDrawable.draw(this.f113166V);
            this.f113166V.restore();
        }
    }

    /* renamed from: T */
    public final void m120799T() throws IOException {
        float f11;
        m120821w();
        if (this.f113173a == null) {
            return;
        }
        this.f113166V.save();
        this.f113166V.clipRect(this.f113163S);
        this.f113166V.drawColor(0, PorterDuff.Mode.CLEAR);
        boolean zM120794O = m120794O();
        for (C41253b c41253b : this.f113180d) {
            if (!zM120794O || this.f113149F == c41253b) {
                int[] iArrM166875f = c41253b.m166875f(this.f113173a.m166947z(C2943a.m4190a(c41253b)));
                if (c41253b.m166851L(iArrM166875f)) {
                    f11 = this.f113173a.f149887q;
                } else {
                    f11 = 0.0f;
                }
                int iM166846G = c41253b.m166846G();
                float f12 = (((iM166846G - r10) - r9.right) / 2.0f) + this.f113191o.left + f11;
                this.f113166V.save();
                m120780A(c41253b, iArrM166875f, f11);
                m120782C(c41253b, iArrM166875f, f12, r9.top + f11);
                m120783D(c41253b, iArrM166875f, f12, f11);
                m120781B(c41253b, f12, f11);
                this.f113166V.restore();
            }
        }
        m120824z();
        this.f113149F = null;
        this.f113166V.restore();
        this.f113162R = false;
        this.f113163S.setEmpty();
    }

    /* renamed from: U */
    public final boolean m120800U(@NonNull C41253b c41253b) {
        if (c41253b.m166893y() != null) {
            m120805Z();
            this.f113148E = true;
            C41252a c41252aM166893y = c41253b.m166893y();
            C33337d c33337dM135134a = C33337d.m135134a(c41253b);
            if (this.f113169W0 != null && c33337dM135134a != null) {
                c33337dM135134a.m135143i(c41253b.m166846G());
                c33337dM135134a.m135144j(c41253b.m166847H(), c41253b.m166848I());
                c33337dM135134a.m135145k(this.f113173a.m166937p(), this.f113173a.m166939r());
                this.f113169W0.m137110k(this.f113178c, c33337dM135134a);
                return false;
            }
            InterfaceC41255d interfaceC41255d = this.f113171Y0;
            if (interfaceC41255d != null) {
                interfaceC41255d.mo28747e(c41252aM166893y);
            }
            m120804Y(c41252aM166893y.m166823c());
            m120808c0();
            return true;
        }
        if (!C2943a.m4194e(c41253b) || c41253b.m166858T(KeyEventType.LONG_CLICK.ordinal())) {
            return false;
        }
        m120814i0(!c41253b.m166852M(), !c41253b.m166852M());
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m120819u();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) throws IOException {
        super.onDraw(canvas);
        if (this.f113162R || this.f113164T == null || this.f113165U) {
            m120799T();
        }
        canvas.drawBitmap(this.f113164T, 0.0f, 0.0f, (Paint) null);
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        Bitmap bitmap = this.f113164T;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f113164T.recycle();
        }
        this.f113164T = null;
    }

    @Override // android.view.View
    public boolean performClick() {
        return super.performClick();
    }

    /* renamed from: z */
    public final void m120824z() {
    }
}
