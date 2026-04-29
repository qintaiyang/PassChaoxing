package p038b2;

import com.alipay.sdk.app.EnumC4499c;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b2.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2854b {

    /* renamed from: a */
    public static boolean f2836a;

    /* renamed from: b */
    public static String f2837b;

    /* renamed from: a */
    public static String m3127a() {
        EnumC4499c enumC4499cM12022b = EnumC4499c.m12022b(EnumC4499c.CANCELED.m12026b());
        return m3128b(enumC4499cM12022b.m12026b(), enumC4499cM12022b.m12023a(), "");
    }

    /* renamed from: b */
    public static String m3128b(int i11, String str, String str2) {
        return "resultStatus={" + i11 + "};memo={" + str + "};result={" + str2 + C37850f.f139769d;
    }

    /* renamed from: c */
    public static void m3129c(String str) {
        f2837b = str;
    }

    /* renamed from: d */
    public static void m3130d(boolean z11) {
        f2836a = z11;
    }

    /* renamed from: e */
    public static String m3131e() {
        EnumC4499c enumC4499cM12022b = EnumC4499c.m12022b(EnumC4499c.DOUBLE_REQUEST.m12026b());
        return m3128b(enumC4499cM12022b.m12026b(), enumC4499cM12022b.m12023a(), "");
    }

    /* renamed from: f */
    public static boolean m3132f() {
        return f2836a;
    }

    /* renamed from: g */
    public static String m3133g() {
        return f2837b;
    }

    /* renamed from: h */
    public static String m3134h() {
        EnumC4499c enumC4499cM12022b = EnumC4499c.m12022b(EnumC4499c.PARAMS_ERROR.m12026b());
        return m3128b(enumC4499cM12022b.m12026b(), enumC4499cM12022b.m12023a(), "");
    }
}
