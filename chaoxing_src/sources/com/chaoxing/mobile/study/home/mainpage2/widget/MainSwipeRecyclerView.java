package com.chaoxing.mobile.study.home.mainpage2.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import com.yanzhenjie.recyclerview.SwipeRecyclerView2;
import p992um.InterfaceC40548b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainSwipeRecyclerView extends SwipeRecyclerView2 {

    /* renamed from: E */
    public SwipeRecyclerView.InterfaceC32250h f83372E;

    /* renamed from: F */
    public SwipeRecyclerView.InterfaceC32249g f83373F;

    /* renamed from: G */
    public int f83374G;

    /* renamed from: H */
    public boolean f83375H;

    /* renamed from: I */
    public boolean f83376I;

    /* renamed from: J */
    public boolean f83377J;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.widget.MainSwipeRecyclerView$a */
    public class C22579a implements SwipeRecyclerView2.InterfaceC32257g {
        public C22579a() {
        }

        @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView2.InterfaceC32257g
        /* renamed from: a */
        public boolean mo88822a(RecyclerView.ViewHolder viewHolder, int adapterPosition) {
            return !(viewHolder instanceof InterfaceC40548b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.widget.MainSwipeRecyclerView$b */
    public class C22580b extends RecyclerView.OnScrollListener {
        public C22580b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            MainSwipeRecyclerView.this.f83374G = newState;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int dx2, int dy2) {
            RecyclerView.LayoutManager layoutManager = MainSwipeRecyclerView.this.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                int itemCount = layoutManager.getItemCount();
                if (itemCount <= 0) {
                    return;
                }
                int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                if (MainSwipeRecyclerView.this.f83375H) {
                    int i11 = iFindLastVisibleItemPosition + 1;
                    if (i11 < itemCount) {
                        MainSwipeRecyclerView.this.f83377J = true;
                    } else if (itemCount == i11) {
                        if (MainSwipeRecyclerView.this.f83374G == 1 || MainSwipeRecyclerView.this.f83374G == 2) {
                            MainSwipeRecyclerView.this.m90301J();
                        }
                    }
                }
            }
        }
    }

    public MainSwipeRecyclerView(Context context) {
        this(context, null);
    }

    /* renamed from: K */
    public void m90302K() {
        this.f83375H = true;
        this.f83376I = false;
        this.f83377J = false;
        m131447p(0, "");
        SwipeRecyclerView.InterfaceC32250h interfaceC32250h = this.f83372E;
        if (interfaceC32250h instanceof LoadMoreFooter) {
            ((LoadMoreFooter) interfaceC32250h).m31682d();
        }
    }

    /* renamed from: L */
    public void m90303L(boolean dataEmpty, boolean hasMore) {
        this.f83375H = false;
        this.f83376I = false;
        this.f83377J = false;
        m131448q(dataEmpty, hasMore);
    }

    public MainSwipeRecyclerView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: I */
    private void m90300I() {
        setOnItemTouchCallback(new C22579a());
        addOnScrollListener(new C22580b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public void m90301J() {
        if (!this.f83377J || this.f83376I) {
            return;
        }
        this.f83376I = true;
        SwipeRecyclerView.InterfaceC32250h interfaceC32250h = this.f83372E;
        if (interfaceC32250h != null) {
            interfaceC32250h.mo31684f();
        }
        SwipeRecyclerView.InterfaceC32249g interfaceC32249g = this.f83373F;
        if (interfaceC32249g != null) {
            interfaceC32249g.mo26576b();
        }
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView2
    public void setLoadMoreListener(SwipeRecyclerView.InterfaceC32249g listener) {
        this.f83373F = listener;
        super.setLoadMoreListener(listener);
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView2
    public void setLoadMoreView(SwipeRecyclerView.InterfaceC32250h view) {
        this.f83372E = view;
        super.setLoadMoreView(view);
    }

    public MainSwipeRecyclerView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f83374G = 0;
        m90300I();
    }

    /* renamed from: M */
    public void m90304M() {
        RecyclerView.ItemAnimator itemAnimator = getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.setAddDuration(0L);
            itemAnimator.setChangeDuration(0L);
            itemAnimator.setMoveDuration(0L);
            itemAnimator.setRemoveDuration(0L);
            if (itemAnimator instanceof SimpleItemAnimator) {
                ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
            }
        }
    }
}
