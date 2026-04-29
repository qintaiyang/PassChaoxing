package com.chaoxing.aivoiceui.image.photoview;

import android.content.Context;
import android.widget.OverScroller;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.image.photoview.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5975c {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.photoview.c$a */
    public static class a extends AbstractC5975c {

        /* renamed from: a */
        public OverScroller f17676a;

        @Override // com.chaoxing.aivoiceui.image.photoview.AbstractC5975c
        /* renamed from: a */
        public boolean mo20488a() {
            return this.f17676a.computeScrollOffset();
        }

        @Override // com.chaoxing.aivoiceui.image.photoview.AbstractC5975c
        /* renamed from: b */
        public void mo20489b(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i21) {
            this.f17676a.fling(i11, i12, i13, i14, i15, i16, i17, i18, i19, i21);
        }

        @Override // com.chaoxing.aivoiceui.image.photoview.AbstractC5975c
        /* renamed from: c */
        public void mo20490c(boolean z11) {
            this.f17676a.forceFinished(z11);
        }

        @Override // com.chaoxing.aivoiceui.image.photoview.AbstractC5975c
        /* renamed from: d */
        public int mo20491d() {
            return this.f17676a.getCurrX();
        }

        @Override // com.chaoxing.aivoiceui.image.photoview.AbstractC5975c
        /* renamed from: e */
        public int mo20492e() {
            return this.f17676a.getCurrY();
        }

        public a(Context context) {
            this.f17676a = new OverScroller(context);
        }
    }

    /* renamed from: a */
    public abstract boolean mo20488a();

    /* renamed from: b */
    public abstract void mo20489b(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i21);

    /* renamed from: c */
    public abstract void mo20490c(boolean z11);

    /* renamed from: d */
    public abstract int mo20491d();

    /* renamed from: e */
    public abstract int mo20492e();

    /* renamed from: f */
    public static AbstractC5975c m20487f(Context context) {
        return new a(context);
    }
}
