package com.chaoxing.mobile.study.home.mainpage.view.horizontal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.study.home.mainpage.view.horizontal.HLayoutManager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p1127ym.C41669b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class HRecyclerView extends RecyclerView {

    /* renamed from: a */
    public RecyclerView.LayoutManager f82369a;

    /* renamed from: b */
    public InterfaceC22341b f82370b;

    /* renamed from: c */
    public HLayoutManager.InterfaceC22337d f82371c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static class HInfiniteAdapter<T extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<T> implements HLayoutManager.InterfaceC22336c {

        /* renamed from: c */
        public static final int f82372c = 1073741823;

        /* renamed from: d */
        public static final int f82373d = 100;

        /* renamed from: a */
        public RecyclerView.Adapter<T> f82374a;

        /* renamed from: b */
        public HLayoutManager f82375b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.horizontal.HRecyclerView$HInfiniteAdapter$a */
        public class C22339a extends RecyclerView.AdapterDataObserver {
            public C22339a() {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeChanged(int positionStart, int itemCount) {
                HInfiniteAdapter hInfiniteAdapter = HInfiniteAdapter.this;
                hInfiniteAdapter.notifyItemRangeChanged(0, hInfiniteAdapter.getItemCount());
            }

            public /* synthetic */ C22339a(HInfiniteAdapter hInfiniteAdapter, C22340a c22340a) {
                this();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onChanged() {
                HInfiniteAdapter hInfiniteAdapter = HInfiniteAdapter.this;
                hInfiniteAdapter.m89000u(hInfiniteAdapter.mo88981c());
                HInfiniteAdapter.this.notifyDataSetChanged();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeChanged(int positionStart, int itemCount, Object payload) {
                HInfiniteAdapter hInfiniteAdapter = HInfiniteAdapter.this;
                hInfiniteAdapter.notifyItemRangeChanged(0, hInfiniteAdapter.getItemCount(), payload);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeInserted(int positionStart, int itemCount) {
                onChanged();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeMoved(int fromPosition, int toPosition, int itemCount) {
                onChanged();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onItemRangeRemoved(int positionStart, int itemCount) {
                onChanged();
            }
        }

        /* renamed from: v */
        public static <T extends RecyclerView.ViewHolder> HInfiniteAdapter<T> m88993v(@NonNull RecyclerView.Adapter<T> adapter) {
            return new HInfiniteAdapter<>(adapter);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int position) {
            return this.f82374a.getItemViewType(m88999t(position));
        }

        /* renamed from: o */
        public int m88994o() {
            return m88996q(this.f82375b.m88978x());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
            this.f82374a.onAttachedToRecyclerView(recyclerView);
            if (recyclerView instanceof HRecyclerView) {
                this.f82375b = (HLayoutManager) recyclerView.getLayoutManager();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public T onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
            return (T) this.f82374a.onCreateViewHolder(viewGroup, i11);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onDetachedFromRecyclerView(@NonNull RecyclerView recyclerView) {
            this.f82374a.onDetachedFromRecyclerView(recyclerView);
            this.f82375b = null;
        }

        /* renamed from: p */
        public int m88995p() {
            return this.f82374a.getItemCount();
        }

        /* renamed from: r */
        public final boolean m88997r() {
            return this.f82374a.getItemCount() > 1;
        }

        /* renamed from: u */
        public final void m89000u(int position) {
            this.f82375b.scrollToPosition(position);
        }

        public HInfiniteAdapter(@NonNull RecyclerView.Adapter<T> wrapped) {
            this.f82374a = wrapped;
            wrapped.registerAdapterDataObserver(new C22339a(this, null));
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.HLayoutManager.InterfaceC22336c
        /* renamed from: c */
        public int mo88981c() {
            if (m88997r()) {
                return 1073741823;
            }
            return 0;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            if (m88997r()) {
                return Integer.MAX_VALUE;
            }
            return this.f82374a.getItemCount();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull T holder, int position) {
            NBSActionInstrumentation.setRowTagForList(holder, position);
            if (m88998s(position)) {
                m89000u(m88999t(this.f82375b.m88978x()) + 1073741823);
            } else {
                this.f82374a.onBindViewHolder(holder, m88999t(position));
            }
        }

        /* renamed from: q */
        public int m88996q(int position) {
            return m88999t(position);
        }

        /* renamed from: s */
        public final boolean m88998s(int requestedPosition) {
            if (m88997r()) {
                if (requestedPosition <= 100 || requestedPosition >= 2147483547) {
                    return true;
                }
                return false;
            }
            return false;
        }

        /* renamed from: t */
        public final int m88999t(int position) {
            if (position < 1073741823) {
                int itemCount = (1073741823 - position) % this.f82374a.getItemCount();
                if (itemCount == 0) {
                    return 0;
                }
                return this.f82374a.getItemCount() - itemCount;
            }
            return (position - 1073741823) % this.f82374a.getItemCount();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Mode {
        LINEAR,
        PAGE_SCALE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.horizontal.HRecyclerView$a */
    public class C22340a implements HLayoutManager.InterfaceC22337d {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.horizontal.HRecyclerView$a$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                HRecyclerView.this.m88991d();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.horizontal.HRecyclerView$a$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                HRecyclerView.this.m88991d();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.horizontal.HRecyclerView$a$c */
        public class c implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                HRecyclerView.this.m88991d();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C22340a() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.HLayoutManager.InterfaceC22337d
        /* renamed from: a */
        public void mo88982a() {
            if (HRecyclerView.this.f82370b != null) {
                HRecyclerView.this.post(new a());
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.HLayoutManager.InterfaceC22337d
        /* renamed from: b */
        public void mo88983b() {
            if (HRecyclerView.this.f82370b != null) {
                HRecyclerView.this.post(new b());
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.HLayoutManager.InterfaceC22337d
        /* renamed from: c */
        public void mo88984c() {
            if (HRecyclerView.this.f82370b != null) {
                HRecyclerView.this.post(new c());
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.HLayoutManager.InterfaceC22337d
        /* renamed from: d */
        public void mo88985d(boolean isBoundReached) {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.HLayoutManager.InterfaceC22337d
        /* renamed from: k0 */
        public void mo88987k0(float currentViewPosition) {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage.view.horizontal.HLayoutManager.InterfaceC22337d
        /* renamed from: e */
        public void mo88986e() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.horizontal.HRecyclerView$b */
    public interface InterfaceC22341b {
        /* renamed from: a */
        void mo89001a(RecyclerView.ViewHolder holder, int position);
    }

    public HRecyclerView(Context context) {
        this(context, null);
    }

    public HRecyclerView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: c */
    public RecyclerView.ViewHolder m88990c(int position) {
        View viewFindViewByPosition = this.f82369a.findViewByPosition(position);
        if (viewFindViewByPosition != null) {
            return getChildViewHolder(viewFindViewByPosition);
        }
        return null;
    }

    /* renamed from: d */
    public final void m88991d() {
        if (this.f82370b != null) {
            RecyclerView.LayoutManager layoutManager = this.f82369a;
            if (layoutManager instanceof HLayoutManager) {
                int iM88978x = ((HLayoutManager) layoutManager).m88978x();
                this.f82370b.mo89001a(m88990c(iM88978x), iM88978x);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(RecyclerView.LayoutManager manager) {
        if (manager instanceof HLayoutManager) {
            super.setLayoutManager(manager);
        } else if (manager instanceof LinearLayoutManager) {
            super.setLayoutManager(manager);
        }
    }

    public void setMode(Mode mode) {
        if (mode == Mode.PAGE_SCALE) {
            HLayoutManager hLayoutManager = new HLayoutManager(getContext(), C22346a.m89013a());
            hLayoutManager.m88960S(new C41669b.a().m168829c(0.8f).m168828b(1.0f).m168827a());
            hLayoutManager.m88963V(true);
            hLayoutManager.m88962U(this.f82371c);
            this.f82369a = hLayoutManager;
        } else {
            this.f82369a = new LinearLayoutManager(getContext(), 0, false);
        }
        setLayoutManager(this.f82369a);
    }

    public void setOnItemChangeListener(InterfaceC22341b onItemChangeListener) {
        this.f82370b = onItemChangeListener;
    }

    public HRecyclerView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f82371c = new C22340a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public boolean fling(int velocityX, int velocityY) {
        boolean zFling = super.fling(velocityX, velocityY);
        RecyclerView.LayoutManager layoutManager = this.f82369a;
        if (layoutManager instanceof HLayoutManager) {
            if (zFling) {
                ((HLayoutManager) layoutManager).m88954M(velocityX, velocityY);
                return zFling;
            }
            ((HLayoutManager) layoutManager).m88958Q();
        }
        return zFling;
    }
}
