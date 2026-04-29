package com.networkbench.agent.impl.data;

import com.networkbench.com.google.gson.JsonArray;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29268c extends HashMap<String, Object> {
    /* renamed from: a */
    public void m117705a(JsonArray jsonArray) {
        put("allStackTrace", jsonArray);
    }

    /* renamed from: b */
    public void m117707b(JsonArray jsonArray) {
        put("stackTrace", jsonArray);
    }

    /* renamed from: c */
    public void m117710c(String str) {
        put("buildId", str);
    }

    /* renamed from: a */
    public void m117706a(String str) {
        put("uuid", str);
    }

    /* renamed from: b */
    public void m117708b(String str) {
        put("threadName", str);
    }

    /* renamed from: c */
    public void m117709c(JsonArray jsonArray) {
        put("imageUuid", jsonArray);
    }

    public C29268c(AnomalousData anomalousData) {
        m117707b(anomalousData.getStacktrace());
        m117706a(anomalousData.getUUID());
        m117708b(anomalousData.getThreadName());
        m117704a(anomalousData.getThreadId());
        m117709c(anomalousData.getImageUuid());
        m117710c(anomalousData.getBuildId());
        m117705a(anomalousData.getAllStacktrace());
    }

    /* renamed from: a */
    public void m117704a(long j11) {
        put("threadId", Long.valueOf(j11));
    }
}
