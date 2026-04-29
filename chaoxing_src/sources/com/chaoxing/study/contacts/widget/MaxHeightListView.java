package com.chaoxing.study.contacts.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ListView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MaxHeightListView extends ListView {

    /* renamed from: a */
    public int f93276a;

    public MaxHeightListView(Context context) {
        super(context);
        m100288a();
    }

    public void setMaxHeight(int mMaxHeight) {
        this.f93276a = mMaxHeight;
    }

    public MaxHeightListView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m100288a();
    }

    /* renamed from: a */
    public final void m100288a() {
        this.f93276a = (int) C6514d.m23592a(getContext(), 360.0f);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int mode = View.MeasureSpec.getMode(heightMeasureSpec);
        int size = View.MeasureSpec.getSize(heightMeasureSpec);
        C6335d.m22919d().mo22905d("MaxHeightListView", "onMeasure heightSize is " + size + " | mMaxHeight is " + this.f93276a);
        if (mode == 1073741824) {
            C6335d.m22919d().mo22905d("MaxHeightListView", "heightMode == View.MeasureSpec.EXACTLY");
            int i11 = this.f93276a;
            if (size > i11) {
                size = i11;
            }
        }
        if (mode == 0) {
            C6335d.m22919d().mo22905d("MaxHeightListView", "heightMode == View.MeasureSpec.UNSPECIFIED");
            int i12 = this.f93276a;
            if (size > i12) {
                size = i12;
            }
        }
        if (mode == Integer.MIN_VALUE) {
            C6335d.m22919d().mo22905d("MaxHeightListView", "heightMode == View.MeasureSpec.AT_MOST");
            int i13 = this.f93276a;
            if (size > i13) {
                size = i13;
            }
        }
        super.onMeasure(widthMeasureSpec, View.MeasureSpec.makeMeasureSpec(size, mode));
    }
}
