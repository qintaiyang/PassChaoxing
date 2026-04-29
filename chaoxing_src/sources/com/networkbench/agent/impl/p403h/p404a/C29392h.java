package com.networkbench.agent.impl.p403h.p404a;

import android.view.MotionEvent;
import com.networkbench.agent.impl.session.screen.NBSMotionEvent;
import java.util.LinkedList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.h.a.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29392h extends C29388d {

    /* renamed from: e */
    private static final String f111043e = "NBSAgent.NBSGestureDetector";

    /* renamed from: f */
    private LinkedList<NBSMotionEvent> f111044f;

    /* renamed from: g */
    private long f111045g;

    /* renamed from: a */
    public void m118319a(MotionEvent motionEvent) {
        if (this.f111022b || motionEvent == null) {
            return;
        }
        this.f111044f.add(new NBSMotionEvent().conversionMotionEvent(motionEvent, System.currentTimeMillis()));
    }

    /* renamed from: e */
    public LinkedList<NBSMotionEvent> m118320e() {
        return this.f111044f;
    }

    /* renamed from: f */
    public long m118321f() {
        return this.f111045g;
    }

    public C29392h(EnumC29385a enumC29385a, MotionEvent motionEvent, String str, long j11) {
        super(enumC29385a, motionEvent, str);
        LinkedList<NBSMotionEvent> linkedList = new LinkedList<>();
        this.f111044f = linkedList;
        linkedList.add(new NBSMotionEvent().conversionMotionEvent(motionEvent, m118297a()));
        this.f111045g = j11;
    }
}
