package com.alipay.apmobilesecuritysdk.p081d;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
import p329r2.C6743b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.apmobilesecuritysdk.d.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3947e {

    /* renamed from: a */
    public static Map<String, String> f7873a;

    /* renamed from: b */
    public static final String[] f7874b = {"AD1", "AD2", "AD3", "AD8", "AD9", "AD10", "AD11", "AD12", "AD14", "AD15", "AD16", "AD18", "AD20", "AD21", "AD23", "AD24", "AD26", "AD27", "AD28", "AD29", "AD30", "AD31", "AD34", "AA1", "AA2", "AA3", "AA4", "AC4", "AC10", "AE1", "AE2", "AE3", "AE4", "AE5", "AE6", "AE7", "AE8", "AE9", "AE10", "AE11", "AE12", "AE13", "AE14", "AE15"};

    /* renamed from: a */
    public static String m8610a(Map<String, String> map) {
        StringBuffer stringBuffer = new StringBuffer();
        ArrayList arrayList = new ArrayList(map.keySet());
        Collections.sort(arrayList);
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            String str = (String) arrayList.get(i9);
            String str2 = map.get(str);
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            StringBuilder sb = new StringBuilder();
            if (i9 != 0) {
                str3 = "&";
            }
            sb.append(str3);
            sb.append(str);
            sb.append("=");
            sb.append(str2);
            stringBuffer.append(sb.toString());
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public static synchronized Map<String, String> m8611a(Context context, Map<String, String> map) {
        try {
            if (f7873a == null) {
                m8614c(context, map);
            }
            f7873a.putAll(C3946d.m8608a());
        } catch (Throwable th) {
            throw th;
        }
        return f7873a;
    }

    /* renamed from: b */
    public static synchronized String m8613b(Context context, Map<String, String> map) {
        TreeMap treeMap;
        try {
            m8611a(context, map);
            treeMap = new TreeMap();
            for (String str : f7874b) {
                if (f7873a.containsKey(str)) {
                    treeMap.put(str, f7873a.get(str));
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return C6743b.m22172a(m8610a(treeMap));
    }

    /* renamed from: c */
    public static synchronized void m8614c(Context context, Map<String, String> map) {
        TreeMap treeMap = new TreeMap();
        f7873a = treeMap;
        treeMap.putAll(C3944b.m8606a(context, map));
        f7873a.putAll(C3946d.m8609a(context));
        f7873a.putAll(C3945c.m8607a(context));
        f7873a.putAll(C3943a.m8605a(context, map));
    }

    /* renamed from: a */
    public static synchronized void m8612a() {
        f7873a = null;
    }
}
