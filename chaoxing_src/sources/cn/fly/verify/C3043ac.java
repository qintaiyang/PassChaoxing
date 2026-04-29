package cn.fly.verify;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import cn.bingoogolapple.swipebacklayout.C2706d;
import cn.com.chinatelecom.account.api.C2712a;
import cn.com.chinatelecom.account.api.CtSetting;
import cn.com.chinatelecom.account.sdk.AuthPageConfig;
import cn.com.chinatelecom.account.sdk.CtAuth;
import cn.com.chinatelecom.account.sdk.ResultListener;
import cn.com.chinatelecom.account.sdk.p039a.C2751a;
import cn.com.chinatelecom.account.sdk.p039a.C2755e;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.UIHandler;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.datatype.C3058b;
import cn.fly.verify.datatype.C3061e;
import cn.fly.verify.datatype.VerifyResult;
import cn.fly.verify.util.C3097b;
import cn.fly.verify.util.C3100e;
import cn.fly.verify.util.C3102g;
import cn.fly.verify.util.C3104i;
import cn.fly.verify.util.C3105j;
import cn.fly.verify.util.C3107l;
import java.lang.reflect.Field;
import org.json.JSONObject;
import p234i2.AbstractC6021e;
import p284n2.C6276i;

/* renamed from: cn.fly.verify.ac */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3043ac extends AbstractC3119w {

    /* renamed from: m */
    private static C3043ac f4567m;

    /* renamed from: n */
    private boolean f4568n;

    /* renamed from: o */
    private final ResultListener f4569o = new ResultListener() { // from class: cn.fly.verify.ac.1
        @Override // cn.com.chinatelecom.account.sdk.ResultListener
        public void onResult(String str) {
            String strM5467a;
            C3118v.m5856a("getAccessToken Obtain access token result: " + str);
            C3061e c3061e = new C3061e(str);
            if (c3061e.m5522c() != 80200) {
                if (c3061e.m5522c() == 80201) {
                    C3043ac.this.f5091g.mo5111a(new VerifyException(EnumC3072m.INNER_OTHER_LOGIN));
                    if (C3067i.m5558a().m5585n()) {
                    }
                } else {
                    String strM5520b = c3061e.m5520b();
                    try {
                        C3043ac c3043ac = C3043ac.this;
                        strM5467a = C3049ai.m5467a(c3043ac.f5086b, c3043ac.f5088d, c3043ac.f5089e, c3043ac.f5090f);
                    } catch (Throwable th) {
                        C3118v.m5857a(th);
                        strM5467a = null;
                    }
                    if (!c3061e.m5519a() || TextUtils.isEmpty(strM5467a)) {
                        C3043ac.this.f5091g.mo5111a(new VerifyException(c3061e.m5522c(), str));
                    } else {
                        C3043ac.this.f5091g.mo5112a((AbstractC3054d) new VerifyResult(strM5520b, strM5467a, "CTCC"));
                    }
                    if (C3067i.m5558a().m5584m()) {
                    }
                }
                UIHandler.sendEmptyMessageDelayed(0, 50L, new Handler.Callback() { // from class: cn.fly.verify.ac.1.1
                    @Override // android.os.Handler.Callback
                    public boolean handleMessage(Message message) {
                        C2751a.m2753a().m2759a(C3043ac.this.f5085a, false, C3107l.m5804f());
                        C2751a.m2753a().m2760a(C3043ac.m5119d().f4569o);
                        return false;
                    }
                });
            }
            C3043ac.this.f5091g.mo5111a(new VerifyException(EnumC3072m.INNER_CANCEL_LOGIN));
            C3043ac.this.mo5105b();
            UIHandler.sendEmptyMessageDelayed(0, 50L, new Handler.Callback() { // from class: cn.fly.verify.ac.1.1
                @Override // android.os.Handler.Callback
                public boolean handleMessage(Message message) {
                    C2751a.m2753a().m2759a(C3043ac.this.f5085a, false, C3107l.m5804f());
                    C2751a.m2753a().m2760a(C3043ac.m5119d().f4569o);
                    return false;
                }
            });
        }
    };

    /* renamed from: d */
    public static C3043ac m5119d() {
        if (f4567m == null) {
            synchronized (C3043ac.class) {
                try {
                    if (f4567m == null) {
                        f4567m = new C3043ac();
                    }
                } finally {
                }
            }
        }
        return f4567m;
    }

    /* renamed from: g */
    private String m5125g() {
        String strM5731a = C3097b.m5731a("ctcache");
        if (TextUtils.isEmpty(strM5731a)) {
            return null;
        }
        try {
            String strM2798f = ((C2755e) HashonHelper.fromJson(strM5731a, C2755e.class)).m2798f();
            long jOptLong = new JSONObject(strM2798f).optJSONObject(AbstractC6021e.f18737m).optLong("expiredTime");
            int iM5730a = C3097b.m5730a("ctsubid", -1);
            String strM5731a2 = C3097b.m5731a("ctappid");
            if (jOptLong <= System.currentTimeMillis() + 10000 || C3107l.m5805g() != iM5730a) {
                return null;
            }
            if (this.f5086b.equals(strM5731a2)) {
                return strM2798f;
            }
            return null;
        } catch (Throwable th) {
            C3118v.m5857a(th);
            return null;
        }
    }

    /* renamed from: j */
    private void m5132j() {
        C3097b.m5732a("ctcache", (String) null);
        C3097b.m5733b("ctsubid", -1);
        C3097b.m5732a("ctappid", (String) null);
        C3118v.m5856a("clear ct cache");
    }

    /* renamed from: a */
    public C3043ac m5139a(String str, String str2) {
        if (TextUtils.isEmpty(this.f5086b)) {
            super.m5869a(str);
            this.f5086b = str;
            this.f5087c = str2;
            CtAuth.getInstance().init(this.f5085a, str, str2, C3067i.m5558a().m5586o());
        }
        return f4567m;
    }

    /* renamed from: f */
    private void m5123f() {
        try {
            if (this.f5086b.equals(C2712a.f2320a)) {
                return;
            }
            CtAuth.getInstance().init(this.f5085a, this.f5086b, this.f5087c, C3067i.m5558a().m5586o());
            C3118v.m5856a("ct rewrite config");
        } catch (Throwable th) {
            C3118v.m5857a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public String m5129h() {
        try {
            C2751a c2751aM2753a = C2751a.m2753a();
            Field declaredField = c2751aM2753a.getClass().getDeclaredField("b");
            declaredField.setAccessible(true);
            C2755e c2755e = (C2755e) declaredField.get(c2751aM2753a);
            String strM2798f = c2755e.m2798f();
            String strM2792c = c2755e.m2792c();
            JSONObject jSONObject = new JSONObject(strM2798f);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(AbstractC6021e.f18737m);
            jSONObjectOptJSONObject.put("number", strM2792c);
            jSONObject.put(AbstractC6021e.f18737m, jSONObjectOptJSONObject);
            c2755e.m2799f(jSONObject.toString());
            String strFromObject = HashonHelper.fromObject(c2755e);
            C3097b.m5732a("ctcache", strFromObject);
            C3097b.m5733b("ctsubid", C3107l.m5805g());
            C3097b.m5732a("ctappid", this.f5086b);
            C3118v.m5856a("getOrigin response: " + strFromObject);
            return jSONObject.toString();
        } catch (Throwable th) {
            C3118v.m5857a(th);
            return null;
        }
    }

    /* renamed from: i */
    private void m5131i() throws Throwable {
        C2751a c2751aM2753a = C2751a.m2753a();
        Field declaredField = c2751aM2753a.getClass().getDeclaredField("b");
        declaredField.setAccessible(true);
        declaredField.set(c2751aM2753a, (C2755e) HashonHelper.fromJson(C3097b.m5731a("ctcache"), C2755e.class));
        C3118v.m5856a("set ct cache");
    }

    /* renamed from: k */
    private void m5135k() throws Throwable {
        Field declaredField = CtAuth.class.getDeclaredField(C2706d.f2295l);
        declaredField.setAccessible(true);
        declaredField.set(CtAuth.getInstance(), Boolean.TRUE);
        C3118v.m5856a("set ctpre");
    }

    /* renamed from: l */
    private String m5137l() {
        try {
            return C2751a.m2753a().m2765c();
        } catch (Throwable th) {
            C3118v.m5858a(th, "WARNING: Maybe need to upgrade CT");
            return null;
        }
    }

    @Override // cn.fly.verify.AbstractC3119w
    /* renamed from: b */
    public void mo5105b() {
        try {
            C3069k.m5587a().m5600g();
            ViewOnClickListenerC3046af.m5160a(this.f5085a).m5164a();
            CtAuth.getInstance().finishAuthActivity();
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
    }

    @Override // cn.fly.verify.AbstractC3119w
    /* renamed from: c */
    public void mo5106c() {
        try {
            C3118v.m5856a("refreshOAuthPage");
            ViewOnClickListenerC3046af.m5160a(this.f5085a).m5166c();
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
    }

    /* renamed from: e */
    public AbstractC3054d<VerifyResult> m5140e() {
        return this.f5091g;
    }

    private C3043ac() {
        C3118v.m5856a("Initialize CtccOneKeyImpl");
        this.f5093i = "CTCC";
    }

    /* renamed from: f */
    private void m5124f(final AbstractC3054d<C3040a> abstractC3054d) {
        CtSetting ctSetting = new CtSetting(3000, 2000, m5866a());
        try {
            C3080u c3080u = this.f5092h;
            if (c3080u != null) {
                c3080u.m5718a("CTCC", this.f5086b, "switch_s");
            }
            new C3102g().m5770a();
            final long jUptimeMillis = SystemClock.uptimeMillis();
            C3080u c3080u2 = this.f5092h;
            if (c3080u2 != null) {
                c3080u2.m5718a("CTCC", this.f5086b, "switch_e");
                this.f5092h.m5718a("CTCC", this.f5086b, "request_start");
            }
            this.f5094j = C3107l.m5794a(this.f5085a);
            C3100e.m5743b((C3100e.a<String>) null);
            m5123f();
            CtAuth.getInstance().requestPreLogin(ctSetting, new ResultListener() { // from class: cn.fly.verify.ac.2
                @Override // cn.com.chinatelecom.account.sdk.ResultListener
                public void onResult(String str) {
                    C3118v.m5856a("preGetAccessToken Obtain access code result: " + str);
                    try {
                        if (new JSONObject(str).optInt(C6276i.f19320c) == 0) {
                            String strM5129h = C3043ac.this.m5129h();
                            if (!TextUtils.isEmpty(strM5129h)) {
                                str = strM5129h;
                            }
                        }
                    } catch (Throwable unused) {
                    }
                    if (C3043ac.this.f5092h != null) {
                        C3043ac.this.f5092h.m5719a("CTCC", C3043ac.this.f5086b, "request_end", String.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
                    }
                    C3043ac.this.m5116a(str, (AbstractC3054d<C3040a>) abstractC3054d);
                }
            });
        } catch (Throwable th) {
            C3118v.m5858a(th, "ct prelogin error");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m5127g(AbstractC3054d<VerifyResult> abstractC3054d) {
        if (C3067i.m5558a().m5578g()) {
            this.f5091g = abstractC3054d;
            AuthPageConfig authPageConfigM5093b = C3041aa.m5087a().m5093b();
            Activity activityM5165b = ViewOnClickListenerC3046af.m5160a(this.f5085a).m5165b();
            if (activityM5165b == null) {
                activityM5165b = C3107l.m5803e();
            }
            C3080u c3080u = this.f5092h;
            if (c3080u != null) {
                c3080u.m5718a("CTCC", this.f5086b, "open_authpage_start");
            }
            try {
                m5132j();
                m5123f();
                CtAuth.getInstance().openAuthActivity(activityM5165b, authPageConfigM5093b, this.f4569o);
            } catch (Throwable th) {
                C3118v.m5858a(th, "doGetAccessToken Obtain access token exception");
                abstractC3054d.mo5111a(new VerifyException(EnumC3072m.C_ONE_KEY_OBTAIN_CT_OPERATOR_ACCESS_TOKEN_ERR));
            }
            C3102g.m5768b();
        }
    }

    @Override // cn.fly.verify.AbstractC3119w
    /* renamed from: c */
    public void mo5107c(AbstractC3054d<C3040a> abstractC3054d) {
        String strM5125g = m5125g();
        if (TextUtils.isEmpty(strM5125g)) {
            m5124f(abstractC3054d);
            return;
        }
        C3080u c3080u = this.f5092h;
        if (c3080u != null) {
            c3080u.m5718a("CTCC", this.f5086b, "upc");
        }
        try {
            m5131i();
            m5135k();
            this.f4568n = true;
        } catch (Throwable th) {
            C3118v.m5857a(th);
        }
        m5116a(strM5125g, abstractC3054d);
    }

    @Override // cn.fly.verify.AbstractC3119w
    /* renamed from: e */
    public void mo5109e(final AbstractC3054d<VerifyResult> abstractC3054d) {
        C3118v.m5856a("getAccessToken Start getting operator token");
        if (C3104i.m5777a() < 1 && !C3063e.m5544i().contains("simserial")) {
            if (TextUtils.isEmpty(C3105j.m5779a()) || TextUtils.equals("-1", C3105j.m5779a())) {
                C3105j.m5780a(C3100e.m5750f());
            } else if (!TextUtils.isEmpty(C3105j.m5779a()) && !C3105j.m5779a().equals(C3100e.m5750f())) {
                C3067i.m5558a().m5561a((C3040a) null);
                C3105j.m5780a(C3100e.m5750f());
            }
        }
        C3040a c3040aM5567b = C3067i.m5558a().m5567b();
        if (c3040aM5567b == null || !c3040aM5567b.m5084f(this.f5086b)) {
            C3118v.m5856a("getAccessToken No cache, invoke preGetAccessToken firstly.");
            C3080u c3080u = this.f5092h;
            if (c3080u != null) {
                c3080u.m5718a("CTCC", this.f5086b, "no_upc");
            }
            m5124f(new AbstractC3054d<C3040a>() { // from class: cn.fly.verify.ac.4
                @Override // cn.fly.verify.AbstractC3054d
                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo5112a(C3040a c3040a) {
                    C3063e.m5533b(0);
                    C3063e.m5528a(c3040a.m5083f());
                    C3043ac.this.m5127g((AbstractC3054d<VerifyResult>) abstractC3054d);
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
        if (this.f4568n) {
            C3080u c3080u2 = this.f5092h;
            if (c3080u2 != null) {
                c3080u2.m5725c(c3040aM5567b.m5085g());
                this.f5092h.m5719a("CTCC", this.f5086b, "upc", String.valueOf(c3040aM5567b.m5083f()));
            }
            this.f4568n = false;
        }
        C3063e.m5533b(2);
        C3063e.m5528a(c3040aM5567b.m5083f());
        m5127g(abstractC3054d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m5116a(String str, final AbstractC3054d<C3040a> abstractC3054d) {
        final C3058b c3058b = new C3058b(str);
        c3058b.m5073a(this.f5086b);
        c3058b.m5082e(this.f5093i);
        c3058b.m5071a(C3107l.m5805g());
        if (TextUtils.isEmpty(c3058b.m5085g())) {
            c3058b.m5080d(m5137l());
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.ac.3
                @Override // android.os.Handler.Callback
                public boolean handleMessage(Message message) {
                    if (!c3058b.m5078c()) {
                        if (!C3043ac.this.f5095k) {
                            C3067i.m5558a().m5561a((C3040a) null);
                        }
                        abstractC3054d.mo5111a(new VerifyException(c3058b.m5491i(), c3058b.m5079d()));
                        return false;
                    }
                    if (!C3043ac.this.f5095k) {
                        C3067i.m5558a().m5561a(c3058b);
                    }
                    if (C3043ac.this.f5092h != null) {
                        C3043ac.this.f5092h.m5725c(c3058b.m5085g());
                    }
                    abstractC3054d.mo5112a((AbstractC3054d) c3058b);
                    return false;
                }
            });
            return;
        }
        if (!c3058b.m5078c()) {
            if (!this.f5095k) {
                C3067i.m5558a().m5561a((C3040a) null);
            }
            abstractC3054d.mo5111a(new VerifyException(c3058b.m5491i(), c3058b.m5079d()));
        } else {
            if (!this.f5095k) {
                C3067i.m5558a().m5561a(c3058b);
            }
            C3080u c3080u = this.f5092h;
            if (c3080u != null) {
                c3080u.m5725c(c3058b.m5085g());
            }
            abstractC3054d.mo5112a((AbstractC3054d<C3040a>) c3058b);
        }
    }
}
