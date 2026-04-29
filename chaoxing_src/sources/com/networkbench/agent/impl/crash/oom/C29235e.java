package com.networkbench.agent.impl.crash.oom;

import android.os.Build;
import android.os.Debug;
import android.os.Process;
import com.networkbench.agent.impl.harvest.type.HarvestableObject;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.Logger;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.crash.oom.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29235e extends HarvestableObject {

    /* renamed from: a */
    private static final String f110286a = "NBSAgent.OOMMemoryInfo";

    /* renamed from: b */
    private int f110287b = 0;

    /* renamed from: c */
    private long f110288c = 0;

    /* renamed from: d */
    private String f110289d = "";

    /* renamed from: e */
    private long f110290e = 0;

    /* renamed from: f */
    private float f110291f = 0.0f;

    /* renamed from: g */
    private int f110292g = 0;

    /* renamed from: h */
    private int f110293h = 0;

    /* renamed from: i */
    private boolean f110294i;

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableObject, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("pb", new JsonPrimitive((Number) Integer.valueOf(this.f110294i ? this.f110287b : 0)));
        jsonObject.add("pf", new JsonPrimitive((Number) Integer.valueOf(this.f110294i ? 0 : this.f110287b)));
        jsonObject.add("hb", new JsonPrimitive((Number) Long.valueOf(this.f110294i ? this.f110288c : 0L)));
        jsonObject.add("hf", new JsonPrimitive((Number) Long.valueOf(this.f110294i ? 0L : this.f110288c)));
        jsonObject.add("gb", new JsonPrimitive(this.f110294i ? this.f110289d : obj));
        jsonObject.add("gf", new JsonPrimitive(this.f110294i ? 0 : this.f110289d));
        jsonObject.add("vmb", new JsonPrimitive((Number) Long.valueOf(this.f110294i ? this.f110290e : 0L)));
        jsonObject.add("vmf", new JsonPrimitive((Number) Long.valueOf(this.f110294i ? 0L : this.f110290e)));
        jsonObject.add("hbur", new JsonPrimitive((Number) Float.valueOf(this.f110294i ? this.f110291f : 0.0f)));
        jsonObject.add("hfur", new JsonPrimitive((Number) Float.valueOf(this.f110294i ? 0.0f : this.f110291f)));
        jsonObject.add("dpb", new JsonPrimitive((Number) Integer.valueOf(this.f110294i ? this.f110292g : 0)));
        jsonObject.add("dpf", new JsonPrimitive((Number) Integer.valueOf(this.f110294i ? 0 : this.f110292g)));
        jsonObject.add("npb", new JsonPrimitive((Number) Integer.valueOf(this.f110294i ? this.f110293h : 0)));
        jsonObject.add("npf", new JsonPrimitive((Number) Integer.valueOf(this.f110294i ? 0 : this.f110293h)));
        return jsonObject;
    }

    /* renamed from: a */
    private void m117421a() {
        try {
            Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
            Debug.getMemoryInfo(memoryInfo);
            this.f110287b = memoryInfo.getTotalPss();
            this.f110288c = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
            if (Build.VERSION.SDK_INT >= 23) {
                this.f110289d = memoryInfo.getMemoryStat("summary.graphics");
            }
            this.f110290e = m117422b();
            Logger.debug(f110286a, "javaHeap:" + this.f110288c + ", maxMemory:" + Runtime.getRuntime().maxMemory() + ", totalPss:" + this.f110287b);
            this.f110291f = ((float) this.f110288c) / ((float) Runtime.getRuntime().maxMemory());
            this.f110292g = memoryInfo.dalvikPss;
            this.f110293h = memoryInfo.nativePss;
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    private long m117422b() throws Throwable {
        String strM119618b = C29682ag.m119618b(Process.myPid() + "", "vmsize");
        Logger.debug(f110286a, "vmSizeStr:" + strM119618b);
        String[] strArrSplit = strM119618b.split(" ");
        if (strArrSplit == null) {
            return 0L;
        }
        try {
            if (strArrSplit.length == 3) {
                return Long.parseLong(strArrSplit[1]);
            }
            return 0L;
        } catch (NumberFormatException e11) {
            Logger.error(f110286a, "long parse error", e11);
            return 0L;
        }
    }

    public C29235e(boolean z11) {
        this.f110294i = z11;
        m117421a();
    }
}
