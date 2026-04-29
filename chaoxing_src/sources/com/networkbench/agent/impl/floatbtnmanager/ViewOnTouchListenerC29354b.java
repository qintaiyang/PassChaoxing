package com.networkbench.agent.impl.floatbtnmanager;

import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.floatbtnmanager.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ViewOnTouchListenerC29354b implements View.OnTouchListener {

    /* renamed from: a */
    private boolean f110891a = false;

    /* renamed from: b */
    private long f110892b;

    /* renamed from: c */
    private float f110893c;

    /* renamed from: d */
    private float f110894d;

    /* renamed from: e */
    private FloatingViewItem f110895e;

    /* renamed from: f */
    private int f110896f;

    /* renamed from: g */
    private int f110897g;

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent == null || !this.f110895e.mo118092k()) {
            return false;
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f110891a = true;
            this.f110893c = rawX - this.f110896f;
            this.f110894d = rawY - this.f110897g;
            this.f110892b = System.currentTimeMillis();
        } else if (action == 1) {
            this.f110891a = false;
            this.f110895e.mo118082c();
        } else if (action == 2 && this.f110891a) {
            int i11 = (int) (rawX - this.f110893c);
            this.f110896f = i11;
            int i12 = (int) (rawY - this.f110894d);
            this.f110897g = i12;
            this.f110895e.mo118075a(motionEvent, i11, i12);
        }
        return false;
    }

    public ViewOnTouchListenerC29354b(FloatingViewItem floatingViewItem) {
        this.f110895e = floatingViewItem;
        this.f110896f = floatingViewItem.getPosBeginX();
        this.f110897g = floatingViewItem.getPosBeginY();
    }
}
