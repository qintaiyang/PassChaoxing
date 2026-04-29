package com.baidu.xclient.gdid;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.xclient.gdid.jni.C5391c;
import com.baidu.xclient.gdid.jni.Native;
import com.baidu.xclient.gdid.p206j.C5386d;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: com.baidu.xclient.gdid.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5371a {
    /* renamed from: a */
    public static Object m16960a(int i11, Object obj, Object obj2, Object obj3) {
        return C5374d.m16988a().m16990a(i11, obj, obj2, obj3);
    }

    /* renamed from: b */
    public static String m16968b() {
        return C5374d.m16988a().m17009e();
    }

    /* renamed from: c */
    public static String m16972c(Context context) {
        return (String) C5386d.m17136c(context).first;
    }

    /* renamed from: a */
    public static String m16961a(Context context) {
        return C5391c.m17163a(context).m17180j();
    }

    /* renamed from: b */
    public static String m16969b(Context context) {
        return C5391c.m17163a(context).m17179i();
    }

    /* renamed from: c */
    public static void m16973c() {
        C5374d.m16988a().m17002b();
    }

    /* renamed from: d */
    public static String m16974d(Context context) {
        return "";
    }

    /* renamed from: a */
    public static String m16962a(String str) {
        return C5374d.m16988a().m16992a(str);
    }

    /* renamed from: b */
    public static String m16970b(String str) {
        return C5374d.m16988a().m17001b(str);
    }

    /* renamed from: e */
    public static String m16975e(Context context) {
        return C5391c.m17163a(context).m17178h();
    }

    /* renamed from: f */
    public static boolean m16976f(Context context) {
        return TextUtils.isEmpty(C5391c.m17163a(context).m17165a());
    }

    /* renamed from: g */
    public static String m16977g(Context context) {
        return C5391c.m17163a(context).m17176f();
    }

    /* renamed from: h */
    public static String m16978h(Context context) {
        return C5391c.m17163a(context).m17177g();
    }

    /* renamed from: a */
    public static JSONObject m16963a() {
        return C5374d.m16988a().m17007c();
    }

    /* renamed from: b */
    public static byte[] m16971b(byte[] bArr, byte[] bArr2) {
        return new Native().m17146dc(bArr, bArr2);
    }

    /* renamed from: a */
    public static void m16964a(Context context, String str, String str2) {
        C5374d.m16988a().m16993a(context, str, str2);
    }

    /* renamed from: a */
    public static void m16965a(Context context, String str, String str2, HashMap<String, String> map) {
        C5374d.m16988a().m16994a(context, str, str2, map);
    }

    /* renamed from: a */
    public static void m16966a(HashMap<String, String> map) {
        C5374d.m16988a().m16995a(map);
    }

    /* renamed from: a */
    public static byte[] m16967a(byte[] bArr, byte[] bArr2) {
        return new Native().m17145ac(bArr, bArr2);
    }
}
