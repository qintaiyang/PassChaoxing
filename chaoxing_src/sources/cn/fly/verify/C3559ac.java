package cn.fly.verify;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import cn.com.chinatelecom.account.api.C3225a;
import cn.com.chinatelecom.account.api.CtSetting;
import cn.com.chinatelecom.account.sdk.AuthPageConfig;
import cn.com.chinatelecom.account.sdk.CtAuth;
import cn.com.chinatelecom.account.sdk.ResultListener;
import cn.com.chinatelecom.account.sdk.p072a.C3264a;
import cn.com.chinatelecom.account.sdk.p072a.C3268e;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.UIHandler;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.datatype.C3574b;
import cn.fly.verify.datatype.C3577e;
import cn.fly.verify.datatype.VerifyResult;
import cn.fly.verify.util.C3613b;
import cn.fly.verify.util.C3616e;
import cn.fly.verify.util.C3618g;
import cn.fly.verify.util.C3620i;
import cn.fly.verify.util.C3621j;
import cn.fly.verify.util.C3623l;
import java.lang.reflect.Field;
import me.leolin.shortcutbadger.impl.OPPOHomeBader;
import org.json.JSONObject;

/* renamed from: cn.fly.verify.ac */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3559ac extends AbstractC3635w {

    /* renamed from: m */
    private static C3559ac f6274m;

    /* renamed from: n */
    private boolean f6275n;

    /* renamed from: o */
    private final ResultListener f6276o = new ResultListener() { // from class: cn.fly.verify.ac.1
        @Override // cn.com.chinatelecom.account.sdk.ResultListener
        public void onResult(String str) {
            String strM8758a;
            C3634v.m9147a("getAccessToken Obtain access token result: " + str);
            C3577e c3577e = new C3577e(str);
            if (c3577e.m8813c() != 80200) {
                if (c3577e.m8813c() == 80201) {
                    C3559ac.this.f6798g.mo8402a(new VerifyException(EnumC3588m.INNER_OTHER_LOGIN));
                    if (C3583i.m8849a().m8876n()) {
                    }
                } else {
                    String strM8811b = c3577e.m8811b();
                    try {
                        C3559ac c3559ac = C3559ac.this;
                        strM8758a = C3565ai.m8758a(c3559ac.f6793b, c3559ac.f6795d, c3559ac.f6796e, c3559ac.f6797f);
                    } catch (Throwable th2) {
                        C3634v.m9148a(th2);
                        strM8758a = null;
                    }
                    if (!c3577e.m8810a() || TextUtils.isEmpty(strM8758a)) {
                        C3559ac.this.f6798g.mo8402a(new VerifyException(c3577e.m8813c(), str));
                    } else {
                        C3559ac.this.f6798g.mo8403a((AbstractC3570d) new VerifyResult(strM8811b, strM8758a, "CTCC"));
                    }
                    if (C3583i.m8849a().m8875m()) {
                    }
                }
                UIHandler.sendEmptyMessageDelayed(0, 50L, new Handler.Callback() { // from class: cn.fly.verify.ac.1.1
                    @Override // android.os.Handler.Callback
                    public boolean handleMessage(Message message) {
                        C3264a.m6044a().m6050a(C3559ac.this.f6792a, false, C3623l.m9095f());
                        C3264a.m6044a().m6051a(C3559ac.m8410d().f6276o);
                        return false;
                    }
                });
            }
            C3559ac.this.f6798g.mo8402a(new VerifyException(EnumC3588m.INNER_CANCEL_LOGIN));
            C3559ac.this.mo8396b();
            UIHandler.sendEmptyMessageDelayed(0, 50L, new Handler.Callback() { // from class: cn.fly.verify.ac.1.1
                @Override // android.os.Handler.Callback
                public boolean handleMessage(Message message) {
                    C3264a.m6044a().m6050a(C3559ac.this.f6792a, false, C3623l.m9095f());
                    C3264a.m6044a().m6051a(C3559ac.m8410d().f6276o);
                    return false;
                }
            });
        }
    };

    /* renamed from: d */
    public static C3559ac m8410d() {
        if (f6274m == null) {
            synchronized (C3559ac.class) {
                try {
                    if (f6274m == null) {
                        f6274m = new C3559ac();
                    }
                } finally {
                }
            }
        }
        return f6274m;
    }

    /* renamed from: g */
    private String m8416g() {
        String strM9022a = C3613b.m9022a("ctcache");
        if (TextUtils.isEmpty(strM9022a)) {
            return null;
        }
        try {
            String strM6089f = ((C3268e) HashonHelper.fromJson(strM9022a, C3268e.class)).m6089f();
            long jOptLong = new JSONObject(strM6089f).optJSONObject("data").optLong("expiredTime");
            int iM9021a = C3613b.m9021a("ctsubid", -1);
            String strM9022a2 = C3613b.m9022a("ctappid");
            if (jOptLong <= System.currentTimeMillis() + 10000 || C3623l.m9096g() != iM9021a) {
                return null;
            }
            if (this.f6793b.equals(strM9022a2)) {
                return strM6089f;
            }
            return null;
        } catch (Throwable th2) {
            C3634v.m9148a(th2);
            return null;
        }
    }

    /* renamed from: j */
    private void m8423j() {
        C3613b.m9023a("ctcache", (String) null);
        C3613b.m9024b("ctsubid", -1);
        C3613b.m9023a("ctappid", (String) null);
        C3634v.m9147a("clear ct cache");
    }

    /* renamed from: a */
    public C3559ac m8430a(String str, String str2) {
        if (TextUtils.isEmpty(this.f6793b)) {
            super.m9160a(str);
            this.f6793b = str;
            this.f6794c = str2;
            CtAuth.getInstance().init(this.f6792a, str, str2, C3583i.m8849a().m8877o());
        }
        return f6274m;
    }

    /* renamed from: f */
    private void m8414f() {
        try {
            if (this.f6793b.equals(C3225a.f4021a)) {
                return;
            }
            CtAuth.getInstance().init(this.f6792a, this.f6793b, this.f6794c, C3583i.m8849a().m8877o());
            C3634v.m9147a("ct rewrite config");
        } catch (Throwable th2) {
            C3634v.m9148a(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public String m8420h() {
        try {
            C3264a c3264aM6044a = C3264a.m6044a();
            Field declaredField = c3264aM6044a.getClass().getDeclaredField("b");
            declaredField.setAccessible(true);
            C3268e c3268e = (C3268e) declaredField.get(c3264aM6044a);
            String strM6089f = c3268e.m6089f();
            String strM6083c = c3268e.m6083c();
            JSONObject jSONObject = new JSONObject(strM6089f);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            jSONObjectOptJSONObject.put(OPPOHomeBader.f139275e, strM6083c);
            jSONObject.put("data", jSONObjectOptJSONObject);
            c3268e.m6090f(jSONObject.toString());
            String strFromObject = HashonHelper.fromObject(c3268e);
            C3613b.m9023a("ctcache", strFromObject);
            C3613b.m9024b("ctsubid", C3623l.m9096g());
            C3613b.m9023a("ctappid", this.f6793b);
            C3634v.m9147a("getOrigin response: " + strFromObject);
            return jSONObject.toString();
        } catch (Throwable th2) {
            C3634v.m9148a(th2);
            return null;
        }
    }

    /* renamed from: i */
    private void m8422i() throws Throwable {
        C3264a c3264aM6044a = C3264a.m6044a();
        Field declaredField = c3264aM6044a.getClass().getDeclaredField("b");
        declaredField.setAccessible(true);
        declaredField.set(c3264aM6044a, (C3268e) HashonHelper.fromJson(C3613b.m9022a("ctcache"), C3268e.class));
        C3634v.m9147a("set ct cache");
    }

    /* renamed from: k */
    private void m8426k() throws Throwable {
        Field declaredField = CtAuth.class.getDeclaredField("d");
        declaredField.setAccessible(true);
        declaredField.set(CtAuth.getInstance(), Boolean.TRUE);
        C3634v.m9147a("set ctpre");
    }

    /* renamed from: l */
    private String m8428l() {
        try {
            return C3264a.m6044a().m6056c();
        } catch (Throwable th2) {
            C3634v.m9149a(th2, "WARNING: Maybe need to upgrade CT");
            return null;
        }
    }

    @Override // cn.fly.verify.AbstractC3635w
    /* renamed from: b */
    public void mo8396b() {
        try {
            C3585k.m8878a().m8891g();
            ViewOnClickListenerC3562af.m8451a(this.f6792a).m8455a();
            CtAuth.getInstance().finishAuthActivity();
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
    }

    @Override // cn.fly.verify.AbstractC3635w
    /* renamed from: c */
    public void mo8397c() {
        try {
            C3634v.m9147a("refreshOAuthPage");
            ViewOnClickListenerC3562af.m8451a(this.f6792a).m8457c();
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
    }

    /* renamed from: e */
    public AbstractC3570d<VerifyResult> m8431e() {
        return this.f6798g;
    }

    private C3559ac() {
        C3634v.m9147a("Initialize CtccOneKeyImpl");
        this.f6800i = "CTCC";
    }

    /* renamed from: f */
    private void m8415f(final AbstractC3570d<C3556a> abstractC3570d) {
        CtSetting ctSetting = new CtSetting(3000, 2000, m9157a());
        try {
            C3596u c3596u = this.f6799h;
            if (c3596u != null) {
                c3596u.m9009a("CTCC", this.f6793b, "switch_s");
            }
            new C3618g().m9061a();
            final long jUptimeMillis = SystemClock.uptimeMillis();
            C3596u c3596u2 = this.f6799h;
            if (c3596u2 != null) {
                c3596u2.m9009a("CTCC", this.f6793b, "switch_e");
                this.f6799h.m9009a("CTCC", this.f6793b, "request_start");
            }
            this.f6801j = C3623l.m9085a(this.f6792a);
            C3616e.m9034b((C3616e.a<String>) null);
            m8414f();
            CtAuth.getInstance().requestPreLogin(ctSetting, new ResultListener() { // from class: cn.fly.verify.ac.2
                @Override // cn.com.chinatelecom.account.sdk.ResultListener
                public void onResult(String str) {
                    C3634v.m9147a("preGetAccessToken Obtain access code result: " + str);
                    try {
                        if (new JSONObject(str).optInt("result") == 0) {
                            String strM8420h = C3559ac.this.m8420h();
                            if (!TextUtils.isEmpty(strM8420h)) {
                                str = strM8420h;
                            }
                        }
                    } catch (Throwable unused) {
                    }
                    if (C3559ac.this.f6799h != null) {
                        C3559ac.this.f6799h.m9010a("CTCC", C3559ac.this.f6793b, "request_end", String.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
                    }
                    C3559ac.this.m8407a(str, (AbstractC3570d<C3556a>) abstractC3570d);
                }
            });
        } catch (Throwable th2) {
            C3634v.m9149a(th2, "ct prelogin error");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m8418g(AbstractC3570d<VerifyResult> abstractC3570d) {
        if (C3583i.m8849a().m8869g()) {
            this.f6798g = abstractC3570d;
            AuthPageConfig authPageConfigM8384b = C3557aa.m8378a().m8384b();
            Activity activityM8456b = ViewOnClickListenerC3562af.m8451a(this.f6792a).m8456b();
            if (activityM8456b == null) {
                activityM8456b = C3623l.m9094e();
            }
            C3596u c3596u = this.f6799h;
            if (c3596u != null) {
                c3596u.m9009a("CTCC", this.f6793b, "open_authpage_start");
            }
            try {
                m8423j();
                m8414f();
                CtAuth.getInstance().openAuthActivity(activityM8456b, authPageConfigM8384b, this.f6276o);
            } catch (Throwable th2) {
                C3634v.m9149a(th2, "doGetAccessToken Obtain access token exception");
                abstractC3570d.mo8402a(new VerifyException(EnumC3588m.C_ONE_KEY_OBTAIN_CT_OPERATOR_ACCESS_TOKEN_ERR));
            }
            C3618g.m9059b();
        }
    }

    @Override // cn.fly.verify.AbstractC3635w
    /* renamed from: c */
    public void mo8398c(AbstractC3570d<C3556a> abstractC3570d) {
        String strM8416g = m8416g();
        if (TextUtils.isEmpty(strM8416g)) {
            m8415f(abstractC3570d);
            return;
        }
        C3596u c3596u = this.f6799h;
        if (c3596u != null) {
            c3596u.m9009a("CTCC", this.f6793b, "upc");
        }
        try {
            m8422i();
            m8426k();
            this.f6275n = true;
        } catch (Throwable th2) {
            C3634v.m9148a(th2);
        }
        m8407a(strM8416g, abstractC3570d);
    }

    @Override // cn.fly.verify.AbstractC3635w
    /* renamed from: e */
    public void mo8400e(final AbstractC3570d<VerifyResult> abstractC3570d) {
        C3634v.m9147a("getAccessToken Start getting operator token");
        if (C3620i.m9068a() < 1 && !C3579e.m8835i().contains("simserial")) {
            if (TextUtils.isEmpty(C3621j.m9070a()) || TextUtils.equals("-1", C3621j.m9070a())) {
                C3621j.m9071a(C3616e.m9041f());
            } else if (!TextUtils.isEmpty(C3621j.m9070a()) && !C3621j.m9070a().equals(C3616e.m9041f())) {
                C3583i.m8849a().m8852a((C3556a) null);
                C3621j.m9071a(C3616e.m9041f());
            }
        }
        C3556a c3556aM8858b = C3583i.m8849a().m8858b();
        if (c3556aM8858b == null || !c3556aM8858b.m8375f(this.f6793b)) {
            C3634v.m9147a("getAccessToken No cache, invoke preGetAccessToken firstly.");
            C3596u c3596u = this.f6799h;
            if (c3596u != null) {
                c3596u.m9009a("CTCC", this.f6793b, "no_upc");
            }
            m8415f(new AbstractC3570d<C3556a>() { // from class: cn.fly.verify.ac.4
                @Override // cn.fly.verify.AbstractC3570d
                /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo8403a(C3556a c3556a) {
                    C3579e.m8824b(0);
                    C3579e.m8819a(c3556a.m8374f());
                    C3559ac.this.m8418g((AbstractC3570d<VerifyResult>) abstractC3570d);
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
        if (this.f6275n) {
            C3596u c3596u2 = this.f6799h;
            if (c3596u2 != null) {
                c3596u2.m9016c(c3556aM8858b.m8376g());
                this.f6799h.m9010a("CTCC", this.f6793b, "upc", String.valueOf(c3556aM8858b.m8374f()));
            }
            this.f6275n = false;
        }
        C3579e.m8824b(2);
        C3579e.m8819a(c3556aM8858b.m8374f());
        m8418g(abstractC3570d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8407a(String str, final AbstractC3570d<C3556a> abstractC3570d) {
        final C3574b c3574b = new C3574b(str);
        c3574b.m8364a(this.f6793b);
        c3574b.m8373e(this.f6800i);
        c3574b.m8362a(C3623l.m9096g());
        if (TextUtils.isEmpty(c3574b.m8376g())) {
            c3574b.m8371d(m8428l());
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.verify.ac.3
                @Override // android.os.Handler.Callback
                public boolean handleMessage(Message message) {
                    if (!c3574b.m8369c()) {
                        if (!C3559ac.this.f6802k) {
                            C3583i.m8849a().m8852a((C3556a) null);
                        }
                        abstractC3570d.mo8402a(new VerifyException(c3574b.m8782i(), c3574b.m8370d()));
                        return false;
                    }
                    if (!C3559ac.this.f6802k) {
                        C3583i.m8849a().m8852a(c3574b);
                    }
                    if (C3559ac.this.f6799h != null) {
                        C3559ac.this.f6799h.m9016c(c3574b.m8376g());
                    }
                    abstractC3570d.mo8403a((AbstractC3570d) c3574b);
                    return false;
                }
            });
            return;
        }
        if (!c3574b.m8369c()) {
            if (!this.f6802k) {
                C3583i.m8849a().m8852a((C3556a) null);
            }
            abstractC3570d.mo8402a(new VerifyException(c3574b.m8782i(), c3574b.m8370d()));
        } else {
            if (!this.f6802k) {
                C3583i.m8849a().m8852a(c3574b);
            }
            C3596u c3596u = this.f6799h;
            if (c3596u != null) {
                c3596u.m9016c(c3574b.m8376g());
            }
            abstractC3570d.mo8403a((AbstractC3570d<C3556a>) c3574b);
        }
    }
}
