package com.alibaba.sdk.android.httpdns.p070l;

import android.text.TextUtils;
import cn.bingoogolapple.swipebacklayout.C2706d;
import com.alibaba.sdk.android.httpdns.NetType;
import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.p064f.C3800b;
import com.alibaba.sdk.android.httpdns.p064f.C3806h;
import com.alibaba.sdk.android.httpdns.p069k.C3828e;
import com.alibaba.sdk.android.httpdns.p073o.C3869a;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.l.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3846j {
    /* renamed from: a */
    public static C3828e m8323a(C3800b c3800b, String str, RequestIpType requestIpType, Map<String, String> map, String str2, Map<String, String> map2, C3806h c3806h) {
        HashMap map3;
        if (str2 != null) {
            map3 = new HashMap();
            if (map2 != null) {
                map3.putAll(map2);
            }
            if (map != null) {
                map3.putAll(map);
            }
        } else {
            map3 = null;
        }
        String strM8328a = m8328a(c3800b, str, requestIpType, map3, c3806h.m8174a(str));
        C3828e c3828e = (c3800b.m8132a() == null || c3800b.m8132a().getNetType(c3800b.m8131a()) != NetType.v6) ? new C3828e(c3800b.m8159e(), c3800b.m8134a().m8095b(), c3800b.m8134a().m8088a(), strM8328a, c3800b.m8130a(), RequestIpType.v4, c3806h.m8177a()) : new C3828e(c3800b.m8159e(), c3800b.m8134a().m8099c(), c3800b.m8134a().m8094b(), strM8328a, c3800b.m8130a(), RequestIpType.v6, c3806h.m8177a());
        c3828e.m8285c(c3800b.m8160f());
        return c3828e;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.l.j$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f7567a;

        static {
            int[] iArr = new int[RequestIpType.values().length];
            f7567a = iArr;
            try {
                iArr[RequestIpType.v6.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7567a[RequestIpType.both.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: a */
    public static C3828e m8324a(C3800b c3800b, ArrayList<String> arrayList, RequestIpType requestIpType, C3806h c3806h) {
        String strM8326a = m8326a(requestIpType);
        StringBuilder sb = new StringBuilder();
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            if (i9 != 0) {
                sb.append(",");
            }
            sb.append(arrayList.get(i9));
        }
        String string = sb.toString();
        HashMap<String, String> mapM8174a = c3806h.m8174a(string);
        String str = "/" + c3800b.m8149b() + "/" + ((mapM8174a == null || !mapM8174a.containsKey("s")) ? "resolve" : "sign_resolve") + "?host=" + string + "&sdk=android_2.5.0" + strM8326a + m8327a(c3800b) + m8325a() + m8329a(mapM8174a);
        C3828e c3828e = (c3800b.m8132a() == null || c3800b.m8132a().getNetType(c3800b.m8131a()) != NetType.v6) ? new C3828e(c3800b.m8159e(), c3800b.m8134a().m8095b(), c3800b.m8134a().m8088a(), str, c3800b.m8130a(), RequestIpType.v4, c3806h.m8177a()) : new C3828e(c3800b.m8159e(), c3800b.m8134a().m8099c(), c3800b.m8134a().m8094b(), str, c3800b.m8130a(), RequestIpType.v6, c3806h.m8177a());
        c3828e.m8285c(c3800b.m8160f());
        return c3828e;
    }

    /* renamed from: b */
    private static boolean m8332b(String str) {
        return str.matches("[a-zA-Z0-9\\-_=]+");
    }

    /* renamed from: a */
    public static String m8325a() {
        String strM8431a = C3869a.m8430a().m8431a();
        if (strM8431a == null) {
            return "";
        }
        return "&sid=" + strM8431a;
    }

    /* renamed from: a */
    private static String m8326a(RequestIpType requestIpType) {
        int i9 = a.f7567a[requestIpType.ordinal()];
        return i9 != 1 ? i9 != 2 ? "" : "&query=4,6" : "&query=6";
    }

    /* renamed from: a */
    public static String m8327a(C3800b c3800b) {
        if (TextUtils.isEmpty(c3800b.m8153c())) {
            return "";
        }
        return "&tags=" + c3800b.m8153c();
    }

    /* renamed from: a */
    public static String m8328a(C3800b c3800b, String str, RequestIpType requestIpType, Map<String, String> map, HashMap<String, String> map2) {
        String strM8330a;
        String strM8326a = m8326a(requestIpType);
        try {
            strM8330a = m8330a(map);
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
            strM8330a = null;
        }
        String strM8329a = m8329a(map2);
        return "/" + c3800b.m8149b() + "/" + ((map2 == null || !map2.containsKey("s")) ? C2706d.f2295l : "sign_d") + "?host=" + str + "&sdk=android_2.5.0" + strM8326a + m8327a(c3800b) + m8325a() + strM8330a + strM8329a;
    }

    /* renamed from: a */
    private static String m8329a(HashMap<String, String> map) {
        if (map == null || map.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb.append("&");
            sb.append(entry.getKey());
            sb.append("=");
            sb.append(entry.getValue());
        }
        return sb.toString();
    }

    /* renamed from: a */
    private static String m8330a(Map<String, String> map) {
        boolean z9;
        boolean z10;
        Map.Entry<String, String> next;
        StringBuilder sb = new StringBuilder();
        if (map != null) {
            Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
            do {
                z9 = true;
                if (it.hasNext()) {
                    next = it.next();
                    sb.append("&sdns-");
                    sb.append(next.getKey());
                    sb.append("=");
                    sb.append(URLEncoder.encode(next.getValue(), "UTF-8"));
                    z10 = false;
                    if (!m8331a(next.getKey())) {
                        HttpDnsLog.m8385b("设置自定义参数失败，自定义key不合法：" + next.getKey());
                        z9 = false;
                    }
                }
                z10 = true;
                break;
            } while (m8332b(next.getValue()));
            HttpDnsLog.m8385b("设置自定义参数失败，自定义value不合法：" + next.getValue());
            if (z9 && z10) {
                String string = sb.toString();
                if (string.getBytes("UTF-8").length <= 1000) {
                    return string;
                }
                HttpDnsLog.m8385b("设置自定义参数失败，自定义参数过长");
            }
        }
        return "";
    }

    /* renamed from: a */
    private static boolean m8331a(String str) {
        return str.matches("[a-zA-Z0-9\\-_]+");
    }
}
