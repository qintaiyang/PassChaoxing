package com.huawei.hms.hatool;

import android.os.Build;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.u0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27459u0 {
    /* renamed from: a */
    public static C27418f0 m110462a(String str, String str2, String str3, String str4) {
        C27418f0 c27418f0 = new C27418f0();
        c27418f0.m110283a(str);
        c27418f0.m110284b(AbstractC27451q0.m110394f());
        c27418f0.m110287e(str2);
        c27418f0.m110285c(str4);
        StringBuffer stringBuffer = new StringBuffer("hmshi");
        stringBuffer.append(str3);
        stringBuffer.append("qrt");
        c27418f0.m110286d(stringBuffer.toString());
        return c27418f0;
    }

    /* renamed from: a */
    public static C27435l m110463a(String str, String str2) {
        C27435l c27435l = new C27435l();
        c27435l.m110454a(C27429j.m110258a().m110259a(str, str2));
        return c27435l;
    }

    /* renamed from: b */
    public static C27425h1 m110465b(String str, String str2) {
        C27460v.m110474c("hmsSdk", "generate UploadData EventModelHandlerBase");
        C27440m1.m110325d().m110327a(str, str2);
        if (!TextUtils.isEmpty(C27440m1.m110325d().m110326a())) {
            return new C27425h1(C27440m1.m110325d().m110329c());
        }
        C27460v.m110479f("hmsSdk", "event chifer is empty");
        return null;
    }

    /* renamed from: c */
    public static Map<String, String> m110466c(String str, String str2) {
        HashMap map = new HashMap();
        map.put("App-Id", AbstractC27451q0.m110394f());
        map.put("App-Ver", AbstractC27451q0.m110396g());
        map.put("Sdk-Name", "hianalytics");
        map.put("Sdk-Ver", "2.2.0.314");
        map.put("Device-Type", Build.MODEL);
        map.put("servicetag", str);
        C27460v.m110469a("hmsSdk", "sendData RequestId : %s", str2);
        map.put("Request-Id", str2);
        return map;
    }

    /* renamed from: a */
    public static C27467y0 m110464a(String str, String str2, String str3) {
        C27467y0 c27467y0 = new C27467y0();
        c27467y0.m110457c(AbstractC27451q0.m110401j());
        c27467y0.m110459e(AbstractC27451q0.m110403l());
        c27467y0.m110455a(str3);
        c27467y0.m110456b(C27429j.m110258a().m110262b(str2, str));
        return c27467y0;
    }
}
