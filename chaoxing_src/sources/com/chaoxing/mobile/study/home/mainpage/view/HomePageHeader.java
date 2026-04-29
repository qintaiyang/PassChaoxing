package com.chaoxing.mobile.study.home.mainpage.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.study.home.config.bean.BannerBean;
import com.chaoxing.mobile.study.home.mainpage.view.banner.BannerView;
import com.chaoxing.mobile.study.home.mainpage.view.banner.C22331e;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m70.C37690b;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class HomePageHeader extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    public RelativeLayout f82189a;

    /* renamed from: b */
    public TextView f82190b;

    /* renamed from: c */
    public BannerView f82191c;

    /* renamed from: d */
    public boolean f82192d;

    /* renamed from: e */
    public boolean f82193e;

    /* renamed from: f */
    public boolean f82194f;

    /* renamed from: g */
    public InterfaceC22307a f82195g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.HomePageHeader$a */
    public interface InterfaceC22307a {
        /* renamed from: a */
        void mo88812a(View view);
    }

    public HomePageHeader(Context context) {
        this(context, null);
    }

    /* renamed from: e */
    public void m88805e() {
        this.f82192d = true;
        this.f82193e = false;
        this.f82194f = true;
    }

    public HomePageHeader(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public void m88801a() {
        this.f82191c.m88915o();
    }

    /* renamed from: c */
    public boolean m88803c() {
        return this.f82189a.getVisibility() == 0;
    }

    /* renamed from: d */
    public void m88804d(boolean visible) {
        if (visible) {
            this.f82191c.m88912D();
        } else {
            this.f82191c.m88913E();
        }
    }

    /* renamed from: f */
    public final void m88806f() {
        this.f82191c.setCornerRadius(0);
        this.f82191c.setIndicatorNormalColor("#FFFFFF");
        this.f82191c.setIndicatorSelectedColor(WheelView.f45509w);
        this.f82191c.setIndicatorWidth(4.0f);
        this.f82191c.setIndicatorHeight(4.0f);
        this.f82191c.setIndicatorSelectedWidth(4.0f);
        this.f82191c.setIndicatorMargin(5.0f);
        this.f82191c.setIntervalTime(C37690b.f138800r);
        this.f82191c.setImageLoader(new C22331e());
        this.f82191c.setAutoPlay(true);
        this.f82191c.setAspectRatio(3.2f);
        this.f82191c.m88926z(0.74f, C6514d.m23592a(getContext(), 8.0f), (int) C6514d.m23592a(getContext(), 21.0f));
        this.f82191c.m88924x(14, 0, 0, 8);
    }

    /* renamed from: g */
    public void m88807g(List<BannerBean> bannerList) {
        if (bannerList == null || bannerList.isEmpty()) {
            this.f82191c.m88915o();
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<BannerBean> it = bannerList.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getImgUrl());
        }
        this.f82191c.m88909A(arrayList);
    }

    public BannerView getBannerView() {
        return this.f82191c;
    }

    public View getSearchView() {
        return this.f82189a;
    }

    /* renamed from: h */
    public void m88808h(boolean isShow) {
        this.f82192d = isShow;
        m88811k();
    }

    /* renamed from: i */
    public void m88809i(boolean isShow) {
        this.f82193e = isShow;
        m88811k();
    }

    /* renamed from: j */
    public void m88810j(boolean isShow) {
        this.f82194f = isShow;
        m88811k();
    }

    /* renamed from: k */
    public final void m88811k() {
        RelativeLayout relativeLayout = this.f82189a;
        if (relativeLayout != null) {
            if (C39327a.f143015U == 0) {
                relativeLayout.setVisibility(8);
                return;
            }
            Account accountM97969F = AccountManager.m97946E().m97969F();
            if (this.f82194f && this.f82192d && this.f82193e && accountM97969F.getIndustry() != 28) {
                this.f82189a.setVisibility(0);
            } else {
                this.f82189a.setVisibility(8);
            }
        }
    }

    public void setCallback(InterfaceC22307a callback) {
        this.f82195g = callback;
    }

    public void setTitle(String title) {
        this.f82190b.setText(title);
    }

    public HomePageHeader(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f82192d = true;
        this.f82194f = true;
        setOrientation(1);
        m88802b();
        m88806f();
    }

    /* renamed from: b */
    public final void m88802b() {
        View viewInflate = View.inflate(getContext(), C8207R.layout.view_home_page_header, this);
        this.f82189a = (RelativeLayout) viewInflate.findViewById(C8207R.id.rl_search);
        this.f82190b = (TextView) viewInflate.findViewById(C8207R.id.tv_search_title);
        this.f82191c = (BannerView) viewInflate.findViewById(C8207R.id.view_banner);
        this.f82189a.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        InterfaceC22307a interfaceC22307a = this.f82195g;
        if (interfaceC22307a == null) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        if (v11 == this.f82189a) {
            interfaceC22307a.mo88812a(v11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
