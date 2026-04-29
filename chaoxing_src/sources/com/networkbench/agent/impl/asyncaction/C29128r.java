package com.networkbench.agent.impl.asyncaction;

import androidx.annotation.VisibleForTesting;
import com.networkbench.agent.impl.data.type.EnumC29308q;
import com.networkbench.agent.impl.data.type.SlowStartState;
import com.networkbench.agent.impl.harvest.type.HarvestableObject;
import com.networkbench.agent.impl.instrumentation.NBSTraceUnit;
import com.networkbench.agent.impl.instrumentation.NBSTransactionState;
import com.networkbench.agent.impl.instrumentation.NBSUnit;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.session.screen.NBSBitmapBeansControl;
import com.networkbench.agent.impl.util.C29709t;
import com.networkbench.agent.impl.util.Logger;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import com.umeng.analytics.pro.C30777bt;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.asyncaction.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29128r extends HarvestableObject implements InterfaceC29115e {

    /* renamed from: a */
    protected static final InterfaceC29242e f109840a = C29243f.m117462a();

    /* renamed from: g */
    private static final String f109841g = "NBSAgent.TraceMetrics";

    /* renamed from: d */
    protected NBSTraceUnit f109844d;

    /* renamed from: e */
    protected long f109845e;

    /* renamed from: f */
    protected long f109846f;

    /* renamed from: i */
    private int f109848i;

    /* renamed from: j */
    private int f109849j;

    /* renamed from: k */
    private int f109850k;

    /* renamed from: b */
    @VisibleForTesting
    protected Map<UUID, NBSUnit> f109842b = new ConcurrentHashMap();

    /* renamed from: c */
    @VisibleForTesting
    protected Set<UUID> f109843c = Collections.synchronizedSet(new HashSet());

    /* renamed from: n */
    private Map<UUID, NBSTransactionState> f109853n = new ConcurrentHashMap();

    /* renamed from: h */
    private boolean f109847h = false;

    /* renamed from: l */
    private String f109851l = NBSBitmapBeansControl.getInstance().getSessionId();

    /* renamed from: m */
    private InterfaceC29113c f109852m = new C29112b();

    /* renamed from: b */
    private JsonArray m116907b(NBSTraceUnit nBSTraceUnit) {
        JsonArray jsonArray = new JsonArray();
        try {
            NBSTransactionState nBSTransactionStateM116917c = m116917c(nBSTraceUnit.myUUID);
            jsonArray.add(new JsonPrimitive((Number) Long.valueOf(nBSTraceUnit.callType == SlowStartState.CallType.SYNC.getValue() ? 0L : m116915b(nBSTraceUnit.entryTimestamp))));
            jsonArray.add(new JsonPrimitive((Number) Long.valueOf(m116915b(nBSTraceUnit.entryTimestamp))));
            jsonArray.add(new JsonPrimitive((Number) Long.valueOf(m116915b(nBSTraceUnit.exitTimestamp))));
            jsonArray.add(new JsonPrimitive(nBSTraceUnit.metricName));
            jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(nBSTraceUnit.segmentType)));
            jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(nBSTraceUnit.callType)));
            jsonArray.add(m116912a(nBSTraceUnit.threadId, nBSTraceUnit.threadName));
            jsonArray.add(m116918c(nBSTransactionStateM116917c));
            jsonArray.add(m116913a(m116909d(nBSTraceUnit), false));
            jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(nBSTraceUnit.nodeType)));
            return jsonArray;
        } catch (Throwable th2) {
            C29245h.m117475c("traceToTree error:", th2);
            return jsonArray;
        }
    }

    /* renamed from: a */
    public void mo116819a(NBSTransactionState nBSTransactionState) {
    }

    @VisibleForTesting
    /* renamed from: c */
    public List<NBSUnit> m116919c(NBSUnit nBSUnit) {
        ArrayList arrayList = new ArrayList();
        if (!nBSUnit.getChildren().isEmpty()) {
            Iterator<UUID> it = nBSUnit.getChildren().iterator();
            while (it.hasNext()) {
                NBSUnit nBSUnit2 = this.f109842b.get(it.next());
                if (nBSUnit2 != null) {
                    if (nBSUnit2.isRootUnit) {
                        arrayList.addAll(m116919c(nBSUnit2));
                    } else {
                        arrayList.add(nBSUnit2);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public JsonObject m116921d() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add(C30777bt.f118049w, new JsonArray());
        jsonObject.add("mem", new JsonArray());
        jsonObject.add("stacks", m116905a(this.f109844d));
        return jsonObject;
    }

    /* renamed from: e */
    public long m116923e() {
        return 7000L;
    }

    /* renamed from: a */
    private JsonArray m116905a(NBSTraceUnit nBSTraceUnit) {
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(nBSTraceUnit.callType == SlowStartState.CallType.SYNC.getValue() ? 0L : m116915b(nBSTraceUnit.entryTimestamp))));
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(m116915b(nBSTraceUnit.entryTimestamp))));
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(m116915b(nBSTraceUnit.exitTimestamp))));
        jsonArray.add(new JsonPrimitive(SlowStartState.UEType.appstart.name()));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(nBSTraceUnit.segmentType)));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(nBSTraceUnit.callType)));
        jsonArray.add(m116912a(nBSTraceUnit.threadId, nBSTraceUnit.threadName));
        jsonArray.add(m116918c(m116917c(nBSTraceUnit.myUUID)));
        jsonArray.add(m116913a(m116909d(nBSTraceUnit), true));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(nBSTraceUnit.nodeType)));
        return jsonArray;
    }

    /* renamed from: e */
    private boolean m116911e(NBSUnit nBSUnit) {
        if (!m116930l() || nBSUnit.unitType == EnumC29308q.UNIT_TYPE_FOR_NETWORK || nBSUnit.entryTimestamp <= this.f109844d.exitTimestamp) {
            return false;
        }
        Logger.debug(f109841g, "nor network unit entry time is over root trace exit time, skip");
        return true;
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableObject, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add(C30777bt.f118049w, new JsonArray());
        jsonObject.add("mem", new JsonArray());
        jsonObject.add("stacks", m116907b(this.f109844d));
        return jsonObject;
    }

    /* renamed from: f */
    public long m116924f() {
        return this.f109845e;
    }

    /* renamed from: g */
    public int m116925g() {
        return this.f109848i;
    }

    /* renamed from: h */
    public int m116926h() {
        return this.f109849j;
    }

    /* renamed from: i */
    public int m116927i() {
        return this.f109850k;
    }

    /* renamed from: j */
    public long m116928j() {
        NBSTraceUnit nBSTraceUnit = this.f109844d;
        long j11 = nBSTraceUnit.exitTimestamp - nBSTraceUnit.entryTimestamp;
        if (j11 < 0) {
            f109840a.mo117460d("block time is < 0, please check");
        }
        if (j11 < 0) {
            return 0L;
        }
        return j11;
    }

    /* renamed from: k */
    public long m116929k() {
        long j11 = this.f109846f - this.f109845e;
        if (j11 < 0) {
            f109840a.mo117460d("operation time is < 0, please check");
        }
        if (j11 < 0) {
            return 0L;
        }
        return j11;
    }

    /* renamed from: l */
    public boolean m116930l() {
        return this.f109847h;
    }

    /* renamed from: m */
    public long m116931m() {
        return this.f109844d.exitTimestamp;
    }

    /* renamed from: n */
    public String m116932n() {
        return this.f109851l;
    }

    /* renamed from: o */
    public Map<UUID, NBSTransactionState> m116933o() {
        return this.f109853n;
    }

    public C29128r(NBSTraceUnit nBSTraceUnit) {
        this.f109844d = nBSTraceUnit;
        this.f109845e = nBSTraceUnit.entryTimestamp;
        this.f109842b.put(nBSTraceUnit.myUUID, nBSTraceUnit);
    }

    /* renamed from: e */
    private boolean m116910e(long j11) {
        return m116930l() && j11 > m116904a();
    }

    /* renamed from: d */
    private List<NBSUnit> m116909d(NBSUnit nBSUnit) {
        List<NBSUnit> listM116919c = m116919c(nBSUnit);
        m116914a(listM116919c);
        return listM116919c;
    }

    /* renamed from: d */
    public void m116922d(long j11) {
        if (this.f109846f > j11) {
            Logger.debug(f109841g, "exit time is small than operationEndTimeStamp");
        } else {
            this.f109846f = j11;
        }
    }

    /* renamed from: c */
    public NBSTransactionState m116917c(UUID uuid) {
        return this.f109853n.get(uuid);
    }

    /* renamed from: c */
    public JsonObject m116918c(NBSTransactionState nBSTransactionState) {
        JsonObject jsonObject = new JsonObject();
        if (nBSTransactionState == null) {
            return jsonObject;
        }
        f109840a.mo117454a("find network action:" + nBSTransactionState.getUrl());
        if (C29709t.m120037a(nBSTransactionState.getStatusCode(), nBSTransactionState.getUrl())) {
            nBSTransactionState.setStatusCode(200);
            nBSTransactionState.setErrorCode(0, "");
        }
        if (nBSTransactionState.getStatusCode() > 0 && nBSTransactionState.getStatusCode() < 600) {
            nBSTransactionState.setErrorCode(0, "");
        }
        JsonObject jsonObjectNetworkForTrace = nBSTransactionState.networkForTrace();
        mo116819a(nBSTransactionState);
        return jsonObjectNetworkForTrace;
    }

    /* renamed from: a */
    public JsonArray m116912a(long j11, String str) {
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(j11)));
        if (str == null) {
            str = "";
        }
        jsonArray.add(new JsonPrimitive(str));
        return jsonArray;
    }

    /* renamed from: b */
    public boolean m116916b(NBSTransactionState nBSTransactionState) {
        if (nBSTransactionState == null || nBSTransactionState.getStatusCode() != 504 || !nBSTransactionState.getErrorData().f109748a.startsWith("Unsatisfiable")) {
            return false;
        }
        f109840a.mo117454a("error  504 ,  message:" + nBSTransactionState.getErrorData().f109748a);
        return true;
    }

    /* renamed from: a */
    public void m116914a(List<NBSUnit> list) {
        int i11 = 0;
        while (i11 < list.size()) {
            int i12 = i11 + 1;
            for (int i13 = i12; i13 < list.size(); i13++) {
                if (list.get(i11).entryTimestamp > list.get(i13).entryTimestamp) {
                    NBSUnit nBSUnit = list.get(i11);
                    list.set(i11, list.get(i13));
                    list.set(i13, nBSUnit);
                }
            }
            i11 = i12;
        }
    }

    /* renamed from: b */
    public long m116915b(long j11) {
        return j11 == -1 ? j11 : j11 - this.f109845e;
    }

    @Override // com.networkbench.agent.impl.asyncaction.InterfaceC29115e
    /* renamed from: b */
    public void mo116835b(NBSUnit nBSUnit) {
        this.f109843c.remove(nBSUnit.myUUID);
        if (m116930l() && this.f109852m.mo116828a(nBSUnit)) {
            Logger.warning(f109841g, "addCompleteNetwork network should clip");
            return;
        }
        if (m116911e(nBSUnit)) {
            return;
        }
        if (m116910e(nBSUnit.entryTimestamp)) {
            Logger.warning(f109841g, "unit entry time is over max exit time, drop");
            return;
        }
        if (m116910e(nBSUnit.exitTimestamp)) {
            f109840a.mo117454a("unit exit time is over time, set unit exitTime to -1");
            nBSUnit.exitTimestamp = -1L;
            EnumC29308q enumC29308q = EnumC29308q.UNIT_TYPE_FOR_NETWORK;
        }
        this.f109842b.put(nBSUnit.myUUID, nBSUnit);
        long j11 = nBSUnit.exitTimestamp;
        if (j11 != -1) {
            this.f109846f = j11;
        }
    }

    /* renamed from: c */
    public void m116920c(long j11) {
        NBSTraceUnit nBSTraceUnit = this.f109844d;
        if (nBSTraceUnit.exitTimestamp > j11) {
            Logger.debug(f109841g, "exit time is small than rootTrace.exitTimestamp");
        } else {
            nBSTraceUnit.exitTimestamp = j11;
            m116922d(j11);
        }
    }

    /* renamed from: a */
    public JsonArray m116913a(List<NBSUnit> list, boolean z11) {
        JsonArray jsonArray = new JsonArray();
        for (int i11 = 0; i11 < list.size(); i11++) {
            try {
                if (list.get(i11) == null) {
                    continue;
                } else {
                    if (!(list.get(i11) instanceof NBSTraceUnit)) {
                        f109840a.mo117461e("child is not instance of NBSTraceUnit");
                        break;
                    }
                    JsonArray jsonArrayM116907b = m116907b((NBSTraceUnit) list.get(i11));
                    if (z11 && i11 == list.size() - 1) {
                        if (!jsonArrayM116907b.get(3).getAsString().equals("setPageLoadingEndTime")) {
                            jsonArray.add(jsonArrayM116907b);
                        }
                    } else {
                        jsonArray.add(jsonArrayM116907b);
                    }
                }
            } catch (Throwable th2) {
                C29245h.m117475c("childUnitJson has error : ", th2);
            }
        }
        return jsonArray;
    }

    @Override // com.networkbench.agent.impl.asyncaction.InterfaceC29115e
    /* renamed from: c */
    public boolean mo116837c() {
        return m116930l();
    }

    /* renamed from: b */
    private void m116908b(NBSUnit nBSUnit, NBSTransactionState nBSTransactionState) {
        nBSUnit.metricName = nBSTransactionState.getHttpLibType().name();
    }

    @Override // com.networkbench.agent.impl.asyncaction.InterfaceC29115e
    /* renamed from: b */
    public NBSTraceUnit mo116834b() {
        return this.f109844d;
    }

    @Override // com.networkbench.agent.impl.asyncaction.InterfaceC29115e
    /* renamed from: b */
    public boolean mo116836b(UUID uuid) {
        if (uuid == null) {
            return false;
        }
        return this.f109843c.contains(uuid) || this.f109842b.containsKey(uuid);
    }

    @Override // com.networkbench.agent.impl.asyncaction.InterfaceC29115e
    /* renamed from: a */
    public void mo116831a(NBSUnit nBSUnit) {
        this.f109843c.add(nBSUnit.myUUID);
    }

    /* renamed from: a */
    private long m116904a() {
        return this.f109844d.exitTimestamp + m116923e();
    }

    @Override // com.networkbench.agent.impl.asyncaction.InterfaceC29115e
    /* renamed from: a */
    public void mo116832a(NBSUnit nBSUnit, NBSTransactionState nBSTransactionState) {
        if (this.f109853n.containsKey(nBSUnit.myUUID)) {
            f109840a.mo117460d("attachedNetworks contains network, uuid is:" + nBSUnit.myUUID);
            return;
        }
        if (m116930l() && this.f109852m.mo116829a(nBSUnit, this.f109844d)) {
            Logger.warning(f109841g, "addCompleteNetwork network should clip");
            return;
        }
        if (m116910e(nBSUnit.entryTimestamp)) {
            Logger.warning(f109841g, "unit entry time is over max exit time, not process complete network");
            return;
        }
        if (m116916b(nBSTransactionState)) {
            Logger.warning(f109841g, "transactionState code is 504 , responseBody is Unsatisfiable . ");
            return;
        }
        m116908b(nBSUnit, nBSTransactionState);
        this.f109853n.put(nBSUnit.myUUID, nBSTransactionState);
        nBSTransactionState.setAttachedTrace(this, nBSUnit.myUUID);
        m116906a(nBSTransactionState.getStatusCode());
        mo116835b(nBSUnit);
    }

    @Override // com.networkbench.agent.impl.asyncaction.InterfaceC29115e
    /* renamed from: a */
    public void mo116833a(UUID uuid) {
        if (uuid == null) {
            Logger.debug(f109841g, "refleshOperationTime uuid is null, skip");
            return;
        }
        Logger.debug(f109841g, "refleshOperationTime uuid is:" + uuid);
        NBSUnit nBSUnit = this.f109842b.get(uuid);
        if (nBSUnit == null) {
            Logger.error(f109841g, "attachUnit is null, please check");
        } else {
            nBSUnit.complete();
            mo116835b(nBSUnit);
        }
    }

    /* renamed from: a */
    private void m116906a(int i11) {
        this.f109848i++;
        if (i11 >= 400 || i11 == -1) {
            if (i11 <= 600 && i11 != -1) {
                this.f109849j++;
            } else {
                this.f109850k++;
            }
        }
    }

    @Override // com.networkbench.agent.impl.asyncaction.InterfaceC29115e
    /* renamed from: a */
    public void mo116830a(long j11) {
        this.f109847h = true;
        m116920c(j11);
    }
}
