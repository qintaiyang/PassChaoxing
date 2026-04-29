package com.chaoxing.aivoiceui.p176ui.chat.selection;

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
public class C5554i {

    /* renamed from: F */
    public static int f16638F = 2;

    /* renamed from: G */
    public static int f16639G = 100;

    /* renamed from: A */
    public final View.OnAttachStateChangeListener f16640A;

    /* renamed from: B */
    public final ViewTreeObserver.OnPreDrawListener f16641B;

    /* renamed from: C */
    public final ViewTreeObserver.OnScrollChangedListener f16642C;

    /* renamed from: D */
    public final Runnable f16643D;

    /* renamed from: E */
    public final Runnable f16644E;

    /* renamed from: a */
    public g f16645a;

    /* renamed from: b */
    public g f16646b;

    /* renamed from: c */
    public Magnifier f16647c;

    /* renamed from: d */
    public boolean f16648d;

    /* renamed from: e */
    public i f16649e;

    /* renamed from: f */
    public h f16650f;

    /* renamed from: g */
    public TextView f16651g;

    /* renamed from: h */
    public Spannable f16652h;

    /* renamed from: i */
    public int f16653i;

    /* renamed from: j */
    public int f16654j;

    /* renamed from: k */
    public int f16655k;

    /* renamed from: l */
    public int f16656l;

    /* renamed from: m */
    public int f16657m;

    /* renamed from: n */
    public int f16658n;

    /* renamed from: o */
    public int f16659o;

    /* renamed from: p */
    public int f16660p;

    /* renamed from: q */
    public int f16661q;

    /* renamed from: r */
    public int f16662r;

    /* renamed from: s */
    public int f16663s;

    /* renamed from: t */
    public boolean f16664t;

    /* renamed from: u */
    public boolean f16665u;

    /* renamed from: v */
    public BackgroundColorSpan f16666v;

    /* renamed from: w */
    public boolean f16667w;

    /* renamed from: x */
    public boolean f16668x;

    /* renamed from: y */
    public boolean f16669y;

    /* renamed from: z */
    public boolean f16670z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.i$a */
    public class a implements View.OnAttachStateChangeListener {
        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            C5554i.this.m18238J();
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
            if (C5554i.this.f16667w) {
                C5554i.this.f16667w = false;
                C5554i.this.m18245R(C5554i.f16639G);
            }
            if (C5554i.this.f16659o != 0) {
                return true;
            }
            int[] iArr = new int[2];
            C5554i.this.f16651g.getLocationInWindow(iArr);
            C5554i.this.f16659o = iArr[0];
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
            if (C5554i.this.f16648d || C5554i.this.f16670z) {
                return;
            }
            if (!C5554i.this.f16664t) {
                C5554i.this.m18247T();
                return;
            }
            if (!C5554i.this.f16667w && !C5554i.this.f16668x) {
                C5554i.this.f16667w = true;
                if (C5554i.this.f16645a != null) {
                    C5554i.this.f16645a.m18273c();
                }
                if (C5554i.this.f16646b != null) {
                    C5554i.this.f16646b.m18273c();
                }
                if (C5554i.this.f16651g != null) {
                    C5554i.this.f16651g.removeCallbacks(C5554i.this.f16643D);
                    C5554i.this.f16651g.postDelayed(C5554i.this.f16643D, 100L);
                }
            }
            if (C5554i.this.f16650f != null) {
                C5554i.this.f16650f.mo18282d();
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
            if (C5554i.this.f16667w) {
                C5554i.this.f16667w = false;
                C5554i.this.m18245R(C5554i.f16639G);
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
            if (!C5554i.this.f16668x && !C5554i.this.f16670z) {
                if (C5554i.this.f16645a != null) {
                    C5554i c5554i = C5554i.this;
                    c5554i.m18254a0(c5554i.f16645a);
                }
                if (C5554i.this.f16646b != null) {
                    C5554i c5554i2 = C5554i.this;
                    c5554i2.m18254a0(c5554i2.f16646b);
                }
                C5554i.this.m18255b0();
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
        public int f16674a = -15500842;

        /* renamed from: b */
        public int f16675b = -5250572;

        /* renamed from: c */
        public float f16676c = 22.0f;

        /* renamed from: d */
        public int f16677d = 0;

        /* renamed from: e */
        public boolean f16678e = false;

        /* renamed from: f */
        public boolean f16679f = false;

        /* renamed from: g */
        public C5554i m18264g() {
            return new C5554i(this, null);
        }

        /* renamed from: h */
        public f m18265h(@ColorInt int i9) {
            this.f16674a = i9;
            return this;
        }

        /* renamed from: i */
        public f m18266i(float f10) {
            this.f16676c = f10;
            return this;
        }

        /* renamed from: j */
        public f m18267j(boolean z9) {
            this.f16679f = z9;
            return this;
        }

        /* renamed from: k */
        public f m18268k(boolean z9) {
            this.f16678e = z9;
            return this;
        }

        /* renamed from: l */
        public f m18269l(int i9) {
            this.f16677d = i9;
            return this;
        }

        /* renamed from: m */
        public f m18270m(@ColorInt int i9) {
            this.f16675b = i9;
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.i$g */
    public class g extends View {

        /* renamed from: a */
        public PopupWindow f16680a;

        /* renamed from: b */
        public Paint f16681b;

        /* renamed from: c */
        public int f16682c;

        /* renamed from: d */
        public int f16683d;

        /* renamed from: e */
        public int f16684e;

        /* renamed from: f */
        public int f16685f;

        /* renamed from: g */
        public int f16686g;

        /* renamed from: h */
        public int f16687h;

        /* renamed from: i */
        public int f16688i;

        /* renamed from: j */
        public boolean f16689j;

        /* renamed from: k */
        public int f16690k;

        /* renamed from: l */
        public int f16691l;

        /* renamed from: m */
        public int f16692m;

        /* renamed from: n */
        public int f16693n;

        /* renamed from: o */
        public int[] f16694o;

        public g(Context context, boolean z9) {
            super(context);
            this.f16682c = C5554i.this.f16662r / 2;
            this.f16683d = C5554i.m18211K(10.0f);
            this.f16684e = C5554i.m18211K(32.0f);
            this.f16685f = C5554i.m18211K(7.0f);
            this.f16686g = C5554i.m18211K(1.0f);
            this.f16687h = C5554i.m18211K(4.0f);
            this.f16688i = C5554i.m18211K(4.0f);
            this.f16694o = new int[2];
            this.f16689j = z9;
            Paint paint = new Paint(1);
            this.f16681b = paint;
            paint.setColor(C5554i.this.f16661q);
            PopupWindow popupWindow = new PopupWindow(this);
            this.f16680a = popupWindow;
            popupWindow.setClippingEnabled(false);
            this.f16680a.setWidth(this.f16683d + (this.f16685f * 2));
            this.f16680a.setHeight(this.f16684e + (this.f16685f / 2));
            invalidate();
        }

        /* renamed from: b */
        public final void m18272b() {
            this.f16689j = !this.f16689j;
            invalidate();
        }

        /* renamed from: c */
        public void m18273c() {
            PopupWindow popupWindow = this.f16680a;
            if (popupWindow == null || !popupWindow.isShowing()) {
                return;
            }
            this.f16680a.dismiss();
        }

        /* renamed from: d */
        public int m18274d() {
            return (this.f16694o[0] + C5554i.this.f16651g.getPaddingLeft()) - ((this.f16683d + (this.f16685f * 2)) / 2);
        }

        /* renamed from: e */
        public int m18275e() {
            int i9;
            int i10;
            if (C5554i.this.f16651g.getLineCount() > 1) {
                i9 = -4;
                i10 = 22;
            } else {
                i9 = 4;
                i10 = 12;
            }
            return (this.f16694o[1] + C5554i.this.f16651g.getPaddingTop()) - (this.f16689j ? this.f16684e - i9 : i10 + (this.f16684e - (this.f16685f * 2)));
        }

        /* renamed from: f */
        public void m18276f(int i9, int i10) {
            C5554i.this.f16651g.getLocationInWindow(this.f16694o);
            int iM18274d = i9 + m18274d();
            int iM18275e = i10 + m18275e();
            this.f16680a.showAtLocation(C5554i.this.f16651g, 0, iM18274d, iM18275e);
            if (!this.f16689j) {
                C5554i.this.f16657m = iM18274d + (this.f16680a.getWidth() / 2);
                C5554i.this.f16658n = iM18275e;
            } else {
                C5554i.this.f16655k = iM18274d + (this.f16680a.getWidth() / 2);
                C5554i.this.f16656l = iM18275e + this.f16687h + this.f16688i;
            }
        }

        /* renamed from: g */
        public void m18277g(int i9, int i10) {
            C5554i.this.f16651g.getLocationInWindow(this.f16694o);
            int i11 = this.f16689j ? C5554i.this.f16649e.f16696a : C5554i.this.f16649e.f16697b;
            int iM18299a = C5561p.m18299a(C5554i.this.f16651g, i9, i10 - this.f16694o[1], i11);
            if (iM18299a != i11) {
                C5554i.this.m18248U();
                if (!this.f16689j) {
                    int i12 = this.f16692m;
                    if (iM18299a < i12) {
                        g gVarM18239L = C5554i.this.m18239L(true);
                        gVarM18239L.m18272b();
                        m18272b();
                        int i13 = this.f16692m;
                        this.f16693n = i13;
                        C5554i.this.m18250W(iM18299a, i13);
                        gVarM18239L.m18278h();
                    } else {
                        C5554i.this.m18250W(i12, iM18299a);
                    }
                } else if (iM18299a > this.f16693n) {
                    g gVarM18239L2 = C5554i.this.m18239L(false);
                    m18272b();
                    gVarM18239L2.m18272b();
                    int i14 = this.f16693n;
                    this.f16692m = i14;
                    C5554i.this.m18250W(i14, iM18299a);
                    gVarM18239L2.m18278h();
                } else {
                    C5554i.this.m18250W(iM18299a, -1);
                }
                m18278h();
            }
        }

        /* renamed from: h */
        public final void m18278h() {
            C5554i.this.f16651g.getLocationInWindow(this.f16694o);
            Layout layout = C5554i.this.f16651g.getLayout();
            if (!this.f16689j) {
                int primaryHorizontal = ((int) layout.getPrimaryHorizontal(C5554i.this.f16649e.f16697b)) + m18274d();
                int lineBottom = layout.getLineBottom(layout.getLineForOffset(C5554i.this.f16649e.f16697b)) + m18275e();
                this.f16680a.update(primaryHorizontal, lineBottom, -1, -1);
                C5554i.this.f16657m = primaryHorizontal + (this.f16680a.getWidth() / 2);
                C5554i.this.f16658n = lineBottom;
                return;
            }
            int primaryHorizontal2 = ((int) layout.getPrimaryHorizontal(C5554i.this.f16649e.f16696a)) + m18274d();
            int lineBottom2 = layout.getLineBottom(layout.getLineForOffset(C5554i.this.f16649e.f16696a)) + m18275e();
            this.f16680a.update(primaryHorizontal2, lineBottom2, -1, -1);
            C5554i.this.f16655k = primaryHorizontal2 + (this.f16680a.getWidth() / 2);
            C5554i.this.f16656l = lineBottom2 + this.f16687h + this.f16688i;
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            if (this.f16689j) {
                canvas.drawCircle((this.f16683d / 2) + this.f16685f, this.f16688i + r2, this.f16687h, this.f16681b);
                int i9 = this.f16683d;
                int i10 = this.f16685f;
                int i11 = this.f16686g;
                int i12 = this.f16687h;
                int i13 = this.f16688i;
                canvas.drawRect((((i10 * 2) + i9) / 2) - i11, i12 + i13, ((i9 + (i10 * 2)) / 2) + i11, ((this.f16684e + (i10 / 2)) - i13) + 6, this.f16681b);
                return;
            }
            int i14 = this.f16683d / 2;
            int i15 = this.f16685f;
            int i16 = this.f16684e + (i15 / 2);
            canvas.drawCircle(i14 + i15, (i16 - r2) - this.f16688i, this.f16687h, this.f16681b);
            int i17 = this.f16683d;
            int i18 = this.f16685f;
            int i19 = this.f16686g;
            int i20 = this.f16688i;
            canvas.drawRect((((i18 * 2) + i17) / 2) - i19, i20 - 6, ((i17 + (i18 * 2)) / 2) + i19, (this.f16684e + (i18 / 2)) - i20, this.f16681b);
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
                    C5554i.this.m18255b0();
                    if (C5554i.this.f16665u && Build.VERSION.SDK_INT >= 28 && C5554i.this.f16647c != null) {
                        C5554i.this.f16647c.dismiss();
                        C5554i.this.f16648d = false;
                    }
                } else if (action == 2) {
                    C5554i.this.m18241N();
                    int rawX = (int) motionEvent.getRawX();
                    int rawY = (int) motionEvent.getRawY();
                    m18277g(((this.f16690k + rawX) - this.f16683d) - C5554i.this.f16659o, ((this.f16691l + rawY) - this.f16684e) - ((int) C5554i.this.f16651g.getTextSize()));
                    if (C5554i.this.f16665u && Build.VERSION.SDK_INT >= 28) {
                        if (C5554i.this.f16647c == null) {
                            C5554i c5554i = C5554i.this;
                            C5559n.m18289a();
                            c5554i.f16647c = C5558m.m18288a(C5554i.this.f16651g);
                            C5554i.this.f16647c.getWidth();
                        }
                        int[] iArr = new int[2];
                        C5554i.this.f16651g.getLocationOnScreen(iArr);
                        int i9 = rawX - iArr[0];
                        int iMax = Math.max((rawY - iArr[1]) - C5554i.m18211K(32.0f), 0);
                        int height = C5554i.this.f16651g.getHeight();
                        if (rawY > iArr[1] + height + C5554i.m18211K(32.0f)) {
                            iMax = height;
                        }
                        C5554i.this.f16647c.show(i9, iMax);
                        C5554i.this.f16648d = true;
                    }
                } else if (action == 3) {
                }
            } else {
                this.f16692m = C5554i.this.f16649e.f16696a;
                this.f16693n = C5554i.this.f16649e.f16697b;
                this.f16690k = (int) motionEvent.getX();
                this.f16691l = (int) motionEvent.getY();
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.i$i */
    public static class i {

        /* renamed from: a */
        public int f16696a;

        /* renamed from: b */
        public int f16697b;

        /* renamed from: c */
        public String f16698c;
    }

    public /* synthetic */ C5554i(f fVar, a aVar) {
        this(fVar);
    }

    /* renamed from: O */
    public final void m18242O() {
        this.f16668x = true;
        this.f16669y = false;
        g gVar = this.f16645a;
        if (gVar != null) {
            gVar.m18273c();
        }
        g gVar2 = this.f16646b;
        if (gVar2 != null) {
            gVar2.m18273c();
        }
    }

    /* renamed from: Q */
    public void m18244Q() {
        this.f16670z = false;
        this.f16651g.addOnAttachStateChangeListener(this.f16640A);
        this.f16651g.getViewTreeObserver().addOnPreDrawListener(this.f16641B);
        this.f16651g.getViewTreeObserver().addOnScrollChangedListener(this.f16642C);
        int i9 = this.f16663s;
        if (i9 == 1) {
            m18257d0(this.f16653i, this.f16654j);
        } else if (i9 != 2) {
            m18253Z();
        }
        if (this.f16650f != null) {
            m18247T();
            this.f16650f.mo18281c(this.f16651g, this.f16653i, this.f16654j);
        }
    }

    /* renamed from: S */
    public void m18246S() {
        this.f16670z = true;
        this.f16668x = true;
        m18247T();
    }

    /* renamed from: T */
    public void m18247T() {
        this.f16668x = true;
        this.f16651g.removeCallbacks(this.f16643D);
        this.f16651g.removeCallbacks(this.f16644E);
        m18242O();
        m18248U();
        m18241N();
        g gVar = this.f16645a;
        if (gVar != null) {
            gVar.m18273c();
            this.f16645a = null;
        }
        g gVar2 = this.f16646b;
        if (gVar2 != null) {
            gVar2.m18273c();
            this.f16646b = null;
        }
    }

    /* renamed from: W */
    public final void m18250W(int i9, int i10) {
        if (i9 != -1) {
            this.f16649e.f16696a = i9;
        }
        if (i10 != -1) {
            this.f16649e.f16697b = i10;
        }
        i iVar = this.f16649e;
        int i11 = iVar.f16696a;
        int i12 = iVar.f16697b;
        if (i11 > i12) {
            iVar.f16696a = i12;
            iVar.f16697b = i11;
        }
        if (this.f16652h != null) {
            if (this.f16666v == null) {
                this.f16666v = new BackgroundColorSpan(this.f16660p);
            }
            try {
                i iVar2 = this.f16649e;
                iVar2.f16698c = this.f16652h.subSequence(iVar2.f16696a, iVar2.f16697b).toString();
                Spannable spannable = this.f16652h;
                BackgroundColorSpan backgroundColorSpan = this.f16666v;
                i iVar3 = this.f16649e;
                spannable.setSpan(backgroundColorSpan, iVar3.f16696a, iVar3.f16697b, 17);
                h hVar = this.f16650f;
                if (hVar != null) {
                    hVar.mo18284f(this.f16649e.f16698c);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.i$h */
    public static abstract class h {
        /* renamed from: b */
        public abstract void mo18280b();

        /* renamed from: e */
        public abstract void mo18283e(int i9, int i10, int i11, int i12);

        /* renamed from: f */
        public abstract void mo18284f(CharSequence charSequence);

        /* renamed from: a */
        public void m18279a(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            NBSActionInstrumentation.onClickEventExit();
        }

        /* renamed from: d */
        public void mo18282d() {
        }

        /* renamed from: c */
        public void mo18281c(View view, int i9, int i10) {
        }
    }

    public C5554i(f fVar) {
        this.f16649e = new i();
        this.f16659o = 0;
        this.f16668x = true;
        this.f16669y = false;
        this.f16640A = new a();
        this.f16641B = new b();
        this.f16642C = new c();
        this.f16643D = new d();
        this.f16644E = new e();
        this.f16660p = fVar.f16675b;
        this.f16661q = fVar.f16674a;
        this.f16663s = fVar.f16677d;
        this.f16664t = fVar.f16678e;
        this.f16665u = fVar.f16679f;
        this.f16662r = m18211K(fVar.f16676c);
    }

    /* renamed from: J */
    public void m18238J() {
        this.f16651g.getViewTreeObserver().removeOnScrollChangedListener(this.f16642C);
        this.f16651g.getViewTreeObserver().removeOnPreDrawListener(this.f16641B);
        m18247T();
        this.f16645a = null;
        this.f16646b = null;
    }

    /* renamed from: L */
    public final g m18239L(boolean z9) {
        return this.f16645a.f16689j == z9 ? this.f16645a : this.f16646b;
    }

    /* renamed from: M */
    public int[] m18240M() {
        return new int[]{this.f16653i, this.f16654j};
    }

    /* renamed from: N */
    public final void m18241N() {
        h hVar = this.f16650f;
        if (hVar != null) {
            hVar.mo18280b();
        }
    }

    /* renamed from: P */
    public boolean m18243P() {
        return this.f16668x;
    }

    /* renamed from: R */
    public final void m18245R(int i9) {
        TextView textView = this.f16651g;
        if (textView == null) {
            return;
        }
        textView.removeCallbacks(this.f16643D);
        this.f16651g.removeCallbacks(this.f16644E);
        if (i9 <= 0) {
            this.f16644E.run();
        } else {
            this.f16651g.postDelayed(this.f16644E, i9);
        }
    }

    /* renamed from: U */
    public final void m18248U() {
        BackgroundColorSpan backgroundColorSpan;
        this.f16649e.f16698c = null;
        Spannable spannable = this.f16652h;
        if (spannable == null || (backgroundColorSpan = this.f16666v) == null) {
            return;
        }
        spannable.removeSpan(backgroundColorSpan);
        this.f16666v = null;
    }

    /* renamed from: X */
    public void m18251X(h hVar) {
        this.f16650f = hVar;
    }

    /* renamed from: Y */
    public void m18252Y(TextView textView) {
        this.f16651g = textView;
        textView.setText(textView.getText(), TextView.BufferType.SPANNABLE);
        this.f16651g.setOnTouchListener(new View.OnTouchListener() { // from class: com.chaoxing.aivoiceui.ui.chat.selection.f
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return C5554i.m18212a(this.f16635a, view, motionEvent);
            }
        });
        this.f16651g.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.aivoiceui.ui.chat.selection.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C5554i.m18214c(this.f16636a, view);
            }
        });
        this.f16651g.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.chaoxing.aivoiceui.ui.chat.selection.h
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return C5554i.m18213b(this.f16637a, view);
            }
        });
    }

    /* renamed from: a0 */
    public final void m18254a0(g gVar) {
        Layout layout = this.f16651g.getLayout();
        if (layout == null) {
            return;
        }
        int i9 = gVar.f16689j ? this.f16649e.f16696a : this.f16649e.f16697b;
        try {
            gVar.m18276f((int) layout.getPrimaryHorizontal(i9), layout.getLineBottom(layout.getLineForOffset(i9)));
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* renamed from: b0 */
    public final void m18255b0() {
        h hVar;
        if (this.f16670z || (hVar = this.f16650f) == null) {
            return;
        }
        hVar.mo18283e(this.f16655k, this.f16656l, this.f16657m, this.f16658n);
    }

    /* renamed from: c0 */
    public void m18256c0() {
        m18257d0(this.f16653i, this.f16654j);
    }

    /* renamed from: K */
    public static int m18211K(float f10) {
        return (int) ((f10 * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m18212a(C5554i c5554i, View view, MotionEvent motionEvent) {
        c5554i.getClass();
        c5554i.f16653i = (int) motionEvent.getX();
        c5554i.f16654j = (int) motionEvent.getY();
        return false;
    }

    /* renamed from: b */
    public static /* synthetic */ boolean m18213b(C5554i c5554i, View view) {
        c5554i.m18244Q();
        return true;
    }

    /* renamed from: c */
    public static /* synthetic */ void m18214c(C5554i c5554i, View view) {
        c5554i.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (c5554i.f16669y) {
            c5554i.f16669y = false;
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        C5550e.m18197c().m18201e(null);
        h hVar = c5554i.f16650f;
        if (hVar != null) {
            hVar.m18279a(c5554i.f16651g);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: V */
    public void m18249V() {
        m18242O();
        m18250W(0, this.f16651g.getText().length());
        this.f16668x = false;
        m18254a0(this.f16645a);
        m18254a0(this.f16646b);
        m18255b0();
    }

    /* renamed from: Z */
    public final void m18253Z() {
        m18247T();
        this.f16668x = false;
        if (this.f16645a == null) {
            this.f16645a = new g(this.f16651g.getContext(), true);
        }
        if (this.f16646b == null) {
            this.f16646b = new g(this.f16651g.getContext(), false);
        }
        if (this.f16651g.getText() instanceof Spannable) {
            this.f16652h = (Spannable) this.f16651g.getText();
        }
        if (this.f16652h == null || this.f16670z) {
            return;
        }
        m18250W(0, this.f16651g.getText().length());
        m18254a0(this.f16645a);
        m18254a0(this.f16646b);
        m18255b0();
    }

    /* renamed from: d0 */
    public final void m18257d0(int i9, int i10) {
        m18247T();
        this.f16668x = false;
        if (this.f16645a == null) {
            this.f16645a = new g(this.f16651g.getContext(), true);
        }
        if (this.f16646b == null) {
            this.f16646b = new g(this.f16651g.getContext(), false);
        }
        int iM18300b = C5561p.m18300b(this.f16651g, i9, i10);
        int i11 = f16638F + iM18300b;
        if (this.f16651g.getText() instanceof Spannable) {
            this.f16652h = (Spannable) this.f16651g.getText();
        }
        if (this.f16652h != null && i11 - 1 < this.f16651g.getText().length() && !this.f16670z) {
            m18250W(iM18300b, i11);
            m18254a0(this.f16645a);
            m18254a0(this.f16646b);
            m18255b0();
        }
    }
}
