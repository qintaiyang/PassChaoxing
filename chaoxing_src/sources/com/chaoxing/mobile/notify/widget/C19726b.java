package com.chaoxing.mobile.notify.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.C8115p;
import com.chaoxing.library.app.InterfaceC8103d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.messagecenter.MessageProfile;
import com.chaoxing.mobile.push.C20722n;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.notify.widget.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C19726b {

    /* renamed from: f */
    public static final int f72470f = 600;

    /* renamed from: g */
    public static final int f72471g = 2000;

    /* renamed from: h */
    public static final int f72472h = 20;

    /* renamed from: i */
    public static C19726b f72473i;

    /* renamed from: a */
    public Context f72474a;

    /* renamed from: c */
    public WindowManager f72476c;

    /* renamed from: d */
    public NoticeFloatingWindowView f72477d;

    /* renamed from: b */
    public Handler f72475b = new a();

    /* renamed from: e */
    public InterfaceC8103d f72478e = new b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.b$a */
    public class a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            super.handleMessage(msg);
            if (msg.what == 20) {
                C19726b.this.m77694d();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.widget.b$b */
    public class b extends C8115p {
        public b() {
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: a */
        public void mo4564a(Activity activity) {
            if (activity == null || C19726b.this.f72477d == null) {
                return;
            }
            C19726b.this.f72477d.m77539d();
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: b */
        public void mo4565b(Activity activity) {
            if (activity == null || C19726b.this.f72477d == null) {
                return;
            }
            C19726b.this.f72477d.m77536a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.widget.b$c */
    public class c extends AnimatorListenerAdapter {
        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            super.onAnimationCancel(animation);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            super.onAnimationEnd(animation);
            C19726b.this.m77696g();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animation) {
            super.onAnimationPause(animation);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            super.onAnimationRepeat(animation);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animation) {
            super.onAnimationResume(animation);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            super.onAnimationStart(animation);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.b$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C19726b.this.m77696g();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.b$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ MessageProfile f72482a;

        public e(final MessageProfile val$tipMsg) {
            this.f72482a = val$tipMsg;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Intent intentM81951r = C20722n.m81951r(C19726b.this.f72474a, this.f72482a);
            if (intentM81951r != null) {
                C19726b.this.f72474a.startActivity(intentM81951r);
            }
            C19726b.this.m77696g();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: f */
    public static C19726b m77693f(Context mContext) {
        if (f72473i == null) {
            f72473i = new C19726b(mContext.getApplicationContext());
        }
        return f72473i;
    }

    /* renamed from: d */
    public final void m77694d() {
        NoticeFloatingWindowView noticeFloatingWindowView = this.f72477d;
        if (noticeFloatingWindowView == null || noticeFloatingWindowView.getParent() == null) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f72477d, "translationY", 0.0f, -700.0f);
        objectAnimatorOfFloat.setDuration(600L);
        objectAnimatorOfFloat.start();
        objectAnimatorOfFloat.addListener(new c());
    }

    /* renamed from: g */
    public void m77696g() {
        NoticeFloatingWindowView noticeFloatingWindowView = this.f72477d;
        if (noticeFloatingWindowView != null) {
            this.f72476c.removeView(noticeFloatingWindowView);
            this.f72477d = null;
            C22775j0.m91371j(this.f72474a, "floatingWindowViewNoticeId_" + AccountManager.m97946E().m97969F().getPuid(), "");
        }
    }

    /* renamed from: h */
    public final void m77697h() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f72477d, "translationY", -700.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(600L);
        objectAnimatorOfFloat.start();
    }

    public C19726b(Context context) {
        this.f72474a = context;
        C8104e.m30969l().m30971d(this.f72478e);
    }

    /* renamed from: e */
    public void m77695e(MessageProfile tipMsg) {
        m77696g();
        NoticeFloatingWindowView noticeFloatingWindowView = new NoticeFloatingWindowView(this.f72474a);
        this.f72477d = noticeFloatingWindowView;
        noticeFloatingWindowView.m77538c(tipMsg.getWt(), tipMsg.getWst());
        this.f72477d.setIcon(tipMsg.getWlogo());
        if (!TextUtils.isEmpty(tipMsg.getSid())) {
            C22775j0.m91371j(this.f72474a, "floatingWindowViewNoticeId_" + AccountManager.m97946E().m97969F().getPuid(), tipMsg.getSid());
        }
        this.f72477d.findViewById(C8207R.id.header_toast_bigimg).setOnClickListener(new d());
        this.f72477d.setOnClickListener(new e(tipMsg));
        this.f72476c = (WindowManager) this.f72474a.getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.type = 2038;
        if (Build.VERSION.SDK_INT < 26) {
            layoutParams.type = 2002;
        }
        layoutParams.flags = 40;
        layoutParams.gravity = 48;
        layoutParams.format = -3;
        layoutParams.alpha = 1.0f;
        layoutParams.width = -1;
        layoutParams.height = (int) C6514d.m23592a(this.f72474a, 90.0f);
        this.f72476c.addView(this.f72477d, layoutParams);
    }

    /* renamed from: i */
    public void m77698i(MessageProfile tipMsg) {
        m77695e(tipMsg);
        m77697h();
    }
}
