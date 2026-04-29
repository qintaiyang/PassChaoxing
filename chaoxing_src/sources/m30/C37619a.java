package m30;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.collection.SparseArrayCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeMenuLayout;
import com.yanzhenjie.recyclerview.SwipeMenuView;
import com.yanzhenjie.recyclerview.p494x.C32265R;
import java.lang.reflect.Field;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: m30.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C37619a extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: i */
    public static final int f138644i = 100000;

    /* renamed from: j */
    public static final int f138645j = 200000;

    /* renamed from: a */
    public SparseArrayCompat<View> f138646a = new SparseArrayCompat<>();

    /* renamed from: b */
    public SparseArrayCompat<View> f138647b = new SparseArrayCompat<>();

    /* renamed from: c */
    public RecyclerView.Adapter f138648c;

    /* renamed from: d */
    public LayoutInflater f138649d;

    /* renamed from: e */
    public InterfaceC37626h f138650e;

    /* renamed from: f */
    public InterfaceC37623e f138651f;

    /* renamed from: g */
    public InterfaceC37621c f138652g;

    /* renamed from: h */
    public InterfaceC37622d f138653h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: m30.a$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ RecyclerView.ViewHolder f138654a;

        public a(RecyclerView.ViewHolder viewHolder) {
            this.f138654a = viewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C37619a.this.f138652g.mo20919a(view, this.f138654a.getAdapterPosition());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: m30.a$b */
    public class b implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ RecyclerView.ViewHolder f138656a;

        public b(RecyclerView.ViewHolder viewHolder) {
            this.f138656a = viewHolder;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            C37619a.this.f138653h.mo23858m(view, this.f138656a.getAdapterPosition());
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: m30.a$c */
    public class c extends GridLayoutManager.SpanSizeLookup {

        /* renamed from: a */
        public final /* synthetic */ GridLayoutManager f138658a;

        /* renamed from: b */
        public final /* synthetic */ GridLayoutManager.SpanSizeLookup f138659b;

        public c(GridLayoutManager gridLayoutManager, GridLayoutManager.SpanSizeLookup spanSizeLookup) {
            this.f138658a = gridLayoutManager;
            this.f138659b = spanSizeLookup;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i11) {
            if (C37619a.this.m154623A(i11)) {
                return this.f138658a.getSpanCount();
            }
            GridLayoutManager.SpanSizeLookup spanSizeLookup = this.f138659b;
            if (spanSizeLookup != null) {
                return spanSizeLookup.getSpanSize(i11);
            }
            return 1;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: m30.a$d */
    public static class d extends RecyclerView.ViewHolder {
        public d(View view) {
            super(view);
        }
    }

    /* renamed from: t */
    private int m154622t() {
        return this.f138648c.getItemCount();
    }

    /* renamed from: B */
    public boolean m154624B(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof d) {
            return true;
        }
        return m154623A(viewHolder.getAdapterPosition());
    }

    /* renamed from: C */
    public void m154625C(View view) {
        int iIndexOfValue = this.f138647b.indexOfValue(view);
        if (iIndexOfValue == -1) {
            return;
        }
        this.f138647b.removeAt(iIndexOfValue);
        notifyItemRemoved(m154636v() + m154622t() + iIndexOfValue);
    }

    /* renamed from: D */
    public void m154626D(View view) {
        int iIndexOfValue = this.f138646a.indexOfValue(view);
        if (iIndexOfValue == -1) {
            return;
        }
        this.f138646a.removeAt(iIndexOfValue);
        notifyItemRemoved(iIndexOfValue);
    }

    /* renamed from: E */
    public void m154627E(InterfaceC37621c interfaceC37621c) {
        this.f138652g = interfaceC37621c;
    }

    /* renamed from: F */
    public void m154628F(InterfaceC37622d interfaceC37622d) {
        this.f138653h = interfaceC37622d;
    }

    /* renamed from: G */
    public void m154629G(InterfaceC37623e interfaceC37623e) {
        this.f138651f = interfaceC37623e;
    }

    /* renamed from: H */
    public void m154630H(InterfaceC37626h interfaceC37626h) {
        this.f138650e = interfaceC37626h;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        this.f138648c.onAttachedToRecyclerView(recyclerView);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.setSpanSizeLookup(new c(gridLayoutManager, gridLayoutManager.getSpanSizeLookup()));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11, @NonNull List<Object> list) {
        RecyclerView.ViewHolder viewHolder2;
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        if (m154624B(viewHolder)) {
            return;
        }
        View view = viewHolder.itemView;
        int iM154636v = i11 - m154636v();
        if (!(view instanceof SwipeMenuLayout) || this.f138650e == null) {
            viewHolder2 = viewHolder;
        } else {
            SwipeMenuLayout swipeMenuLayout = (SwipeMenuLayout) view;
            C37624f c37624f = new C37624f(swipeMenuLayout);
            C37624f c37624f2 = new C37624f(swipeMenuLayout);
            this.f138650e.mo23860a(c37624f, c37624f2, iM154636v);
            SwipeMenuView swipeMenuView = (SwipeMenuView) swipeMenuLayout.getChildAt(0);
            if (c37624f.m154644d()) {
                swipeMenuView.setOrientation(c37624f.m154643c());
                viewHolder2 = viewHolder;
                swipeMenuView.m131400b(viewHolder2, c37624f, swipeMenuLayout, 1, this.f138651f);
            } else {
                viewHolder2 = viewHolder;
                if (swipeMenuView.getChildCount() > 0) {
                    swipeMenuView.removeAllViews();
                }
            }
            SwipeMenuView swipeMenuView2 = (SwipeMenuView) swipeMenuLayout.getChildAt(2);
            if (c37624f2.m154644d()) {
                swipeMenuView2.setOrientation(c37624f2.m154643c());
                swipeMenuView2.m131400b(viewHolder2, c37624f2, swipeMenuLayout, -1, this.f138651f);
            } else if (swipeMenuView2.getChildCount() > 0) {
                swipeMenuView2.removeAllViews();
            }
        }
        this.f138648c.onBindViewHolder(viewHolder2, iM154636v, list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        View view = this.f138646a.get(i11);
        if (view != null) {
            return new d(view);
        }
        View view2 = this.f138647b.get(i11);
        if (view2 != null) {
            return new d(view2);
        }
        RecyclerView.ViewHolder viewHolderOnCreateViewHolder = this.f138648c.onCreateViewHolder(viewGroup, i11);
        if (this.f138652g != null) {
            viewHolderOnCreateViewHolder.itemView.setOnClickListener(new a(viewHolderOnCreateViewHolder));
        }
        if (this.f138653h != null) {
            viewHolderOnCreateViewHolder.itemView.setOnLongClickListener(new b(viewHolderOnCreateViewHolder));
        }
        if (this.f138650e == null) {
            return viewHolderOnCreateViewHolder;
        }
        View viewInflate = this.f138649d.inflate(C32265R.layout.x_recycler_view_item, viewGroup, false);
        ((ViewGroup) viewInflate.findViewById(C32265R.id.swipe_content)).addView(viewHolderOnCreateViewHolder.itemView);
        try {
            Field declaredField = m154638x(viewHolderOnCreateViewHolder.getClass()).getDeclaredField("itemView");
            if (!declaredField.isAccessible()) {
                declaredField.setAccessible(true);
            }
            declaredField.set(viewHolderOnCreateViewHolder, viewInflate);
        } catch (Exception unused) {
        }
        return viewHolderOnCreateViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(@NonNull RecyclerView recyclerView) {
        this.f138648c.onDetachedFromRecyclerView(recyclerView);
    }

    /* renamed from: p */
    public void m154631p(View view) {
        this.f138647b.put(m154635u() + 200000, view);
    }

    /* renamed from: r */
    public void m154633r(View view) {
        this.f138646a.put(m154636v() + 100000, view);
    }

    /* renamed from: u */
    public int m154635u() {
        return this.f138647b.size();
    }

    /* renamed from: v */
    public int m154636v() {
        return this.f138646a.size();
    }

    /* renamed from: w */
    public RecyclerView.Adapter m154637w() {
        return this.f138648c;
    }

    /* renamed from: z */
    public boolean m154640z(int i11) {
        return i11 >= 0 && i11 < m154636v();
    }

    public C37619a(Context context, RecyclerView.Adapter adapter) {
        this.f138649d = LayoutInflater.from(context);
        this.f138648c = adapter;
    }

    /* renamed from: A */
    public boolean m154623A(int i11) {
        if (!m154640z(i11) && !m154639y(i11)) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return m154636v() + m154622t() + m154635u();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i11) {
        if (m154623A(i11)) {
            return (-i11) - 1;
        }
        return this.f138648c.getItemId(i11 - m154636v());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        if (m154640z(i11)) {
            return this.f138646a.keyAt(i11);
        }
        if (m154639y(i11)) {
            return this.f138647b.keyAt((i11 - m154636v()) - m154622t());
        }
        return this.f138648c.getItemViewType(i11 - m154636v());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public boolean onFailedToRecycleView(@NonNull RecyclerView.ViewHolder viewHolder) {
        if (!m154624B(viewHolder)) {
            return this.f138648c.onFailedToRecycleView(viewHolder);
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(@NonNull RecyclerView.ViewHolder viewHolder) {
        if (m154624B(viewHolder)) {
            ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
            if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
                ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
                return;
            }
            return;
        }
        this.f138648c.onViewAttachedToWindow(viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(@NonNull RecyclerView.ViewHolder viewHolder) {
        if (!m154624B(viewHolder)) {
            this.f138648c.onViewDetachedFromWindow(viewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(@NonNull RecyclerView.ViewHolder viewHolder) {
        if (!m154624B(viewHolder)) {
            this.f138648c.onViewRecycled(viewHolder);
        }
    }

    /* renamed from: q */
    public void m154632q(View view) {
        m154631p(view);
        notifyItemInserted(((m154636v() + m154622t()) + m154635u()) - 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void registerAdapterDataObserver(@NonNull RecyclerView.AdapterDataObserver adapterDataObserver) {
        super.registerAdapterDataObserver(adapterDataObserver);
    }

    /* renamed from: s */
    public void m154634s(View view) {
        m154633r(view);
        notifyItemInserted(m154636v() - 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void setHasStableIds(boolean z11) {
        super.setHasStableIds(z11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void unregisterAdapterDataObserver(@NonNull RecyclerView.AdapterDataObserver adapterDataObserver) {
        super.unregisterAdapterDataObserver(adapterDataObserver);
    }

    /* renamed from: x */
    public final Class<?> m154638x(Class<?> cls) {
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass != null && !superclass.equals(Object.class)) {
            return m154638x(superclass);
        }
        return cls;
    }

    /* renamed from: y */
    public boolean m154639y(int i11) {
        if (i11 >= m154636v() + m154622t()) {
            return true;
        }
        return false;
    }
}
