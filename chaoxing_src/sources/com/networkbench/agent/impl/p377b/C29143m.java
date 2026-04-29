package com.networkbench.agent.impl.p377b;

import android.content.Context;
import com.baidu.speech.asr.SpeechConstant;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.NBSAppAgent;
import com.networkbench.agent.impl.crash.C29225e;
import com.networkbench.agent.impl.crash.C29230j;
import com.networkbench.agent.impl.crash.InterfaceC29228h;
import com.networkbench.agent.impl.crash.RunnableC29214a;
import com.networkbench.agent.impl.crash.anomalous.AnomalousCallBackControl;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.HarvestConnection;
import com.networkbench.agent.impl.harvest.NBSUploadDataInterface;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p412j.EnumC29470d;
import com.networkbench.agent.impl.plugin.p421f.C29591a;
import com.networkbench.agent.impl.plugin.p421f.C29598h;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29703n;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29706q;
import com.networkbench.agent.impl.util.p430b.C29686a;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonParseException;
import com.networkbench.com.google.gson.JsonParser;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.b.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29143m implements NBSUploadDataInterface {

    /* renamed from: c */
    private static C29143m f109939c = null;

    /* renamed from: d */
    private static final String f109940d = "NBSAnrStore";

    /* renamed from: a */
    public ConcurrentHashMap<String, C29139i> f109942a = new ConcurrentHashMap<>();

    /* renamed from: e */
    private InterfaceC29228h f109943e;

    /* renamed from: g */
    private Context f109944g;

    /* renamed from: b */
    private static final InterfaceC29242e f109938b = C29243f.m117462a();

    /* renamed from: f */
    private static final AtomicBoolean f109941f = new AtomicBoolean(false);

    /* renamed from: a */
    public static C29143m m117015a() {
        if (f109939c == null) {
            f109939c = new C29143m(C29705p.m119822v().m119833K());
        }
        return f109939c;
    }

    /* renamed from: b */
    private void m117018b(C29141k c29141k) {
        this.f109943e.mo117377a(c29141k.m117009e(), c29141k.asJson().toString());
    }

    /* renamed from: c */
    private JsonArray m117019c(C29141k c29141k) {
        return C29682ag.m119664i(c29141k.f109927g);
    }

    /* renamed from: d */
    private void m117020d(C29141k c29141k) {
        C29139i c29139i = this.f109942a.get(c29141k.m117009e());
        if (c29139i != null) {
            c29141k.f109925e = c29139i.f109911a;
            c29141k.f109926f = c29139i.f109912b;
            c29141k.f109922b = 2;
        }
    }

    /* renamed from: b */
    public void m117025b(C29141k c29141k, boolean z11) throws JsonParseException {
        m117020d(c29141k);
        JsonObject jsonObjectM117021a = m117021a(c29141k.asJsonArray().toString(), C29705p.m119822v().m119834L());
        if (!HarvestConnection.isSoDisable()) {
            m117017a(new RunnableC29214a(jsonObjectM117021a, this.f109943e, c29141k.m117009e(), EnumC29470d.ANR_DATA.m118633a(), C29705p.m119822v().m119974u()), z11);
            return;
        }
        try {
            m117017a(new RunnableC29129a(jsonObjectM117021a.toString(), this.f109943e, c29141k.m117009e(), C29706q.f112311a, EnumC29470d.ANR_DATA, ""), z11);
        } catch (Exception e11) {
            f109938b.mo117455a("error reportAnr", e11);
        }
    }

    private C29143m(Context context) {
        if (context != null) {
            this.f109943e = new C29230j(context, f109940d);
        }
        this.f109944g = context;
    }

    @Override // com.networkbench.agent.impl.harvest.NBSUploadDataInterface
    public boolean isEnableUpload() {
        return C29705p.m119822v().m119869aF();
    }

    /* renamed from: a */
    public void m117023a(C29141k c29141k, boolean z11) {
        AnomalousCallBackControl.getInstance().answerAnomalousCallBack(2, c29141k.m117008d(), m117019c(c29141k), "");
        m117018b(c29141k);
        if (isEnableUpload()) {
            f109938b.mo117454a("report anr start");
            C29225e.m117359b(C29703n.m119809b(c29141k.m117009e()));
            if (C29598h.f111758e) {
                C29591a c29591a = new C29591a(c29141k, z11);
                C29598h.m119057a(c29591a);
                c29591a.m119066d();
            } else {
                try {
                    if (C29705p.m119822v().m119870aG()) {
                        NBSAppAgent.debugLog(c29141k.toJsonString(), "TingyunSDK_anr");
                    }
                } catch (Throwable th2) {
                    f109938b.mo117455a("error reportAnr", th2);
                }
                Harvest.getInstance().getHarvestData().blockInfos.add(c29141k);
            }
        }
    }

    /* renamed from: b */
    public void m117024b() {
        try {
            if (this.f109944g == null) {
                f109938b.mo117454a("user close anr report ");
                return;
            }
            if (!Harvest.isAnr_enabled()) {
                f109938b.mo117461e("ANR_enabled() is " + Harvest.isAnr_enabled() + ",stop report ANR!");
                return;
            }
            AtomicBoolean atomicBoolean = f109941f;
            int i11 = 0;
            if (!atomicBoolean.compareAndSet(false, true)) {
                atomicBoolean.set(true);
                return;
            }
            Map<String, ?> mapMo117378b = this.f109943e.mo117378b();
            if (mapMo117378b != null) {
                f109938b.mo117454a("report all stored anr ,anrStore size is " + mapMo117378b.size());
                for (Map.Entry<String, ?> entry : mapMo117378b.entrySet()) {
                    if (C29225e.m117358a(entry.getKey())) {
                        f109938b.mo117454a("Anr has reported, timestamp is " + entry.getKey());
                        return;
                    }
                    String strM119810c = C29703n.m119810c((String) entry.getValue());
                    if (strM119810c != null) {
                        try {
                            JsonObject jsonObjectM117021a = m117021a(strM119810c, C29705p.m119822v().m119834L());
                            if (HarvestConnection.isSoDisable()) {
                                C29686a.m119724a().m119728a(new RunnableC29129a(jsonObjectM117021a.toString(), this.f109943e, C29703n.m119810c(entry.getKey()), C29706q.f112311a, EnumC29470d.ANR_DATA, ""));
                            } else {
                                C29686a.m119724a().m119728a(new RunnableC29214a(jsonObjectM117021a, this.f109943e, C29703n.m119810c(entry.getKey()), EnumC29470d.ANR_DATA.m118633a(), C29705p.m119822v().m119974u()));
                            }
                            C29225e.m117359b(entry.getKey());
                            InterfaceC29242e interfaceC29242e = f109938b;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("ThreadPool submit store Anr report Runnable ,Anr num is ");
                            i11++;
                            sb2.append(i11);
                            interfaceC29242e.mo117454a(sb2.toString());
                        } catch (JsonParseException unused) {
                            f109938b.mo117461e("invaild json str for anr");
                            this.f109943e.mo117379b(entry.getKey());
                        }
                    }
                }
            }
        } catch (Exception e11) {
            f109938b.mo117455a("Exception occur while send stored anr", e11);
        }
    }

    /* renamed from: a */
    private void m117017a(Runnable runnable, boolean z11) {
        C29686a.m119724a().m119728a(runnable);
    }

    /* renamed from: a */
    public void m117022a(C29141k c29141k) {
        try {
            if (Harvest.isAnr_enabled()) {
                f109939c.m117023a(c29141k, false);
            }
        } catch (Exception e11) {
            f109938b.mo117455a("report failed:", e11);
        }
    }

    /* renamed from: a */
    public JsonObject m117021a(String str, String str2) throws JsonParseException {
        if (str != null) {
            JsonObject jsonObject = new JsonObject();
            JsonArray asJsonArray = new JsonParser().parse(str).getAsJsonArray();
            JsonArray jsonArray = new JsonArray();
            jsonArray.add(asJsonArray);
            jsonObject.add("data", jsonArray);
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
        throw new IllegalArgumentException("anr message error");
    }

    /* renamed from: a */
    private String m117016a(String str) {
        return new JsonParser().parse(str).getAsJsonObject().get("data").getAsJsonArray().get(0).getAsJsonArray().get(0).getAsString();
    }
}
