package com.networkbench.agent.impl.data;

import android.text.TextUtils;
import com.networkbench.com.google.gson.JsonArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AnomalousData {

    /* renamed from: a */
    private JsonArray f110351a;

    /* renamed from: b */
    private JsonArray f110352b;

    /* renamed from: c */
    private String f110353c;

    /* renamed from: d */
    private String f110354d;

    /* renamed from: e */
    private String f110355e;

    /* renamed from: f */
    private long f110356f;

    /* renamed from: g */
    private String f110357g;

    /* renamed from: h */
    private JsonArray f110358h = new JsonArray();
    public String type;

    public void setType(int i11) {
        if (i11 == 1) {
            this.type = "Crash";
        }
        if (i11 == 2) {
            this.type = "ANR";
        }
    }

    public JsonArray getAllStacktrace() {
        return this.type.contains("ANR") ? this.f110351a : this.f110352b;
    }

    public String getBuildId() {
        return this.f110357g;
    }

    public JsonArray getImageUuid() {
        return this.f110358h;
    }

    public JsonArray getStacktrace() {
        return this.f110351a;
    }

    public long getThreadId() {
        return this.f110356f;
    }

    public String getThreadName() {
        return this.f110355e;
    }

    public String getThrowable() {
        if (TextUtils.isEmpty(this.f110353c)) {
            return "";
        }
        return "_" + this.f110353c;
    }

    public String getUUID() {
        return this.f110354d;
    }

    public void setAllStacktrace(JsonArray jsonArray) {
        this.f110352b = jsonArray;
    }

    public void setBuildId(String str) {
        this.f110357g = str;
    }

    public void setImageUuid(JsonArray jsonArray) {
        if (jsonArray == null) {
            return;
        }
        this.f110358h = jsonArray;
    }

    public void setStacktrace(JsonArray jsonArray) {
        this.f110351a = jsonArray;
    }

    public void setThreadId(long j11) {
        this.f110356f = j11;
    }

    public void setThreadName(String str) {
        this.f110355e = str;
    }

    public void setThrowable(String str) {
        this.f110353c = str;
    }

    public void setUUID(String str) {
        this.f110354d = str;
    }
}
