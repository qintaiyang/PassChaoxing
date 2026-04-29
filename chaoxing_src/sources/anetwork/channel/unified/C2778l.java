package anetwork.channel.unified;

import anetwork.channel.entity.C2763k;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import p904r.InterfaceC39358a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.unified.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2778l {

    /* renamed from: a */
    public final C2763k f2701a;

    /* renamed from: b */
    public InterfaceC39358a f2702b;

    /* renamed from: c */
    public final String f2703c;

    /* renamed from: d */
    public volatile AtomicBoolean f2704d = new AtomicBoolean();

    /* renamed from: e */
    public volatile InterfaceRunnableC2767a f2705e = null;

    /* renamed from: f */
    public volatile Future f2706f = null;

    /* renamed from: a */
    public void m2848a() {
        Future future = this.f2706f;
        if (future != null) {
            future.cancel(true);
            this.f2706f = null;
        }
    }

    /* renamed from: b */
    public void m2849b() {
        if (this.f2705e != null) {
            this.f2705e.cancel();
            this.f2705e = null;
        }
    }

    public C2778l(C2763k c2763k, InterfaceC39358a interfaceC39358a) {
        this.f2701a = c2763k;
        this.f2703c = c2763k.f2645i;
        this.f2702b = interfaceC39358a;
    }
}
