package p757m2;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import org.json.JSONObject;
import p502d2.C32376a;
import p533e2.C32696b;
import p643i2.C33804b;
import p671j2.C35029c;
import p731l2.C37307a;
import p731l2.C37308b;
import p774n2.C37846b;
import p774n2.C37848d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m2.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37608b {
    /* renamed from: c */
    public static C37607a m154569c(Context context) throws Exception {
        try {
            C33804b c33804bM136830a = new C35029c().m136830a(C37307a.m153485o(), context);
            if (c33804bM136830a != null) {
                JSONObject jSONObject = new JSONObject(c33804bM136830a.m136813a());
                C37609c c37609cM154580a = C37609c.m154580a(context);
                String strOptString = jSONObject.optString("tid");
                String string = jSONObject.getString(C37609c.f138620j);
                if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(string)) {
                    c37609cM154580a.m154583c(strOptString, string);
                }
                return m154567a(context, c37609cM154580a);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* renamed from: a */
    public static C37607a m154567a(Context context, C37609c c37609c) {
        if (c37609c == null || c37609c.m154594n()) {
            return null;
        }
        return new C37607a(c37609c.m154589i(), c37609c.m154588h(), c37609c.m154590j().longValue());
    }

    /* renamed from: b */
    public static void m154568b(Context context) {
        if (context == null) {
            return;
        }
        C37308b.m153502e().m153505b(context);
    }

    /* renamed from: g */
    public static synchronized String m154573g(Context context) {
        C37607a c37607aM154577k;
        try {
            c37607aM154577k = m154577k(context);
        } finally {
        }
        return C37607a.m154563d(c37607aM154577k) ? "" : c37607aM154577k.m154564a();
    }

    /* renamed from: k */
    public static synchronized C37607a m154577k(Context context) {
        C37848d.m155692g(C32376a.f125344x, "load_create_tid");
        m154568b(context);
        C37607a c37607aM154578l = m154578l(context);
        if (C37607a.m154563d(c37607aM154578l)) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                return null;
            }
            try {
                c37607aM154578l = m154569c(context);
            } catch (Throwable unused) {
            }
        }
        return c37607aM154578l;
    }

    /* renamed from: m */
    public static boolean m154579m(Context context) throws Exception {
        C37607a c37607aM154569c;
        C37848d.m155692g(C32376a.f125344x, "reset_tid");
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new Exception("Must be called on worker thread");
        }
        m154568b(context);
        m154570d(context);
        try {
            c37607aM154569c = m154569c(context);
        } catch (Throwable unused) {
            c37607aM154569c = null;
        }
        return !C37607a.m154563d(c37607aM154569c);
    }

    /* renamed from: d */
    public static void m154570d(Context context) {
        C37609c.m154580a(context).m154582b();
    }

    /* renamed from: e */
    public static String m154571e(Context context) {
        m154568b(context);
        return C37846b.m155678d(context).m155682c();
    }

    /* renamed from: f */
    public static String m154572f(Context context) {
        m154568b(context);
        return C37846b.m155678d(context).m155683e();
    }

    /* renamed from: h */
    public static String m154574h(Context context) {
        m154568b(context);
        C32696b.m132990f();
        return C32696b.m132999o();
    }

    /* renamed from: i */
    public static String m154575i(Context context) {
        m154568b(context);
        C32696b.m132990f();
        return C32696b.m133000p();
    }

    /* renamed from: j */
    public static C37607a m154576j(Context context) {
        C37609c c37609cM154580a = C37609c.m154580a(context);
        if (c37609cM154580a.m154593m()) {
            return null;
        }
        return new C37607a(c37609cM154580a.m154589i(), c37609cM154580a.m154588h(), c37609cM154580a.m154590j().longValue());
    }

    /* renamed from: l */
    public static C37607a m154578l(Context context) {
        m154568b(context);
        C37607a c37607aM154567a = m154567a(context, C37609c.m154580a(context));
        if (c37607aM154567a == null) {
            C37848d.m155692g(C32376a.f125344x, "load_tid null");
        }
        return c37607aM154567a;
    }
}
