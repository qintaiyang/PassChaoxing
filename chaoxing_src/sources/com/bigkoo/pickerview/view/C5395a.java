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
import com.bigkoo.pickerview.C5394R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p564f3.C32954a;
import p595g3.InterfaceC33225c;
import p613h3.C33534c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bigkoo.pickerview.view.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5395a {

    /* renamed from: a */
    public Context f15537a;

    /* renamed from: b */
    public ViewGroup f15538b;

    /* renamed from: c */
    public ViewGroup f15539c;

    /* renamed from: d */
    public ViewGroup f15540d;

    /* renamed from: e */
    public C32954a f15541e;

    /* renamed from: f */
    public InterfaceC33225c f15542f;

    /* renamed from: g */
    public boolean f15543g;

    /* renamed from: h */
    public Animation f15544h;

    /* renamed from: i */
    public Animation f15545i;

    /* renamed from: j */
    public boolean f15546j;

    /* renamed from: l */
    public Dialog f15548l;

    /* renamed from: m */
    public View f15549m;

    /* renamed from: k */
    public int f15547k = 80;

    /* renamed from: n */
    public boolean f15550n = true;

    /* renamed from: o */
    public View.OnKeyListener f15551o = new d();

    /* renamed from: p */
    public final View.OnTouchListener f15552p = new e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.bigkoo.pickerview.view.a$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C5395a.this.m17196f();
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
            C5395a.this.m17198h();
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
            C5395a c5395a = C5395a.this;
            c5395a.f15541e.f127001O.removeView(c5395a.f15539c);
            C5395a.this.f15546j = false;
            C5395a.this.f15543g = false;
            if (C5395a.this.f15542f != null) {
                C5395a.this.f15542f.m134911a(C5395a.this);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bigkoo.pickerview.view.a$d */
    public class d implements View.OnKeyListener {
        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i11, KeyEvent keyEvent) {
            if (i11 != 4 || keyEvent.getAction() != 0 || !C5395a.this.m17208r()) {
                return false;
            }
            C5395a.this.m17196f();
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
                C5395a.this.m17196f();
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
            if (C5395a.this.f15542f != null) {
                C5395a.this.f15542f.m134911a(C5395a.this);
            }
        }
    }

    /* renamed from: A */
    public void m17193A(boolean z11) {
        m17216z(null, z11);
    }

    /* renamed from: q */
    public boolean mo17207q() {
        return false;
    }

    /* renamed from: B */
    public final void m17194B() {
        Dialog dialog = this.f15548l;
        if (dialog != null) {
            dialog.show();
        }
    }

    /* renamed from: e */
    public void m17195e() {
        if (this.f15540d != null) {
            Dialog dialog = new Dialog(this.f15537a, C5394R.style.custom_dialog2);
            this.f15548l = dialog;
            dialog.setCancelable(this.f15541e.f127030i0);
            this.f15548l.setContentView(this.f15540d);
            Window window = this.f15548l.getWindow();
            if (window != null) {
                window.setWindowAnimations(C5394R.style.picker_view_scale_anim);
                window.setGravity(17);
            }
            this.f15548l.setOnDismissListener(new f());
        }
    }

    /* renamed from: g */
    public final void m17197g() {
        Dialog dialog = this.f15548l;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    /* renamed from: h */
    public void m17198h() {
        this.f15541e.f127001O.post(new c());
    }

    /* renamed from: i */
    public View m17199i(int i11) {
        return this.f15538b.findViewById(i11);
    }

    /* renamed from: j */
    public Dialog m17200j() {
        return this.f15548l;
    }

    /* renamed from: k */
    public ViewGroup m17201k() {
        return this.f15538b;
    }

    /* renamed from: l */
    public final Animation m17202l() {
        return AnimationUtils.loadAnimation(this.f15537a, C33534c.m135744a(this.f15547k, true));
    }

    /* renamed from: m */
    public final Animation m17203m() {
        return AnimationUtils.loadAnimation(this.f15537a, C33534c.m135744a(this.f15547k, false));
    }

    /* renamed from: p */
    public void m17206p() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 80);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f15537a);
        if (mo17207q()) {
            ViewGroup viewGroup = (ViewGroup) layoutInflaterFrom.inflate(C5394R.layout.layout_basepickerview, (ViewGroup) null, false);
            this.f15540d = viewGroup;
            viewGroup.setBackgroundColor(0);
            ViewGroup viewGroup2 = (ViewGroup) this.f15540d.findViewById(C5394R.id.content_container);
            this.f15538b = viewGroup2;
            layoutParams.leftMargin = 30;
            layoutParams.rightMargin = 30;
            viewGroup2.setLayoutParams(layoutParams);
            m17195e();
            this.f15540d.setOnClickListener(new a());
        } else {
            C32954a c32954a = this.f15541e;
            if (c32954a.f127001O == null) {
                c32954a.f127001O = (ViewGroup) ((Activity) this.f15537a).getWindow().getDecorView();
            }
            ViewGroup viewGroup3 = (ViewGroup) layoutInflaterFrom.inflate(C5394R.layout.layout_basepickerview, this.f15541e.f127001O, false);
            this.f15539c = viewGroup3;
            viewGroup3.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            int i11 = this.f15541e.f127024f0;
            if (i11 != -1) {
                this.f15539c.setBackgroundColor(i11);
            }
            ViewGroup viewGroup4 = (ViewGroup) this.f15539c.findViewById(C5394R.id.content_container);
            this.f15538b = viewGroup4;
            viewGroup4.setLayoutParams(layoutParams);
        }
        m17211u(true);
    }

    /* renamed from: s */
    public final void m17209s(View view) {
        this.f15541e.f127001O.addView(view);
        if (this.f15550n) {
            this.f15538b.startAnimation(this.f15545i);
        }
    }

    /* renamed from: t */
    public void m17210t() {
        Dialog dialog = this.f15548l;
        if (dialog != null) {
            dialog.setCancelable(this.f15541e.f127030i0);
        }
    }

    /* renamed from: v */
    public C5395a m17212v(InterfaceC33225c interfaceC33225c) {
        this.f15542f = interfaceC33225c;
        return this;
    }

    /* renamed from: w */
    public C5395a m17213w(boolean z11) {
        ViewGroup viewGroup = this.f15539c;
        if (viewGroup != null) {
            View viewFindViewById = viewGroup.findViewById(C5394R.id.outmost_container);
            if (z11) {
                viewFindViewById.setOnTouchListener(this.f15552p);
                return this;
            }
            viewFindViewById.setOnTouchListener(null);
        }
        return this;
    }

    /* renamed from: y */
    public void m17215y(View view) {
        this.f15549m = view;
        m17214x();
    }

    /* renamed from: z */
    public void m17216z(View view, boolean z11) {
        this.f15549m = view;
        this.f15550n = z11;
        m17214x();
    }

    public C5395a(Context context) {
        this.f15537a = context;
    }

    /* renamed from: f */
    public void m17196f() {
        if (mo17207q()) {
            m17197g();
            return;
        }
        if (this.f15543g) {
            return;
        }
        if (this.f15550n) {
            this.f15544h.setAnimationListener(new b());
            this.f15538b.startAnimation(this.f15544h);
        } else {
            m17198h();
        }
        this.f15543g = true;
    }

    /* renamed from: n */
    public void m17204n() {
        this.f15545i = m17202l();
        this.f15544h = m17203m();
    }

    /* renamed from: r */
    public boolean m17208r() {
        if (mo17207q()) {
            return false;
        }
        if (this.f15539c.getParent() == null && !this.f15546j) {
            return false;
        }
        return true;
    }

    /* renamed from: u */
    public void m17211u(boolean z11) {
        ViewGroup viewGroup;
        if (mo17207q()) {
            viewGroup = this.f15540d;
        } else {
            viewGroup = this.f15539c;
        }
        viewGroup.setFocusable(z11);
        viewGroup.setFocusableInTouchMode(z11);
        if (z11) {
            viewGroup.setOnKeyListener(this.f15551o);
        } else {
            viewGroup.setOnKeyListener(null);
        }
    }

    /* renamed from: x */
    public void m17214x() {
        if (mo17207q()) {
            m17194B();
        } else {
            if (m17208r()) {
                return;
            }
            this.f15546j = true;
            m17209s(this.f15539c);
            this.f15539c.requestFocus();
        }
    }

    /* renamed from: o */
    public void m17205o() {
    }
}
