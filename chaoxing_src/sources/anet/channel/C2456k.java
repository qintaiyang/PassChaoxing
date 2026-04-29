package anet.channel;

import anet.channel.util.HttpConstant;
import java.util.Map;
import p281n.InterfaceC6255b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2456k implements InterfaceC6255b {

    /* renamed from: a */
    final /* synthetic */ RunnableC2455j f1415a;

    public C2456k(RunnableC2455j runnableC2455j) {
        this.f1415a = runnableC2455j;
    }

    @Override // p281n.InterfaceC6255b
    public boolean handleCache(String str, Map<String, String> map) {
        return "weex".equals(map.get(HttpConstant.F_REFER));
    }
}
