package cn.fly.verify;

import android.view.View;
import cn.fly.verify.OAuthPageEventCallback;
import java.util.List;

/* renamed from: cn.fly.verify.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3069k {

    /* renamed from: a */
    private static C3069k f4887a;

    /* renamed from: b */
    private List<View> f4888b;

    /* renamed from: c */
    private List<View> f4889c;

    /* renamed from: d */
    private View f4890d;

    /* renamed from: e */
    private CustomViewClickListener f4891e;

    /* renamed from: f */
    private CustomViewClickListener f4892f;

    /* renamed from: g */
    private OAuthPageEventCallback.OAuthPageEventWrapper f4893g;

    /* renamed from: h */
    private boolean f4894h;

    /* renamed from: i */
    private PageCallback f4895i;

    /* renamed from: j */
    private VerifyCallback f4896j;

    /* renamed from: a */
    public static C3069k m5587a() {
        if (f4887a == null) {
            synchronized (C3069k.class) {
                try {
                    if (f4887a == null) {
                        f4887a = new C3069k();
                    }
                } finally {
                }
            }
        }
        return f4887a;
    }

    /* renamed from: b */
    public List<View> m5594b() {
        return this.f4888b;
    }

    /* renamed from: g */
    public void m5600g() {
        this.f4888b = null;
        this.f4890d = null;
        this.f4889c = null;
        this.f4892f = null;
        this.f4891e = null;
        this.f4893g = null;
        this.f4895i = null;
    }

    /* renamed from: a */
    public void m5588a(View view) {
        this.f4890d = view;
    }

    /* renamed from: b */
    public void m5595b(List<View> list, CustomViewClickListener customViewClickListener) {
        this.f4889c = list;
        this.f4892f = customViewClickListener;
    }

    /* renamed from: c */
    public List<View> m5596c() {
        return this.f4889c;
    }

    /* renamed from: d */
    public CustomViewClickListener m5597d() {
        return this.f4891e;
    }

    /* renamed from: e */
    public CustomViewClickListener m5598e() {
        return this.f4892f;
    }

    /* renamed from: f */
    public View m5599f() {
        return this.f4890d;
    }

    /* renamed from: h */
    public OAuthPageEventCallback.OAuthPageEventWrapper m5601h() {
        return this.f4893g;
    }

    /* renamed from: i */
    public boolean m5602i() {
        return this.f4894h;
    }

    /* renamed from: j */
    public PageCallback m5603j() {
        return this.f4895i;
    }

    private C3069k() {
    }

    /* renamed from: a */
    public void m5589a(OAuthPageEventCallback.OAuthPageEventWrapper oAuthPageEventWrapper) {
        this.f4893g = oAuthPageEventWrapper;
    }

    /* renamed from: a */
    public void m5590a(PageCallback pageCallback) {
        this.f4895i = pageCallback;
    }

    /* renamed from: a */
    public void m5591a(VerifyCallback verifyCallback) {
        this.f4896j = verifyCallback;
    }

    /* renamed from: a */
    public void m5592a(List<View> list, CustomViewClickListener customViewClickListener) {
        this.f4888b = list;
        this.f4891e = customViewClickListener;
    }

    /* renamed from: a */
    public void m5593a(boolean z9) {
        this.f4894h = z9;
    }
}
