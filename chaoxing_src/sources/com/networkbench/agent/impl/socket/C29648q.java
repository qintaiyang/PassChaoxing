package com.networkbench.agent.impl.socket;

import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.HarvestLifecycleAware;
import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.com.google.gson.JsonArray;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.socket.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29648q extends HarvestableArray implements HarvestLifecycleAware {

    /* renamed from: a */
    private final Collection<AbstractC29647p> f112015a = new CopyOnWriteArrayList();

    /* renamed from: b */
    private final Object f112016b = new Object();

    /* renamed from: a */
    public void m119212a(AbstractC29647p abstractC29647p) {
        synchronized (this.f112016b) {
            this.f112015a.add(abstractC29647p);
        }
    }

    /* renamed from: b */
    public void m119214b(AbstractC29647p abstractC29647p) {
        this.f112015a.remove(abstractC29647p);
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonArray asJsonArray() {
        JsonArray jsonArray = new JsonArray();
        Iterator<AbstractC29647p> it = this.f112015a.iterator();
        while (it.hasNext()) {
            jsonArray.add(it.next().asJson());
        }
        return jsonArray;
    }

    /* renamed from: b */
    public Collection<AbstractC29647p> m119213b() {
        return this.f112015a;
    }

    /* renamed from: c */
    public int m119215c() {
        return this.f112015a.size();
    }

    /* renamed from: d */
    public void m119216d() {
        Iterator<AbstractC29647p> it = this.f112015a.iterator();
        while (it.hasNext()) {
            it.next().mo117866c(true);
        }
        m119211a();
    }

    public String toString() {
        return "SocketDatasInfo{SocketDatas=" + this.f112015a + C37850f.f139769d;
    }

    public C29648q() {
        Harvest.addHarvestListener(this);
    }

    @Override // com.networkbench.agent.impl.harvest.HarvestLifecycleAware
    public void onHarvestError() {
        m119211a();
    }

    @Override // com.networkbench.agent.impl.harvest.HarvestLifecycleAware
    public void onHarvestSendFailed() {
        m119211a();
    }

    /* renamed from: a */
    public void m119211a() {
        this.f112015a.clear();
    }

    @Override // com.networkbench.agent.impl.harvest.HarvestLifecycleAware
    public void onHarvest() {
    }

    @Override // com.networkbench.agent.impl.harvest.HarvestLifecycleAware
    public void onHarvestBefore() {
    }

    @Override // com.networkbench.agent.impl.harvest.HarvestLifecycleAware
    public void onHarvestComplete() {
    }

    @Override // com.networkbench.agent.impl.harvest.HarvestLifecycleAware
    public void onHarvestConnected() {
    }

    @Override // com.networkbench.agent.impl.harvest.HarvestLifecycleAware
    public void onHarvestDeviceIdError() {
    }

    @Override // com.networkbench.agent.impl.harvest.HarvestLifecycleAware
    public void onHarvestDisabled() {
    }

    @Override // com.networkbench.agent.impl.harvest.HarvestLifecycleAware
    public void onHarvestDisconnected() {
    }

    @Override // com.networkbench.agent.impl.harvest.HarvestLifecycleAware
    public void onHarvestFilter() {
    }

    @Override // com.networkbench.agent.impl.harvest.HarvestLifecycleAware
    public void onHarvestFinalize() {
    }

    @Override // com.networkbench.agent.impl.harvest.HarvestLifecycleAware
    public void onHarvestStart() {
    }

    @Override // com.networkbench.agent.impl.harvest.HarvestLifecycleAware
    public void onHarvestStop() {
    }
}
