package com.chaoxing.aivoiceui.image.photoview;

import android.content.Context;
import android.widget.OverScroller;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.image.photoview.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5449c {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.photoview.c$a */
    public static class a extends AbstractC5449c {

        /* renamed from: a */
        public OverScroller f15949a;

        @Override // com.chaoxing.aivoiceui.image.photoview.AbstractC5449c
        /* renamed from: a */
        public boolean mo17229a() {
            return this.f15949a.computeScrollOffset();
        }

        @Override // com.chaoxing.aivoiceui.image.photoview.AbstractC5449c
        /* renamed from: b */
        public void mo17230b(int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            this.f15949a.fling(i9, i10, i11, i12, i13, i14, i15, i16, i17, i18);
        }

        @Override // com.chaoxing.aivoiceui.image.photoview.AbstractC5449c
        /* renamed from: c */
        public void mo17231c(boolean z9) {
            this.f15949a.forceFinished(z9);
        }

        @Override // com.chaoxing.aivoiceui.image.photoview.AbstractC5449c
        /* renamed from: d */
        public int mo17232d() {
            return this.f15949a.getCurrX();
        }

        @Override // com.chaoxing.aivoiceui.image.photoview.AbstractC5449c
        /* renamed from: e */
        public int mo17233e() {
            return this.f15949a.getCurrY();
        }

        public a(Context context) {
            this.f15949a = new OverScroller(context);
        }
    }

    /* renamed from: a */
    public abstract boolean mo17229a();

    /* renamed from: b */
    public abstract void mo17230b(int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18);

    /* renamed from: c */
    public abstract void mo17231c(boolean z9);

    /* renamed from: d */
    public abstract int mo17232d();

    /* renamed from: e */
    public abstract int mo17233e();

    /* renamed from: f */
    public static AbstractC5449c m17228f(Context context) {
        return new a(context);
    }
}
