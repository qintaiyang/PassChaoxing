package com.chaoxing.mobile.login.personalInfo;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class HeaderAndFooterViewRecyclerAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: f */
    public static final int f59717f = Integer.MIN_VALUE;

    /* renamed from: g */
    public static final int f59718g = -2147483638;

    /* renamed from: h */
    public static final int f59719h = -2147483628;

    /* renamed from: i */
    public static final int f59720i = 100;

    /* renamed from: a */
    public RecyclerView.Adapter f59721a;

    /* renamed from: e */
    public RecyclerView.AdapterDataObserver f59725e = new C16789a();

    /* renamed from: b */
    public List<View> f59722b = new ArrayList();

    /* renamed from: c */
    public List<View> f59723c = new ArrayList();

    /* renamed from: d */
    public Map<Class, Integer> f59724d = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.personalInfo.HeaderAndFooterViewRecyclerAdapter$a */
    public class C16789a extends RecyclerView.AdapterDataObserver {
        public C16789a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            super.onChanged();
            HeaderAndFooterViewRecyclerAdapter.this.notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int positionStart, int itemCount) {
            super.onItemRangeChanged(positionStart, itemCount);
            HeaderAndFooterViewRecyclerAdapter headerAndFooterViewRecyclerAdapter = HeaderAndFooterViewRecyclerAdapter.this;
            headerAndFooterViewRecyclerAdapter.notifyItemRangeChanged(positionStart + headerAndFooterViewRecyclerAdapter.m65060r(), itemCount);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int positionStart, int itemCount) {
            super.onItemRangeInserted(positionStart, itemCount);
            HeaderAndFooterViewRecyclerAdapter headerAndFooterViewRecyclerAdapter = HeaderAndFooterViewRecyclerAdapter.this;
            headerAndFooterViewRecyclerAdapter.notifyItemRangeInserted(positionStart + headerAndFooterViewRecyclerAdapter.m65060r(), itemCount);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int fromPosition, int toPosition, int itemCount) {
            super.onItemRangeMoved(fromPosition, toPosition, itemCount);
            int iM65060r = HeaderAndFooterViewRecyclerAdapter.this.m65060r();
            HeaderAndFooterViewRecyclerAdapter.this.notifyItemRangeChanged(fromPosition + iM65060r, toPosition + iM65060r + itemCount);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int positionStart, int itemCount) {
            super.onItemRangeRemoved(positionStart, itemCount);
            HeaderAndFooterViewRecyclerAdapter headerAndFooterViewRecyclerAdapter = HeaderAndFooterViewRecyclerAdapter.this;
            headerAndFooterViewRecyclerAdapter.notifyItemRangeRemoved(positionStart + headerAndFooterViewRecyclerAdapter.m65060r(), itemCount);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.personalInfo.HeaderAndFooterViewRecyclerAdapter$b */
    public static class C16790b extends RecyclerView.ViewHolder {
        public C16790b(View itemView) {
            super(itemView);
        }
    }

    /* renamed from: n */
    public void m65056n(View view) {
        this.f59723c.add(view);
    }

    /* renamed from: o */
    public void m65057o(View view) {
        this.f59722b.add(view);
    }

    /* renamed from: p */
    public final int m65058p() {
        return this.f59724d.get(this.f59721a.getClass()).intValue();
    }

    /* renamed from: q */
    public int m65059q() {
        return this.f59723c.size();
    }

    /* renamed from: r */
    public int m65060r() {
        return this.f59722b.size();
    }

    /* renamed from: s */
    public int m65061s() {
        return this.f59721a.getItemCount();
    }

    /* renamed from: t */
    public final void m65062t(Class adapterClass) {
        Map<Class, Integer> map = this.f59724d;
        map.put(adapterClass, Integer.valueOf((map.size() * 100) + f59719h));
    }

    /* renamed from: u */
    public void m65063u(RecyclerView.Adapter adapter) {
        RecyclerView.Adapter adapter2 = this.f59721a;
        if (adapter2 != null && adapter2.getItemCount() > 0) {
            notifyItemRangeRemoved(m65060r(), this.f59721a.getItemCount());
        }
        m65064v(adapter);
        notifyItemRangeInserted(m65060r(), this.f59721a.getItemCount());
    }

    /* renamed from: v */
    public final void m65064v(RecyclerView.Adapter adapter) {
        RecyclerView.Adapter adapter2 = this.f59721a;
        if (adapter2 != null) {
            adapter2.unregisterAdapterDataObserver(this.f59725e);
        }
        this.f59721a = adapter;
        Class<?> cls = adapter.getClass();
        if (!this.f59724d.containsKey(cls)) {
            m65062t(cls);
        }
        this.f59721a.registerAdapterDataObserver(this.f59725e);
    }

    public HeaderAndFooterViewRecyclerAdapter(RecyclerView.Adapter adapter) {
        m65064v(adapter);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return m65060r() + m65059q() + m65061s();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        int iM65060r = m65060r();
        if (position < iM65060r) {
            return position - 2147483648;
        }
        int itemCount = this.f59721a.getItemCount();
        if (position < iM65060r + itemCount) {
            return m65058p() + this.f59721a.getItemViewType(position - iM65060r);
        }
        return ((position + f59718g) - iM65060r) - itemCount;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int position) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, position);
        int iM65060r = m65060r();
        if (position >= iM65060r && position < this.f59721a.getItemCount() + iM65060r) {
            this.f59721a.onBindViewHolder(viewHolder, position - iM65060r);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int viewType) {
        if (viewType < m65060r() - 2147483648) {
            return new C16790b(this.f59722b.get(viewType - Integer.MIN_VALUE));
        }
        if (viewType < m65059q() + f59718g) {
            return new C16790b(this.f59723c.get(viewType - f59718g));
        }
        return this.f59721a.onCreateViewHolder(viewGroup, viewType - m65058p());
    }
}
