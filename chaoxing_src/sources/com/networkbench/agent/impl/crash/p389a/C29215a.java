package com.networkbench.agent.impl.crash.p389a;

import com.baidu.speech.asr.SpeechConstant;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.NBSAppAgent;
import com.networkbench.agent.impl.harvest.type.HarvestableObject;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.session.SpanFormat;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.crash.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29215a extends HarvestableObject implements SpanFormat {

    /* renamed from: b */
    static int f110158b = 100;

    /* renamed from: f */
    private static final int f110159f = 60;

    /* renamed from: g */
    private static Object f110160g = new Object();

    /* renamed from: a */
    public int f110161a;

    /* renamed from: c */
    public AtomicBoolean f110162c;

    /* renamed from: d */
    Queue<C29218d> f110163d;

    /* renamed from: e */
    Queue<C29218d> f110164e;

    /* renamed from: g */
    private synchronized JsonArray m117251g() {
        JsonArray jsonArray;
        jsonArray = new JsonArray();
        Iterator<C29218d> it = this.f110163d.iterator();
        while (it.hasNext()) {
            jsonArray.add(it.next().asJson());
        }
        return jsonArray;
    }

    /* renamed from: a */
    public Queue<C29218d> m117252a() {
        return this.f110163d;
    }

    /* renamed from: d */
    public synchronized void m117257d() {
        C29217c.m117264a(this.f110163d);
        this.f110163d.clear();
    }

    /* renamed from: f */
    public synchronized void m117259f() {
        while (this.f110164e.size() > 0) {
            this.f110163d.add(this.f110164e.poll());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.crash.a.a$a */
    public static class a {

        /* renamed from: a */
        static final C29215a f110165a = new C29215a();

        private a() {
        }
    }

    private C29215a() {
        this.f110162c = new AtomicBoolean(false);
        this.f110163d = new ConcurrentLinkedQueue();
        this.f110164e = new ConcurrentLinkedQueue();
        this.f110161a = 60;
    }

    /* renamed from: c */
    public static C29215a m117250c() {
        return a.f110165a;
    }

    /* renamed from: a */
    public void m117253a(int i11) {
        this.f110161a = i11;
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableObject, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("type", new JsonPrimitive("customError"));
        jsonObject.add("interval", new JsonPrimitive((Number) Integer.valueOf(this.f110161a)));
        jsonObject.add("timestamp", new JsonPrimitive((Number) Long.valueOf(C29705p.m119822v().m119926g(System.currentTimeMillis()))));
        jsonObject.add(SpeechConstant.DEV, NBSAgent.getDeviceData().asJson());
        jsonObject.add("errs", m117251g());
        return jsonObject;
    }

    /* renamed from: b */
    public Queue<C29218d> m117256b() {
        return this.f110164e;
    }

    /* renamed from: e */
    public int m117258e() {
        return this.f110163d.size();
    }

    /* renamed from: a */
    public synchronized void m117254a(C29218d c29218d) {
        if (c29218d == null) {
            C29245h.m117487n("addErrorInfo : " + ((Object) null));
            return;
        }
        if (this.f110162c.get()) {
            this.f110164e.add(c29218d);
        } else {
            this.f110163d.add(c29218d);
        }
        C29217c.m117262a(c29218d.m117280d(), c29218d.toJsonString());
        try {
            if (C29705p.m119822v().m119870aG()) {
                NBSAppAgent.debugLog(c29218d.toJsonString(), "TingyunSDK_customError");
            }
        } catch (Throwable th2) {
            C29245h.m117490q("addErrorInfo debuglog has error :" + th2.getMessage());
        }
    }

    @Override // com.networkbench.agent.impl.session.SpanFormat
    public boolean checkData() {
        if (m117258e() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.networkbench.agent.impl.session.SpanFormat
    public String formatInfo() {
        if (checkData()) {
            return "";
        }
        return "customError" + asJsonObject().toString() + "\n";
    }

    @Override // com.networkbench.agent.impl.session.SpanFormat
    public void reset() {
        m117257d();
    }

    /* renamed from: a */
    public void m117255a(Queue<C29218d> queue) {
        Iterator<C29218d> it = queue.iterator();
        while (it.hasNext()) {
            m117254a(it.next());
        }
    }
}
