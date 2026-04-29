package com.networkbench.agent.impl.asyncaction;

import com.networkbench.agent.impl.instrumentation.NBSTraceUnit;
import com.networkbench.agent.impl.instrumentation.NBSTransactionState;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.asyncaction.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29109a extends C29128r {

    /* renamed from: g */
    private String f109795g;

    /* renamed from: h */
    private Map<UUID, JsonObject> f109796h;

    @Override // com.networkbench.agent.impl.asyncaction.C29128r
    /* renamed from: a */
    public void mo116819a(NBSTransactionState nBSTransactionState) {
        if (this.f109796h.containsKey(nBSTransactionState.getAttachedUnit())) {
            return;
        }
        this.f109796h.put(nBSTransactionState.getAttachedUnit(), nBSTransactionState.networkForActionTrace(this.f109845e));
    }

    public C29109a(NBSTraceUnit nBSTraceUnit, String str) {
        super(nBSTraceUnit);
        this.f109796h = new ConcurrentHashMap();
        this.f109795g = str;
    }

    /* renamed from: a */
    public JsonArray m116818a() {
        JsonArray jsonArray = new JsonArray();
        synchronized (this.f109796h) {
            try {
                Iterator<JsonObject> it = this.f109796h.values().iterator();
                while (it.hasNext()) {
                    jsonArray.add(it.next());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return jsonArray;
    }
}
