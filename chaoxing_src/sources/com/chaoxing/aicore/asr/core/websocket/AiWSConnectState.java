package com.chaoxing.aicore.asr.core.websocket;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiWSConnectState {

    /* renamed from: a */
    public final Status f16870a;

    /* renamed from: b */
    public final int f16871b;

    /* renamed from: c */
    public final String f16872c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Status {
        disconnect,
        connecting,
        opened,
        closed
    }

    /* renamed from: a */
    public static AiWSConnectState m18948a() {
        return new AiWSConnectState(Status.closed, 0, null);
    }

    /* renamed from: b */
    public static AiWSConnectState m18949b() {
        return new AiWSConnectState(Status.connecting, 0, null);
    }

    /* renamed from: c */
    public static AiWSConnectState m18950c() {
        return new AiWSConnectState(Status.disconnect, 0, null);
    }

    /* renamed from: d */
    public static AiWSConnectState m18951d(int code, String msg) {
        return new AiWSConnectState(Status.disconnect, code, msg);
    }

    /* renamed from: e */
    public static AiWSConnectState m18952e() {
        return new AiWSConnectState(Status.opened, 0, null);
    }

    /* renamed from: f */
    public int m18953f() {
        return this.f16871b;
    }

    /* renamed from: g */
    public String m18954g() {
        return this.f16872c;
    }

    /* renamed from: h */
    public boolean m18955h() {
        return this.f16870a == Status.closed;
    }

    /* renamed from: i */
    public boolean m18956i() {
        return this.f16870a == Status.connecting;
    }

    /* renamed from: j */
    public boolean m18957j() {
        return this.f16870a == Status.disconnect;
    }

    /* renamed from: k */
    public boolean m18958k() {
        return this.f16870a == Status.opened;
    }

    public String toString() {
        return "AiWSConnectState{status=" + this.f16870a + ", errCode=" + this.f16871b + ", errMsg='" + this.f16872c + "'}";
    }

    public AiWSConnectState(Status status, int errCode, String errMsg) {
        this.f16870a = status;
        this.f16871b = errCode;
        this.f16872c = errMsg;
    }
}
