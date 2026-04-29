package com.chaoxing.mobile.note.p238ui;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.q2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18555q2 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.q2$a */
    public class a extends GridLayoutManager.SpanSizeLookup {

        /* renamed from: a */
        public final /* synthetic */ b f67065a;

        /* renamed from: b */
        public final /* synthetic */ GridLayoutManager f67066b;

        /* renamed from: c */
        public final /* synthetic */ GridLayoutManager.SpanSizeLookup f67067c;

        public a(final b val$callback, final GridLayoutManager val$gridLayoutManager, final GridLayoutManager.SpanSizeLookup val$spanSizeLookup) {
            this.f67065a = val$callback;
            this.f67066b = val$gridLayoutManager;
            this.f67067c = val$spanSizeLookup;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int position) {
            return this.f67065a.mo69533a(this.f67066b, this.f67067c, position);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.q2$b */
    public interface b {
        /* renamed from: a */
        int mo69533a(GridLayoutManager layoutManager, GridLayoutManager.SpanSizeLookup oldLookup, int position);
    }

    /* renamed from: a */
    public static void m72840a(RecyclerView.Adapter innerAdapter, RecyclerView recyclerView, final b callback) {
        innerAdapter.onAttachedToRecyclerView(recyclerView);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.setSpanSizeLookup(new a(callback, gridLayoutManager, gridLayoutManager.getSpanSizeLookup()));
            gridLayoutManager.setSpanCount(gridLayoutManager.getSpanCount());
        }
    }
}
