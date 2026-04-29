package com.chaoxing.mobile.conferencesw.view;

import android.content.Context;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.conferencesw.UserStatusData;
import java.util.ArrayList;
import java.util.List;
import p509d9.C32466b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MainMemberView extends RelativeLayout {

    /* renamed from: d */
    public static int f38634d = 5;

    /* renamed from: e */
    public static int f38635e = 2;

    /* renamed from: f */
    public static int f38636f = 9;

    /* renamed from: a */
    public List<UserStatusData> f38637a;

    /* renamed from: b */
    public List<MainMemberItemView> f38638b;

    /* renamed from: c */
    public MainMemberMoreItemView f38639c;

    public MainMemberView(Context context) {
        super(context);
        this.f38638b = new ArrayList();
        m43696e();
    }

    /* renamed from: c */
    public final void m43694c(int moreMember) {
        this.f38639c.setMember(moreMember);
        if (this.f38639c.getParent() != null) {
            ((ViewGroup) this.f38639c.getParent()).removeView(this.f38639c);
        }
        addView(this.f38639c);
    }

    /* renamed from: d */
    public final MainMemberItemView m43695d(UserStatusData statusData) {
        for (MainMemberItemView mainMemberItemView : this.f38638b) {
            if (mainMemberItemView.getUserStatusData() != null && statusData != null && mainMemberItemView.getUserStatusData().equals(statusData)) {
                return mainMemberItemView;
            }
        }
        return null;
    }

    /* renamed from: f */
    public boolean m43697f() {
        List<UserStatusData> list = this.f38637a;
        return list == null || list.isEmpty();
    }

    public void setStatusDatas(List<UserStatusData> statusDatas) {
        int size;
        if (statusDatas == null || statusDatas.isEmpty()) {
            removeAllViews();
            return;
        }
        int size2 = statusDatas.size();
        int i11 = f38636f;
        if (size2 > i11 + 1) {
            this.f38637a = statusDatas.subList(0, i11);
            size = statusDatas.size() - f38636f;
        } else {
            this.f38637a = statusDatas;
            size = 0;
        }
        removeAllViews();
        int size3 = statusDatas.size();
        if (size == 0) {
            m43693b(statusDatas, size);
        } else {
            int i12 = f38636f;
            if (size3 >= i12) {
                size3 = i12;
            }
            m43693b(statusDatas.subList(0, size3), size);
        }
        invalidate();
    }

    /* renamed from: a */
    public final void m43692a(UserStatusData statusData, MainMemberItemView itemView) {
        itemView.setStatusData(statusData);
        if (itemView.getParent() != null) {
            ((ViewGroup) itemView.getParent()).removeView(itemView);
        }
        addView(itemView);
    }

    /* renamed from: b */
    public final void m43693b(List<UserStatusData> statusDatas, int moreMember) {
        MainMemberItemView mainMemberItemView;
        int size = statusDatas.size();
        MainMemberItemView[] mainMemberItemViewArr = new MainMemberItemView[size];
        ArrayList arrayList = new ArrayList(this.f38638b);
        for (int i11 = 0; i11 < size; i11++) {
            MainMemberItemView mainMemberItemViewM43695d = m43695d(statusDatas.get(i11));
            if (mainMemberItemViewM43695d != null) {
                mainMemberItemViewArr[i11] = mainMemberItemViewM43695d;
                arrayList.remove(mainMemberItemViewM43695d);
            }
        }
        for (int i12 = 0; i12 < size; i12++) {
            UserStatusData userStatusData = statusDatas.get(i12);
            MainMemberItemView mainMemberItemView2 = mainMemberItemViewArr[i12];
            if (mainMemberItemView2 != null) {
                m43692a(userStatusData, mainMemberItemView2);
            } else if (!arrayList.isEmpty() && (mainMemberItemView = (MainMemberItemView) arrayList.remove(0)) != null) {
                m43692a(userStatusData, mainMemberItemView);
            }
        }
        if (moreMember > 0) {
            m43694c(moreMember);
        }
    }

    /* renamed from: e */
    public final void m43696e() {
        if (C32466b.m132285f(getContext())) {
            f38634d = 7;
        }
        C6335d.m22919d().m23008u().mo22909i("MainMemberView", "initChild COLUM = " + f38634d);
        f38636f = (f38634d * f38635e) + (-1);
        for (int i11 = 0; i11 < f38634d * f38635e; i11++) {
            this.f38638b.add(new MainMemberItemView(getContext()));
        }
        this.f38639c = new MainMemberMoreItemView(getContext());
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l11, int t11, int r11, int b11) {
        int childCount;
        if (!m43697f() && (childCount = getChildCount()) > 0) {
            Point point = new Point(0, 0);
            int i11 = 0;
            while (true) {
                int iMax = 0;
                while (i11 < childCount) {
                    View childAt = getChildAt(i11);
                    if (i11 % f38634d == 0) {
                        point.x = (getMeasuredWidth() - (childAt.getMeasuredWidth() * Math.min(f38634d, childCount - i11))) / 2;
                    }
                    iMax = Math.max(iMax, childAt.getMeasuredHeight());
                    int i12 = point.x;
                    childAt.layout(i12, point.y, childAt.getMeasuredWidth() + i12, point.y + childAt.getMeasuredHeight());
                    point.x += childAt.getMeasuredWidth();
                    i11++;
                    int i13 = f38634d;
                    if (i11 % i13 != 0 || i11 / i13 <= 0) {
                    }
                }
                return;
                int i14 = point.y + iMax;
                point.y = i14;
                point.y = (int) (i14 + C6514d.m23592a(getContext(), 10.0f));
            }
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        if (m43697f()) {
            setMeasuredDimension(size, 0);
            return;
        }
        int i11 = size / f38634d;
        int childCount = getChildCount();
        int i12 = 0;
        int iM23592a = 0;
        int iMax = 0;
        while (i12 < childCount) {
            View childAt = getChildAt(i12);
            int measuredHeight = childAt.getMeasuredHeight();
            iMax = Math.max(iMax, measuredHeight);
            childAt.measure(View.MeasureSpec.makeMeasureSpec(i11, 1073741824), measuredHeight);
            int i13 = i12 + 1;
            int i14 = f38634d;
            if (i13 % i14 == 0 && i13 / i14 > 0) {
                iM23592a += iMax;
                if (childCount > i13) {
                    iM23592a = (int) (iM23592a + C6514d.m23592a(getContext(), 10.0f));
                }
                iMax = 0;
            } else if (i12 == childCount - 1) {
                iM23592a += iMax;
            }
            i12 = i13;
        }
        setMeasuredDimension(size, iM23592a);
    }

    public MainMemberView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.f38638b = new ArrayList();
        m43696e();
    }

    public MainMemberView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f38638b = new ArrayList();
        m43696e();
    }
}
