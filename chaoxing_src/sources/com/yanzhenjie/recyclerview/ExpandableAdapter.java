package com.yanzhenjie.recyclerview;

import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.ExpandableAdapter.ViewHolder;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class ExpandableAdapter<VH extends ViewHolder> extends RecyclerView.Adapter<VH> {

    /* renamed from: c */
    public static final int f124358c = 1;

    /* renamed from: d */
    public static final int f124359d = 2;

    /* renamed from: a */
    public final SparseBooleanArray f124360a = new SparseBooleanArray();

    /* renamed from: b */
    public final List<Integer> f124361b = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class ViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ExpandableAdapter f124362a;

        /* renamed from: k */
        public final boolean m131371k() {
            return this.f124362a.m131369z(m131373m());
        }

        /* renamed from: l */
        public final boolean m131372l() {
            return this.f124362a.m131349A(getAdapterPosition());
        }

        /* renamed from: m */
        public final int m131373m() {
            return this.f124362a.m131360M(getAdapterPosition());
        }

        public ViewHolder(@NonNull View view, ExpandableAdapter expandableAdapter) {
            super(view);
            this.f124362a = expandableAdapter;
        }

        /* renamed from: j */
        public final int m131370j() {
            if (!m131372l()) {
                return this.f124362a.m131366t(getAdapterPosition());
            }
            throw new IllegalStateException("This item is not a child item.");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yanzhenjie.recyclerview.ExpandableAdapter$a */
    public class C32242a extends GridLayoutManager.SpanSizeLookup {

        /* renamed from: a */
        public final /* synthetic */ GridLayoutManager f124363a;

        /* renamed from: b */
        public final /* synthetic */ GridLayoutManager.SpanSizeLookup f124364b;

        public C32242a(GridLayoutManager gridLayoutManager, GridLayoutManager.SpanSizeLookup spanSizeLookup) {
            this.f124363a = gridLayoutManager;
            this.f124364b = spanSizeLookup;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i11) {
            if (ExpandableAdapter.this.m131349A(i11)) {
                return this.f124363a.getSpanCount();
            }
            GridLayoutManager.SpanSizeLookup spanSizeLookup = this.f124364b;
            if (spanSizeLookup != null) {
                return spanSizeLookup.getSpanSize(i11);
            }
            return 1;
        }
    }

    /* renamed from: L */
    public abstract int mo45836L();

    /* renamed from: M */
    public final int m131360M(int i11) {
        int iMo45847s = 0;
        for (int i12 = 0; i12 < mo45836L(); i12++) {
            iMo45847s++;
            if (m131369z(i12)) {
                iMo45847s += mo45847s(i12);
            }
            if (i11 < iMo45847s) {
                return i12;
            }
        }
        throw new IllegalStateException("The adapter position is not a parent type: " + i11);
    }

    /* renamed from: N */
    public int mo45837N(int i11) {
        return 1;
    }

    /* renamed from: n */
    public abstract void mo45845n(@NonNull VH vh2, int i11, int i12);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @Deprecated
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        m131356H((ViewHolder) viewHolder, i11);
    }

    /* renamed from: p */
    public abstract void mo45846p(@NonNull VH vh2, int i11);

    /* renamed from: r */
    public final void m131365r(int i11) {
        if (i11 == 1 || i11 == 2) {
            throw new IllegalArgumentException(String.format(Locale.US, "The value [%d] is reserved, please replace it with other values.", Integer.valueOf(i11)));
        }
    }

    /* renamed from: s */
    public abstract int mo45847s(int i11);

    /* renamed from: u */
    public int mo45848u(int i11, int i12) {
        return 2;
    }

    /* renamed from: w */
    public abstract VH mo45849w(@NonNull ViewGroup viewGroup, int i11);

    /* renamed from: x */
    public abstract VH mo45850x(@NonNull ViewGroup viewGroup, int i11);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public final VH onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return this.f124361b.contains(Integer.valueOf(i11)) ? (VH) mo45850x(viewGroup, i11) : (VH) mo45849w(viewGroup, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11, @NonNull List list) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        m131357I((ViewHolder) viewHolder, i11, list);
    }

    /* renamed from: z */
    public final boolean m131369z(int i11) {
        return this.f124360a.get(i11, false);
    }

    /* renamed from: A */
    public final boolean m131349A(int i11) {
        int iMo45836L = mo45836L();
        int iMo45847s = 0;
        for (int i12 = 0; i12 < iMo45836L; i12++) {
            if (iMo45847s == i11) {
                return true;
            }
            iMo45847s++;
            if (m131369z(i12)) {
                iMo45847s += mo45847s(i12);
            }
        }
        return false;
    }

    /* renamed from: B */
    public final void m131350B(int i11, int i12) {
        notifyItemChanged(m131361O(i11, i12));
    }

    /* renamed from: C */
    public final void m131351C(int i11, int i12) {
        notifyItemInserted(m131361O(i11, i12));
    }

    /* renamed from: D */
    public final void m131352D(int i11, int i12) {
        notifyItemRemoved(m131361O(i11, i12));
    }

    /* renamed from: E */
    public final void m131353E(int i11) {
        notifyItemChanged(m131362P(i11));
    }

    /* renamed from: F */
    public final void m131354F(int i11) {
        notifyItemInserted(m131362P(i11));
    }

    /* renamed from: G */
    public final void m131355G(int i11) {
        notifyItemRemoved(m131362P(i11));
    }

    /* renamed from: I */
    public final void m131357I(@NonNull VH vh2, int i11, @NonNull List<Object> list) {
        int iM131360M = m131360M(i11);
        if (m131349A(i11)) {
            m131364q(vh2, iM131360M, list);
        } else {
            m131363o(vh2, iM131360M, m131366t(i11), list);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public void onViewAttachedToWindow(@NonNull VH vh2) {
        if (m131349A(vh2.getAdapterPosition())) {
            ViewGroup.LayoutParams layoutParams = vh2.itemView.getLayoutParams();
            if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
                ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
            }
        }
    }

    /* renamed from: O */
    public final int m131361O(int i11, int i12) {
        int iMo45836L = mo45836L();
        int iMo45847s = 0;
        for (int i13 = 0; i13 < iMo45836L; i13++) {
            iMo45847s++;
            if (i11 == i13) {
                if (i12 < mo45847s(i11)) {
                    return (iMo45847s + (i12 + 1)) - 1;
                }
                throw new IllegalStateException("The child position is invalid: " + i12);
            }
            if (m131369z(i13)) {
                iMo45847s += mo45847s(i13);
            }
        }
        throw new IllegalStateException("The parent position is invalid: " + i11);
    }

    /* renamed from: P */
    public final int m131362P(int i11) {
        int iMo45836L = mo45836L();
        int i12 = 0;
        for (int i13 = 0; i13 < iMo45836L; i13++) {
            int iMo45847s = i12 + 1;
            if (i11 == i13) {
                return i12;
            }
            if (m131369z(i13)) {
                iMo45847s += mo45847s(i13);
            }
            i12 = iMo45847s;
        }
        throw new IllegalStateException("The parent position is invalid: " + i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int iMo45836L = mo45836L();
        for (int i11 = 0; i11 < iMo45836L; i11++) {
            if (m131369z(i11)) {
                iMo45836L += mo45847s(i11);
            }
        }
        return iMo45836L;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i11) {
        int iM131360M = m131360M(i11);
        if (m131349A(i11)) {
            int iMo45837N = mo45837N(iM131360M);
            m131365r(iMo45837N);
            if (!this.f124361b.contains(Integer.valueOf(iMo45837N))) {
                this.f124361b.add(Integer.valueOf(iMo45837N));
            }
            return iMo45837N;
        }
        int iMo45848u = mo45848u(iM131360M, m131366t(i11));
        m131365r(iMo45848u);
        return iMo45848u;
    }

    /* renamed from: o */
    public void m131363o(@NonNull VH vh2, int i11, int i12, @NonNull List<Object> list) {
        mo45845n(vh2, i11, i12);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.setSpanSizeLookup(new C32242a(gridLayoutManager, gridLayoutManager.getSpanSizeLookup()));
        }
    }

    /* renamed from: q */
    public void m131364q(@NonNull VH vh2, int i11, @NonNull List<Object> list) {
        mo45846p(vh2, i11);
    }

    /* renamed from: t */
    public final int m131366t(int i11) {
        int iMo45847s;
        int iMo45836L = mo45836L();
        int iMo45847s2 = 0;
        for (int i12 = 0; i12 < iMo45836L; i12++) {
            iMo45847s2++;
            if (m131369z(i12) && i11 < (iMo45847s2 = iMo45847s2 + (iMo45847s = mo45847s(i12)))) {
                return iMo45847s - (iMo45847s2 - i11);
            }
        }
        throw new IllegalStateException("The adapter position is invalid: " + i11);
    }

    /* renamed from: v */
    public final void m131367v(int i11) {
        if (m131369z(i11)) {
            this.f124360a.append(i11, false);
            notifyItemRangeRemoved(m131362P(i11) + 1, mo45847s(i11));
        }
    }

    /* renamed from: y */
    public final void m131368y(int i11) {
        if (!m131369z(i11)) {
            this.f124360a.append(i11, true);
            notifyItemRangeInserted(m131362P(i11) + 1, mo45847s(i11));
        }
    }

    @Deprecated
    /* renamed from: H */
    public final void m131356H(@NonNull VH vh2, int i11) {
    }
}
