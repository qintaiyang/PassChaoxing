package com.chaoxing.gallery.album.widget.photoview;

import android.annotation.TargetApi;
import android.content.Context;
import android.widget.OverScroller;
import android.widget.Scroller;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.gallery.album.widget.photoview.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractC7477c {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @TargetApi(9)
    /* renamed from: com.chaoxing.gallery.album.widget.photoview.c$a */
    public static class a extends AbstractC7477c {

        /* renamed from: a */
        public OverScroller f23769a;

        @Override // com.chaoxing.gallery.album.widget.photoview.AbstractC7477c
        /* renamed from: a */
        public boolean mo27821a() {
            return this.f23769a.computeScrollOffset();
        }

        @Override // com.chaoxing.gallery.album.widget.photoview.AbstractC7477c
        /* renamed from: b */
        public void mo27822b(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i21) {
            this.f23769a.fling(i11, i12, i13, i14, i15, i16, i17, i18, i19, i21);
        }

        @Override // com.chaoxing.gallery.album.widget.photoview.AbstractC7477c
        /* renamed from: c */
        public void mo27823c(boolean z11) {
            this.f23769a.forceFinished(z11);
        }

        @Override // com.chaoxing.gallery.album.widget.photoview.AbstractC7477c
        /* renamed from: d */
        public int mo27824d() {
            return this.f23769a.getCurrX();
        }

        @Override // com.chaoxing.gallery.album.widget.photoview.AbstractC7477c
        /* renamed from: e */
        public int mo27825e() {
            return this.f23769a.getCurrY();
        }

        public a(Context context) {
            this.f23769a = new OverScroller(context);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.widget.photoview.c$b */
    public static class b extends AbstractC7477c {

        /* renamed from: a */
        public Scroller f23770a;

        @Override // com.chaoxing.gallery.album.widget.photoview.AbstractC7477c
        /* renamed from: b */
        public void mo27822b(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i21) {
            this.f23770a.fling(i11, i12, i13, i14, i15, i16, i17, i18);
        }

        @Override // com.chaoxing.gallery.album.widget.photoview.AbstractC7477c
        /* renamed from: a */
        public boolean mo27821a() {
            return this.f23770a.computeScrollOffset();
        }

        @Override // com.chaoxing.gallery.album.widget.photoview.AbstractC7477c
        /* renamed from: c */
        public void mo27823c(boolean z11) {
            this.f23770a.forceFinished(z11);
        }

        @Override // com.chaoxing.gallery.album.widget.photoview.AbstractC7477c
        /* renamed from: d */
        public int mo27824d() {
            return this.f23770a.getCurrX();
        }

        @Override // com.chaoxing.gallery.album.widget.photoview.AbstractC7477c
        /* renamed from: e */
        public int mo27825e() {
            return this.f23770a.getCurrY();
        }

        public b(Context context) {
            this.f23770a = new Scroller(context);
        }
    }

    /* renamed from: a */
    public abstract boolean mo27821a();

    /* renamed from: b */
    public abstract void mo27822b(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i21);

    /* renamed from: c */
    public abstract void mo27823c(boolean z11);

    /* renamed from: d */
    public abstract int mo27824d();

    /* renamed from: e */
    public abstract int mo27825e();

    /* renamed from: f */
    public static AbstractC7477c m27820f(Context context) {
        return new a(context);
    }
}
