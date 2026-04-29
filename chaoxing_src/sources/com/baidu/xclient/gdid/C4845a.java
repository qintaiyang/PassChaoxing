package com.baidu.xclient.gdid;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.xclient.gdid.jni.C4865c;
import com.baidu.xclient.gdid.jni.Native;
import com.baidu.xclient.gdid.p173j.C4860d;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: com.baidu.xclient.gdid.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4845a {
    /* renamed from: a */
    public static Object m13679a(int i9, Object obj, Object obj2, Object obj3) {
        return C4848d.m13707a().m13709a(i9, obj, obj2, obj3);
    }

    /* renamed from: b */
    public static String m13687b() {
        return C4848d.m13707a().m13728e();
    }

    /* renamed from: c */
    public static String m13691c(Context context) {
        return (String) C4860d.m13855c(context).first;
    }

    /* renamed from: a */
    public static String m13680a(Context context) {
        return C4865c.m13882a(context).m13899j();
    }

    /* renamed from: b */
    public static String m13688b(Context context) {
        return C4865c.m13882a(context).m13898i();
    }

    /* renamed from: c */
    public static void m13692c() {
        C4848d.m13707a().m13721b();
    }

    /* renamed from: d */
    public static String m13693d(Context context) {
        return "";
    }

    /* renamed from: a */
    public static String m13681a(String str) {
        return C4848d.m13707a().m13711a(str);
    }

    /* renamed from: b */
    public static String m13689b(String str) {
        return C4848d.m13707a().m13720b(str);
    }

    /* renamed from: e */
    public static String m13694e(Context context) {
        return C4865c.m13882a(context).m13897h();
    }

    /* renamed from: f */
    public static boolean m13695f(Context context) {
        return TextUtils.isEmpty(C4865c.m13882a(context).m13884a());
    }

    /* renamed from: g */
    public static String m13696g(Context context) {
        return C4865c.m13882a(context).m13895f();
    }

    /* renamed from: h */
    public static String m13697h(Context context) {
        return C4865c.m13882a(context).m13896g();
    }

    /* renamed from: a */
    public static JSONObject m13682a() {
        return C4848d.m13707a().m13726c();
    }

    /* renamed from: b */
    public static byte[] m13690b(byte[] bArr, byte[] bArr2) {
        return new Native().m13865dc(bArr, bArr2);
    }

    /* renamed from: a */
    public static void m13683a(Context context, String str, String str2) {
        C4848d.m13707a().m13712a(context, str, str2);
    }

    /* renamed from: a */
    public static void m13684a(Context context, String str, String str2, HashMap<String, String> map) {
        C4848d.m13707a().m13713a(context, str, str2, map);
    }

    /* renamed from: a */
    public static void m13685a(HashMap<String, String> map) {
        C4848d.m13707a().m13714a(map);
    }

    /* renamed from: a */
    public static byte[] m13686a(byte[] bArr, byte[] bArr2) {
        return new Native().m13864ac(bArr, bArr2);
    }
}
