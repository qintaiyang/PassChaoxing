package com.alibaba.sdk.android.httpdns.p097f;

import android.content.Context;
import android.os.Looper;
import com.alibaba.sdk.android.crashdefend.CrashDefendApi;
import com.alibaba.sdk.android.crashdefend.CrashDefendCallback;
import com.alibaba.sdk.android.httpdns.HTTPDNSResult;
import com.alibaba.sdk.android.httpdns.HttpDnsCallback;
import com.alibaba.sdk.android.httpdns.HttpDnsService;
import com.alibaba.sdk.android.httpdns.HttpDnsSettings;
import com.alibaba.sdk.android.httpdns.InitConfig;
import com.alibaba.sdk.android.httpdns.NetType;
import com.alibaba.sdk.android.httpdns.Region;
import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.SyncService;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.net.HttpDnsNetworkDetector;
import com.alibaba.sdk.android.httpdns.p093b.C4312b;
import com.alibaba.sdk.android.httpdns.p098g.C4333a;
import com.alibaba.sdk.android.httpdns.p100i.C4339c;
import com.alibaba.sdk.android.httpdns.p101j.C4348b;
import com.alibaba.sdk.android.httpdns.p103l.C4365c;
import com.alibaba.sdk.android.httpdns.p103l.C4367e;
import com.alibaba.sdk.android.httpdns.p103l.C4370h;
import com.alibaba.sdk.android.httpdns.p103l.C4373k;
import com.alibaba.sdk.android.httpdns.p103l.C4375m;
import com.alibaba.sdk.android.httpdns.p103l.C4376n;
import com.alibaba.sdk.android.httpdns.p104m.C4385d;
import com.alibaba.sdk.android.httpdns.p105n.C4391b;
import com.alibaba.sdk.android.httpdns.p106o.C4395a;
import com.alibaba.sdk.android.httpdns.p107p.C4396a;
import com.alibaba.sdk.android.httpdns.utils.CommonUtil;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.f.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4329e implements HttpDnsService, C4385d.b, C4333a.c, SyncService {

    /* renamed from: a */
    public static Context f9143a;

    /* renamed from: a */
    protected C4326b f9144a;

    /* renamed from: a */
    private C4332h f9145a;

    /* renamed from: a */
    protected C4348b f9146a;

    /* renamed from: a */
    protected C4365c f9147a;

    /* renamed from: a */
    private C4367e f9148a;

    /* renamed from: a */
    protected C4373k f9149a;

    /* renamed from: a */
    private C4375m f9150a;

    /* renamed from: a */
    protected C4376n f9151a;

    /* renamed from: a */
    protected C4385d f9152a;

    /* renamed from: a */
    protected C4391b f9153a;

    /* renamed from: a */
    private boolean f9154a = true;

    /* renamed from: b */
    private boolean f9155b = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.f.e$a */
    public class a implements CrashDefendCallback {

        /* renamed from: a */
        final /* synthetic */ C4326b f9156a;

        public a(C4326b c4326b) {
            this.f9156a = c4326b;
        }

        @Override // com.alibaba.sdk.android.crashdefend.CrashDefendCallback
        public void onSdkClosed(int i11) {
            this.f9156a.m11425a(true);
            HttpDnsLog.m11667b("sdk will not run any more");
        }

        @Override // com.alibaba.sdk.android.crashdefend.CrashDefendCallback
        public void onSdkStart(int i11, int i12, int i13) {
            this.f9156a.m11425a(false);
        }

        @Override // com.alibaba.sdk.android.crashdefend.CrashDefendCallback
        public void onSdkStop(int i11, int i12, int i13, long j11) {
            this.f9156a.m11425a(true);
            HttpDnsLog.m11670d("sdk is not safe to run");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alibaba.sdk.android.httpdns.f.e$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            HashMap<String, RequestIpType> mapM11632a = C4329e.this.f9150a.m11632a();
            if (HttpDnsLog.m11666a()) {
                HttpDnsLog.m11663a("network change, clean record");
            }
            C4329e.this.f9150a.m11642c();
            if (C4329e.this.f9154a && C4329e.this.f9144a.m11438c()) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (Map.Entry<String, RequestIpType> entry : mapM11632a.entrySet()) {
                    if (entry.getValue() == RequestIpType.v4) {
                        arrayList.add(entry.getKey());
                    } else {
                        RequestIpType value = entry.getValue();
                        RequestIpType requestIpType = RequestIpType.v6;
                        String key = entry.getKey();
                        if (value == requestIpType) {
                            arrayList2.add(key);
                        } else {
                            arrayList3.add(key);
                        }
                    }
                }
                if (arrayList.size() > 0) {
                    C4329e.this.f9147a.m11583a((List<String>) arrayList, RequestIpType.v4);
                }
                if (arrayList2.size() > 0) {
                    C4329e.this.f9147a.m11583a((List<String>) arrayList2, RequestIpType.v6);
                }
                if (arrayList3.size() > 0) {
                    C4329e.this.f9147a.m11583a((List<String>) arrayList3, RequestIpType.both);
                }
                if ((arrayList.size() > 0 || arrayList2.size() > 0 || arrayList3.size() > 0) && HttpDnsLog.m11666a()) {
                    HttpDnsLog.m11663a("network change, resolve hosts");
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    private RequestIpType m11445a(HttpDnsSettings.NetworkDetector networkDetector, RequestIpType requestIpType) {
        if (requestIpType != RequestIpType.auto) {
            return requestIpType;
        }
        if (networkDetector != null && c.f9159a[networkDetector.getNetType(this.f9144a.m11413a()).ordinal()] == 1) {
            return RequestIpType.v4;
        }
        return RequestIpType.both;
    }

    /* renamed from: b */
    private void m11448b(Context context, String str) {
        C4385d c4385d;
        int i11;
        if (this.f9144a.m11416a().m11374a()) {
            c4385d = this.f9152a;
            i11 = 3;
        } else {
            InitConfig initConfig = InitConfig.getInitConfig(str);
            if (CommonUtil.regionEquals(context.getSharedPreferences("httpdns_config_" + str, 0).getString("server_region", ""), initConfig != null ? CommonUtil.fixRegion(initConfig.getRegion()) : "")) {
                return;
            }
            c4385d = this.f9152a;
            i11 = 2;
        }
        c4385d.m11688a(i11);
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getHttpDnsResultForHostAsync(String str) {
        if (!this.f9144a.m11438c()) {
            HttpDnsLog.m11669c("service is disabled");
            return C4396a.f9417a;
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m11669c("host is invalid. " + str);
            return C4396a.f9417a;
        }
        if (!CommonUtil.isAnIP(str)) {
            return this.f9151a.m11660b(str, RequestIpType.both, null, null);
        }
        HttpDnsLog.m11669c("host is ip. " + str);
        return C4396a.f9417a;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getHttpDnsResultForHostSync(String str, RequestIpType requestIpType) {
        if (!this.f9144a.m11438c()) {
            HttpDnsLog.m11669c("service is disabled");
            return C4396a.f9417a;
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m11669c("host is invalid. " + str);
            return C4396a.f9417a;
        }
        if (CommonUtil.isAnIP(str)) {
            HttpDnsLog.m11669c("host is ip. " + str);
            return C4396a.f9417a;
        }
        RequestIpType requestIpTypeM11445a = m11445a(this.f9144a.m11414a(), requestIpType);
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return this.f9151a.m11657a(str, requestIpTypeM11445a, (Map<String, String>) null, (String) null);
        }
        if (HttpDnsLog.m11666a()) {
            HttpDnsLog.m11663a("request in main thread, use async request");
        }
        return this.f9151a.m11660b(str, requestIpTypeM11445a, null, null);
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getHttpDnsResultForHostSyncNonBlocking(String str, RequestIpType requestIpType) {
        if (!this.f9144a.m11438c()) {
            HttpDnsLog.m11669c("service is disabled");
            return C4396a.f9417a;
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m11669c("host is invalid. " + str);
            return C4396a.f9417a;
        }
        if (!CommonUtil.isAnIP(str)) {
            return this.f9151a.m11660b(str, m11445a(this.f9144a.m11414a(), requestIpType), null, null);
        }
        HttpDnsLog.m11669c("host is ip. " + str);
        return C4396a.f9417a;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getIpsByHostAsync(String str, RequestIpType requestIpType) {
        if (!this.f9144a.m11438c()) {
            HttpDnsLog.m11669c("service is disabled");
            return C4396a.f9417a;
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m11669c("host is invalid. " + str);
            return C4396a.f9417a;
        }
        if (!CommonUtil.isAnIP(str)) {
            return this.f9151a.m11660b(str, m11445a(this.f9144a.m11414a(), requestIpType), null, null);
        }
        HttpDnsLog.m11669c("host is ip. " + str);
        return C4396a.f9417a;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void setPreResolveHosts(List<String> list) {
        if (!this.f9144a.m11438c()) {
            HttpDnsLog.m11669c("service is disabled");
        } else if (list == null || list.size() == 0) {
            HttpDnsLog.m11669c("setPreResolveHosts empty list");
        } else {
            setPreResolveHosts(list, RequestIpType.v4);
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void setRegion(Region region) {
        setRegion(region == null ? "" : region.getRegion());
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.f.e$c */
    public static /* synthetic */ class c {

        /* renamed from: a */
        static final /* synthetic */ int[] f9159a;

        static {
            int[] iArr = new int[NetType.values().length];
            f9159a = iArr;
            try {
                iArr[NetType.v4.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* renamed from: b */
    public void m11455b(String str) {
        if (this.f9144a.m11438c()) {
            if (str == null || str.equals("")) {
                HttpDnsLog.m11667b("set empty secret!?");
            }
            this.f9145a.m11458a(str);
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void cleanHostCache(ArrayList<String> arrayList) {
        C4339c c4339c = new C4339c();
        if (arrayList == null || arrayList.size() == 0) {
            this.f9150a.m11633a();
            c4339c.m11517d(1);
        } else {
            c4339c.m11517d(2);
            this.f9150a.m11638a(arrayList);
        }
        c4339c.m11525c(200);
        c4339c.m11519a((int) (System.currentTimeMillis() - c4339c.mo11507a()));
        this.f9144a.m11418a().m11499b(c4339c);
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getAllByHostAsync(String str) {
        if (!this.f9144a.m11438c()) {
            HttpDnsLog.m11669c("service is disabled");
            return C4396a.f9417a;
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m11669c("host is invalid. " + str);
            return C4396a.f9417a;
        }
        if (!CommonUtil.isAnIP(str)) {
            return this.f9151a.m11660b(str, RequestIpType.both, null, null);
        }
        HttpDnsLog.m11669c("host is ip. " + str);
        return C4396a.f9417a;
    }

    @Override // com.alibaba.sdk.android.httpdns.SyncService
    public HTTPDNSResult getByHost(String str, RequestIpType requestIpType) {
        if (!this.f9144a.m11438c()) {
            HttpDnsLog.m11669c("service is disabled");
            return C4396a.f9417a;
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m11669c("host is invalid. " + str);
            return C4396a.f9417a;
        }
        if (CommonUtil.isAnIP(str)) {
            HttpDnsLog.m11669c("host is ip. " + str);
            return C4396a.f9417a;
        }
        RequestIpType requestIpTypeM11445a = m11445a(this.f9144a.m11414a(), requestIpType);
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return this.f9151a.m11657a(str, requestIpTypeM11445a, (Map<String, String>) null, (String) null);
        }
        if (HttpDnsLog.m11666a()) {
            HttpDnsLog.m11663a("request in main thread, use async request");
        }
        return this.f9151a.m11660b(str, requestIpTypeM11445a, null, null);
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getHttpDnsResultForHostAsync(String str, RequestIpType requestIpType) {
        if (!this.f9144a.m11438c()) {
            HttpDnsLog.m11669c("service is disabled");
            return C4396a.f9417a;
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m11669c("host is invalid. " + str);
            return C4396a.f9417a;
        }
        if (!CommonUtil.isAnIP(str)) {
            return this.f9151a.m11660b(str, m11445a(this.f9144a.m11414a(), requestIpType), null, null);
        }
        HttpDnsLog.m11669c("host is ip. " + str);
        return C4396a.f9417a;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getHttpDnsResultForHostSync(String str, RequestIpType requestIpType, Map<String, String> map, String str2) {
        if (!this.f9144a.m11438c()) {
            HttpDnsLog.m11669c("service is disabled");
            return C4396a.f9417a;
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m11669c("host is invalid. " + str);
            return C4396a.f9417a;
        }
        if (CommonUtil.isAnIP(str)) {
            HttpDnsLog.m11669c("host is ip. " + str);
            return C4396a.f9417a;
        }
        RequestIpType requestIpTypeM11445a = m11445a(this.f9144a.m11414a(), requestIpType);
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return this.f9151a.m11657a(str, requestIpTypeM11445a, map, str2);
        }
        if (HttpDnsLog.m11666a()) {
            HttpDnsLog.m11663a("request in main thread, use async request");
        }
        return this.f9151a.m11660b(str, requestIpTypeM11445a, null, null);
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getHttpDnsResultForHostSyncNonBlocking(String str, RequestIpType requestIpType, Map<String, String> map, String str2) {
        if (!this.f9144a.m11438c()) {
            HttpDnsLog.m11669c("service is disabled");
            return C4396a.f9417a;
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m11669c("host is invalid. " + str);
            return C4396a.f9417a;
        }
        if (!CommonUtil.isAnIP(str)) {
            return this.f9151a.m11660b(str, m11445a(this.f9144a.m11414a(), requestIpType), map, str2);
        }
        HttpDnsLog.m11669c("host is ip. " + str);
        return C4396a.f9417a;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public String getIPv4ForHostAsync(String str) {
        StringBuilder sb2;
        String str2;
        String string;
        if (this.f9144a.m11438c()) {
            if (!CommonUtil.isAHost(str)) {
                sb2 = new StringBuilder();
                str2 = "host is invalid. ";
            } else {
                if (!CommonUtil.isAnIP(str)) {
                    String[] iPv4ListForHostAsync = getIPv4ListForHostAsync(str);
                    if (iPv4ListForHostAsync == null || iPv4ListForHostAsync.length == 0) {
                        return null;
                    }
                    return iPv4ListForHostAsync[0];
                }
                sb2 = new StringBuilder();
                str2 = "host is ip. ";
            }
            sb2.append(str2);
            sb2.append(str);
            string = sb2.toString();
        } else {
            string = "service is disabled";
        }
        HttpDnsLog.m11669c(string);
        return null;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public String[] getIPv4ListForHostAsync(String str) {
        if (!this.f9144a.m11438c()) {
            HttpDnsLog.m11669c("service is disabled");
            return new String[0];
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m11669c("host is invalid. " + str);
            return new String[0];
        }
        if (!CommonUtil.isAnIP(str)) {
            return this.f9151a.m11660b(str, RequestIpType.v4, null, null).getIps();
        }
        HttpDnsLog.m11669c("host is ip. " + str);
        return new String[0];
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public String getIPv6ByHostAsync(String str) {
        StringBuilder sb2;
        String str2;
        String string;
        if (this.f9144a.m11438c()) {
            if (!CommonUtil.isAHost(str)) {
                sb2 = new StringBuilder();
                str2 = "host is invalid. ";
            } else {
                if (!CommonUtil.isAnIP(str)) {
                    String[] iPv6sByHostAsync = getIPv6sByHostAsync(str);
                    if (iPv6sByHostAsync == null || iPv6sByHostAsync.length == 0) {
                        return null;
                    }
                    return iPv6sByHostAsync[0];
                }
                sb2 = new StringBuilder();
                str2 = "host is ip. ";
            }
            sb2.append(str2);
            sb2.append(str);
            string = sb2.toString();
        } else {
            string = "service is disabled";
        }
        HttpDnsLog.m11669c(string);
        return null;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public String getIPv6ForHostAsync(String str) {
        StringBuilder sb2;
        String str2;
        String string;
        if (this.f9144a.m11438c()) {
            if (!CommonUtil.isAHost(str)) {
                sb2 = new StringBuilder();
                str2 = "host is invalid. ";
            } else {
                if (!CommonUtil.isAnIP(str)) {
                    String[] iPv6sByHostAsync = getIPv6sByHostAsync(str);
                    if (iPv6sByHostAsync == null || iPv6sByHostAsync.length == 0) {
                        return null;
                    }
                    return iPv6sByHostAsync[0];
                }
                sb2 = new StringBuilder();
                str2 = "host is ip. ";
            }
            sb2.append(str2);
            sb2.append(str);
            string = sb2.toString();
        } else {
            string = "service is disabled";
        }
        HttpDnsLog.m11669c(string);
        return null;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public String[] getIPv6ListForHostASync(String str) {
        if (!this.f9144a.m11438c()) {
            HttpDnsLog.m11669c("service is disabled");
            return new String[0];
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m11669c("host is invalid. " + str);
            return new String[0];
        }
        if (!CommonUtil.isAnIP(str)) {
            return this.f9151a.m11660b(str, RequestIpType.v6, null, null).getIpv6s();
        }
        HttpDnsLog.m11669c("host is ip. " + str);
        return new String[0];
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public String[] getIPv6sByHostAsync(String str) {
        if (!this.f9144a.m11438c()) {
            HttpDnsLog.m11669c("service is disabled");
            return new String[0];
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m11669c("host is invalid. " + str);
            return new String[0];
        }
        if (!CommonUtil.isAnIP(str)) {
            return this.f9151a.m11660b(str, RequestIpType.v6, null, null).getIpv6s();
        }
        HttpDnsLog.m11669c("host is ip. " + str);
        return new String[0];
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public String getIpByHostAsync(String str) {
        StringBuilder sb2;
        String str2;
        String string;
        if (this.f9144a.m11438c()) {
            if (!CommonUtil.isAHost(str)) {
                sb2 = new StringBuilder();
                str2 = "host is invalid. ";
            } else {
                if (!CommonUtil.isAnIP(str)) {
                    String[] iPv4ListForHostAsync = getIPv4ListForHostAsync(str);
                    if (iPv4ListForHostAsync == null || iPv4ListForHostAsync.length == 0) {
                        return null;
                    }
                    return iPv4ListForHostAsync[0];
                }
                sb2 = new StringBuilder();
                str2 = "host is ip. ";
            }
            sb2.append(str2);
            sb2.append(str);
            string = sb2.toString();
        } else {
            string = "service is disabled";
        }
        HttpDnsLog.m11669c(string);
        return null;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getIpsByHostAsync(String str, RequestIpType requestIpType, Map<String, String> map, String str2) {
        if (!this.f9144a.m11438c()) {
            HttpDnsLog.m11669c("service is disabled");
            return C4396a.f9417a;
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m11669c("host is invalid. " + str);
            return C4396a.f9417a;
        }
        if (!CommonUtil.isAnIP(str)) {
            return this.f9151a.m11660b(str, m11445a(this.f9144a.m11414a(), requestIpType), map, str2);
        }
        HttpDnsLog.m11669c("host is ip. " + str);
        return C4396a.f9417a;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void setAuthCurrentTime(long j11) {
        if (this.f9144a.m11438c()) {
            this.f9145a.m11457a(j11);
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void setPreResolveHosts(List<String> list, RequestIpType requestIpType) {
        if (!this.f9144a.m11438c()) {
            HttpDnsLog.m11669c("service is disabled");
        } else if (list == null || list.size() == 0) {
            HttpDnsLog.m11669c("setPreResolveHosts empty list");
        } else {
            this.f9147a.m11583a(list, m11445a(this.f9144a.m11414a(), requestIpType));
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void setRegion(String str) {
        if (!this.f9144a.m11438c()) {
            HttpDnsLog.m11669c("service is disabled");
            return;
        }
        String strFixRegion = CommonUtil.fixRegion(str);
        if (!CommonUtil.regionEquals(this.f9144a.m11439d(), strFixRegion) || this.f9144a.m11426a()) {
            if (this.f9144a.m11427a(strFixRegion)) {
                this.f9150a.m11641b();
                this.f9153a.m11703a(this.f9144a.m11416a());
            }
            this.f9152a.m11689a(strFixRegion, 2);
            return;
        }
        if (HttpDnsLog.m11666a()) {
            HttpDnsLog.m11663a("region " + strFixRegion + " is same, do not update serverIps");
        }
    }

    public C4329e(Context context, String str, String str2) {
        try {
            f9143a = context;
            this.f9144a = new C4326b(context, str, str2);
            this.f9148a = new C4367e();
            this.f9145a = new C4332h(str2);
            this.f9146a = new C4348b(this.f9144a);
            this.f9153a = new C4391b(this.f9144a);
            this.f9150a = new C4375m(this.f9144a, this.f9146a, new C4312b(this.f9144a.m11413a(), this.f9144a.m11431b()), new C4370h());
            C4385d c4385d = new C4385d(this.f9144a, this);
            this.f9152a = c4385d;
            this.f9149a = new C4373k(this.f9144a, c4385d, this.f9145a);
            C4325a c4325a = new C4325a();
            this.f9151a = new C4376n(this.f9144a, this.f9146a, this.f9149a, this.f9150a, this.f9148a, c4325a);
            this.f9147a = new C4365c(this.f9144a, this.f9150a, this.f9149a, this.f9146a, this.f9148a, c4325a);
            this.f9144a.m11423a(HttpDnsNetworkDetector.getInstance());
            m11450a();
            m11449c(str);
            if (this.f9155b) {
                m11451a(context, this.f9144a);
            }
            if (!this.f9144a.m11438c()) {
                HttpDnsLog.m11670d("init fail, crash defend");
                return;
            }
            C4333a.m11461a().m11470a(context);
            C4333a.m11461a().m11471a(this);
            m11448b(context, str);
            this.f9153a.m11703a(this.f9144a.m11416a());
            mo11452a(context, str);
            if (HttpDnsLog.m11666a()) {
                HttpDnsLog.m11663a("httpdns service is init " + str);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: c */
    private void m11449c(String str) {
        InitConfig initConfig = InitConfig.getInitConfig(str);
        if (initConfig != null) {
            this.f9144a.m11422a(initConfig.getTimeout());
            this.f9144a.m11428a(initConfig.isEnableHttps());
            this.f9144a.m11424a(initConfig.getBizTags());
            this.f9144a.m11433b(initConfig.isEnableDegradationLocalDns());
            this.f9151a.m11659a(initConfig.isEnableExpiredIp());
            if (initConfig.getIPRankingList() != null) {
                this.f9146a.m11538a(initConfig.getIPRankingList());
            }
            this.f9150a.m11639a(initConfig.getHostListWithFixedIp());
            this.f9150a.m11640a(initConfig.isEnableCacheIp(), initConfig.getExpiredThresholdMillis());
            this.f9150a.m11634a(initConfig.getCacheTtlChanger());
            this.f9154a = initConfig.isResolveAfterNetworkChange();
            if (initConfig.getDegradationFilter() != null) {
                this.f9148a.m11588a(initConfig.getDegradationFilter());
            }
            if (initConfig.getNotUseHttpDnsFilter() != null) {
                this.f9148a.m11589a(initConfig.getNotUseHttpDnsFilter());
            }
            this.f9144a.m11418a().m11498a(initConfig.isEnableObservable());
            this.f9155b = initConfig.isEnableCrashDefend();
            this.f9149a.m11618a(initConfig.getSdnsGlobalParams());
        }
    }

    /* renamed from: a */
    public void m11450a() {
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getHttpDnsResultForHostAsync(String str, RequestIpType requestIpType, Map<String, String> map, String str2) {
        if (!this.f9144a.m11438c()) {
            HttpDnsLog.m11669c("service is disabled");
            return C4396a.f9417a;
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m11669c("host is invalid. " + str);
            return C4396a.f9417a;
        }
        if (!CommonUtil.isAnIP(str)) {
            return this.f9151a.m11660b(str, m11445a(this.f9144a.m11414a(), requestIpType), map, str2);
        }
        HttpDnsLog.m11669c("host is ip. " + str);
        return C4396a.f9417a;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getIpsByHostAsync(String str, Map<String, String> map, String str2) {
        if (!this.f9144a.m11438c()) {
            HttpDnsLog.m11669c("service is disabled");
            return C4396a.f9417a;
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m11669c("host is invalid. " + str);
            return C4396a.f9417a;
        }
        if (!CommonUtil.isAnIP(str)) {
            return this.f9151a.m11660b(str, RequestIpType.v4, map, str2);
        }
        HttpDnsLog.m11669c("host is ip. " + str);
        return C4396a.f9417a;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public String getSessionId() {
        return C4395a.m11712a().m11713a();
    }

    /* renamed from: a */
    public void m11451a(Context context, C4326b c4326b) {
        CrashDefendApi.registerCrashDefendSdk(context, "httpdns", "2.5.0", 2, 7, new a(c4326b));
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getHttpDnsResultForHostAsync(String str, Map<String, String> map, String str2) {
        if (!this.f9144a.m11438c()) {
            HttpDnsLog.m11669c("service is disabled");
            return C4396a.f9417a;
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m11669c("host is invalid. " + str);
            return C4396a.f9417a;
        }
        if (!CommonUtil.isAnIP(str)) {
            return this.f9151a.m11660b(str, RequestIpType.v4, map, str2);
        }
        HttpDnsLog.m11669c("host is ip. " + str);
        return C4396a.f9417a;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public String[] getIpsByHostAsync(String str) {
        if (!this.f9144a.m11438c()) {
            HttpDnsLog.m11669c("service is disabled");
            return new String[0];
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m11669c("host is invalid. " + str);
            return new String[0];
        }
        if (!CommonUtil.isAnIP(str)) {
            return this.f9151a.m11660b(str, RequestIpType.v4, null, null).getIps();
        }
        HttpDnsLog.m11669c("host is ip. " + str);
        return new String[0];
    }

    /* renamed from: a */
    public void mo11452a(Context context, String str) {
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void getHttpDnsResultForHostAsync(String str, RequestIpType requestIpType, HttpDnsCallback httpDnsCallback) {
        if (!this.f9144a.m11438c()) {
            HttpDnsLog.m11669c("service is disabled");
            if (httpDnsCallback != null) {
                httpDnsCallback.onHttpDnsCompleted(C4396a.f9417a);
                return;
            }
            return;
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m11669c("host is invalid. " + str);
            if (httpDnsCallback != null) {
                httpDnsCallback.onHttpDnsCompleted(C4396a.f9417a);
                return;
            }
            return;
        }
        if (!CommonUtil.isAnIP(str)) {
            this.f9151a.m11658a(str, m11445a(this.f9144a.m11414a(), requestIpType), (Map<String, String>) null, (String) null, httpDnsCallback);
            return;
        }
        HttpDnsLog.m11669c("host is ip. " + str);
        if (httpDnsCallback != null) {
            httpDnsCallback.onHttpDnsCompleted(C4396a.f9417a);
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.p098g.C4333a.c
    /* renamed from: a */
    public void mo11453a(String str) {
        if (this.f9144a.m11438c()) {
            try {
                this.f9144a.m11436c().execute(new b());
                this.f9153a.m11703a(this.f9144a.m11416a());
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void getHttpDnsResultForHostAsync(String str, RequestIpType requestIpType, Map<String, String> map, String str2, HttpDnsCallback httpDnsCallback) {
        if (!this.f9144a.m11438c()) {
            HttpDnsLog.m11669c("service is disabled");
            if (httpDnsCallback != null) {
                httpDnsCallback.onHttpDnsCompleted(C4396a.f9417a);
                return;
            }
            return;
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m11669c("host is invalid. " + str);
            if (httpDnsCallback != null) {
                httpDnsCallback.onHttpDnsCompleted(C4396a.f9417a);
                return;
            }
            return;
        }
        if (!CommonUtil.isAnIP(str)) {
            this.f9151a.m11658a(str, m11445a(this.f9144a.m11414a(), requestIpType), map, str2, httpDnsCallback);
            return;
        }
        HttpDnsLog.m11669c("host is ip. " + str);
        if (httpDnsCallback != null) {
            httpDnsCallback.onHttpDnsCompleted(C4396a.f9417a);
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.p104m.C4385d.b
    /* renamed from: a */
    public void mo11454a(boolean z11) {
        if (this.f9144a.m11438c()) {
            if (z11) {
                this.f9150a.m11641b();
            }
            this.f9149a.m11615a();
            this.f9153a.m11703a(this.f9144a.m11416a());
        }
    }
}
