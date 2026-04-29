package com.chaoxing.mobile.office.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.mobile.office.attendance.statistics.DailyPunchPersonFragment;
import com.chaoxing.mobile.office.attendance.statistics.DailyPunchRecordFragment;
import com.chaoxing.mobile.office.attendance.statistics.FragmentAdapter;
import com.chaoxing.mobile.office.utils.C20086d1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CustomCoordinatorLayout extends CoordinatorLayout {

    /* renamed from: a */
    public Fragment f74048a;

    /* renamed from: b */
    public ViewPager f74049b;

    public CustomCoordinatorLayout(Context context) {
        this(context, null);
    }

    public CustomCoordinatorLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: b */
    public final boolean m79651b(MotionEvent ev2) {
        if (C20086d1.m79258a(this.f74048a)) {
            m79650a(this.f74049b);
        }
        if (C20086d1.m79258a(this.f74048a)) {
            return super.dispatchTouchEvent(ev2);
        }
        Fragment fragment = this.f74048a;
        return fragment instanceof DailyPunchRecordFragment ? ((DailyPunchRecordFragment) fragment).m78527C9() : fragment instanceof DailyPunchPersonFragment ? ((DailyPunchPersonFragment) fragment).m78497E9() : super.dispatchTouchEvent(ev2);
    }

    public CustomCoordinatorLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    /* renamed from: a */
    public final void m79650a(ViewPager viewPager) {
        if (C20086d1.m79259b(viewPager) && C20086d1.m79259b((FragmentAdapter) viewPager.getAdapter())) {
            this.f74048a = ((FragmentAdapter) viewPager.getAdapter()).getItem(viewPager.getCurrentItem());
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        ViewPager viewPager = (ViewPager) getChildAt(1);
        this.f74049b = viewPager;
        m79650a(viewPager);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        if (m79651b(ev2)) {
            return false;
        }
        return super.onInterceptTouchEvent(ev2);
    }
}
