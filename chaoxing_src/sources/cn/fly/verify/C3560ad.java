package cn.fly.verify;

import android.os.SystemClock;
import android.text.TextUtils;
import cn.fly.tools.utils.ExecutorDispatcher;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.datatype.VerifyResult;
import cn.fly.verify.util.C3616e;
import cn.fly.verify.util.C3618g;
import cn.fly.verify.util.C3620i;
import cn.fly.verify.util.C3621j;
import cn.fly.verify.util.C3623l;
import com.taobao.agoo.p442a.p443a.AbstractC30272b;
import com.umeng.analytics.pro.C30761bd;
import com.unicom.online.account.shield.ResultListener;
import com.unicom.online.account.shield.UniAccountHelper;
import org.android.agoo.message.MessageService;
import org.json.JSONObject;

/* renamed from: cn.fly.verify.ad */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3560ad extends AbstractC3635w {

    /* renamed from: n */
    private static C3560ad f6287n;

    /* renamed from: m */
    public int f6288m = 10000;

    /* renamed from: o */
    private AbstractC3570d<VerifyResult> f6289o;

    /* renamed from: d */
    public static C3560ad m8436d() {
        if (f6287n == null) {
            synchronized (C3560ad.class) {
                try {
                    if (f6287n == null) {
                        f6287n = new C3560ad();
                    }
                } finally {
                }
            }
        }
        return f6287n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m8439f(final AbstractC3570d<VerifyResult> abstractC3570d) {
        C3596u c3596u = this.f6799h;
        if (c3596u != null) {
            c3596u.m9009a("CUCC", this.f6793b, "open_authpage_start");
        }
        C3561ae.m8444a().m8447a(this.f6792a, 1, C3583i.m8849a().m8875m(), C3583i.m8849a().m8876n(), new AbstractC3570d<VerifyResult>() { // from class: cn.fly.verify.ad.3
            @Override // cn.fly.verify.AbstractC3570d
            /* renamed from: a */
            public void mo8402a(VerifyException verifyException) {
                abstractC3570d.mo8402a(verifyException);
                C3618g.m9059b();
                UniAccountHelper.getInstance().clearCache();
            }

            @Override // cn.fly.verify.AbstractC3570d
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo8403a(VerifyResult verifyResult) {
                abstractC3570d.mo8403a((AbstractC3570d) verifyResult);
                C3618g.m9059b();
                UniAccountHelper.getInstance().clearCache();
            }
        });
    }

    /* renamed from: a */
    public C3560ad m8441a(String str, String str2) {
        if (TextUtils.isEmpty(this.f6793b)) {
            C3634v.m9147a("Init cucc SDK appid: " + str + ", secret: " + str2);
            super.m9160a(str);
            this.f6793b = str;
            this.f6794c = str2;
            UniAccountHelper.getInstance().init(this.f6792a, this.f6793b);
        }
        return f6287n;
    }

    @Override // cn.fly.verify.AbstractC3635w
    /* renamed from: c */
    public void mo8397c() {
        C3634v.m9147a("refreshOAuthPage");
        C3561ae.m8444a().m8449c();
    }

    /* renamed from: e */
    public AbstractC3570d<VerifyResult> m8442e() {
        return this.f6289o;
    }

    @Override // cn.fly.verify.AbstractC3635w
    /* renamed from: b */
    public void mo8396b() {
        C3561ae.m8444a().m8448b();
    }

    @Override // cn.fly.verify.AbstractC3635w
    /* renamed from: c */
    public void mo8398c(final AbstractC3570d<C3556a> abstractC3570d) {
        C3634v.m9147a(getClass() + "preGetAccessToken ");
        try {
            C3556a c3556aM8858b = C3583i.m8849a().m8858b();
            if (c3556aM8858b != null && !c3556aM8858b.m8375f(this.f6793b)) {
                UniAccountHelper.getInstance().clearCache();
            }
            C3596u c3596u = this.f6799h;
            if (c3596u != null) {
                c3596u.m9009a("CUCC", this.f6793b, "switch_s");
            }
            new C3618g().m9061a();
            final long jUptimeMillis = SystemClock.uptimeMillis();
            C3596u c3596u2 = this.f6799h;
            if (c3596u2 != null) {
                c3596u2.m9009a("CUCC", this.f6793b, "switch_e");
                this.f6799h.m9009a("CUCC", this.f6793b, "request_start");
            }
            this.f6801j = C3623l.m9085a(this.f6792a);
            C3616e.m9034b((C3616e.a<String>) null);
            UniAccountHelper.getInstance().cuGetToken(m9157a(), new ResultListener() { // from class: cn.fly.verify.ad.1
                @Override // com.unicom.online.account.shield.ResultListener
                public void onResult(final String str) {
                    C3623l.m9083a(new ExecutorDispatcher.SafeRunnable() { // from class: cn.fly.verify.ad.1.1
                        @Override // cn.fly.tools.utils.ExecutorDispatcher.SafeRunnable
                        public void safeRun() {
                            int i11;
                            try {
                                if (C3560ad.this.f6799h != null) {
                                    C3560ad.this.f6799h.m9010a("CUCC", C3560ad.this.f6793b, "request_end", String.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
                                }
                                C3634v.m9147a(str);
                                JSONObject jSONObject = new JSONObject(str);
                                String strOptString = jSONObject.optString(AbstractC30272b.JSON_ERRORCODE);
                                boolean zEquals = MessageService.MSG_DB_COMPLETE.equals(strOptString);
                                if (zEquals) {
                                    String strOptString2 = jSONObject.optString("resultData");
                                    boolean zIsEmpty = TextUtils.isEmpty(strOptString2);
                                    boolean z11 = !zIsEmpty;
                                    if (!zIsEmpty) {
                                        JSONObject jSONObject2 = new JSONObject(strOptString2);
                                        String strOptString3 = jSONObject2.optString("fakeMobile");
                                        long jOptLong = jSONObject2.optLong(C30761bd.f117863b);
                                        String strOptString4 = jSONObject2.optString("accessCode");
                                        C3556a c3556a = new C3556a(str);
                                        c3556a.m8364a(C3560ad.this.f6793b);
                                        c3556a.m8373e(C3560ad.this.f6800i);
                                        c3556a.m8371d(strOptString3);
                                        c3556a.m8368c(strOptString4);
                                        c3556a.m8363a(jOptLong);
                                        c3556a.m8362a(C3623l.m9096g());
                                        if (!C3560ad.this.f6802k) {
                                            C3583i.m8849a().m8852a(c3556a);
                                        }
                                        if (C3560ad.this.f6799h != null) {
                                            C3560ad.this.f6799h.m9016c(strOptString3);
                                        }
                                        abstractC3570d.mo8403a((AbstractC3570d) c3556a);
                                    }
                                    zEquals = z11;
                                }
                                if (!zEquals) {
                                    if (!C3560ad.this.f6802k) {
                                        C3583i.m8849a().m8852a((C3556a) null);
                                    }
                                    try {
                                        i11 = Integer.parseInt(strOptString);
                                    } catch (Throwable unused) {
                                        i11 = 0;
                                    }
                                    abstractC3570d.mo8402a(new VerifyException(i11, str));
                                }
                            } catch (Throwable th2) {
                                C3583i.m8849a().m8852a((C3556a) null);
                                abstractC3570d.mo8402a(new VerifyException(EnumC3588m.INNER_OTHER_EXCEPTION_ERR.m8920a(), C3623l.m9082a(th2)));
                            }
                            try {
                                UniAccountHelper.getInstance().releaseNetwork();
                            } catch (Throwable th3) {
                                C3634v.m9149a(th3, "release mobile net error");
                            }
                        }

                        @Override // cn.fly.tools.utils.ExecutorDispatcher.SafeRunnable
                        public void handleException(Throwable th2) {
                            C3583i.m8849a().m8852a((C3556a) null);
                            abstractC3570d.mo8402a(new VerifyException(EnumC3588m.INNER_OTHER_EXCEPTION_ERR.m8920a(), C3623l.m9082a(th2)));
                        }
                    });
                }
            });
        } catch (Throwable th2) {
            C3634v.m9149a(th2, "CU login error");
        }
    }

    private C3560ad() {
        this.f6800i = "CUCC";
        try {
            if (C3583i.m8849a().m8877o()) {
                UniAccountHelper.getInstance().setLogEnable(true);
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        C3634v.m9147a("Initialize CuccOneKeyImpl");
    }

    @Override // cn.fly.verify.AbstractC3635w
    /* renamed from: e */
    public void mo8400e(final AbstractC3570d<VerifyResult> abstractC3570d) {
        C3634v.m9147a(getClass() + "getAccessToken ");
        this.f6289o = abstractC3570d;
        if (C3620i.m9068a() < 1 && !C3579e.m8835i().contains("simserial")) {
            if (TextUtils.isEmpty(C3621j.m9070a())) {
                C3621j.m9071a(C3616e.m9041f());
            } else if (!TextUtils.isEmpty(C3621j.m9070a()) && !C3621j.m9070a().equals(C3616e.m9041f())) {
                C3583i.m8849a().m8852a((C3556a) null);
                C3621j.m9071a(C3616e.m9041f());
            }
        }
        C3556a c3556aM8858b = C3583i.m8849a().m8858b();
        if (c3556aM8858b == null || !c3556aM8858b.m8375f(this.f6793b)) {
            C3634v.m9147a("getAccessToken No cache, invoke preGetAccessToken firstly.");
            C3634v.m9147a("getAccessToken No cache, invoke preGetAccessToken firstly.");
            C3596u c3596u = this.f6799h;
            if (c3596u != null) {
                c3596u.m9009a("CUCC", this.f6793b, "no_upc");
            }
            mo8398c(new AbstractC3570d<C3556a>() { // from class: cn.fly.verify.ad.2
                @Override // cn.fly.verify.AbstractC3570d
                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo8403a(C3556a c3556a) {
                    C3579e.m8824b(0);
                    C3579e.m8819a(c3556a.m8374f());
                    C3560ad.this.m8439f((AbstractC3570d<VerifyResult>) abstractC3570d);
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
        C3596u c3596u2 = this.f6799h;
        if (c3596u2 != null) {
            c3596u2.m9016c(c3556aM8858b.m8376g());
            this.f6799h.m9010a("CUCC", this.f6793b, "upc", String.valueOf(c3556aM8858b.m8374f()));
        }
        C3579e.m8824b(2);
        C3579e.m8819a(c3556aM8858b.m8374f());
        m8439f(abstractC3570d);
    }
}
