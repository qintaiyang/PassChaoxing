package com.alipay.apmobilesecuritysdk.p114d;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
import p907r2.C39381b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.apmobilesecuritysdk.d.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4473e {

    /* renamed from: a */
    public static Map<String, String> f9600a;

    /* renamed from: b */
    public static final String[] f9601b = {"AD1", "AD2", "AD3", "AD8", "AD9", "AD10", "AD11", "AD12", "AD14", "AD15", "AD16", "AD18", "AD20", "AD21", "AD23", "AD24", "AD26", "AD27", "AD28", "AD29", "AD30", "AD31", "AD34", "AA1", "AA2", "AA3", "AA4", "AC4", "AC10", "AE1", "AE2", "AE3", "AE4", "AE5", "AE6", "AE7", "AE8", "AE9", "AE10", "AE11", "AE12", "AE13", "AE14", "AE15"};

    /* renamed from: a */
    public static String m11892a(Map<String, String> map) {
        StringBuffer stringBuffer = new StringBuffer();
        ArrayList arrayList = new ArrayList(map.keySet());
        Collections.sort(arrayList);
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            String str = (String) arrayList.get(i11);
            String str2 = map.get(str);
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            StringBuilder sb2 = new StringBuilder();
            if (i11 != 0) {
                str3 = "&";
            }
            sb2.append(str3);
            sb2.append(str);
            sb2.append("=");
            sb2.append(str2);
            stringBuffer.append(sb2.toString());
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public static synchronized Map<String, String> m11893a(Context context, Map<String, String> map) {
        try {
            if (f9600a == null) {
                m11896c(context, map);
            }
            f9600a.putAll(C4472d.m11890a());
        } catch (Throwable th2) {
            throw th2;
        }
        return f9600a;
    }

    /* renamed from: b */
    public static synchronized String m11895b(Context context, Map<String, String> map) {
        TreeMap treeMap;
        try {
            m11893a(context, map);
            treeMap = new TreeMap();
            for (String str : f9601b) {
                if (f9600a.containsKey(str)) {
                    treeMap.put(str, f9600a.get(str));
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return C39381b.m160167a(m11892a(treeMap));
    }

    /* renamed from: c */
    public static synchronized void m11896c(Context context, Map<String, String> map) {
        TreeMap treeMap = new TreeMap();
        f9600a = treeMap;
        treeMap.putAll(C4470b.m11888a(context, map));
        f9600a.putAll(C4472d.m11891a(context));
        f9600a.putAll(C4471c.m11889a(context));
        f9600a.putAll(C4469a.m11887a(context, map));
    }

    /* renamed from: a */
    public static synchronized void m11894a() {
        f9600a = null;
    }
}
