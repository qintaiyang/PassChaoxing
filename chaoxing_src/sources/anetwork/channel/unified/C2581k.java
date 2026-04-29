package anetwork.channel.unified;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.core.app.NotificationCompat;
import anet.channel.RequestCb;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.bytes.ByteArray;
import anet.channel.entity.ConnType;
import anet.channel.flow.FlowStat;
import anet.channel.flow.NetworkAnalysis;
import anet.channel.monitor.C2457b;
import anet.channel.request.Request;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.statist.RequestStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.ErrorConstant;
import anet.channel.util.HttpConstant;
import anet.channel.util.HttpHelper;
import anet.channel.util.HttpUrl;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.cache.C2550a;
import anetwork.channel.cache.Cache;
import anetwork.channel.cookie.C2551a;
import anetwork.channel.unified.C2577g;
import com.chaoxing.android.content.SpProvider;
import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import p052o.C2896b;
import p055r.InterfaceC2901a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.unified.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2581k implements RequestCb {

    /* renamed from: a */
    public final /* synthetic */ Request f1968a;

    /* renamed from: b */
    public final /* synthetic */ RequestStatistic f1969b;

    /* renamed from: c */
    public final /* synthetic */ C2577g f1970c;

    public C2581k(C2577g c2577g, Request request, RequestStatistic requestStatistic) {
        this.f1970c = c2577g;
        this.f1968a = request;
        this.f1969b = requestStatistic;
    }

    @Override // anet.channel.RequestCb
    public void onDataReceive(ByteArray byteArray, boolean z) {
        if (this.f1970c.f1945h.get()) {
            return;
        }
        C2577g c2577g = this.f1970c;
        if (c2577g.f1947j == 0) {
            ALog.m1719i(C2577g.TAG, "[onDataReceive] receive first data chunk!", c2577g.f1938a.f1973c, new Object[0]);
        }
        if (z) {
            ALog.m1719i(C2577g.TAG, "[onDataReceive] receive last data chunk!", this.f1970c.f1938a.f1973c, new Object[0]);
        }
        C2577g c2577g2 = this.f1970c;
        int i2 = c2577g2.f1947j + 1;
        c2577g2.f1947j = i2;
        try {
            C2577g.a aVar = c2577g2.f1950m;
            if (aVar != null) {
                aVar.f1953c.add(byteArray);
                if (this.f1969b.recDataSize > PlaybackStateCompat.ACTION_PREPARE_FROM_URI || z) {
                    C2577g c2577g3 = this.f1970c;
                    c2577g3.f1947j = c2577g3.f1950m.m1910a(c2577g3.f1938a.f1972b, c2577g3.f1946i);
                    C2577g c2577g4 = this.f1970c;
                    c2577g4.f1948k = true;
                    c2577g4.f1949l = c2577g4.f1947j > 1;
                    c2577g4.f1950m = null;
                }
            } else {
                c2577g2.f1938a.f1972b.mo1866a(i2, c2577g2.f1946i, byteArray);
                this.f1970c.f1949l = true;
            }
            ByteArrayOutputStream byteArrayOutputStream = this.f1970c.f1941d;
            if (byteArrayOutputStream != null) {
                byteArrayOutputStream.write(byteArray.getBuffer(), 0, byteArray.getDataLength());
                if (z) {
                    String strM1881l = this.f1970c.f1938a.f1971a.m1881l();
                    C2577g c2577g5 = this.f1970c;
                    c2577g5.f1940c.data = c2577g5.f1941d.toByteArray();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C2577g c2577g6 = this.f1970c;
                    c2577g6.f1939b.put(strM1881l, c2577g6.f1940c);
                    ALog.m1719i(C2577g.TAG, "write cache", this.f1970c.f1938a.f1973c, "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), "size", Integer.valueOf(this.f1970c.f1940c.data.length), SpProvider.f3706h, strM1881l);
                }
            }
        } catch (Exception e2) {
            ALog.m1720w(C2577g.TAG, "[onDataReceive] error.", this.f1970c.f1938a.f1973c, e2, new Object[0]);
        }
    }

    @Override // anet.channel.RequestCb
    public void onFinish(int i2, String str, RequestStatistic requestStatistic) {
        String strValueOf;
        DefaultFinishEvent defaultFinishEvent;
        if (this.f1970c.f1945h.getAndSet(true)) {
            return;
        }
        int i3 = 3;
        if (ALog.isPrintLog(2)) {
            ALog.m1719i(C2577g.TAG, "[onFinish]", this.f1970c.f1938a.f1973c, "code", Integer.valueOf(i2), NotificationCompat.CATEGORY_MESSAGE, str);
        }
        if (i2 < 0) {
            try {
                if (this.f1970c.f1938a.f1971a.m1878i()) {
                    C2577g c2577g = this.f1970c;
                    if (!c2577g.f1948k && !c2577g.f1949l) {
                        ALog.m1718e(C2577g.TAG, "clear response buffer and retry", c2577g.f1938a.f1973c, new Object[0]);
                        C2577g.a aVar = this.f1970c.f1950m;
                        if (aVar != null) {
                            if (!aVar.f1953c.isEmpty()) {
                                i3 = 4;
                            }
                            requestStatistic.roaming = i3;
                            this.f1970c.f1950m.m1911b();
                            this.f1970c.f1950m = null;
                        }
                        if (this.f1970c.f1938a.f1971a.f1911e == 0) {
                            requestStatistic.firstProtocol = requestStatistic.protocolType;
                            requestStatistic.firstErrorCode = requestStatistic.tnetErrorCode != 0 ? requestStatistic.tnetErrorCode : i2;
                        }
                        this.f1970c.f1938a.f1971a.m1885p();
                        this.f1970c.f1938a.f1974d = new AtomicBoolean();
                        C2577g c2577g2 = this.f1970c;
                        C2582l c2582l = c2577g2.f1938a;
                        c2582l.f1975e = new C2577g(c2582l, c2577g2.f1939b, c2577g2.f1940c);
                        if (requestStatistic.tnetErrorCode != 0) {
                            strValueOf = i2 + "|" + requestStatistic.protocolType + "|" + requestStatistic.tnetErrorCode;
                            requestStatistic.tnetErrorCode = 0;
                        } else {
                            strValueOf = String.valueOf(i2);
                        }
                        requestStatistic.appendErrorTrace(strValueOf);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        requestStatistic.retryCostTime += jCurrentTimeMillis - requestStatistic.start;
                        requestStatistic.start = jCurrentTimeMillis;
                        ThreadPoolExecutorFactory.submitPriorityTask(this.f1970c.f1938a.f1975e, ThreadPoolExecutorFactory.Priority.HIGH);
                        return;
                    }
                    requestStatistic.msg += ":回调后触发重试";
                    C2577g c2577g3 = this.f1970c;
                    if (c2577g3.f1949l) {
                        requestStatistic.roaming = 2;
                    } else if (c2577g3.f1948k) {
                        requestStatistic.roaming = 1;
                    }
                    ALog.m1718e(C2577g.TAG, "Cannot retry request after onHeader/onDataReceived callback!", c2577g3.f1938a.f1973c, new Object[0]);
                }
            } catch (Exception unused) {
                return;
            }
        }
        C2577g c2577g4 = this.f1970c;
        C2577g.a aVar2 = c2577g4.f1950m;
        if (aVar2 != null) {
            aVar2.m1910a(c2577g4.f1938a.f1972b, c2577g4.f1946i);
        }
        this.f1970c.f1938a.m1912a();
        requestStatistic.isDone.set(true);
        if (this.f1970c.f1938a.f1971a.m1884o() && requestStatistic.contentLength != 0 && requestStatistic.contentLength != requestStatistic.rspBodyDeflateSize) {
            requestStatistic.ret = 0;
            i2 = ErrorConstant.ERROR_DATA_LENGTH_NOT_MATCH;
            requestStatistic.statusCode = ErrorConstant.ERROR_DATA_LENGTH_NOT_MATCH;
            str = ErrorConstant.getErrMsg(ErrorConstant.ERROR_DATA_LENGTH_NOT_MATCH);
            requestStatistic.msg = str;
            C2577g c2577g5 = this.f1970c;
            ALog.m1718e(C2577g.TAG, "received data length not match with content-length", c2577g5.f1938a.f1973c, "content-length", Integer.valueOf(c2577g5.f1946i), "recDataLength", Long.valueOf(requestStatistic.rspBodyDeflateSize));
            ExceptionStatistic exceptionStatistic = new ExceptionStatistic(ErrorConstant.ERROR_DATA_LENGTH_NOT_MATCH, str, "rt");
            exceptionStatistic.url = this.f1970c.f1938a.f1971a.m1881l();
            AppMonitor.getInstance().commitStat(exceptionStatistic);
        }
        if (i2 != 304 || this.f1970c.f1940c == null) {
            defaultFinishEvent = new DefaultFinishEvent(i2, str, this.f1968a);
        } else {
            requestStatistic.protocolType = "cache";
            defaultFinishEvent = new DefaultFinishEvent(200, str, this.f1968a);
        }
        this.f1970c.f1938a.f1972b.mo1867b(defaultFinishEvent);
        if (i2 >= 0) {
            C2457b.m1529a().m1534a(requestStatistic.sendStart, requestStatistic.rspEnd, requestStatistic.rspHeadDeflateSize + requestStatistic.rspBodyDeflateSize);
        } else {
            requestStatistic.netType = NetworkStatusHelper.getNetworkSubType();
        }
        NetworkAnalysis.getInstance().commitFlow(new FlowStat(this.f1970c.f1942e, requestStatistic));
    }

    @Override // anet.channel.RequestCb
    public void onResponseCode(int i2, Map<String, List<String>> map) {
        String singleHeaderFieldByKey;
        if (this.f1970c.f1945h.get()) {
            return;
        }
        if (ALog.isPrintLog(2)) {
            ALog.m1719i(C2577g.TAG, "onResponseCode", this.f1968a.getSeq(), "code", Integer.valueOf(i2));
            ALog.m1719i(C2577g.TAG, "onResponseCode", this.f1968a.getSeq(), "headers", map);
        }
        if (HttpHelper.checkRedirect(this.f1968a, i2) && (singleHeaderFieldByKey = HttpHelper.getSingleHeaderFieldByKey(map, HttpConstant.LOCATION)) != null) {
            HttpUrl httpUrl = HttpUrl.parse(singleHeaderFieldByKey);
            if (httpUrl != null) {
                if (this.f1970c.f1945h.compareAndSet(false, true)) {
                    httpUrl.lockScheme();
                    this.f1970c.f1938a.f1971a.m1873d(httpUrl);
                    this.f1970c.f1938a.f1974d = new AtomicBoolean();
                    C2582l c2582l = this.f1970c.f1938a;
                    c2582l.f1975e = new C2577g(c2582l, null, null);
                    this.f1969b.recordRedirect(i2, httpUrl.simpleUrlString());
                    this.f1969b.locationUrl = singleHeaderFieldByKey;
                    ThreadPoolExecutorFactory.submitPriorityTask(this.f1970c.f1938a.f1975e, ThreadPoolExecutorFactory.Priority.HIGH);
                    return;
                }
                return;
            }
            ALog.m1718e(C2577g.TAG, "redirect url is invalid!", this.f1968a.getSeq(), "redirect url", singleHeaderFieldByKey);
        }
        try {
            this.f1970c.f1938a.m1912a();
            C2551a.m1803l(this.f1970c.f1938a.f1971a.m1881l(), map);
            this.f1970c.f1946i = HttpHelper.parseContentLength(map);
            String strM1881l = this.f1970c.f1938a.f1971a.m1881l();
            C2577g c2577g = this.f1970c;
            Cache.Entry entry = c2577g.f1940c;
            if (entry != null && i2 == 304) {
                entry.responseHeaders.putAll(map);
                Cache.Entry entryM1789b = C2550a.m1789b(map);
                if (entryM1789b != null) {
                    long j2 = entryM1789b.ttl;
                    Cache.Entry entry2 = this.f1970c.f1940c;
                    if (j2 > entry2.ttl) {
                        entry2.ttl = j2;
                    }
                }
                C2577g c2577g2 = this.f1970c;
                c2577g2.f1938a.f1972b.onResponseCode(200, c2577g2.f1940c.responseHeaders);
                C2577g c2577g3 = this.f1970c;
                InterfaceC2901a interfaceC2901a = c2577g3.f1938a.f1972b;
                byte[] bArr = c2577g3.f1940c.data;
                interfaceC2901a.mo1866a(1, bArr.length, ByteArray.wrap(bArr));
                long jCurrentTimeMillis = System.currentTimeMillis();
                C2577g c2577g4 = this.f1970c;
                c2577g4.f1939b.put(strM1881l, c2577g4.f1940c);
                ALog.m1719i(C2577g.TAG, "update cache", this.f1970c.f1938a.f1973c, "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), SpProvider.f3706h, strM1881l);
                return;
            }
            if (c2577g.f1939b != null) {
                if ("no-store".equals(HttpHelper.getSingleHeaderFieldByKey(map, HttpConstant.CACHE_CONTROL))) {
                    this.f1970c.f1939b.remove(strM1881l);
                } else {
                    C2577g c2577g5 = this.f1970c;
                    Cache.Entry entryM1789b2 = C2550a.m1789b(map);
                    c2577g5.f1940c = entryM1789b2;
                    if (entryM1789b2 != null) {
                        HttpHelper.removeHeaderFiledByKey(map, HttpConstant.CACHE_CONTROL);
                        map.put(HttpConstant.CACHE_CONTROL, Arrays.asList("no-store"));
                        C2577g c2577g6 = this.f1970c;
                        int i3 = this.f1970c.f1946i;
                        if (i3 == 0) {
                            i3 = 5120;
                        }
                        c2577g6.f1941d = new ByteArrayOutputStream(i3);
                    }
                }
            }
            map.put(HttpConstant.X_PROTOCOL, Arrays.asList(this.f1969b.protocolType));
            if (!ConnType.PK_OPEN.equalsIgnoreCase(HttpHelper.getSingleHeaderFieldByKey(map, HttpConstant.STREAMING_PARSER)) && C2896b.m4209s()) {
                C2577g c2577g7 = this.f1970c;
                if (c2577g7.f1946i <= 131072) {
                    c2577g7.f1950m = new C2577g.a(i2, map);
                    return;
                }
            }
            this.f1970c.f1938a.f1972b.onResponseCode(i2, map);
            this.f1970c.f1948k = true;
        } catch (Exception e2) {
            ALog.m1720w(C2577g.TAG, "[onResponseCode] error.", this.f1970c.f1938a.f1973c, e2, new Object[0]);
        }
    }
}
