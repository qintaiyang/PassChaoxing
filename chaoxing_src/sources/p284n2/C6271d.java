package p284n2;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import p214g2.C5891a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n2.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6271d {

    /* renamed from: a */
    public static C5891a.a f19288a = null;

    /* renamed from: b */
    public static final String f19289b = "alipaysdk";

    /* renamed from: a */
    public static String m20874a(String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        return String.format("[%s][%s]", str, str2);
    }

    /* renamed from: b */
    public static void m20875b(C5891a.a aVar) {
        f19288a = aVar;
    }

    /* renamed from: c */
    public static void m20876c(String str) {
        try {
            C5891a.a aVar = f19288a;
            if (aVar != null) {
                aVar.m19898a(String.format("[AlipaySDK] %s %s", new SimpleDateFormat("hh:mm:ss.SSS", Locale.getDefault()).format(new Date()), str));
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: e */
    public static void m20878e(Throwable th) {
        if (th == null) {
            return;
        }
        try {
            m20876c(m20879f(th));
        } catch (Throwable unused) {
        }
    }

    /* renamed from: f */
    public static String m20879f(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    /* renamed from: d */
    public static void m20877d(String str, String str2, Throwable th) {
        m20876c(m20874a(str, str2) + " " + m20879f(th));
    }

    /* renamed from: g */
    public static void m20880g(String str, String str2) {
        m20876c(m20874a(str, str2));
    }

    /* renamed from: h */
    public static void m20881h(String str, String str2) {
        m20876c(m20874a(str, str2));
    }

    /* renamed from: i */
    public static void m20882i(String str, String str2) {
        m20876c(m20874a(str, str2));
    }

    /* renamed from: j */
    public static void m20883j(String str, String str2) {
        m20876c(m20874a(str, str2));
    }
}
