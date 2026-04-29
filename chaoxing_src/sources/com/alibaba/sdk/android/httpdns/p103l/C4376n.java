package com.alibaba.sdk.android.httpdns.p103l;

import android.text.TextUtils;
import com.alibaba.sdk.android.httpdns.HTTPDNSResult;
import com.alibaba.sdk.android.httpdns.HttpDnsCallback;
import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.p092a.C4310a;
import com.alibaba.sdk.android.httpdns.p097f.C4325a;
import com.alibaba.sdk.android.httpdns.p097f.C4326b;
import com.alibaba.sdk.android.httpdns.p100i.C4338b;
import com.alibaba.sdk.android.httpdns.p101j.C4348b;
import com.alibaba.sdk.android.httpdns.p101j.InterfaceC4347a;
import com.alibaba.sdk.android.httpdns.p102k.C4352c;
import com.alibaba.sdk.android.httpdns.p102k.InterfaceC4358i;
import com.alibaba.sdk.android.httpdns.p107p.C4396a;
import com.alibaba.sdk.android.httpdns.utils.CommonUtil;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.l.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4376n {

    /* renamed from: a */
    private final C4325a f9328a;

    /* renamed from: a */
    private final C4326b f9329a;

    /* renamed from: a */
    private final C4348b f9330a;

    /* renamed from: a */
    private final C4367e f9331a;

    /* renamed from: a */
    private final C4373k f9332a;

    /* renamed from: a */
    private final C4375m f9333a;

    /* renamed from: a */
    private boolean f9334a = true;

    /* renamed from: b */
    private final C4325a f9335b = new C4325a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.l.n$a */
    public class a implements InterfaceC4358i<C4374l> {

        /* renamed from: a */
        final /* synthetic */ RequestIpType f9336a;

        /* renamed from: a */
        final /* synthetic */ String f9338a;

        /* renamed from: b */
        final /* synthetic */ String f9339b;

        /* renamed from: c */
        final /* synthetic */ String f9340c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.alibaba.sdk.android.httpdns.l.n$a$a, reason: collision with other inner class name */
        public class C42043a implements InterfaceC4347a {
            public C42043a() {
            }

            @Override // com.alibaba.sdk.android.httpdns.p101j.InterfaceC4347a
            /* renamed from: a */
            public void mo11534a(String str, String[] strArr) {
                if (HttpDnsLog.m11666a()) {
                    HttpDnsLog.m11669c("ip probe for " + str + " " + a.this.f9336a + " return " + CommonUtil.translateStringArray(strArr));
                }
                C4376n.this.f9333a.m11636a(str, RequestIpType.v4, a.this.f9340c, strArr);
            }
        }

        @Override // com.alibaba.sdk.android.httpdns.p102k.InterfaceC4358i
        /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void mo11501a(C4374l c4374l) {
            if (HttpDnsLog.m11666a()) {
                HttpDnsLog.m11669c("ip request for " + this.f9338a + " " + this.f9336a + " return " + c4374l.toString());
            }
            C4376n.this.f9333a.m11637a(this.f9339b, this.f9338a, this.f9336a, c4374l.m11622a(), this.f9340c, c4374l);
            RequestIpType requestIpType = this.f9336a;
            if (requestIpType == RequestIpType.v4 || requestIpType == RequestIpType.both) {
                C4376n.this.f9330a.m11537a(this.f9338a, c4374l.m11623a(), new C42043a());
            }
            C4376n.this.f9328a.m11400a(this.f9338a, this.f9336a, this.f9340c);
        }

        public a(String str, RequestIpType requestIpType, String str2, String str3) {
            this.f9338a = str;
            this.f9336a = requestIpType;
            this.f9339b = str2;
            this.f9340c = str3;
        }

        @Override // com.alibaba.sdk.android.httpdns.p102k.InterfaceC4358i
        /* renamed from: a */
        public void mo11502a(Throwable th2) {
            HttpDnsLog.m11668b("ip request for " + this.f9338a + " fail", th2);
            if ((th2 instanceof C4352c) && ((C4352c) th2).m11548a()) {
                C4374l c4374lM11619a = C4374l.m11619a(this.f9338a, 3600);
                C4376n.this.f9333a.m11637a(this.f9339b, this.f9338a, this.f9336a, c4374lM11619a.m11622a(), this.f9340c, c4374lM11619a);
            }
            C4376n.this.f9328a.m11400a(this.f9338a, this.f9336a, this.f9340c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.l.n$b */
    public class b implements InterfaceC4358i<C4374l> {

        /* renamed from: a */
        final /* synthetic */ RequestIpType f9342a;

        /* renamed from: a */
        final /* synthetic */ String f9344a;

        /* renamed from: b */
        final /* synthetic */ String f9345b;

        /* renamed from: c */
        final /* synthetic */ String f9346c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.alibaba.sdk.android.httpdns.l.n$b$a */
        public class a implements InterfaceC4347a {
            public a() {
            }

            @Override // com.alibaba.sdk.android.httpdns.p101j.InterfaceC4347a
            /* renamed from: a */
            public void mo11534a(String str, String[] strArr) {
                if (HttpDnsLog.m11666a()) {
                    HttpDnsLog.m11669c("ip probe for " + str + " " + b.this.f9342a + " return " + CommonUtil.translateStringArray(strArr));
                }
                C4376n.this.f9333a.m11636a(str, RequestIpType.v4, b.this.f9346c, strArr);
            }
        }

        @Override // com.alibaba.sdk.android.httpdns.p102k.InterfaceC4358i
        /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void mo11501a(C4374l c4374l) {
            if (HttpDnsLog.m11666a()) {
                HttpDnsLog.m11669c("ip request for " + this.f9344a + " " + this.f9342a + " return " + c4374l.toString());
            }
            C4376n.this.f9333a.m11637a(this.f9345b, this.f9344a, this.f9342a, c4374l.m11622a(), this.f9346c, c4374l);
            RequestIpType requestIpType = this.f9342a;
            if (requestIpType == RequestIpType.v4 || requestIpType == RequestIpType.both) {
                C4376n.this.f9330a.m11537a(this.f9344a, c4374l.m11623a(), new a());
            }
            C4376n.this.f9335b.m11400a(this.f9344a, this.f9342a, this.f9346c);
        }

        public b(String str, RequestIpType requestIpType, String str2, String str3) {
            this.f9344a = str;
            this.f9342a = requestIpType;
            this.f9345b = str2;
            this.f9346c = str3;
        }

        @Override // com.alibaba.sdk.android.httpdns.p102k.InterfaceC4358i
        /* renamed from: a */
        public void mo11502a(Throwable th2) {
            HttpDnsLog.m11668b("ip request for " + this.f9344a + " fail", th2);
            if ((th2 instanceof C4352c) && ((C4352c) th2).m11548a()) {
                C4374l c4374lM11619a = C4374l.m11619a(this.f9344a, 3600);
                C4376n.this.f9333a.m11637a(this.f9345b, this.f9344a, this.f9342a, c4374lM11619a.m11622a(), this.f9346c, c4374lM11619a);
            }
            C4376n.this.f9335b.m11400a(this.f9344a, this.f9342a, this.f9346c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alibaba.sdk.android.httpdns.l.n$c */
    public class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ HttpDnsCallback f9348a;

        /* renamed from: a */
        final /* synthetic */ String f9350a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public c(HttpDnsCallback httpDnsCallback, String str) {
            this.f9348a = httpDnsCallback;
            this.f9350a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f9348a.onHttpDnsCompleted(C4376n.this.m11644a(this.f9350a));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alibaba.sdk.android.httpdns.l.n$d */
    public class d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ HttpDnsCallback f9351a;

        /* renamed from: a */
        final /* synthetic */ String f9353a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public d(HttpDnsCallback httpDnsCallback, String str) {
            this.f9351a = httpDnsCallback;
            this.f9353a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f9351a.onHttpDnsCompleted(C4376n.this.m11644a(this.f9353a));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alibaba.sdk.android.httpdns.l.n$e */
    public class e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ HttpDnsCallback f9354a;

        /* renamed from: a */
        final /* synthetic */ RequestIpType f9355a;

        /* renamed from: a */
        final /* synthetic */ C4338b f9356a;

        /* renamed from: a */
        final /* synthetic */ String f9358a;

        /* renamed from: a */
        final /* synthetic */ Map f9359a;

        /* renamed from: b */
        final /* synthetic */ String f9360b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public e(String str, RequestIpType requestIpType, Map map, String str2, C4338b c4338b, HttpDnsCallback httpDnsCallback) {
            this.f9358a = str;
            this.f9355a = requestIpType;
            this.f9359a = map;
            this.f9360b = str2;
            this.f9356a = c4338b;
            this.f9354a = httpDnsCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C4376n.this.m11653a(this.f9358a, this.f9355a, (Map<String, String>) this.f9359a, this.f9360b);
            int iM11412a = C4376n.this.f9329a.m11412a();
            if (HttpDnsLog.m11666a()) {
                HttpDnsLog.m11663a("the httpDnsConfig timeout is: " + iM11412a);
            }
            int iMin = Math.min(iM11412a, 5000);
            if (HttpDnsLog.m11666a()) {
                HttpDnsLog.m11663a("final timeout is: " + iMin);
            }
            if (HttpDnsLog.m11666a()) {
                HttpDnsLog.m11663a("wait for request finish");
            }
            try {
                if (!C4376n.this.f9328a.m11402a(this.f9358a, this.f9355a, this.f9360b, iMin, TimeUnit.MILLISECONDS) && HttpDnsLog.m11666a()) {
                    HttpDnsLog.m11663a("lock await timeout finished");
                }
            } catch (InterruptedException e11) {
                HttpDnsLog.m11664a(e11.getMessage(), e11);
            }
            C4310a c4310aM11631a = C4376n.this.f9333a.m11631a(this.f9358a, this.f9355a, this.f9360b);
            C4376n.this.m11650a(this.f9356a, c4310aM11631a);
            if (c4310aM11631a != null && !c4310aM11631a.m11325a()) {
                if (HttpDnsLog.m11666a()) {
                    HttpDnsLog.m11669c("request host " + this.f9358a + " for " + this.f9355a + " and return " + c4310aM11631a.toString() + " after request");
                }
                if (this.f9354a != null) {
                    if ((c4310aM11631a.m11326a() == null || c4310aM11631a.m11326a().length == 0) && ((c4310aM11631a.m11327b() == null || c4310aM11631a.m11327b().length == 0) && C4376n.this.f9329a.m11434b())) {
                        this.f9354a.onHttpDnsCompleted(C4376n.this.m11644a(this.f9358a));
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    this.f9354a.onHttpDnsCompleted(c4310aM11631a.m11321a());
                }
            } else {
                if (HttpDnsLog.m11666a()) {
                    HttpDnsLog.m11669c("request host " + this.f9358a + " and return empty after request");
                }
                HttpDnsCallback httpDnsCallback = this.f9354a;
                if (httpDnsCallback != null) {
                    httpDnsCallback.onHttpDnsCompleted(C4376n.this.m11644a(this.f9358a));
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00dd  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HTTPDNSResult m11660b(String str, RequestIpType requestIpType, Map<String, String> map, String str2) {
        if (this.f9331a.m11590a(str)) {
            if (HttpDnsLog.m11666a()) {
                HttpDnsLog.m11663a("request host " + str + ", which is filtered");
            }
            return C4396a.f9417a;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (HttpDnsLog.m11666a()) {
            HttpDnsLog.m11663a("sync non blocking request host " + str + " with type " + requestIpType + " extras : " + CommonUtil.toString(map) + " cacheKey " + str2);
        }
        C4310a c4310aM11631a = this.f9333a.m11631a(str, requestIpType, str2);
        if (HttpDnsLog.m11666a()) {
            HttpDnsLog.m11663a("host " + str + " result is " + CommonUtil.toString(c4310aM11631a));
        }
        if (c4310aM11631a == null || c4310aM11631a.m11325a()) {
            if (requestIpType == RequestIpType.both) {
                C4375m c4375m = this.f9333a;
                RequestIpType requestIpType2 = RequestIpType.v4;
                C4310a c4310aM11631a2 = c4375m.m11631a(str, requestIpType2, str2);
                C4375m c4375m2 = this.f9333a;
                RequestIpType requestIpType3 = RequestIpType.v6;
                C4310a c4310aM11631a3 = c4375m2.m11631a(str, requestIpType3, str2);
                boolean z11 = true;
                boolean z12 = c4310aM11631a2 == null || c4310aM11631a2.m11325a();
                if (c4310aM11631a3 != null && !c4310aM11631a3.m11325a()) {
                    z11 = false;
                }
                if (z12 && z11) {
                    m11653a(str, requestIpType, map, str2);
                } else if (z12) {
                    m11653a(str, requestIpType2, map, str2);
                } else if (z11) {
                    m11653a(str, requestIpType3, map, str2);
                }
            }
        }
        if (c4310aM11631a == null || (c4310aM11631a.m11325a() && !this.f9334a)) {
            if (HttpDnsLog.m11666a()) {
                HttpDnsLog.m11669c("request host " + str + " and return empty immediately");
            }
            m11650a(m11647a(12, str, requestIpType, false, c4310aM11631a, jCurrentTimeMillis), (C4310a) null);
            return C4396a.f9417a;
        }
        if (HttpDnsLog.m11666a()) {
            HttpDnsLog.m11669c("request host " + str + " for " + requestIpType + " and return " + c4310aM11631a.toString() + " immediately");
        }
        m11650a(m11647a(12, str, requestIpType, true, c4310aM11631a, jCurrentTimeMillis), c4310aM11631a);
        return c4310aM11631a.m11321a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public HTTPDNSResult m11644a(String str) throws UnknownHostException {
        String str2;
        String hostAddress;
        ArrayList arrayList;
        if (this.f9329a.m11434b()) {
            if (HttpDnsLog.m11666a()) {
                HttpDnsLog.m11663a("request host " + str + " via local dns");
            }
            try {
                InetAddress[] allByName = InetAddress.getAllByName(str);
                if (allByName != null && allByName.length > 0) {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    for (InetAddress inetAddress : allByName) {
                        if (inetAddress instanceof Inet4Address) {
                            hostAddress = inetAddress.getHostAddress();
                            arrayList = arrayList2;
                        } else if (inetAddress instanceof Inet6Address) {
                            hostAddress = inetAddress.getHostAddress();
                            arrayList = arrayList3;
                        }
                        arrayList.add(hostAddress);
                    }
                    String[] strArr = (String[]) arrayList2.toArray(new String[0]);
                    String[] strArr2 = (String[]) arrayList3.toArray(new String[0]);
                    str2 = str;
                    try {
                        HTTPDNSResult hTTPDNSResult = new HTTPDNSResult(str2, strArr, strArr2, null, false, false, true);
                        if (!HttpDnsLog.m11666a()) {
                            return hTTPDNSResult;
                        }
                        HttpDnsLog.m11669c("request host " + str2 + " via local dns return " + hTTPDNSResult);
                        return hTTPDNSResult;
                    } catch (UnknownHostException e11) {
                        e = e11;
                        if (HttpDnsLog.m11666a()) {
                            HttpDnsLog.m11664a("failed request host " + str2 + " via local dns", e);
                        }
                        return C4396a.f9417a;
                    }
                }
            } catch (UnknownHostException e12) {
                e = e12;
                str2 = str;
            }
        }
        return C4396a.f9417a;
    }

    public C4376n(C4326b c4326b, C4348b c4348b, C4373k c4373k, C4375m c4375m, C4367e c4367e, C4325a c4325a) {
        this.f9329a = c4326b;
        this.f9330a = c4348b;
        this.f9332a = c4373k;
        this.f9333a = c4375m;
        this.f9331a = c4367e;
        this.f9328a = c4325a;
    }

    /* renamed from: a */
    public HTTPDNSResult m11657a(String str, RequestIpType requestIpType, Map<String, String> map, String str2) {
        Map<String, String> map2;
        RequestIpType requestIpType2;
        String str3;
        C4376n c4376n = this;
        String str4 = str;
        String str5 = str2;
        if (c4376n.f9331a.m11590a(str4)) {
            if (HttpDnsLog.m11666a()) {
                HttpDnsLog.m11663a("request host " + str4 + ", which is filtered");
            }
            return m11644a(str);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (HttpDnsLog.m11666a()) {
            HttpDnsLog.m11663a("sync request host " + str4 + " with type " + requestIpType + " extras : " + CommonUtil.toString(map) + " cacheKey " + str5);
        }
        C4310a c4310aM11631a = c4376n.f9333a.m11631a(str4, requestIpType, str5);
        if (HttpDnsLog.m11666a()) {
            HttpDnsLog.m11663a("host " + str4 + " result in cache is " + CommonUtil.toString(c4310aM11631a));
        }
        if (c4310aM11631a != null && (!c4310aM11631a.m11325a() || c4376n.f9334a)) {
            if (HttpDnsLog.m11666a()) {
                HttpDnsLog.m11669c("request host " + str4 + " for " + requestIpType + " and return " + c4310aM11631a.toString() + " immediately");
            }
            if (c4310aM11631a.m11325a()) {
                m11653a(str, requestIpType, map, str2);
            }
            if ((c4310aM11631a.m11326a() == null || c4310aM11631a.m11326a().length == 0) && ((c4310aM11631a.m11327b() == null || c4310aM11631a.m11327b().length == 0) && c4376n.f9329a.m11434b())) {
                return m11644a(str);
            }
            c4376n.m11650a(c4376n.m11647a(4, str, requestIpType, true, c4310aM11631a, jCurrentTimeMillis), c4310aM11631a);
            return c4310aM11631a.m11321a();
        }
        if (c4310aM11631a == null || c4310aM11631a.m11325a()) {
            if (requestIpType == RequestIpType.both) {
                C4375m c4375m = c4376n.f9333a;
                RequestIpType requestIpType3 = RequestIpType.v4;
                C4310a c4310aM11631a2 = c4375m.m11631a(str4, requestIpType3, str5);
                C4375m c4375m2 = c4376n.f9333a;
                RequestIpType requestIpType4 = RequestIpType.v6;
                C4310a c4310aM11631a3 = c4375m2.m11631a(str4, requestIpType4, str5);
                boolean z11 = true;
                boolean z12 = c4310aM11631a2 == null || c4310aM11631a2.m11325a();
                if (c4310aM11631a3 != null && !c4310aM11631a3.m11325a()) {
                    z11 = false;
                }
                if (!z12 || !z11) {
                    if (z12) {
                        requestIpType2 = requestIpType3;
                        map2 = map;
                    } else {
                        if (z11) {
                            c4376n = this;
                            str4 = str;
                            map2 = map;
                            str5 = str2;
                            requestIpType2 = requestIpType4;
                        }
                        str3 = str2;
                    }
                    c4376n.m11655a(str4, requestIpType2, map2, str5, c4310aM11631a);
                    str3 = str2;
                }
            } else {
                c4376n = this;
                str4 = str;
                str5 = str2;
            }
            c4376n.m11655a(str4, requestIpType, map, str5, c4310aM11631a);
            str3 = str5;
        } else {
            str3 = str5;
        }
        C4338b c4338bM11647a = m11647a(4, str, requestIpType, false, c4310aM11631a, jCurrentTimeMillis);
        C4310a c4310aM11631a4 = this.f9333a.m11631a(str, requestIpType, str3);
        if (c4310aM11631a4 == null || (c4310aM11631a4.m11325a() && !this.f9334a)) {
            if (HttpDnsLog.m11666a()) {
                HttpDnsLog.m11669c("request host " + str + " and return empty after request");
            }
            m11650a(c4338bM11647a, (C4310a) null);
            return m11644a(str);
        }
        if (HttpDnsLog.m11666a()) {
            HttpDnsLog.m11669c("request host " + str + " for " + requestIpType + " and return " + c4310aM11631a4.toString() + " after request");
        }
        if ((c4310aM11631a4.m11326a() == null || c4310aM11631a4.m11326a().length == 0) && ((c4310aM11631a4.m11327b() == null || c4310aM11631a4.m11327b().length == 0) && this.f9329a.m11434b())) {
            return m11644a(str);
        }
        m11650a(c4338bM11647a, c4310aM11631a4);
        return c4310aM11631a4.m11321a();
    }

    /* renamed from: a */
    private C4338b m11647a(int i11, String str, RequestIpType requestIpType, boolean z11, C4310a c4310a, long j11) {
        C4338b c4338b = new C4338b(j11);
        c4338b.m11509a(requestIpType);
        c4338b.mo11504c(str);
        c4338b.m11514e(i11);
        c4338b.m11513d(c4310a == null ? 0 : z11 ? c4310a.m11325a() ? 48 : 16 : 32);
        return c4338b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m11650a(C4338b c4338b, C4310a c4310a) {
        c4338b.m11519a((int) (System.currentTimeMillis() - c4338b.mo11507a()));
        if (c4310a != null) {
            c4338b.m11529e(c4310a.m11322a());
            c4338b.mo11503a(c4310a.m11326a(), c4310a.m11327b());
            if (!TextUtils.isEmpty(c4338b.m11521b())) {
                c4338b.m11515f(64);
                c4338b.m11525c(200);
            }
            this.f9329a.m11418a().m11499b(c4338b);
        }
        c4338b.mo11503a(null, null);
        c4338b.m11525c(204);
        this.f9329a.m11418a().m11499b(c4338b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m11653a(String str, RequestIpType requestIpType, Map<String, String> map, String str2) {
        if (HttpDnsLog.m11666a()) {
            HttpDnsLog.m11669c("async start request for " + str + " " + requestIpType);
        }
        if (this.f9328a.m11401a(str, requestIpType, str2)) {
            this.f9332a.m11616a(str, requestIpType, map, str2, new a(str, requestIpType, this.f9329a.m11439d(), str2));
        }
    }

    /* renamed from: a */
    public void m11658a(String str, RequestIpType requestIpType, Map<String, String> map, String str2, HttpDnsCallback httpDnsCallback) {
        String str3;
        HttpDnsCallback httpDnsCallback2;
        if (this.f9331a.m11590a(str)) {
            if (HttpDnsLog.m11666a()) {
                HttpDnsLog.m11663a("request host " + str + ", which is filtered");
            }
            if (httpDnsCallback != null) {
                if (this.f9329a.m11434b()) {
                    this.f9329a.m11432b().execute(new c(httpDnsCallback, str));
                    return;
                } else {
                    httpDnsCallback.onHttpDnsCompleted(C4396a.f9417a);
                    return;
                }
            }
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (HttpDnsLog.m11666a()) {
            HttpDnsLog.m11663a("async request host " + str + " with type " + requestIpType + " extras : " + CommonUtil.toString(map) + " cacheKey " + str2);
        }
        C4310a c4310aM11631a = this.f9333a.m11631a(str, requestIpType, str2);
        if (HttpDnsLog.m11666a()) {
            HttpDnsLog.m11663a("host " + str + " result in cache is " + CommonUtil.toString(c4310aM11631a));
        }
        if (c4310aM11631a != null && (!c4310aM11631a.m11325a() || this.f9334a)) {
            if (HttpDnsLog.m11666a()) {
                HttpDnsLog.m11669c("request host " + str + " for " + requestIpType + " and return " + c4310aM11631a.toString() + " immediately");
            }
            if (c4310aM11631a.m11325a()) {
                m11653a(str, requestIpType, map, str2);
            }
            if ((c4310aM11631a.m11326a() == null || c4310aM11631a.m11326a().length == 0) && ((c4310aM11631a.m11327b() == null || c4310aM11631a.m11327b().length == 0) && this.f9329a.m11434b())) {
                this.f9329a.m11432b().execute(new d(httpDnsCallback, str));
                return;
            }
            m11650a(m11647a(8, str, requestIpType, true, c4310aM11631a, jCurrentTimeMillis), c4310aM11631a);
            if (httpDnsCallback != null) {
                httpDnsCallback.onHttpDnsCompleted(c4310aM11631a.m11321a());
                return;
            }
            return;
        }
        C4338b c4338bM11647a = m11647a(8, str, requestIpType, false, c4310aM11631a, jCurrentTimeMillis);
        if (requestIpType == RequestIpType.both) {
            C4375m c4375m = this.f9333a;
            RequestIpType requestIpType2 = RequestIpType.v4;
            C4310a c4310aM11631a2 = c4375m.m11631a(str, requestIpType2, str2);
            C4375m c4375m2 = this.f9333a;
            RequestIpType requestIpType3 = RequestIpType.v6;
            C4310a c4310aM11631a3 = c4375m2.m11631a(str, requestIpType3, str2);
            boolean z11 = true;
            boolean z12 = c4310aM11631a2 == null || c4310aM11631a2.m11325a();
            if (c4310aM11631a3 != null && !c4310aM11631a3.m11325a()) {
                z11 = false;
            }
            if (!z12 || !z11) {
                if (z12) {
                    m11654a(str, requestIpType2, map, str2, httpDnsCallback, c4338bM11647a);
                    return;
                } else {
                    if (z11) {
                        m11654a(str, requestIpType3, map, str2, httpDnsCallback, c4338bM11647a);
                        return;
                    }
                    return;
                }
            }
            str3 = str2;
            httpDnsCallback2 = httpDnsCallback;
        } else {
            str3 = str2;
            httpDnsCallback2 = httpDnsCallback;
        }
        m11654a(str, requestIpType, map, str3, httpDnsCallback2, c4338bM11647a);
    }

    /* renamed from: a */
    private void m11654a(String str, RequestIpType requestIpType, Map<String, String> map, String str2, HttpDnsCallback httpDnsCallback, C4338b c4338b) {
        this.f9329a.m11432b().execute(new e(str, requestIpType, map, str2, c4338b, httpDnsCallback));
    }

    /* renamed from: a */
    private void m11655a(String str, RequestIpType requestIpType, Map<String, String> map, String str2, C4310a c4310a) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (HttpDnsLog.m11666a()) {
            HttpDnsLog.m11669c("sync start request for " + str + " " + requestIpType);
        }
        if (this.f9335b.m11401a(str, requestIpType, str2)) {
            this.f9332a.m11616a(str, requestIpType, map, str2, new b(str, requestIpType, this.f9329a.m11439d(), str2));
        }
        if (c4310a == null || !this.f9334a) {
            int iM11412a = this.f9329a.m11412a();
            if (HttpDnsLog.m11666a()) {
                HttpDnsLog.m11663a("the httpDnsConfig timeout is: " + iM11412a);
            }
            int iMin = Math.min(iM11412a, 5000);
            if (HttpDnsLog.m11666a()) {
                HttpDnsLog.m11663a("final timeout is: " + iMin);
            }
            if (HttpDnsLog.m11666a()) {
                HttpDnsLog.m11663a("wait for request finish");
            }
            try {
                if (!this.f9335b.m11402a(str, requestIpType, str2, iMin, TimeUnit.MILLISECONDS) && HttpDnsLog.m11666a()) {
                    HttpDnsLog.m11663a("lock await timeout finished");
                }
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
            this.f9335b.m11400a(str, requestIpType, str2);
            if (HttpDnsLog.m11666a()) {
                HttpDnsLog.m11663a("sync resolve time is: " + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
        }
    }

    /* renamed from: a */
    public void m11659a(boolean z11) {
        this.f9334a = z11;
    }
}
