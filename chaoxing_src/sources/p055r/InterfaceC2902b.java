package p055r;

import anet.channel.request.Request;
import java.util.concurrent.Future;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface InterfaceC2902b {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: r.b$a */
    public interface a {
        /* renamed from: a */
        Future mo1918a(Request request, InterfaceC2901a interfaceC2901a);

        InterfaceC2901a callback();

        Request request();
    }

    /* renamed from: a */
    Future m4217a(a aVar);
}
