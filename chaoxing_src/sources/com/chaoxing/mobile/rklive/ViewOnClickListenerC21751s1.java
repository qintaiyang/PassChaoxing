package com.chaoxing.mobile.rklive;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.forward.C13454r;
import com.chaoxing.mobile.forward.ForwardHeader;
import com.chaoxing.mobile.forward.WXShareBean;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.socialize.media.UMImage;
import com.umeng.socialize.media.UMWeb;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.rklive.s1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewOnClickListenerC21751s1 implements View.OnClickListener, PopupWindow.OnDismissListener {

    /* renamed from: a */
    public PopupWindow f80243a;

    /* renamed from: b */
    public FrameLayout f80244b;

    /* renamed from: c */
    public TextView f80245c;

    /* renamed from: d */
    public TextView f80246d;

    /* renamed from: e */
    public TextView f80247e;

    /* renamed from: f */
    public TextView f80248f;

    /* renamed from: g */
    public TextView f80249g;

    /* renamed from: h */
    public Activity f80250h;

    /* renamed from: i */
    public RkShareParams f80251i;

    /* renamed from: j */
    public C13454r f80252j;

    /* renamed from: c */
    public final void m86073c() {
        UMWeb uMWebM86078i = m86078i(m86077h(this.f80251i, false));
        if (uMWebM86078i == null) {
            C6518a.m23605j(this.f80250h, C8207R.string.cc_share_error).m23623s();
        } else {
            this.f80252j.m51881e(this.f80250h, uMWebM86078i, null);
        }
    }

    /* renamed from: d */
    public final void m86074d() {
        UMWeb uMWebM86078i = m86078i(m86077h(this.f80251i, false));
        if (uMWebM86078i == null) {
            C6518a.m23605j(this.f80250h, C8207R.string.cc_share_error).m23623s();
        } else {
            this.f80252j.m51882f(this.f80250h, uMWebM86078i, null);
        }
    }

    /* renamed from: e */
    public final void m86075e() {
        UMWeb uMWebM86078i = m86078i(m86077h(this.f80251i, false));
        if (uMWebM86078i == null) {
            C6518a.m23605j(this.f80250h, C8207R.string.cc_share_error).m23623s();
        } else {
            this.f80252j.m51883g(this.f80250h, uMWebM86078i, null);
        }
    }

    /* renamed from: f */
    public final void m86076f() {
        UMWeb uMWebM86078i = m86078i(m86077h(this.f80251i, false));
        if (uMWebM86078i == null) {
            C6518a.m23605j(this.f80250h, C8207R.string.cc_share_error).m23623s();
        } else {
            this.f80252j.m51884h(this.f80250h, uMWebM86078i, null);
        }
    }

    /* renamed from: h */
    public final WXShareBean m86077h(RkShareParams params, boolean isFriends) {
        WXShareBean wXShareBean = new WXShareBean();
        wXShareBean.setIsFrients(isFriends);
        wXShareBean.setTitleText(params.getTitle());
        wXShareBean.setWithText(params.getContent());
        wXShareBean.setWithMedia(params.getCover());
        wXShareBean.setWithTargetUrl(params.getWebUrl());
        return wXShareBean;
    }

    /* renamed from: i */
    public final UMWeb m86078i(WXShareBean shareBean) {
        if (shareBean == null || C26117w.m106865q(shareBean.getWithTargetUrl())) {
            return null;
        }
        UMWeb uMWeb = new UMWeb(ForwardHeader.m51624P(shareBean.getWithTargetUrl(), -1));
        if (!C26117w.m106867s(shareBean.getTitleText())) {
            uMWeb.setTitle(shareBean.getTitleText());
        }
        if (!C26117w.m106867s(shareBean.getWithText())) {
            uMWeb.setDescription(shareBean.getWithText());
        }
        if (shareBean.getWithMedia() == null) {
            int i11 = C8207R.drawable.ic_share_logo;
            if (i11 != 0) {
                uMWeb.setThumb(new UMImage(this.f80250h, i11));
            }
        } else {
            if (shareBean.getWithMedia().toLowerCase().startsWith("http")) {
                uMWeb.setThumb(new UMImage(this.f80250h, shareBean.getWithMedia()));
                return uMWeb;
            }
            int iM86070g = m86070g(this.f80250h, shareBean.getWithMedia());
            if (iM86070g == 0) {
                iM86070g = C8207R.drawable.ic_share_logo;
            }
            if (iM86070g != 0) {
                uMWeb.setThumb(new UMImage(this.f80250h, iM86070g));
                return uMWeb;
            }
        }
        return uMWeb;
    }

    /* renamed from: j */
    public final void m86079j() {
        this.f80244b.setOnClickListener(this);
        this.f80245c.setOnClickListener(this);
        this.f80246d.setOnClickListener(this);
        this.f80247e.setOnClickListener(this);
        this.f80248f.setOnClickListener(this);
        this.f80249g.setOnClickListener(this);
    }

    /* renamed from: k */
    public final void m86080k(View rootView) {
        this.f80244b = (FrameLayout) rootView.findViewById(C8207R.id.close);
        this.f80245c = (TextView) rootView.findViewById(C8207R.id.wx_zone);
        this.f80246d = (TextView) rootView.findViewById(C8207R.id.wx_friend);
        this.f80247e = (TextView) rootView.findViewById(C8207R.id.qq_zone);
        this.f80248f = (TextView) rootView.findViewById(C8207R.id.qq_friend);
        this.f80249g = (TextView) rootView.findViewById(C8207R.id.cancel);
    }

    /* renamed from: l */
    public void m86081l() {
        this.f80243a.showAtLocation(this.f80244b, 17, 0, 0);
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        PopupWindow popupWindow = this.f80243a;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }

    public ViewOnClickListenerC21751s1(Activity context, RkShareParams shareParams) {
        this.f80250h = context;
        this.f80251i = shareParams;
        this.f80252j = new C13454r(context);
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.dialog_rk_share, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
        this.f80243a = popupWindow;
        popupWindow.setOutsideTouchable(false);
        this.f80243a.setBackgroundDrawable(new BitmapDrawable());
        this.f80243a.setAnimationStyle(C25727R.style.popup_window);
        this.f80243a.setOnDismissListener(this);
        m86080k(viewInflate);
        m86079j();
    }

    /* renamed from: g */
    public static final int m86070g(Context context, String name) {
        return context.getResources().getIdentifier(name, "drawable", context.getPackageName());
    }

    /* renamed from: a */
    public final void m86071a() {
        onDismiss();
    }

    /* renamed from: b */
    public final void m86072b() {
        onDismiss();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.close) {
            m86072b();
        } else if (id2 == C8207R.id.wx_zone) {
            m86076f();
        } else if (id2 == C8207R.id.wx_friend) {
            m86075e();
        } else if (id2 == C8207R.id.qq_zone) {
            m86074d();
        } else if (id2 == C8207R.id.qq_friend) {
            m86073c();
        } else if (id2 == C8207R.id.cancel) {
            m86071a();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
