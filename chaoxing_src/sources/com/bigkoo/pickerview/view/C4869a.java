package com.bigkoo.pickerview.view;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import com.bigkoo.pickerview.C4868R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p204f3.C5838a;
import p215g3.InterfaceC5894c;
import p225h3.C5981c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bigkoo.pickerview.view.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4869a {

    /* renamed from: a */
    public Context f13810a;

    /* renamed from: b */
    public ViewGroup f13811b;

    /* renamed from: c */
    public ViewGroup f13812c;

    /* renamed from: d */
    public ViewGroup f13813d;

    /* renamed from: e */
    public C5838a f13814e;

    /* renamed from: f */
    public InterfaceC5894c f13815f;

    /* renamed from: g */
    public boolean f13816g;

    /* renamed from: h */
    public Animation f13817h;

    /* renamed from: i */
    public Animation f13818i;

    /* renamed from: j */
    public boolean f13819j;

    /* renamed from: l */
    public Dialog f13821l;

    /* renamed from: m */
    public View f13822m;

    /* renamed from: k */
    public int f13820k = 80;

    /* renamed from: n */
    public boolean f13823n = true;

    /* renamed from: o */
    public View.OnKeyListener f13824o = new d();

    /* renamed from: p */
    public final View.OnTouchListener f13825p = new e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.bigkoo.pickerview.view.a$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C4869a.this.m13915f();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bigkoo.pickerview.view.a$b */
    public class b implements Animation.AnimationListener {
        public b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            C4869a.this.m13917h();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.bigkoo.pickerview.view.a$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C4869a c4869a = C4869a.this;
            c4869a.f13814e.f18353O.removeView(c4869a.f13812c);
            C4869a.this.f13819j = false;
            C4869a.this.f13816g = false;
            if (C4869a.this.f13815f != null) {
                C4869a.this.f13815f.m19900a(C4869a.this);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bigkoo.pickerview.view.a$d */
    public class d implements View.OnKeyListener {
        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i9, KeyEvent keyEvent) {
            if (i9 != 4 || keyEvent.getAction() != 0 || !C4869a.this.m13927r()) {
                return false;
            }
            C4869a.this.m13915f();
            return true;
        }

        public d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bigkoo.pickerview.view.a$e */
    public class e implements View.OnTouchListener {
        public e() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                C4869a.this.m13915f();
                return false;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bigkoo.pickerview.view.a$f */
    public class f implements DialogInterface.OnDismissListener {
        public f() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (C4869a.this.f13815f != null) {
                C4869a.this.f13815f.m19900a(C4869a.this);
            }
        }
    }

    /* renamed from: A */
    public void m13912A(boolean z9) {
        m13935z(null, z9);
    }

    /* renamed from: q */
    public boolean mo13926q() {
        return false;
    }

    /* renamed from: B */
    public final void m13913B() {
        Dialog dialog = this.f13821l;
        if (dialog != null) {
            dialog.show();
        }
    }

    /* renamed from: e */
    public void m13914e() {
        if (this.f13813d != null) {
            Dialog dialog = new Dialog(this.f13810a, C4868R.style.custom_dialog2);
            this.f13821l = dialog;
            dialog.setCancelable(this.f13814e.f18382i0);
            this.f13821l.setContentView(this.f13813d);
            Window window = this.f13821l.getWindow();
            if (window != null) {
                window.setWindowAnimations(C4868R.style.picker_view_scale_anim);
                window.setGravity(17);
            }
            this.f13821l.setOnDismissListener(new f());
        }
    }

    /* renamed from: g */
    public final void m13916g() {
        Dialog dialog = this.f13821l;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    /* renamed from: h */
    public void m13917h() {
        this.f13814e.f18353O.post(new c());
    }

    /* renamed from: i */
    public View m13918i(int i9) {
        return this.f13811b.findViewById(i9);
    }

    /* renamed from: j */
    public Dialog m13919j() {
        return this.f13821l;
    }

    /* renamed from: k */
    public ViewGroup m13920k() {
        return this.f13811b;
    }

    /* renamed from: l */
    public final Animation m13921l() {
        return AnimationUtils.loadAnimation(this.f13810a, C5981c.m20130a(this.f13820k, true));
    }

    /* renamed from: m */
    public final Animation m13922m() {
        return AnimationUtils.loadAnimation(this.f13810a, C5981c.m20130a(this.f13820k, false));
    }

    /* renamed from: p */
    public void m13925p() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 80);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f13810a);
        if (mo13926q()) {
            ViewGroup viewGroup = (ViewGroup) layoutInflaterFrom.inflate(C4868R.layout.layout_basepickerview, (ViewGroup) null, false);
            this.f13813d = viewGroup;
            viewGroup.setBackgroundColor(0);
            ViewGroup viewGroup2 = (ViewGroup) this.f13813d.findViewById(C4868R.id.content_container);
            this.f13811b = viewGroup2;
            layoutParams.leftMargin = 30;
            layoutParams.rightMargin = 30;
            viewGroup2.setLayoutParams(layoutParams);
            m13914e();
            this.f13813d.setOnClickListener(new a());
        } else {
            C5838a c5838a = this.f13814e;
            if (c5838a.f18353O == null) {
                c5838a.f18353O = (ViewGroup) ((Activity) this.f13810a).getWindow().getDecorView();
            }
            ViewGroup viewGroup3 = (ViewGroup) layoutInflaterFrom.inflate(C4868R.layout.layout_basepickerview, this.f13814e.f18353O, false);
            this.f13812c = viewGroup3;
            viewGroup3.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            int i9 = this.f13814e.f18376f0;
            if (i9 != -1) {
                this.f13812c.setBackgroundColor(i9);
            }
            ViewGroup viewGroup4 = (ViewGroup) this.f13812c.findViewById(C4868R.id.content_container);
            this.f13811b = viewGroup4;
            viewGroup4.setLayoutParams(layoutParams);
        }
        m13930u(true);
    }

    /* renamed from: s */
    public final void m13928s(View view) {
        this.f13814e.f18353O.addView(view);
        if (this.f13823n) {
            this.f13811b.startAnimation(this.f13818i);
        }
    }

    /* renamed from: t */
    public void m13929t() {
        Dialog dialog = this.f13821l;
        if (dialog != null) {
            dialog.setCancelable(this.f13814e.f18382i0);
        }
    }

    /* renamed from: v */
    public C4869a m13931v(InterfaceC5894c interfaceC5894c) {
        this.f13815f = interfaceC5894c;
        return this;
    }

    /* renamed from: w */
    public C4869a m13932w(boolean z9) {
        ViewGroup viewGroup = this.f13812c;
        if (viewGroup != null) {
            View viewFindViewById = viewGroup.findViewById(C4868R.id.outmost_container);
            if (z9) {
                viewFindViewById.setOnTouchListener(this.f13825p);
                return this;
            }
            viewFindViewById.setOnTouchListener(null);
        }
        return this;
    }

    /* renamed from: y */
    public void m13934y(View view) {
        this.f13822m = view;
        m13933x();
    }

    /* renamed from: z */
    public void m13935z(View view, boolean z9) {
        this.f13822m = view;
        this.f13823n = z9;
        m13933x();
    }

    public C4869a(Context context) {
        this.f13810a = context;
    }

    /* renamed from: f */
    public void m13915f() {
        if (mo13926q()) {
            m13916g();
            return;
        }
        if (this.f13816g) {
            return;
        }
        if (this.f13823n) {
            this.f13817h.setAnimationListener(new b());
            this.f13811b.startAnimation(this.f13817h);
        } else {
            m13917h();
        }
        this.f13816g = true;
    }

    /* renamed from: n */
    public void m13923n() {
        this.f13818i = m13921l();
        this.f13817h = m13922m();
    }

    /* renamed from: r */
    public boolean m13927r() {
        if (mo13926q()) {
            return false;
        }
        if (this.f13812c.getParent() == null && !this.f13819j) {
            return false;
        }
        return true;
    }

    /* renamed from: u */
    public void m13930u(boolean z9) {
        ViewGroup viewGroup;
        if (mo13926q()) {
            viewGroup = this.f13813d;
        } else {
            viewGroup = this.f13812c;
        }
        viewGroup.setFocusable(z9);
        viewGroup.setFocusableInTouchMode(z9);
        if (z9) {
            viewGroup.setOnKeyListener(this.f13824o);
        } else {
            viewGroup.setOnKeyListener(null);
        }
    }

    /* renamed from: x */
    public void m13933x() {
        if (mo13926q()) {
            m13913B();
        } else {
            if (m13927r()) {
                return;
            }
            this.f13819j = true;
            m13928s(this.f13812c);
            this.f13812c.requestFocus();
        }
    }

    /* renamed from: o */
    public void m13924o() {
    }
}
