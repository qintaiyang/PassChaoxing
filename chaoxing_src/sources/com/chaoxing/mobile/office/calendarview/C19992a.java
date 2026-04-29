package com.chaoxing.mobile.office.calendarview;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.log.C6335d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.calendarview.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public final class C19992a extends LinearLayoutManager implements RecyclerView.OnChildAttachStateChangeListener {

    /* renamed from: e */
    public static final String f73545e = "a";

    /* renamed from: a */
    public final PagerSnapHelper f73546a;

    /* renamed from: b */
    public boolean f73547b;

    /* renamed from: c */
    public boolean f73548c;

    /* renamed from: d */
    public a f73549d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.calendarview.a$a */
    public interface a {
        /* renamed from: a */
        void mo79065a(BaseCalendarView view, int count, int position, boolean isFirst, boolean isLast);
    }

    /* renamed from: n */
    public void m79064n(a listener) {
        this.f73549d = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onScrollStateChanged(int state) {
        if (state == 0 && this.f73549d != null) {
            View viewFindSnapView = this.f73546a.findSnapView(this);
            if (viewFindSnapView instanceof BaseCalendarView) {
                int position = getPosition(viewFindSnapView);
                int itemCount = getItemCount();
                if (position == 0) {
                    if (this.f73548c) {
                        return;
                    }
                    this.f73548c = true;
                    this.f73547b = false;
                } else if (position + 1 != itemCount) {
                    this.f73547b = false;
                    this.f73548c = false;
                } else {
                    if (this.f73547b) {
                        return;
                    }
                    this.f73547b = true;
                    this.f73548c = false;
                }
                this.f73549d.mo79065a((BaseCalendarView) viewFindSnapView, itemCount, position, this.f73548c, this.f73547b);
            }
        }
    }

    public C19992a(Context context, int orientation, boolean reverseLayout) {
        super(context, orientation, reverseLayout);
        this.f73546a = new PagerSnapHelper();
        this.f73547b = false;
        this.f73548c = false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView view) throws IllegalStateException {
        super.onAttachedToWindow(view);
        this.f73546a.attachToRecyclerView(view);
        view.addOnChildAttachStateChangeListener(this);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView view, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(view, recycler);
        view.removeOnChildAttachStateChangeListener(this);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f73545e, (String) null, e11);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        if (this.f73549d != null) {
            View viewFindSnapView = this.f73546a.findSnapView(this);
            if (viewFindSnapView instanceof BaseCalendarView) {
                int position = getPosition(viewFindSnapView);
                int itemCount = getItemCount();
                if (position == 0) {
                    this.f73548c = true;
                    this.f73547b = false;
                } else if (position + 1 == itemCount) {
                    this.f73547b = true;
                    this.f73548c = false;
                } else {
                    this.f73547b = false;
                    this.f73548c = false;
                }
                View viewFindSnapView2 = this.f73546a.findSnapView(this);
                if (viewFindSnapView2 != null) {
                    this.f73549d.mo79065a((BaseCalendarView) viewFindSnapView, itemCount, getPosition(viewFindSnapView2), this.f73548c, this.f73547b);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int dx2, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return super.scrollHorizontallyBy(dx2, recycler, state);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int dy2, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return super.scrollVerticallyBy(dy2, recycler, state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
    public void onChildViewAttachedToWindow(View view) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
    public void onChildViewDetachedFromWindow(View view) {
    }
}
