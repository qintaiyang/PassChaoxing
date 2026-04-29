package com.chaoxing.mobile.study.home.mainpage.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ShareNotePageHeader extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    public RelativeLayout f82276a;

    /* renamed from: b */
    public InterfaceC22317a f82277b;

    /* renamed from: c */
    public boolean f82278c;

    /* renamed from: d */
    public boolean f82279d;

    /* renamed from: e */
    public boolean f82280e;

    /* renamed from: f */
    public TextView f82281f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.ShareNotePageHeader$a */
    public interface InterfaceC22317a {
        /* renamed from: a */
        void m88883a();
    }

    public ShareNotePageHeader(Context context) {
        this(context, null);
    }

    /* renamed from: d */
    public void m88878d() {
        this.f82278c = true;
        this.f82279d = false;
        this.f82280e = true;
    }

    public ShareNotePageHeader(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public final void m88875a() {
        this.f82276a.setOnClickListener(this);
    }

    /* renamed from: b */
    public final void m88876b() {
        this.f82276a = (RelativeLayout) findViewById(C8207R.id.rl_search);
        this.f82281f = (TextView) findViewById(C8207R.id.tv_search_title);
    }

    /* renamed from: c */
    public boolean m88877c() {
        return this.f82276a.getVisibility() == 0;
    }

    /* renamed from: e */
    public void m88879e(boolean isShow) {
        this.f82278c = isShow;
        m88882h();
    }

    /* renamed from: f */
    public void m88880f(boolean isShow) {
        this.f82279d = isShow;
        m88882h();
    }

    /* renamed from: g */
    public void m88881g(boolean isShow) {
        this.f82280e = isShow;
        m88882h();
    }

    /* renamed from: h */
    public final void m88882h() {
        RelativeLayout relativeLayout = this.f82276a;
        if (relativeLayout != null) {
            if (C39327a.f143015U == 0) {
                relativeLayout.setVisibility(8);
                return;
            }
            Account accountM97969F = AccountManager.m97946E().m97969F();
            if (this.f82280e && this.f82278c && this.f82279d && accountM97969F.getIndustry() != 28) {
                this.f82276a.setVisibility(0);
            } else {
                this.f82276a.setVisibility(8);
            }
        }
    }

    public void setOnHomeHeaderClickListener(InterfaceC22317a onHomeHeaderClickListener) {
        this.f82277b = onHomeHeaderClickListener;
    }

    public void setTitle(String title) {
        this.f82281f.setText(title);
    }

    public ShareNotePageHeader(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f82278c = true;
        this.f82280e = true;
        setOrientation(1);
        View.inflate(context, C8207R.layout.view_share_note_page_header, this);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        m88876b();
        m88875a();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (this.f82277b == null) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        if (v11.getId() == C8207R.id.rl_search) {
            this.f82277b.m88883a();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
