package com.alibaba.sdk.android.httpdns.p064f;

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
import com.alibaba.sdk.android.httpdns.p060b.C3786b;
import com.alibaba.sdk.android.httpdns.p065g.C3807a;
import com.alibaba.sdk.android.httpdns.p067i.C3813c;
import com.alibaba.sdk.android.httpdns.p068j.C3822b;
import com.alibaba.sdk.android.httpdns.p070l.C3839c;
import com.alibaba.sdk.android.httpdns.p070l.C3841e;
import com.alibaba.sdk.android.httpdns.p070l.C3844h;
import com.alibaba.sdk.android.httpdns.p070l.C3847k;
import com.alibaba.sdk.android.httpdns.p070l.C3849m;
import com.alibaba.sdk.android.httpdns.p070l.C3850n;
import com.alibaba.sdk.android.httpdns.p071m.C3859d;
import com.alibaba.sdk.android.httpdns.p072n.C3865b;
import com.alibaba.sdk.android.httpdns.p073o.C3869a;
import com.alibaba.sdk.android.httpdns.p074p.C3870a;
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
public class C3803e implements HttpDnsService, C3859d.b, C3807a.c, SyncService {

    /* renamed from: a */
    public static Context f7416a;

    /* renamed from: a */
    protected C3800b f7417a;

    /* renamed from: a */
    private C3806h f7418a;

    /* renamed from: a */
    protected C3822b f7419a;

    /* renamed from: a */
    protected C3839c f7420a;

    /* renamed from: a */
    private C3841e f7421a;

    /* renamed from: a */
    protected C3847k f7422a;

    /* renamed from: a */
    private C3849m f7423a;

    /* renamed from: a */
    protected C3850n f7424a;

    /* renamed from: a */
    protected C3859d f7425a;

    /* renamed from: a */
    protected C3865b f7426a;

    /* renamed from: a */
    private boolean f7427a = true;

    /* renamed from: b */
    private boolean f7428b = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.f.e$a */
    public class a implements CrashDefendCallback {

        /* renamed from: a */
        final /* synthetic */ C3800b f7429a;

        public a(C3800b c3800b) {
            this.f7429a = c3800b;
        }

        @Override // com.alibaba.sdk.android.crashdefend.CrashDefendCallback
        public void onSdkClosed(int i9) {
            this.f7429a.m8143a(true);
            HttpDnsLog.m8385b("sdk will not run any more");
        }

        @Override // com.alibaba.sdk.android.crashdefend.CrashDefendCallback
        public void onSdkStart(int i9, int i10, int i11) {
            this.f7429a.m8143a(false);
        }

        @Override // com.alibaba.sdk.android.crashdefend.CrashDefendCallback
        public void onSdkStop(int i9, int i10, int i11, long j9) {
            this.f7429a.m8143a(true);
            HttpDnsLog.m8388d("sdk is not safe to run");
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
            HashMap<String, RequestIpType> mapM8350a = C3803e.this.f7423a.m8350a();
            if (HttpDnsLog.m8384a()) {
                HttpDnsLog.m8381a("network change, clean record");
            }
            C3803e.this.f7423a.m8360c();
            if (C3803e.this.f7427a && C3803e.this.f7417a.m8156c()) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (Map.Entry<String, RequestIpType> entry : mapM8350a.entrySet()) {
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
                    C3803e.this.f7420a.m8301a((List<String>) arrayList, RequestIpType.v4);
                }
                if (arrayList2.size() > 0) {
                    C3803e.this.f7420a.m8301a((List<String>) arrayList2, RequestIpType.v6);
                }
                if (arrayList3.size() > 0) {
                    C3803e.this.f7420a.m8301a((List<String>) arrayList3, RequestIpType.both);
                }
                if ((arrayList.size() > 0 || arrayList2.size() > 0 || arrayList3.size() > 0) && HttpDnsLog.m8384a()) {
                    HttpDnsLog.m8381a("network change, resolve hosts");
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    private RequestIpType m8163a(HttpDnsSettings.NetworkDetector networkDetector, RequestIpType requestIpType) {
        if (requestIpType != RequestIpType.auto) {
            return requestIpType;
        }
        if (networkDetector != null && c.f7432a[networkDetector.getNetType(this.f7417a.m8131a()).ordinal()] == 1) {
            return RequestIpType.v4;
        }
        return RequestIpType.both;
    }

    /* renamed from: b */
    private void m8166b(Context context, String str) {
        C3859d c3859d;
        int i9;
        if (this.f7417a.m8134a().m8092a()) {
            c3859d = this.f7425a;
            i9 = 3;
        } else {
            InitConfig initConfig = InitConfig.getInitConfig(str);
            if (CommonUtil.regionEquals(context.getSharedPreferences("httpdns_config_" + str, 0).getString("server_region", ""), initConfig != null ? CommonUtil.fixRegion(initConfig.getRegion()) : "")) {
                return;
            }
            c3859d = this.f7425a;
            i9 = 2;
        }
        c3859d.m8406a(i9);
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getHttpDnsResultForHostAsync(String str) {
        if (!this.f7417a.m8156c()) {
            HttpDnsLog.m8387c("service is disabled");
            return C3870a.f7690a;
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m8387c("host is invalid. " + str);
            return C3870a.f7690a;
        }
        if (!CommonUtil.isAnIP(str)) {
            return this.f7424a.m8378b(str, RequestIpType.both, null, null);
        }
        HttpDnsLog.m8387c("host is ip. " + str);
        return C3870a.f7690a;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getHttpDnsResultForHostSync(String str, RequestIpType requestIpType) {
        if (!this.f7417a.m8156c()) {
            HttpDnsLog.m8387c("service is disabled");
            return C3870a.f7690a;
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m8387c("host is invalid. " + str);
            return C3870a.f7690a;
        }
        if (CommonUtil.isAnIP(str)) {
            HttpDnsLog.m8387c("host is ip. " + str);
            return C3870a.f7690a;
        }
        RequestIpType requestIpTypeM8163a = m8163a(this.f7417a.m8132a(), requestIpType);
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return this.f7424a.m8375a(str, requestIpTypeM8163a, (Map<String, String>) null, (String) null);
        }
        if (HttpDnsLog.m8384a()) {
            HttpDnsLog.m8381a("request in main thread, use async request");
        }
        return this.f7424a.m8378b(str, requestIpTypeM8163a, null, null);
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getHttpDnsResultForHostSyncNonBlocking(String str, RequestIpType requestIpType) {
        if (!this.f7417a.m8156c()) {
            HttpDnsLog.m8387c("service is disabled");
            return C3870a.f7690a;
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m8387c("host is invalid. " + str);
            return C3870a.f7690a;
        }
        if (!CommonUtil.isAnIP(str)) {
            return this.f7424a.m8378b(str, m8163a(this.f7417a.m8132a(), requestIpType), null, null);
        }
        HttpDnsLog.m8387c("host is ip. " + str);
        return C3870a.f7690a;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getIpsByHostAsync(String str, RequestIpType requestIpType) {
        if (!this.f7417a.m8156c()) {
            HttpDnsLog.m8387c("service is disabled");
            return C3870a.f7690a;
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m8387c("host is invalid. " + str);
            return C3870a.f7690a;
        }
        if (!CommonUtil.isAnIP(str)) {
            return this.f7424a.m8378b(str, m8163a(this.f7417a.m8132a(), requestIpType), null, null);
        }
        HttpDnsLog.m8387c("host is ip. " + str);
        return C3870a.f7690a;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void setPreResolveHosts(List<String> list) {
        if (!this.f7417a.m8156c()) {
            HttpDnsLog.m8387c("service is disabled");
        } else if (list == null || list.size() == 0) {
            HttpDnsLog.m8387c("setPreResolveHosts empty list");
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
        static final /* synthetic */ int[] f7432a;

        static {
            int[] iArr = new int[NetType.values().length];
            f7432a = iArr;
            try {
                iArr[NetType.v4.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* renamed from: b */
    public void m8173b(String str) {
        if (this.f7417a.m8156c()) {
            if (str == null || str.equals("")) {
                HttpDnsLog.m8385b("set empty secret!?");
            }
            this.f7418a.m8176a(str);
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void cleanHostCache(ArrayList<String> arrayList) {
        C3813c c3813c = new C3813c();
        if (arrayList == null || arrayList.size() == 0) {
            this.f7423a.m8351a();
            c3813c.m8235d(1);
        } else {
            c3813c.m8235d(2);
            this.f7423a.m8356a(arrayList);
        }
        c3813c.m8243c(200);
        c3813c.m8237a((int) (System.currentTimeMillis() - c3813c.mo8225a()));
        this.f7417a.m8136a().m8217b(c3813c);
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getAllByHostAsync(String str) {
        if (!this.f7417a.m8156c()) {
            HttpDnsLog.m8387c("service is disabled");
            return C3870a.f7690a;
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m8387c("host is invalid. " + str);
            return C3870a.f7690a;
        }
        if (!CommonUtil.isAnIP(str)) {
            return this.f7424a.m8378b(str, RequestIpType.both, null, null);
        }
        HttpDnsLog.m8387c("host is ip. " + str);
        return C3870a.f7690a;
    }

    @Override // com.alibaba.sdk.android.httpdns.SyncService
    public HTTPDNSResult getByHost(String str, RequestIpType requestIpType) {
        if (!this.f7417a.m8156c()) {
            HttpDnsLog.m8387c("service is disabled");
            return C3870a.f7690a;
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m8387c("host is invalid. " + str);
            return C3870a.f7690a;
        }
        if (CommonUtil.isAnIP(str)) {
            HttpDnsLog.m8387c("host is ip. " + str);
            return C3870a.f7690a;
        }
        RequestIpType requestIpTypeM8163a = m8163a(this.f7417a.m8132a(), requestIpType);
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return this.f7424a.m8375a(str, requestIpTypeM8163a, (Map<String, String>) null, (String) null);
        }
        if (HttpDnsLog.m8384a()) {
            HttpDnsLog.m8381a("request in main thread, use async request");
        }
        return this.f7424a.m8378b(str, requestIpTypeM8163a, null, null);
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getHttpDnsResultForHostAsync(String str, RequestIpType requestIpType) {
        if (!this.f7417a.m8156c()) {
            HttpDnsLog.m8387c("service is disabled");
            return C3870a.f7690a;
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m8387c("host is invalid. " + str);
            return C3870a.f7690a;
        }
        if (!CommonUtil.isAnIP(str)) {
            return this.f7424a.m8378b(str, m8163a(this.f7417a.m8132a(), requestIpType), null, null);
        }
        HttpDnsLog.m8387c("host is ip. " + str);
        return C3870a.f7690a;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getHttpDnsResultForHostSync(String str, RequestIpType requestIpType, Map<String, String> map, String str2) {
        if (!this.f7417a.m8156c()) {
            HttpDnsLog.m8387c("service is disabled");
            return C3870a.f7690a;
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m8387c("host is invalid. " + str);
            return C3870a.f7690a;
        }
        if (CommonUtil.isAnIP(str)) {
            HttpDnsLog.m8387c("host is ip. " + str);
            return C3870a.f7690a;
        }
        RequestIpType requestIpTypeM8163a = m8163a(this.f7417a.m8132a(), requestIpType);
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return this.f7424a.m8375a(str, requestIpTypeM8163a, map, str2);
        }
        if (HttpDnsLog.m8384a()) {
            HttpDnsLog.m8381a("request in main thread, use async request");
        }
        return this.f7424a.m8378b(str, requestIpTypeM8163a, null, null);
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getHttpDnsResultForHostSyncNonBlocking(String str, RequestIpType requestIpType, Map<String, String> map, String str2) {
        if (!this.f7417a.m8156c()) {
            HttpDnsLog.m8387c("service is disabled");
            return C3870a.f7690a;
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m8387c("host is invalid. " + str);
            return C3870a.f7690a;
        }
        if (!CommonUtil.isAnIP(str)) {
            return this.f7424a.m8378b(str, m8163a(this.f7417a.m8132a(), requestIpType), map, str2);
        }
        HttpDnsLog.m8387c("host is ip. " + str);
        return C3870a.f7690a;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public String getIPv4ForHostAsync(String str) {
        StringBuilder sb;
        String str2;
        String string;
        if (this.f7417a.m8156c()) {
            if (!CommonUtil.isAHost(str)) {
                sb = new StringBuilder();
                str2 = "host is invalid. ";
            } else {
                if (!CommonUtil.isAnIP(str)) {
                    String[] iPv4ListForHostAsync = getIPv4ListForHostAsync(str);
                    if (iPv4ListForHostAsync == null || iPv4ListForHostAsync.length == 0) {
                        return null;
                    }
                    return iPv4ListForHostAsync[0];
                }
                sb = new StringBuilder();
                str2 = "host is ip. ";
            }
            sb.append(str2);
            sb.append(str);
            string = sb.toString();
        } else {
            string = "service is disabled";
        }
        HttpDnsLog.m8387c(string);
        return null;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public String[] getIPv4ListForHostAsync(String str) {
        if (!this.f7417a.m8156c()) {
            HttpDnsLog.m8387c("service is disabled");
            return new String[0];
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m8387c("host is invalid. " + str);
            return new String[0];
        }
        if (!CommonUtil.isAnIP(str)) {
            return this.f7424a.m8378b(str, RequestIpType.v4, null, null).getIps();
        }
        HttpDnsLog.m8387c("host is ip. " + str);
        return new String[0];
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public String getIPv6ByHostAsync(String str) {
        StringBuilder sb;
        String str2;
        String string;
        if (this.f7417a.m8156c()) {
            if (!CommonUtil.isAHost(str)) {
                sb = new StringBuilder();
                str2 = "host is invalid. ";
            } else {
                if (!CommonUtil.isAnIP(str)) {
                    String[] iPv6sByHostAsync = getIPv6sByHostAsync(str);
                    if (iPv6sByHostAsync == null || iPv6sByHostAsync.length == 0) {
                        return null;
                    }
                    return iPv6sByHostAsync[0];
                }
                sb = new StringBuilder();
                str2 = "host is ip. ";
            }
            sb.append(str2);
            sb.append(str);
            string = sb.toString();
        } else {
            string = "service is disabled";
        }
        HttpDnsLog.m8387c(string);
        return null;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public String getIPv6ForHostAsync(String str) {
        StringBuilder sb;
        String str2;
        String string;
        if (this.f7417a.m8156c()) {
            if (!CommonUtil.isAHost(str)) {
                sb = new StringBuilder();
                str2 = "host is invalid. ";
            } else {
                if (!CommonUtil.isAnIP(str)) {
                    String[] iPv6sByHostAsync = getIPv6sByHostAsync(str);
                    if (iPv6sByHostAsync == null || iPv6sByHostAsync.length == 0) {
                        return null;
                    }
                    return iPv6sByHostAsync[0];
                }
                sb = new StringBuilder();
                str2 = "host is ip. ";
            }
            sb.append(str2);
            sb.append(str);
            string = sb.toString();
        } else {
            string = "service is disabled";
        }
        HttpDnsLog.m8387c(string);
        return null;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public String[] getIPv6ListForHostASync(String str) {
        if (!this.f7417a.m8156c()) {
            HttpDnsLog.m8387c("service is disabled");
            return new String[0];
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m8387c("host is invalid. " + str);
            return new String[0];
        }
        if (!CommonUtil.isAnIP(str)) {
            return this.f7424a.m8378b(str, RequestIpType.v6, null, null).getIpv6s();
        }
        HttpDnsLog.m8387c("host is ip. " + str);
        return new String[0];
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public String[] getIPv6sByHostAsync(String str) {
        if (!this.f7417a.m8156c()) {
            HttpDnsLog.m8387c("service is disabled");
            return new String[0];
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m8387c("host is invalid. " + str);
            return new String[0];
        }
        if (!CommonUtil.isAnIP(str)) {
            return this.f7424a.m8378b(str, RequestIpType.v6, null, null).getIpv6s();
        }
        HttpDnsLog.m8387c("host is ip. " + str);
        return new String[0];
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public String getIpByHostAsync(String str) {
        StringBuilder sb;
        String str2;
        String string;
        if (this.f7417a.m8156c()) {
            if (!CommonUtil.isAHost(str)) {
                sb = new StringBuilder();
                str2 = "host is invalid. ";
            } else {
                if (!CommonUtil.isAnIP(str)) {
                    String[] iPv4ListForHostAsync = getIPv4ListForHostAsync(str);
                    if (iPv4ListForHostAsync == null || iPv4ListForHostAsync.length == 0) {
                        return null;
                    }
                    return iPv4ListForHostAsync[0];
                }
                sb = new StringBuilder();
                str2 = "host is ip. ";
            }
            sb.append(str2);
            sb.append(str);
            string = sb.toString();
        } else {
            string = "service is disabled";
        }
        HttpDnsLog.m8387c(string);
        return null;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getIpsByHostAsync(String str, RequestIpType requestIpType, Map<String, String> map, String str2) {
        if (!this.f7417a.m8156c()) {
            HttpDnsLog.m8387c("service is disabled");
            return C3870a.f7690a;
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m8387c("host is invalid. " + str);
            return C3870a.f7690a;
        }
        if (!CommonUtil.isAnIP(str)) {
            return this.f7424a.m8378b(str, m8163a(this.f7417a.m8132a(), requestIpType), map, str2);
        }
        HttpDnsLog.m8387c("host is ip. " + str);
        return C3870a.f7690a;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void setAuthCurrentTime(long j9) {
        if (this.f7417a.m8156c()) {
            this.f7418a.m8175a(j9);
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void setPreResolveHosts(List<String> list, RequestIpType requestIpType) {
        if (!this.f7417a.m8156c()) {
            HttpDnsLog.m8387c("service is disabled");
        } else if (list == null || list.size() == 0) {
            HttpDnsLog.m8387c("setPreResolveHosts empty list");
        } else {
            this.f7420a.m8301a(list, m8163a(this.f7417a.m8132a(), requestIpType));
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void setRegion(String str) {
        if (!this.f7417a.m8156c()) {
            HttpDnsLog.m8387c("service is disabled");
            return;
        }
        String strFixRegion = CommonUtil.fixRegion(str);
        if (!CommonUtil.regionEquals(this.f7417a.m8157d(), strFixRegion) || this.f7417a.m8144a()) {
            if (this.f7417a.m8145a(strFixRegion)) {
                this.f7423a.m8359b();
                this.f7426a.m8421a(this.f7417a.m8134a());
            }
            this.f7425a.m8407a(strFixRegion, 2);
            return;
        }
        if (HttpDnsLog.m8384a()) {
            HttpDnsLog.m8381a("region " + strFixRegion + " is same, do not update serverIps");
        }
    }

    public C3803e(Context context, String str, String str2) {
        try {
            f7416a = context;
            this.f7417a = new C3800b(context, str, str2);
            this.f7421a = new C3841e();
            this.f7418a = new C3806h(str2);
            this.f7419a = new C3822b(this.f7417a);
            this.f7426a = new C3865b(this.f7417a);
            this.f7423a = new C3849m(this.f7417a, this.f7419a, new C3786b(this.f7417a.m8131a(), this.f7417a.m8149b()), new C3844h());
            C3859d c3859d = new C3859d(this.f7417a, this);
            this.f7425a = c3859d;
            this.f7422a = new C3847k(this.f7417a, c3859d, this.f7418a);
            C3799a c3799a = new C3799a();
            this.f7424a = new C3850n(this.f7417a, this.f7419a, this.f7422a, this.f7423a, this.f7421a, c3799a);
            this.f7420a = new C3839c(this.f7417a, this.f7423a, this.f7422a, this.f7419a, this.f7421a, c3799a);
            this.f7417a.m8141a(HttpDnsNetworkDetector.getInstance());
            m8168a();
            m8167c(str);
            if (this.f7428b) {
                m8169a(context, this.f7417a);
            }
            if (!this.f7417a.m8156c()) {
                HttpDnsLog.m8388d("init fail, crash defend");
                return;
            }
            C3807a.m8179a().m8188a(context);
            C3807a.m8179a().m8189a(this);
            m8166b(context, str);
            this.f7426a.m8421a(this.f7417a.m8134a());
            mo8170a(context, str);
            if (HttpDnsLog.m8384a()) {
                HttpDnsLog.m8381a("httpdns service is init " + str);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* renamed from: c */
    private void m8167c(String str) {
        InitConfig initConfig = InitConfig.getInitConfig(str);
        if (initConfig != null) {
            this.f7417a.m8140a(initConfig.getTimeout());
            this.f7417a.m8146a(initConfig.isEnableHttps());
            this.f7417a.m8142a(initConfig.getBizTags());
            this.f7417a.m8151b(initConfig.isEnableDegradationLocalDns());
            this.f7424a.m8377a(initConfig.isEnableExpiredIp());
            if (initConfig.getIPRankingList() != null) {
                this.f7419a.m8256a(initConfig.getIPRankingList());
            }
            this.f7423a.m8357a(initConfig.getHostListWithFixedIp());
            this.f7423a.m8358a(initConfig.isEnableCacheIp(), initConfig.getExpiredThresholdMillis());
            this.f7423a.m8352a(initConfig.getCacheTtlChanger());
            this.f7427a = initConfig.isResolveAfterNetworkChange();
            if (initConfig.getDegradationFilter() != null) {
                this.f7421a.m8306a(initConfig.getDegradationFilter());
            }
            if (initConfig.getNotUseHttpDnsFilter() != null) {
                this.f7421a.m8307a(initConfig.getNotUseHttpDnsFilter());
            }
            this.f7417a.m8136a().m8216a(initConfig.isEnableObservable());
            this.f7428b = initConfig.isEnableCrashDefend();
            this.f7422a.m8336a(initConfig.getSdnsGlobalParams());
        }
    }

    /* renamed from: a */
    public void m8168a() {
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getHttpDnsResultForHostAsync(String str, RequestIpType requestIpType, Map<String, String> map, String str2) {
        if (!this.f7417a.m8156c()) {
            HttpDnsLog.m8387c("service is disabled");
            return C3870a.f7690a;
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m8387c("host is invalid. " + str);
            return C3870a.f7690a;
        }
        if (!CommonUtil.isAnIP(str)) {
            return this.f7424a.m8378b(str, m8163a(this.f7417a.m8132a(), requestIpType), map, str2);
        }
        HttpDnsLog.m8387c("host is ip. " + str);
        return C3870a.f7690a;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getIpsByHostAsync(String str, Map<String, String> map, String str2) {
        if (!this.f7417a.m8156c()) {
            HttpDnsLog.m8387c("service is disabled");
            return C3870a.f7690a;
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m8387c("host is invalid. " + str);
            return C3870a.f7690a;
        }
        if (!CommonUtil.isAnIP(str)) {
            return this.f7424a.m8378b(str, RequestIpType.v4, map, str2);
        }
        HttpDnsLog.m8387c("host is ip. " + str);
        return C3870a.f7690a;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public String getSessionId() {
        return C3869a.m8430a().m8431a();
    }

    /* renamed from: a */
    public void m8169a(Context context, C3800b c3800b) {
        CrashDefendApi.registerCrashDefendSdk(context, "httpdns", "2.5.0", 2, 7, new a(c3800b));
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public HTTPDNSResult getHttpDnsResultForHostAsync(String str, Map<String, String> map, String str2) {
        if (!this.f7417a.m8156c()) {
            HttpDnsLog.m8387c("service is disabled");
            return C3870a.f7690a;
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m8387c("host is invalid. " + str);
            return C3870a.f7690a;
        }
        if (!CommonUtil.isAnIP(str)) {
            return this.f7424a.m8378b(str, RequestIpType.v4, map, str2);
        }
        HttpDnsLog.m8387c("host is ip. " + str);
        return C3870a.f7690a;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public String[] getIpsByHostAsync(String str) {
        if (!this.f7417a.m8156c()) {
            HttpDnsLog.m8387c("service is disabled");
            return new String[0];
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m8387c("host is invalid. " + str);
            return new String[0];
        }
        if (!CommonUtil.isAnIP(str)) {
            return this.f7424a.m8378b(str, RequestIpType.v4, null, null).getIps();
        }
        HttpDnsLog.m8387c("host is ip. " + str);
        return new String[0];
    }

    /* renamed from: a */
    public void mo8170a(Context context, String str) {
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void getHttpDnsResultForHostAsync(String str, RequestIpType requestIpType, HttpDnsCallback httpDnsCallback) {
        if (!this.f7417a.m8156c()) {
            HttpDnsLog.m8387c("service is disabled");
            if (httpDnsCallback != null) {
                httpDnsCallback.onHttpDnsCompleted(C3870a.f7690a);
                return;
            }
            return;
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m8387c("host is invalid. " + str);
            if (httpDnsCallback != null) {
                httpDnsCallback.onHttpDnsCompleted(C3870a.f7690a);
                return;
            }
            return;
        }
        if (!CommonUtil.isAnIP(str)) {
            this.f7424a.m8376a(str, m8163a(this.f7417a.m8132a(), requestIpType), (Map<String, String>) null, (String) null, httpDnsCallback);
            return;
        }
        HttpDnsLog.m8387c("host is ip. " + str);
        if (httpDnsCallback != null) {
            httpDnsCallback.onHttpDnsCompleted(C3870a.f7690a);
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.p065g.C3807a.c
    /* renamed from: a */
    public void mo8171a(String str) {
        if (this.f7417a.m8156c()) {
            try {
                this.f7417a.m8154c().execute(new b());
                this.f7426a.m8421a(this.f7417a.m8134a());
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsService
    public void getHttpDnsResultForHostAsync(String str, RequestIpType requestIpType, Map<String, String> map, String str2, HttpDnsCallback httpDnsCallback) {
        if (!this.f7417a.m8156c()) {
            HttpDnsLog.m8387c("service is disabled");
            if (httpDnsCallback != null) {
                httpDnsCallback.onHttpDnsCompleted(C3870a.f7690a);
                return;
            }
            return;
        }
        if (!CommonUtil.isAHost(str)) {
            HttpDnsLog.m8387c("host is invalid. " + str);
            if (httpDnsCallback != null) {
                httpDnsCallback.onHttpDnsCompleted(C3870a.f7690a);
                return;
            }
            return;
        }
        if (!CommonUtil.isAnIP(str)) {
            this.f7424a.m8376a(str, m8163a(this.f7417a.m8132a(), requestIpType), map, str2, httpDnsCallback);
            return;
        }
        HttpDnsLog.m8387c("host is ip. " + str);
        if (httpDnsCallback != null) {
            httpDnsCallback.onHttpDnsCompleted(C3870a.f7690a);
        }
    }

    @Override // com.alibaba.sdk.android.httpdns.p071m.C3859d.b
    /* renamed from: a */
    public void mo8172a(boolean z9) {
        if (this.f7417a.m8156c()) {
            if (z9) {
                this.f7423a.m8359b();
            }
            this.f7422a.m8333a();
            this.f7426a.m8421a(this.f7417a.m8134a());
        }
    }
}
