package com.chaoxing.aivoiceui.p209ui.share;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.event.AiCheckEvent;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import org.greenrobot.eventbus.EventBus;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class SharePanel extends FrameLayout implements View.OnClickListener {

    /* renamed from: a */
    public View f18795a;

    /* renamed from: b */
    public View f18796b;

    /* renamed from: c */
    public View f18797c;

    /* renamed from: d */
    public View f18798d;

    /* renamed from: e */
    public View f18799e;

    /* renamed from: f */
    public View f18800f;

    /* renamed from: g */
    public TextView f18801g;

    /* renamed from: h */
    public InterfaceC6137b f18802h;

    /* renamed from: i */
    public final AnimatorListenerAdapter f18803i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.share.SharePanel$a */
    public class C6136a extends AnimatorListenerAdapter {
        public C6136a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            SharePanel.this.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.share.SharePanel$b */
    public interface InterfaceC6137b {
        /* renamed from: a */
        void mo22050a(View view);
    }

    public SharePanel(Context context) {
        this(context, null);
    }

    /* renamed from: e */
    public void m22048e() {
        setVisibility(4);
        post(new Runnable() { // from class: t8.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f146551a.setVisibility(8);
            }
        });
    }

    public SharePanel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: f */
    public final void m22049f(View view) {
        InterfaceC6137b interfaceC6137b = this.f18802h;
        if (interfaceC6137b != null) {
            interfaceC6137b.mo22050a(view);
        }
    }

    public void setCallback(InterfaceC6137b interfaceC6137b) {
        this.f18802h = interfaceC6137b;
    }

    public SharePanel(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f18803i = new C6136a();
        m22047d();
    }

    /* renamed from: b */
    public void m22045b() {
        if (getVisibility() == 0) {
            setTranslationY(0.0f);
            animate().cancel();
            animate().setListener(this.f18803i);
            animate().translationY(getMeasuredHeight()).setDuration(200L).start();
            return;
        }
        setVisibility(8);
    }

    /* renamed from: c */
    public void m22046c() {
        setTranslationY(getPanelHeight());
        animate().cancel();
        animate().setListener(null);
        animate().translationY(0.0f).setDuration(200L).start();
        setVisibility(0);
    }

    /* renamed from: d */
    public final void m22047d() {
        View viewInflate = View.inflate(getContext(), C5947R.layout.cxai_panel_share, this);
        this.f18795a = viewInflate.findViewById(C5947R.id.view_share_tag);
        this.f18796b = viewInflate.findViewById(C5947R.id.ll_share_study);
        this.f18797c = viewInflate.findViewById(C5947R.id.ll_share_wechat);
        this.f18798d = viewInflate.findViewById(C5947R.id.ll_share_qq);
        this.f18799e = viewInflate.findViewById(C5947R.id.ll_share_image);
        this.f18800f = viewInflate.findViewById(C5947R.id.ll_share_more);
        this.f18801g = (TextView) viewInflate.findViewById(C5947R.id.tv_cancel);
        this.f18796b.setOnClickListener(this);
        this.f18797c.setOnClickListener(this);
        this.f18798d.setOnClickListener(this);
        this.f18799e.setOnClickListener(this);
        this.f18800f.setOnClickListener(this);
        this.f18801g.setOnClickListener(this);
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
        if (view == this.f18801g) {
            EventBus.getDefault().post(AiCheckEvent.m20257a());
        } else {
            m22049f(view);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
