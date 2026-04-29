package com.fanzhou.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import com.fanzhou.C25727R;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SearchListView extends SwipeListView {

    /* renamed from: X0 */
    public ViewGroup f100554X0;

    /* renamed from: Y0 */
    public ViewGroup f100555Y0;

    /* renamed from: Z0 */
    public View f100556Z0;

    /* renamed from: a1 */
    public int f100557a1;

    /* renamed from: b1 */
    public int f100558b1;

    /* renamed from: c1 */
    public List<View> f100559c1;

    public SearchListView(Context context) {
        super(context);
        this.f100557a1 = 0;
        this.f100558b1 = 0;
        this.f100559c1 = new ArrayList();
    }

    /* renamed from: O */
    public void m107148O(View header) {
        if (header == null) {
            return;
        }
        this.f100556Z0 = header;
        this.f100555Y0.addView(header);
        m107123g(header);
        int measuredHeight = header.getMeasuredHeight();
        this.f100557a1 = measuredHeight;
        if (this.f100519r) {
            this.f100512k += measuredHeight;
        } else {
            this.f100554X0.setVisibility(8);
            this.f100512k = this.f100557a1;
            addHeaderView(this.f100503b);
        }
        this.f100519r = true;
        this.f100503b.setPadding(0, this.f100512k * (-1), 0, 0);
        this.f100558b1 = 1;
    }

    @Override // android.widget.ListView
    public void addHeaderView(View v11) {
        v11.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
        super.addHeaderView(v11);
        this.f100559c1.add(v11);
    }

    @Override // com.fanzhou.widget.PullToRefreshListView
    /* renamed from: j */
    public void mo107126j() {
        if (this.f100558b1 != 1) {
            super.mo107126j();
            return;
        }
        if (this.f100503b.getPaddingTop() + this.f100512k < this.f100557a1 * 0.5d) {
            super.mo107126j();
            return;
        }
        if (this.f100554X0.getVisibility() == 8 || this.f100515n == 1) {
            this.f100512k -= this.f100557a1;
            this.f100558b1 = 0;
            this.f100555Y0.removeView(this.f100556Z0);
            ArrayList arrayList = new ArrayList();
            for (int size = this.f100559c1.size() - 1; size >= 0; size--) {
                View view = this.f100559c1.get(size);
                arrayList.add(view);
                this.f100559c1.remove(size);
                removeHeaderView(view);
            }
            addHeaderView(this.f100556Z0);
            if (!arrayList.isEmpty()) {
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    addHeaderView((View) arrayList.get(size2));
                }
                arrayList.clear();
            }
        }
        super.mo107126j();
    }

    @Override // com.fanzhou.widget.PullToRefreshListView
    /* renamed from: l */
    public void mo107128l(int left, int top2, int right, int bottom) {
        if (this.f100558b1 == 1 && this.f100554X0.getVisibility() == 8 && top2 > 0) {
            top2 = 0;
        }
        super.mo107128l(left, top2, right, bottom);
    }

    @Override // com.fanzhou.widget.PullToRefreshListView
    /* renamed from: c */
    public void mo107119c() {
        super.mo107119c();
        this.f100519r = true;
    }

    @Override // com.fanzhou.widget.PullToRefreshListView
    /* renamed from: e */
    public void mo107121e(Context context) {
        super.mo107121e(context);
        this.f100554X0 = (ViewGroup) this.f100503b.findViewById(C25727R.id.head_contentLayout);
        this.f100555Y0 = (ViewGroup) this.f100503b.findViewById(C25727R.id.layoutContent);
    }

    @Override // com.fanzhou.widget.SwipeListView, com.fanzhou.widget.PullToRefreshListView, android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent ev2) {
        return super.onTouchEvent(ev2);
    }

    public SearchListView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f100557a1 = 0;
        this.f100558b1 = 0;
        this.f100559c1 = new ArrayList();
    }

    public SearchListView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f100557a1 = 0;
        this.f100558b1 = 0;
        this.f100559c1 = new ArrayList();
    }
}
