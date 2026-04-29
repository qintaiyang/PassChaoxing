package com.chad.library.adapter.base;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.entity.SectionEntity;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class BaseSectionQuickAdapter<T extends SectionEntity, K extends BaseViewHolder> extends BaseQuickAdapter<T, K> {

    /* renamed from: W */
    public static final int f16758W = 1092;

    /* renamed from: V */
    public int f16759V;

    /* renamed from: W1 */
    public abstract void m18650W1(K k11, T t11);

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: U0 */
    public K mo18500U0(ViewGroup viewGroup, int i11) {
        return i11 == 1092 ? m18556O(m18613p0(this.f16759V, viewGroup)) : (K) super.mo18500U0(viewGroup, i11);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: b0 */
    public int mo18506b0(int i11) {
        if (this.f16714A.get(i11).isHeader) {
            return f16758W;
        }
        return 0;
    }

    public BaseSectionQuickAdapter(int i11, int i12, List<T> list) {
        super(i11, list);
        this.f16759V = i12;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: G0 */
    public boolean mo18533G0(int i11) {
        if (!super.mo18533G0(i11) && i11 != 1092) {
            return false;
        }
        return true;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: T0 */
    public void mo18479T0(K k11, int i11) {
        if (k11.getItemViewType() != 1092) {
            super.mo18479T0(k11, i11);
        } else {
            m18630v1(k11);
            m18650W1(k11, getItem(i11 - m18604k0()));
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        mo18479T0((BaseViewHolder) viewHolder, i11);
    }
}
