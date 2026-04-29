package cn.fly.verify;

import android.os.SystemClock;
import android.text.TextUtils;
import cn.fly.tools.utils.ExecutorDispatcher;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.datatype.VerifyResult;
import cn.fly.verify.util.C3100e;
import cn.fly.verify.util.C3102g;
import cn.fly.verify.util.C3104i;
import cn.fly.verify.util.C3105j;
import cn.fly.verify.util.C3107l;
import com.unicom.online.account.shield.ResultListener;
import com.unicom.online.account.shield.UniAccountHelper;
import org.json.JSONObject;

/* renamed from: cn.fly.verify.ad */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3044ad extends AbstractC3119w {

    /* renamed from: n */
    private static C3044ad f4580n;

    /* renamed from: m */
    public int f4581m = 10000;

    /* renamed from: o */
    private AbstractC3054d<VerifyResult> f4582o;

    /* renamed from: d */
    public static C3044ad m5145d() {
        if (f4580n == null) {
            synchronized (C3044ad.class) {
                try {
                    if (f4580n == null) {
                        f4580n = new C3044ad();
                    }
                } finally {
                }
            }
        }
        return f4580n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m5148f(final AbstractC3054d<VerifyResult> abstractC3054d) {
        C3080u c3080u = this.f5092h;
        if (c3080u != null) {
            c3080u.m5718a("CUCC", this.f5086b, "open_authpage_start");
        }
        C3045ae.m5153a().m5156a(this.f5085a, 1, C3067i.m5558a().m5584m(), C3067i.m5558a().m5585n(), new AbstractC3054d<VerifyResult>() { // from class: cn.fly.verify.ad.3
            @Override // cn.fly.verify.AbstractC3054d
            /* renamed from: a */
            public void mo5111a(VerifyException verifyException) {
                abstractC3054d.mo5111a(verifyException);
                C3102g.m5768b();
                UniAccountHelper.getInstance().clearCache();
            }

            @Override // cn.fly.verify.AbstractC3054d
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo5112a(VerifyResult verifyResult) {
                abstractC3054d.mo5112a((AbstractC3054d) verifyResult);
                C3102g.m5768b();
                UniAccountHelper.getInstance().clearCache();
            }
        });
    }

    /* renamed from: a */
    public C3044ad m5150a(String str, String str2) {
        if (TextUtils.isEmpty(this.f5086b)) {
            C3118v.m5856a("Init cucc SDK appid: " + str + ", secret: " + str2);
            super.m5869a(str);
            this.f5086b = str;
            this.f5087c = str2;
            UniAccountHelper.getInstance().init(this.f5085a, this.f5086b);
        }
        return f4580n;
    }

    @Override // cn.fly.verify.AbstractC3119w
    /* renamed from: c */
    public void mo5106c() {
        C3118v.m5856a("refreshOAuthPage");
        C3045ae.m5153a().m5158c();
    }

    /* renamed from: e */
    public AbstractC3054d<VerifyResult> m5151e() {
        return this.f4582o;
    }

    @Override // cn.fly.verify.AbstractC3119w
    /* renamed from: b */
    public void mo5105b() {
        C3045ae.m5153a().m5157b();
    }

    @Override // cn.fly.verify.AbstractC3119w
    /* renamed from: c */
    public void mo5107c(final AbstractC3054d<C3040a> abstractC3054d) {
        C3118v.m5856a(getClass() + "preGetAccessToken ");
        try {
            C3040a c3040aM5567b = C3067i.m5558a().m5567b();
            if (c3040aM5567b != null && !c3040aM5567b.m5084f(this.f5086b)) {
                UniAccountHelper.getInstance().clearCache();
            }
            C3080u c3080u = this.f5092h;
            if (c3080u != null) {
                c3080u.m5718a("CUCC", this.f5086b, "switch_s");
            }
            new C3102g().m5770a();
            final long jUptimeMillis = SystemClock.uptimeMillis();
            C3080u c3080u2 = this.f5092h;
            if (c3080u2 != null) {
                c3080u2.m5718a("CUCC", this.f5086b, "switch_e");
                this.f5092h.m5718a("CUCC", this.f5086b, "request_start");
            }
            this.f5094j = C3107l.m5794a(this.f5085a);
            C3100e.m5743b((C3100e.a<String>) null);
            UniAccountHelper.getInstance().cuGetToken(m5866a(), new ResultListener() { // from class: cn.fly.verify.ad.1
                public void onResult(final String str) {
                    C3107l.m5792a(new ExecutorDispatcher.SafeRunnable() { // from class: cn.fly.verify.ad.1.1
                        @Override // cn.fly.tools.utils.ExecutorDispatcher.SafeRunnable
                        public void safeRun() {
                            int i9;
                            try {
                                if (C3044ad.this.f5092h != null) {
                                    C3044ad.this.f5092h.m5719a("CUCC", C3044ad.this.f5086b, "request_end", String.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
                                }
                                C3118v.m5856a(str);
                                JSONObject jSONObject = new JSONObject(str);
                                String strOptString = jSONObject.optString("resultCode");
                                boolean zEquals = "100".equals(strOptString);
                                if (zEquals) {
                                    String strOptString2 = jSONObject.optString("resultData");
                                    boolean zIsEmpty = TextUtils.isEmpty(strOptString2);
                                    boolean z9 = !zIsEmpty;
                                    if (!zIsEmpty) {
                                        JSONObject jSONObject2 = new JSONObject(strOptString2);
                                        String strOptString3 = jSONObject2.optString("fakeMobile");
                                        long jOptLong = jSONObject2.optLong("exp");
                                        String strOptString4 = jSONObject2.optString("accessCode");
                                        C3040a c3040a = new C3040a(str);
                                        c3040a.m5073a(C3044ad.this.f5086b);
                                        c3040a.m5082e(C3044ad.this.f5093i);
                                        c3040a.m5080d(strOptString3);
                                        c3040a.m5077c(strOptString4);
                                        c3040a.m5072a(jOptLong);
                                        c3040a.m5071a(C3107l.m5805g());
                                        if (!C3044ad.this.f5095k) {
                                            C3067i.m5558a().m5561a(c3040a);
                                        }
                                        if (C3044ad.this.f5092h != null) {
                                            C3044ad.this.f5092h.m5725c(strOptString3);
                                        }
                                        abstractC3054d.mo5112a((AbstractC3054d) c3040a);
                                    }
                                    zEquals = z9;
                                }
                                if (!zEquals) {
                                    if (!C3044ad.this.f5095k) {
                                        C3067i.m5558a().m5561a((C3040a) null);
                                    }
                                    try {
                                        i9 = Integer.parseInt(strOptString);
                                    } catch (Throwable unused) {
                                        i9 = 0;
                                    }
                                    abstractC3054d.mo5111a(new VerifyException(i9, str));
                                }
                            } catch (Throwable th) {
                                C3067i.m5558a().m5561a((C3040a) null);
                                abstractC3054d.mo5111a(new VerifyException(EnumC3072m.INNER_OTHER_EXCEPTION_ERR.m5629a(), C3107l.m5791a(th)));
                            }
                            try {
                                UniAccountHelper.getInstance().releaseNetwork();
                            } catch (Throwable th2) {
                                C3118v.m5858a(th2, "release mobile net error");
                            }
                        }

                        @Override // cn.fly.tools.utils.ExecutorDispatcher.SafeRunnable
                        public void handleException(Throwable th) {
                            C3067i.m5558a().m5561a((C3040a) null);
                            abstractC3054d.mo5111a(new VerifyException(EnumC3072m.INNER_OTHER_EXCEPTION_ERR.m5629a(), C3107l.m5791a(th)));
                        }
                    });
                }
            });
        } catch (Throwable th) {
            C3118v.m5858a(th, "CU login error");
        }
    }

    private C3044ad() {
        this.f5093i = "CUCC";
        try {
            if (C3067i.m5558a().m5586o()) {
                UniAccountHelper.getInstance().setLogEnable(true);
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        C3118v.m5856a("Initialize CuccOneKeyImpl");
    }

    @Override // cn.fly.verify.AbstractC3119w
    /* renamed from: e */
    public void mo5109e(final AbstractC3054d<VerifyResult> abstractC3054d) {
        C3118v.m5856a(getClass() + "getAccessToken ");
        this.f4582o = abstractC3054d;
        if (C3104i.m5777a() < 1 && !C3063e.m5544i().contains("simserial")) {
            if (TextUtils.isEmpty(C3105j.m5779a())) {
                C3105j.m5780a(C3100e.m5750f());
            } else if (!TextUtils.isEmpty(C3105j.m5779a()) && !C3105j.m5779a().equals(C3100e.m5750f())) {
                C3067i.m5558a().m5561a((C3040a) null);
                C3105j.m5780a(C3100e.m5750f());
            }
        }
        C3040a c3040aM5567b = C3067i.m5558a().m5567b();
        if (c3040aM5567b == null || !c3040aM5567b.m5084f(this.f5086b)) {
            C3118v.m5856a("getAccessToken No cache, invoke preGetAccessToken firstly.");
            C3118v.m5856a("getAccessToken No cache, invoke preGetAccessToken firstly.");
            C3080u c3080u = this.f5092h;
            if (c3080u != null) {
                c3080u.m5718a("CUCC", this.f5086b, "no_upc");
            }
            mo5107c(new AbstractC3054d<C3040a>() { // from class: cn.fly.verify.ad.2
                @Override // cn.fly.verify.AbstractC3054d
                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo5112a(C3040a c3040a) {
                    C3063e.m5533b(0);
                    C3063e.m5528a(c3040a.m5083f());
                    C3044ad.this.m5148f((AbstractC3054d<VerifyResult>) abstractC3054d);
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
        C3080u c3080u2 = this.f5092h;
        if (c3080u2 != null) {
            c3080u2.m5725c(c3040aM5567b.m5085g());
            this.f5092h.m5719a("CUCC", this.f5086b, "upc", String.valueOf(c3040aM5567b.m5083f()));
        }
        C3063e.m5533b(2);
        C3063e.m5528a(c3040aM5567b.m5083f());
        m5148f(abstractC3054d);
    }
}
