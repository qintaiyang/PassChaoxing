package cn.fly.verify;

import android.os.SystemClock;
import android.text.TextUtils;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.datatype.C3573a;
import cn.fly.verify.datatype.C3576d;
import cn.fly.verify.datatype.VerifyResult;
import cn.fly.verify.login.impl.cmcc.CmccOAuthProxyActivity;
import cn.fly.verify.util.C3616e;
import cn.fly.verify.util.C3618g;
import cn.fly.verify.util.C3621j;
import cn.fly.verify.util.C3623l;
import com.cmic.gen.sdk.auth.C25209c;
import com.cmic.gen.sdk.auth.GenAuthnHelper;
import com.cmic.gen.sdk.auth.GenTokenListener;
import com.cmic.gen.sdk.p279e.C25250i;
import org.json.JSONObject;

/* renamed from: cn.fly.verify.ab */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3558ab extends AbstractC3635w {

    /* renamed from: m */
    private static C3558ab f6265m;

    /* renamed from: n */
    private GenAuthnHelper f6266n;

    /* renamed from: d */
    public static C3558ab m8390d() {
        if (f6265m == null) {
            synchronized (C3558ab.class) {
                try {
                    if (f6265m == null) {
                        f6265m = new C3558ab();
                    }
                } finally {
                }
            }
        }
        return f6265m;
    }

    /* renamed from: a */
    public C3558ab m8395a(String str, String str2) {
        super.m9160a(str);
        this.f6793b = str;
        this.f6794c = str2;
        return f6265m;
    }

    /* renamed from: e */
    public AbstractC3570d<VerifyResult> m8399e() {
        return this.f6798g;
    }

    /* renamed from: f */
    public String m8401f() {
        try {
            return C25250i.m103214b(this.f6792a);
        } catch (Throwable th2) {
            C3634v.m9148a(th2);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m8393f(final AbstractC3570d<VerifyResult> abstractC3570d) {
        this.f6798g = abstractC3570d;
        try {
            C3596u c3596u = this.f6799h;
            if (c3596u != null) {
                c3596u.m9009a(this.f6800i, this.f6793b, "switch_s");
            }
            new C3618g().m9061a();
            C3596u c3596u2 = this.f6799h;
            if (c3596u2 != null) {
                c3596u2.m9009a(this.f6800i, this.f6793b, "switch_e");
                this.f6799h.m9009a(this.f6800i, this.f6793b, "open_authpage_start");
            }
            this.f6266n.loginAuth(this.f6793b, this.f6794c, new GenTokenListener() { // from class: cn.fly.verify.ab.3
                @Override // com.cmic.gen.sdk.auth.GenTokenListener
                public void onGetTokenComplete(int i11, JSONObject jSONObject) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("open authpage result ,jsonObject: ");
                    sb2.append(jSONObject == null ? null : jSONObject.toString());
                    C3634v.m9147a(sb2.toString());
                    C3576d c3576d = new C3576d(i11, jSONObject);
                    if (c3576d.m8810a()) {
                        return;
                    }
                    abstractC3570d.mo8402a(new VerifyException(c3576d.m8813c(), jSONObject != null ? jSONObject.toString() : null));
                }
            });
        } catch (Throwable th2) {
            C3634v.m9147a("cm login failed: " + th2.getMessage());
            abstractC3570d.mo8402a(new VerifyException(EnumC3588m.C_VERIFY_CATCH.m8920a(), C3623l.m9082a(th2)));
        }
    }

    @Override // cn.fly.verify.AbstractC3635w
    /* renamed from: b */
    public void mo8396b() {
        try {
            C3585k.m8878a().m8891g();
            GenAuthnHelper genAuthnHelper = this.f6266n;
            if (genAuthnHelper != null) {
                genAuthnHelper.quitAuthActivity();
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
    }

    @Override // cn.fly.verify.AbstractC3635w
    /* renamed from: c */
    public void mo8397c() {
        try {
            C3634v.m9147a("refreshOAuthPage");
            CmccOAuthProxyActivity cmccOAuthProxyActivity = CmccOAuthProxyActivity.getInstance();
            if (cmccOAuthProxyActivity != null) {
                cmccOAuthProxyActivity.refresh();
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
    }

    @Override // cn.fly.verify.AbstractC3635w
    /* renamed from: e */
    public void mo8400e(final AbstractC3570d<VerifyResult> abstractC3570d) {
        C3634v.m9147a("getAccessToken Start getting operator token");
        this.f6266n.setAuthThemeConfig(C3557aa.m8378a().m8383a(C3583i.m8849a().m8861c()));
        if (TextUtils.isEmpty(C3621j.m9070a())) {
            C3621j.m9071a(C3616e.m9041f());
        } else if (!TextUtils.isEmpty(C3621j.m9070a()) && !C3621j.m9070a().equals(C3616e.m9041f())) {
            C3583i.m8849a().m8852a((C3556a) null);
            C3621j.m9071a(C3616e.m9041f());
        }
        C3556a c3556aM8858b = C3583i.m8849a().m8858b();
        if (c3556aM8858b == null || !c3556aM8858b.m8375f(this.f6793b)) {
            C3634v.m9147a("getAccessToken No cache, invoke preGetAccessToken firstly.");
            C3596u c3596u = this.f6799h;
            if (c3596u != null) {
                c3596u.m9009a(this.f6800i, this.f6793b, "no_upc");
            }
            mo8398c(new AbstractC3570d<C3556a>() { // from class: cn.fly.verify.ab.2
                @Override // cn.fly.verify.AbstractC3570d
                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo8403a(C3556a c3556a) {
                    C3558ab.this.m8393f((AbstractC3570d<VerifyResult>) abstractC3570d);
                }

                @Override // cn.fly.verify.AbstractC3570d
                /* renamed from: a */
                public void mo8402a(VerifyException verifyException) {
                    AbstractC3570d abstractC3570d2 = abstractC3570d;
                    if (abstractC3570d2 == null || abstractC3570d2.f6518a.getAndSet(true)) {
                        return;
                    }
                    abstractC3570d.mo8402a(verifyException);
                }
            });
            return;
        }
        C3634v.m9147a("getAccessToken Use cached access token.");
        C3596u c3596u2 = this.f6799h;
        if (c3596u2 != null) {
            c3596u2.m9016c(c3556aM8858b.m8376g());
            this.f6799h.m9010a(this.f6800i, this.f6793b, "upc", String.valueOf(c3556aM8858b.m8374f()));
        }
        m8393f(abstractC3570d);
    }

    private C3558ab() {
        C3634v.m9147a("Initialize CmccOneKeyImpl");
        this.f6800i = "CMCC";
        try {
            this.f6266n = GenAuthnHelper.getInstance(this.f6792a);
            if (C3583i.m8849a().m8877o()) {
                C25209c.setDebugMode(true);
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
    }

    @Override // cn.fly.verify.AbstractC3635w
    /* renamed from: c */
    public void mo8398c(final AbstractC3570d<C3556a> abstractC3570d) {
        this.f6266n.setOverTime(m9157a());
        C3596u c3596u = this.f6799h;
        if (c3596u != null) {
            c3596u.m9009a(this.f6800i, this.f6793b, "switch_s");
        }
        new C3618g().m9061a();
        final long jUptimeMillis = SystemClock.uptimeMillis();
        C3596u c3596u2 = this.f6799h;
        if (c3596u2 != null) {
            c3596u2.m9009a(this.f6800i, this.f6793b, "switch_e");
            this.f6799h.m9009a(this.f6800i, this.f6793b, "request_start");
        }
        this.f6801j = C3623l.m9085a(this.f6792a);
        C3616e.m9034b((C3616e.a<String>) null);
        this.f6266n.getPhoneInfo(this.f6793b, this.f6794c, new GenTokenListener() { // from class: cn.fly.verify.ab.1
            @Override // com.cmic.gen.sdk.auth.GenTokenListener
            public void onGetTokenComplete(int i11, JSONObject jSONObject) {
                if (C3558ab.this.f6799h != null) {
                    C3596u c3596u3 = C3558ab.this.f6799h;
                    C3558ab c3558ab = C3558ab.this;
                    c3596u3.m9010a(c3558ab.f6800i, c3558ab.f6793b, "request_end", String.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("preGetAccessToken Obtain access code complete. i: ");
                sb2.append(i11);
                sb2.append(", jsonObject: ");
                sb2.append(jSONObject == null ? null : jSONObject.toString());
                C3634v.m9147a(sb2.toString());
                C3573a c3573a = new C3573a(i11, jSONObject);
                c3573a.m8364a(C3558ab.this.f6793b);
                c3573a.m8362a(C3623l.m9096g());
                if (!c3573a.m8369c()) {
                    if (!C3558ab.this.f6802k) {
                        C3583i.m8849a().m8852a((C3556a) null);
                    }
                    abstractC3570d.mo8402a(new VerifyException(c3573a.m8774i(), jSONObject != null ? jSONObject.toString() : null));
                    return;
                }
                c3573a.m8371d(C3558ab.this.m8401f());
                if (C3558ab.this.f6799h != null) {
                    C3558ab.this.f6799h.m9016c(c3573a.m8376g());
                }
                if (C3558ab.this.f6802k) {
                    String strM8775j = c3573a.m8775j();
                    if (!TextUtils.isEmpty(strM8775j)) {
                        C3558ab.this.f6800i = strM8775j;
                        c3573a.m8373e(strM8775j);
                    }
                } else {
                    c3573a.m8373e(C3558ab.this.f6800i);
                    C3583i.m8849a().m8852a(c3573a);
                }
                abstractC3570d.mo8403a((AbstractC3570d) c3573a);
            }
        });
    }
}
