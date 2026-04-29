package anetwork.channel.unified;

import anet.channel.RequestCb;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.bytes.ByteArray;
import anet.channel.entity.ConnType;
import anet.channel.flow.FlowStat;
import anet.channel.flow.NetworkAnalysis;
import anet.channel.monitor.C2458b;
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
import anetwork.channel.cache.C2551a;
import anetwork.channel.cache.Cache;
import anetwork.channel.cookie.C2552a;
import anetwork.channel.unified.C2578g;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import p291o.C6301b;
import p326r.InterfaceC6725a;
import xcrash.TombstoneParser;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.unified.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2582k implements RequestCb {

    /* renamed from: a */
    public final /* synthetic */ Request f1968a;

    /* renamed from: b */
    public final /* synthetic */ RequestStatistic f1969b;

    /* renamed from: c */
    public final /* synthetic */ C2578g f1970c;

    public C2582k(C2578g c2578g, Request request, RequestStatistic requestStatistic) {
        this.f1970c = c2578g;
        this.f1968a = request;
        this.f1969b = requestStatistic;
    }

    @Override // anet.channel.RequestCb
    public void onDataReceive(ByteArray byteArray, boolean z9) {
        if (this.f1970c.f1945h.get()) {
            return;
        }
        C2578g c2578g = this.f1970c;
        if (c2578g.f1947j == 0) {
            ALog.m1719i(C2578g.TAG, "[onDataReceive] receive first data chunk!", c2578g.f1938a.f1973c, new Object[0]);
        }
        if (z9) {
            ALog.m1719i(C2578g.TAG, "[onDataReceive] receive last data chunk!", this.f1970c.f1938a.f1973c, new Object[0]);
        }
        C2578g c2578g2 = this.f1970c;
        int i9 = c2578g2.f1947j + 1;
        c2578g2.f1947j = i9;
        try {
            C2578g.a aVar = c2578g2.f1950m;
            if (aVar != null) {
                aVar.f1953c.add(byteArray);
                if (this.f1969b.recDataSize > 131072 || z9) {
                    C2578g c2578g3 = this.f1970c;
                    c2578g3.f1947j = c2578g3.f1950m.m1910a(c2578g3.f1938a.f1972b, c2578g3.f1946i);
                    C2578g c2578g4 = this.f1970c;
                    c2578g4.f1948k = true;
                    c2578g4.f1949l = c2578g4.f1947j > 1;
                    c2578g4.f1950m = null;
                }
            } else {
                c2578g2.f1938a.f1972b.mo1866a(i9, c2578g2.f1946i, byteArray);
                this.f1970c.f1949l = true;
            }
            ByteArrayOutputStream byteArrayOutputStream = this.f1970c.f1941d;
            if (byteArrayOutputStream != null) {
                byteArrayOutputStream.write(byteArray.getBuffer(), 0, byteArray.getDataLength());
                if (z9) {
                    String strM1881l = this.f1970c.f1938a.f1971a.m1881l();
                    C2578g c2578g5 = this.f1970c;
                    c2578g5.f1940c.data = c2578g5.f1941d.toByteArray();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C2578g c2578g6 = this.f1970c;
                    c2578g6.f1939b.put(strM1881l, c2578g6.f1940c);
                    ALog.m1719i(C2578g.TAG, "write cache", this.f1970c.f1938a.f1973c, "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), "size", Integer.valueOf(this.f1970c.f1940c.data.length), "key", strM1881l);
                }
            }
        } catch (Exception e10) {
            ALog.m1720w(C2578g.TAG, "[onDataReceive] error.", this.f1970c.f1938a.f1973c, e10, new Object[0]);
        }
    }

    @Override // anet.channel.RequestCb
    public void onFinish(int i9, String str, RequestStatistic requestStatistic) {
        String strValueOf;
        DefaultFinishEvent defaultFinishEvent;
        if (this.f1970c.f1945h.getAndSet(true)) {
            return;
        }
        int i10 = 3;
        if (ALog.isPrintLog(2)) {
            ALog.m1719i(C2578g.TAG, "[onFinish]", this.f1970c.f1938a.f1973c, TombstoneParser.f24050v, Integer.valueOf(i9), "msg", str);
        }
        if (i9 < 0) {
            try {
                if (this.f1970c.f1938a.f1971a.m1878i()) {
                    C2578g c2578g = this.f1970c;
                    if (!c2578g.f1948k && !c2578g.f1949l) {
                        ALog.m1718e(C2578g.TAG, "clear response buffer and retry", c2578g.f1938a.f1973c, new Object[0]);
                        C2578g.a aVar = this.f1970c.f1950m;
                        if (aVar != null) {
                            if (!aVar.f1953c.isEmpty()) {
                                i10 = 4;
                            }
                            requestStatistic.roaming = i10;
                            this.f1970c.f1950m.m1911b();
                            this.f1970c.f1950m = null;
                        }
                        if (this.f1970c.f1938a.f1971a.f1911e == 0) {
                            requestStatistic.firstProtocol = requestStatistic.protocolType;
                            requestStatistic.firstErrorCode = requestStatistic.tnetErrorCode != 0 ? requestStatistic.tnetErrorCode : i9;
                        }
                        this.f1970c.f1938a.f1971a.m1885p();
                        this.f1970c.f1938a.f1974d = new AtomicBoolean();
                        C2578g c2578g2 = this.f1970c;
                        C2583l c2583l = c2578g2.f1938a;
                        c2583l.f1975e = new C2578g(c2583l, c2578g2.f1939b, c2578g2.f1940c);
                        if (requestStatistic.tnetErrorCode != 0) {
                            strValueOf = i9 + "|" + requestStatistic.protocolType + "|" + requestStatistic.tnetErrorCode;
                            requestStatistic.tnetErrorCode = 0;
                        } else {
                            strValueOf = String.valueOf(i9);
                        }
                        requestStatistic.appendErrorTrace(strValueOf);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        requestStatistic.retryCostTime += jCurrentTimeMillis - requestStatistic.start;
                        requestStatistic.start = jCurrentTimeMillis;
                        ThreadPoolExecutorFactory.submitPriorityTask(this.f1970c.f1938a.f1975e, ThreadPoolExecutorFactory.Priority.HIGH);
                        return;
                    }
                    requestStatistic.msg += ":回调后触发重试";
                    C2578g c2578g3 = this.f1970c;
                    if (c2578g3.f1949l) {
                        requestStatistic.roaming = 2;
                    } else if (c2578g3.f1948k) {
                        requestStatistic.roaming = 1;
                    }
                    ALog.m1718e(C2578g.TAG, "Cannot retry request after onHeader/onDataReceived callback!", c2578g3.f1938a.f1973c, new Object[0]);
                }
            } catch (Exception unused) {
                return;
            }
        }
        C2578g c2578g4 = this.f1970c;
        C2578g.a aVar2 = c2578g4.f1950m;
        if (aVar2 != null) {
            aVar2.m1910a(c2578g4.f1938a.f1972b, c2578g4.f1946i);
        }
        this.f1970c.f1938a.m1912a();
        requestStatistic.isDone.set(true);
        if (this.f1970c.f1938a.f1971a.m1884o() && requestStatistic.contentLength != 0 && requestStatistic.contentLength != requestStatistic.rspBodyDeflateSize) {
            requestStatistic.ret = 0;
            i9 = ErrorConstant.ERROR_DATA_LENGTH_NOT_MATCH;
            requestStatistic.statusCode = ErrorConstant.ERROR_DATA_LENGTH_NOT_MATCH;
            str = ErrorConstant.getErrMsg(ErrorConstant.ERROR_DATA_LENGTH_NOT_MATCH);
            requestStatistic.msg = str;
            C2578g c2578g5 = this.f1970c;
            ALog.m1718e(C2578g.TAG, "received data length not match with content-length", c2578g5.f1938a.f1973c, "content-length", Integer.valueOf(c2578g5.f1946i), "recDataLength", Long.valueOf(requestStatistic.rspBodyDeflateSize));
            ExceptionStatistic exceptionStatistic = new ExceptionStatistic(ErrorConstant.ERROR_DATA_LENGTH_NOT_MATCH, str, "rt");
            exceptionStatistic.url = this.f1970c.f1938a.f1971a.m1881l();
            AppMonitor.getInstance().commitStat(exceptionStatistic);
        }
        if (i9 != 304 || this.f1970c.f1940c == null) {
            defaultFinishEvent = new DefaultFinishEvent(i9, str, this.f1968a);
        } else {
            requestStatistic.protocolType = "cache";
            defaultFinishEvent = new DefaultFinishEvent(200, str, this.f1968a);
        }
        this.f1970c.f1938a.f1972b.mo1867b(defaultFinishEvent);
        if (i9 >= 0) {
            C2458b.m1529a().m1534a(requestStatistic.sendStart, requestStatistic.rspEnd, requestStatistic.rspHeadDeflateSize + requestStatistic.rspBodyDeflateSize);
        } else {
            requestStatistic.netType = NetworkStatusHelper.getNetworkSubType();
        }
        NetworkAnalysis.getInstance().commitFlow(new FlowStat(this.f1970c.f1942e, requestStatistic));
    }

    @Override // anet.channel.RequestCb
    public void onResponseCode(int i9, Map<String, List<String>> map) {
        String singleHeaderFieldByKey;
        if (this.f1970c.f1945h.get()) {
            return;
        }
        if (ALog.isPrintLog(2)) {
            ALog.m1719i(C2578g.TAG, "onResponseCode", this.f1968a.getSeq(), TombstoneParser.f24050v, Integer.valueOf(i9));
            ALog.m1719i(C2578g.TAG, "onResponseCode", this.f1968a.getSeq(), "headers", map);
        }
        if (HttpHelper.checkRedirect(this.f1968a, i9) && (singleHeaderFieldByKey = HttpHelper.getSingleHeaderFieldByKey(map, "Location")) != null) {
            HttpUrl httpUrl = HttpUrl.parse(singleHeaderFieldByKey);
            if (httpUrl != null) {
                if (this.f1970c.f1945h.compareAndSet(false, true)) {
                    httpUrl.lockScheme();
                    this.f1970c.f1938a.f1971a.m1873d(httpUrl);
                    this.f1970c.f1938a.f1974d = new AtomicBoolean();
                    C2583l c2583l = this.f1970c.f1938a;
                    c2583l.f1975e = new C2578g(c2583l, null, null);
                    this.f1969b.recordRedirect(i9, httpUrl.simpleUrlString());
                    this.f1969b.locationUrl = singleHeaderFieldByKey;
                    ThreadPoolExecutorFactory.submitPriorityTask(this.f1970c.f1938a.f1975e, ThreadPoolExecutorFactory.Priority.HIGH);
                    return;
                }
                return;
            }
            ALog.m1718e(C2578g.TAG, "redirect url is invalid!", this.f1968a.getSeq(), "redirect url", singleHeaderFieldByKey);
        }
        try {
            this.f1970c.f1938a.m1912a();
            C2552a.m1803l(this.f1970c.f1938a.f1971a.m1881l(), map);
            this.f1970c.f1946i = HttpHelper.parseContentLength(map);
            String strM1881l = this.f1970c.f1938a.f1971a.m1881l();
            C2578g c2578g = this.f1970c;
            Cache.Entry entry = c2578g.f1940c;
            if (entry != null && i9 == 304) {
                entry.responseHeaders.putAll(map);
                Cache.Entry entryM1789b = C2551a.m1789b(map);
                if (entryM1789b != null) {
                    long j9 = entryM1789b.ttl;
                    Cache.Entry entry2 = this.f1970c.f1940c;
                    if (j9 > entry2.ttl) {
                        entry2.ttl = j9;
                    }
                }
                C2578g c2578g2 = this.f1970c;
                c2578g2.f1938a.f1972b.onResponseCode(200, c2578g2.f1940c.responseHeaders);
                C2578g c2578g3 = this.f1970c;
                InterfaceC6725a interfaceC6725a = c2578g3.f1938a.f1972b;
                byte[] bArr = c2578g3.f1940c.data;
                interfaceC6725a.mo1866a(1, bArr.length, ByteArray.wrap(bArr));
                long jCurrentTimeMillis = System.currentTimeMillis();
                C2578g c2578g4 = this.f1970c;
                c2578g4.f1939b.put(strM1881l, c2578g4.f1940c);
                ALog.m1719i(C2578g.TAG, "update cache", this.f1970c.f1938a.f1973c, "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), "key", strM1881l);
                return;
            }
            if (c2578g.f1939b != null) {
                if ("no-store".equals(HttpHelper.getSingleHeaderFieldByKey(map, HttpConstant.CACHE_CONTROL))) {
                    this.f1970c.f1939b.remove(strM1881l);
                } else {
                    C2578g c2578g5 = this.f1970c;
                    Cache.Entry entryM1789b2 = C2551a.m1789b(map);
                    c2578g5.f1940c = entryM1789b2;
                    if (entryM1789b2 != null) {
                        HttpHelper.removeHeaderFiledByKey(map, HttpConstant.CACHE_CONTROL);
                        map.put(HttpConstant.CACHE_CONTROL, Arrays.asList("no-store"));
                        C2578g c2578g6 = this.f1970c;
                        int i10 = this.f1970c.f1946i;
                        if (i10 == 0) {
                            i10 = BmLocated.HALF_LEFT_TOP;
                        }
                        c2578g6.f1941d = new ByteArrayOutputStream(i10);
                    }
                }
            }
            map.put(HttpConstant.X_PROTOCOL, Arrays.asList(this.f1969b.protocolType));
            if (!ConnType.PK_OPEN.equalsIgnoreCase(HttpHelper.getSingleHeaderFieldByKey(map, HttpConstant.STREAMING_PARSER)) && C6301b.m21043s()) {
                C2578g c2578g7 = this.f1970c;
                if (c2578g7.f1946i <= 131072) {
                    c2578g7.f1950m = new C2578g.a(i9, map);
                    return;
                }
            }
            this.f1970c.f1938a.f1972b.onResponseCode(i9, map);
            this.f1970c.f1948k = true;
        } catch (Exception e10) {
            ALog.m1720w(C2578g.TAG, "[onResponseCode] error.", this.f1970c.f1938a.f1973c, e10, new Object[0]);
        }
    }
}
