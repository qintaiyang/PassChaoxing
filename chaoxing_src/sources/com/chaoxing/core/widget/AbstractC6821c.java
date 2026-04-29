package com.chaoxing.core.widget;

import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.core.widget.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractC6821c extends BaseAdapter implements AbsListView.OnScrollListener {

    /* renamed from: a */
    public int f21233a;

    /* renamed from: b */
    public int f21234b;

    /* renamed from: c */
    public boolean f21235c = true;

    /* renamed from: a */
    public abstract ViewGroup m24976a();

    /* renamed from: b */
    public abstract View m24977b(int position, View convertView, ViewGroup tray);

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView view, int scrollState) {
        if (scrollState == 2) {
            this.f21235c = false;
        } else {
            this.f21235c = true;
            m24979d(view, this.f21233a, this.f21234b);
        }
    }

    @Override // android.widget.Adapter
    public final View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = m24976a();
        }
        boolean z11 = this.f21235c;
        ViewGroup viewGroup = (ViewGroup) convertView;
        View childAt = viewGroup.getChildAt(0);
        if (z11) {
            if (childAt != null) {
                View viewM24977b = m24977b(position, childAt, viewGroup);
                if (viewM24977b == null) {
                    if (childAt.getVisibility() != 8) {
                        childAt.setVisibility(8);
                        return convertView;
                    }
                } else {
                    if (childAt != viewM24977b) {
                        viewGroup.addView(viewM24977b, 0);
                        return convertView;
                    }
                    if (childAt.getVisibility() != 0) {
                        childAt.setVisibility(0);
                        return convertView;
                    }
                }
            } else {
                View viewM24977b2 = m24977b(position, null, viewGroup);
                if (viewM24977b2 != null) {
                    viewGroup.addView(viewM24977b2);
                    return convertView;
                }
            }
        } else if (childAt != null && childAt.getVisibility() != 8) {
            childAt.setVisibility(8);
        }
        return convertView;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        this.f21233a = firstVisibleItem;
        this.f21234b = visibleItemCount;
    }

    public AbstractC6821c() {
        this.f21234b = -1;
        this.f21234b = getCount();
    }

    /* renamed from: d */
    public void m24979d(AbsListView list, int firstVisibleItem, int visibleItemCount) {
        int firstVisiblePosition = list.getFirstVisiblePosition();
        int childCount = list.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            ViewGroup viewGroup = (ViewGroup) list.getChildAt(i11);
            View childAt = viewGroup.getChildAt(0);
            if (childAt != null) {
                View viewM24977b = m24977b(firstVisiblePosition + i11, childAt, viewGroup);
                if (viewM24977b == null) {
                    if (childAt.getVisibility() != 8) {
                        childAt.setVisibility(8);
                    }
                } else if (childAt != viewM24977b) {
                    viewGroup.addView(viewM24977b, 0);
                } else if (childAt.getVisibility() != 0) {
                    childAt.setVisibility(0);
                }
            } else {
                View viewM24977b2 = m24977b(firstVisiblePosition + i11, null, viewGroup);
                if (viewM24977b2 != null) {
                    viewGroup.addView(viewM24977b2);
                }
            }
        }
        m24978c(firstVisibleItem, visibleItemCount);
    }

    /* renamed from: c */
    public void m24978c(int firstVisibleItem, int visibleItemCount) {
    }
}
