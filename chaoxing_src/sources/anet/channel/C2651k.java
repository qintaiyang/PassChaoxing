package anet.channel;

import anet.channel.util.HttpConstant;
import java.util.Map;
import p771n.InterfaceC37825b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2651k implements InterfaceC37825b {

    /* renamed from: a */
    final /* synthetic */ RunnableC2650j f2145a;

    public C2651k(RunnableC2650j runnableC2650j) {
        this.f2145a = runnableC2650j;
    }

    @Override // p771n.InterfaceC37825b
    public boolean handleCache(String str, Map<String, String> map) {
        return "weex".equals(map.get(HttpConstant.F_REFER));
    }
}
