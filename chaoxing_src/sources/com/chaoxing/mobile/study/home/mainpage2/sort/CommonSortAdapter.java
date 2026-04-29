package com.chaoxing.mobile.study.home.mainpage2.sort;

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class CommonSortAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public InterfaceC22493a f82980a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.sort.CommonSortAdapter$a */
    public interface InterfaceC22493a {
        /* renamed from: a */
        void mo89577a(RecyclerView.ViewHolder holder);

        /* renamed from: i */
        void mo89578i();
    }

    /* renamed from: g */
    public abstract boolean mo89583g(int fromPosition, int toPosition);

    /* renamed from: n */
    public void m89800n(InterfaceC22493a onItemSortListener) {
        this.f82980a = onItemSortListener;
    }
}
