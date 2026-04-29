package com.alibaba.sdk.android.httpdns.p070l;

import android.text.TextUtils;
import com.alibaba.sdk.android.httpdns.HTTPDNSResult;
import com.alibaba.sdk.android.httpdns.HttpDnsCallback;
import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.p059a.C3784a;
import com.alibaba.sdk.android.httpdns.p064f.C3799a;
import com.alibaba.sdk.android.httpdns.p064f.C3800b;
import com.alibaba.sdk.android.httpdns.p067i.C3812b;
import com.alibaba.sdk.android.httpdns.p068j.C3822b;
import com.alibaba.sdk.android.httpdns.p068j.InterfaceC3821a;
import com.alibaba.sdk.android.httpdns.p069k.C3826c;
import com.alibaba.sdk.android.httpdns.p069k.InterfaceC3832i;
import com.alibaba.sdk.android.httpdns.p074p.C3870a;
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
public class C3850n {

    /* renamed from: a */
    private final C3799a f7601a;

    /* renamed from: a */
    private final C3800b f7602a;

    /* renamed from: a */
    private final C3822b f7603a;

    /* renamed from: a */
    private final C3841e f7604a;

    /* renamed from: a */
    private final C3847k f7605a;

    /* renamed from: a */
    private final C3849m f7606a;

    /* renamed from: a */
    private boolean f7607a = true;

    /* renamed from: b */
    private final C3799a f7608b = new C3799a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.l.n$a */
    public class a implements InterfaceC3832i<C3848l> {

        /* renamed from: a */
        final /* synthetic */ RequestIpType f7609a;

        /* renamed from: a */
        final /* synthetic */ String f7611a;

        /* renamed from: b */
        final /* synthetic */ String f7612b;

        /* renamed from: c */
        final /* synthetic */ String f7613c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.alibaba.sdk.android.httpdns.l.n$a$a, reason: collision with other inner class name */
        public class C7976a implements InterfaceC3821a {
            public C7976a() {
            }

            @Override // com.alibaba.sdk.android.httpdns.p068j.InterfaceC3821a
            /* renamed from: a */
            public void mo8252a(String str, String[] strArr) {
                if (HttpDnsLog.m8384a()) {
                    HttpDnsLog.m8387c("ip probe for " + str + " " + a.this.f7609a + " return " + CommonUtil.translateStringArray(strArr));
                }
                C3850n.this.f7606a.m8354a(str, RequestIpType.v4, a.this.f7613c, strArr);
            }
        }

        @Override // com.alibaba.sdk.android.httpdns.p069k.InterfaceC3832i
        /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void mo8219a(C3848l c3848l) {
            if (HttpDnsLog.m8384a()) {
                HttpDnsLog.m8387c("ip request for " + this.f7611a + " " + this.f7609a + " return " + c3848l.toString());
            }
            C3850n.this.f7606a.m8355a(this.f7612b, this.f7611a, this.f7609a, c3848l.m8340a(), this.f7613c, c3848l);
            RequestIpType requestIpType = this.f7609a;
            if (requestIpType == RequestIpType.v4 || requestIpType == RequestIpType.both) {
                C3850n.this.f7603a.m8255a(this.f7611a, c3848l.m8341a(), new C7976a());
            }
            C3850n.this.f7601a.m8118a(this.f7611a, this.f7609a, this.f7613c);
        }

        public a(String str, RequestIpType requestIpType, String str2, String str3) {
            this.f7611a = str;
            this.f7609a = requestIpType;
            this.f7612b = str2;
            this.f7613c = str3;
        }

        @Override // com.alibaba.sdk.android.httpdns.p069k.InterfaceC3832i
        /* renamed from: a */
        public void mo8220a(Throwable th) {
            HttpDnsLog.m8386b("ip request for " + this.f7611a + " fail", th);
            if ((th instanceof C3826c) && ((C3826c) th).m8266a()) {
                C3848l c3848lM8337a = C3848l.m8337a(this.f7611a, 3600);
                C3850n.this.f7606a.m8355a(this.f7612b, this.f7611a, this.f7609a, c3848lM8337a.m8340a(), this.f7613c, c3848lM8337a);
            }
            C3850n.this.f7601a.m8118a(this.f7611a, this.f7609a, this.f7613c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.l.n$b */
    public class b implements InterfaceC3832i<C3848l> {

        /* renamed from: a */
        final /* synthetic */ RequestIpType f7615a;

        /* renamed from: a */
        final /* synthetic */ String f7617a;

        /* renamed from: b */
        final /* synthetic */ String f7618b;

        /* renamed from: c */
        final /* synthetic */ String f7619c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.alibaba.sdk.android.httpdns.l.n$b$a */
        public class a implements InterfaceC3821a {
            public a() {
            }

            @Override // com.alibaba.sdk.android.httpdns.p068j.InterfaceC3821a
            /* renamed from: a */
            public void mo8252a(String str, String[] strArr) {
                if (HttpDnsLog.m8384a()) {
                    HttpDnsLog.m8387c("ip probe for " + str + " " + b.this.f7615a + " return " + CommonUtil.translateStringArray(strArr));
                }
                C3850n.this.f7606a.m8354a(str, RequestIpType.v4, b.this.f7619c, strArr);
            }
        }

        @Override // com.alibaba.sdk.android.httpdns.p069k.InterfaceC3832i
        /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void mo8219a(C3848l c3848l) {
            if (HttpDnsLog.m8384a()) {
                HttpDnsLog.m8387c("ip request for " + this.f7617a + " " + this.f7615a + " return " + c3848l.toString());
            }
            C3850n.this.f7606a.m8355a(this.f7618b, this.f7617a, this.f7615a, c3848l.m8340a(), this.f7619c, c3848l);
            RequestIpType requestIpType = this.f7615a;
            if (requestIpType == RequestIpType.v4 || requestIpType == RequestIpType.both) {
                C3850n.this.f7603a.m8255a(this.f7617a, c3848l.m8341a(), new a());
            }
            C3850n.this.f7608b.m8118a(this.f7617a, this.f7615a, this.f7619c);
        }

        public b(String str, RequestIpType requestIpType, String str2, String str3) {
            this.f7617a = str;
            this.f7615a = requestIpType;
            this.f7618b = str2;
            this.f7619c = str3;
        }

        @Override // com.alibaba.sdk.android.httpdns.p069k.InterfaceC3832i
        /* renamed from: a */
        public void mo8220a(Throwable th) {
            HttpDnsLog.m8386b("ip request for " + this.f7617a + " fail", th);
            if ((th instanceof C3826c) && ((C3826c) th).m8266a()) {
                C3848l c3848lM8337a = C3848l.m8337a(this.f7617a, 3600);
                C3850n.this.f7606a.m8355a(this.f7618b, this.f7617a, this.f7615a, c3848lM8337a.m8340a(), this.f7619c, c3848lM8337a);
            }
            C3850n.this.f7608b.m8118a(this.f7617a, this.f7615a, this.f7619c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alibaba.sdk.android.httpdns.l.n$c */
    public class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ HttpDnsCallback f7621a;

        /* renamed from: a */
        final /* synthetic */ String f7623a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public c(HttpDnsCallback httpDnsCallback, String str) {
            this.f7621a = httpDnsCallback;
            this.f7623a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f7621a.onHttpDnsCompleted(C3850n.this.m8362a(this.f7623a));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alibaba.sdk.android.httpdns.l.n$d */
    public class d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ HttpDnsCallback f7624a;

        /* renamed from: a */
        final /* synthetic */ String f7626a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public d(HttpDnsCallback httpDnsCallback, String str) {
            this.f7624a = httpDnsCallback;
            this.f7626a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f7624a.onHttpDnsCompleted(C3850n.this.m8362a(this.f7626a));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alibaba.sdk.android.httpdns.l.n$e */
    public class e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ HttpDnsCallback f7627a;

        /* renamed from: a */
        final /* synthetic */ RequestIpType f7628a;

        /* renamed from: a */
        final /* synthetic */ C3812b f7629a;

        /* renamed from: a */
        final /* synthetic */ String f7631a;

        /* renamed from: a */
        final /* synthetic */ Map f7632a;

        /* renamed from: b */
        final /* synthetic */ String f7633b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public e(String str, RequestIpType requestIpType, Map map, String str2, C3812b c3812b, HttpDnsCallback httpDnsCallback) {
            this.f7631a = str;
            this.f7628a = requestIpType;
            this.f7632a = map;
            this.f7633b = str2;
            this.f7629a = c3812b;
            this.f7627a = httpDnsCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C3850n.this.m8371a(this.f7631a, this.f7628a, (Map<String, String>) this.f7632a, this.f7633b);
            int iM8130a = C3850n.this.f7602a.m8130a();
            if (HttpDnsLog.m8384a()) {
                HttpDnsLog.m8381a("the httpDnsConfig timeout is: " + iM8130a);
            }
            int iMin = Math.min(iM8130a, 5000);
            if (HttpDnsLog.m8384a()) {
                HttpDnsLog.m8381a("final timeout is: " + iMin);
            }
            if (HttpDnsLog.m8384a()) {
                HttpDnsLog.m8381a("wait for request finish");
            }
            try {
                if (!C3850n.this.f7601a.m8120a(this.f7631a, this.f7628a, this.f7633b, iMin, TimeUnit.MILLISECONDS) && HttpDnsLog.m8384a()) {
                    HttpDnsLog.m8381a("lock await timeout finished");
                }
            } catch (InterruptedException e10) {
                HttpDnsLog.m8382a(e10.getMessage(), e10);
            }
            C3784a c3784aM8349a = C3850n.this.f7606a.m8349a(this.f7631a, this.f7628a, this.f7633b);
            C3850n.this.m8368a(this.f7629a, c3784aM8349a);
            if (c3784aM8349a != null && !c3784aM8349a.m8043a()) {
                if (HttpDnsLog.m8384a()) {
                    HttpDnsLog.m8387c("request host " + this.f7631a + " for " + this.f7628a + " and return " + c3784aM8349a.toString() + " after request");
                }
                if (this.f7627a != null) {
                    if ((c3784aM8349a.m8044a() == null || c3784aM8349a.m8044a().length == 0) && ((c3784aM8349a.m8045b() == null || c3784aM8349a.m8045b().length == 0) && C3850n.this.f7602a.m8152b())) {
                        this.f7627a.onHttpDnsCompleted(C3850n.this.m8362a(this.f7631a));
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    this.f7627a.onHttpDnsCompleted(c3784aM8349a.m8039a());
                }
            } else {
                if (HttpDnsLog.m8384a()) {
                    HttpDnsLog.m8387c("request host " + this.f7631a + " and return empty after request");
                }
                HttpDnsCallback httpDnsCallback = this.f7627a;
                if (httpDnsCallback != null) {
                    httpDnsCallback.onHttpDnsCompleted(C3850n.this.m8362a(this.f7631a));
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
    public HTTPDNSResult m8378b(String str, RequestIpType requestIpType, Map<String, String> map, String str2) {
        if (this.f7604a.m8308a(str)) {
            if (HttpDnsLog.m8384a()) {
                HttpDnsLog.m8381a("request host " + str + ", which is filtered");
            }
            return C3870a.f7690a;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (HttpDnsLog.m8384a()) {
            HttpDnsLog.m8381a("sync non blocking request host " + str + " with type " + requestIpType + " extras : " + CommonUtil.toString(map) + " cacheKey " + str2);
        }
        C3784a c3784aM8349a = this.f7606a.m8349a(str, requestIpType, str2);
        if (HttpDnsLog.m8384a()) {
            HttpDnsLog.m8381a("host " + str + " result is " + CommonUtil.toString(c3784aM8349a));
        }
        if (c3784aM8349a == null || c3784aM8349a.m8043a()) {
            if (requestIpType == RequestIpType.both) {
                C3849m c3849m = this.f7606a;
                RequestIpType requestIpType2 = RequestIpType.v4;
                C3784a c3784aM8349a2 = c3849m.m8349a(str, requestIpType2, str2);
                C3849m c3849m2 = this.f7606a;
                RequestIpType requestIpType3 = RequestIpType.v6;
                C3784a c3784aM8349a3 = c3849m2.m8349a(str, requestIpType3, str2);
                boolean z9 = true;
                boolean z10 = c3784aM8349a2 == null || c3784aM8349a2.m8043a();
                if (c3784aM8349a3 != null && !c3784aM8349a3.m8043a()) {
                    z9 = false;
                }
                if (z10 && z9) {
                    m8371a(str, requestIpType, map, str2);
                } else if (z10) {
                    m8371a(str, requestIpType2, map, str2);
                } else if (z9) {
                    m8371a(str, requestIpType3, map, str2);
                }
            }
        }
        if (c3784aM8349a == null || (c3784aM8349a.m8043a() && !this.f7607a)) {
            if (HttpDnsLog.m8384a()) {
                HttpDnsLog.m8387c("request host " + str + " and return empty immediately");
            }
            m8368a(m8365a(12, str, requestIpType, false, c3784aM8349a, jCurrentTimeMillis), (C3784a) null);
            return C3870a.f7690a;
        }
        if (HttpDnsLog.m8384a()) {
            HttpDnsLog.m8387c("request host " + str + " for " + requestIpType + " and return " + c3784aM8349a.toString() + " immediately");
        }
        m8368a(m8365a(12, str, requestIpType, true, c3784aM8349a, jCurrentTimeMillis), c3784aM8349a);
        return c3784aM8349a.m8039a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public HTTPDNSResult m8362a(String str) throws UnknownHostException {
        String str2;
        String hostAddress;
        ArrayList arrayList;
        if (this.f7602a.m8152b()) {
            if (HttpDnsLog.m8384a()) {
                HttpDnsLog.m8381a("request host " + str + " via local dns");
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
                        if (!HttpDnsLog.m8384a()) {
                            return hTTPDNSResult;
                        }
                        HttpDnsLog.m8387c("request host " + str2 + " via local dns return " + hTTPDNSResult);
                        return hTTPDNSResult;
                    } catch (UnknownHostException e10) {
                        e = e10;
                        if (HttpDnsLog.m8384a()) {
                            HttpDnsLog.m8382a("failed request host " + str2 + " via local dns", e);
                        }
                        return C3870a.f7690a;
                    }
                }
            } catch (UnknownHostException e11) {
                e = e11;
                str2 = str;
            }
        }
        return C3870a.f7690a;
    }

    public C3850n(C3800b c3800b, C3822b c3822b, C3847k c3847k, C3849m c3849m, C3841e c3841e, C3799a c3799a) {
        this.f7602a = c3800b;
        this.f7603a = c3822b;
        this.f7605a = c3847k;
        this.f7606a = c3849m;
        this.f7604a = c3841e;
        this.f7601a = c3799a;
    }

    /* renamed from: a */
    public HTTPDNSResult m8375a(String str, RequestIpType requestIpType, Map<String, String> map, String str2) {
        Map<String, String> map2;
        RequestIpType requestIpType2;
        String str3;
        C3850n c3850n = this;
        String str4 = str;
        String str5 = str2;
        if (c3850n.f7604a.m8308a(str4)) {
            if (HttpDnsLog.m8384a()) {
                HttpDnsLog.m8381a("request host " + str4 + ", which is filtered");
            }
            return m8362a(str);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (HttpDnsLog.m8384a()) {
            HttpDnsLog.m8381a("sync request host " + str4 + " with type " + requestIpType + " extras : " + CommonUtil.toString(map) + " cacheKey " + str5);
        }
        C3784a c3784aM8349a = c3850n.f7606a.m8349a(str4, requestIpType, str5);
        if (HttpDnsLog.m8384a()) {
            HttpDnsLog.m8381a("host " + str4 + " result in cache is " + CommonUtil.toString(c3784aM8349a));
        }
        if (c3784aM8349a != null && (!c3784aM8349a.m8043a() || c3850n.f7607a)) {
            if (HttpDnsLog.m8384a()) {
                HttpDnsLog.m8387c("request host " + str4 + " for " + requestIpType + " and return " + c3784aM8349a.toString() + " immediately");
            }
            if (c3784aM8349a.m8043a()) {
                m8371a(str, requestIpType, map, str2);
            }
            if ((c3784aM8349a.m8044a() == null || c3784aM8349a.m8044a().length == 0) && ((c3784aM8349a.m8045b() == null || c3784aM8349a.m8045b().length == 0) && c3850n.f7602a.m8152b())) {
                return m8362a(str);
            }
            c3850n.m8368a(c3850n.m8365a(4, str, requestIpType, true, c3784aM8349a, jCurrentTimeMillis), c3784aM8349a);
            return c3784aM8349a.m8039a();
        }
        if (c3784aM8349a == null || c3784aM8349a.m8043a()) {
            if (requestIpType == RequestIpType.both) {
                C3849m c3849m = c3850n.f7606a;
                RequestIpType requestIpType3 = RequestIpType.v4;
                C3784a c3784aM8349a2 = c3849m.m8349a(str4, requestIpType3, str5);
                C3849m c3849m2 = c3850n.f7606a;
                RequestIpType requestIpType4 = RequestIpType.v6;
                C3784a c3784aM8349a3 = c3849m2.m8349a(str4, requestIpType4, str5);
                boolean z9 = true;
                boolean z10 = c3784aM8349a2 == null || c3784aM8349a2.m8043a();
                if (c3784aM8349a3 != null && !c3784aM8349a3.m8043a()) {
                    z9 = false;
                }
                if (!z10 || !z9) {
                    if (z10) {
                        requestIpType2 = requestIpType3;
                        map2 = map;
                    } else {
                        if (z9) {
                            c3850n = this;
                            str4 = str;
                            map2 = map;
                            str5 = str2;
                            requestIpType2 = requestIpType4;
                        }
                        str3 = str2;
                    }
                    c3850n.m8373a(str4, requestIpType2, map2, str5, c3784aM8349a);
                    str3 = str2;
                }
            } else {
                c3850n = this;
                str4 = str;
                str5 = str2;
            }
            c3850n.m8373a(str4, requestIpType, map, str5, c3784aM8349a);
            str3 = str5;
        } else {
            str3 = str5;
        }
        C3812b c3812bM8365a = m8365a(4, str, requestIpType, false, c3784aM8349a, jCurrentTimeMillis);
        C3784a c3784aM8349a4 = this.f7606a.m8349a(str, requestIpType, str3);
        if (c3784aM8349a4 == null || (c3784aM8349a4.m8043a() && !this.f7607a)) {
            if (HttpDnsLog.m8384a()) {
                HttpDnsLog.m8387c("request host " + str + " and return empty after request");
            }
            m8368a(c3812bM8365a, (C3784a) null);
            return m8362a(str);
        }
        if (HttpDnsLog.m8384a()) {
            HttpDnsLog.m8387c("request host " + str + " for " + requestIpType + " and return " + c3784aM8349a4.toString() + " after request");
        }
        if ((c3784aM8349a4.m8044a() == null || c3784aM8349a4.m8044a().length == 0) && ((c3784aM8349a4.m8045b() == null || c3784aM8349a4.m8045b().length == 0) && this.f7602a.m8152b())) {
            return m8362a(str);
        }
        m8368a(c3812bM8365a, c3784aM8349a4);
        return c3784aM8349a4.m8039a();
    }

    /* renamed from: a */
    private C3812b m8365a(int i9, String str, RequestIpType requestIpType, boolean z9, C3784a c3784a, long j9) {
        C3812b c3812b = new C3812b(j9);
        c3812b.m8227a(requestIpType);
        c3812b.mo8222c(str);
        c3812b.m8232e(i9);
        c3812b.m8231d(c3784a == null ? 0 : z9 ? c3784a.m8043a() ? 48 : 16 : 32);
        return c3812b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8368a(C3812b c3812b, C3784a c3784a) {
        c3812b.m8237a((int) (System.currentTimeMillis() - c3812b.mo8225a()));
        if (c3784a != null) {
            c3812b.m8247e(c3784a.m8040a());
            c3812b.mo8221a(c3784a.m8044a(), c3784a.m8045b());
            if (!TextUtils.isEmpty(c3812b.m8239b())) {
                c3812b.m8233f(64);
                c3812b.m8243c(200);
            }
            this.f7602a.m8136a().m8217b(c3812b);
        }
        c3812b.mo8221a(null, null);
        c3812b.m8243c(204);
        this.f7602a.m8136a().m8217b(c3812b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8371a(String str, RequestIpType requestIpType, Map<String, String> map, String str2) {
        if (HttpDnsLog.m8384a()) {
            HttpDnsLog.m8387c("async start request for " + str + " " + requestIpType);
        }
        if (this.f7601a.m8119a(str, requestIpType, str2)) {
            this.f7605a.m8334a(str, requestIpType, map, str2, new a(str, requestIpType, this.f7602a.m8157d(), str2));
        }
    }

    /* renamed from: a */
    public void m8376a(String str, RequestIpType requestIpType, Map<String, String> map, String str2, HttpDnsCallback httpDnsCallback) {
        String str3;
        HttpDnsCallback httpDnsCallback2;
        if (this.f7604a.m8308a(str)) {
            if (HttpDnsLog.m8384a()) {
                HttpDnsLog.m8381a("request host " + str + ", which is filtered");
            }
            if (httpDnsCallback != null) {
                if (this.f7602a.m8152b()) {
                    this.f7602a.m8150b().execute(new c(httpDnsCallback, str));
                    return;
                } else {
                    httpDnsCallback.onHttpDnsCompleted(C3870a.f7690a);
                    return;
                }
            }
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (HttpDnsLog.m8384a()) {
            HttpDnsLog.m8381a("async request host " + str + " with type " + requestIpType + " extras : " + CommonUtil.toString(map) + " cacheKey " + str2);
        }
        C3784a c3784aM8349a = this.f7606a.m8349a(str, requestIpType, str2);
        if (HttpDnsLog.m8384a()) {
            HttpDnsLog.m8381a("host " + str + " result in cache is " + CommonUtil.toString(c3784aM8349a));
        }
        if (c3784aM8349a != null && (!c3784aM8349a.m8043a() || this.f7607a)) {
            if (HttpDnsLog.m8384a()) {
                HttpDnsLog.m8387c("request host " + str + " for " + requestIpType + " and return " + c3784aM8349a.toString() + " immediately");
            }
            if (c3784aM8349a.m8043a()) {
                m8371a(str, requestIpType, map, str2);
            }
            if ((c3784aM8349a.m8044a() == null || c3784aM8349a.m8044a().length == 0) && ((c3784aM8349a.m8045b() == null || c3784aM8349a.m8045b().length == 0) && this.f7602a.m8152b())) {
                this.f7602a.m8150b().execute(new d(httpDnsCallback, str));
                return;
            }
            m8368a(m8365a(8, str, requestIpType, true, c3784aM8349a, jCurrentTimeMillis), c3784aM8349a);
            if (httpDnsCallback != null) {
                httpDnsCallback.onHttpDnsCompleted(c3784aM8349a.m8039a());
                return;
            }
            return;
        }
        C3812b c3812bM8365a = m8365a(8, str, requestIpType, false, c3784aM8349a, jCurrentTimeMillis);
        if (requestIpType == RequestIpType.both) {
            C3849m c3849m = this.f7606a;
            RequestIpType requestIpType2 = RequestIpType.v4;
            C3784a c3784aM8349a2 = c3849m.m8349a(str, requestIpType2, str2);
            C3849m c3849m2 = this.f7606a;
            RequestIpType requestIpType3 = RequestIpType.v6;
            C3784a c3784aM8349a3 = c3849m2.m8349a(str, requestIpType3, str2);
            boolean z9 = true;
            boolean z10 = c3784aM8349a2 == null || c3784aM8349a2.m8043a();
            if (c3784aM8349a3 != null && !c3784aM8349a3.m8043a()) {
                z9 = false;
            }
            if (!z10 || !z9) {
                if (z10) {
                    m8372a(str, requestIpType2, map, str2, httpDnsCallback, c3812bM8365a);
                    return;
                } else {
                    if (z9) {
                        m8372a(str, requestIpType3, map, str2, httpDnsCallback, c3812bM8365a);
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
        m8372a(str, requestIpType, map, str3, httpDnsCallback2, c3812bM8365a);
    }

    /* renamed from: a */
    private void m8372a(String str, RequestIpType requestIpType, Map<String, String> map, String str2, HttpDnsCallback httpDnsCallback, C3812b c3812b) {
        this.f7602a.m8150b().execute(new e(str, requestIpType, map, str2, c3812b, httpDnsCallback));
    }

    /* renamed from: a */
    private void m8373a(String str, RequestIpType requestIpType, Map<String, String> map, String str2, C3784a c3784a) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (HttpDnsLog.m8384a()) {
            HttpDnsLog.m8387c("sync start request for " + str + " " + requestIpType);
        }
        if (this.f7608b.m8119a(str, requestIpType, str2)) {
            this.f7605a.m8334a(str, requestIpType, map, str2, new b(str, requestIpType, this.f7602a.m8157d(), str2));
        }
        if (c3784a == null || !this.f7607a) {
            int iM8130a = this.f7602a.m8130a();
            if (HttpDnsLog.m8384a()) {
                HttpDnsLog.m8381a("the httpDnsConfig timeout is: " + iM8130a);
            }
            int iMin = Math.min(iM8130a, 5000);
            if (HttpDnsLog.m8384a()) {
                HttpDnsLog.m8381a("final timeout is: " + iMin);
            }
            if (HttpDnsLog.m8384a()) {
                HttpDnsLog.m8381a("wait for request finish");
            }
            try {
                if (!this.f7608b.m8120a(str, requestIpType, str2, iMin, TimeUnit.MILLISECONDS) && HttpDnsLog.m8384a()) {
                    HttpDnsLog.m8381a("lock await timeout finished");
                }
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
            this.f7608b.m8118a(str, requestIpType, str2);
            if (HttpDnsLog.m8384a()) {
                HttpDnsLog.m8381a("sync resolve time is: " + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
        }
    }

    /* renamed from: a */
    public void m8377a(boolean z9) {
        this.f7607a = z9;
    }
}
