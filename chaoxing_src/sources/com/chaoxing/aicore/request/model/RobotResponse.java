package com.chaoxing.aicore.request.model;

import com.chaoxing.aicore.data.AiData;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RobotResponse {

    /* renamed from: a */
    public ResponseType f17369a;

    /* renamed from: b */
    public AiData f17370b;

    /* renamed from: c */
    public String f17371c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ResponseType {
        START,
        SUCCESS,
        FAILED
    }

    /* renamed from: a */
    public AiData m20095a() {
        return this.f17370b;
    }

    /* renamed from: b */
    public String m20096b() {
        return this.f17371c;
    }

    /* renamed from: c */
    public ResponseType m20097c() {
        return this.f17369a;
    }

    /* renamed from: d */
    public boolean m20098d() {
        return this.f17369a == ResponseType.FAILED;
    }

    /* renamed from: e */
    public boolean m20099e() {
        return this.f17369a == ResponseType.START;
    }

    /* renamed from: f */
    public boolean m20100f() {
        return this.f17369a == ResponseType.SUCCESS;
    }

    /* renamed from: g */
    public void m20101g(AiData data) {
        this.f17370b = data;
    }

    /* renamed from: h */
    public void m20102h(String errorMsg) {
        this.f17371c = errorMsg;
    }

    /* renamed from: i */
    public void m20103i(ResponseType responseType) {
        this.f17369a = responseType;
    }
}
