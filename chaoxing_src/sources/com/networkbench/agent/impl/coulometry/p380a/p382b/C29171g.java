package com.networkbench.agent.impl.coulometry.p380a.p382b;

import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.agent.impl.session.screen.NBSBitmapBeansControl;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.JsonArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.coulometry.a.b.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29171g extends HarvestableArray {

    /* renamed from: a */
    private List<C29172h> f110057a = Collections.synchronizedList(new ArrayList());

    /* renamed from: a */
    public void m117136a() {
        int i11 = C29705p.f112228q;
        this.f110057a.add(new C29172h("app_process", (i11 + 1) + ""));
        this.f110057a.add(new C29172h("session_id", NBSBitmapBeansControl.getInstance().getSessionIdRefresh()));
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonArray asJsonArray() {
        JsonArray jsonArray = new JsonArray();
        Iterator<C29172h> it = this.f110057a.iterator();
        while (it.hasNext()) {
            jsonArray.add(it.next().asJsonObject());
        }
        return jsonArray;
    }

    /* renamed from: b */
    public void m117138b() {
        this.f110057a.clear();
    }

    /* renamed from: a */
    public synchronized void m117137a(C29172h c29172h) {
        if (c29172h == null) {
            return;
        }
        this.f110057a.add(c29172h);
    }
}
