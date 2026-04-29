package p038b2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.util.Collections;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;
import p056c2.C3086a;
import p056c2.C3087b;
import p533e2.C32695a;
import p731l2.C37307a;
import p774n2.C37855k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b2.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2855c {

    /* renamed from: a */
    public static final int f2838a = 1010;

    /* renamed from: b */
    public static a f2839b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: b2.c$a */
    public interface a {
        /* renamed from: a */
        void mo3138a(boolean z11, JSONObject jSONObject, String str);
    }

    /* renamed from: a */
    public static boolean m3135a(C37307a c37307a, int i11, int i12, Intent intent) {
        if (i11 != 1010 || intent == null) {
            return false;
        }
        a aVar = f2839b;
        if (aVar == null) {
            return true;
        }
        f2839b = null;
        if (i12 == -1) {
            C3086a.m4970d(c37307a, C3087b.f3582l, C3087b.f3540D0, intent.toUri(1));
            aVar.mo3138a(true, C37855k.m155772r(intent), "OK");
        } else if (i12 != 0) {
            C3086a.m4975i(c37307a, C3087b.f3582l, C3087b.f3538C0, "" + i12);
        } else {
            C3086a.m4970d(c37307a, C3087b.f3582l, C3087b.f3536B0, intent.toUri(1));
            aVar.mo3138a(false, null, "CANCELED");
        }
        return true;
    }

    /* renamed from: b */
    public static boolean m3136b(C37307a c37307a, Activity activity, int i11, String str, String str2, a aVar) {
        try {
            C3086a.m4969c(c37307a, C3087b.f3582l, C3087b.f3534A0);
            activity.startActivityForResult(new Intent(str2, Uri.parse(str)), i11);
            f2839b = aVar;
            return true;
        } catch (Throwable th2) {
            aVar.mo3138a(false, null, "UNKNOWN_ERROR");
            C3086a.m4971e(c37307a, C3087b.f3582l, C3087b.f3542E0, th2);
            return false;
        }
    }

    /* renamed from: c */
    public static boolean m3137c(C37307a c37307a, Context context) {
        return C37855k.m155734E(c37307a, context, Collections.singletonList(new C32695a.b(AgooConstants.TAOBAO_PACKAGE, 0, "")));
    }
}
