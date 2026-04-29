package sk;

import android.content.Context;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.office.bean.RemindInfo;
import com.chaoxing.mobile.office.utils.C20074a;
import com.chaoxing.mobile.office.utils.C20089e1;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.study.account.AccountManager;
import java.util.Iterator;
import java.util.List;
import sk.C40065d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: sk.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C40066e extends C40067f {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: sk.e$a */
    public class a extends C40065d.d {

        /* renamed from: a */
        public final /* synthetic */ Context f146024a;

        /* renamed from: b */
        public final /* synthetic */ boolean f146025b;

        public a(final Context val$context, final boolean val$quickPunch) {
            this.f146024a = val$context;
            this.f146025b = val$quickPunch;
        }

        @Override // sk.C40065d.d
        /* renamed from: a */
        public void mo162826a() {
            if (!AccountManager.m97946E().m98012c0()) {
                List<RemindInfo> listM162915g = C40072k.m162909d(this.f146024a.getApplicationContext()).m162915g(AccountManager.m97946E().m97969F().getPuid());
                if (!C22766f.m91330a(listM162915g)) {
                    Iterator<RemindInfo> it = listM162915g.iterator();
                    while (it.hasNext()) {
                        RemindInfo remindInfoM79194a = C20074a.m79194a(this.f146025b, this.f146024a, it.next());
                        if (remindInfoM79194a != null) {
                            C40072k.m162909d(this.f146024a).m162918j(remindInfoM79194a);
                        }
                    }
                }
                C20089e1.m79262C(this.f146024a);
            }
            C40066e.this.m162833c();
        }
    }

    /* renamed from: g */
    public void m162830g(Context context, boolean quickPunch) {
        try {
            this.f146028a.m162823c(new a(context, quickPunch));
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(C40067f.f146027d, (String) null, e11);
        }
    }
}
