package com.networkbench.agent.impl.data;

import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.com.google.gson.JsonArray;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29286g extends HarvestableArray {

    /* renamed from: b */
    private static final InterfaceC29242e f110590b = C29243f.m117462a();

    /* renamed from: a */
    public AtomicBoolean f110591a = new AtomicBoolean(false);

    /* renamed from: c */
    private final List<C29285f> f110592c = Collections.synchronizedList(new ArrayList());

    /* renamed from: d */
    private final List<C29285f> f110593d = Collections.synchronizedList(new ArrayList());

    /* renamed from: a */
    public void m117826a(C29285f c29285f) {
        if (this.f110591a.get()) {
            this.f110593d.add(c29285f);
        } else {
            this.f110592c.add(c29285f);
        }
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public synchronized JsonArray asJsonArray() {
        JsonArray jsonArray;
        jsonArray = new JsonArray();
        Iterator<C29285f> it = this.f110592c.iterator();
        while (it.hasNext()) {
            jsonArray.add(it.next().asJson());
        }
        return jsonArray;
    }

    /* renamed from: b */
    public synchronized void m117828b(C29285f c29285f) {
        this.f110592c.remove(c29285f);
    }

    /* renamed from: d */
    public synchronized void m117830d() {
        try {
            Iterator<C29285f> it = this.f110593d.iterator();
            while (it.hasNext()) {
                m117826a(it.next());
            }
            this.f110593d.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: c */
    public int m117829c() {
        return this.f110592c.size();
    }

    public String toString() {
        return "ErrorDatas{errorDatas=" + this.f110592c + C37850f.f139769d;
    }

    /* renamed from: b */
    public Collection<C29285f> m117827b() {
        return this.f110592c;
    }

    /* renamed from: a */
    public synchronized void m117825a(int i11) {
        this.f110592c.remove(i11);
    }

    /* renamed from: a */
    public synchronized void m117824a() {
        this.f110592c.clear();
    }
}
