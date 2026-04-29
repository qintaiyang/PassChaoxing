package com.chaoxing.pickerview.view;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p564f3.C32954a;
import p691jq.InterfaceC35180b;
import p750lq.C37549a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.pickerview.view.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23497a {

    /* renamed from: b */
    public Context f87178b;

    /* renamed from: c */
    public ViewGroup f87179c;

    /* renamed from: d */
    public ViewGroup f87180d;

    /* renamed from: e */
    public ViewGroup f87181e;

    /* renamed from: f */
    public ViewGroup f87182f;

    /* renamed from: l */
    public InterfaceC35180b f87188l;

    /* renamed from: m */
    public boolean f87189m;

    /* renamed from: n */
    public Animation f87190n;

    /* renamed from: o */
    public Animation f87191o;

    /* renamed from: p */
    public boolean f87192p;

    /* renamed from: r */
    public Dialog f87194r;

    /* renamed from: s */
    public boolean f87195s;

    /* renamed from: t */
    public View f87196t;

    /* renamed from: a */
    public final FrameLayout.LayoutParams f87177a = new FrameLayout.LayoutParams(-1, -2, 80);

    /* renamed from: g */
    public int f87183g = C32954a.f126981o0;

    /* renamed from: h */
    public int f87184h = -4007179;

    /* renamed from: i */
    public int f87185i = C32954a.f126982p0;

    /* renamed from: j */
    public int f87186j = -16777216;

    /* renamed from: k */
    public int f87187k = -1;

    /* renamed from: q */
    public int f87193q = 80;

    /* renamed from: u */
    public View.OnKeyListener f87197u = new c();

    /* renamed from: v */
    public final View.OnTouchListener f87198v = new d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.pickerview.view.a$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C23497a.this.m94428d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.pickerview.view.a$b */
    public class b implements Animation.AnimationListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.pickerview.view.a$b$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C23497a.this.m94430f();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            C23497a.this.f87180d.post(new a());
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.pickerview.view.a$c */
    public class c implements View.OnKeyListener {
        @Override // android.view.View.OnKeyListener
        public boolean onKey(View v11, int keyCode, KeyEvent event) {
            if (keyCode != 4 || event.getAction() != 0 || !C23497a.this.m94437n()) {
                return false;
            }
            C23497a.this.m94428d();
            return true;
        }

        public c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.pickerview.view.a$d */
    public class d implements View.OnTouchListener {
        public d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            if (event.getAction() == 0) {
                C23497a.this.m94428d();
                return false;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.pickerview.view.a$e */
    public class e implements DialogInterface.OnDismissListener {
        public e() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            if (C23497a.this.f87188l != null) {
                C23497a.this.f87188l.mo68083a(C23497a.this);
            }
        }
    }

    /* renamed from: m */
    public boolean mo94272m() {
        return false;
    }

    /* renamed from: c */
    public void m94427c() {
        if (this.f87182f != null) {
            Dialog dialog = new Dialog(this.f87178b, C25727R.style.custom_dialog2);
            this.f87194r = dialog;
            dialog.setCancelable(this.f87195s);
            this.f87194r.setContentView(this.f87182f);
            this.f87194r.getWindow().setWindowAnimations(C25727R.style.pickerview_dialogAnim);
            this.f87194r.setOnDismissListener(new e());
        }
    }

    /* renamed from: e */
    public void m94429e() {
        Dialog dialog = this.f87194r;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    /* renamed from: f */
    public void m94430f() {
        this.f87180d.removeView(this.f87181e);
        this.f87192p = false;
        this.f87189m = false;
        InterfaceC35180b interfaceC35180b = this.f87188l;
        if (interfaceC35180b != null) {
            interfaceC35180b.mo68083a(this);
        }
    }

    /* renamed from: g */
    public View m94431g(int id2) {
        return this.f87179c.findViewById(id2);
    }

    /* renamed from: h */
    public Animation m94432h() {
        return AnimationUtils.loadAnimation(this.f87178b, C37549a.m154377a(this.f87193q, true));
    }

    /* renamed from: i */
    public Animation m94433i() {
        return AnimationUtils.loadAnimation(this.f87178b, C37549a.m154377a(this.f87193q, false));
    }

    /* renamed from: l */
    public void m94436l() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f87178b);
        if (mo94272m()) {
            ViewGroup viewGroup = (ViewGroup) layoutInflaterFrom.inflate(C25727R.layout.cx_layout_basepickerview, (ViewGroup) null, false);
            this.f87182f = viewGroup;
            viewGroup.setBackgroundColor(0);
            ViewGroup viewGroup2 = (ViewGroup) this.f87182f.findViewById(C25727R.id.content_container);
            this.f87179c = viewGroup2;
            FrameLayout.LayoutParams layoutParams = this.f87177a;
            layoutParams.leftMargin = 30;
            layoutParams.rightMargin = 30;
            viewGroup2.setLayoutParams(layoutParams);
            m94427c();
            this.f87182f.setOnClickListener(new a());
        } else {
            ViewGroup viewGroup3 = (ViewGroup) ((Activity) this.f87178b).getWindow().getDecorView().findViewById(R.id.content);
            this.f87180d = viewGroup3;
            ViewGroup viewGroup4 = (ViewGroup) layoutInflaterFrom.inflate(C25727R.layout.cx_layout_basepickerview, viewGroup3, false);
            this.f87181e = viewGroup4;
            viewGroup4.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            ViewGroup viewGroup5 = (ViewGroup) this.f87181e.findViewById(C25727R.id.content_container);
            this.f87179c = viewGroup5;
            viewGroup5.setLayoutParams(this.f87177a);
        }
        m94440q(true);
    }

    /* renamed from: o */
    public final void m94438o(View view) {
        this.f87180d.addView(view);
        this.f87179c.startAnimation(this.f87191o);
    }

    /* renamed from: p */
    public void m94439p(boolean cancelable) {
        this.f87195s = cancelable;
    }

    /* renamed from: r */
    public C23497a m94441r(InterfaceC35180b onDismissListener) {
        this.f87188l = onDismissListener;
        return this;
    }

    /* renamed from: s */
    public C23497a m94442s(boolean isCancelable) {
        ViewGroup viewGroup = this.f87181e;
        if (viewGroup != null) {
            View viewFindViewById = viewGroup.findViewById(C25727R.id.outmost_container);
            if (isCancelable) {
                viewFindViewById.setOnTouchListener(this.f87198v);
                return this;
            }
            viewFindViewById.setOnTouchListener(null);
        }
        return this;
    }

    /* renamed from: u */
    public void m94444u(View v11) {
        this.f87196t = v11;
        m94443t();
    }

    /* renamed from: v */
    public void m94445v() {
        Dialog dialog = this.f87194r;
        if (dialog != null) {
            dialog.show();
        }
    }

    public C23497a(Context context) {
        this.f87178b = context;
    }

    /* renamed from: d */
    public void m94428d() {
        if (mo94272m()) {
            m94429e();
        } else {
            if (this.f87189m) {
                return;
            }
            this.f87189m = true;
            this.f87190n.setAnimationListener(new b());
            this.f87179c.startAnimation(this.f87190n);
        }
    }

    /* renamed from: j */
    public void m94434j() {
        this.f87191o = m94432h();
        this.f87190n = m94433i();
    }

    /* renamed from: n */
    public boolean m94437n() {
        if (mo94272m()) {
            return false;
        }
        if (this.f87181e.getParent() == null && !this.f87192p) {
            return false;
        }
        return true;
    }

    /* renamed from: q */
    public C23497a m94440q(boolean isCancelable) {
        ViewGroup viewGroup;
        if (mo94272m()) {
            viewGroup = this.f87182f;
        } else {
            viewGroup = this.f87181e;
        }
        viewGroup.setFocusable(isCancelable);
        viewGroup.setFocusableInTouchMode(isCancelable);
        if (isCancelable) {
            viewGroup.setOnKeyListener(this.f87197u);
            return this;
        }
        viewGroup.setOnKeyListener(null);
        return this;
    }

    /* renamed from: t */
    public void m94443t() {
        if (mo94272m()) {
            m94445v();
        } else {
            if (m94437n()) {
                return;
            }
            this.f87192p = true;
            m94438o(this.f87181e);
            this.f87181e.requestFocus();
        }
    }

    /* renamed from: k */
    public void m94435k() {
    }
}
