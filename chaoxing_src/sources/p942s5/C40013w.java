package p942s5;

import android.content.Context;
import androidx.annotation.MainThread;
import androidx.annotation.WorkerThread;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.chaoxing.aicommon.async2.AiCallData;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5809n;
import com.chaoxing.aicore.persistent.message.p207db.model.AiMessageCache;
import java.util.ArrayList;
import java.util.List;
import p707k5.C35263a;
import p850p4.C38902a;
import p850p4.InterfaceC38904c;
import p957t5.InterfaceC40192a;
import p978u5.AbstractC40454m;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s5.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40013w {
    @WorkerThread
    /* renamed from: e */
    public static C35263a m162678e(Context context, C40006p condition) {
        AiPlatform aiPlatform = AiPlatform.get(condition.f145897f);
        if (aiPlatform == AiPlatform.star) {
            return m162676c(context, condition);
        }
        if (aiPlatform == AiPlatform.coze) {
            return m162677d(context, condition);
        }
        if (aiPlatform == AiPlatform.robot) {
            return m162677d(context, condition);
        }
        if (aiPlatform == AiPlatform.learning) {
            return m162677d(context, condition);
        }
        C35263a c35263a = new C35263a();
        c35263a.m140343f(new ArrayList());
        return c35263a;
    }

    /* renamed from: b */
    public static /* synthetic */ C35263a m162675b(AiCallData aiCallData) {
        if (aiCallData.isSuccess()) {
            return (C35263a) aiCallData.getData();
        }
        C35263a c35263a = new C35263a();
        c35263a.m140343f(new ArrayList());
        return c35263a;
    }

    @WorkerThread
    /* renamed from: c */
    public static C35263a m162676c(Context context, C40006p condition) {
        InterfaceC40192a interfaceC40192aM162626J = C40005o.m162626J(context, condition.m162659a());
        List<AiMessageCache> listMo163323m = interfaceC40192aM162626J.mo163323m(condition.f145895d);
        List<AiMessageCache> listMo163325o = interfaceC40192aM162626J.mo163325o(condition.f145895d, 5);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(listMo163323m);
        arrayList.addAll(listMo163325o);
        List<AbstractC40454m> listM19451a = C5809n.m19451a(context, arrayList);
        boolean z11 = false;
        if (!arrayList.isEmpty() && interfaceC40192aM162626J.mo163313c(((AiMessageCache) arrayList.get(arrayList.size() - 1)).getCreate_time()) > 0) {
            z11 = true;
        }
        C35263a c35263a = new C35263a();
        c35263a.m140343f(listM19451a);
        c35263a.m140341d(z11);
        return c35263a;
    }

    @WorkerThread
    /* renamed from: d */
    public static C35263a m162677d(Context context, C40006p condition) {
        List<AbstractC40454m> listM19451a = C5809n.m19451a(context, C40005o.m162626J(context, condition.m162659a()).mo163324n(condition.f145893b, condition.f145895d, condition.f145897f));
        C35263a c35263a = new C35263a();
        c35263a.m140343f(listM19451a);
        c35263a.m140341d(false);
        return c35263a;
    }

    @MainThread
    /* renamed from: f */
    public static LiveData<C35263a> m162679f(Context context, final C40006p condition) {
        final Context applicationContext = context.getApplicationContext();
        return Transformations.map(C38902a.m158854c(new InterfaceC38904c() { // from class: s5.u
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return C40013w.m162678e(applicationContext, condition);
            }
        }).execute(), new InterfaceC39210l() { // from class: s5.v
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C40013w.m162675b((AiCallData) obj);
            }
        });
    }
}
