package com.chaoxing.android.recyclerview.widget;

import android.annotation.SuppressLint;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.recyclerview.widget.LoadMoreFooterView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p712ka.C35295c;
import p712ka.RunnableC35293a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
@SuppressLint({"ViewConstructor"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class LoadMoreFooterView extends FrameLayout {

    /* renamed from: a */
    public final LoadMoreView f19879a;

    /* renamed from: b */
    public final RecyclerView f19880b;

    /* renamed from: c */
    public boolean f19881c;

    /* renamed from: d */
    public boolean f19882d;

    /* renamed from: e */
    public boolean f19883e;

    /* renamed from: f */
    public InterfaceC6446c f19884f;

    /* renamed from: g */
    public int f19885g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.recyclerview.widget.LoadMoreFooterView$c */
    public interface InterfaceC6446c {
        /* renamed from: b */
        void mo23437b();
    }

    public LoadMoreFooterView(@NonNull RecyclerView recyclerView) {
        this(recyclerView, new SimpleLoadMoreView(recyclerView.getContext()));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.recyclerview.widget.LoadMoreFooterView$b */
    public class C6445b extends RecyclerView.OnScrollListener {
        public C6445b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i11) {
            super.onScrollStateChanged(recyclerView, i11);
            LoadMoreFooterView.this.m23431e();
            LoadMoreFooterView.this.m23436j();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int i11, int i12) {
            super.onScrolled(recyclerView, i11, i12);
            LoadMoreFooterView.this.m23431e();
            LoadMoreFooterView.this.m23436j();
        }
    }

    public LoadMoreFooterView(@NonNull RecyclerView recyclerView, @NonNull LoadMoreView loadMoreView) {
        super(recyclerView.getContext());
        this.f19881c = true;
        this.f19879a = loadMoreView;
        this.f19880b = recyclerView;
        loadMoreView.setOnClickListener(new View.OnClickListener() { // from class: ka.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoadMoreFooterView.m23427a(this.f133289a, view);
            }
        });
        addView(loadMoreView);
        recyclerView.addOnScrollListener(new C6445b());
        m23436j();
    }

    /* renamed from: e */
    public final void m23431e() {
        if (this.f19881c && this.f19882d && !this.f19883e) {
            RecyclerView.LayoutManager layoutManager = this.f19880b.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                int itemCount = layoutManager.getItemCount();
                int iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
                if (iFindLastVisibleItemPosition == -1 || iFindLastVisibleItemPosition >= itemCount - 2) {
                    m23432f();
                }
            }
        }
    }

    /* renamed from: f */
    public void m23432f() {
        if (this.f19883e) {
            return;
        }
        m23434h(true);
        InterfaceC6446c interfaceC6446c = this.f19884f;
        if (interfaceC6446c != null) {
            interfaceC6446c.mo23437b();
        }
    }

    /* renamed from: g */
    public LoadMoreFooterView m23433g(boolean z11) {
        if (this.f19882d != z11) {
            this.f19882d = z11;
            postDelayed(new RunnableC35293a(this), 200L);
        }
        return this;
    }

    /* renamed from: h */
    public LoadMoreFooterView m23434h(boolean z11) {
        if (this.f19883e != z11) {
            this.f19883e = z11;
            postDelayed(new RunnableC35293a(this), 200L);
        }
        return this;
    }

    /* renamed from: i */
    public LoadMoreFooterView m23435i(boolean z11) {
        if (this.f19881c != z11) {
            this.f19881c = z11;
            m23436j();
        }
        return this;
    }

    /* renamed from: j */
    public final void m23436j() {
        int itemCount;
        boolean z11 = false;
        z11 = false;
        z11 = false;
        if (this.f19881c) {
            RecyclerView.LayoutManager layoutManager = this.f19880b.getLayoutManager();
            if ((layoutManager instanceof LinearLayoutManager) && (itemCount = layoutManager.getItemCount()) > 0) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                int iFindLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
                boolean z12 = iFindLastCompletelyVisibleItemPosition == -1 || itemCount > (iFindLastCompletelyVisibleItemPosition - linearLayoutManager.findFirstCompletelyVisibleItemPosition()) + 1;
                if (z12 || this.f19885g <= 0) {
                    z11 = z12;
                } else {
                    int height = 0;
                    for (int i11 = 0; i11 < itemCount; i11++) {
                        View viewFindViewByPosition = layoutManager.findViewByPosition(i11);
                        if (viewFindViewByPosition != null) {
                            height += viewFindViewByPosition.getHeight();
                        }
                        if (height >= this.f19885g) {
                            z11 = true;
                            break;
                        }
                    }
                    z11 = z12;
                }
            }
        }
        this.f19879a.setLoadMoreState(new C35295c(this.f19881c, this.f19882d, this.f19883e, z11));
    }

    public void setOnLoadMoreListener(InterfaceC6446c interfaceC6446c) {
        this.f19884f = interfaceC6446c;
    }

    public void setRecyclerViewHeight(int i11) {
        this.f19885g = i11;
        m23436j();
    }

    /* renamed from: a */
    public static /* synthetic */ void m23427a(LoadMoreFooterView loadMoreFooterView, View view) {
        loadMoreFooterView.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (loadMoreFooterView.f19882d && !loadMoreFooterView.f19883e) {
            loadMoreFooterView.m23432f();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
