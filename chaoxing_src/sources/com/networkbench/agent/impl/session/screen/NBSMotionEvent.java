package com.networkbench.agent.impl.session.screen;

import android.view.MotionEvent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSMotionEvent {
    long time;

    /* renamed from: x */
    float f111889x;

    /* renamed from: y */
    float f111890y;

    public NBSMotionEvent conversionMotionEvent(MotionEvent motionEvent, long j11) {
        this.time = j11;
        this.f111889x = motionEvent.getX();
        this.f111890y = motionEvent.getY();
        return this;
    }

    public String toString() {
        return "NBSMotionEvent{x=" + this.f111889x + ", y=" + this.f111890y + ", time=" + this.time + '}';
    }
}
