package com.networkbench.agent.impl.plugin.p418c;

import com.networkbench.agent.impl.NBSLogger;
import com.networkbench.agent.impl.data.p394c.C29272d;
import com.networkbench.agent.impl.harvest.type.HarvestableType;
import com.networkbench.agent.impl.plugin.AbstractC29614h;
import com.networkbench.agent.impl.plugin.p421f.AbstractC29599i;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29709t;
import com.networkbench.agent.impl.util.C29713x;
import com.networkbench.agent.impl.util.Logger;
import com.networkbench.agent.impl.util.p430b.C29686a;
import com.networkbench.agent.impl.util.p430b.C29688c;
import com.networkbench.com.google.gson.JsonObject;
import com.umeng.analytics.AnalyticsConfig;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.c.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29576d extends AbstractC29614h {

    /* renamed from: a */
    private static final String f111645a = "NBSAgent.LogTrackPlugin";

    /* renamed from: b */
    private JSONObject f111646b;

    /* renamed from: c */
    private String f111647c;

    /* renamed from: d */
    private long f111648d;

    /* renamed from: e */
    private long f111649e;

    /* renamed from: r */
    private boolean f111650r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.plugin.c.d$a */
    public class a implements Runnable {
        /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00cc -> B:9:0x0018). Please report as a decompilation issue!!! */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            try {
            } finally {
                try {
                } catch (Throwable th2) {
                }
            }
            if (C29576d.this.f111650r) {
                Logger.debug(C29576d.f111645a, "startTime:" + C29576d.this.f111648d + ", endTime:" + C29576d.this.f111649e + ", taskId:" + C29576d.this.f111647c);
                if (NBSLogger.getLogTraceWrapper() == null) {
                    Logger.warning(C29576d.f111645a, "logTraceWrapper is not init success");
                    if (C29688c.m119731c()) {
                    }
                } else {
                    NBSLogger.getLogTraceWrapper().m118958a(C29576d.this.f111648d, C29576d.this.f111649e, C29576d.this.f111647c);
                    if (C29688c.m119731c()) {
                    }
                }
            } else {
                Logger.debug(C29576d.f111645a, "logTrack is not allow upload");
                if (C29688c.m119731c()) {
                    C29576d.this.f111860l = false;
                }
            }
            ((AbstractC29614h) C29576d.this).f111865q.m119063a(C29576d.this.f111857i.f110513a);
        }

        public a() {
        }
    }

    @Override // com.networkbench.agent.impl.plugin.AbstractC29614h
    /* renamed from: b */
    public boolean mo118877b() {
        return false;
    }

    public C29576d(AbstractC29599i abstractC29599i, C29272d c29272d) {
        super(HarvestableType.OBJECT, abstractC29599i, c29272d);
        this.f111650r = false;
        this.f111646b = new JSONObject();
        this.f111647c = "";
        mo118876a(abstractC29599i.m119067e());
    }

    @Override // com.networkbench.agent.impl.plugin.AbstractC29614h
    /* renamed from: a */
    public void mo118876a(Map<String, Object> map) {
        try {
            this.f111646b = this.f111857i.f110516d;
            Logger.debug(f111645a, "logTrackPlugin params:" + this.f111646b + ", taskId:" + this.f111857i.f110513a);
            this.f111648d = this.f111646b.getLong(AnalyticsConfig.RTD_START_TIME);
            this.f111649e = this.f111646b.getLong("endTime");
            int i11 = this.f111646b.getInt("uploadType");
            this.f111647c = this.f111857i.f110513a;
            this.f111650r = m118931a(i11);
        } catch (Throwable th2) {
            this.f111860l = false;
            Logger.error(f111645a, "parseEnvironment", th2);
        }
    }

    @Override // com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        return new JsonObject();
    }

    /* renamed from: a */
    private boolean m118931a(int i11) {
        if (C29713x.m120074c(this.f111647c)) {
            Logger.warning(f111645a, "logTrackPlugin is empty, please check");
            return false;
        }
        boolean zM120044b = C29709t.m120044b(C29705p.m119822v().m119833K());
        if ((i11 == 0 || i11 == 2) && zM120044b) {
            return true;
        }
        return (i11 == 1 || i11 == 2) && !zM120044b;
    }

    @Override // com.networkbench.agent.impl.plugin.AbstractC29614h
    /* renamed from: a */
    public void mo118875a() {
        try {
            C29686a.m119724a().m119728a(new a());
        } catch (Throwable th2) {
            Logger.error(f111645a, "error execute runnable", th2);
        }
    }
}
