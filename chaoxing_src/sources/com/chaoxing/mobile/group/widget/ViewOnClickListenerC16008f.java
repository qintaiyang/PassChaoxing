package com.chaoxing.mobile.group.widget;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.PopupWindow;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.group.widget.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ViewOnClickListenerC16008f implements View.OnClickListener {

    /* renamed from: a */
    public Context f57129a;

    /* renamed from: b */
    public b f57130b;

    /* renamed from: c */
    public PopupWindow f57131c;

    /* renamed from: d */
    public View f57132d;

    /* renamed from: e */
    public Animation f57133e;

    /* renamed from: f */
    public Animation f57134f;

    /* renamed from: g */
    public boolean f57135g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.f$a */
    public class a extends AnimationAnimationListenerC23400a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.widget.f$a$a, reason: collision with other inner class name */
        public class RunnableC42105a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public RunnableC42105a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ViewOnClickListenerC16008f.this.f57131c.dismiss();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a() {
        }

        @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation arg0) {
            ViewOnClickListenerC16008f.this.f57132d.post(new RunnableC42105a());
            ViewOnClickListenerC16008f.this.f57135g = false;
        }

        @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            ViewOnClickListenerC16008f.this.f57135g = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.f$b */
    public interface b {
        /* renamed from: a */
        void m61940a();

        /* renamed from: b */
        void m61941b();

        /* renamed from: c */
        void m61942c();
    }

    /* renamed from: a */
    public void m61936a() {
        PopupWindow popupWindow = this.f57131c;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.f57131c.dismiss();
    }

    /* renamed from: e */
    public PopupWindow m61937e() {
        this.f57131c = new PopupWindow(this.f57129a);
        View viewInflate = LayoutInflater.from(this.f57129a).inflate(C8207R.layout.choosemenuview, (ViewGroup) null);
        this.f57132d = viewInflate.findViewById(C8207R.id.menuBtns);
        this.f57131c.setWidth(-1);
        this.f57131c.setHeight(-2);
        this.f57131c.setBackgroundDrawable(new ColorDrawable(this.f57129a.getResources().getColor(C8207R.color.trans_50)));
        this.f57131c.setFocusable(true);
        this.f57131c.setOutsideTouchable(true);
        this.f57131c.setContentView(viewInflate);
        Button button = (Button) viewInflate.findViewById(C8207R.id.choose_camera);
        Button button2 = (Button) viewInflate.findViewById(C8207R.id.choose_pick);
        Button button3 = (Button) viewInflate.findViewById(C8207R.id.choose_canncel);
        button.setOnClickListener(this);
        button2.setOnClickListener(this);
        button3.setOnClickListener(this);
        this.f57132d.setOnClickListener(this);
        viewInflate.findViewById(C8207R.id.rlMain).setOnClickListener(this);
        return this.f57131c;
    }

    /* renamed from: f */
    public void m61938f(b listener) {
        this.f57130b = listener;
    }

    /* renamed from: g */
    public void m61939g(View parentView, boolean show) {
        if (!show || this.f57131c.isShowing()) {
            if (show || !this.f57131c.isShowing() || this.f57135g) {
                return;
            }
            this.f57134f.setAnimationListener(new a());
            this.f57132d.startAnimation(this.f57134f);
            return;
        }
        if (parentView == null || this.f57132d == null) {
            return;
        }
        this.f57131c.showAtLocation(parentView, 80, 0, 0);
        C6778g.m24682d().m24684b(this.f57131c);
        this.f57132d.startAnimation(this.f57133e);
    }

    public ViewOnClickListenerC16008f(Context context) {
        this.f57129a = context;
        this.f57133e = AnimationUtils.loadAnimation(context, C8207R.anim.slide_in_bottom);
        this.f57134f = AnimationUtils.loadAnimation(context, C8207R.anim.slide_out_bottom);
        m61937e();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.choose_camera) {
            b bVar = this.f57130b;
            if (bVar != null) {
                bVar.m61942c();
            }
        } else if (v11.getId() == C8207R.id.choose_pick) {
            b bVar2 = this.f57130b;
            if (bVar2 != null) {
                bVar2.m61941b();
            }
        } else if (v11.getId() == C8207R.id.choose_canncel || v11.getId() == C8207R.id.rlMain) {
            m61939g(null, false);
            b bVar3 = this.f57130b;
            if (bVar3 != null) {
                bVar3.m61940a();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
