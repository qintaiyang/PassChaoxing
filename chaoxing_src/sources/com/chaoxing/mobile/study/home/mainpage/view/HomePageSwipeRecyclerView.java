package com.chaoxing.mobile.study.home.mainpage.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import com.yanzhenjie.recyclerview.SwipeRecyclerView2;
import p992um.InterfaceC40548b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class HomePageSwipeRecyclerView extends SwipeRecyclerView2 {

    /* renamed from: E */
    public int f82196E;

    /* renamed from: F */
    public int f82197F;

    /* renamed from: G */
    public int f82198G;

    /* renamed from: H */
    public int f82199H;

    /* renamed from: I */
    public SwipeRecyclerView.InterfaceC32250h f82200I;

    /* renamed from: J */
    public SwipeRecyclerView.InterfaceC32249g f82201J;

    /* renamed from: K */
    public int f82202K;

    /* renamed from: L */
    public boolean f82203L;

    /* renamed from: M */
    public boolean f82204M;

    /* renamed from: N */
    public boolean f82205N;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.HomePageSwipeRecyclerView$a */
    public class C22308a extends RecyclerView.OnScrollListener {
        public C22308a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            HomePageSwipeRecyclerView.this.f82202K = newState;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int dx2, int dy2) {
            RecyclerView.LayoutManager layoutManager = HomePageSwipeRecyclerView.this.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                int itemCount = layoutManager.getItemCount();
                if (itemCount <= 0) {
                    return;
                }
                int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                if (HomePageSwipeRecyclerView.this.f82203L) {
                    int i11 = iFindLastVisibleItemPosition + 1;
                    if (i11 < itemCount) {
                        HomePageSwipeRecyclerView.this.f82205N = true;
                    } else if (itemCount == i11) {
                        if (HomePageSwipeRecyclerView.this.f82202K == 1 || HomePageSwipeRecyclerView.this.f82202K == 2) {
                            HomePageSwipeRecyclerView.this.m88819J();
                        }
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.HomePageSwipeRecyclerView$b */
    public class C22309b implements SwipeRecyclerView2.InterfaceC32257g {
        public C22309b() {
        }

        @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView2.InterfaceC32257g
        /* renamed from: a */
        public boolean mo88822a(RecyclerView.ViewHolder viewHolder, int adapterPosition) {
            return !(viewHolder instanceof InterfaceC40548b);
        }
    }

    public HomePageSwipeRecyclerView(Context context) {
        this(context, null);
    }

    /* renamed from: K */
    public void m88820K() {
        this.f82203L = true;
        this.f82204M = false;
        this.f82205N = false;
        m131447p(0, "");
        SwipeRecyclerView.InterfaceC32250h interfaceC32250h = this.f82200I;
        if (interfaceC32250h instanceof LoadMoreFooter) {
            ((LoadMoreFooter) interfaceC32250h).m31682d();
        }
    }

    /* renamed from: L */
    public void m88821L(boolean dataEmpty, boolean hasMore) {
        this.f82203L = false;
        this.f82204M = false;
        this.f82205N = false;
        m131448q(dataEmpty, hasMore);
    }

    public HomePageSwipeRecyclerView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: I */
    private void m88818I() {
        addOnScrollListener(new C22308a());
        setOnItemTouchCallback(new C22309b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public void m88819J() {
        if (!this.f82205N || this.f82204M) {
            return;
        }
        this.f82204M = true;
        SwipeRecyclerView.InterfaceC32250h interfaceC32250h = this.f82200I;
        if (interfaceC32250h != null) {
            interfaceC32250h.mo31684f();
        }
        SwipeRecyclerView.InterfaceC32249g interfaceC32249g = this.f82201J;
        if (interfaceC32249g != null) {
            interfaceC32249g.mo26576b();
        }
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView2
    public void setLoadMoreListener(SwipeRecyclerView.InterfaceC32249g listener) {
        this.f82201J = listener;
        super.setLoadMoreListener(listener);
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView2
    public void setLoadMoreView(SwipeRecyclerView.InterfaceC32250h view) {
        this.f82200I = view;
        super.setLoadMoreView(view);
    }

    public HomePageSwipeRecyclerView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f82202K = 0;
        this.f82199H = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        m88818I();
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView2, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent e11) {
        boolean z11;
        boolean zCanScrollHorizontally = getLayoutManager().canScrollHorizontally();
        boolean zCanScrollVertically = getLayoutManager().canScrollVertically();
        int actionMasked = e11.getActionMasked();
        int actionIndex = e11.getActionIndex();
        if (actionMasked != 0) {
            if (actionMasked != 2) {
                if (actionMasked != 5) {
                    return super.onInterceptTouchEvent(e11);
                }
                this.f82196E = e11.getPointerId(actionIndex);
                this.f82197F = (int) (e11.getX(actionIndex) + 0.5f);
                this.f82198G = (int) (e11.getY(actionIndex) + 0.5f);
                return super.onInterceptTouchEvent(e11);
            }
            int iFindPointerIndex = e11.findPointerIndex(this.f82196E);
            if (iFindPointerIndex < 0) {
                return false;
            }
            int x11 = (int) (e11.getX(iFindPointerIndex) + 0.5f);
            int y11 = (int) (e11.getY(iFindPointerIndex) + 0.5f);
            if (getScrollState() != 1) {
                int i11 = x11 - this.f82197F;
                int i12 = y11 - this.f82198G;
                if (zCanScrollHorizontally && Math.abs(i11) > this.f82199H && Math.abs(i11) > Math.abs(i12)) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (zCanScrollVertically && Math.abs(i12) > this.f82199H && Math.abs(i12) > Math.abs(i11)) {
                    z11 = true;
                }
                if (!z11 || !super.onInterceptTouchEvent(e11)) {
                    return false;
                }
                return true;
            }
            return super.onInterceptTouchEvent(e11);
        }
        this.f82196E = e11.getPointerId(0);
        this.f82197F = (int) (e11.getX() + 0.5f);
        this.f82198G = (int) (e11.getY() + 0.5f);
        return super.onInterceptTouchEvent(e11);
    }
}
