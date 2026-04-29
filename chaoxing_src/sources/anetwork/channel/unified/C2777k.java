package anetwork.channel.unified;

import anet.channel.RequestCb;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.bytes.ByteArray;
import anet.channel.flow.FlowStat;
import anet.channel.flow.NetworkAnalysis;
import anet.channel.monitor.C2653b;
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
import anetwork.channel.cache.C2746a;
import anetwork.channel.cache.Cache;
import anetwork.channel.cookie.C2747a;
import anetwork.channel.unified.C2773g;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import p1133ys.C41761b;
import p796o.C38032b;
import p904r.InterfaceC39358a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.unified.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2777k implements RequestCb {

    /* renamed from: a */
    public final /* synthetic */ Request f2698a;

    /* renamed from: b */
    public final /* synthetic */ RequestStatistic f2699b;

    /* renamed from: c */
    public final /* synthetic */ C2773g f2700c;

    public C2777k(C2773g c2773g, Request request, RequestStatistic requestStatistic) {
        this.f2700c = c2773g;
        this.f2698a = request;
        this.f2699b = requestStatistic;
    }

    @Override // anet.channel.RequestCb
    public void onDataReceive(ByteArray byteArray, boolean z11) {
        if (this.f2700c.f2675h.get()) {
            return;
        }
        C2773g c2773g = this.f2700c;
        if (c2773g.f2677j == 0) {
            ALog.m2655i(C2773g.TAG, "[onDataReceive] receive first data chunk!", c2773g.f2668a.f2703c, new Object[0]);
        }
        if (z11) {
            ALog.m2655i(C2773g.TAG, "[onDataReceive] receive last data chunk!", this.f2700c.f2668a.f2703c, new Object[0]);
        }
        C2773g c2773g2 = this.f2700c;
        int i11 = c2773g2.f2677j + 1;
        c2773g2.f2677j = i11;
        try {
            C2773g.a aVar = c2773g2.f2680m;
            if (aVar != null) {
                aVar.f2683c.add(byteArray);
                if (this.f2699b.recDataSize > 131072 || z11) {
                    C2773g c2773g3 = this.f2700c;
                    c2773g3.f2677j = c2773g3.f2680m.m2846a(c2773g3.f2668a.f2702b, c2773g3.f2676i);
                    C2773g c2773g4 = this.f2700c;
                    c2773g4.f2678k = true;
                    c2773g4.f2679l = c2773g4.f2677j > 1;
                    c2773g4.f2680m = null;
                }
            } else {
                c2773g2.f2668a.f2702b.mo2802a(i11, c2773g2.f2676i, byteArray);
                this.f2700c.f2679l = true;
            }
            ByteArrayOutputStream byteArrayOutputStream = this.f2700c.f2671d;
            if (byteArrayOutputStream != null) {
                byteArrayOutputStream.write(byteArray.getBuffer(), 0, byteArray.getDataLength());
                if (z11) {
                    String strM2817l = this.f2700c.f2668a.f2701a.m2817l();
                    C2773g c2773g5 = this.f2700c;
                    c2773g5.f2670c.data = c2773g5.f2671d.toByteArray();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C2773g c2773g6 = this.f2700c;
                    c2773g6.f2669b.put(strM2817l, c2773g6.f2670c);
                    ALog.m2655i(C2773g.TAG, "write cache", this.f2700c.f2668a.f2703c, "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), "size", Integer.valueOf(this.f2700c.f2670c.data.length), "key", strM2817l);
                }
            }
        } catch (Exception e11) {
            ALog.m2656w(C2773g.TAG, "[onDataReceive] error.", this.f2700c.f2668a.f2703c, e11, new Object[0]);
        }
    }

    @Override // anet.channel.RequestCb
    public void onFinish(int i11, String str, RequestStatistic requestStatistic) {
        String strValueOf;
        DefaultFinishEvent defaultFinishEvent;
        if (this.f2700c.f2675h.getAndSet(true)) {
            return;
        }
        int i12 = 3;
        if (ALog.isPrintLog(2)) {
            ALog.m2655i(C2773g.TAG, "[onFinish]", this.f2700c.f2668a.f2703c, "code", Integer.valueOf(i11), "msg", str);
        }
        if (i11 < 0) {
            try {
                if (this.f2700c.f2668a.f2701a.m2814i()) {
                    C2773g c2773g = this.f2700c;
                    if (!c2773g.f2678k && !c2773g.f2679l) {
                        ALog.m2654e(C2773g.TAG, "clear response buffer and retry", c2773g.f2668a.f2703c, new Object[0]);
                        C2773g.a aVar = this.f2700c.f2680m;
                        if (aVar != null) {
                            if (!aVar.f2683c.isEmpty()) {
                                i12 = 4;
                            }
                            requestStatistic.roaming = i12;
                            this.f2700c.f2680m.m2847b();
                            this.f2700c.f2680m = null;
                        }
                        if (this.f2700c.f2668a.f2701a.f2641e == 0) {
                            requestStatistic.firstProtocol = requestStatistic.protocolType;
                            requestStatistic.firstErrorCode = requestStatistic.tnetErrorCode != 0 ? requestStatistic.tnetErrorCode : i11;
                        }
                        this.f2700c.f2668a.f2701a.m2821p();
                        this.f2700c.f2668a.f2704d = new AtomicBoolean();
                        C2773g c2773g2 = this.f2700c;
                        C2778l c2778l = c2773g2.f2668a;
                        c2778l.f2705e = new C2773g(c2778l, c2773g2.f2669b, c2773g2.f2670c);
                        if (requestStatistic.tnetErrorCode != 0) {
                            strValueOf = i11 + "|" + requestStatistic.protocolType + "|" + requestStatistic.tnetErrorCode;
                            requestStatistic.tnetErrorCode = 0;
                        } else {
                            strValueOf = String.valueOf(i11);
                        }
                        requestStatistic.appendErrorTrace(strValueOf);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        requestStatistic.retryCostTime += jCurrentTimeMillis - requestStatistic.start;
                        requestStatistic.start = jCurrentTimeMillis;
                        ThreadPoolExecutorFactory.submitPriorityTask(this.f2700c.f2668a.f2705e, ThreadPoolExecutorFactory.Priority.HIGH);
                        return;
                    }
                    requestStatistic.msg += ":回调后触发重试";
                    C2773g c2773g3 = this.f2700c;
                    if (c2773g3.f2679l) {
                        requestStatistic.roaming = 2;
                    } else if (c2773g3.f2678k) {
                        requestStatistic.roaming = 1;
                    }
                    ALog.m2654e(C2773g.TAG, "Cannot retry request after onHeader/onDataReceived callback!", c2773g3.f2668a.f2703c, new Object[0]);
                }
            } catch (Exception unused) {
                return;
            }
        }
        C2773g c2773g4 = this.f2700c;
        C2773g.a aVar2 = c2773g4.f2680m;
        if (aVar2 != null) {
            aVar2.m2846a(c2773g4.f2668a.f2702b, c2773g4.f2676i);
        }
        this.f2700c.f2668a.m2848a();
        requestStatistic.isDone.set(true);
        if (this.f2700c.f2668a.f2701a.m2820o() && requestStatistic.contentLength != 0 && requestStatistic.contentLength != requestStatistic.rspBodyDeflateSize) {
            requestStatistic.ret = 0;
            i11 = ErrorConstant.ERROR_DATA_LENGTH_NOT_MATCH;
            requestStatistic.statusCode = ErrorConstant.ERROR_DATA_LENGTH_NOT_MATCH;
            str = ErrorConstant.getErrMsg(ErrorConstant.ERROR_DATA_LENGTH_NOT_MATCH);
            requestStatistic.msg = str;
            C2773g c2773g5 = this.f2700c;
            ALog.m2654e(C2773g.TAG, "received data length not match with content-length", c2773g5.f2668a.f2703c, C41761b.f151462j, Integer.valueOf(c2773g5.f2676i), "recDataLength", Long.valueOf(requestStatistic.rspBodyDeflateSize));
            ExceptionStatistic exceptionStatistic = new ExceptionStatistic(ErrorConstant.ERROR_DATA_LENGTH_NOT_MATCH, str, "rt");
            exceptionStatistic.url = this.f2700c.f2668a.f2701a.m2817l();
            AppMonitor.getInstance().commitStat(exceptionStatistic);
        }
        if (i11 != 304 || this.f2700c.f2670c == null) {
            defaultFinishEvent = new DefaultFinishEvent(i11, str, this.f2698a);
        } else {
            requestStatistic.protocolType = "cache";
            defaultFinishEvent = new DefaultFinishEvent(200, str, this.f2698a);
        }
        this.f2700c.f2668a.f2702b.mo2803b(defaultFinishEvent);
        if (i11 >= 0) {
            C2653b.m2465a().m2470a(requestStatistic.sendStart, requestStatistic.rspEnd, requestStatistic.rspHeadDeflateSize + requestStatistic.rspBodyDeflateSize);
        } else {
            requestStatistic.netType = NetworkStatusHelper.getNetworkSubType();
        }
        NetworkAnalysis.getInstance().commitFlow(new FlowStat(this.f2700c.f2672e, requestStatistic));
    }

    @Override // anet.channel.RequestCb
    public void onResponseCode(int i11, Map<String, List<String>> map) {
        String singleHeaderFieldByKey;
        if (this.f2700c.f2675h.get()) {
            return;
        }
        if (ALog.isPrintLog(2)) {
            ALog.m2655i(C2773g.TAG, "onResponseCode", this.f2698a.getSeq(), "code", Integer.valueOf(i11));
            ALog.m2655i(C2773g.TAG, "onResponseCode", this.f2698a.getSeq(), "headers", map);
        }
        if (HttpHelper.checkRedirect(this.f2698a, i11) && (singleHeaderFieldByKey = HttpHelper.getSingleHeaderFieldByKey(map, "Location")) != null) {
            HttpUrl httpUrl = HttpUrl.parse(singleHeaderFieldByKey);
            if (httpUrl != null) {
                if (this.f2700c.f2675h.compareAndSet(false, true)) {
                    httpUrl.lockScheme();
                    this.f2700c.f2668a.f2701a.m2809d(httpUrl);
                    this.f2700c.f2668a.f2704d = new AtomicBoolean();
                    C2778l c2778l = this.f2700c.f2668a;
                    c2778l.f2705e = new C2773g(c2778l, null, null);
                    this.f2699b.recordRedirect(i11, httpUrl.simpleUrlString());
                    this.f2699b.locationUrl = singleHeaderFieldByKey;
                    ThreadPoolExecutorFactory.submitPriorityTask(this.f2700c.f2668a.f2705e, ThreadPoolExecutorFactory.Priority.HIGH);
                    return;
                }
                return;
            }
            ALog.m2654e(C2773g.TAG, "redirect url is invalid!", this.f2698a.getSeq(), "redirect url", singleHeaderFieldByKey);
        }
        try {
            this.f2700c.f2668a.m2848a();
            C2747a.m2739l(this.f2700c.f2668a.f2701a.m2817l(), map);
            this.f2700c.f2676i = HttpHelper.parseContentLength(map);
            String strM2817l = this.f2700c.f2668a.f2701a.m2817l();
            C2773g c2773g = this.f2700c;
            Cache.Entry entry = c2773g.f2670c;
            if (entry != null && i11 == 304) {
                entry.responseHeaders.putAll(map);
                Cache.Entry entryM2725b = C2746a.m2725b(map);
                if (entryM2725b != null) {
                    long j11 = entryM2725b.ttl;
                    Cache.Entry entry2 = this.f2700c.f2670c;
                    if (j11 > entry2.ttl) {
                        entry2.ttl = j11;
                    }
                }
                C2773g c2773g2 = this.f2700c;
                c2773g2.f2668a.f2702b.onResponseCode(200, c2773g2.f2670c.responseHeaders);
                C2773g c2773g3 = this.f2700c;
                InterfaceC39358a interfaceC39358a = c2773g3.f2668a.f2702b;
                byte[] bArr = c2773g3.f2670c.data;
                interfaceC39358a.mo2802a(1, bArr.length, ByteArray.wrap(bArr));
                long jCurrentTimeMillis = System.currentTimeMillis();
                C2773g c2773g4 = this.f2700c;
                c2773g4.f2669b.put(strM2817l, c2773g4.f2670c);
                ALog.m2655i(C2773g.TAG, "update cache", this.f2700c.f2668a.f2703c, "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), "key", strM2817l);
                return;
            }
            if (c2773g.f2669b != null) {
                if ("no-store".equals(HttpHelper.getSingleHeaderFieldByKey(map, "Cache-Control"))) {
                    this.f2700c.f2669b.remove(strM2817l);
                } else {
                    C2773g c2773g5 = this.f2700c;
                    Cache.Entry entryM2725b2 = C2746a.m2725b(map);
                    c2773g5.f2670c = entryM2725b2;
                    if (entryM2725b2 != null) {
                        HttpHelper.removeHeaderFiledByKey(map, "Cache-Control");
                        map.put("Cache-Control", Arrays.asList("no-store"));
                        C2773g c2773g6 = this.f2700c;
                        int i12 = this.f2700c.f2676i;
                        if (i12 == 0) {
                            i12 = BmLocated.HALF_LEFT_TOP;
                        }
                        c2773g6.f2671d = new ByteArrayOutputStream(i12);
                    }
                }
            }
            map.put(HttpConstant.X_PROTOCOL, Arrays.asList(this.f2699b.protocolType));
            if (!"open".equalsIgnoreCase(HttpHelper.getSingleHeaderFieldByKey(map, HttpConstant.STREAMING_PARSER)) && C38032b.m156692s()) {
                C2773g c2773g7 = this.f2700c;
                if (c2773g7.f2676i <= 131072) {
                    c2773g7.f2680m = new C2773g.a(i11, map);
                    return;
                }
            }
            this.f2700c.f2668a.f2702b.onResponseCode(i11, map);
            this.f2700c.f2678k = true;
        } catch (Exception e11) {
            ALog.m2656w(C2773g.TAG, "[onResponseCode] error.", this.f2700c.f2668a.f2703c, e11, new Object[0]);
        }
    }
}
