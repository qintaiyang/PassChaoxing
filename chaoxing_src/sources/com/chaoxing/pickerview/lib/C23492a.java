package com.chaoxing.pickerview.lib;

import java.util.TimerTask;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.pickerview.lib.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C23492a extends TimerTask {

    /* renamed from: a */
    float f87175a = 2.1474836E9f;
    final WheelView loopView;
    final float velocityY;

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        if (this.f87175a == 2.1474836E9f) {
            if (Math.abs(this.velocityY) <= 2000.0f) {
                this.f87175a = this.velocityY;
            } else if (this.velocityY > 0.0f) {
                this.f87175a = 2000.0f;
            } else {
                this.f87175a = -2000.0f;
            }
        }
        if (Math.abs(this.f87175a) >= 0.0f && Math.abs(this.f87175a) <= 20.0f) {
            this.loopView.m94409a();
            this.loopView.f87151c.sendEmptyMessage(2000);
            return;
        }
        int i11 = (int) ((this.f87175a * 10.0f) / 1000.0f);
        WheelView wheelView = this.loopView;
        float f11 = i11;
        wheelView.f87129B -= f11;
        if (!wheelView.f87172x) {
            float f12 = wheelView.f87166r;
            float f13 = (-wheelView.f87130C) * f12;
            int itemsCount = wheelView.getItemsCount() - 1;
            WheelView wheelView2 = this.loopView;
            float f14 = (itemsCount - wheelView2.f87130C) * f12;
            float f15 = wheelView2.f87129B;
            double d11 = f12 * 0.25d;
            if (f15 - d11 < f13) {
                f13 = f15 + f11;
            } else if (f15 + d11 > f14) {
                f14 = f15 + f11;
            }
            if (f15 <= f13) {
                this.f87175a = 40.0f;
                wheelView2.f87129B = (int) f13;
            } else if (f15 >= f14) {
                wheelView2.f87129B = (int) f14;
                this.f87175a = -40.0f;
            }
        }
        float f16 = this.f87175a;
        if (f16 < 0.0f) {
            this.f87175a = f16 + 20.0f;
        } else {
            this.f87175a = f16 - 20.0f;
        }
        this.loopView.f87151c.sendEmptyMessage(1000);
    }

    public C23492a(WheelView loopview, float velocityY) {
        this.loopView = loopview;
        this.velocityY = velocityY;
    }
}
