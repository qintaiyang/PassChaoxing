package com.networkbench.agent.impl.p403h.p404a;

import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.h.a.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29391g implements InterfaceC29387c {

    /* renamed from: a */
    private GestureDetector f111042a;

    @Override // com.networkbench.agent.impl.p403h.p404a.InterfaceC29387c
    /* renamed from: a */
    public void mo118294a(KeyEvent keyEvent) {
    }

    @Override // com.networkbench.agent.impl.p403h.p404a.InterfaceC29387c
    /* renamed from: a */
    public void mo118295a(MotionEvent motionEvent) {
        this.f111042a.onTouchEvent(motionEvent);
    }

    public C29391g(GestureDetector gestureDetector) {
        this.f111042a = gestureDetector;
    }
}
