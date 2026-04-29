package com.chaoxing.mobile.chat.widget.textview;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.Magnifier;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.StringRes;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aivoiceui.p209ui.chat.selection.C6084m;
import com.chaoxing.aivoiceui.p209ui.chat.selection.C6085n;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.widget.textview.C10249e;
import com.chaoxing.mobile.chat.widget.textview.SelectTextPopAdapter;
import com.hyphenate.util.EMLog;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.LinkedList;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.chat.widget.textview.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10249e {

    /* renamed from: J */
    public static final String f34693J = "SelectTextHelper";

    /* renamed from: K */
    public static int f34694K = 2;

    /* renamed from: L */
    public static int f34695L = 100;

    /* renamed from: M */
    public static final int f34696M = 120;

    /* renamed from: N */
    public static int f34697N;

    /* renamed from: A */
    public boolean f34698A;

    /* renamed from: D */
    public ViewTreeObserver.OnPreDrawListener f34701D;

    /* renamed from: E */
    public ViewTreeObserver.OnScrollChangedListener f34702E;

    /* renamed from: F */
    public View.OnTouchListener f34703F;

    /* renamed from: G */
    public boolean f34704G;

    /* renamed from: a */
    public h f34707a;

    /* renamed from: b */
    public h f34708b;

    /* renamed from: c */
    public k f34709c;

    /* renamed from: d */
    public Magnifier f34710d;

    /* renamed from: e */
    public boolean f34711e;

    /* renamed from: g */
    public j f34713g;

    /* renamed from: h */
    public Context f34714h;

    /* renamed from: i */
    public TextView f34715i;

    /* renamed from: j */
    public Spannable f34716j;

    /* renamed from: k */
    public int f34717k;

    /* renamed from: l */
    public int f34718l;

    /* renamed from: n */
    public int f34720n;

    /* renamed from: o */
    public int f34721o;

    /* renamed from: p */
    public int f34722p;

    /* renamed from: q */
    public boolean f34723q;

    /* renamed from: r */
    public boolean f34724r;

    /* renamed from: s */
    public boolean f34725s;

    /* renamed from: t */
    public boolean f34726t;

    /* renamed from: u */
    public int f34727u;

    /* renamed from: v */
    public int f34728v;

    /* renamed from: w */
    public int f34729w;

    /* renamed from: x */
    public List<String> f34730x;

    /* renamed from: y */
    public List<View.OnClickListener> f34731y;

    /* renamed from: z */
    public BackgroundColorSpan f34732z;

    /* renamed from: f */
    public l f34712f = new l(this, null);

    /* renamed from: m */
    public int f34719m = 0;

    /* renamed from: B */
    public boolean f34699B = true;

    /* renamed from: C */
    public boolean f34700C = false;

    /* renamed from: H */
    public final Runnable f34705H = new e();

    /* renamed from: I */
    public final Runnable f34706I = new f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.textview.e$a */
    public class a implements View.OnAttachStateChangeListener {
        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View v11) {
            C10249e.this.m39138M();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View v11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.textview.e$b */
    public class b implements ViewTreeObserver.OnPreDrawListener {
        public b() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (C10249e.this.f34698A) {
                C10249e.this.f34698A = false;
                C10249e.this.m39145Z(C10249e.f34695L);
            }
            if (C10249e.this.f34719m != 0) {
                return true;
            }
            int[] iArr = new int[2];
            C10249e.this.f34715i.getLocationInWindow(iArr);
            C10249e.this.f34719m = iArr[0];
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.textview.e$c */
    public class c implements View.OnTouchListener {
        public c() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            C10249e.this.m39148c0();
            C10249e.this.f34715i.getRootView().setOnTouchListener(null);
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.textview.e$d */
    public class d implements ViewTreeObserver.OnScrollChangedListener {
        public d() {
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            if (C10249e.this.f34711e || C10249e.this.f34704G) {
                return;
            }
            if (!C10249e.this.f34725s) {
                C10249e.this.m39148c0();
                return;
            }
            if (!C10249e.this.f34698A && !C10249e.this.f34699B) {
                C10249e.this.f34698A = true;
                if (C10249e.this.f34709c != null && C10249e.this.f34709c.m39192c()) {
                    C10249e.this.f34709c.m39191b();
                }
                if (C10249e.this.f34707a != null) {
                    C10249e.this.f34707a.m39184c();
                }
                if (C10249e.this.f34708b != null) {
                    C10249e.this.f34708b.m39184c();
                }
                if (C10249e.this.f34715i != null) {
                    C10249e.this.f34715i.removeCallbacks(C10249e.this.f34705H);
                    C10249e.this.f34715i.postDelayed(C10249e.this.f34705H, 100L);
                }
            }
            if (C10249e.this.f34713g != null) {
                C10249e.this.f34713g.mo38483c();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.textview.e$e */
    public class e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C10249e.this.f34698A) {
                C10249e.this.f34698A = false;
                C10249e.this.m39145Z(C10249e.f34695L);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.textview.e$f */
    public class f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!C10249e.this.f34699B && !C10249e.this.f34704G) {
                if (C10249e.this.f34709c != null) {
                    C10249e.this.m39155k0();
                }
                if (C10249e.this.f34707a != null) {
                    C10249e c10249e = C10249e.this;
                    c10249e.m39154j0(c10249e.f34707a);
                }
                if (C10249e.this.f34708b != null) {
                    C10249e c10249e2 = C10249e.this;
                    c10249e2.m39154j0(c10249e2.f34708b);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.textview.e$g */
    public static class g {

        /* renamed from: a */
        public TextView f34737a;

        /* renamed from: b */
        public int f34738b = -15500842;

        /* renamed from: c */
        public int f34739c = -5250572;

        /* renamed from: d */
        public float f34740d = 22.0f;

        /* renamed from: e */
        public boolean f34741e = true;

        /* renamed from: f */
        public boolean f34742f = true;

        /* renamed from: g */
        public boolean f34743g = true;

        /* renamed from: h */
        public boolean f34744h = true;

        /* renamed from: i */
        public int f34745i = 5;

        /* renamed from: j */
        public int f34746j = C8207R.drawable.bg_circular_bead_4c4c4c;

        /* renamed from: k */
        public int f34747k = C8207R.drawable.ic_bg_view_selection_toolbar_arrows;

        /* renamed from: l */
        public List<String> f34748l = new LinkedList();

        /* renamed from: m */
        public List<View.OnClickListener> f34749m = new LinkedList();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.widget.textview.e$g$a */
        public interface a {
            void onClick();
        }

        /* renamed from: n */
        public g m39170n(@StringRes int textResId, View.OnClickListener listener) {
            this.f34748l.add(this.f34737a.getContext().getResources().getString(textResId));
            this.f34749m.add(listener);
            return this;
        }

        /* renamed from: o */
        public g m39171o(String itemText, View.OnClickListener listener) {
            this.f34748l.add(itemText);
            this.f34749m.add(listener);
            return this;
        }

        /* renamed from: p */
        public C10249e m39172p() {
            return new C10249e(this);
        }

        /* renamed from: q */
        public g m39173q(@ColorInt int cursorHandleColor) {
            this.f34738b = cursorHandleColor;
            return this;
        }

        /* renamed from: r */
        public g m39174r(float cursorHandleSizeInDp) {
            this.f34740d = cursorHandleSizeInDp;
            return this;
        }

        /* renamed from: s */
        public g m39175s(boolean magnifierShow) {
            this.f34744h = magnifierShow;
            return this;
        }

        /* renamed from: t */
        public g m39176t(int popSpanCount) {
            this.f34745i = popSpanCount;
            return this;
        }

        /* renamed from: u */
        public g m39177u(int popBgResource, int popArrowImg) {
            this.f34746j = popBgResource;
            this.f34747k = popArrowImg;
            return this;
        }

        /* renamed from: v */
        public g m39178v(boolean scrollShow) {
            this.f34743g = scrollShow;
            return this;
        }

        /* renamed from: w */
        public g m39179w(boolean selectAll) {
            this.f34741e = selectAll;
            return this;
        }

        /* renamed from: x */
        public g m39180x(boolean selectedAllNoPop) {
            this.f34742f = selectedAllNoPop;
            return this;
        }

        /* renamed from: y */
        public g m39181y(@ColorInt int selectedBgColor) {
            this.f34739c = selectedBgColor;
            return this;
        }

        public g(TextView textView) {
            this.f34737a = textView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.textview.e$h */
    public class h extends View {

        /* renamed from: a */
        public PopupWindow f34750a;

        /* renamed from: b */
        public Paint f34751b;

        /* renamed from: c */
        public int f34752c;

        /* renamed from: d */
        public int f34753d;

        /* renamed from: e */
        public int f34754e;

        /* renamed from: f */
        public int f34755f;

        /* renamed from: g */
        public int f34756g;

        /* renamed from: h */
        public int f34757h;

        /* renamed from: i */
        public boolean f34758i;

        /* renamed from: j */
        public int f34759j;

        /* renamed from: k */
        public int f34760k;

        /* renamed from: l */
        public int f34761l;

        /* renamed from: m */
        public int f34762m;

        /* renamed from: n */
        public int[] f34763n;

        public h(boolean isLeft) {
            super(C10249e.this.f34714h);
            this.f34752c = C10249e.this.f34722p / 2;
            this.f34753d = C10249e.m39105O(10.0f);
            this.f34754e = C10249e.m39105O(32.0f);
            this.f34755f = C10249e.m39105O(7.0f);
            this.f34756g = C10249e.m39105O(1.0f);
            this.f34757h = C10249e.m39105O(4.0f);
            this.f34763n = new int[2];
            this.f34758i = isLeft;
            Paint paint = new Paint(1);
            this.f34751b = paint;
            paint.setColor(C10249e.this.f34721o);
            PopupWindow popupWindow = new PopupWindow(this);
            this.f34750a = popupWindow;
            popupWindow.setClippingEnabled(false);
            this.f34750a.setWidth(this.f34753d + (this.f34755f * 2));
            this.f34750a.setHeight(this.f34754e + (this.f34755f / 2));
            invalidate();
        }

        /* renamed from: b */
        public final void m39183b() {
            this.f34758i = !this.f34758i;
            invalidate();
        }

        /* renamed from: c */
        public void m39184c() {
            PopupWindow popupWindow = this.f34750a;
            if (popupWindow == null || !popupWindow.isShowing()) {
                return;
            }
            this.f34750a.dismiss();
        }

        /* renamed from: d */
        public int m39185d() {
            return (this.f34763n[0] + C10249e.this.f34715i.getPaddingLeft()) - ((this.f34753d + (this.f34755f * 2)) / 2);
        }

        /* renamed from: e */
        public int m39186e() {
            int i11;
            int i12;
            if (C10249e.this.f34715i.getLineCount() > 1) {
                i11 = -4;
                i12 = 22;
            } else {
                i11 = 4;
                i12 = 12;
            }
            return (this.f34763n[1] + C10249e.this.f34715i.getPaddingTop()) - (this.f34758i ? this.f34754e - i11 : i12 + (this.f34754e - (this.f34755f * 2)));
        }

        /* renamed from: f */
        public void m39187f(int x11, int y11) {
            C10249e.this.f34715i.getLocationInWindow(this.f34763n);
            this.f34750a.showAtLocation(C10249e.this.f34715i, 0, x11 + m39185d(), y11 + m39186e());
        }

        /* renamed from: g */
        public void m39188g(int x11, int y11) {
            C10249e.this.f34715i.getLocationInWindow(this.f34763n);
            int i11 = this.f34758i ? C10249e.this.f34712f.f34775a : C10249e.this.f34712f.f34776b;
            int iM39108S = C10249e.m39108S(C10249e.this.f34715i, x11, y11 - this.f34763n[1], i11);
            if (iM39108S != i11) {
                C10249e.this.m39149d0();
                if (!this.f34758i) {
                    int i12 = this.f34761l;
                    if (iM39108S < i12) {
                        h hVarM39140P = C10249e.this.m39140P(true);
                        hVarM39140P.m39183b();
                        m39183b();
                        int i13 = this.f34761l;
                        this.f34762m = i13;
                        C10249e.this.m39151f0(iM39108S, i13);
                        hVarM39140P.m39189h();
                    } else {
                        C10249e.this.m39151f0(i12, iM39108S);
                    }
                } else if (iM39108S > this.f34762m) {
                    h hVarM39140P2 = C10249e.this.m39140P(false);
                    m39183b();
                    hVarM39140P2.m39183b();
                    int i14 = this.f34762m;
                    this.f34761l = i14;
                    C10249e.this.m39151f0(i14, iM39108S);
                    hVarM39140P2.m39189h();
                } else {
                    C10249e.this.m39151f0(iM39108S, -1);
                }
                m39189h();
            }
        }

        /* renamed from: h */
        public final void m39189h() {
            C10249e.this.f34715i.getLocationInWindow(this.f34763n);
            Layout layout = C10249e.this.f34715i.getLayout();
            if (this.f34758i) {
                this.f34750a.update(((int) layout.getPrimaryHorizontal(C10249e.this.f34712f.f34775a)) + m39185d(), layout.getLineBottom(layout.getLineForOffset(C10249e.this.f34712f.f34775a)) + m39186e(), -1, -1);
            } else {
                this.f34750a.update(((int) layout.getPrimaryHorizontal(C10249e.this.f34712f.f34776b)) + m39185d(), layout.getLineBottom(layout.getLineForOffset(C10249e.this.f34712f.f34776b)) + m39186e(), -1, -1);
            }
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            int iM39105O = C10249e.m39105O(4.0f);
            if (this.f34758i) {
                canvas.drawCircle((this.f34753d / 2) + this.f34755f, r2 + iM39105O, this.f34757h, this.f34751b);
                int i11 = this.f34753d;
                int i12 = this.f34755f;
                int i13 = this.f34756g;
                canvas.drawRect((((i12 * 2) + i11) / 2) - i13, this.f34757h + iM39105O, ((i11 + (i12 * 2)) / 2) + i13, ((this.f34754e + (i12 / 2)) - iM39105O) + 6, this.f34751b);
                return;
            }
            int i14 = this.f34753d / 2;
            int i15 = this.f34755f;
            int i16 = this.f34754e + (i15 / 2);
            canvas.drawCircle(i14 + i15, (i16 - r1) - iM39105O, this.f34757h, this.f34751b);
            int i17 = this.f34753d;
            int i18 = this.f34755f;
            int i19 = this.f34756g;
            canvas.drawRect((((i18 * 2) + i17) / 2) - i19, iM39105O - 6, ((i17 + (i18 * 2)) / 2) + i19, (this.f34754e + (i18 / 2)) - iM39105O, this.f34751b);
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x00cc  */
        @Override // android.view.View
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean onTouchEvent(MotionEvent event) {
            int action = event.getAction();
            if (action != 0) {
                if (action == 1) {
                    C10249e.this.m39155k0();
                    if (C10249e.this.f34726t && Build.VERSION.SDK_INT >= 28 && C10249e.this.f34710d != null) {
                        C10249e.this.f34710d.dismiss();
                        C10249e.this.f34711e = false;
                    }
                } else if (action != 2) {
                    if (action == 3) {
                    }
                } else {
                    C10249e.this.f34709c.m39191b();
                    if (C10249e.this.f34713g != null) {
                        C10249e.this.f34713g.mo38481a();
                    }
                    int rawX = (int) event.getRawX();
                    int rawY = (int) event.getRawY();
                    m39188g(((this.f34759j + rawX) - this.f34753d) - C10249e.this.f34719m, ((this.f34760k + rawY) - this.f34754e) - ((int) C10249e.this.f34715i.getTextSize()));
                    if (C10249e.this.f34726t && Build.VERSION.SDK_INT >= 28) {
                        if (C10249e.this.f34710d == null) {
                            C10249e c10249e = C10249e.this;
                            C6085n.m21538a();
                            c10249e.f34710d = C6084m.m21537a(C10249e.this.f34715i);
                            C10249e.this.f34710d.getWidth();
                        }
                        int[] iArr = new int[2];
                        C10249e.this.f34715i.getLocationOnScreen(iArr);
                        int i11 = rawX - iArr[0];
                        int iMax = Math.max((rawY - iArr[1]) - C10249e.m39105O(32.0f), 0);
                        int height = C10249e.this.f34715i.getHeight();
                        if (rawY > iArr[1] + height + C10249e.m39105O(32.0f)) {
                            iMax = height;
                        }
                        C10249e.this.f34710d.show(i11, iMax);
                        C10249e.this.f34711e = true;
                    }
                }
            } else {
                this.f34761l = C10249e.this.f34712f.f34775a;
                this.f34762m = C10249e.this.f34712f.f34776b;
                this.f34759j = (int) event.getX();
                this.f34760k = (int) event.getY();
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.textview.e$i */
    public class i extends LinkMovementMethod {

        /* renamed from: a */
        public long f34765a;

        public i() {
        }

        @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
        public boolean onTouchEvent(TextView widget, Spannable buffer, MotionEvent event) {
            int action = event.getAction();
            if (action == 1 || action == 0) {
                int x11 = (int) event.getX();
                int y11 = (int) event.getY();
                int totalPaddingLeft = x11 - widget.getTotalPaddingLeft();
                int totalPaddingTop = y11 - widget.getTotalPaddingTop();
                int scrollX = totalPaddingLeft + widget.getScrollX();
                int scrollY = totalPaddingTop + widget.getScrollY();
                Layout layout = widget.getLayout();
                int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(scrollY), scrollX);
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) buffer.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                if (clickableSpanArr.length != 0) {
                    if (action == 1) {
                        if (this.f34765a + ViewConfiguration.getLongPressTimeout() < System.currentTimeMillis()) {
                            return false;
                        }
                        ClickableSpan clickableSpan = clickableSpanArr[0];
                        if (clickableSpan instanceof URLSpan) {
                            URLSpan uRLSpan = (URLSpan) clickableSpan;
                            if (!TextUtils.isEmpty(uRLSpan.getURL())) {
                                if (C10249e.this.f34713g != null) {
                                    C10249e.this.f34700C = true;
                                    C10249e.this.f34713g.mo38482b(uRLSpan.getURL());
                                }
                                return true;
                            }
                            clickableSpanArr[0].onClick(widget);
                        }
                    } else if (action == 0) {
                        this.f34765a = System.currentTimeMillis();
                        Selection.setSelection(buffer, buffer.getSpanStart(clickableSpanArr[0]), buffer.getSpanEnd(clickableSpanArr[0]));
                    }
                    return true;
                }
                Selection.removeSelection(buffer);
            }
            return super.onTouchEvent(widget, buffer, event);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.textview.e$j */
    public interface j {
        /* renamed from: a */
        void mo38481a();

        /* renamed from: b */
        void mo38482b(String url);

        /* renamed from: c */
        void mo38483c();

        /* renamed from: d */
        void mo38484d();

        /* renamed from: e */
        void mo38485e(CharSequence content);

        /* renamed from: f */
        void mo38486f();

        void onClick(View v11);

        void onDismiss();

        void onLongClick(View v11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.textview.e$k */
    public class k {

        /* renamed from: a */
        public PopupWindow f34767a;

        /* renamed from: b */
        public int[] f34768b = new int[2];

        /* renamed from: c */
        public int f34769c;

        /* renamed from: d */
        public int f34770d;

        /* renamed from: e */
        public SelectTextPopAdapter f34771e;

        /* renamed from: f */
        public RecyclerView f34772f;

        /* renamed from: g */
        public ImageView f34773g;

        public k(final Context context) {
            View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.pop_operate, (ViewGroup) null);
            this.f34772f = (RecyclerView) viewInflate.findViewById(C8207R.id.rv_content);
            this.f34773g = (ImageView) viewInflate.findViewById(C8207R.id.iv_arrow);
            if (C10249e.this.f34728v != 0) {
                this.f34772f.setBackgroundResource(C10249e.this.f34728v);
            }
            if (C10249e.this.f34729w != 0) {
                this.f34773g.setBackgroundResource(C10249e.this.f34729w);
            }
            int size = C10249e.this.f34730x.size();
            this.f34769c = C10249e.m39105O((Math.min(size, C10249e.this.f34727u) * 52) + 48);
            int i11 = (size / C10249e.this.f34727u) + (size % C10249e.this.f34727u == 0 ? 0 : 1);
            this.f34770d = C10249e.m39105O(((i11 + 1) * 12) + (i11 * 52) + 5);
            PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, false);
            this.f34767a = popupWindow;
            popupWindow.setClippingEnabled(false);
            SelectTextPopAdapter selectTextPopAdapter = new SelectTextPopAdapter(context, C10249e.this.f34730x);
            this.f34771e = selectTextPopAdapter;
            selectTextPopAdapter.m39083r(new SelectTextPopAdapter.InterfaceC10244b() { // from class: com.chaoxing.mobile.chat.widget.textview.f
                @Override // com.chaoxing.mobile.chat.widget.textview.SelectTextPopAdapter.InterfaceC10244b
                /* renamed from: a */
                public final void mo39086a(int i12) {
                    C10249e.k.m39190a(this.f34779a, i12);
                }
            });
            RecyclerView recyclerView = this.f34772f;
            if (recyclerView != null) {
                recyclerView.setAdapter(this.f34771e);
            }
        }

        /* renamed from: b */
        public void m39191b() {
            this.f34767a.dismiss();
            if (C10249e.this.f34713g != null) {
                C10249e.this.f34713g.mo38481a();
            }
        }

        /* renamed from: c */
        public boolean m39192c() {
            PopupWindow popupWindow = this.f34767a;
            if (popupWindow == null) {
                return false;
            }
            return popupWindow.isShowing();
        }

        /* renamed from: a */
        public static /* synthetic */ void m39190a(k kVar, int i11) {
            kVar.m39191b();
            ((View.OnClickListener) C10249e.this.f34731y.get(i11)).onClick(null);
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x0116  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x011b  */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void m39193d() {
            int width;
            int i11;
            int i12;
            int i13;
            int iM39105O;
            int iM39105O2;
            int iM39107R = C10249e.m39107R();
            int size = C10249e.this.f34730x.size();
            if (size <= 0) {
                return;
            }
            if (size > C10249e.this.f34727u) {
                this.f34772f.setLayoutManager(new GridLayoutManager(C10249e.this.f34714h, C10249e.this.f34727u, 1, false));
            } else {
                this.f34772f.setLayoutManager(new GridLayoutManager(C10249e.this.f34714h, size, 1, false));
            }
            C10249e.this.f34715i.getLocationInWindow(this.f34768b);
            Layout layout = C10249e.this.f34715i.getLayout();
            int primaryHorizontal = ((int) layout.getPrimaryHorizontal(C10249e.this.f34712f.f34775a)) + this.f34768b[0];
            int lineTop = layout.getLineTop(layout.getLineForOffset(C10249e.this.f34712f.f34775a));
            int lineTop2 = layout.getLineTop(layout.getLineForOffset(C10249e.this.f34712f.f34776b));
            int[] iArr = this.f34768b;
            int i14 = (iArr[1] + lineTop) - this.f34770d;
            if (i14 < 0) {
                i14 = 0;
            }
            if (lineTop == lineTop2) {
                width = (primaryHorizontal + (((int) layout.getPrimaryHorizontal(C10249e.this.f34712f.f34776b)) + this.f34768b[0])) / 2;
                i11 = this.f34769c / 2;
            } else {
                width = (primaryHorizontal + ((iArr[0] + C10249e.this.f34715i.getWidth()) - C10249e.this.f34715i.getPaddingRight())) / 2;
                i11 = this.f34769c / 2;
            }
            int i15 = width - i11;
            if (i15 <= 0) {
                i12 = i15;
                i15 = 0;
            } else {
                int i16 = this.f34769c;
                if (i15 + i16 > iM39107R) {
                    i15 = iM39107R - i16;
                    i12 = i15;
                } else {
                    i12 = 0;
                }
            }
            this.f34767a.showAtLocation(C10249e.this.f34715i, 0, i15, i14);
            if (i12 == 0) {
                i13 = this.f34769c / 2;
                iM39105O = C10249e.m39105O(16.0f);
            } else {
                if (i12 < 0) {
                    iM39105O2 = i12 + (this.f34769c / 2);
                    if (iM39105O2 >= C10249e.m39105O(4.0f)) {
                        iM39105O2 = C10249e.m39105O(4.0f);
                    } else if (iM39105O2 > this.f34769c - C10249e.m39105O(4.0f)) {
                        iM39105O2 = this.f34769c - C10249e.m39105O(4.0f);
                    }
                    this.f34773g.setTranslationX(iM39105O2);
                }
                i13 = (i12 + (this.f34769c / 2)) - i15;
                iM39105O = C10249e.m39105O(16.0f);
            }
            iM39105O2 = i13 - iM39105O;
            if (iM39105O2 >= C10249e.m39105O(4.0f)) {
            }
            this.f34773g.setTranslationX(iM39105O2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.textview.e$l */
    public class l {

        /* renamed from: a */
        public int f34775a;

        /* renamed from: b */
        public int f34776b;

        /* renamed from: c */
        public String f34777c;

        public l() {
        }

        public /* synthetic */ l(C10249e c10249e, a aVar) {
            this();
        }
    }

    /* renamed from: U */
    public final void m39141U() {
        this.f34699B = true;
        this.f34700C = false;
        h hVar = this.f34707a;
        if (hVar != null) {
            hVar.m39184c();
        }
        h hVar2 = this.f34708b;
        if (hVar2 != null) {
            hVar2.m39184c();
        }
        k kVar = this.f34709c;
        if (kVar == null || !kVar.m39192c()) {
            return;
        }
        this.f34709c.m39191b();
    }

    /* renamed from: f0 */
    public final void m39151f0(int startPos, int endPos) {
        if (startPos != -1) {
            this.f34712f.f34775a = startPos;
        }
        if (endPos != -1) {
            this.f34712f.f34776b = endPos;
        }
        l lVar = this.f34712f;
        int i11 = lVar.f34775a;
        int i12 = lVar.f34776b;
        if (i11 > i12) {
            lVar.f34775a = i12;
            lVar.f34776b = i11;
        }
        if (this.f34716j != null) {
            if (this.f34732z == null) {
                this.f34732z = new BackgroundColorSpan(this.f34720n);
            }
            try {
                l lVar2 = this.f34712f;
                lVar2.f34777c = this.f34716j.subSequence(lVar2.f34775a, lVar2.f34776b).toString();
                Spannable spannable = this.f34716j;
                BackgroundColorSpan backgroundColorSpan = this.f34732z;
                l lVar3 = this.f34712f;
                spannable.setSpan(backgroundColorSpan, lVar3.f34775a, lVar3.f34776b, 17);
                j jVar = this.f34713g;
                if (jVar != null) {
                    jVar.mo38485e(this.f34712f.f34777c);
                }
            } catch (Exception e11) {
                EMLog.m113211e(f34693J, "e = " + e11.toString());
                EMLog.m113212i(f34693J, "content = " + ((Object) this.f34716j) + ", mSelectionInfo.mStart = " + this.f34712f.f34775a + ", mSelectionInfo.mEnd = " + this.f34712f.f34776b);
            }
        }
    }

    /* renamed from: W */
    public static boolean m39110W(Layout layout, int offset) {
        return offset > 0 && layout.getLineForOffset(offset) == layout.getLineForOffset(offset - 1) + 1;
    }

    /* renamed from: M */
    public void m39138M() {
        this.f34715i.getViewTreeObserver().removeOnScrollChangedListener(this.f34702E);
        this.f34715i.getViewTreeObserver().removeOnPreDrawListener(this.f34701D);
        this.f34715i.getRootView().setOnTouchListener(null);
        m39148c0();
        this.f34707a = null;
        this.f34708b = null;
        this.f34709c = null;
    }

    /* renamed from: N */
    public void m39139N() {
        k kVar = this.f34709c;
        if (kVar != null) {
            kVar.m39191b();
        }
    }

    /* renamed from: P */
    public final h m39140P(boolean isLeft) {
        return this.f34707a.f34758i == isLeft ? this.f34707a : this.f34708b;
    }

    /* renamed from: V */
    public final void m39142V() {
        TextView textView = this.f34715i;
        textView.setText(textView.getText(), TextView.BufferType.SPANNABLE);
        this.f34715i.setOnTouchListener(new View.OnTouchListener() { // from class: com.chaoxing.mobile.chat.widget.textview.b
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return C10249e.m39111a(this.f34690a, view, motionEvent);
            }
        });
        this.f34715i.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.widget.textview.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C10249e.m39113c(this.f34691a, view);
            }
        });
        this.f34715i.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.chaoxing.mobile.chat.widget.textview.d
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return C10249e.m39112b(this.f34692a, view);
            }
        });
    }

    /* renamed from: X */
    public boolean m39143X() {
        k kVar = this.f34709c;
        if (kVar != null) {
            return kVar.m39192c();
        }
        return false;
    }

    /* renamed from: Z */
    public final void m39145Z(int duration) {
        TextView textView = this.f34715i;
        if (textView == null) {
            return;
        }
        textView.removeCallbacks(this.f34705H);
        this.f34715i.removeCallbacks(this.f34706I);
        if (duration <= 0) {
            this.f34706I.run();
        } else {
            this.f34715i.postDelayed(this.f34706I, duration);
        }
    }

    /* renamed from: d0 */
    public final void m39149d0() {
        BackgroundColorSpan backgroundColorSpan;
        this.f34712f.f34777c = null;
        Spannable spannable = this.f34716j;
        if (spannable == null || (backgroundColorSpan = this.f34732z) == null) {
            return;
        }
        spannable.removeSpan(backgroundColorSpan);
        this.f34732z = null;
    }

    /* renamed from: g0 */
    public void m39152g0(j selectListener) {
        this.f34713g = selectListener;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void handleSelector(SelectTextEvent event) {
        if (this.f34715i == null) {
            return;
        }
        String type = event.getType();
        if (TextUtils.isEmpty(type)) {
            return;
        }
        C6335d.m22919d().mo22909i(f34693J, "handleSelector = " + type);
        type.getClass();
        switch (type) {
            case "dismissAllIns":
                m39147b0();
                break;
            case "dismissAllPop":
                m39148c0();
                break;
            case "dismissAllPopDelayed":
                m39145Z(120);
                break;
        }
    }

    /* renamed from: j0 */
    public final void m39154j0(h cursorHandle) {
        Layout layout = this.f34715i.getLayout();
        if (layout == null) {
            return;
        }
        int i11 = cursorHandle.f34758i ? this.f34712f.f34775a : this.f34712f.f34776b;
        try {
            cursorHandle.m39187f((int) layout.getPrimaryHorizontal(i11), layout.getLineBottom(layout.getLineForOffset(i11)));
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22909i(f34693J, "e = " + e11.toString());
        }
    }

    public C10249e(g builder) {
        this.f34731y = new LinkedList();
        TextView textView = builder.f34737a;
        this.f34715i = textView;
        this.f34714h = textView.getContext();
        this.f34720n = builder.f34739c;
        this.f34721o = builder.f34738b;
        this.f34723q = builder.f34741e;
        this.f34725s = builder.f34743g;
        this.f34726t = builder.f34744h;
        this.f34727u = builder.f34745i;
        this.f34728v = builder.f34746j;
        this.f34729w = builder.f34747k;
        this.f34724r = builder.f34742f;
        this.f34730x = builder.f34748l;
        this.f34731y = builder.f34749m;
        this.f34722p = m39105O(builder.f34740d);
        m39142V();
    }

    /* renamed from: O */
    public static int m39105O(float dpValue) {
        return (int) ((dpValue * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: Q */
    public static int m39106Q() {
        return Resources.getSystem().getDisplayMetrics().heightPixels;
    }

    /* renamed from: R */
    public static int m39107R() {
        return Resources.getSystem().getDisplayMetrics().widthPixels;
    }

    /* renamed from: S */
    public static int m39108S(TextView textView, int x11, int y11, int previousOffset) {
        Layout layout = textView.getLayout();
        if (layout == null) {
            return -1;
        }
        int lineForVertical = layout.getLineForVertical(y11);
        if (m39110W(layout, previousOffset)) {
            int primaryHorizontal = (int) layout.getPrimaryHorizontal(previousOffset - 1);
            int lineRight = (int) layout.getLineRight(lineForVertical);
            if (x11 > lineRight - ((lineRight - primaryHorizontal) / 2)) {
                previousOffset--;
            }
        }
        int lineForOffset = layout.getLineForOffset(previousOffset);
        int lineTop = layout.getLineTop(lineForOffset);
        int lineBottom = layout.getLineBottom(lineForOffset);
        int i11 = (lineBottom - lineTop) / 2;
        if ((lineForVertical == lineForOffset + 1 && y11 - lineBottom < i11) || (lineForVertical == lineForOffset - 1 && lineTop - y11 < i11)) {
            lineForVertical = lineForOffset;
        }
        int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, x11);
        if (offsetForHorizontal < textView.getText().length() - 1) {
            int i12 = offsetForHorizontal + 1;
            if (m39110W(layout, i12)) {
                int primaryHorizontal2 = (int) layout.getPrimaryHorizontal(offsetForHorizontal);
                int lineRight2 = (int) layout.getLineRight(lineForVertical);
                if (x11 > lineRight2 - ((lineRight2 - primaryHorizontal2) / 2)) {
                    return i12;
                }
            }
        }
        return offsetForHorizontal;
    }

    /* renamed from: T */
    public static int m39109T(TextView textView, int x11, int y11) {
        Layout layout = textView.getLayout();
        if (layout != null) {
            int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(y11), x11);
            if (((int) layout.getPrimaryHorizontal(offsetForHorizontal)) > x11) {
                return layout.getOffsetToLeftOf(offsetForHorizontal);
            }
            return offsetForHorizontal;
        }
        return -1;
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m39111a(C10249e c10249e, View view, MotionEvent motionEvent) {
        c10249e.getClass();
        c10249e.f34717k = (int) motionEvent.getX();
        c10249e.f34718l = (int) motionEvent.getY();
        return false;
    }

    /* renamed from: b */
    public static /* synthetic */ boolean m39112b(C10249e c10249e, View view) {
        c10249e.m39144Y();
        return true;
    }

    /* renamed from: c */
    public static /* synthetic */ void m39113c(C10249e c10249e, View view) {
        k kVar;
        c10249e.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (c10249e.f34700C) {
            c10249e.f34700C = false;
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        if (c10249e.f34713g != null && ((kVar = c10249e.f34709c) == null || !kVar.m39192c())) {
            c10249e.f34713g.onDismiss();
        }
        c10249e.m39148c0();
        j jVar = c10249e.f34713g;
        if (jVar != null) {
            jVar.onClick(c10249e.f34715i);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: h0 */
    public static void m39119h0(View v11, int w11, int h11) {
        ViewGroup.LayoutParams layoutParams = v11.getLayoutParams();
        layoutParams.width = w11;
        layoutParams.height = h11;
        v11.setLayoutParams(layoutParams);
    }

    /* renamed from: Y */
    public void m39144Y() {
        C10245a.m39087b().m39088a(new SelectTextEvent("dismissAllIns"));
        this.f34704G = false;
        m39146a0();
        this.f34715i.addOnAttachStateChangeListener(new a());
        this.f34701D = new b();
        this.f34715i.getViewTreeObserver().addOnPreDrawListener(this.f34701D);
        this.f34703F = new c();
        this.f34715i.getRootView().setOnTouchListener(this.f34703F);
        this.f34702E = new d();
        this.f34715i.getViewTreeObserver().addOnScrollChangedListener(this.f34702E);
        if (this.f34709c == null) {
            this.f34709c = new k(this.f34714h);
        }
        if (this.f34723q) {
            m39153i0();
        } else {
            m39156l0(this.f34717k, this.f34718l);
        }
        j jVar = this.f34713g;
        if (jVar != null) {
            jVar.onLongClick(this.f34715i);
        }
    }

    /* renamed from: a0 */
    public final void m39146a0() {
        if (!C10245a.m39087b().m39089c(this)) {
            C10245a.m39087b().m39090d(this, SelectTextEvent.class);
        }
    }

    /* renamed from: b0 */
    public void m39147b0() {
        C6335d.m22919d().mo22909i(f34693J, "release...");
        this.f34704G = true;
        this.f34699B = true;
        m39148c0();
        if (C10245a.m39087b().m39089c(this)) {
            C10245a.m39087b().m39091e();
        }
    }

    /* renamed from: c0 */
    public void m39148c0() {
        C6335d.m22919d().mo22909i(f34693J, "reset-");
        m39141U();
        m39149d0();
        j jVar = this.f34713g;
        if (jVar != null) {
            jVar.mo38486f();
        }
        h hVar = this.f34707a;
        if (hVar != null) {
            hVar.m39184c();
            this.f34707a = null;
        }
        h hVar2 = this.f34708b;
        if (hVar2 != null) {
            hVar2.m39184c();
            this.f34708b = null;
        }
        k kVar = this.f34709c;
        if (kVar != null && kVar.m39192c()) {
            this.f34709c.m39191b();
        }
    }

    /* renamed from: e0 */
    public void m39150e0() {
        m39141U();
        m39151f0(0, this.f34715i.getText().length());
        this.f34699B = false;
        m39154j0(this.f34707a);
        m39154j0(this.f34708b);
        m39155k0();
    }

    /* renamed from: i0 */
    public final void m39153i0() {
        m39148c0();
        this.f34699B = false;
        if (this.f34707a == null) {
            this.f34707a = new h(true);
        }
        if (this.f34708b == null) {
            this.f34708b = new h(false);
        }
        if (this.f34715i.getText() instanceof Spannable) {
            this.f34716j = (Spannable) this.f34715i.getText();
        }
        if (this.f34716j == null || this.f34704G) {
            return;
        }
        m39151f0(0, this.f34715i.getText().length());
        m39154j0(this.f34707a);
        m39154j0(this.f34708b);
        m39155k0();
    }

    /* renamed from: k0 */
    public final void m39155k0() {
        C6335d.m22919d().mo22909i(f34693J, "-showOperateWindow---");
        if (!this.f34704G) {
            if (this.f34709c == null) {
                this.f34709c = new k(this.f34714h);
            }
            if (!this.f34709c.m39192c() && this.f34713g != null) {
                m39146a0();
                this.f34713g.mo38484d();
            }
        }
    }

    /* renamed from: l0 */
    public final void m39156l0(int x11, int y11) {
        m39148c0();
        this.f34699B = false;
        if (this.f34707a == null) {
            this.f34707a = new h(true);
        }
        if (this.f34708b == null) {
            this.f34708b = new h(false);
        }
        int iM39109T = m39109T(this.f34715i, x11, y11);
        int i11 = f34694K + iM39109T;
        if (this.f34715i.getText() instanceof Spannable) {
            this.f34716j = (Spannable) this.f34715i.getText();
        }
        if (this.f34716j != null && i11 - 1 < this.f34715i.getText().length() && !this.f34704G) {
            m39151f0(iM39109T, i11);
            m39154j0(this.f34707a);
            m39154j0(this.f34708b);
            m39155k0();
        }
    }
}
