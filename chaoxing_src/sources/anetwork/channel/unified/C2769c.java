package anetwork.channel.unified;

import anet.channel.bytes.ByteArray;
import anet.channel.request.Request;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.cache.Cache;
import anetwork.channel.entity.C2763k;
import p865pv.C39136a;
import p904r.InterfaceC39358a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.unified.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2769c implements InterfaceRunnableC2767a {

    /* renamed from: a */
    private C2778l f2656a;

    /* renamed from: b */
    private Cache f2657b;

    /* renamed from: c */
    private volatile boolean f2658c = false;

    @Override // anet.channel.request.Cancelable
    public void cancel() {
        this.f2658c = true;
        this.f2656a.f2701a.f2642f.ret = 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        boolean zEquals;
        Cache.Entry entry;
        int i11;
        if (this.f2658c) {
            return;
        }
        C2763k c2763k = this.f2656a.f2701a;
        RequestStatistic requestStatistic = c2763k.f2642f;
        if (this.f2657b == null) {
            return;
        }
        String strM2817l = c2763k.m2817l();
        Request requestM2806a = this.f2656a.f2701a.m2806a();
        String str = requestM2806a.getHeaders().get("Cache-Control");
        boolean zEquals2 = "no-store".equals(str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!zEquals2) {
            zEquals = "no-cache".equals(str);
            entry = this.f2657b.get(strM2817l);
            if (ALog.isPrintLog(2)) {
                i11 = 2;
                ALog.m2655i("anet.CacheTask", "read cache", this.f2656a.f2703c, "hit", Boolean.valueOf(entry != null), "cost", Long.valueOf(requestStatistic.cacheTime), C39136a.f142301d, Integer.valueOf(entry != null ? entry.data.length : 0), "key", strM2817l);
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            requestStatistic.cacheTime = jCurrentTimeMillis2 - jCurrentTimeMillis;
            if (entry != null || zEquals || !entry.isFresh()) {
                if (this.f2658c) {
                    C2773g c2773g = new C2773g(this.f2656a, zEquals2 ? null : this.f2657b, entry);
                    this.f2656a.f2705e = c2773g;
                    c2773g.run();
                    return;
                }
                return;
            }
            if (this.f2656a.f2704d.compareAndSet(false, true)) {
                this.f2656a.m2848a();
                requestStatistic.ret = 1;
                requestStatistic.statusCode = 200;
                requestStatistic.msg = "SUCCESS";
                requestStatistic.protocolType = "cache";
                requestStatistic.rspEnd = jCurrentTimeMillis2;
                requestStatistic.processTime = jCurrentTimeMillis2 - requestStatistic.start;
                if (ALog.isPrintLog(i11)) {
                    C2778l c2778l = this.f2656a;
                    ALog.m2655i("anet.CacheTask", "hit fresh cache", c2778l.f2703c, "URL", c2778l.f2701a.m2816k().urlString());
                }
                this.f2656a.f2702b.onResponseCode(200, entry.responseHeaders);
                InterfaceC39358a interfaceC39358a = this.f2656a.f2702b;
                byte[] bArr = entry.data;
                interfaceC39358a.mo2802a(1, bArr.length, ByteArray.wrap(bArr));
                this.f2656a.f2702b.mo2803b(new DefaultFinishEvent(200, "SUCCESS", requestM2806a));
                return;
            }
            return;
        }
        this.f2657b.remove(strM2817l);
        zEquals = false;
        entry = null;
        i11 = 2;
        long jCurrentTimeMillis22 = System.currentTimeMillis();
        requestStatistic.cacheTime = jCurrentTimeMillis22 - jCurrentTimeMillis;
        if (entry != null) {
        }
        if (this.f2658c) {
        }
    }

    public C2769c(C2778l c2778l, Cache cache) {
        this.f2656a = null;
        this.f2657b = null;
        this.f2656a = c2778l;
        this.f2657b = cache;
    }
}
