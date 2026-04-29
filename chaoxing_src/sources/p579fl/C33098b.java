package p579fl;

import android.content.Context;
import com.chaoxing.study.account.AccountManager;
import ie.C33967m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: fl.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C33098b {

    /* renamed from: a */
    public static final String f127317a = "sp_push_";

    /* renamed from: b */
    public static final String f127318b = "_status";

    /* renamed from: a */
    public static int m134477a(Context context) {
        return C33967m.m137204k(context, f127317a, "_status_" + AccountManager.m97946E().m97969F().getPuid(), 1);
    }

    /* renamed from: b */
    public static void m134478b(Context context, int status) {
        C33967m.m137216w(context, f127317a, "_status_" + AccountManager.m97946E().m97969F().getPuid(), status);
    }
}
