package com.networkbench.agent.impl.harvest;

import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.com.google.gson.JsonArray;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ActionDatas extends HarvestableArray {
    private static final InterfaceC29242e log = C29243f.m117462a();
    public AtomicBoolean isSendState = new AtomicBoolean(false);
    private final Collection<ActionData> actionDatas = new CopyOnWriteArrayList();
    private final Collection<ActionData> reserveActionDatas = new CopyOnWriteArrayList();

    public synchronized void add(ActionData actionData) {
        if (this.isSendState.get()) {
            this.reserveActionDatas.add(actionData);
        } else {
            this.actionDatas.add(actionData);
        }
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public synchronized JsonArray asJsonArray() {
        JsonArray jsonArray;
        jsonArray = new JsonArray();
        Iterator<ActionData> it = this.actionDatas.iterator();
        while (it.hasNext()) {
            jsonArray.add(it.next().asJson());
        }
        return jsonArray;
    }

    public synchronized void clear() {
        this.actionDatas.clear();
    }

    public synchronized void recoverData() {
        try {
            Iterator<ActionData> it = this.reserveActionDatas.iterator();
            while (it.hasNext()) {
                this.actionDatas.add(it.next());
            }
            this.reserveActionDatas.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void remove(ActionData actionData) {
        this.actionDatas.remove(actionData);
    }

    public int count() {
        return this.actionDatas.size();
    }

    public Collection<ActionData> getActionDatas() {
        return this.actionDatas;
    }

    public String toString() {
        return "ActionDatas{actionDatas=" + this.actionDatas + '}';
    }
}
