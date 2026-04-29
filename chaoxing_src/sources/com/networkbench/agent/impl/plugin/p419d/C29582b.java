package com.networkbench.agent.impl.plugin.p419d;

import android.text.TextUtils;
import com.networkbench.agent.impl.data.p394c.C29272d;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.harvest.type.HarvestableType;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.plugin.AbstractC29614h;
import com.networkbench.agent.impl.plugin.C29590f;
import com.networkbench.agent.impl.plugin.p419d.C29583c;
import com.networkbench.agent.impl.plugin.p419d.C29585e;
import com.networkbench.agent.impl.plugin.p421f.AbstractC29599i;
import com.networkbench.agent.impl.plugin.p421f.C29600j;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29709t;
import com.networkbench.agent.impl.util.p430b.C29688c;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import java.io.IOException;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.d.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29582b extends AbstractC29614h {

    /* renamed from: d */
    private static final int f111677d = 30;

    /* renamed from: b */
    JSONObject f111679b;

    /* renamed from: c */
    C29583c f111680c;

    /* renamed from: e */
    private int f111681e;

    /* renamed from: r */
    private String f111682r;

    /* renamed from: s */
    private String f111683s;

    /* renamed from: a */
    protected static InterfaceC29242e f111676a = C29243f.m117462a();

    /* renamed from: t */
    private static C29600j f111678t = new C29600j();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.plugin.d.b$a */
    public class a extends Thread {
        public a() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x010d, code lost:
        
            if (com.networkbench.agent.impl.util.p430b.C29688c.m119731c() == false) goto L9;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x010d -> B:8:0x002b). Please report as a decompilation issue!!! */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            boolean z11 = true;
            try {
                try {
                } catch (Exception e11) {
                    if (e11 instanceof InterruptedException) {
                        C29582b.this.f111860l = false;
                    }
                    if (e11 instanceof IOException) {
                        C29582b.this.f111683s = e11.getMessage();
                        C29582b.this.f111860l = z11;
                        C29582b.f111676a.mo117460d("MTRPlugin errorDesc: " + C29582b.this.f111683s + ", isEndSuccess:" + C29582b.this.f111860l);
                    }
                    C29582b.f111676a.mo117460d("MTRPlugin error: " + e11);
                }
                if (C29709t.m120038a(C29705p.m119822v().m119833K())) {
                    InetAddress.getByName(C29582b.this.f111856h);
                    C29582b.f111676a.mo117454a("MTRPlugin begin run");
                    C29582b c29582b = C29582b.this;
                    c29582b.f111682r = c29582b.m119124a(C29705p.m119822v().m119833K());
                    C29582b.f111676a.mo117454a("dnsServer:" + C29582b.this.f111682r);
                    C29583c c29583c = new C29583c();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(C29582b.this.f111856h);
                    C29585e.f111701a = C29582b.this.f111681e;
                    C29585e.m118996a(arrayList, c29583c, new C29585e.a() { // from class: com.networkbench.agent.impl.plugin.d.b.a.1
                        @Override // com.networkbench.agent.impl.plugin.p419d.C29585e.a
                        /* renamed from: a */
                        public boolean mo118984a(C29583c c29583c2) {
                            if (!C29688c.m119731c()) {
                                return false;
                            }
                            C29582b.this.f111860l = false;
                            C29582b.f111676a.mo117460d("MTRPlugin NBSThreadExecutor.isExecutorServiceStop()");
                            return true;
                        }

                        @Override // com.networkbench.agent.impl.plugin.p419d.C29585e.a
                        /* renamed from: b */
                        public void mo118985b(C29583c c29583c2) {
                            C29582b c29582b2 = C29582b.this;
                            c29582b2.f111680c = c29583c2;
                            c29582b2.f111860l = true;
                        }

                        @Override // com.networkbench.agent.impl.plugin.p419d.C29585e.a
                        /* renamed from: a */
                        public void mo118983a(C29583c c29583c2, String str) {
                            C29582b.f111676a.mo117454a("MTR NetworkAnalysisTool onFailed failedContent:" + str);
                            if (TextUtils.isEmpty(C29582b.this.f111683s)) {
                                C29582b.this.f111683s = str;
                            }
                        }
                    });
                    boolean zM119731c = C29688c.m119731c();
                    z11 = zM119731c;
                    if (zM119731c) {
                    }
                } else {
                    C29582b.this.f111683s = "No network";
                    C29582b.this.f111860l = true;
                    C29245h.m117478e(" MTRRunnable  error :  断网 返回....");
                    boolean zM119731c2 = C29688c.m119731c();
                    z11 = zM119731c2;
                    if (zM119731c2) {
                        C29582b.this.f111860l = false;
                        InterfaceC29242e interfaceC29242e = C29582b.f111676a;
                        interfaceC29242e.mo117460d("MTRPlugin NBSThreadExecutor.isExecutorServiceStop()");
                        z11 = interfaceC29242e;
                    }
                }
                ((AbstractC29614h) C29582b.this).f111865q.m119063a(C29582b.this.f111857i.f110513a);
            } catch (Throwable th2) {
                if (C29688c.m119731c()) {
                    C29582b.this.f111860l = false;
                    C29582b.f111676a.mo117460d("MTRPlugin NBSThreadExecutor.isExecutorServiceStop()");
                }
                ((AbstractC29614h) C29582b.this).f111865q.m119063a(C29582b.this.f111857i.f110513a);
                throw th2;
            }
        }
    }

    public C29582b(AbstractC29599i abstractC29599i, C29272d c29272d) {
        super(HarvestableType.OBJECT, abstractC29599i, c29272d);
        f111676a.mo117454a("MTRPlugin init argumentsJson:" + c29272d.f110516d);
        this.f111858j = new C29590f(c29272d.f110516d, (String) this.f111865q.m119067e().get(ConfigurationName.PLUGIN_HOSTNAME_CONTEXT));
        mo118876a(abstractC29599i.m119067e());
        this.f111683s = "";
    }

    @Override // com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        JsonObject jsonObject = new JsonObject();
        String str = this.f111856h;
        if (str == null) {
            str = "";
        }
        jsonObject.add("host", new JsonPrimitive(str));
        C29583c c29583c = this.f111680c;
        if (c29583c == null || c29583c.f111686a.size() <= 0) {
            jsonObject.add(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, new JsonPrimitive(""));
            String str2 = this.f111682r;
            jsonObject.add("dnsserver", new JsonPrimitive(str2 != null ? str2 : ""));
            jsonObject.add("data", new JsonArray());
        } else {
            String str3 = this.f111680c.f111686a.get(0).f111696a;
            jsonObject.add(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, new JsonPrimitive(str3 == null ? "" : str3));
            if (TextUtils.isEmpty(this.f111682r) && this.f111680c.f111686a.get(0).f111698c != null && this.f111680c.f111686a.get(0).f111698c.size() > 0) {
                this.f111682r = this.f111680c.f111686a.get(0).f111698c.get(0).f111688b;
            }
            String str4 = this.f111682r;
            if (str4 == null) {
                str4 = "";
            }
            jsonObject.add("dnsserver", new JsonPrimitive(str4));
            JsonArray jsonArray = new JsonArray();
            String str5 = "";
            for (C29583c.a aVar : this.f111680c.f111686a.get(0).f111698c) {
                jsonArray.add(aVar.m118990a());
                str5 = aVar.f111688b;
            }
            jsonObject.add("data", jsonArray);
            if (TextUtils.isEmpty(str5) || !str5.equals(str3)) {
                this.f111683s = "unreachable to target host";
            } else {
                this.f111683s = "";
            }
        }
        jsonObject.add("error", new JsonPrimitive(m118979b(this.f111683s)));
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.add("result", jsonObject);
        return jsonObject2;
    }

    /* renamed from: b */
    public static String m118979b(String str) {
        if (str != null) {
            if (!str.toLowerCase().contains("unknown host") && !str.toLowerCase().contains("unable to resolve host")) {
                if (!str.toLowerCase().contains("is unreachable") && !str.toLowerCase().contains("timeout")) {
                    str.equals("No network");
                    return str;
                }
                return "unreachable to target host";
            }
            return "fail to resolve address";
        }
        return "";
    }

    @Override // com.networkbench.agent.impl.plugin.AbstractC29614h
    /* renamed from: a */
    public void mo118875a() {
        C29688c.m119730a().m119733a(new a());
    }

    @Override // com.networkbench.agent.impl.plugin.AbstractC29614h
    /* renamed from: a */
    public void mo118876a(Map<String, Object> map) {
        JSONObject jSONObject = this.f111857i.f110516d;
        if (jSONObject == null) {
            return;
        }
        try {
            this.f111679b = jSONObject;
            this.f111856h = jSONObject.optString("host", "");
        } catch (Throwable unused) {
            this.f111856h = "";
        }
        try {
            int iOptInt = this.f111679b.optInt("count", 30);
            this.f111681e = iOptInt;
            if (iOptInt <= 0) {
                this.f111681e = 30;
            }
            if (this.f111681e > 100) {
                this.f111681e = 100;
            }
        } catch (Throwable unused2) {
            this.f111681e = 30;
        }
        try {
            this.f111864p = this.f111679b.optInt("execFrequency", 60);
        } catch (Throwable unused3) {
            this.f111864p = 60;
        }
        if (this.f111856h.equals("$host")) {
            this.f111856h = (String) map.get(ConfigurationName.PLUGIN_HOSTNAME_CONTEXT);
        }
    }

    @Override // com.networkbench.agent.impl.plugin.AbstractC29614h
    /* renamed from: b */
    public boolean mo118877b() {
        if (!this.f111863o) {
            return true;
        }
        if (!f111678t.m119070a(System.currentTimeMillis())) {
            return false;
        }
        f111678t.m119071b(System.currentTimeMillis());
        return true;
    }

    /* renamed from: a */
    public void m118982a(String str) {
        TextUtils.isEmpty(str);
    }
}
