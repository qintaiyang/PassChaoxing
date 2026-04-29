package com.alibaba.sdk.android.httpdns.p103l;

import android.text.TextUtils;
import com.alibaba.sdk.android.httpdns.NetType;
import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.p097f.C4326b;
import com.alibaba.sdk.android.httpdns.p097f.C4332h;
import com.alibaba.sdk.android.httpdns.p102k.C4354e;
import com.alibaba.sdk.android.httpdns.p106o.C4395a;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.l.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4372j {
    /* renamed from: a */
    public static C4354e m11605a(C4326b c4326b, String str, RequestIpType requestIpType, Map<String, String> map, String str2, Map<String, String> map2, C4332h c4332h) {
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
        String strM11610a = m11610a(c4326b, str, requestIpType, map3, c4332h.m11456a(str));
        C4354e c4354e = (c4326b.m11414a() == null || c4326b.m11414a().getNetType(c4326b.m11413a()) != NetType.v6) ? new C4354e(c4326b.m11441e(), c4326b.m11416a().m11377b(), c4326b.m11416a().m11370a(), strM11610a, c4326b.m11412a(), RequestIpType.v4, c4332h.m11459a()) : new C4354e(c4326b.m11441e(), c4326b.m11416a().m11381c(), c4326b.m11416a().m11376b(), strM11610a, c4326b.m11412a(), RequestIpType.v6, c4332h.m11459a());
        c4354e.m11567c(c4326b.m11442f());
        return c4354e;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.l.j$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f9294a;

        static {
            int[] iArr = new int[RequestIpType.values().length];
            f9294a = iArr;
            try {
                iArr[RequestIpType.v6.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9294a[RequestIpType.both.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: a */
    public static C4354e m11606a(C4326b c4326b, ArrayList<String> arrayList, RequestIpType requestIpType, C4332h c4332h) {
        String strM11608a = m11608a(requestIpType);
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            if (i11 != 0) {
                sb2.append(",");
            }
            sb2.append(arrayList.get(i11));
        }
        String string = sb2.toString();
        HashMap<String, String> mapM11456a = c4332h.m11456a(string);
        String str = "/" + c4326b.m11431b() + "/" + ((mapM11456a == null || !mapM11456a.containsKey("s")) ? "resolve" : "sign_resolve") + "?host=" + string + "&sdk=android_2.5.0" + strM11608a + m11609a(c4326b) + m11607a() + m11611a(mapM11456a);
        C4354e c4354e = (c4326b.m11414a() == null || c4326b.m11414a().getNetType(c4326b.m11413a()) != NetType.v6) ? new C4354e(c4326b.m11441e(), c4326b.m11416a().m11377b(), c4326b.m11416a().m11370a(), str, c4326b.m11412a(), RequestIpType.v4, c4332h.m11459a()) : new C4354e(c4326b.m11441e(), c4326b.m11416a().m11381c(), c4326b.m11416a().m11376b(), str, c4326b.m11412a(), RequestIpType.v6, c4332h.m11459a());
        c4354e.m11567c(c4326b.m11442f());
        return c4354e;
    }

    /* renamed from: b */
    private static boolean m11614b(String str) {
        return str.matches("[a-zA-Z0-9\\-_=]+");
    }

    /* renamed from: a */
    public static String m11607a() {
        String strM11713a = C4395a.m11712a().m11713a();
        if (strM11713a == null) {
            return "";
        }
        return "&sid=" + strM11713a;
    }

    /* renamed from: a */
    private static String m11608a(RequestIpType requestIpType) {
        int i11 = a.f9294a[requestIpType.ordinal()];
        return i11 != 1 ? i11 != 2 ? "" : "&query=4,6" : "&query=6";
    }

    /* renamed from: a */
    public static String m11609a(C4326b c4326b) {
        if (TextUtils.isEmpty(c4326b.m11435c())) {
            return "";
        }
        return "&tags=" + c4326b.m11435c();
    }

    /* renamed from: a */
    public static String m11610a(C4326b c4326b, String str, RequestIpType requestIpType, Map<String, String> map, HashMap<String, String> map2) {
        String strM11612a;
        String strM11608a = m11608a(requestIpType);
        try {
            strM11612a = m11612a(map);
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            strM11612a = null;
        }
        String strM11611a = m11611a(map2);
        return "/" + c4326b.m11431b() + "/" + ((map2 == null || !map2.containsKey("s")) ? "d" : "sign_d") + "?host=" + str + "&sdk=android_2.5.0" + strM11608a + m11609a(c4326b) + m11607a() + strM11612a + strM11611a;
    }

    /* renamed from: a */
    private static String m11611a(HashMap<String, String> map) {
        if (map == null || map.size() == 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb2.append("&");
            sb2.append(entry.getKey());
            sb2.append("=");
            sb2.append(entry.getValue());
        }
        return sb2.toString();
    }

    /* renamed from: a */
    private static String m11612a(Map<String, String> map) {
        boolean z11;
        boolean z12;
        Map.Entry<String, String> next;
        StringBuilder sb2 = new StringBuilder();
        if (map != null) {
            Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
            do {
                z11 = true;
                if (it.hasNext()) {
                    next = it.next();
                    sb2.append("&sdns-");
                    sb2.append(next.getKey());
                    sb2.append("=");
                    sb2.append(URLEncoder.encode(next.getValue(), "UTF-8"));
                    z12 = false;
                    if (!m11613a(next.getKey())) {
                        HttpDnsLog.m11667b("设置自定义参数失败，自定义key不合法：" + next.getKey());
                        z11 = false;
                    }
                }
                z12 = true;
                break;
            } while (m11614b(next.getValue()));
            HttpDnsLog.m11667b("设置自定义参数失败，自定义value不合法：" + next.getValue());
            if (z11 && z12) {
                String string = sb2.toString();
                if (string.getBytes("UTF-8").length <= 1000) {
                    return string;
                }
                HttpDnsLog.m11667b("设置自定义参数失败，自定义参数过长");
            }
        }
        return "";
    }

    /* renamed from: a */
    private static boolean m11613a(String str) {
        return str.matches("[a-zA-Z0-9\\-_]+");
    }
}
