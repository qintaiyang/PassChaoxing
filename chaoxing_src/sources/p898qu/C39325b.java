package p898qu;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qu.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C39325b {

    /* renamed from: a */
    public final List<C39326c> f142990a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: qu.b$b */
    public static final class b {

        /* renamed from: a */
        public static final C39325b f142991a = new C39325b();
    }

    public C39325b() {
        ArrayList arrayList = new ArrayList();
        this.f142990a = arrayList;
        arrayList.add(new C39326c("https://xingyun.chaoxing.com/app/collect/mobileInfo"));
        arrayList.add(new C39326c("https://xingyun.chaoxing.com/app/collect"));
    }

    /* renamed from: b */
    public static C39325b m160054b() {
        return b.f142991a;
    }

    /* renamed from: a */
    public void m160055a(InterfaceC39324a netFilter) {
        List<C39326c> listM160053a;
        if (netFilter == null || (listM160053a = netFilter.m160053a()) == null || !listM160053a.isEmpty()) {
            return;
        }
        this.f142990a.addAll(listM160053a);
    }

    /* renamed from: c */
    public boolean m160056c(String url) {
        return this.f142990a.contains(new C39326c(url));
    }
}
