package com.huawei.hms.hatool;

import com.heytap.mcssdk.constant.C27107a;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.m1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27440m1 {

    /* renamed from: b */
    private static C27440m1 f103298b = new C27440m1();

    /* renamed from: a */
    private a f103299a = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.hatool.m1$a */
    public class a {

        /* renamed from: a */
        String f103300a;

        /* renamed from: b */
        String f103301b;

        /* renamed from: c */
        long f103302c = 0;

        /* renamed from: a */
        public void m110330a(long j11) {
            C27440m1.this.f103299a.f103302c = j11;
        }

        public a() {
        }

        /* renamed from: a */
        public void m110331a(String str) {
            C27440m1.this.f103299a.f103301b = str;
        }

        /* renamed from: b */
        public void m110332b(String str) {
            C27440m1.this.f103299a.f103300a = str;
        }
    }

    /* renamed from: d */
    public static C27440m1 m110325d() {
        return f103298b;
    }

    /* renamed from: a */
    public String m110326a() {
        return this.f103299a.f103301b;
    }

    /* renamed from: b */
    public long m110328b() {
        return this.f103299a.f103302c;
    }

    /* renamed from: c */
    public String m110329c() {
        return this.f103299a.f103300a;
    }

    /* renamed from: a */
    public void m110327a(String str, String str2) {
        long jM110328b = m110328b();
        String strM110489c = C27463w0.m110489c(str, str2);
        if (strM110489c == null || strM110489c.isEmpty()) {
            C27460v.m110478e("WorkKeyHandler", "get rsa pubkey config error");
            return;
        }
        if (jM110328b == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strGenerateSecureRandomStr = EncryptUtil.generateSecureRandomStr(16);
            String strM110242a = C27424h0.m110242a(strM110489c, strGenerateSecureRandomStr);
            this.f103299a.m110330a(jCurrentTimeMillis);
            this.f103299a.m110332b(strGenerateSecureRandomStr);
            this.f103299a.m110331a(strM110242a);
            return;
        }
        if (System.currentTimeMillis() - jM110328b > C27107a.f102059g) {
            String strGenerateSecureRandomStr2 = EncryptUtil.generateSecureRandomStr(16);
            String strM110242a2 = C27424h0.m110242a(strM110489c, strGenerateSecureRandomStr2);
            this.f103299a.m110330a(jM110328b);
            this.f103299a.m110332b(strGenerateSecureRandomStr2);
            this.f103299a.m110331a(strM110242a2);
        }
    }
}
