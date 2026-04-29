package anetwork.channel.unified;

import anetwork.channel.entity.C2567k;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import p055r.InterfaceC2901a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.unified.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2582l {

    /* renamed from: a */
    public final C2567k f1971a;

    /* renamed from: b */
    public InterfaceC2901a f1972b;

    /* renamed from: c */
    public final String f1973c;

    /* renamed from: d */
    public volatile AtomicBoolean f1974d = new AtomicBoolean();

    /* renamed from: e */
    public volatile InterfaceRunnableC2571a f1975e = null;

    /* renamed from: f */
    public volatile Future f1976f = null;

    /* renamed from: a */
    public void m1912a() {
        Future future = this.f1976f;
        if (future != null) {
            future.cancel(true);
            this.f1976f = null;
        }
    }

    /* renamed from: b */
    public void m1913b() {
        if (this.f1975e != null) {
            this.f1975e.cancel();
            this.f1975e = null;
        }
    }

    public C2582l(C2567k c2567k, InterfaceC2901a interfaceC2901a) {
        this.f1971a = c2567k;
        this.f1973c = c2567k.f1915i;
        this.f1972b = interfaceC2901a;
    }
}
