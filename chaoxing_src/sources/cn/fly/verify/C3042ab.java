package cn.fly.verify;

import android.os.SystemClock;
import android.text.TextUtils;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.datatype.C3057a;
import cn.fly.verify.datatype.C3060d;
import cn.fly.verify.datatype.VerifyResult;
import cn.fly.verify.login.impl.cmcc.CmccOAuthProxyActivity;
import cn.fly.verify.util.C3100e;
import cn.fly.verify.util.C3102g;
import cn.fly.verify.util.C3105j;
import cn.fly.verify.util.C3107l;
import com.cmic.gen.sdk.auth.GenAuthnHelper;
import com.cmic.gen.sdk.auth.GenTokenListener;
import org.json.JSONObject;

/* renamed from: cn.fly.verify.ab */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3042ab extends AbstractC3119w {

    /* renamed from: m */
    private static C3042ab f4558m;

    /* renamed from: n */
    private GenAuthnHelper f4559n;

    /* renamed from: d */
    public static C3042ab m5099d() {
        if (f4558m == null) {
            synchronized (C3042ab.class) {
                try {
                    if (f4558m == null) {
                        f4558m = new C3042ab();
                    }
                } finally {
                }
            }
        }
        return f4558m;
    }

    /* renamed from: a */
    public C3042ab m5104a(String str, String str2) {
        super.m5869a(str);
        this.f5086b = str;
        this.f5087c = str2;
        return f4558m;
    }

    /* renamed from: e */
    public AbstractC3054d<VerifyResult> m5108e() {
        return this.f5091g;
    }

    /* renamed from: f */
    public String m5110f() {
        try {
            return com.cmic.gen.sdk.e.i.b(this.f5085a);
        } catch (Throwable th) {
            C3118v.m5857a(th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m5102f(final AbstractC3054d<VerifyResult> abstractC3054d) {
        this.f5091g = abstractC3054d;
        try {
            C3080u c3080u = this.f5092h;
            if (c3080u != null) {
                c3080u.m5718a(this.f5093i, this.f5086b, "switch_s");
            }
            new C3102g().m5770a();
            C3080u c3080u2 = this.f5092h;
            if (c3080u2 != null) {
                c3080u2.m5718a(this.f5093i, this.f5086b, "switch_e");
                this.f5092h.m5718a(this.f5093i, this.f5086b, "open_authpage_start");
            }
            this.f4559n.loginAuth(this.f5086b, this.f5087c, new GenTokenListener() { // from class: cn.fly.verify.ab.3
                public void onGetTokenComplete(int i9, JSONObject jSONObject) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("open authpage result ,jsonObject: ");
                    sb.append(jSONObject == null ? null : jSONObject.toString());
                    C3118v.m5856a(sb.toString());
                    C3060d c3060d = new C3060d(i9, jSONObject);
                    if (c3060d.m5519a()) {
                        return;
                    }
                    abstractC3054d.mo5111a(new VerifyException(c3060d.m5522c(), jSONObject != null ? jSONObject.toString() : null));
                }
            });
        } catch (Throwable th) {
            C3118v.m5856a("cm login failed: " + th.getMessage());
            abstractC3054d.mo5111a(new VerifyException(EnumC3072m.C_VERIFY_CATCH.m5629a(), C3107l.m5791a(th)));
        }
    }

    @Override // cn.fly.verify.AbstractC3119w
    /* renamed from: b */
    public void mo5105b() {
        try {
            C3069k.m5587a().m5600g();
            GenAuthnHelper genAuthnHelper = this.f4559n;
            if (genAuthnHelper != null) {
                genAuthnHelper.quitAuthActivity();
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
    }

    @Override // cn.fly.verify.AbstractC3119w
    /* renamed from: c */
    public void mo5106c() {
        try {
            C3118v.m5856a("refreshOAuthPage");
            CmccOAuthProxyActivity cmccOAuthProxyActivity = CmccOAuthProxyActivity.getInstance();
            if (cmccOAuthProxyActivity != null) {
                cmccOAuthProxyActivity.refresh();
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
    }

    @Override // cn.fly.verify.AbstractC3119w
    /* renamed from: e */
    public void mo5109e(final AbstractC3054d<VerifyResult> abstractC3054d) {
        C3118v.m5856a("getAccessToken Start getting operator token");
        this.f4559n.setAuthThemeConfig(C3041aa.m5087a().m5092a(C3067i.m5558a().m5570c()));
        if (TextUtils.isEmpty(C3105j.m5779a())) {
            C3105j.m5780a(C3100e.m5750f());
        } else if (!TextUtils.isEmpty(C3105j.m5779a()) && !C3105j.m5779a().equals(C3100e.m5750f())) {
            C3067i.m5558a().m5561a((C3040a) null);
            C3105j.m5780a(C3100e.m5750f());
        }
        C3040a c3040aM5567b = C3067i.m5558a().m5567b();
        if (c3040aM5567b == null || !c3040aM5567b.m5084f(this.f5086b)) {
            C3118v.m5856a("getAccessToken No cache, invoke preGetAccessToken firstly.");
            C3080u c3080u = this.f5092h;
            if (c3080u != null) {
                c3080u.m5718a(this.f5093i, this.f5086b, "no_upc");
            }
            mo5107c(new AbstractC3054d<C3040a>() { // from class: cn.fly.verify.ab.2
                @Override // cn.fly.verify.AbstractC3054d
                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo5112a(C3040a c3040a) {
                    C3042ab.this.m5102f((AbstractC3054d<VerifyResult>) abstractC3054d);
                }

                @Override // cn.fly.verify.AbstractC3054d
                /* renamed from: a */
                public void mo5111a(VerifyException verifyException) {
                    AbstractC3054d abstractC3054d2 = abstractC3054d;
                    if (abstractC3054d2 == null || abstractC3054d2.f4811a.getAndSet(true)) {
                        return;
                    }
                    abstractC3054d.mo5111a(verifyException);
                }
            });
            return;
        }
        C3118v.m5856a("getAccessToken Use cached access token.");
        C3080u c3080u2 = this.f5092h;
        if (c3080u2 != null) {
            c3080u2.m5725c(c3040aM5567b.m5085g());
            this.f5092h.m5719a(this.f5093i, this.f5086b, "upc", String.valueOf(c3040aM5567b.m5083f()));
        }
        m5102f(abstractC3054d);
    }

    private C3042ab() {
        C3118v.m5856a("Initialize CmccOneKeyImpl");
        this.f5093i = "CMCC";
        try {
            this.f4559n = GenAuthnHelper.getInstance(this.f5085a);
            if (C3067i.m5558a().m5586o()) {
                com.cmic.gen.sdk.auth.c.setDebugMode(true);
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
    }

    @Override // cn.fly.verify.AbstractC3119w
    /* renamed from: c */
    public void mo5107c(final AbstractC3054d<C3040a> abstractC3054d) {
        this.f4559n.setOverTime(m5866a());
        C3080u c3080u = this.f5092h;
        if (c3080u != null) {
            c3080u.m5718a(this.f5093i, this.f5086b, "switch_s");
        }
        new C3102g().m5770a();
        final long jUptimeMillis = SystemClock.uptimeMillis();
        C3080u c3080u2 = this.f5092h;
        if (c3080u2 != null) {
            c3080u2.m5718a(this.f5093i, this.f5086b, "switch_e");
            this.f5092h.m5718a(this.f5093i, this.f5086b, "request_start");
        }
        this.f5094j = C3107l.m5794a(this.f5085a);
        C3100e.m5743b((C3100e.a<String>) null);
        this.f4559n.getPhoneInfo(this.f5086b, this.f5087c, new GenTokenListener() { // from class: cn.fly.verify.ab.1
            public void onGetTokenComplete(int i9, JSONObject jSONObject) {
                if (C3042ab.this.f5092h != null) {
                    C3080u c3080u3 = C3042ab.this.f5092h;
                    C3042ab c3042ab = C3042ab.this;
                    c3080u3.m5719a(c3042ab.f5093i, c3042ab.f5086b, "request_end", String.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
                }
                StringBuilder sb = new StringBuilder();
                sb.append("preGetAccessToken Obtain access code complete. i: ");
                sb.append(i9);
                sb.append(", jsonObject: ");
                sb.append(jSONObject == null ? null : jSONObject.toString());
                C3118v.m5856a(sb.toString());
                C3057a c3057a = new C3057a(i9, jSONObject);
                c3057a.m5073a(C3042ab.this.f5086b);
                c3057a.m5071a(C3107l.m5805g());
                if (!c3057a.m5078c()) {
                    if (!C3042ab.this.f5095k) {
                        C3067i.m5558a().m5561a((C3040a) null);
                    }
                    abstractC3054d.mo5111a(new VerifyException(c3057a.m5483i(), jSONObject != null ? jSONObject.toString() : null));
                    return;
                }
                c3057a.m5080d(C3042ab.this.m5110f());
                if (C3042ab.this.f5092h != null) {
                    C3042ab.this.f5092h.m5725c(c3057a.m5085g());
                }
                if (C3042ab.this.f5095k) {
                    String strM5484j = c3057a.m5484j();
                    if (!TextUtils.isEmpty(strM5484j)) {
                        C3042ab.this.f5093i = strM5484j;
                        c3057a.m5082e(strM5484j);
                    }
                } else {
                    c3057a.m5082e(C3042ab.this.f5093i);
                    C3067i.m5558a().m5561a(c3057a);
                }
                abstractC3054d.mo5112a((AbstractC3054d) c3057a);
            }
        });
    }
}
