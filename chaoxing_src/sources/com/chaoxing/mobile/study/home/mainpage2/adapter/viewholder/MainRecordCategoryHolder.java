package com.chaoxing.mobile.study.home.mainpage2.adapter.viewholder;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p1092xn.C41443n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainRecordCategoryHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

    /* renamed from: a */
    public View f82703a;

    /* renamed from: b */
    public View f82704b;

    /* renamed from: c */
    public TextView f82705c;

    /* renamed from: d */
    public TextView f82706d;

    /* renamed from: e */
    public TextView f82707e;

    /* renamed from: f */
    public View f82708f;

    /* renamed from: g */
    public TextView f82709g;

    /* renamed from: h */
    public View f82710h;

    /* renamed from: i */
    public View f82711i;

    /* renamed from: j */
    public ImageView f82712j;

    /* renamed from: k */
    public Animation f82713k;

    /* renamed from: l */
    public InterfaceC22424b f82714l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.adapter.viewholder.MainRecordCategoryHolder$a */
    public class AnimationAnimationListenerC22423a implements Animation.AnimationListener {
        public AnimationAnimationListenerC22423a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            if (MainRecordCategoryHolder.this.f82714l != null) {
                MainRecordCategoryHolder.this.f82714l.mo89486a();
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.adapter.viewholder.MainRecordCategoryHolder$b */
    public interface InterfaceC22424b {
        /* renamed from: a */
        void mo89486a();

        /* renamed from: b */
        void mo89487b(View view);
    }

    /* renamed from: n */
    private void m89494n() {
        this.f82705c.setText("");
        this.f82703a.setVisibility(8);
        this.f82708f.setVisibility(8);
        this.f82710h.setVisibility(8);
        this.f82711i.setVisibility(8);
        this.f82704b.setPadding(0, m89497m(18.0f), 0, m89497m(5.0f));
    }

    /* renamed from: k */
    public final void m89495k() {
        if (this.f82713k == null) {
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 359.0f, 1, 0.5f, 1, 0.5f);
            this.f82713k = rotateAnimation;
            rotateAnimation.setInterpolator(new LinearInterpolator());
            this.f82713k.setDuration(300L);
            this.f82713k.setRepeatCount(0);
            this.f82713k.setFillAfter(true);
            this.f82713k.setAnimationListener(new AnimationAnimationListenerC22423a());
        }
        if (!this.f82713k.hasEnded()) {
            this.f82713k.cancel();
        }
        this.f82712j.startAnimation(this.f82713k);
    }

    /* renamed from: p */
    public void m89499p(InterfaceC22424b onCategoryClickListener) {
        this.f82714l = onCategoryClickListener;
    }

    public MainRecordCategoryHolder(View itemView) {
        super(itemView);
        this.f82703a = itemView.findViewById(C8207R.id.view_divider);
        this.f82704b = itemView.findViewById(C8207R.id.fl_container);
        this.f82705c = (TextView) itemView.findViewById(C8207R.id.tv_left);
        this.f82707e = (TextView) itemView.findViewById(C8207R.id.tv_right);
        this.f82708f = itemView.findViewById(C8207R.id.ll_right);
        this.f82709g = (TextView) itemView.findViewById(C8207R.id.tv_right2);
        this.f82710h = itemView.findViewById(C8207R.id.ll_right2);
        this.f82711i = itemView.findViewById(C8207R.id.ll_right_refresh);
        this.f82712j = (ImageView) itemView.findViewById(C8207R.id.iv_refresh);
        TextView textView = (TextView) itemView.findViewById(C8207R.id.tv_refresh);
        this.f82706d = textView;
        textView.setText(C8207R.string.string_home_record_refresh);
        this.f82711i.setVisibility(8);
        this.f82708f.setOnClickListener(this);
        this.f82710h.setOnClickListener(this);
        this.f82711i.setOnClickListener(this);
    }

    /* renamed from: l */
    public final void m89496l(ResourceLog resourceLog) {
        int i11 = 8;
        if (C41443n.m167761o(resourceLog.getCataid())) {
            this.f82704b.setPadding(0, m89497m(8.0f), 0, m89497m(5.0f));
            this.f82705c.setText(C8207R.string.string_home_common_record);
            this.f82708f.setVisibility(8);
            return;
        }
        boolean z11 = true;
        if (C41443n.m167763q(resourceLog.getCataid())) {
            this.f82705c.setText(C8207R.string.string_home_recent_record);
            this.f82708f.setVisibility(8);
            if (resourceLog.getParams() != Boolean.TRUE) {
                z11 = false;
            }
            View view = this.f82703a;
            if (z11) {
                i11 = 0;
            }
            view.setVisibility(i11);
            return;
        }
        if (C41443n.m167764r(resourceLog.getCataid())) {
            this.f82705c.setText(C8207R.string.string_home_record_recommend);
            this.f82711i.setVisibility(0);
            this.f82703a.setVisibility(0);
        } else if (C41443n.m167762p(resourceLog.getCataid())) {
            this.f82705c.setText("小组");
            this.f82709g.setText("创建小组");
            this.f82710h.setVisibility(0);
            if ((resourceLog.getParams() instanceof Boolean) && !((Boolean) resourceLog.getParams()).booleanValue()) {
                z11 = false;
            }
            View view2 = this.f82703a;
            if (z11) {
                i11 = 0;
            }
            view2.setVisibility(i11);
        }
    }

    /* renamed from: m */
    public int m89497m(float dp2) {
        return (int) C6514d.m23592a(C8104e.m30969l().m30979m(), dp2);
    }

    /* renamed from: o */
    public void m89498o(ResourceLog resourceLog) {
        m89494n();
        if (resourceLog != null) {
            m89496l(resourceLog);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 != this.f82708f && v11 != this.f82710h) {
            if (v11 == this.f82711i) {
                m89495k();
            }
        } else {
            InterfaceC22424b interfaceC22424b = this.f82714l;
            if (interfaceC22424b != null) {
                interfaceC22424b.mo89487b(v11);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
