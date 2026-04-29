package com.chaoxing.aicore.persistent.message.model;

import p978u5.AbstractC40442a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerWaitMessage extends AbstractC40442a {

    /* renamed from: I */
    public WaitMode f17079I = WaitMode.common;

    /* renamed from: J */
    public int f17080J;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum WaitMode {
        common,
        search
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: E */
    public boolean mo19404E() {
        return false;
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: M */
    public boolean mo19405M() {
        return false;
    }

    @Override // p978u5.AbstractC40454m
    /* renamed from: u0 */
    public String mo19406u0() {
        return null;
    }

    /* renamed from: w0 */
    public WaitMode m19407w0() {
        return this.f17079I;
    }

    /* renamed from: x0 */
    public int m19408x0() {
        return this.f17080J;
    }

    /* renamed from: y0 */
    public void m19409y0(WaitMode waitMode) {
        this.f17079I = waitMode;
    }

    /* renamed from: z0 */
    public void m19410z0(int waitStep) {
        this.f17080J = waitStep;
    }

    public AiAnswerWaitMessage() {
        this.f147684b = MessageType.ANSWER_WAIT;
    }
}
