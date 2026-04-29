package com.chaoxing.mobile.study.home.mainpage2.active.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.mainpage2.active.adapter.viewholder.MainPageActiveViewHolder;
import com.chaoxing.mobile.study.home.mainpage2.active.bean.MainActiveData;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPageActiveListAdapter extends RecyclerView.Adapter<MainPageActiveViewHolder> {

    /* renamed from: a */
    public List<MainActiveData> f82618a;

    /* renamed from: b */
    public InterfaceC22411a f82619b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.active.adapter.MainPageActiveListAdapter$a */
    public interface InterfaceC22411a {
        /* renamed from: a */
        void mo89305a(MainActiveData activeData);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<MainActiveData> list = this.f82618a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: n */
    public final MainActiveData m89341n(int position) {
        List<MainActiveData> list = this.f82618a;
        if (list == null || position < 0 || position >= list.size()) {
            return null;
        }
        return this.f82618a.get(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public MainPageActiveViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new MainPageActiveViewHolder(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_main_page_active_list, parent, false));
    }

    /* renamed from: q */
    public void m89344q(InterfaceC22411a onActiveCallback) {
        this.f82619b = onActiveCallback;
    }

    public MainPageActiveListAdapter(List<MainActiveData> activeList) {
        this.f82618a = activeList;
    }

    /* renamed from: o */
    public void m89342o(@NonNull MainPageActiveViewHolder holder, int position) {
        MainActiveData mainActiveDataM89341n = m89341n(position);
        holder.m89366s(this.f82619b);
        holder.m89362m(mainActiveDataM89341n);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m89342o((MainPageActiveViewHolder) holder, position);
    }
}
