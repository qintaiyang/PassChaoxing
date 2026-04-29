package p770mj;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.chaoxing.study.mine.C24702w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: mj.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C37762k {
    /* renamed from: b */
    public static void m155292b(Context context, String uId) {
        m155293c(context, uId, null);
    }

    /* renamed from: a */
    public static void m155291a(Context context, String uId, String pUid) {
        Intent intentM101055b = C24702w.m101055b(context, pUid, uId);
        if (!Activity.class.isInstance(context)) {
            intentM101055b.addFlags(268435456);
        }
        context.startActivity(intentM101055b);
    }

    /* renamed from: c */
    public static void m155293c(Context context, String uId, String pUid) {
        Intent intentM101055b = C24702w.m101055b(context, pUid, uId);
        if (!Activity.class.isInstance(context)) {
            intentM101055b.addFlags(268435456);
        }
        context.startActivity(intentM101055b);
    }

    /* renamed from: d */
    public static void m155294d(Context context, String puId) {
        Intent intentM101054a = C24702w.m101054a(context, puId);
        if (!Activity.class.isInstance(context)) {
            intentM101054a.addFlags(268435456);
        }
        context.startActivity(intentM101054a);
    }

    /* renamed from: e */
    public static void m155295e(Fragment fragment, String puId, int requestCode) {
        fragment.startActivityForResult(C24702w.m101054a(fragment.getContext(), puId), requestCode);
    }
}
