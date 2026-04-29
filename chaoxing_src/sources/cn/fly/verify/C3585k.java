package cn.fly.verify;

import android.view.View;
import cn.fly.verify.OAuthPageEventCallback;
import java.util.List;

/* renamed from: cn.fly.verify.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3585k {

    /* renamed from: a */
    private static C3585k f6594a;

    /* renamed from: b */
    private List<View> f6595b;

    /* renamed from: c */
    private List<View> f6596c;

    /* renamed from: d */
    private View f6597d;

    /* renamed from: e */
    private CustomViewClickListener f6598e;

    /* renamed from: f */
    private CustomViewClickListener f6599f;

    /* renamed from: g */
    private OAuthPageEventCallback.OAuthPageEventWrapper f6600g;

    /* renamed from: h */
    private boolean f6601h;

    /* renamed from: i */
    private PageCallback f6602i;

    /* renamed from: j */
    private VerifyCallback f6603j;

    /* renamed from: a */
    public static C3585k m8878a() {
        if (f6594a == null) {
            synchronized (C3585k.class) {
                try {
                    if (f6594a == null) {
                        f6594a = new C3585k();
                    }
                } finally {
                }
            }
        }
        return f6594a;
    }

    /* renamed from: b */
    public List<View> m8885b() {
        return this.f6595b;
    }

    /* renamed from: g */
    public void m8891g() {
        this.f6595b = null;
        this.f6597d = null;
        this.f6596c = null;
        this.f6599f = null;
        this.f6598e = null;
        this.f6600g = null;
        this.f6602i = null;
    }

    /* renamed from: a */
    public void m8879a(View view) {
        this.f6597d = view;
    }

    /* renamed from: b */
    public void m8886b(List<View> list, CustomViewClickListener customViewClickListener) {
        this.f6596c = list;
        this.f6599f = customViewClickListener;
    }

    /* renamed from: c */
    public List<View> m8887c() {
        return this.f6596c;
    }

    /* renamed from: d */
    public CustomViewClickListener m8888d() {
        return this.f6598e;
    }

    /* renamed from: e */
    public CustomViewClickListener m8889e() {
        return this.f6599f;
    }

    /* renamed from: f */
    public View m8890f() {
        return this.f6597d;
    }

    /* renamed from: h */
    public OAuthPageEventCallback.OAuthPageEventWrapper m8892h() {
        return this.f6600g;
    }

    /* renamed from: i */
    public boolean m8893i() {
        return this.f6601h;
    }

    /* renamed from: j */
    public PageCallback m8894j() {
        return this.f6602i;
    }

    private C3585k() {
    }

    /* renamed from: a */
    public void m8880a(OAuthPageEventCallback.OAuthPageEventWrapper oAuthPageEventWrapper) {
        this.f6600g = oAuthPageEventWrapper;
    }

    /* renamed from: a */
    public void m8881a(PageCallback pageCallback) {
        this.f6602i = pageCallback;
    }

    /* renamed from: a */
    public void m8882a(VerifyCallback verifyCallback) {
        this.f6603j = verifyCallback;
    }

    /* renamed from: a */
    public void m8883a(List<View> list, CustomViewClickListener customViewClickListener) {
        this.f6595b = list;
        this.f6598e = customViewClickListener;
    }

    /* renamed from: a */
    public void m8884a(boolean z11) {
        this.f6601h = z11;
    }
}
