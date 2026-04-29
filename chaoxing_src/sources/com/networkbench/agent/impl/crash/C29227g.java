package com.networkbench.agent.impl.crash;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.speech.asr.SpeechConstant;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.NBSAppAgent;
import com.networkbench.agent.impl.crash.anomalous.AnomalousCallBackControl;
import com.networkbench.agent.impl.harvest.HarvestConnection;
import com.networkbench.agent.impl.harvest.NBSUploadDataInterface;
import com.networkbench.agent.impl.harvest.p408b.C29429a;
import com.networkbench.agent.impl.harvest.p408b.C29430b;
import com.networkbench.agent.impl.instrumentation.TingyunErrorEventFeedBack;
import com.networkbench.agent.impl.p377b.RunnableC29129a;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p412j.EnumC29470d;
import com.networkbench.agent.impl.plugin.p421f.C29592b;
import com.networkbench.agent.impl.plugin.p421f.C29598h;
import com.networkbench.agent.impl.util.C29703n;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29706q;
import com.networkbench.agent.impl.util.C29709t;
import com.networkbench.agent.impl.util.C29713x;
import com.networkbench.agent.impl.util.p430b.C29686a;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonElement;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonParseException;
import com.networkbench.com.google.gson.JsonParser;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.crash.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29227g implements InterfaceC29226f, NBSUploadDataInterface {

    /* renamed from: a */
    public static Context f110248a;

    /* renamed from: f */
    private static C29227g f110252f;

    /* renamed from: c */
    TingyunErrorEventFeedBack f110253c;

    /* renamed from: g */
    private InterfaceC29228h f110254g = new C29230j(f110248a, f110249b);

    /* renamed from: d */
    private static final InterfaceC29242e f110250d = C29243f.m117462a();

    /* renamed from: e */
    private static final AtomicBoolean f110251e = new AtomicBoolean(false);

    /* renamed from: b */
    public static String f110249b = "NBSCrashStore";

    /* renamed from: a */
    public static C29227g m117360a() {
        if (f110252f == null) {
            f110252f = new C29227g();
        }
        return f110252f;
    }

    /* renamed from: b */
    public void m117373b() {
        Map<String, ?> mapMo117378b;
        try {
            if (f110248a == null) {
                f110250d.mo117454a("user close crash report ");
                return;
            }
            if (!C29430b.m118455a().m118468h()) {
                f110250d.mo117461e("checkSwitchOfCrash is false stop report crash");
                return;
            }
            if (C29705p.m119822v().m119952l()) {
                int i11 = 0;
                if (f110251e.compareAndSet(false, true) && (mapMo117378b = this.f110254g.mo117378b()) != null) {
                    f110250d.mo117454a("report all stored crash ,crashStore size is " + mapMo117378b.size());
                    for (Map.Entry<String, ?> entry : mapMo117378b.entrySet()) {
                        if (C29225e.m117358a(entry.getKey())) {
                            f110250d.mo117454a("crash has reported, timestamp is " + C29703n.m119810c(entry.getKey()));
                            return;
                        }
                        String strM119810c = C29703n.m119810c((String) entry.getValue());
                        if (strM119810c != null) {
                            try {
                                JsonArray jsonArrayM117368a = m117368a(strM119810c, C29705p.m119822v().m119834L());
                                JsonObject jsonObjectM117369a = m117369a(jsonArrayM117368a, C29705p.m119822v().m119834L());
                                if (HarvestConnection.isSoDisable()) {
                                    RunnableC29129a runnableC29129a = new RunnableC29129a(jsonObjectM117369a.toString(), this.f110254g, C29703n.m119810c(entry.getKey()), C29706q.f112311a, EnumC29470d.CRASH_DATA, m117363a(jsonArrayM117368a));
                                    runnableC29129a.m116935a(m117367b(jsonArrayM117368a));
                                    C29686a.m119725b().m119728a(runnableC29129a);
                                } else {
                                    C29686a.m119725b().m119728a(new RunnableC29214a(jsonObjectM117369a, this.f110254g, C29703n.m119810c(entry.getKey() + ""), EnumC29470d.CRASH_DATA.m118633a(), m117363a(jsonArrayM117368a)));
                                }
                                C29225e.m117359b(entry.getKey());
                                InterfaceC29242e interfaceC29242e = f110250d;
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("ThreadPool submit store crash report Runnable ,crash num is ");
                                i11++;
                                sb2.append(i11);
                                interfaceC29242e.mo117454a(sb2.toString());
                            } catch (JsonParseException unused) {
                                f110250d.mo117461e("invaild json str for crash");
                                this.f110254g.mo117379b(C29703n.m119810c(entry.getKey()));
                            }
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            f110250d.mo117455a("Exception occur while send stored crash", th2);
        }
    }

    @Override // com.networkbench.agent.impl.crash.InterfaceC29226f
    public boolean isSpan() {
        return false;
    }

    @Override // com.networkbench.agent.impl.crash.InterfaceC29226f
    public void notifyCrash(Thread thread, Throwable th2, long j11) {
        try {
            String strM119912d = C29705p.m119822v().m119912d(System.currentTimeMillis());
            m117370a(NBSErrorEventType.crash, strM119912d);
            NBSAgent.getImpl().m119278p().m119484b(strM119912d);
            f110252f.m117371a(new C29223c(th2, j11, C29709t.m120056g(f110248a), C29709t.m120047c("1"), Thread.getAllStackTraces(), strM119912d), true);
        } catch (Throwable th3) {
            C29429a.m118448a().m118451a(C29429a.f111161b, 0, true);
            f110250d.mo117455a("catch an Exception during reporting an user crash ", th3);
        }
    }

    private C29227g() {
    }

    @Override // com.networkbench.agent.impl.harvest.NBSUploadDataInterface
    public boolean isEnableUpload() {
        return C29705p.m119822v().m119869aF();
    }

    /* renamed from: a */
    public static void m117365a(Context context) {
        f110248a = context;
    }

    /* renamed from: a */
    public void m117371a(C29223c c29223c, boolean z11) throws InterruptedException, JsonParseException {
        AnomalousCallBackControl.getInstance().answerAnomalousCallBack(1, c29223c.m117339b(), c29223c.m117341c(), (JsonArray) null);
        if (f110248a == null) {
            return;
        }
        if (C29713x.m120074c(c29223c.m117344f()) && c29223c.m117343e() != 2) {
            try {
                if (C29705p.m119822v().m119870aG()) {
                    NBSAppAgent.debugLog(c29223c.asJsonArray().toString(), "TingyunSDK_crash");
                }
            } catch (Throwable th2) {
                C29245h.m117475c("reportCrash debugLog has error", th2);
            }
        } else {
            try {
                if (C29705p.m119822v().m119870aG()) {
                    NBSAppAgent.debugLog(c29223c.asJsonArray().toString(), "TingyunSDK_OOM");
                }
            } catch (Throwable th3) {
                C29245h.m117475c("reportCrash debugLog has error", th3);
            }
        }
        this.f110254g.mo117377a(c29223c.m117346h(), c29223c.asJsonArray().toString());
        if (C29705p.m119822v().m119952l()) {
            if (NBSAgent.getImpl() == null) {
                f110250d.mo117454a("not init the sdk, skip report");
                return;
            }
            if (isEnableUpload()) {
                InterfaceC29242e interfaceC29242e = f110250d;
                interfaceC29242e.mo117454a("report crash start");
                C29225e.m117359b(C29703n.m119809b(c29223c.m117346h()));
                if (C29598h.f111759f) {
                    C29592b c29592b = new C29592b(c29223c, f110248a);
                    C29598h.m119057a(c29592b);
                    c29592b.m119066d();
                    m117364a(1000L);
                    c29592b.m119050b();
                    if (c29223c.m117342d().size() > 0) {
                        String string = c29223c.asJsonArray().toString();
                        interfaceC29242e.mo117454a("scene store value:" + string);
                        this.f110254g.mo117377a(c29223c.m117346h(), string);
                    }
                    m117374b(c29223c, z11);
                    return;
                }
                m117374b(c29223c, z11);
            }
        }
    }

    /* renamed from: a */
    private void m117366a(Runnable runnable, boolean z11) throws InterruptedException {
        Thread thread = new Thread(runnable);
        thread.start();
        if (z11) {
            try {
                thread.join(3000L);
            } catch (InterruptedException e11) {
                thread.interrupt();
                f110250d.mo117455a("Exception occur while waiting to send crash", e11);
            }
        }
    }

    /* renamed from: b */
    public void m117374b(C29223c c29223c, boolean z11) throws InterruptedException, JsonParseException {
        JsonObject jsonObjectM117369a = m117369a(c29223c.asJsonArray(), C29705p.m119822v().m119834L());
        if (HarvestConnection.isSoDisable()) {
            try {
                m117366a(new RunnableC29129a(jsonObjectM117369a.toString(), this.f110254g, c29223c.m117346h(), C29706q.f112311a, EnumC29470d.CRASH_DATA, c29223c.m117336a()), z11);
                return;
            } catch (Exception e11) {
                f110250d.mo117455a("reportCrash error", e11);
                return;
            }
        }
        m117366a(new RunnableC29214a(jsonObjectM117369a, this.f110254g, c29223c.m117346h(), EnumC29470d.CRASH_DATA.m118633a(), c29223c.m117336a()), z11);
    }

    /* renamed from: a */
    private void m117364a(long j11) {
        try {
            Thread.sleep(j11);
        } catch (Throwable th2) {
            f110250d.mo117455a("Exception occur in blockCrashHandlerForUpload while waiting to send crash", th2);
        }
    }

    /* renamed from: a */
    public JsonArray m117368a(String str, String str2) throws JsonParseException {
        if (str != null) {
            return new JsonParser().parse(str).getAsJsonArray();
        }
        throw new IllegalArgumentException("crash message error");
    }

    /* renamed from: b */
    private String m117367b(JsonArray jsonArray) {
        JsonElement jsonElement;
        f110250d.mo117454a("getSessionId  jsonArray :" + jsonArray.toString());
        try {
            String asString = m117361a(jsonArray, 17).getAsString();
            if (!TextUtils.isEmpty(asString) && (jsonElement = new JsonParser().parse(asString).getAsJsonObject().get("session_id")) != null) {
                return jsonElement.getAsString();
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    public JsonObject m117369a(JsonArray jsonArray, String str) throws JsonParseException {
        if (jsonArray != null) {
            JsonObject jsonObject = new JsonObject();
            JsonArray jsonArray2 = new JsonArray();
            jsonArray2.add(jsonArray);
            jsonObject.add("data", jsonArray2);
            if (HarvestConnection.isSoDisable()) {
                jsonObject.addProperty("did", NBSAgent.getImpl().m119277o());
                jsonObject.add(SpeechConstant.DEV, NBSAgent.getDeviceInformation().asJsonArray());
                jsonObject.add("app", NBSAgent.getApplicationInformation().asJsonArray());
                return jsonObject;
            }
            jsonObject.addProperty("did", NBSAgent.getImpl().m119277o());
            jsonObject.add(SpeechConstant.DEV, NBSAgent.getDeviceInformation().asSocketJsonArray());
            jsonObject.add("app", NBSAgent.getApplicationInformation().asSocketJsonArray());
            return jsonObject;
        }
        throw new IllegalArgumentException("crash message error");
    }

    /* renamed from: a */
    private String m117363a(JsonArray jsonArray) {
        f110250d.mo117454a("getUserActionId  jsonArray :" + jsonArray.toString());
        return m117361a(jsonArray, 14).getAsString();
    }

    /* renamed from: a */
    private JsonElement m117362a(JsonObject jsonObject, String str) {
        if (jsonObject != null && str != null) {
            return jsonObject.get(str);
        }
        throw new IllegalArgumentException("error getElementFromJO");
    }

    /* renamed from: a */
    private JsonElement m117361a(JsonArray jsonArray, int i11) throws IndexOutOfBoundsException {
        if (jsonArray != null && i11 >= 0) {
            return jsonArray.get(i11);
        }
        throw new IllegalArgumentException("error");
    }

    /* renamed from: a */
    public void m117372a(TingyunErrorEventFeedBack tingyunErrorEventFeedBack) {
        this.f110253c = tingyunErrorEventFeedBack;
    }

    /* renamed from: a */
    public void m117370a(NBSErrorEventType nBSErrorEventType, String str) {
        TingyunErrorEventFeedBack tingyunErrorEventFeedBack = this.f110253c;
        if (tingyunErrorEventFeedBack != null) {
            tingyunErrorEventFeedBack.errorEventFeedBack(nBSErrorEventType, str);
        }
    }
}
