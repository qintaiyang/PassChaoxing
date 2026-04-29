package com.chaoxing.reader.pdz.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.reader.pdz.widget.BaseRvAdapter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class BaseRvViewHolder<T> extends RecyclerView.ViewHolder implements View.OnClickListener {

    /* renamed from: a */
    public BaseRvAdapter.InterfaceC23839a f89326a;

    /* renamed from: j */
    public abstract void mo96672j(T data);

    /* renamed from: k */
    public abstract void mo96673k(BaseRvAdapter.InterfaceC23839a onItemClickListener);

    /* renamed from: l */
    public abstract void mo96674l();

    /* renamed from: m */
    public abstract void mo96675m(View itemView);

    @Override // android.view.View.OnClickListener
    public abstract void onClick(View v11);

    public BaseRvViewHolder(View itemView) {
        super(itemView);
        mo96675m(itemView);
        mo96674l();
    }
}
