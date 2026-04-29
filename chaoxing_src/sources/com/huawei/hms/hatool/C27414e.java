package com.huawei.hms.hatool;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.connect.common.Constants;
import java.util.HashMap;
import java.util.Map;
import l30.C37317b;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27414e {

    /* renamed from: b */
    private static C27414e f103212b;

    /* renamed from: c */
    private static Map<String, Long> f103213c = new HashMap();

    /* renamed from: a */
    private Context f103214a;

    /* renamed from: a */
    public static C27414e m110166a() {
        return m110167b();
    }

    /* renamed from: b */
    private static synchronized C27414e m110167b() {
        try {
            if (f103212b == null) {
                f103212b = new C27414e();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f103212b;
    }

    /* renamed from: b */
    private void m110168b(Context context) {
        String strM110354d = AbstractC27444o.m110354d(context);
        AbstractC27451q0.m110385a(strM110354d);
        if (!C27452q1.m110407b().m110408a()) {
            C27460v.m110474c("hmsSdk", "userManager.isUserUnlocked() == false");
            return;
        }
        String strM110158a = C27411d.m110158a(context, "global_v2", Constants.PARAM_APP_VER, "");
        C27411d.m110163b(context, "global_v2", Constants.PARAM_APP_VER, strM110354d);
        AbstractC27451q0.m110387b(strM110158a);
        if (TextUtils.isEmpty(strM110158a)) {
            C27460v.m110474c("hmsSdk", "app ver is first save!");
        } else {
            if (strM110158a.equals(strM110354d)) {
                return;
            }
            C27460v.m110474c("hmsSdk", "the appVers are different!");
            m110166a().m110174a("", "alltype", strM110158a);
        }
    }

    /* renamed from: a */
    public void m110169a(Context context) {
        this.f103214a = context;
        m110168b(context);
        C27454s.m110415c().m110420b().m110220h(AbstractC27444o.m110347a());
    }

    /* renamed from: a */
    public void m110170a(String str, int i11) {
        if (this.f103214a == null) {
            C27460v.m110478e("hmsSdk", "onReport() null context or SDK was not init.");
        } else {
            C27460v.m110474c("hmsSdk", "onReport: Before calling runtaskhandler()");
            m110174a(str, AbstractC27443n1.m110341a(i11), AbstractC27451q0.m110396g());
        }
    }

    /* renamed from: a */
    public void m110171a(String str, int i11, String str2, JSONObject jSONObject) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (2 == i11) {
            jCurrentTimeMillis = AbstractC27443n1.m110339a(C37317b.f137893b, jCurrentTimeMillis);
        }
        C27406b0.m110131c().m110132a(new C27403a0(str2, jSONObject, str, AbstractC27443n1.m110341a(i11), jCurrentTimeMillis));
    }

    /* renamed from: a */
    public void m110172a(String str, int i11, String str2, JSONObject jSONObject, long j11) {
        new C27428i1(str, AbstractC27443n1.m110341a(i11), str2, jSONObject.toString(), j11).m110257a();
    }

    /* renamed from: a */
    public void m110173a(String str, String str2) {
        if (!AbstractC27404a1.m110108a(str, str2)) {
            C27460v.m110474c("hmsSdk", "auto report is closed tag:" + str);
            return;
        }
        long jM110117j = AbstractC27404a1.m110117j(str, str2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - jM110117j <= 30000) {
            C27460v.m110479f("hmsSdk", "autoReport timeout. interval < 30s ");
            return;
        }
        C27460v.m110468a("hmsSdk", "begin to call onReport!");
        AbstractC27404a1.m110107a(str, str2, jCurrentTimeMillis);
        m110174a(str, str2, AbstractC27451q0.m110396g());
    }

    /* renamed from: a */
    public void m110174a(String str, String str2, String str3) {
        Context context = this.f103214a;
        if (context == null) {
            C27460v.m110478e("hmsSdk", "onReport() null context or SDK was not init.");
            return;
        }
        String strM110412b = C27453r0.m110412b(context);
        if (AbstractC27404a1.m110112e(str, str2) && !"WIFI".equals(strM110412b)) {
            C27460v.m110474c("hmsSdk", "strNetworkType is :" + strM110412b);
            return;
        }
        if ("unknown".equals(strM110412b) || "none".equals(strM110412b) || "2G".equals(strM110412b)) {
            C27460v.m110478e("hmsSdk", "The network is bad.");
        } else {
            C27406b0.m110131c().m110132a(new C27461v0(str, str2, str3));
        }
    }
}
