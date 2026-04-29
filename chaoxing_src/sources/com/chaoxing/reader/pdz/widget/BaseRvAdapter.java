package com.chaoxing.reader.pdz.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class BaseRvAdapter<T> extends RecyclerView.Adapter<BaseRvViewHolder<T>> implements View.OnClickListener {

    /* renamed from: a */
    public List<T> f89324a;

    /* renamed from: b */
    public InterfaceC23839a f89325b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.widget.BaseRvAdapter$a */
    public interface InterfaceC23839a {
        /* renamed from: a */
        void mo96671a(View view, int position);
    }

    /* renamed from: o */
    public abstract void mo96665o(@NonNull BaseRvViewHolder<T> holder, int position);

    /* renamed from: q */
    public abstract BaseRvViewHolder<T> mo96667q(@NonNull ViewGroup parent, int viewType);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<T> list = this.f89324a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: n */
    public List<T> m96664n() {
        return this.f89324a;
    }

    /* renamed from: s */
    public void m96669s(List<T> list) {
        this.f89324a = list;
        notifyDataSetChanged();
    }

    /* renamed from: t */
    public void m96670t(InterfaceC23839a onItemClickListener) {
        this.f89325b = onItemClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m96666p((BaseRvViewHolder) holder, position);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (this.f89325b != null) {
            this.f89325b.mo96671a(v11, ((BaseRvViewHolder) v11.getTag()).getAdapterPosition());
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: p */
    public void m96666p(@NonNull BaseRvViewHolder<T> holder, int position) {
        mo96665o(holder, position);
        holder.itemView.setTag(holder);
        holder.itemView.setOnClickListener(this);
        holder.f89326a = this.f89325b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public BaseRvViewHolder<T> onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return mo96667q(parent, viewType);
    }
}
