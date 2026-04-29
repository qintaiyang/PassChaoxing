package p274m2;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import org.json.JSONObject;
import p180d2.C5692a;
import p192e2.C5793b;
import p234i2.C6018b;
import p244j2.C6068c;
import p264l2.C6120a;
import p264l2.C6121b;
import p284n2.C6269b;
import p284n2.C6271d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m2.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6220b {
    /* renamed from: c */
    public static C6219a m20660c(Context context) throws Exception {
        try {
            C6018b c6018bM20301a = new C6068c().m20301a(C6120a.m20519o(), context);
            if (c6018bM20301a != null) {
                JSONObject jSONObject = new JSONObject(c6018bM20301a.m20284a());
                C6221c c6221cM20671a = C6221c.m20671a(context);
                String strOptString = jSONObject.optString("tid");
                String string = jSONObject.getString(C6221c.f19126j);
                if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(string)) {
                    c6221cM20671a.m20674c(strOptString, string);
                }
                return m20658a(context, c6221cM20671a);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* renamed from: a */
    public static C6219a m20658a(Context context, C6221c c6221c) {
        if (c6221c == null || c6221c.m20685n()) {
            return null;
        }
        return new C6219a(c6221c.m20680i(), c6221c.m20679h(), c6221c.m20681j().longValue());
    }

    /* renamed from: b */
    public static void m20659b(Context context) {
        if (context == null) {
            return;
        }
        C6121b.m20536e().m20539b(context);
    }

    /* renamed from: g */
    public static synchronized String m20664g(Context context) {
        C6219a c6219aM20668k;
        try {
            c6219aM20668k = m20668k(context);
        } finally {
        }
        return C6219a.m20654d(c6219aM20668k) ? "" : c6219aM20668k.m20655a();
    }

    /* renamed from: k */
    public static synchronized C6219a m20668k(Context context) {
        C6271d.m20880g(C5692a.f17686x, "load_create_tid");
        m20659b(context);
        C6219a c6219aM20669l = m20669l(context);
        if (C6219a.m20654d(c6219aM20669l)) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                return null;
            }
            try {
                c6219aM20669l = m20660c(context);
            } catch (Throwable unused) {
            }
        }
        return c6219aM20669l;
    }

    /* renamed from: m */
    public static boolean m20670m(Context context) throws Exception {
        C6219a c6219aM20660c;
        C6271d.m20880g(C5692a.f17686x, "reset_tid");
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new Exception("Must be called on worker thread");
        }
        m20659b(context);
        m20661d(context);
        try {
            c6219aM20660c = m20660c(context);
        } catch (Throwable unused) {
            c6219aM20660c = null;
        }
        return !C6219a.m20654d(c6219aM20660c);
    }

    /* renamed from: d */
    public static void m20661d(Context context) {
        C6221c.m20671a(context).m20673b();
    }

    /* renamed from: e */
    public static String m20662e(Context context) {
        m20659b(context);
        return C6269b.m20866d(context).m20870c();
    }

    /* renamed from: f */
    public static String m20663f(Context context) {
        m20659b(context);
        return C6269b.m20866d(context).m20871e();
    }

    /* renamed from: h */
    public static String m20665h(Context context) {
        m20659b(context);
        C5793b.m19444f();
        return C5793b.m19453o();
    }

    /* renamed from: i */
    public static String m20666i(Context context) {
        m20659b(context);
        C5793b.m19444f();
        return C5793b.m19454p();
    }

    /* renamed from: j */
    public static C6219a m20667j(Context context) {
        C6221c c6221cM20671a = C6221c.m20671a(context);
        if (c6221cM20671a.m20684m()) {
            return null;
        }
        return new C6219a(c6221cM20671a.m20680i(), c6221cM20671a.m20679h(), c6221cM20671a.m20681j().longValue());
    }

    /* renamed from: l */
    public static C6219a m20669l(Context context) {
        m20659b(context);
        C6219a c6219aM20658a = m20658a(context, C6221c.m20671a(context));
        if (c6219aM20658a == null) {
            C6271d.m20880g(C5692a.f17686x, "load_tid null");
        }
        return c6219aM20658a;
    }
}
