package p343s5;

import android.content.Context;
import androidx.annotation.MainThread;
import androidx.annotation.WorkerThread;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.chaoxing.aicommon.async2.AiCallData;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5283n;
import com.chaoxing.aicore.persistent.message.p174db.model.AiMessageCache;
import java.util.ArrayList;
import java.util.List;
import p257k5.C6099a;
import p311p4.C6610a;
import p311p4.InterfaceC6612c;
import p353t5.InterfaceC7273a;
import p363u5.AbstractC7384m;
import q50.l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s5.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7210w {
    @WorkerThread
    /* renamed from: e */
    public static C6099a m24163e(Context context, C7203p condition) {
        AiPlatform aiPlatform = AiPlatform.get(condition.f22623f);
        if (aiPlatform == AiPlatform.star) {
            return m24161c(context, condition);
        }
        if (aiPlatform == AiPlatform.coze) {
            return m24162d(context, condition);
        }
        if (aiPlatform == AiPlatform.robot) {
            return m24162d(context, condition);
        }
        if (aiPlatform == AiPlatform.learning) {
            return m24162d(context, condition);
        }
        C6099a c6099a = new C6099a();
        c6099a.m20456f(new ArrayList());
        return c6099a;
    }

    /* renamed from: b */
    public static /* synthetic */ C6099a m24160b(AiCallData aiCallData) {
        if (aiCallData.isSuccess()) {
            return (C6099a) aiCallData.getData();
        }
        C6099a c6099a = new C6099a();
        c6099a.m20456f(new ArrayList());
        return c6099a;
    }

    @WorkerThread
    /* renamed from: c */
    public static C6099a m24161c(Context context, C7203p condition) {
        InterfaceC7273a interfaceC7273aM24111J = C7202o.m24111J(context, condition.m24144a());
        List<AiMessageCache> listMo24423m = interfaceC7273aM24111J.mo24423m(condition.f22621d);
        List<AiMessageCache> listMo24425o = interfaceC7273aM24111J.mo24425o(condition.f22621d, 5);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(listMo24423m);
        arrayList.addAll(listMo24425o);
        List<AbstractC7384m> listM16191a = C5283n.m16191a(context, arrayList);
        boolean z9 = false;
        if (!arrayList.isEmpty() && interfaceC7273aM24111J.mo24413c(((AiMessageCache) arrayList.get(arrayList.size() - 1)).getCreate_time()) > 0) {
            z9 = true;
        }
        C6099a c6099a = new C6099a();
        c6099a.m20456f(listM16191a);
        c6099a.m20454d(z9);
        return c6099a;
    }

    @WorkerThread
    /* renamed from: d */
    public static C6099a m24162d(Context context, C7203p condition) {
        List<AbstractC7384m> listM16191a = C5283n.m16191a(context, C7202o.m24111J(context, condition.m24144a()).mo24424n(condition.f22619b, condition.f22621d, condition.f22623f));
        C6099a c6099a = new C6099a();
        c6099a.m20456f(listM16191a);
        c6099a.m20454d(false);
        return c6099a;
    }

    @MainThread
    /* renamed from: f */
    public static LiveData<C6099a> m24164f(Context context, final C7203p condition) {
        final Context applicationContext = context.getApplicationContext();
        return Transformations.map(C6610a.m21747c(new InterfaceC6612c() { // from class: s5.u
            @Override // p311p4.InterfaceC6612c
            public final Object doInBackground() {
                return C7210w.m24163e(applicationContext, condition);
            }
        }).execute(), new l() { // from class: s5.v
            public final Object invoke(Object obj) {
                return C7210w.m24160b((AiCallData) obj);
            }
        });
    }
}
