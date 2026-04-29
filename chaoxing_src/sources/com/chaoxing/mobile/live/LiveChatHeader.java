package com.chaoxing.mobile.live;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.ScaleAnimation;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LiveChatHeader extends LiveChatBaseHeader implements View.OnClickListener {

    /* renamed from: b */
    public TextView f58707b;

    /* renamed from: c */
    public TextView f58708c;

    /* renamed from: d */
    public C16682q f58709d;

    /* renamed from: e */
    public TextView f58710e;

    /* renamed from: f */
    public TextView f58711f;

    /* renamed from: g */
    public TextView f58712g;

    /* renamed from: h */
    public TextView f58713h;

    /* renamed from: i */
    public TextView f58714i;

    public LiveChatHeader(Context context) {
        super(context);
    }

    public LiveChatHeader(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    /* renamed from: b */
    public C16682q m63602b() {
        return this.f58709d;
    }

    /* renamed from: c */
    public LiveChatHeader m63603c(int resId) {
        this.f58707b.setBackgroundResource(resId);
        return this;
    }

    /* renamed from: d */
    public LiveChatHeader m63604d(boolean isForbidden) {
        this.f58707b.setEnabled(isForbidden);
        return this;
    }

    /* renamed from: e */
    public LiveChatHeader m63605e(int visibility) {
        this.f58707b.setVisibility(visibility);
        return this;
    }

    /* renamed from: f */
    public LiveChatHeader m63606f(int resId) {
        this.f58711f.setBackground(getResources().getDrawable(resId));
        return this;
    }

    /* renamed from: g */
    public LiveChatHeader m63607g(boolean isEnable) {
        this.f58711f.setEnabled(isEnable);
        return this;
    }

    /* renamed from: h */
    public LiveChatHeader m63608h(int visibility) {
        this.f58711f.setVisibility(visibility);
        return this;
    }

    /* renamed from: i */
    public LiveChatHeader m63609i(int resId) {
        this.f58712g.setBackground(getResources().getDrawable(resId));
        return this;
    }

    /* renamed from: j */
    public LiveChatHeader m63610j(boolean isEnable) {
        this.f58712g.setEnabled(isEnable);
        return this;
    }

    /* renamed from: k */
    public LiveChatHeader m63611k(int visibility) {
        this.f58712g.setVisibility(visibility);
        return this;
    }

    /* renamed from: l */
    public LiveChatHeader m63612l(int visibility) {
        this.f58710e.setVisibility(visibility);
        return this;
    }

    /* renamed from: m */
    public LiveChatHeader m63613m(int visibility) {
        this.f58713h.setVisibility(visibility);
        return this;
    }

    /* renamed from: n */
    public LiveChatHeader m63614n(int visibility) {
        this.f58708c.setVisibility(visibility);
        return this;
    }

    /* renamed from: o */
    public LiveChatHeader m63615o(boolean isEnabled) {
        this.f58714i.setEnabled(isEnabled);
        return this;
    }

    /* renamed from: p */
    public LiveChatHeader m63616p(int visibility) {
        this.f58714i.setVisibility(visibility);
        return this;
    }

    /* renamed from: q */
    public void m63617q() {
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.1f, 1.0f, 1.1f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(300L);
        this.f58713h.startAnimation(scaleAnimation);
    }

    public LiveChatHeader(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override // com.chaoxing.mobile.live.LiveChatBaseHeader
    /* renamed from: a */
    public void mo63576a() {
        super.mo63576a();
        View.inflate(getContext(), C8207R.layout.live_chat_header, this);
        this.f58707b = (TextView) findViewById(C8207R.id.btn_chat_forbidden);
        this.f58708c = (TextView) findViewById(C8207R.id.btn_live_reward);
        this.f58709d = new C16682q(getContext(), (LiveChatFooterEditText) findViewById(C8207R.id.live_chat_message));
        this.f58710e = (TextView) findViewById(C8207R.id.btn_note);
        this.f58711f = (TextView) findViewById(C8207R.id.btn_emoji);
        this.f58712g = (TextView) findViewById(C8207R.id.btn_keyboard);
        this.f58713h = (TextView) findViewById(C8207R.id.btn_praise);
        this.f58714i = (TextView) findViewById(C8207R.id.btn_send);
        this.f58707b.setOnClickListener(this);
        this.f58708c.setOnClickListener(this);
        this.f58710e.setOnClickListener(this);
        this.f58711f.setOnClickListener(this);
        this.f58712g.setOnClickListener(this);
        this.f58713h.setOnClickListener(this);
        this.f58714i.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (this.f58683a == null) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        int id2 = v11.getId();
        if (id2 == C8207R.id.btn_chat_forbidden) {
            this.f58683a.mo63569h();
        } else if (id2 == C8207R.id.btn_live_reward) {
            this.f58683a.mo63577a();
        } else if (id2 == C8207R.id.btn_note) {
            this.f58683a.mo63564c();
        } else if (id2 == C8207R.id.btn_emoji) {
            this.f58683a.mo63567f();
        } else if (id2 == C8207R.id.btn_keyboard) {
            this.f58683a.mo63565d();
        } else if (id2 == C8207R.id.btn_praise) {
            this.f58683a.mo63563b();
        } else if (id2 == C8207R.id.btn_send) {
            this.f58683a.mo63566e(this.f58709d.m64756e());
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
