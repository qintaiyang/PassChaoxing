package com.huawei.hms.hatool;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.huawei.secure.android.common.encrypt.hash.SHA;
import com.xiaomi.mipush.sdk.Constants;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27429j {

    /* renamed from: b */
    private static C27429j f103257b;

    /* renamed from: a */
    private Context f103258a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.hatool.j$a */
    public static class a extends AbstractC27415e0 {

        /* renamed from: a */
        String f103259a;

        /* renamed from: b */
        String f103260b;

        @Override // com.huawei.hms.hatool.AbstractC27415e0
        /* renamed from: a */
        public String mo110180a() {
            return AbstractC27468z.m110513d(this.f103259a, this.f103260b);
        }

        @Override // com.huawei.hms.hatool.AbstractC27415e0
        /* renamed from: a */
        public String mo110181a(String str) {
            return SHA.sha256Encrypt(str);
        }

        @Override // com.huawei.hms.hatool.AbstractC27415e0
        /* renamed from: b */
        public String mo110182b() {
            return AbstractC27468z.m110516g(this.f103259a, this.f103260b);
        }

        @Override // com.huawei.hms.hatool.AbstractC27415e0
        /* renamed from: c */
        public String mo110183c() {
            return AbstractC27468z.m110519j(this.f103259a, this.f103260b);
        }

        @Override // com.huawei.hms.hatool.AbstractC27415e0
        /* renamed from: d */
        public int mo110184d() {
            return (AbstractC27468z.m110520k(this.f103259a, this.f103260b) ? 4 : 0) | (AbstractC27468z.m110514e(this.f103259a, this.f103260b) ? 2 : 0) | (AbstractC27468z.m110517h(this.f103259a, this.f103260b) ? 1 : 0);
        }

        public a(String str, String str2) {
            this.f103259a = str;
            this.f103260b = str2;
        }
    }

    /* renamed from: a */
    public static C27429j m110258a() {
        C27429j c27429j;
        synchronized (C27429j.class) {
            try {
                if (f103257b == null) {
                    f103257b = new C27429j();
                }
                c27429j = f103257b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c27429j;
    }

    /* renamed from: a */
    public String m110259a(String str, String str2) {
        return AbstractC27427i0.m110253a(this.f103258a, str, str2);
    }

    /* renamed from: b */
    public String m110262b(String str, String str2) {
        return AbstractC27427i0.m110254b(this.f103258a, str, str2);
    }

    /* renamed from: c */
    public C27426i m110263c(String str, String str2) {
        return new a(str, str2).m110179a(this.f103258a);
    }

    /* renamed from: a */
    public String m110260a(boolean z11) {
        if (!z11) {
            return "";
        }
        String strM110392e = AbstractC27451q0.m110392e();
        if (TextUtils.isEmpty(strM110392e)) {
            strM110392e = C27411d.m110158a(this.f103258a, "global_v2", "uuid", "");
            if (TextUtils.isEmpty(strM110392e)) {
                strM110392e = UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
                C27411d.m110163b(this.f103258a, "global_v2", "uuid", strM110392e);
            }
            AbstractC27451q0.m110399h(strM110392e);
        }
        return strM110392e;
    }

    /* renamed from: d */
    public String m110264d(String str, String str2) {
        return AbstractC27419f1.m110195b(str, str2);
    }

    /* renamed from: e */
    public Pair<String, String> m110265e(String str, String str2) {
        if (AbstractC27468z.m110515f(str, str2)) {
            String strM110235p = C27454s.m110415c().m110420b().m110235p();
            String strM110237q = C27454s.m110415c().m110420b().m110237q();
            if (!TextUtils.isEmpty(strM110235p) && !TextUtils.isEmpty(strM110237q)) {
                return new Pair<>(strM110235p, strM110237q);
            }
            Pair<String, String> pairM110502e = C27465x0.m110502e(this.f103258a);
            C27454s.m110415c().m110420b().m110226k((String) pairM110502e.first);
            C27454s.m110415c().m110420b().m110228l((String) pairM110502e.second);
            return pairM110502e;
        }
        return new Pair<>("", "");
    }

    /* renamed from: f */
    public String m110266f(String str, String str2) {
        return AbstractC27419f1.m110194a(str, str2);
    }

    /* renamed from: a */
    public void m110261a(Context context) {
        if (this.f103258a == null) {
            this.f103258a = context;
        }
    }
}
