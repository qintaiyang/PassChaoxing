package com.chaoxing.aivoiceui.p176ui.share;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.event.AiCheckEvent;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import org.greenrobot.eventbus.EventBus;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class SharePanel extends FrameLayout implements View.OnClickListener {

    /* renamed from: a */
    public View f17068a;

    /* renamed from: b */
    public View f17069b;

    /* renamed from: c */
    public View f17070c;

    /* renamed from: d */
    public View f17071d;

    /* renamed from: e */
    public View f17072e;

    /* renamed from: f */
    public View f17073f;

    /* renamed from: g */
    public TextView f17074g;

    /* renamed from: h */
    public InterfaceC5611b f17075h;

    /* renamed from: i */
    public final AnimatorListenerAdapter f17076i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.share.SharePanel$a */
    public class C5610a extends AnimatorListenerAdapter {
        public C5610a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            SharePanel.this.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.share.SharePanel$b */
    public interface InterfaceC5611b {
        /* renamed from: a */
        void mo18811a(View view);
    }

    public SharePanel(Context context) {
        this(context, null);
    }

    /* renamed from: e */
    public void m18809e() {
        setVisibility(4);
        post(new Runnable() { // from class: t8.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f22836a.setVisibility(8);
            }
        });
    }

    public SharePanel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: f */
    public final void m18810f(View view) {
        InterfaceC5611b interfaceC5611b = this.f17075h;
        if (interfaceC5611b != null) {
            interfaceC5611b.mo18811a(view);
        }
    }

    public void setCallback(InterfaceC5611b interfaceC5611b) {
        this.f17075h = interfaceC5611b;
    }

    public SharePanel(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f17076i = new C5610a();
        m18808d();
    }

    /* renamed from: b */
    public void m18806b() {
        if (getVisibility() == 0) {
            setTranslationY(0.0f);
            animate().cancel();
            animate().setListener(this.f17076i);
            animate().translationY(getMeasuredHeight()).setDuration(200L).start();
            return;
        }
        setVisibility(8);
    }

    /* renamed from: c */
    public void m18807c() {
        setTranslationY(getPanelHeight());
        animate().cancel();
        animate().setListener(null);
        animate().translationY(0.0f).setDuration(200L).start();
        setVisibility(0);
    }

    /* renamed from: d */
    public final void m18808d() {
        View viewInflate = View.inflate(getContext(), C5421R.layout.cxai_panel_share, this);
        this.f17068a = viewInflate.findViewById(C5421R.id.view_share_tag);
        this.f17069b = viewInflate.findViewById(C5421R.id.ll_share_study);
        this.f17070c = viewInflate.findViewById(C5421R.id.ll_share_wechat);
        this.f17071d = viewInflate.findViewById(C5421R.id.ll_share_qq);
        this.f17072e = viewInflate.findViewById(C5421R.id.ll_share_image);
        this.f17073f = viewInflate.findViewById(C5421R.id.ll_share_more);
        this.f17074g = (TextView) viewInflate.findViewById(C5421R.id.tv_cancel);
        this.f17069b.setOnClickListener(this);
        this.f17070c.setOnClickListener(this);
        this.f17071d.setOnClickListener(this);
        this.f17072e.setOnClickListener(this);
        this.f17073f.setOnClickListener(this);
        this.f17074g.setOnClickListener(this);
    }

    public int getPanelHeight() {
        int measuredHeight = getMeasuredHeight();
        if (measuredHeight == 0) {
            measure(-1, -1);
            return getMeasuredHeight();
        }
        return measuredHeight;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f17074g) {
            EventBus.getDefault().post(AiCheckEvent.m16998a());
        } else {
            m18810f(view);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
