package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AbsListView;
import android.widget.ListView;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import dk.C32609g;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class FloatListRelativeLayout extends RelativeLayout {

    /* renamed from: a */
    public View f68411a;

    /* renamed from: b */
    public View f68412b;

    /* renamed from: c */
    public int f68413c;

    /* renamed from: d */
    public ListView f68414d;

    /* renamed from: e */
    public RecyclerView f68415e;

    public FloatListRelativeLayout(Context context) {
        super(context);
    }

    public FloatListRelativeLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    /* renamed from: a */
    public void m74167a() {
        if (this.f68411a != null) {
            if (this.f68414d != null) {
                int top2 = this.f68412b.getTop();
                if (this.f68414d.getFirstVisiblePosition() > 1) {
                    top2 = 0;
                    this.f68411a.layout(0, top2, getWidth(), this.f68413c + top2);
                } else {
                    int visibility = this.f68412b.getVisibility();
                    if (top2 <= 0 || visibility != 0) {
                        if (this.f68411a.getTop() == 0) {
                            return;
                        }
                        top2 = 0;
                    }
                    this.f68411a.layout(0, top2, getWidth(), this.f68413c + top2);
                }
            }
            if (this.f68415e != null) {
                int top3 = this.f68412b.getTop();
                RecyclerView.LayoutManager layoutManager = this.f68415e.getLayoutManager();
                if (layoutManager == null || !(layoutManager instanceof LinearLayoutManager)) {
                    return;
                }
                if (((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition() > 1) {
                    top3 = 0;
                } else {
                    int visibility2 = this.f68412b.getVisibility();
                    if (top3 <= 0 || visibility2 != 0) {
                        if (this.f68411a.getTop() == 0) {
                            return;
                        }
                        top3 = 0;
                    }
                }
                this.f68411a.layout(0, top3, getWidth(), this.f68413c + top3);
            }
        }
    }

    public void setFloatHeight(int floatHeight) {
        this.f68413c = floatHeight;
        View view = new View(getContext());
        this.f68412b = view;
        view.setBackgroundColor(-1);
        if (this.f68414d != null) {
            this.f68412b.setLayoutParams(new AbsListView.LayoutParams(-1, floatHeight));
            this.f68414d.addHeaderView(this.f68412b);
        }
    }

    public void setFloatView(View floatView) {
        this.f68411a = floatView;
        addView(floatView);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBus.getDefault().register(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBus.getDefault().unregister(this);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt instanceof ListView) {
                this.f68414d = (ListView) childAt;
                return;
            } else {
                if (childAt instanceof RecyclerView) {
                    this.f68415e = (RecyclerView) childAt;
                    return;
                }
            }
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l11, int t11, int r11, int b11) {
        super.onLayout(changed, l11, t11, r11, b11);
        m74167a();
    }

    @Subscribe
    public void onScrollListView(C32609g event) {
        if (event.m132559a() == getContext()) {
            requestLayout();
        }
    }
}
