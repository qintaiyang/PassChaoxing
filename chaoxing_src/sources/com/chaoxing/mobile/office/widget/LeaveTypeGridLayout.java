package com.chaoxing.mobile.office.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.bean.LeaveTypeBean;
import com.chaoxing.mobile.util.C22766f;
import java.util.List;
import pk.C39059t0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LeaveTypeGridLayout extends LinearLayout {

    /* renamed from: a */
    public final int f74143a;

    /* renamed from: b */
    public int f74144b;

    /* renamed from: c */
    public int f74145c;

    /* renamed from: d */
    public int f74146d;

    /* renamed from: e */
    public int f74147e;

    public LeaveTypeGridLayout(Context context) {
        this(context, null);
    }

    public LeaveTypeGridLayout(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: c */
    public LeaveTypeGridLayout m79740c(int column) {
        this.f74145c = column;
        return this;
    }

    public LeaveTypeGridLayout(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f74143a = 41;
        m79738a(attrs);
    }

    /* renamed from: a */
    public final void m79738a(AttributeSet attributeSet) {
        this.f74144b = (int) (getResources().getDisplayMetrics().density * 41.0f);
    }

    /* renamed from: b */
    public final void m79739b(int widthMeasureSpec, int heightMeasureSpec) {
        int i11;
        int i12;
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        measureChildren(View.MeasureSpec.makeMeasureSpec(size, 0), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(heightMeasureSpec), 0));
        int childCount = getChildCount();
        if (childCount > 0) {
            int i13 = this.f74145c;
            if (childCount % i13 == 0) {
                i11 = childCount / i13;
            } else {
                i11 = (childCount + i13) / i13;
            }
            if (mode == Integer.MIN_VALUE) {
                for (int i14 = 0; i14 < childCount; i14++) {
                    this.f74146d = Math.max(this.f74146d, getChildAt(i14).getMeasuredWidth());
                }
            } else if (mode == 1073741824) {
                this.f74146d = (size - ((i13 - 1) * 41)) / i13;
            }
            for (int i15 = 0; i15 < childCount; i15++) {
                this.f74147e = Math.max(this.f74147e, getChildAt(i15).getMeasuredHeight());
            }
            for (int i16 = 0; i16 < childCount; i16++) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i16).getLayoutParams();
                int i17 = this.f74145c;
                layoutParams.leftMargin = (i16 % i17) * (this.f74146d + 41);
                layoutParams.topMargin = (i16 / i17) * (this.f74147e + this.f74144b);
            }
            int i18 = this.f74145c;
            if (childCount < i18) {
                i12 = (this.f74146d * childCount) + ((childCount - 1) * 41);
            } else {
                i12 = ((i18 - 1) * 41) + (this.f74146d * i18);
            }
            int i19 = (this.f74147e * i11) + ((i11 - 1) * this.f74144b);
            if (mode == Integer.MIN_VALUE) {
                size = i12;
            }
            setMeasuredDimension(size, i19);
        }
    }

    /* renamed from: d */
    public void m79741d(List<LeaveTypeBean> dataList, int type) {
        removeAllViews();
        if (C22766f.m91330a(dataList)) {
            return;
        }
        for (int i11 = 0; i11 < dataList.size(); i11++) {
            LeaveTypeBean leaveTypeBean = dataList.get(i11);
            View viewInflate = View.inflate(getContext(), C8207R.layout.item_leave_type_info, null);
            TextView textView = (TextView) viewInflate.findViewById(C8207R.id.typeTv);
            TextView textView2 = (TextView) viewInflate.findViewById(C8207R.id.numberTv);
            textView2.setTextColor(C39059t0.m159051b(leaveTypeBean.getTname()));
            textView.setText(leaveTypeBean.getTname());
            if (type == 0) {
                textView2.setText(String.valueOf(leaveTypeBean.getNumber()));
            } else if (type == 1) {
                textView2.setText(String.valueOf(leaveTypeBean.getDuration()));
            }
            addView(viewInflate);
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l11, int t11, int r11, int b11) {
        super.onLayout(changed, l11, t11, r11, b11);
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            int i12 = layoutParams.leftMargin;
            int i13 = layoutParams.topMargin;
            childAt.layout(i12, i13, this.f74146d + i12, this.f74147e + i13);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        m79739b(widthMeasureSpec, heightMeasureSpec);
    }
}
