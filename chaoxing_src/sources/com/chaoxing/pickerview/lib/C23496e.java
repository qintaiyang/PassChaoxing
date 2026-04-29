package com.chaoxing.pickerview.lib;

import java.util.TimerTask;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.pickerview.lib.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C23496e extends TimerTask {
    final WheelView loopView;
    int offset;
    int realTotalOffset = Integer.MAX_VALUE;
    int realOffset = 0;

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        if (this.realTotalOffset == Integer.MAX_VALUE) {
            this.realTotalOffset = this.offset;
        }
        int i11 = this.realTotalOffset;
        int i12 = (int) (i11 * 0.1f);
        this.realOffset = i12;
        if (i12 == 0) {
            if (i11 < 0) {
                this.realOffset = -1;
            } else {
                this.realOffset = 1;
            }
        }
        if (Math.abs(i11) <= 1) {
            this.loopView.m94409a();
            this.loopView.f87151c.sendEmptyMessage(3000);
            return;
        }
        WheelView wheelView = this.loopView;
        wheelView.f87129B += this.realOffset;
        if (!wheelView.f87172x) {
            float f11 = wheelView.f87166r;
            float f12 = (-wheelView.f87130C) * f11;
            int itemsCount = wheelView.getItemsCount() - 1;
            WheelView wheelView2 = this.loopView;
            float f13 = (itemsCount - wheelView2.f87130C) * f11;
            float f14 = wheelView2.f87129B;
            if (f14 <= f12 || f14 >= f13) {
                wheelView2.f87129B = f14 - this.realOffset;
                wheelView2.m94409a();
                this.loopView.f87151c.sendEmptyMessage(3000);
                return;
            }
        }
        this.loopView.f87151c.sendEmptyMessage(1000);
        this.realTotalOffset -= this.realOffset;
    }

    public C23496e(WheelView loopview, int offset) {
        this.loopView = loopview;
        this.offset = offset;
    }
}
