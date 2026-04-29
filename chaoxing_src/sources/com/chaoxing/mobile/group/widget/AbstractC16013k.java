package com.chaoxing.mobile.group.widget;

import android.annotation.TargetApi;
import android.content.Context;
import android.widget.OverScroller;
import android.widget.Scroller;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.widget.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public abstract class AbstractC16013k {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @TargetApi(9)
    /* renamed from: com.chaoxing.mobile.group.widget.k$a */
    public static class a extends AbstractC16013k {

        /* renamed from: a */
        public OverScroller f57199a;

        @Override // com.chaoxing.mobile.group.widget.AbstractC16013k
        /* renamed from: a */
        public boolean mo61997a() {
            return this.f57199a.computeScrollOffset();
        }

        @Override // com.chaoxing.mobile.group.widget.AbstractC16013k
        /* renamed from: b */
        public void mo61998b(int startX, int startY, int velocityX, int velocityY, int minX, int maxX, int minY, int maxY, int overX, int overY) {
            this.f57199a.fling(startX, startY, velocityX, velocityY, minX, maxX, minY, maxY, overX, overY);
        }

        @Override // com.chaoxing.mobile.group.widget.AbstractC16013k
        /* renamed from: c */
        public void mo61999c(boolean finished) {
            this.f57199a.forceFinished(finished);
        }

        @Override // com.chaoxing.mobile.group.widget.AbstractC16013k
        /* renamed from: d */
        public int mo62000d() {
            return this.f57199a.getCurrX();
        }

        @Override // com.chaoxing.mobile.group.widget.AbstractC16013k
        /* renamed from: e */
        public int mo62001e() {
            return this.f57199a.getCurrY();
        }

        public a(Context context) {
            this.f57199a = new OverScroller(context);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.k$b */
    public static class b extends AbstractC16013k {

        /* renamed from: a */
        public Scroller f57200a;

        @Override // com.chaoxing.mobile.group.widget.AbstractC16013k
        /* renamed from: b */
        public void mo61998b(int startX, int startY, int velocityX, int velocityY, int minX, int maxX, int minY, int maxY, int overX, int overY) {
            this.f57200a.fling(startX, startY, velocityX, velocityY, minX, maxX, minY, maxY);
        }

        @Override // com.chaoxing.mobile.group.widget.AbstractC16013k
        /* renamed from: a */
        public boolean mo61997a() {
            return this.f57200a.computeScrollOffset();
        }

        @Override // com.chaoxing.mobile.group.widget.AbstractC16013k
        /* renamed from: c */
        public void mo61999c(boolean finished) {
            this.f57200a.forceFinished(finished);
        }

        @Override // com.chaoxing.mobile.group.widget.AbstractC16013k
        /* renamed from: d */
        public int mo62000d() {
            return this.f57200a.getCurrX();
        }

        @Override // com.chaoxing.mobile.group.widget.AbstractC16013k
        /* renamed from: e */
        public int mo62001e() {
            return this.f57200a.getCurrY();
        }

        public b(Context context) {
            this.f57200a = new Scroller(context);
        }
    }

    /* renamed from: a */
    public abstract boolean mo61997a();

    /* renamed from: b */
    public abstract void mo61998b(int startX, int startY, int velocityX, int velocityY, int minX, int maxX, int minY, int maxY, int overX, int overY);

    /* renamed from: c */
    public abstract void mo61999c(boolean finished);

    /* renamed from: d */
    public abstract int mo62000d();

    /* renamed from: e */
    public abstract int mo62001e();

    /* renamed from: f */
    public static AbstractC16013k m61996f(Context context) {
        return new a(context);
    }
}
