package com.chaoxing.aivoiceui.p209ui.chat.selection;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.style.BackgroundColorSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.Magnifier;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6080i {

    /* renamed from: F */
    public static int f18365F = 2;

    /* renamed from: G */
    public static int f18366G = 100;

    /* renamed from: A */
    public final View.OnAttachStateChangeListener f18367A;

    /* renamed from: B */
    public final ViewTreeObserver.OnPreDrawListener f18368B;

    /* renamed from: C */
    public final ViewTreeObserver.OnScrollChangedListener f18369C;

    /* renamed from: D */
    public final Runnable f18370D;

    /* renamed from: E */
    public final Runnable f18371E;

    /* renamed from: a */
    public g f18372a;

    /* renamed from: b */
    public g f18373b;

    /* renamed from: c */
    public Magnifier f18374c;

    /* renamed from: d */
    public boolean f18375d;

    /* renamed from: e */
    public i f18376e;

    /* renamed from: f */
    public h f18377f;

    /* renamed from: g */
    public TextView f18378g;

    /* renamed from: h */
    public Spannable f18379h;

    /* renamed from: i */
    public int f18380i;

    /* renamed from: j */
    public int f18381j;

    /* renamed from: k */
    public int f18382k;

    /* renamed from: l */
    public int f18383l;

    /* renamed from: m */
    public int f18384m;

    /* renamed from: n */
    public int f18385n;

    /* renamed from: o */
    public int f18386o;

    /* renamed from: p */
    public int f18387p;

    /* renamed from: q */
    public int f18388q;

    /* renamed from: r */
    public int f18389r;

    /* renamed from: s */
    public int f18390s;

    /* renamed from: t */
    public boolean f18391t;

    /* renamed from: u */
    public boolean f18392u;

    /* renamed from: v */
    public BackgroundColorSpan f18393v;

    /* renamed from: w */
    public boolean f18394w;

    /* renamed from: x */
    public boolean f18395x;

    /* renamed from: y */
    public boolean f18396y;

    /* renamed from: z */
    public boolean f18397z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.i$a */
    public class a implements View.OnAttachStateChangeListener {
        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            C6080i.this.m21487J();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.i$b */
    public class b implements ViewTreeObserver.OnPreDrawListener {
        public b() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (C6080i.this.f18394w) {
                C6080i.this.f18394w = false;
                C6080i.this.m21494R(C6080i.f18366G);
            }
            if (C6080i.this.f18386o != 0) {
                return true;
            }
            int[] iArr = new int[2];
            C6080i.this.f18378g.getLocationInWindow(iArr);
            C6080i.this.f18386o = iArr[0];
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.i$c */
    public class c implements ViewTreeObserver.OnScrollChangedListener {
        public c() {
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            if (C6080i.this.f18375d || C6080i.this.f18397z) {
                return;
            }
            if (!C6080i.this.f18391t) {
                C6080i.this.m21496T();
                return;
            }
            if (!C6080i.this.f18394w && !C6080i.this.f18395x) {
                C6080i.this.f18394w = true;
                if (C6080i.this.f18372a != null) {
                    C6080i.this.f18372a.m21522c();
                }
                if (C6080i.this.f18373b != null) {
                    C6080i.this.f18373b.m21522c();
                }
                if (C6080i.this.f18378g != null) {
                    C6080i.this.f18378g.removeCallbacks(C6080i.this.f18370D);
                    C6080i.this.f18378g.postDelayed(C6080i.this.f18370D, 100L);
                }
            }
            if (C6080i.this.f18377f != null) {
                C6080i.this.f18377f.mo21531d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.i$d */
    public class d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C6080i.this.f18394w) {
                C6080i.this.f18394w = false;
                C6080i.this.m21494R(C6080i.f18366G);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.i$e */
    public class e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!C6080i.this.f18395x && !C6080i.this.f18397z) {
                if (C6080i.this.f18372a != null) {
                    C6080i c6080i = C6080i.this;
                    c6080i.m21503a0(c6080i.f18372a);
                }
                if (C6080i.this.f18373b != null) {
                    C6080i c6080i2 = C6080i.this;
                    c6080i2.m21503a0(c6080i2.f18373b);
                }
                C6080i.this.m21504b0();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.i$f */
    public static class f {

        /* renamed from: a */
        public int f18401a = -15500842;

        /* renamed from: b */
        public int f18402b = -5250572;

        /* renamed from: c */
        public float f18403c = 22.0f;

        /* renamed from: d */
        public int f18404d = 0;

        /* renamed from: e */
        public boolean f18405e = false;

        /* renamed from: f */
        public boolean f18406f = false;

        /* renamed from: g */
        public C6080i m21513g() {
            return new C6080i(this, null);
        }

        /* renamed from: h */
        public f m21514h(@ColorInt int i11) {
            this.f18401a = i11;
            return this;
        }

        /* renamed from: i */
        public f m21515i(float f11) {
            this.f18403c = f11;
            return this;
        }

        /* renamed from: j */
        public f m21516j(boolean z11) {
            this.f18406f = z11;
            return this;
        }

        /* renamed from: k */
        public f m21517k(boolean z11) {
            this.f18405e = z11;
            return this;
        }

        /* renamed from: l */
        public f m21518l(int i11) {
            this.f18404d = i11;
            return this;
        }

        /* renamed from: m */
        public f m21519m(@ColorInt int i11) {
            this.f18402b = i11;
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.i$g */
    public class g extends View {

        /* renamed from: a */
        public PopupWindow f18407a;

        /* renamed from: b */
        public Paint f18408b;

        /* renamed from: c */
        public int f18409c;

        /* renamed from: d */
        public int f18410d;

        /* renamed from: e */
        public int f18411e;

        /* renamed from: f */
        public int f18412f;

        /* renamed from: g */
        public int f18413g;

        /* renamed from: h */
        public int f18414h;

        /* renamed from: i */
        public int f18415i;

        /* renamed from: j */
        public boolean f18416j;

        /* renamed from: k */
        public int f18417k;

        /* renamed from: l */
        public int f18418l;

        /* renamed from: m */
        public int f18419m;

        /* renamed from: n */
        public int f18420n;

        /* renamed from: o */
        public int[] f18421o;

        public g(Context context, boolean z11) {
            super(context);
            this.f18409c = C6080i.this.f18389r / 2;
            this.f18410d = C6080i.m21460K(10.0f);
            this.f18411e = C6080i.m21460K(32.0f);
            this.f18412f = C6080i.m21460K(7.0f);
            this.f18413g = C6080i.m21460K(1.0f);
            this.f18414h = C6080i.m21460K(4.0f);
            this.f18415i = C6080i.m21460K(4.0f);
            this.f18421o = new int[2];
            this.f18416j = z11;
            Paint paint = new Paint(1);
            this.f18408b = paint;
            paint.setColor(C6080i.this.f18388q);
            PopupWindow popupWindow = new PopupWindow(this);
            this.f18407a = popupWindow;
            popupWindow.setClippingEnabled(false);
            this.f18407a.setWidth(this.f18410d + (this.f18412f * 2));
            this.f18407a.setHeight(this.f18411e + (this.f18412f / 2));
            invalidate();
        }

        /* renamed from: b */
        public final void m21521b() {
            this.f18416j = !this.f18416j;
            invalidate();
        }

        /* renamed from: c */
        public void m21522c() {
            PopupWindow popupWindow = this.f18407a;
            if (popupWindow == null || !popupWindow.isShowing()) {
                return;
            }
            this.f18407a.dismiss();
        }

        /* renamed from: d */
        public int m21523d() {
            return (this.f18421o[0] + C6080i.this.f18378g.getPaddingLeft()) - ((this.f18410d + (this.f18412f * 2)) / 2);
        }

        /* renamed from: e */
        public int m21524e() {
            int i11;
            int i12;
            if (C6080i.this.f18378g.getLineCount() > 1) {
                i11 = -4;
                i12 = 22;
            } else {
                i11 = 4;
                i12 = 12;
            }
            return (this.f18421o[1] + C6080i.this.f18378g.getPaddingTop()) - (this.f18416j ? this.f18411e - i11 : i12 + (this.f18411e - (this.f18412f * 2)));
        }

        /* renamed from: f */
        public void m21525f(int i11, int i12) {
            C6080i.this.f18378g.getLocationInWindow(this.f18421o);
            int iM21523d = i11 + m21523d();
            int iM21524e = i12 + m21524e();
            this.f18407a.showAtLocation(C6080i.this.f18378g, 0, iM21523d, iM21524e);
            if (!this.f18416j) {
                C6080i.this.f18384m = iM21523d + (this.f18407a.getWidth() / 2);
                C6080i.this.f18385n = iM21524e;
            } else {
                C6080i.this.f18382k = iM21523d + (this.f18407a.getWidth() / 2);
                C6080i.this.f18383l = iM21524e + this.f18414h + this.f18415i;
            }
        }

        /* renamed from: g */
        public void m21526g(int i11, int i12) {
            C6080i.this.f18378g.getLocationInWindow(this.f18421o);
            int i13 = this.f18416j ? C6080i.this.f18376e.f18423a : C6080i.this.f18376e.f18424b;
            int iM21548a = C6087p.m21548a(C6080i.this.f18378g, i11, i12 - this.f18421o[1], i13);
            if (iM21548a != i13) {
                C6080i.this.m21497U();
                if (!this.f18416j) {
                    int i14 = this.f18419m;
                    if (iM21548a < i14) {
                        g gVarM21488L = C6080i.this.m21488L(true);
                        gVarM21488L.m21521b();
                        m21521b();
                        int i15 = this.f18419m;
                        this.f18420n = i15;
                        C6080i.this.m21499W(iM21548a, i15);
                        gVarM21488L.m21527h();
                    } else {
                        C6080i.this.m21499W(i14, iM21548a);
                    }
                } else if (iM21548a > this.f18420n) {
                    g gVarM21488L2 = C6080i.this.m21488L(false);
                    m21521b();
                    gVarM21488L2.m21521b();
                    int i16 = this.f18420n;
                    this.f18419m = i16;
                    C6080i.this.m21499W(i16, iM21548a);
                    gVarM21488L2.m21527h();
                } else {
                    C6080i.this.m21499W(iM21548a, -1);
                }
                m21527h();
            }
        }

        /* renamed from: h */
        public final void m21527h() {
            C6080i.this.f18378g.getLocationInWindow(this.f18421o);
            Layout layout = C6080i.this.f18378g.getLayout();
            if (!this.f18416j) {
                int primaryHorizontal = ((int) layout.getPrimaryHorizontal(C6080i.this.f18376e.f18424b)) + m21523d();
                int lineBottom = layout.getLineBottom(layout.getLineForOffset(C6080i.this.f18376e.f18424b)) + m21524e();
                this.f18407a.update(primaryHorizontal, lineBottom, -1, -1);
                C6080i.this.f18384m = primaryHorizontal + (this.f18407a.getWidth() / 2);
                C6080i.this.f18385n = lineBottom;
                return;
            }
            int primaryHorizontal2 = ((int) layout.getPrimaryHorizontal(C6080i.this.f18376e.f18423a)) + m21523d();
            int lineBottom2 = layout.getLineBottom(layout.getLineForOffset(C6080i.this.f18376e.f18423a)) + m21524e();
            this.f18407a.update(primaryHorizontal2, lineBottom2, -1, -1);
            C6080i.this.f18382k = primaryHorizontal2 + (this.f18407a.getWidth() / 2);
            C6080i.this.f18383l = lineBottom2 + this.f18414h + this.f18415i;
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            if (this.f18416j) {
                canvas.drawCircle((this.f18410d / 2) + this.f18412f, this.f18415i + r2, this.f18414h, this.f18408b);
                int i11 = this.f18410d;
                int i12 = this.f18412f;
                int i13 = this.f18413g;
                int i14 = this.f18414h;
                int i15 = this.f18415i;
                canvas.drawRect((((i12 * 2) + i11) / 2) - i13, i14 + i15, ((i11 + (i12 * 2)) / 2) + i13, ((this.f18411e + (i12 / 2)) - i15) + 6, this.f18408b);
                return;
            }
            int i16 = this.f18410d / 2;
            int i17 = this.f18412f;
            int i18 = this.f18411e + (i17 / 2);
            canvas.drawCircle(i16 + i17, (i18 - r2) - this.f18415i, this.f18414h, this.f18408b);
            int i19 = this.f18410d;
            int i21 = this.f18412f;
            int i22 = this.f18413g;
            int i23 = this.f18415i;
            canvas.drawRect((((i21 * 2) + i19) / 2) - i22, i23 - 6, ((i19 + (i21 * 2)) / 2) + i22, (this.f18411e + (i21 / 2)) - i23, this.f18408b);
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x00b7  */
        @Override // android.view.View
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean onTouchEvent(MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1) {
                    C6080i.this.m21504b0();
                    if (C6080i.this.f18392u && Build.VERSION.SDK_INT >= 28 && C6080i.this.f18374c != null) {
                        C6080i.this.f18374c.dismiss();
                        C6080i.this.f18375d = false;
                    }
                } else if (action == 2) {
                    C6080i.this.m21490N();
                    int rawX = (int) motionEvent.getRawX();
                    int rawY = (int) motionEvent.getRawY();
                    m21526g(((this.f18417k + rawX) - this.f18410d) - C6080i.this.f18386o, ((this.f18418l + rawY) - this.f18411e) - ((int) C6080i.this.f18378g.getTextSize()));
                    if (C6080i.this.f18392u && Build.VERSION.SDK_INT >= 28) {
                        if (C6080i.this.f18374c == null) {
                            C6080i c6080i = C6080i.this;
                            C6085n.m21538a();
                            c6080i.f18374c = C6084m.m21537a(C6080i.this.f18378g);
                            C6080i.this.f18374c.getWidth();
                        }
                        int[] iArr = new int[2];
                        C6080i.this.f18378g.getLocationOnScreen(iArr);
                        int i11 = rawX - iArr[0];
                        int iMax = Math.max((rawY - iArr[1]) - C6080i.m21460K(32.0f), 0);
                        int height = C6080i.this.f18378g.getHeight();
                        if (rawY > iArr[1] + height + C6080i.m21460K(32.0f)) {
                            iMax = height;
                        }
                        C6080i.this.f18374c.show(i11, iMax);
                        C6080i.this.f18375d = true;
                    }
                } else if (action == 3) {
                }
            } else {
                this.f18419m = C6080i.this.f18376e.f18423a;
                this.f18420n = C6080i.this.f18376e.f18424b;
                this.f18417k = (int) motionEvent.getX();
                this.f18418l = (int) motionEvent.getY();
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.i$i */
    public static class i {

        /* renamed from: a */
        public int f18423a;

        /* renamed from: b */
        public int f18424b;

        /* renamed from: c */
        public String f18425c;
    }

    public /* synthetic */ C6080i(f fVar, a aVar) {
        this(fVar);
    }

    /* renamed from: O */
    public final void m21491O() {
        this.f18395x = true;
        this.f18396y = false;
        g gVar = this.f18372a;
        if (gVar != null) {
            gVar.m21522c();
        }
        g gVar2 = this.f18373b;
        if (gVar2 != null) {
            gVar2.m21522c();
        }
    }

    /* renamed from: Q */
    public void m21493Q() {
        this.f18397z = false;
        this.f18378g.addOnAttachStateChangeListener(this.f18367A);
        this.f18378g.getViewTreeObserver().addOnPreDrawListener(this.f18368B);
        this.f18378g.getViewTreeObserver().addOnScrollChangedListener(this.f18369C);
        int i11 = this.f18390s;
        if (i11 == 1) {
            m21506d0(this.f18380i, this.f18381j);
        } else if (i11 != 2) {
            m21502Z();
        }
        if (this.f18377f != null) {
            m21496T();
            this.f18377f.mo21530c(this.f18378g, this.f18380i, this.f18381j);
        }
    }

    /* renamed from: S */
    public void m21495S() {
        this.f18397z = true;
        this.f18395x = true;
        m21496T();
    }

    /* renamed from: T */
    public void m21496T() {
        this.f18395x = true;
        this.f18378g.removeCallbacks(this.f18370D);
        this.f18378g.removeCallbacks(this.f18371E);
        m21491O();
        m21497U();
        m21490N();
        g gVar = this.f18372a;
        if (gVar != null) {
            gVar.m21522c();
            this.f18372a = null;
        }
        g gVar2 = this.f18373b;
        if (gVar2 != null) {
            gVar2.m21522c();
            this.f18373b = null;
        }
    }

    /* renamed from: W */
    public final void m21499W(int i11, int i12) {
        if (i11 != -1) {
            this.f18376e.f18423a = i11;
        }
        if (i12 != -1) {
            this.f18376e.f18424b = i12;
        }
        i iVar = this.f18376e;
        int i13 = iVar.f18423a;
        int i14 = iVar.f18424b;
        if (i13 > i14) {
            iVar.f18423a = i14;
            iVar.f18424b = i13;
        }
        if (this.f18379h != null) {
            if (this.f18393v == null) {
                this.f18393v = new BackgroundColorSpan(this.f18387p);
            }
            try {
                i iVar2 = this.f18376e;
                iVar2.f18425c = this.f18379h.subSequence(iVar2.f18423a, iVar2.f18424b).toString();
                Spannable spannable = this.f18379h;
                BackgroundColorSpan backgroundColorSpan = this.f18393v;
                i iVar3 = this.f18376e;
                spannable.setSpan(backgroundColorSpan, iVar3.f18423a, iVar3.f18424b, 17);
                h hVar = this.f18377f;
                if (hVar != null) {
                    hVar.mo21533f(this.f18376e.f18425c);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.i$h */
    public static abstract class h {
        /* renamed from: b */
        public abstract void mo21529b();

        /* renamed from: e */
        public abstract void mo21532e(int i11, int i12, int i13, int i14);

        /* renamed from: f */
        public abstract void mo21533f(CharSequence charSequence);

        /* renamed from: a */
        public void m21528a(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            NBSActionInstrumentation.onClickEventExit();
        }

        /* renamed from: d */
        public void mo21531d() {
        }

        /* renamed from: c */
        public void mo21530c(View view, int i11, int i12) {
        }
    }

    public C6080i(f fVar) {
        this.f18376e = new i();
        this.f18386o = 0;
        this.f18395x = true;
        this.f18396y = false;
        this.f18367A = new a();
        this.f18368B = new b();
        this.f18369C = new c();
        this.f18370D = new d();
        this.f18371E = new e();
        this.f18387p = fVar.f18402b;
        this.f18388q = fVar.f18401a;
        this.f18390s = fVar.f18404d;
        this.f18391t = fVar.f18405e;
        this.f18392u = fVar.f18406f;
        this.f18389r = m21460K(fVar.f18403c);
    }

    /* renamed from: J */
    public void m21487J() {
        this.f18378g.getViewTreeObserver().removeOnScrollChangedListener(this.f18369C);
        this.f18378g.getViewTreeObserver().removeOnPreDrawListener(this.f18368B);
        m21496T();
        this.f18372a = null;
        this.f18373b = null;
    }

    /* renamed from: L */
    public final g m21488L(boolean z11) {
        return this.f18372a.f18416j == z11 ? this.f18372a : this.f18373b;
    }

    /* renamed from: M */
    public int[] m21489M() {
        return new int[]{this.f18380i, this.f18381j};
    }

    /* renamed from: N */
    public final void m21490N() {
        h hVar = this.f18377f;
        if (hVar != null) {
            hVar.mo21529b();
        }
    }

    /* renamed from: P */
    public boolean m21492P() {
        return this.f18395x;
    }

    /* renamed from: R */
    public final void m21494R(int i11) {
        TextView textView = this.f18378g;
        if (textView == null) {
            return;
        }
        textView.removeCallbacks(this.f18370D);
        this.f18378g.removeCallbacks(this.f18371E);
        if (i11 <= 0) {
            this.f18371E.run();
        } else {
            this.f18378g.postDelayed(this.f18371E, i11);
        }
    }

    /* renamed from: U */
    public final void m21497U() {
        BackgroundColorSpan backgroundColorSpan;
        this.f18376e.f18425c = null;
        Spannable spannable = this.f18379h;
        if (spannable == null || (backgroundColorSpan = this.f18393v) == null) {
            return;
        }
        spannable.removeSpan(backgroundColorSpan);
        this.f18393v = null;
    }

    /* renamed from: X */
    public void m21500X(h hVar) {
        this.f18377f = hVar;
    }

    /* renamed from: Y */
    public void m21501Y(TextView textView) {
        this.f18378g = textView;
        textView.setText(textView.getText(), TextView.BufferType.SPANNABLE);
        this.f18378g.setOnTouchListener(new View.OnTouchListener() { // from class: com.chaoxing.aivoiceui.ui.chat.selection.f
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return C6080i.m21461a(this.f18362a, view, motionEvent);
            }
        });
        this.f18378g.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.aivoiceui.ui.chat.selection.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C6080i.m21463c(this.f18363a, view);
            }
        });
        this.f18378g.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.chaoxing.aivoiceui.ui.chat.selection.h
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return C6080i.m21462b(this.f18364a, view);
            }
        });
    }

    /* renamed from: a0 */
    public final void m21503a0(g gVar) {
        Layout layout = this.f18378g.getLayout();
        if (layout == null) {
            return;
        }
        int i11 = gVar.f18416j ? this.f18376e.f18423a : this.f18376e.f18424b;
        try {
            gVar.m21525f((int) layout.getPrimaryHorizontal(i11), layout.getLineBottom(layout.getLineForOffset(i11)));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: b0 */
    public final void m21504b0() {
        h hVar;
        if (this.f18397z || (hVar = this.f18377f) == null) {
            return;
        }
        hVar.mo21532e(this.f18382k, this.f18383l, this.f18384m, this.f18385n);
    }

    /* renamed from: c0 */
    public void m21505c0() {
        m21506d0(this.f18380i, this.f18381j);
    }

    /* renamed from: K */
    public static int m21460K(float f11) {
        return (int) ((f11 * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m21461a(C6080i c6080i, View view, MotionEvent motionEvent) {
        c6080i.getClass();
        c6080i.f18380i = (int) motionEvent.getX();
        c6080i.f18381j = (int) motionEvent.getY();
        return false;
    }

    /* renamed from: b */
    public static /* synthetic */ boolean m21462b(C6080i c6080i, View view) {
        c6080i.m21493Q();
        return true;
    }

    /* renamed from: c */
    public static /* synthetic */ void m21463c(C6080i c6080i, View view) {
        c6080i.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (c6080i.f18396y) {
            c6080i.f18396y = false;
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        C6076e.m21446c().m21450e(null);
        h hVar = c6080i.f18377f;
        if (hVar != null) {
            hVar.m21528a(c6080i.f18378g);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: V */
    public void m21498V() {
        m21491O();
        m21499W(0, this.f18378g.getText().length());
        this.f18395x = false;
        m21503a0(this.f18372a);
        m21503a0(this.f18373b);
        m21504b0();
    }

    /* renamed from: Z */
    public final void m21502Z() {
        m21496T();
        this.f18395x = false;
        if (this.f18372a == null) {
            this.f18372a = new g(this.f18378g.getContext(), true);
        }
        if (this.f18373b == null) {
            this.f18373b = new g(this.f18378g.getContext(), false);
        }
        if (this.f18378g.getText() instanceof Spannable) {
            this.f18379h = (Spannable) this.f18378g.getText();
        }
        if (this.f18379h == null || this.f18397z) {
            return;
        }
        m21499W(0, this.f18378g.getText().length());
        m21503a0(this.f18372a);
        m21503a0(this.f18373b);
        m21504b0();
    }

    /* renamed from: d0 */
    public final void m21506d0(int i11, int i12) {
        m21496T();
        this.f18395x = false;
        if (this.f18372a == null) {
            this.f18372a = new g(this.f18378g.getContext(), true);
        }
        if (this.f18373b == null) {
            this.f18373b = new g(this.f18378g.getContext(), false);
        }
        int iM21549b = C6087p.m21549b(this.f18378g, i11, i12);
        int i13 = f18365F + iM21549b;
        if (this.f18378g.getText() instanceof Spannable) {
            this.f18379h = (Spannable) this.f18378g.getText();
        }
        if (this.f18379h != null && i13 - 1 < this.f18378g.getText().length() && !this.f18397z) {
            m21499W(iM21549b, i13);
            m21503a0(this.f18372a);
            m21503a0(this.f18373b);
            m21504b0();
        }
    }
}
