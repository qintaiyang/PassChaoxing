package com.networkbench.agent.impl.data.type;

import com.networkbench.agent.impl.asyncaction.C29128r;
import com.networkbench.agent.impl.data.type.SlowStartState;
import com.networkbench.agent.impl.instrumentation.NBSTraceUnit;
import com.networkbench.agent.impl.instrumentation.NBSUnit;
import com.networkbench.agent.impl.util.Logger;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import com.umeng.analytics.pro.C30777bt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.type.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29306o extends C29128r {

    /* renamed from: h */
    private static final String f110700h = "NBSAgent.PageLoadingTraceMetrics";

    /* renamed from: g */
    public String f110701g;

    /* renamed from: a */
    public void m117960a(String str) {
        this.f110701g = str;
    }

    /* renamed from: e */
    public void m117962e(long j11) {
        this.f109846f = j11;
    }

    /* renamed from: e */
    private List<NBSUnit> m117955e(NBSUnit nBSUnit) {
        List<NBSUnit> listM117961d = m117961d(nBSUnit);
        m116914a(listM117961d);
        return listM117961d;
    }

    /* renamed from: a */
    public Map<UUID, NBSUnit> m117957a() {
        return this.f109842b;
    }

    /* renamed from: d */
    public List<NBSUnit> m117961d(NBSUnit nBSUnit) {
        ArrayList arrayList = new ArrayList();
        if (nBSUnit.myUUID != null) {
            for (Map.Entry<UUID, NBSUnit> entry : this.f109842b.entrySet()) {
                if (nBSUnit.myUUID == entry.getValue().parentUUID) {
                    arrayList.add(entry.getValue());
                }
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    public long m117963f(long j11) {
        long j12 = this.f109844d.exitTimestamp;
        if (j12 > j11) {
            return 0L;
        }
        return j11 - j12;
    }

    /* renamed from: p */
    public long m117964p() {
        return this.f109846f;
    }

    /* renamed from: q */
    public JsonObject m117965q() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add(C30777bt.f118049w, new JsonArray());
        jsonObject.add("mem", new JsonArray());
        jsonObject.add("stacks", m117953a(this.f109844d, 0));
        return jsonObject;
    }

    /* renamed from: r */
    public Map<EnumC29308q, NBSUnit> m117966r() {
        HashMap map = new HashMap();
        for (Map.Entry<UUID, NBSUnit> entry : this.f109842b.entrySet()) {
            if (m117954a(entry.getValue().unitType)) {
                map.put(entry.getValue().unitType, entry.getValue());
            }
        }
        return map;
    }

    public C29306o(NBSTraceUnit nBSTraceUnit) {
        super(nBSTraceUnit);
        this.f110701g = null;
        Logger.debug(f110700h, "PageLoadingTraceMetrics rootTrace: " + nBSTraceUnit.parentUUID + ", myuuid:" + nBSTraceUnit.myUUID);
    }

    /* renamed from: a */
    private JsonArray m117953a(NBSTraceUnit nBSTraceUnit, int i11) {
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(nBSTraceUnit.callType == SlowStartState.CallType.SYNC.getValue() ? 0L : m116915b(nBSTraceUnit.entryTimestamp))));
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(m116915b(nBSTraceUnit.entryTimestamp))));
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(m116915b(nBSTraceUnit.exitTimestamp))));
        jsonArray.add(new JsonPrimitive(nBSTraceUnit.metricName));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(nBSTraceUnit.segmentType)));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(nBSTraceUnit.callType)));
        jsonArray.add(m116912a(nBSTraceUnit.threadId, nBSTraceUnit.threadName));
        jsonArray.add(m116918c(m116917c(nBSTraceUnit.myUUID)));
        if (i11 >= 10) {
            jsonArray.add(new JsonArray());
        } else {
            jsonArray.add(m117956a(m117955e((NBSUnit) nBSTraceUnit), i11));
        }
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(nBSTraceUnit.nodeType)));
        return jsonArray;
    }

    /* renamed from: a */
    public JsonArray m117956a(List<NBSUnit> list, int i11) {
        JsonArray jsonArray = new JsonArray();
        for (NBSUnit nBSUnit : list) {
            if (nBSUnit != null) {
                if (!(nBSUnit instanceof NBSTraceUnit)) {
                    C29128r.f109840a.mo117461e("child is not instance of NBSTraceUnit");
                    return jsonArray;
                }
                if (nBSUnit.parentUUID != nBSUnit.myUUID) {
                    int i12 = i11 + 1;
                    JsonArray jsonArrayM117953a = m117953a((NBSTraceUnit) nBSUnit, i11);
                    if (jsonArrayM117953a != null) {
                        jsonArray.add(jsonArrayM117953a);
                    }
                    i11 = i12;
                }
            }
        }
        return jsonArray;
    }

    /* renamed from: a */
    private boolean m117954a(EnumC29308q enumC29308q) {
        return enumC29308q != EnumC29308q.OTHER_UNIT;
    }

    /* renamed from: a */
    public void m117958a(long j11, String str, SlowStartState.CallType callType) {
        NBSTraceUnit nBSTraceUnit = new NBSTraceUnit(str, SlowStartState.SegmentType.OTHER.getValue(), callType.getValue(), j11 - 1);
        nBSTraceUnit.exitTimestamp = j11;
        m117959a(nBSTraceUnit, callType);
    }

    /* renamed from: a */
    public void m117959a(NBSUnit nBSUnit, SlowStartState.CallType callType) {
        nBSUnit.parentUUID = this.f109844d.myUUID;
        this.f109842b.put(nBSUnit.myUUID, nBSUnit);
        this.f109844d.addChild(nBSUnit);
        if (callType == SlowStartState.CallType.SYNC) {
            m116920c(nBSUnit.exitTimestamp);
        } else {
            m116922d(nBSUnit.exitTimestamp);
        }
    }
}
