package p887qj;

import android.content.Context;
import com.chaoxing.mobile.main.branch.C16961r;
import com.chaoxing.study.account.AccountManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qj.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C39292a {

    /* renamed from: a */
    public static C39292a f142892a;

    /* renamed from: a */
    public static C39292a m159901a() {
        if (f142892a == null) {
            f142892a = new C39292a();
        }
        return f142892a;
    }

    /* renamed from: b */
    public boolean m159902b(Context context) {
        if (C16961r.m65659b(context, C16961r.f60304i + AccountManager.m97946E().m97969F().getPuid()) == 1) {
            return true;
        }
        return false;
    }

    /* renamed from: c */
    public long m159903c(Context context) {
        return C16961r.m65658a(context, C16961r.f60305j + AccountManager.m97946E().m97969F().getPuid(), 5400000L);
    }

    /* renamed from: d */
    public boolean m159904d(Context context) {
        if (C16961r.m65658a(context, C16961r.f60305j + AccountManager.m97946E().m97969F().getPuid(), 0L) == 0) {
            return false;
        }
        return true;
    }

    /* renamed from: e */
    public void m159905e(Context context, long time) {
        C16961r.m65662e(context, C16961r.f60305j + AccountManager.m97946E().m97969F().getPuid(), time);
    }

    /* renamed from: f */
    public void m159906f(Context context, boolean z11) {
        C16961r.m65663f(context, C16961r.f60304i + AccountManager.m97946E().m97969F().getPuid(), z11 ? 1 : 0);
    }
}
