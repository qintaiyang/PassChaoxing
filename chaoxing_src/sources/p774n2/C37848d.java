package p774n2;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import p594g2.C33221a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n2.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37848d {

    /* renamed from: a */
    public static C33221a.a f139747a = null;

    /* renamed from: b */
    public static final String f139748b = "alipaysdk";

    /* renamed from: a */
    public static String m155686a(String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        return String.format("[%s][%s]", str, str2);
    }

    /* renamed from: b */
    public static void m155687b(C33221a.a aVar) {
        f139747a = aVar;
    }

    /* renamed from: c */
    public static void m155688c(String str) {
        try {
            C33221a.a aVar = f139747a;
            if (aVar != null) {
                aVar.m134909a(String.format("[AlipaySDK] %s %s", new SimpleDateFormat("hh:mm:ss.SSS", Locale.getDefault()).format(new Date()), str));
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: e */
    public static void m155690e(Throwable th2) {
        if (th2 == null) {
            return;
        }
        try {
            m155688c(m155691f(th2));
        } catch (Throwable unused) {
        }
    }

    /* renamed from: f */
    public static String m155691f(Throwable th2) {
        StringWriter stringWriter = new StringWriter();
        th2.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    /* renamed from: d */
    public static void m155689d(String str, String str2, Throwable th2) {
        m155688c(m155686a(str, str2) + " " + m155691f(th2));
    }

    /* renamed from: g */
    public static void m155692g(String str, String str2) {
        m155688c(m155686a(str, str2));
    }

    /* renamed from: h */
    public static void m155693h(String str, String str2) {
        m155688c(m155686a(str, str2));
    }

    /* renamed from: i */
    public static void m155694i(String str, String str2) {
        m155688c(m155686a(str, str2));
    }

    /* renamed from: j */
    public static void m155695j(String str, String str2) {
        m155688c(m155686a(str, str2));
    }
}
