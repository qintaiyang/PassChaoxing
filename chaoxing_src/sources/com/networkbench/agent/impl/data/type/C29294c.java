package com.networkbench.agent.impl.data.type;

import com.networkbench.agent.impl.NBSAppAgent;
import com.networkbench.agent.impl.harvest.type.HarvestableObject;
import com.networkbench.agent.impl.session.SpanFormat;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.Logger;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.type.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29294c extends HarvestableObject implements SpanFormat {

    /* renamed from: a */
    private static final String f110653a = "NBSAgent.AppHotStartData";

    /* renamed from: b */
    private static C29294c f110654b = new C29294c();

    /* renamed from: c */
    private int f110655c;

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableObject, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public synchronized JsonObject asJsonObject() {
        JsonObject jsonObject;
        jsonObject = new JsonObject();
        jsonObject.add("type", new JsonPrimitive("hotStartMetrics"));
        jsonObject.add("interval", new JsonPrimitive((Number) Long.valueOf(C29705p.m119822v().m119970s())));
        jsonObject.add("timestamp", new JsonPrimitive((Number) Long.valueOf(C29705p.m119822v().m119926g(System.currentTimeMillis()))));
        jsonObject.add("count", new JsonPrimitive((Number) Integer.valueOf(this.f110655c)));
        jsonObject.add("timestampGener", new JsonPrimitive((Number) Long.valueOf(C29705p.m119822v().m119900az())));
        return jsonObject;
    }

    /* renamed from: b */
    public void m117901b() {
        this.f110655c = 0;
    }

    /* renamed from: c */
    public synchronized void m117902c() {
        this.f110655c++;
        Logger.debug(f110653a, "driveCount:" + this.f110655c);
        try {
            if (C29705p.m119822v().m119870aG()) {
                NBSAppAgent.debugLog(asJsonObject().toString(), "TingyunSDK_hotStart");
            }
        } catch (Throwable th2) {
            Logger.debug(f110653a, "driveCount error : ", th2.toString());
        }
    }

    /* renamed from: a */
    public static C29294c m117900a() {
        return f110654b;
    }

    @Override // com.networkbench.agent.impl.session.SpanFormat
    public boolean checkData() {
        return this.f110655c == 0;
    }

    /* renamed from: d */
    public boolean m117903d() {
        return this.f110655c > 0;
    }

    @Override // com.networkbench.agent.impl.session.SpanFormat
    public String formatInfo() {
        if (checkData()) {
            return "";
        }
        return "hotStart" + asJsonObject().toString() + "\n";
    }

    @Override // com.networkbench.agent.impl.session.SpanFormat
    public void reset() {
        m117901b();
    }
}
