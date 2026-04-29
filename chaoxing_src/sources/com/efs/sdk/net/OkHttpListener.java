package com.efs.sdk.net;

import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.ProcessUtil;
import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;
import com.efs.sdk.base.protocol.record.EfsJSONLog;
import com.efs.sdk.base.samplingwhitelist.SamplingWhiteListUtil;
import com.efs.sdk.net.p287a.C25695a;
import com.efs.sdk.net.p287a.C25705b;
import com.efs.sdk.net.p287a.C25706c;
import com.efs.sdk.net.p287a.C25707d;
import com.efs.sdk.net.p287a.C25708e;
import com.efs.sdk.net.p287a.C25709f;
import com.efs.sdk.net.p289b.C25710a;
import com.iflytek.cloud.msc.module.z895z;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.pro.C30777bt;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import l30.C37317b;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class OkHttpListener extends EventListener {

    /* renamed from: a */
    private static AtomicInteger f98286a = new AtomicInteger(0);

    /* renamed from: b */
    private boolean f98287b;

    /* renamed from: c */
    private List f98288c = new ArrayList();

    /* renamed from: a */
    private static void m105090a(Call call, String str) {
        Map<String, Long> map;
        try {
            C25709f c25709fM105114a = C25708e.m105114a(call);
            if (c25709fM105114a == null) {
                return;
            }
            C25707d c25707dM105095c = C25695a.m105091a().m105095c(c25709fM105114a.f98363a);
            if (c25707dM105095c == null || (map = c25707dM105095c.f98360E) == null) {
                return;
            }
            map.put(str, Long.valueOf(System.currentTimeMillis()));
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static EventListener.Factory get() {
        return new EventListener.Factory() { // from class: com.efs.sdk.net.OkHttpListener.1
            @Override // okhttp3.EventListener.Factory
            @NotNull
            public final EventListener create(@NotNull Call call) {
                return new OkHttpListener();
            }
        };
    }

    @Override // okhttp3.EventListener
    public void callEnd(@NotNull Call call) {
        super.callEnd(call);
        try {
            Log.m104351d("NetTrace-Listener", "callEnd");
            if (!this.f98287b && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m104351d("NetTrace-Listener", "callEnd net enable false.");
                return;
            }
            m105090a(call, C25707d.f98331b);
            m105089a(call);
            C25708e.m105116b(call);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void callFailed(@NotNull Call call, @NotNull IOException iOException) {
        super.callFailed(call, iOException);
        try {
            Log.m104351d("NetTrace-Listener", "callFailed");
            if (!this.f98287b && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m104351d("NetTrace-Listener", "callFailed net enable false.");
                return;
            }
            m105090a(call, C25707d.f98332c);
            m105089a(call);
            C25708e.m105116b(call);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void callStart(@NotNull Call call) {
        super.callStart(call);
        try {
            Log.m104351d("NetTrace-Listener", "callStart");
            if (NetManager.getNetConfigManager() != null && NetManager.getNetConfigManager().enableTracer()) {
                this.f98287b = true;
            }
            if (!this.f98287b && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m104351d("NetTrace-Listener", "callStart net enable false.");
                return;
            }
            C25708e.m105115a(call, new C25709f(String.valueOf(f98286a.getAndIncrement()), System.currentTimeMillis()));
            m105090a(call, C25707d.f98330a);
            try {
                C25709f c25709fM105114a = C25708e.m105114a(call);
                if (c25709fM105114a == null) {
                    return;
                }
                C25707d c25707dM105095c = C25695a.m105091a().m105095c(c25709fM105114a.f98363a);
                if (c25707dM105095c != null) {
                    c25707dM105095c.f98357B = call.request().url().toString();
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void connectEnd(@NotNull Call call, @NotNull InetSocketAddress inetSocketAddress, @NotNull Proxy proxy, @Nullable Protocol protocol) {
        super.connectEnd(call, inetSocketAddress, proxy, protocol);
        try {
            Log.m104351d("NetTrace-Listener", "connectEnd");
            if (!this.f98287b && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m104351d("NetTrace-Listener", "connectEnd net enable false.");
                return;
            }
            m105090a(call, C25707d.f98338i);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void connectFailed(@NotNull Call call, @NotNull InetSocketAddress inetSocketAddress, @NotNull Proxy proxy, @Nullable Protocol protocol, @NotNull IOException iOException) {
        super.connectFailed(call, inetSocketAddress, proxy, protocol, iOException);
        try {
            Log.m104351d("NetTrace-Listener", "connectFailed");
            if (!this.f98287b && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m104351d("NetTrace-Listener", "connectFailed net enable false.");
                return;
            }
            m105090a(call, C25707d.f98339j);
            m105089a(call);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void connectStart(@NotNull Call call, @NotNull InetSocketAddress inetSocketAddress, @NotNull Proxy proxy) {
        super.connectStart(call, inetSocketAddress, proxy);
        try {
            Log.m104351d("NetTrace-Listener", "connectStart");
            if (!this.f98287b && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m104351d("NetTrace-Listener", "connectStart net enable false.");
                return;
            }
            m105090a(call, C25707d.f98335f);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void connectionAcquired(@NotNull Call call, @NotNull Connection connection) {
        super.connectionAcquired(call, connection);
        try {
            Log.m104351d("NetTrace-Listener", "connectionAcquired");
            if (!this.f98287b && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m104351d("NetTrace-Listener", "callStart net enable false.");
                return;
            }
            InetAddress inetAddress = connection.socket().getInetAddress();
            if (inetAddress != null) {
                String hostAddress = inetAddress.getHostAddress();
                try {
                    C25709f c25709fM105114a = C25708e.m105114a(call);
                    if (c25709fM105114a == null) {
                        return;
                    }
                    C25707d c25707dM105095c = C25695a.m105091a().m105095c(c25709fM105114a.f98363a);
                    if (c25707dM105095c != null) {
                        c25707dM105095c.f98358C = hostAddress;
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void dnsEnd(@NotNull Call call, @NotNull String str, @NotNull List<InetAddress> list) {
        super.dnsEnd(call, str, list);
        try {
            Log.m104351d("NetTrace-Listener", "dnsEnd");
            if (!this.f98287b && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m104351d("NetTrace-Listener", "dnsEnd net enable false.");
                return;
            }
            m105090a(call, C25707d.f98334e);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void dnsStart(@NotNull Call call, @NotNull String str) {
        super.dnsStart(call, str);
        try {
            Log.m104351d("NetTrace-Listener", "dnsStart");
            if (!this.f98287b && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m104351d("NetTrace-Listener", "dnsStart net enable false.");
                return;
            }
            m105090a(call, C25707d.f98333d);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void requestBodyEnd(@NotNull Call call, long j11) {
        super.requestBodyEnd(call, j11);
        try {
            Log.m104351d("NetTrace-Listener", "requestBodyEnd");
            call.request().body();
            if (!this.f98287b && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m104351d("NetTrace-Listener", "requestBodyEnd net enable false.");
                return;
            }
            m105090a(call, C25707d.f98343n);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void requestBodyStart(@NotNull Call call) {
        super.requestBodyStart(call);
        try {
            Log.m104351d("NetTrace-Listener", "requestBodyStart");
            if (!this.f98287b && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m104351d("NetTrace-Listener", "requestBodyStart net enable false.");
                return;
            }
            m105090a(call, C25707d.f98342m);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void requestHeadersEnd(@NotNull Call call, @NotNull Request request) {
        super.requestHeadersEnd(call, request);
        try {
            Log.m104351d("NetTrace-Listener", "requestHeadersEnd");
            if (!this.f98287b && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m104351d("NetTrace-Listener", "requestHeadersEnd net enable false.");
                return;
            }
            m105090a(call, C25707d.f98341l);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void requestHeadersStart(@NotNull Call call) {
        super.requestHeadersStart(call);
        try {
            Log.m104351d("NetTrace-Listener", "requestHeadersStart");
            if (!this.f98287b && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m104351d("NetTrace-Listener", "requestHeadersStart net enable false.");
                return;
            }
            m105090a(call, C25707d.f98340k);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void responseBodyEnd(@NotNull Call call, long j11) {
        super.responseBodyEnd(call, j11);
        try {
            Log.m104351d("NetTrace-Listener", "responseBodyEnd");
            if (!this.f98287b && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m104351d("NetTrace-Listener", "responseBodyEnd net enable false.");
                return;
            }
            m105090a(call, C25707d.f98347r);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void responseBodyStart(@NotNull Call call) {
        super.responseBodyStart(call);
        try {
            Log.m104351d("NetTrace-Listener", "responseBodyStart");
            if (!this.f98287b && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m104351d("NetTrace-Listener", "responseBodyStart net enable false.");
                return;
            }
            m105090a(call, C25707d.f98346q);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void responseHeadersEnd(@NotNull Call call, @NotNull Response response) {
        super.responseHeadersEnd(call, response);
        try {
            Log.m104351d("NetTrace-Listener", "responseHeadersEnd");
            if (!this.f98287b && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m104351d("NetTrace-Listener", "responseHeadersEnd net enable false.");
                return;
            }
            m105090a(call, C25707d.f98345p);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void responseHeadersStart(@NotNull Call call) {
        super.responseHeadersStart(call);
        try {
            Log.m104351d("NetTrace-Listener", "responseHeadersStart");
            if (!this.f98287b && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m104351d("NetTrace-Listener", "responseHeadersStart net enable false.");
                return;
            }
            m105090a(call, C25707d.f98344o);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void secureConnectEnd(@NotNull Call call, @Nullable Handshake handshake) {
        super.secureConnectEnd(call, handshake);
        try {
            Log.m104351d("NetTrace-Listener", "secureConnectEnd");
            if (!this.f98287b && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m104351d("NetTrace-Listener", "secureConnectEnd net enable false.");
                return;
            }
            m105090a(call, C25707d.f98337h);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // okhttp3.EventListener
    public void secureConnectStart(@NotNull Call call) {
        super.secureConnectStart(call);
        try {
            Log.m104351d("NetTrace-Listener", "secureConnectStart");
            if (!this.f98287b && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                Log.m104351d("NetTrace-Listener", "secureConnectStart net enable false.");
                return;
            }
            m105090a(call, C25707d.f98336g);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: a */
    private void m105089a(Call call) {
        String str;
        C25707d c25707dM105095c;
        try {
            C25709f c25709fM105114a = C25708e.m105114a(call);
            if (c25709fM105114a == null || (c25707dM105095c = C25695a.m105091a().m105095c((str = c25709fM105114a.f98363a))) == null) {
                return;
            }
            Map<String, Long> map = c25707dM105095c.f98360E;
            Map<String, Long> map2 = c25707dM105095c.f98361F;
            map2.put(C25707d.f98348s, Long.valueOf(C25710a.m105117a(map, C25707d.f98330a, C25707d.f98331b)));
            map2.put(C25707d.f98349t, Long.valueOf(C25710a.m105117a(map, C25707d.f98333d, C25707d.f98334e)));
            map2.put(C25707d.f98350u, Long.valueOf(C25710a.m105117a(map, C25707d.f98336g, C25707d.f98337h)));
            map2.put(C25707d.f98351v, Long.valueOf(C25710a.m105117a(map, C25707d.f98335f, C25707d.f98338i)));
            map2.put(C25707d.f98352w, Long.valueOf(C25710a.m105117a(map, C25707d.f98340k, C25707d.f98341l)));
            map2.put(C25707d.f98353x, Long.valueOf(C25710a.m105117a(map, C25707d.f98342m, C25707d.f98343n)));
            map2.put(C25707d.f98354y, Long.valueOf(C25710a.m105117a(map, C25707d.f98344o, C25707d.f98345p)));
            map2.put(C25707d.f98355z, Long.valueOf(C25710a.m105117a(map, C25707d.f98346q, C25707d.f98347r)));
            m105088a(str);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: a */
    private void m105088a(String str) {
        try {
            final C25707d c25707dM105095c = C25695a.m105091a().m105095c(str);
            final C25706c c25706cM105093a = C25695a.m105091a().m105093a(str);
            if (c25707dM105095c == null || c25706cM105093a == null) {
                return;
            }
            Map<String, Long> map = c25707dM105095c.f98360E;
            Map<String, Long> map2 = c25707dM105095c.f98361F;
            Log.m104359i("NetTrace-Listener", c25706cM105093a.toString());
            if (TextUtils.isEmpty(c25707dM105095c.f98357B)) {
                Log.m104351d("NetTrace-Listener", "url is null.");
                return;
            }
            final EfsJSONLog efsJSONLog = new EfsJSONLog(z895z.TAG_NETPERF);
            if (map.containsKey(C25707d.f98333d)) {
                efsJSONLog.put("wd_dns", map.get(C25707d.f98333d));
            }
            if (map.containsKey(C25707d.f98334e)) {
                efsJSONLog.put("wd_dnstm", map.get(C25707d.f98334e));
            }
            if (map2.containsKey(C25707d.f98349t)) {
                efsJSONLog.put("wl_dns", map2.get(C25707d.f98349t));
            }
            if (map.containsKey(C25707d.f98335f)) {
                efsJSONLog.put("wd_tcp", map.get(C25707d.f98335f));
            }
            if (map.containsKey(C25707d.f98338i)) {
                efsJSONLog.put("wd_tcptm", map.get(C25707d.f98338i));
            }
            if (map2.containsKey(C25707d.f98351v)) {
                efsJSONLog.put("wl_tcp", map2.get(C25707d.f98351v));
            }
            if (map.containsKey(C25707d.f98336g)) {
                efsJSONLog.put("wd_ssl", map.get(C25707d.f98336g));
            }
            if (map.containsKey(C25707d.f98337h)) {
                efsJSONLog.put("wd_ssltm", map.get(C25707d.f98337h));
            }
            if (map2.containsKey(C25707d.f98350u)) {
                efsJSONLog.put("wl_ssl", map2.get(C25707d.f98350u));
            }
            if (map.containsKey(C25707d.f98340k)) {
                efsJSONLog.put("wd_ds", map.get(C25707d.f98340k));
            }
            if (map.containsKey(C25707d.f98343n)) {
                efsJSONLog.put("wd_dstm", map.get(C25707d.f98343n));
            }
            if (map2.containsKey(C25707d.f98352w) && map2.containsKey(C25707d.f98353x)) {
                efsJSONLog.put("wl_ds", Long.valueOf(map2.get(C25707d.f98352w).longValue() + map2.get(C25707d.f98353x).longValue()));
            }
            if (map.containsKey(C25707d.f98344o)) {
                efsJSONLog.put("wd_srt", map.get(C25707d.f98344o));
            }
            if (map.containsKey(C25707d.f98347r)) {
                efsJSONLog.put("wd_srttm", map.get(C25707d.f98347r));
            }
            if (map2.containsKey(C25707d.f98354y) && map2.containsKey(C25707d.f98355z)) {
                efsJSONLog.put("wl_srt", Long.valueOf(map2.get(C25707d.f98354y).longValue() + map2.get(C25707d.f98355z).longValue()));
            }
            String[] strArrSplit = c25707dM105095c.f98357B.split("\\?");
            String str2 = strArrSplit != null ? strArrSplit[0] : null;
            List list = this.f98288c;
            if (list != null && str2 != null && !list.contains(str2)) {
                this.f98288c.add(str2);
                if (map.containsKey(C25707d.f98343n)) {
                    efsJSONLog.put("wd_ttfb", map.get(C25707d.f98343n));
                } else if (map.containsKey(C25707d.f98341l)) {
                    efsJSONLog.put("wd_ttfb", map.get(C25707d.f98341l));
                }
                if (map.containsKey(C25707d.f98344o)) {
                    efsJSONLog.put("wd_ttfbtm", map.get(C25707d.f98344o));
                }
                if (map.containsKey(C25707d.f98344o)) {
                    if (map.containsKey(C25707d.f98343n)) {
                        efsJSONLog.put("wl_ttfb", Long.valueOf(map.get(C25707d.f98344o).longValue() - map.get(C25707d.f98343n).longValue()));
                    } else if (map.containsKey(C25707d.f98341l)) {
                        efsJSONLog.put("wl_ttfb", Long.valueOf(map.get(C25707d.f98344o).longValue() - map.get(C25707d.f98341l).longValue()));
                    }
                }
            } else {
                efsJSONLog.put("wd_ttfb", 0);
                efsJSONLog.put("wd_ttfbtm", 0);
                efsJSONLog.put("wl_ttfb", 0);
            }
            if (map.containsKey(C25707d.f98330a)) {
                efsJSONLog.put("wd_rt", map.get(C25707d.f98330a));
            }
            if (map.containsKey(C25707d.f98331b)) {
                efsJSONLog.put("wd_rttm", map.get(C25707d.f98331b));
            }
            if (map2.containsKey(C25707d.f98348s)) {
                efsJSONLog.put("wl_rt", map2.get(C25707d.f98348s));
            }
            efsJSONLog.put("wk_res", c25706cM105093a.f98319c);
            efsJSONLog.put("wk_res_ori", c25707dM105095c.f98357B);
            efsJSONLog.put("wk_ip", c25707dM105095c.f98358C);
            efsJSONLog.put("wk_method", c25706cM105093a.f98321e);
            efsJSONLog.put("wk_rc", Integer.valueOf(c25706cM105093a.f98325i));
            efsJSONLog.put("wl_up", Long.valueOf(c25706cM105093a.f98323g));
            efsJSONLog.put("wl_down", Long.valueOf(c25706cM105093a.f98329m));
            efsJSONLog.put("wl_total", Long.valueOf(c25706cM105093a.f98323g + c25706cM105093a.f98329m));
            C25705b.m105113a(new Runnable() { // from class: com.efs.sdk.net.OkHttpListener.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public final void run() {
                    Map<String, String> map3;
                    Map<String, String> map4;
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        try {
                            String strValueOf = "";
                            if (c25707dM105095c.f98360E.containsKey(C25707d.f98330a)) {
                                strValueOf = String.valueOf(c25707dM105095c.f98360E.get(C25707d.f98330a));
                            }
                            String strM105118a = C25710a.m105118a(strValueOf + ControllerCenter.getGlobalEnvStruct().getAppid() + ControllerCenter.getGlobalEnvStruct().getSecret());
                            if (NetManager.getNetConfigManager().getNetRequestBodyCollectState() && !TextUtils.isEmpty(c25706cM105093a.f98324h)) {
                                efsJSONLog.put("wk_bd", C25710a.m105119a(C25710a.m105121a(c25706cM105093a.f98324h.getBytes(), strM105118a.getBytes())));
                            }
                            if (NetManager.getNetConfigManager().getNetResponseBodyCollectState() && !TextUtils.isEmpty(c25706cM105093a.f98327k)) {
                                efsJSONLog.put("wk_res_bd", C25710a.m105119a(C25710a.m105121a(c25706cM105093a.f98327k.getBytes(), strM105118a.getBytes())));
                            }
                            if (NetManager.getNetConfigManager().getNetRequestHeaderCollectState() && (map4 = c25706cM105093a.f98322f) != null && !map4.isEmpty()) {
                                efsJSONLog.put("wk_req_hd", C25710a.m105119a(C25710a.m105121a(new JSONObject((Map) c25706cM105093a.f98322f).toString().getBytes(), strM105118a.getBytes())));
                            }
                            if (NetManager.getNetConfigManager().getNetResponseHeaderCollectState() && (map3 = c25706cM105093a.f98328l) != null && !map3.isEmpty()) {
                                efsJSONLog.put("wk_res_hd", C25710a.m105119a(C25710a.m105121a(new JSONObject((Map) c25706cM105093a.f98328l).toString().getBytes(), strM105118a.getBytes())));
                            }
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                        OkHttpListener.m105087a(c25707dM105095c, c25706cM105093a, efsJSONLog);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    } catch (Throwable th3) {
                        th3.printStackTrace();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }
            });
            C25695a.m105091a().m105096d(str);
            C25695a.m105091a().m105094b(str);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: a */
    private static void m105086a(EfsJSONLog efsJSONLog) {
        try {
            EfsReporter reporter = NetManager.getReporter();
            if (reporter != null) {
                reporter.send(efsJSONLog);
                if (SamplingWhiteListUtil.isHitWL()) {
                    return;
                }
                SharedPreferences sharedPreferences = ControllerCenter.getGlobalEnvStruct().mAppContext.getSharedPreferences("net_launch" + ProcessUtil.getCurrentProcessName(), 0);
                String str = new SimpleDateFormat(C37317b.f137893b, Locale.CHINA).format(new Date(System.currentTimeMillis()));
                if (sharedPreferences != null) {
                    int i11 = sharedPreferences.getInt(str, 0);
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    if (editorEdit != null) {
                        editorEdit.putInt(str, i11 + 1);
                        editorEdit.apply();
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private static String m105085a(Map<String, String> map, boolean z11, boolean z12) {
        try {
            StringBuilder sb2 = new StringBuilder();
            if (!SamplingWhiteListUtil.isHitWL()) {
                sb2.append("0");
            } else {
                sb2.append("1");
            }
            sb2.append("|");
            sb2.append(NetManager.getNetConfigManager().getExtraRateFlag());
            if (map.size() != 0 && !z11 && z12) {
                sb2.append("|1");
            } else {
                sb2.append("|0");
            }
            sb2.append("|");
            sb2.append(new JSONObject((Map) map).toString());
            return C25710a.m105119a(C25710a.m105121a(sb2.toString().getBytes(), ControllerCenter.getGlobalEnvStruct().getSecret().getBytes()));
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01cb  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void m105087a(C25707d c25707d, C25706c c25706c, EfsJSONLog efsJSONLog) {
        boolean z11;
        boolean zM105120a;
        int extraDataRate;
        int iOptInt;
        try {
            SharedPreferences sharedPreferences = ControllerCenter.getGlobalEnvStruct().mAppContext.getSharedPreferences("net_launch" + ProcessUtil.getCurrentProcessName(), 0);
            String str = new SimpleDateFormat(C37317b.f137893b, Locale.CHINA).format(new Date(System.currentTimeMillis()));
            if (sharedPreferences != null) {
                int i11 = sharedPreferences.getInt(str, 0);
                if (!SamplingWhiteListUtil.isHitWL() && NetManager.getNetConfigManager().getDayLimit() != -1) {
                    if (i11 >= NetManager.getNetConfigManager().getDayLimit()) {
                        return;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        Map<String, Object> strategyMap = NetManager.getReporter().getStrategyMap();
        boolean zM105120a2 = C25710a.m105120a(NetManager.getNetConfigManager().getDataRate());
        String strM105085a = "";
        if (strategyMap == null || strategyMap.size() != 2) {
            z11 = false;
            zM105120a = false;
        } else {
            try {
                zM105120a = C25710a.m105120a(((Integer) strategyMap.get("rate")).intValue());
                if (!zM105120a2 && !zM105120a) {
                    try {
                        if (!SamplingWhiteListUtil.isHitWL()) {
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        z11 = false;
                        th.printStackTrace();
                        if (TextUtils.isEmpty(strM105085a)) {
                        }
                        efsJSONLog.put("dx", strM105085a);
                        if (SamplingWhiteListUtil.isHitWL()) {
                        }
                    }
                }
                JSONArray jSONArray = (JSONArray) strategyMap.get("stra");
                HashMap map = new HashMap();
                if (jSONArray != null && jSONArray.length() > 0) {
                    for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i12);
                        if (!TextUtils.isEmpty(c25707d.f98357B)) {
                            String strOptString = jSONObjectOptJSONObject.optString(C30777bt.f117964aN);
                            if (!TextUtils.isEmpty(strOptString)) {
                                if (!strOptString.startsWith("^")) {
                                    Uri uri = Uri.parse(c25707d.f98357B);
                                    int port = uri.getPort();
                                    if (C25710a.m105118a((port >= 0 && port <= 65535) ? uri.getHost() + Constants.COLON_SEPARATOR + port + uri.getPath() : uri.getHost() + uri.getPath()).equalsIgnoreCase(strOptString)) {
                                        iOptInt = jSONObjectOptJSONObject.optInt("v", -1);
                                        if (iOptInt == -1 && iOptInt <= 3) {
                                            int iOptInt2 = jSONObjectOptJSONObject.optInt("s", -1);
                                            if (iOptInt2 != 0) {
                                                if (iOptInt2 == 2 && NetManager.getNetConfigManager().getNetRequestBodyCollectState()) {
                                                    if (!TextUtils.isEmpty(c25706c.f98324h)) {
                                                    }
                                                }
                                            }
                                            StringBuilder sb2 = new StringBuilder();
                                            sb2.append(jSONObjectOptJSONObject.optInt("i"));
                                            map.put(sb2.toString(), "");
                                        }
                                    }
                                } else if (Pattern.matches(strOptString, c25707d.f98357B)) {
                                    iOptInt = jSONObjectOptJSONObject.optInt("v", -1);
                                    if (iOptInt == -1) {
                                    }
                                }
                            }
                        }
                    }
                }
                z11 = map.size() != 0;
                if (z11) {
                    try {
                        NetManager.getNetConfigManager().setStrategyHitCurrentProcess(true);
                    } catch (Throwable th3) {
                        th = th3;
                        th.printStackTrace();
                        if (TextUtils.isEmpty(strM105085a)) {
                        }
                        efsJSONLog.put("dx", strM105085a);
                        if (SamplingWhiteListUtil.isHitWL()) {
                        }
                    }
                }
                strM105085a = m105085a(map, zM105120a2, zM105120a);
            } catch (Throwable th4) {
                th = th4;
                z11 = false;
                zM105120a = false;
            }
        }
        if (TextUtils.isEmpty(strM105085a)) {
            strM105085a = m105085a((Map<String, String>) new HashMap(), zM105120a2, false);
        }
        efsJSONLog.put("dx", strM105085a);
        if (SamplingWhiteListUtil.isHitWL()) {
            m105086a(efsJSONLog);
            return;
        }
        if (z11) {
            if (zM105120a2 || zM105120a) {
                m105086a(efsJSONLog);
                return;
            }
            return;
        }
        if (NetManager.getNetConfigManager().getExtraRateFlag() != 1) {
            if (zM105120a2) {
                m105086a(efsJSONLog);
            }
        } else {
            if (!NetManager.getNetConfigManager().isStrategyHitCurrentProcess() || (extraDataRate = NetManager.getNetConfigManager().getExtraDataRate()) == 0) {
                return;
            }
            if (extraDataRate != 100000 && new Random().nextInt(100000) > extraDataRate) {
                return;
            }
            m105086a(efsJSONLog);
        }
    }
}
