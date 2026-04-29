package su;

import com.networkbench.C29105a;
import okhttp3.Call;
import okhttp3.EventListener;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: su.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40095d implements EventListener.Factory {

    /* renamed from: a */
    public EventListener.Factory f146124a;

    /* renamed from: a */
    public void m162997a(EventListener.Factory factory) {
        if (factory == null || (factory instanceof C40095d) || factory.getClass().getName().startsWith(C29105a.f109743b) || factory.getClass().getName().startsWith("com.newlen")) {
            return;
        }
        this.f146124a = factory;
    }

    @Override // okhttp3.EventListener.Factory
    public EventListener create(Call call) {
        EventListener.Factory factory = this.f146124a;
        return factory != null ? new C40096e(factory.create(call)) : new C40096e();
    }
}
