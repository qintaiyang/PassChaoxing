package com.chaoxing.reader.pdz.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import androidx.recyclerview.widget.SnapHelper;
import com.chaoxing.reader.pdz.online.ScrollLimitLayoutManager;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p1131yq.C41755b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PageRecyclerView extends RecyclerView {

    /* renamed from: a */
    public ScrollLimitLayoutManager f89450a;

    /* renamed from: b */
    public SnapHelper f89451b;

    /* renamed from: c */
    public C41755b f89452c;

    /* renamed from: d */
    public boolean f89453d;

    /* renamed from: e */
    public float f89454e;

    /* renamed from: f */
    public float f89455f;

    /* renamed from: g */
    public InterfaceC23857a f89456g;

    /* renamed from: h */
    public final RunnableC23858b f89457h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.widget.PageRecyclerView$a */
    public interface InterfaceC23857a {
        /* renamed from: a */
        void mo96414a(boolean isLeftScroll);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.pdz.widget.PageRecyclerView$b */
    public class RunnableC23858b implements Runnable {
        boolean leftScroll;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC23858b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (PageRecyclerView.this.f89456g != null) {
                PageRecyclerView.this.f89456g.mo96414a(this.leftScroll);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public PageRecyclerView(Context context) {
        this(context, null);
    }

    public void setPageLayoutManager(int orientation) {
        if (orientation == 1) {
            m96740d();
        } else {
            m96742f();
        }
    }

    public PageRecyclerView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: b */
    public boolean m96738b() {
        return this.f89453d;
    }

    /* renamed from: c */
    public final void m96739c(boolean isLeftScroll) {
        removeCallbacks(this.f89457h);
        RunnableC23858b runnableC23858b = this.f89457h;
        runnableC23858b.leftScroll = isLeftScroll;
        postDelayed(runnableC23858b, 50L);
    }

    /* renamed from: d */
    public final void m96740d() throws IllegalStateException {
        if (this.f89451b == null) {
            this.f89451b = new PagerSnapHelper();
        }
        this.f89451b.attachToRecyclerView(this);
        ScrollLimitLayoutManager scrollLimitLayoutManager = new ScrollLimitLayoutManager(getContext(), 0, false);
        this.f89450a = scrollLimitLayoutManager;
        scrollLimitLayoutManager.m96586n(this.f89453d);
        super.setLayoutManager(this.f89450a);
    }

    /* renamed from: f */
    public final void m96742f() throws IllegalStateException {
        SnapHelper snapHelper = this.f89451b;
        if (snapHelper != null) {
            snapHelper.attachToRecyclerView(null);
        }
        ScrollLimitLayoutManager scrollLimitLayoutManager = new ScrollLimitLayoutManager(getContext(), 1, false);
        this.f89450a = scrollLimitLayoutManager;
        scrollLimitLayoutManager.m96586n(this.f89453d);
        super.setLayoutManager(this.f89450a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent e11) {
        C41755b c41755b = this.f89452c;
        if (c41755b != null && c41755b.m168855d()) {
            return false;
        }
        int action = e11.getAction();
        if (action == 0) {
            this.f89454e = e11.getX();
            this.f89455f = e11.getY();
        } else if (action == 2) {
            float x11 = e11.getX() - this.f89454e;
            float y11 = e11.getY() - this.f89455f;
            if (!this.f89453d && Math.abs(x11) > Math.abs(y11)) {
                m96739c(x11 > 0.0f);
            }
        }
        return super.onInterceptTouchEvent(e11);
    }

    public void setCanScroll(boolean canScroll) {
        this.f89453d = canScroll;
        ScrollLimitLayoutManager scrollLimitLayoutManager = this.f89450a;
        if (scrollLimitLayoutManager != null) {
            scrollLimitLayoutManager.m96586n(canScroll);
        }
    }

    public void setConfig(C41755b config) {
        this.f89452c = config;
    }

    public void setPageScrollCallback(InterfaceC23857a callback) {
        this.f89456g = callback;
    }

    public PageRecyclerView(Context context, @Nullable AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f89453d = true;
        this.f89457h = new RunnableC23858b();
    }

    /* renamed from: e */
    public void m96741e() {
        RecyclerView.ItemAnimator itemAnimator = getItemAnimator();
        itemAnimator.setAddDuration(0L);
        itemAnimator.setChangeDuration(0L);
        itemAnimator.setMoveDuration(0L);
        itemAnimator.setRemoveDuration(0L);
        if (itemAnimator instanceof SimpleItemAnimator) {
            ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
        }
    }
}
