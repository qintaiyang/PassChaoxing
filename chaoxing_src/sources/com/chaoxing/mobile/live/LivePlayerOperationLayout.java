package com.chaoxing.mobile.live;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import master.flame.danmaku.p765ui.widget.DanmakuView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LivePlayerOperationLayout extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public RelativeLayout f58899a;

    /* renamed from: b */
    public ImageButton f58900b;

    /* renamed from: c */
    public RoundedImageView f58901c;

    /* renamed from: d */
    public TextView f58902d;

    /* renamed from: e */
    public ImageButton f58903e;

    /* renamed from: f */
    public ImageButton f58904f;

    /* renamed from: g */
    public ImageButton f58905g;

    /* renamed from: h */
    public RelativeLayout f58906h;

    /* renamed from: i */
    public TextView f58907i;

    /* renamed from: j */
    public Button f58908j;

    /* renamed from: k */
    public Button f58909k;

    /* renamed from: l */
    public LiveChatView f58910l;

    /* renamed from: m */
    public TextView f58911m;

    /* renamed from: n */
    public TextView f58912n;

    /* renamed from: o */
    public LiveVideoControlView f58913o;

    /* renamed from: p */
    public C16679p1 f58914p;

    /* renamed from: q */
    public InterfaceC16686q3 f58915q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LivePlayerOperationLayout$a */
    public class C16511a extends C16691r3 {
        public C16511a() {
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: A */
        public void mo63929A(float percent) {
            super.mo63929A(percent);
            LivePlayerOperationLayout.this.m64022p(percent);
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: B */
        public void mo63930B(float percent) {
            super.mo63930B(percent);
            LivePlayerOperationLayout.this.m64014h(percent);
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: E */
        public void mo63933E() {
            super.mo63933E();
            LivePlayerOperationLayout.this.m64017k();
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: y */
        public void mo63939y() {
            super.mo63939y();
            LivePlayerOperationLayout.this.m64016j();
        }

        @Override // com.chaoxing.mobile.live.C16691r3, com.chaoxing.mobile.live.InterfaceC16686q3
        /* renamed from: z */
        public void mo63940z() {
            super.mo63940z();
            LivePlayerOperationLayout.this.m64021o();
        }
    }

    public LivePlayerOperationLayout(Context context) {
        super(context);
        m64025s();
    }

    /* renamed from: A */
    public LivePlayerOperationLayout m64006A(int visibility) {
        this.f58912n.setVisibility(visibility);
        return this;
    }

    /* renamed from: B */
    public LivePlayerOperationLayout m64007B(CharSequence count) {
        this.f58911m.setText(count);
        return this;
    }

    /* renamed from: C */
    public LivePlayerOperationLayout m64008C(int visibility) {
        this.f58911m.setVisibility(visibility);
        return this;
    }

    /* renamed from: D */
    public LivePlayerOperationLayout m64009D(int visibility) {
        this.f58908j.setVisibility(visibility);
        return this;
    }

    /* renamed from: E */
    public LivePlayerOperationLayout m64010E(int visibility) {
        this.f58899a.setVisibility(visibility);
        return this;
    }

    /* renamed from: F */
    public LivePlayerOperationLayout m64011F(int visibility) {
        this.f58909k.setVisibility(visibility);
        return this;
    }

    /* renamed from: f */
    public LiveChatView m64012f() {
        return this.f58910l;
    }

    /* renamed from: g */
    public final void m64013g() {
        InterfaceC16686q3 interfaceC16686q3 = this.f58915q;
        if (interfaceC16686q3 != null) {
            interfaceC16686q3.onBack();
        }
    }

    public C16679p1 getDanmakuProxy() {
        return this.f58914p;
    }

    public CharSequence getRewardCount() {
        return this.f58911m.getText();
    }

    /* renamed from: h */
    public final void m64014h(float percent) {
        InterfaceC16686q3 interfaceC16686q3 = this.f58915q;
        if (interfaceC16686q3 != null) {
            interfaceC16686q3.mo63930B(percent);
        }
    }

    /* renamed from: i */
    public final void m64015i() {
        InterfaceC16686q3 interfaceC16686q3 = this.f58915q;
        if (interfaceC16686q3 != null) {
            interfaceC16686q3.mo63934F();
        }
    }

    /* renamed from: j */
    public final void m64016j() {
        InterfaceC16686q3 interfaceC16686q3 = this.f58915q;
        if (interfaceC16686q3 != null) {
            interfaceC16686q3.mo63939y();
        }
    }

    /* renamed from: k */
    public final void m64017k() {
        InterfaceC16686q3 interfaceC16686q3 = this.f58915q;
        if (interfaceC16686q3 != null) {
            interfaceC16686q3.mo63933E();
        }
    }

    /* renamed from: l */
    public final void m64018l() {
        InterfaceC16686q3 interfaceC16686q3 = this.f58915q;
        if (interfaceC16686q3 != null) {
            interfaceC16686q3.mo63935G();
        }
    }

    /* renamed from: m */
    public final void m64019m() {
        InterfaceC16686q3 interfaceC16686q3 = this.f58915q;
        if (interfaceC16686q3 != null) {
            interfaceC16686q3.mo63932D();
        }
    }

    /* renamed from: n */
    public final void m64020n() {
        InterfaceC16686q3 interfaceC16686q3 = this.f58915q;
        if (interfaceC16686q3 != null) {
            interfaceC16686q3.mo63931C();
        }
    }

    /* renamed from: o */
    public final void m64021o() {
        InterfaceC16686q3 interfaceC16686q3 = this.f58915q;
        if (interfaceC16686q3 != null) {
            interfaceC16686q3.mo63940z();
        }
    }

    /* renamed from: p */
    public final void m64022p(float percent) {
        InterfaceC16686q3 interfaceC16686q3 = this.f58915q;
        if (interfaceC16686q3 != null) {
            interfaceC16686q3.mo63929A(percent);
        }
    }

    /* renamed from: q */
    public final void m64023q() {
        InterfaceC16686q3 interfaceC16686q3 = this.f58915q;
        if (interfaceC16686q3 != null) {
            interfaceC16686q3.mo63937c();
        }
    }

    /* renamed from: r */
    public final void m64024r() {
        InterfaceC16686q3 interfaceC16686q3 = this.f58915q;
        if (interfaceC16686q3 != null) {
            interfaceC16686q3.mo63938w();
        }
    }

    public void setOnLiveOperationListener(InterfaceC16686q3 onLiveOperationListener) {
        this.f58915q = onLiveOperationListener;
    }

    /* renamed from: t */
    public final void m64026t() {
        this.f58900b.setOnClickListener(this);
        this.f58903e.setOnClickListener(this);
        this.f58904f.setOnClickListener(this);
        this.f58905g.setOnClickListener(this);
        this.f58907i.setOnClickListener(this);
        this.f58908j.setOnClickListener(this);
        this.f58909k.setOnClickListener(this);
        this.f58913o.setOnLiveOperationListener(new C16511a());
    }

    /* renamed from: w */
    public LivePlayerOperationLayout m64029w(int visibility) {
        this.f58906h.setVisibility(visibility);
        return this;
    }

    /* renamed from: x */
    public LivePlayerOperationLayout m64030x(int visibility) {
        this.f58904f.setVisibility(visibility);
        return this;
    }

    /* renamed from: y */
    public LivePlayerOperationLayout m64031y(int visibility) {
        this.f58910l.setVisibility(visibility);
        return this;
    }

    /* renamed from: z */
    public LivePlayerOperationLayout m64032z(CharSequence count) {
        this.f58912n.setText(count);
        return this;
    }

    public LivePlayerOperationLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        m64025s();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.ibtn_left) {
            m64013g();
        } else if (id2 == C8207R.id.btnRotateSurface) {
            m64019m();
        } else if (id2 == C8207R.id.ibtn_forward) {
            m64015i();
        } else if (id2 == C8207R.id.ibtn_right) {
            m64018l();
        } else if (id2 == C8207R.id.ibtn_zoom) {
            m64024r();
        } else if (id2 == C8207R.id.screen_shot) {
            m64020n();
        } else if (id2 == C8207R.id.write_note) {
            m64023q();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: s */
    public final void m64025s() {
        m64027u();
        m64026t();
    }

    /* renamed from: u */
    public final void m64027u() {
        View.inflate(getContext(), C8207R.layout.view_player_operation, this);
        this.f58899a = (RelativeLayout) findViewById(C8207R.id.top_bar);
        this.f58900b = (ImageButton) findViewById(C8207R.id.ibtn_left);
        this.f58901c = (RoundedImageView) findViewById(C8207R.id.iv_anchor);
        this.f58902d = (TextView) findViewById(C8207R.id.tv_anchor);
        this.f58903e = (ImageButton) findViewById(C8207R.id.btnRotateSurface);
        this.f58904f = (ImageButton) findViewById(C8207R.id.ibtn_forward);
        this.f58905g = (ImageButton) findViewById(C8207R.id.ibtn_right);
        this.f58906h = (RelativeLayout) findViewById(C8207R.id.bottom_bar);
        this.f58907i = (TextView) findViewById(C8207R.id.ibtn_zoom);
        this.f58908j = (Button) findViewById(C8207R.id.screen_shot);
        this.f58909k = (Button) findViewById(C8207R.id.write_note);
        this.f58910l = (LiveChatView) findViewById(C8207R.id.live_chat_view);
        this.f58911m = (TextView) findViewById(C8207R.id.reward_count);
        this.f58912n = (TextView) findViewById(C8207R.id.praise_count);
        this.f58913o = (LiveVideoControlView) findViewById(C8207R.id.control_view);
        this.f58914p = C16679p1.m64731k((DanmakuView) findViewById(C8207R.id.danmaku_view));
    }

    /* renamed from: v */
    public LivePlayerOperationLayout m64028v(String avatar, View.OnClickListener l12, CharSequence name, View.OnClickListener l22) {
        C26119y.m106942q(getContext(), avatar, this.f58901c, C25727R.drawable.icon_user_head_portrait);
        this.f58901c.setOnClickListener(l12);
        this.f58902d.setText(name);
        this.f58902d.setOnClickListener(l22);
        return this;
    }

    public LivePlayerOperationLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m64025s();
    }
}
