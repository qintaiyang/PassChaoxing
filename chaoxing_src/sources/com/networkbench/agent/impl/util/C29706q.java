package com.networkbench.agent.impl.util;

import android.text.TextUtils;
import com.alibaba.android.arouter.utils.C3734b;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.net.InetAddress;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29706q {

    /* renamed from: a */
    public static String f112311a;

    /* renamed from: b */
    private static final InterfaceC29242e f112312b = C29243f.m117462a();

    /* renamed from: a */
    public static boolean m119983a(int i11) {
        return i11 == 80 || i11 == 443;
    }

    /* renamed from: a */
    public static Map<String, Object> m119982a(Map<String, List<String>> map) {
        List<String> list;
        TreeMap treeMap = new TreeMap();
        if (map != null) {
            for (String str : map.keySet()) {
                if (str != null && (list = map.get(str)) != null && list.size() > 0) {
                    treeMap.put(str, list.get(0));
                }
            }
        }
        return treeMap;
    }

    /* renamed from: b */
    public static String m119984b(Serializable serializable) {
        if (serializable == null) {
            return "";
        }
        try {
            String[] strArrSplit = serializable.toString().split("/");
            if (strArrSplit != null && strArrSplit.length == 2 && !TextUtils.isEmpty(strArrSplit[1])) {
                return strArrSplit[1].contains(C3734b.f7400h) ? strArrSplit[1].contains(Constants.COLON_SEPARATOR) ? strArrSplit[1].split(Constants.COLON_SEPARATOR)[0] : strArrSplit[1] : strArrSplit[1];
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    private C29706q() {
    }

    /* renamed from: a */
    public static String m119979a(Serializable serializable) {
        if (serializable == null) {
            return "";
        }
        try {
            String[] strArrSplit = serializable.toString().split("/");
            if (strArrSplit != null && strArrSplit.length == 2) {
                if (TextUtils.isEmpty(strArrSplit[0])) {
                    String str = strArrSplit[1];
                    if (str != null) {
                        return str.contains(Constants.COLON_SEPARATOR) ? strArrSplit[1].split(Constants.COLON_SEPARATOR)[0] : strArrSplit[1];
                    }
                } else {
                    return strArrSplit[0];
                }
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    /* renamed from: a */
    public static String m119980a(String str) {
        if (str == null) {
            return "";
        }
        try {
            return new URL(str).getHost();
        } catch (Throwable th2) {
            f112312b.mo117454a("getHostFromUrl is error:" + th2.getMessage() + ", url:" + str);
            return "";
        }
    }

    /* renamed from: a */
    public static String m119981a(InetAddress[] inetAddressArr) {
        StringBuilder sb2 = new StringBuilder();
        if (inetAddressArr != null && inetAddressArr.length > 0) {
            for (InetAddress inetAddress : inetAddressArr) {
                sb2.append(inetAddress.toString());
                sb2.append(";");
            }
        }
        return sb2.toString();
    }
}
