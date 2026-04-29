package com.networkbench.agent.impl.p379c;

import android.text.TextUtils;
import com.baidu.speech.asr.SpeechConstant;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.background.C29149a;
import com.networkbench.agent.impl.background.InterfaceC29150b;
import com.networkbench.agent.impl.background.NBSApplicationStateMonitor;
import com.networkbench.agent.impl.harvest.DeviceData;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.HarvestConfiguration;
import com.networkbench.agent.impl.harvest.p406a.EnumC29425r;
import com.networkbench.agent.impl.harvest.p409c.AbstractC29433c;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29680ae;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29706q;
import com.networkbench.agent.impl.util.C29709t;
import com.networkbench.agent.impl.util.C29713x;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.c.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC29159b implements InterfaceC29150b, Runnable {

    /* renamed from: d */
    private static final InterfaceC29242e f109973d = C29243f.m117462a();

    /* renamed from: e */
    private static RunnableC29159b f109974e;

    /* renamed from: a */
    public ConcurrentHashMap<String, String[]> f109975a = new ConcurrentHashMap<>();

    /* renamed from: b */
    public ConcurrentHashMap<String, String> f109976b = new ConcurrentHashMap<>();

    /* renamed from: c */
    private ScheduledExecutorService f109977c;

    /* renamed from: f */
    private boolean f109978f;

    /* renamed from: g */
    private JSONObject f109979g;

    /* renamed from: h */
    private long f109980h;

    /* renamed from: i */
    private int f109981i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.c.b$a */
    public static class a {

        /* renamed from: a */
        public SocketAddress f109982a;

        /* renamed from: b */
        public boolean f109983b = false;
    }

    @Override // com.networkbench.agent.impl.background.InterfaceC29150b
    /* renamed from: a */
    public void mo117035a(C29149a c29149a) {
    }

    /* renamed from: b */
    public void m117076b() {
        if (m117071f()) {
            return;
        }
        HarvestConfiguration configuration = Harvest.getInstance().getConfiguration();
        if (configuration.getControllerEnable()) {
            int controllerInterval = configuration.getControllerInterval();
            this.f109981i = controllerInterval;
            if (controllerInterval <= 0) {
                this.f109981i = 60;
            }
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1);
            this.f109977c = scheduledExecutorServiceNewScheduledThreadPool;
            scheduledExecutorServiceNewScheduledThreadPool.scheduleAtFixedRate(this, 0L, this.f109981i, TimeUnit.SECONDS);
            this.f109978f = true;
        }
    }

    /* renamed from: c */
    public synchronized void m117077c() {
        ScheduledExecutorService scheduledExecutorService;
        TimeUnit timeUnit;
        this.f109978f = false;
        this.f109979g = null;
        ScheduledExecutorService scheduledExecutorService2 = this.f109977c;
        if (scheduledExecutorService2 == null) {
            return;
        }
        try {
            scheduledExecutorService2.shutdown();
            scheduledExecutorService = this.f109977c;
            timeUnit = TimeUnit.SECONDS;
        } catch (Throwable unused) {
            this.f109977c.shutdownNow();
        }
        if (scheduledExecutorService.awaitTermination(3L, timeUnit)) {
            this.f109977c = null;
            return;
        }
        this.f109977c.shutdownNow();
        this.f109977c.awaitTermination(3L, timeUnit);
        this.f109977c = null;
        return;
    }

    /* renamed from: a */
    public static RunnableC29159b m117065a() {
        if (f109974e == null) {
            f109974e = new RunnableC29159b();
            NBSApplicationStateMonitor.getInstance().addApplicationStateListener(f109974e);
        }
        return f109974e;
    }

    /* renamed from: d */
    private void m117069d() {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        DeviceData deviceData = NBSAgent.getDeviceData();
        try {
            jSONArray.put(deviceData.getCarrier());
            jSONArray.put(deviceData.getConnectType());
            jSONArray.put(deviceData.getNetwrokType());
            jSONArray.put(deviceData.getLatitude());
            jSONArray.put(deviceData.getLongitude());
            jSONObject.put(SpeechConstant.DEV, jSONArray);
            AbstractC29433c response = Harvest.getInstance().getHarvestConnection().getResponse(jSONObject.toString(), EnumC29425r.CONTROLLER_DATA);
            if (response.m118489i() == 200) {
                JSONObject jSONObject2 = new JSONObject(response.m118494n());
                if (jSONObject2.getInt("status") == 200) {
                    JSONObject jSONObject3 = jSONObject2.getJSONObject("data");
                    this.f109980h = System.currentTimeMillis();
                    if (jSONObject3 != null) {
                        JSONObject jSONObject4 = this.f109979g;
                        if (jSONObject4 != null && jSONObject4.equals(jSONObject3)) {
                            return;
                        }
                        this.f109976b.clear();
                        this.f109975a.clear();
                        this.f109979g = jSONObject3;
                        m117075a(jSONObject3);
                    }
                }
            }
        } catch (Throwable th2) {
            f109973d.mo117460d("controller request error! " + th2.getMessage());
        }
    }

    /* renamed from: e */
    private String m117070e() {
        if (TextUtils.isEmpty(C29706q.f112311a)) {
            return null;
        }
        return C29706q.f112311a + "/ctl/optimus?version=" + NBSAgent.getVersion() + "&token=" + C29705p.m119822v().m119834L();
    }

    /* renamed from: f */
    private boolean m117071f() {
        return this.f109978f;
    }

    private RunnableC29159b() {
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            m117069d();
        } catch (Throwable th2) {
            C29245h.m117490q("NBSCrashSystemLog run  has an error : " + th2.getMessage());
        }
    }

    /* renamed from: a */
    public String m117073a(String str) {
        if (!Harvest.getInstance().getConfiguration().getControllerEnable() || str == null || this.f109980h + ((this.f109981i + 1) * 1000) < System.currentTimeMillis() || !this.f109976b.containsKey(str)) {
            return null;
        }
        return this.f109976b.get(str);
    }

    /* renamed from: b */
    private String m117068b(String str) {
        ConcurrentHashMap<String, String[]> concurrentHashMap;
        String[] strArr;
        if (str != null && this.f109980h + ((this.f109981i + 1) * 1000) >= System.currentTimeMillis() && (concurrentHashMap = this.f109975a) != null && concurrentHashMap.containsKey(str) && (strArr = this.f109975a.get(str)) != null && strArr.length > 0) {
            return strArr[0];
        }
        return null;
    }

    /* renamed from: a */
    public a m117072a(SocketAddress socketAddress) {
        InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddress;
        String strM119979a = C29706q.m119979a(inetSocketAddress);
        if (!C29713x.m120070a(strM119979a)) {
            strM119979a = C29709t.m120041b(strM119979a);
        }
        String strM117068b = m117068b(strM119979a);
        a aVar = new a();
        boolean zIsEmpty = TextUtils.isEmpty(strM117068b);
        aVar.f109983b = !zIsEmpty;
        if (!zIsEmpty) {
            aVar.f109982a = m117066a(strM117068b, inetSocketAddress.getPort());
            return aVar;
        }
        aVar.f109982a = socketAddress;
        return aVar;
    }

    @Override // com.networkbench.agent.impl.background.InterfaceC29150b
    /* renamed from: b */
    public void mo117036b(C29149a c29149a) {
        m117077c();
    }

    /* renamed from: a */
    public void m117074a(String str, String str2) {
        ConcurrentHashMap<String, String[]> concurrentHashMap;
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || (concurrentHashMap = this.f109975a) == null || !concurrentHashMap.contains(str)) {
            return;
        }
        this.f109975a.remove(str);
    }

    /* renamed from: a */
    public static String[] m117067a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        String[] strArr = new String[jSONArray.length()];
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            try {
                String string = jSONArray.getString(i11);
                if (!TextUtils.isEmpty(string)) {
                    strArr[i11] = string;
                }
            } catch (Exception unused) {
                C29705p.f112214B.mo117461e("parseJsonArray error when get controller!");
                return strArr;
            }
        }
        return strArr;
    }

    /* renamed from: a */
    public void m117075a(JSONObject jSONObject) {
        String string;
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("nodes");
            Iterator itKeys = jSONObject2.keys();
            int i11 = 0;
            if (itKeys != null) {
                int i12 = 0;
                while (itKeys.hasNext()) {
                    String string2 = itKeys.next().toString();
                    if (string2 != null) {
                        JSONArray jSONArray = jSONObject2.getJSONArray(string2);
                        if (m117067a(jSONArray) != null) {
                            this.f109975a.put(string2, m117067a(jSONArray));
                        }
                    }
                    int i13 = i12 + 1;
                    if (i12 == 100) {
                        break;
                    } else {
                        i12 = i13;
                    }
                }
            }
            JSONObject jSONObject3 = jSONObject.getJSONObject("alias");
            Iterator itKeys2 = jSONObject3.keys();
            if (itKeys2 != null) {
                while (itKeys2.hasNext()) {
                    String string3 = itKeys2.next().toString();
                    if (string3 != null && (string = jSONObject3.getString(string3)) != null) {
                        this.f109976b.put(string3, string);
                    }
                    int i14 = i11 + 1;
                    if (i11 == 100) {
                        return;
                    } else {
                        i11 = i14;
                    }
                }
            }
        } catch (Throwable unused) {
            C29705p.f112214B.mo117461e("parseResult error when get controller!");
        }
    }

    /* renamed from: a */
    private InetSocketAddress m117066a(String str, int i11) throws UnknownHostException {
        InetAddress byName;
        try {
            byName = InetAddress.getByName(str);
        } catch (UnknownHostException e11) {
            f109973d.mo117454a("dispatchControllerDispatch error!" + e11.getMessage());
            byName = null;
        }
        if (i11 == 443 && byName != null) {
            C29680ae.f112134e.add(byName.getHostAddress());
        }
        return new InetSocketAddress(byName, i11);
    }
}
