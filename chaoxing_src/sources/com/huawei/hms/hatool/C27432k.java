package com.huawei.hms.hatool;

import android.util.Pair;
import com.huawei.secure.android.common.encrypt.hash.SHA;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27432k extends C27459u0 {
    /* renamed from: a */
    public static C27418f0 m110278a(String str, String str2, String str3, String str4) {
        C27418f0 c27418f0M110462a = C27459u0.m110462a(str, str2, str3, str4);
        String strM110260a = C27429j.m110258a().m110260a(AbstractC27404a1.m110110c(str2, str3));
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strSha256Encrypt = SHA.sha256Encrypt(AbstractC27451q0.m110394f() + strM110260a + jCurrentTimeMillis);
        c27418f0M110462a.m110288f(String.valueOf(jCurrentTimeMillis));
        c27418f0M110462a.m110193g(strSha256Encrypt);
        return c27418f0M110462a;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.hatool.k$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f103271a;

        static {
            int[] iArr = new int[EnumC27412d0.values().length];
            f103271a = iArr;
            try {
                iArr[EnumC27412d0.SN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f103271a[EnumC27412d0.IMEI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f103271a[EnumC27412d0.UDID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: a */
    public static C27425h1 m110279a(List<C27407b1> list, String str, String str2, String str3, String str4) {
        C27460v.m110474c("hmsSdk", "generate UploadData");
        C27425h1 c27425h1M110465b = C27459u0.m110465b(str, str2);
        if (c27425h1M110465b == null) {
            return null;
        }
        c27425h1M110465b.m110246a(m110278a(C27440m1.m110325d().m110326a(), str, str2, str3));
        c27425h1M110465b.m110247a(m110280a(str, str2));
        c27425h1M110465b.m110248a(m110281a(str2, str, str4));
        c27425h1M110465b.m110249a(AbstractC27404a1.m110114g(str, str2));
        c27425h1M110465b.m110250a(list);
        return c27425h1M110465b;
    }

    /* renamed from: a */
    public static C27435l m110280a(String str, String str2) {
        C27435l c27435lM110463a = C27459u0.m110463a(str, str2);
        C27426i c27426iM110263c = C27429j.m110258a().m110263c(str, str2);
        c27435lM110463a.m110301g(C27429j.m110258a().m110260a(AbstractC27404a1.m110110c(str, str2)));
        c27435lM110463a.m110300f(AbstractC27404a1.m110122o(str, str2));
        c27435lM110463a.m110297c(C27429j.m110258a().m110266f(str, str2));
        int i11 = a.f103271a[c27426iM110263c.m110251a().ordinal()];
        if (i11 == 1) {
            c27435lM110463a.m110298d(c27426iM110263c.m110252b());
            return c27435lM110463a;
        }
        if (i11 == 2) {
            c27435lM110463a.m110296b(c27426iM110263c.m110252b());
            return c27435lM110463a;
        }
        if (i11 != 3) {
            return c27435lM110463a;
        }
        c27435lM110463a.m110299e(c27426iM110263c.m110252b());
        return c27435lM110463a;
    }

    /* renamed from: b */
    public static Map<String, String> m110282b(String str, String str2, String str3) {
        Map<String, String> mapM110466c = C27459u0.m110466c(str, str3);
        Map<String, String> mapM110116i = AbstractC27404a1.m110116i(str, str2);
        if (mapM110116i == null) {
            return mapM110466c;
        }
        mapM110466c.putAll(mapM110116i);
        return mapM110466c;
    }

    /* renamed from: a */
    public static C27467y0 m110281a(String str, String str2, String str3) {
        C27467y0 c27467y0M110464a = C27459u0.m110464a(str, str2, str3);
        Pair<String, String> pairM110265e = C27429j.m110258a().m110265e(str2, str);
        c27467y0M110464a.m110507f((String) pairM110265e.first);
        c27467y0M110464a.m110508g((String) pairM110265e.second);
        c27467y0M110464a.m110509h(AbstractC27444o.m110351b());
        c27467y0M110464a.m110458d(C27429j.m110258a().m110264d(str2, str));
        return c27467y0M110464a;
    }
}
