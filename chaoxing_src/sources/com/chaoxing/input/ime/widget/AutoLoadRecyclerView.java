package com.chaoxing.input.ime.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AutoLoadRecyclerView extends RecyclerView {

    /* renamed from: a */
    public int f24654a;

    /* renamed from: b */
    public boolean f24655b;

    /* renamed from: c */
    public boolean f24656c;

    /* renamed from: d */
    public InterfaceC7633b f24657d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.input.ime.widget.AutoLoadRecyclerView$a */
    public class C7632a extends RecyclerView.OnScrollListener {
        public C7632a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i11) {
            AutoLoadRecyclerView.this.f24654a = i11;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int i11, int i12) {
            RecyclerView.LayoutManager layoutManager = AutoLoadRecyclerView.this.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                int itemCount = layoutManager.getItemCount();
                if (itemCount > 0 && itemCount == linearLayoutManager.findLastVisibleItemPosition() + 1) {
                    if (AutoLoadRecyclerView.this.f24654a == 1 || AutoLoadRecyclerView.this.f24654a == 2) {
                        AutoLoadRecyclerView.this.m28724d();
                        return;
                    }
                    return;
                }
                return;
            }
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                int itemCount2 = layoutManager.getItemCount();
                if (itemCount2 <= 0) {
                    return;
                }
                int[] iArrFindLastCompletelyVisibleItemPositions = staggeredGridLayoutManager.findLastCompletelyVisibleItemPositions(null);
                if (itemCount2 == iArrFindLastCompletelyVisibleItemPositions[iArrFindLastCompletelyVisibleItemPositions.length - 1] + 1) {
                    if (AutoLoadRecyclerView.this.f24654a == 1 || AutoLoadRecyclerView.this.f24654a == 2) {
                        AutoLoadRecyclerView.this.m28724d();
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.input.ime.widget.AutoLoadRecyclerView$b */
    public interface InterfaceC7633b {
        /* renamed from: b */
        void mo28665b();
    }

    public AutoLoadRecyclerView(@NonNull Context context) {
        this(context, null);
    }

    public AutoLoadRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m28724d() {
        if (this.f24655b || !this.f24656c) {
            return;
        }
        this.f24655b = true;
        InterfaceC7633b interfaceC7633b = this.f24657d;
        if (interfaceC7633b != null) {
            interfaceC7633b.mo28665b();
        }
    }

    private void init() {
        addOnScrollListener(new C7632a());
    }

    /* renamed from: e */
    public void m28725e(boolean z11) {
        this.f24656c = !z11;
        this.f24655b = false;
    }

    public void setOnLoadMoreListener(InterfaceC7633b interfaceC7633b) {
        this.f24657d = interfaceC7633b;
    }

    public AutoLoadRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f24654a = -1;
        init();
    }
}
