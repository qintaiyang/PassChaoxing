package anetwork.channel.unified;

import anet.channel.bytes.ByteArray;
import anet.channel.request.Request;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import anet.channel.util.HttpConstant;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.cache.Cache;
import anetwork.channel.entity.C2567k;
import com.chaoxing.android.content.SpProvider;
import p055r.InterfaceC2901a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.unified.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2573c implements InterfaceRunnableC2571a {

    /* renamed from: a */
    private C2582l f1926a;

    /* renamed from: b */
    private Cache f1927b;

    /* renamed from: c */
    private volatile boolean f1928c = false;

    @Override // anet.channel.request.Cancelable
    public void cancel() {
        this.f1928c = true;
        this.f1926a.f1971a.f1912f.ret = 2;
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
        int i2;
        if (this.f1928c) {
            return;
        }
        C2567k c2567k = this.f1926a.f1971a;
        RequestStatistic requestStatistic = c2567k.f1912f;
        if (this.f1927b == null) {
            return;
        }
        String strM1881l = c2567k.m1881l();
        Request requestM1870a = this.f1926a.f1971a.m1870a();
        String str = requestM1870a.getHeaders().get(HttpConstant.CACHE_CONTROL);
        boolean zEquals2 = "no-store".equals(str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!zEquals2) {
            zEquals = "no-cache".equals(str);
            entry = this.f1927b.get(strM1881l);
            if (ALog.isPrintLog(2)) {
                i2 = 2;
                ALog.m1719i("anet.CacheTask", "read cache", this.f1926a.f1973c, "hit", Boolean.valueOf(entry != null), "cost", Long.valueOf(requestStatistic.cacheTime), "length", Integer.valueOf(entry != null ? entry.data.length : 0), SpProvider.f3706h, strM1881l);
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            requestStatistic.cacheTime = jCurrentTimeMillis2 - jCurrentTimeMillis;
            if (entry != null || zEquals || !entry.isFresh()) {
                if (this.f1928c) {
                    C2577g c2577g = new C2577g(this.f1926a, zEquals2 ? null : this.f1927b, entry);
                    this.f1926a.f1975e = c2577g;
                    c2577g.run();
                    return;
                }
                return;
            }
            if (this.f1926a.f1974d.compareAndSet(false, true)) {
                this.f1926a.m1912a();
                requestStatistic.ret = 1;
                requestStatistic.statusCode = 200;
                requestStatistic.msg = HttpConstant.SUCCESS;
                requestStatistic.protocolType = "cache";
                requestStatistic.rspEnd = jCurrentTimeMillis2;
                requestStatistic.processTime = jCurrentTimeMillis2 - requestStatistic.start;
                if (ALog.isPrintLog(i2)) {
                    C2582l c2582l = this.f1926a;
                    ALog.m1719i("anet.CacheTask", "hit fresh cache", c2582l.f1973c, "URL", c2582l.f1971a.m1880k().urlString());
                }
                this.f1926a.f1972b.onResponseCode(200, entry.responseHeaders);
                InterfaceC2901a interfaceC2901a = this.f1926a.f1972b;
                byte[] bArr = entry.data;
                interfaceC2901a.mo1866a(1, bArr.length, ByteArray.wrap(bArr));
                this.f1926a.f1972b.mo1867b(new DefaultFinishEvent(200, HttpConstant.SUCCESS, requestM1870a));
                return;
            }
            return;
        }
        this.f1927b.remove(strM1881l);
        zEquals = false;
        entry = null;
        i2 = 2;
        long jCurrentTimeMillis22 = System.currentTimeMillis();
        requestStatistic.cacheTime = jCurrentTimeMillis22 - jCurrentTimeMillis;
        if (entry != null) {
        }
        if (this.f1928c) {
        }
    }

    public C2573c(C2582l c2582l, Cache cache) {
        this.f1926a = null;
        this.f1927b = null;
        this.f1926a = c2582l;
        this.f1927b = cache;
    }
}
