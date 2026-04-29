package anet.channel.detect;

import android.text.TextUtils;
import android.util.Pair;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.statist.RequestStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.IConnStrategy;
import anet.channel.strategy.StrategyCenter;
import anet.channel.strategy.dispatch.DispatchConstants;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import org.android.netutil.NetUtils;
import org.android.netutil.PingEntry;
import org.android.netutil.PingResponse;
import org.android.netutil.PingTask;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdyErrorException;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class ExceptionDetector {

    /* renamed from: a */
    long f2043a;

    /* renamed from: b */
    String f2044b;

    /* renamed from: c */
    String f2045c;

    /* renamed from: d */
    String f2046d;

    /* renamed from: e */
    LimitedQueue<Pair<String, Integer>> f2047e = new LimitedQueue<>(10);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class LimitedQueue<E> extends LinkedList<E> {

        /* renamed from: b */
        private int f2049b;

        public LimitedQueue(int i11) {
            this.f2049b = i11;
        }

        @Override // java.util.LinkedList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque, java.util.Queue
        public boolean add(E e11) {
            boolean zAdd = super.add(e11);
            while (zAdd && size() > this.f2049b) {
                super.remove();
            }
            return zAdd;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anet.channel.detect.ExceptionDetector$a */
    public class C2615a {

        /* renamed from: a */
        String f2050a;

        /* renamed from: b */
        String f2051b;

        /* renamed from: c */
        String f2052c;

        /* renamed from: d */
        Future<PingResponse> f2053d;

        /* renamed from: e */
        Future<PingResponse> f2054e;

        /* renamed from: f */
        Future<PingResponse> f2055f;

        private C2615a() {
        }

        public /* synthetic */ C2615a(ExceptionDetector exceptionDetector, C2616a c2616a) {
            this();
        }
    }

    /* renamed from: a */
    public void m2405a() {
        NetworkStatusHelper.addStatusChangeListener(new C2616a(this));
    }

    /* renamed from: b */
    public void m2407b() throws JSONException, SpdyErrorException, UnsatisfiedLinkError {
        ALog.m2654e("anet.ExceptionDetector", "network detect start.", null, new Object[0]);
        SpdyAgent.getInstance(GlobalAppRuntimeInfo.getContext(), SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        NetworkStatusHelper.NetworkStatus status = NetworkStatusHelper.getStatus();
        jSONObject2.put("status", status.getType());
        jSONObject2.put("subType", NetworkStatusHelper.getNetworkSubType());
        if (status != NetworkStatusHelper.NetworkStatus.NO) {
            if (status.isMobile()) {
                jSONObject2.put("apn", NetworkStatusHelper.getApn());
                jSONObject2.put("carrier", NetworkStatusHelper.getCarrier());
            } else {
                jSONObject2.put(DispatchConstants.BSSID, NetworkStatusHelper.getWifiBSSID());
                jSONObject2.put("ssid", NetworkStatusHelper.getWifiSSID());
            }
            jSONObject2.put("proxy", NetworkStatusHelper.getProxyType());
        }
        jSONObject.put("NetworkInfo", jSONObject2);
        String defaultGateway = status.isWifi() ? NetUtils.getDefaultGateway("114.114.114.114") : NetUtils.getPreferNextHop("114.114.114.114", 2);
        Future<PingResponse> futureLaunch = !TextUtils.isEmpty(defaultGateway) ? new PingTask(defaultGateway, 1000, 3, 0, 0).launch() : null;
        C2615a c2615aM2401a = m2401a("guide-acs.m.taobao.com", this.f2044b);
        C2615a c2615aM2401a2 = m2401a("gw.alicdn.com", this.f2046d);
        C2615a c2615aM2401a3 = m2401a("msgacs.m.taobao.com", this.f2045c);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("nextHop", defaultGateway);
        jSONObject3.put("ping", m2404a(futureLaunch));
        jSONObject.put("LocalDetect", jSONObject3);
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(m2403a(c2615aM2401a));
        jSONArray.put(m2403a(c2615aM2401a2));
        jSONArray.put(m2403a(c2615aM2401a3));
        jSONObject.put("InternetDetect", jSONArray);
        JSONObject jSONObject4 = new JSONObject();
        Iterator<Pair<String, Integer>> it = this.f2047e.iterator();
        while (it.hasNext()) {
            Pair<String, Integer> next = it.next();
            jSONObject4.put((String) next.first, next.second);
        }
        jSONObject.put("BizDetect", jSONObject4);
        this.f2047e.clear();
        ALog.m2654e("anet.ExceptionDetector", "network detect result: " + jSONObject.toString(), null, new Object[0]);
    }

    /* renamed from: a */
    public void m2406a(RequestStatistic requestStatistic) {
        if (AwcnConfig.isNetworkDetectEnable()) {
            ThreadPoolExecutorFactory.submitDetectTask(new RunnableC2618c(this, requestStatistic));
        } else {
            ALog.m2655i("anet.ExceptionDetector", "network detect closed.", null, new Object[0]);
        }
    }

    /* renamed from: c */
    public boolean m2408c() {
        if (this.f2047e.size() != 10) {
            return false;
        }
        if (NetworkStatusHelper.getStatus() == NetworkStatusHelper.NetworkStatus.NO) {
            ALog.m2654e("anet.ExceptionDetector", "no network", null, new Object[0]);
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < this.f2043a) {
            return false;
        }
        Iterator<Pair<String, Integer>> it = this.f2047e.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next().second).intValue();
            if (iIntValue == -202 || iIntValue == -400 || iIntValue == -401 || iIntValue == -405 || iIntValue == -406) {
                i11++;
            }
        }
        boolean z11 = i11 * 2 > 10;
        if (z11) {
            this.f2043a = jCurrentTimeMillis + 1800000;
        }
        return z11;
    }

    /* renamed from: a */
    private ArrayList<String> m2402a(String str, int i11) {
        PingResponse pingResponse;
        ArrayList<String> arrayList = new ArrayList<>();
        if (!TextUtils.isEmpty(str)) {
            int i12 = 0;
            while (i12 < i11) {
                int i13 = i12 + 1;
                String str2 = str;
                try {
                    pingResponse = (PingResponse) new PingTask(str2, 0, 1, 0, i13).launch().get();
                } catch (Exception unused) {
                    pingResponse = null;
                }
                StringBuilder sb2 = new StringBuilder();
                if (pingResponse != null) {
                    String lastHopIPStr = pingResponse.getLastHopIPStr();
                    double d11 = pingResponse.getResults()[0].rtt;
                    int errcode = pingResponse.getErrcode();
                    if (TextUtils.isEmpty(lastHopIPStr)) {
                        lastHopIPStr = "*";
                    }
                    sb2.append("hop=");
                    sb2.append(lastHopIPStr);
                    sb2.append(",rtt=");
                    sb2.append(d11);
                    sb2.append(",errCode=");
                    sb2.append(errcode);
                }
                arrayList.add(sb2.toString());
                str = str2;
                i12 = i13;
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private C2615a m2401a(String str, String str2) {
        C2615a c2615a = new C2615a(this, null);
        c2615a.f2050a = str;
        try {
            c2615a.f2051b = InetAddress.getByName(str).getHostAddress();
        } catch (UnknownHostException unused) {
        }
        if (!TextUtils.isEmpty(str2)) {
            c2615a.f2052c = str2;
        } else {
            List<IConnStrategy> connStrategyListByHost = StrategyCenter.getInstance().getConnStrategyListByHost(str);
            if (connStrategyListByHost != null && !connStrategyListByHost.isEmpty()) {
                c2615a.f2052c = connStrategyListByHost.get(0).getIp();
            }
        }
        String str3 = !TextUtils.isEmpty(c2615a.f2052c) ? c2615a.f2052c : c2615a.f2051b;
        if (!TextUtils.isEmpty(str3)) {
            c2615a.f2053d = new PingTask(str3, 1000, 3, 0, 0).launch();
            c2615a.f2054e = new PingTask(str3, 1000, 3, 1172, 0).launch();
            c2615a.f2055f = new PingTask(str3, 1000, 3, 1432, 0).launch();
        }
        return c2615a;
    }

    /* renamed from: a */
    private JSONObject m2403a(C2615a c2615a) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (c2615a != null && c2615a.f2053d != null) {
            jSONObject.put("host", c2615a.f2050a);
            jSONObject.put("currentIp", c2615a.f2052c);
            jSONObject.put("localIp", c2615a.f2051b);
            jSONObject.put("ping", m2404a(c2615a.f2053d));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("1200", m2404a(c2615a.f2054e));
            jSONObject2.put("1460", m2404a(c2615a.f2055f));
            jSONObject.put("MTU", jSONObject2);
            if ("guide-acs.m.taobao.com".equals(c2615a.f2050a)) {
                ArrayList<String> arrayListM2402a = m2402a(!TextUtils.isEmpty(c2615a.f2052c) ? c2615a.f2052c : c2615a.f2051b, 5);
                JSONObject jSONObject3 = new JSONObject();
                int i11 = 0;
                while (i11 < arrayListM2402a.size()) {
                    int i12 = i11 + 1;
                    jSONObject3.put(String.valueOf(i12), arrayListM2402a.get(i11));
                    i11 = i12;
                }
                jSONObject.put("traceRoute", jSONObject3);
            }
        }
        return jSONObject;
    }

    /* renamed from: a */
    private JSONObject m2404a(Future<PingResponse> future) throws ExecutionException, JSONException, InterruptedException {
        PingResponse pingResponse;
        JSONObject jSONObject = new JSONObject();
        if (future != null) {
            try {
                pingResponse = future.get();
            } catch (Exception unused) {
                pingResponse = null;
            }
            if (pingResponse != null) {
                jSONObject.put(ConfigurationName.Error_Code, pingResponse.getErrcode());
                JSONArray jSONArray = new JSONArray();
                for (PingEntry pingEntry : pingResponse.getResults()) {
                    jSONArray.put("seq=" + pingEntry.seq + ",hop=" + pingEntry.hop + ",rtt=" + pingEntry.rtt);
                }
                jSONObject.put("response", jSONArray);
                return jSONObject;
            }
        }
        return jSONObject;
    }
}
