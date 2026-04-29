package com.chaoxing.mobile.study.home.record.commonuse;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.lang.reflect.Field;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ViewPager2Wrapper extends FrameLayout {

    /* renamed from: a */
    public ViewPager2 f83621a;

    /* renamed from: b */
    public RecyclerView.LayoutManager f83622b;

    /* renamed from: c */
    public int f83623c;

    /* renamed from: d */
    public final HashMap<Integer, Integer> f83624d;

    /* renamed from: e */
    public ViewPager2.OnPageChangeCallback f83625e;

    /* renamed from: f */
    public final ViewPager2.OnPageChangeCallback f83626f;

    /* renamed from: g */
    public int f83627g;

    /* renamed from: h */
    public int f83628h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.record.commonuse.ViewPager2Wrapper$a */
    public class C22635a extends ViewPager2.OnPageChangeCallback {
        public C22635a() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrollStateChanged(int state) {
            if (state == 0) {
                ViewPager2Wrapper viewPager2Wrapper = ViewPager2Wrapper.this;
                viewPager2Wrapper.f83623c = viewPager2Wrapper.f83621a.getCurrentItem();
            }
            if (ViewPager2Wrapper.this.f83625e != null) {
                ViewPager2Wrapper.this.f83625e.onPageScrollStateChanged(state);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            int i11 = position >= ViewPager2Wrapper.this.f83623c ? position : position + 1;
            int i12 = position >= ViewPager2Wrapper.this.f83623c ? position + 1 : position;
            ViewPager2Wrapper.this.setViewPagerHeight((int) (ViewPager2Wrapper.this.m90599g(i11) + ((ViewPager2Wrapper.this.m90599g(i12) - r0) * (position >= ViewPager2Wrapper.this.f83623c ? positionOffset : 1.0f - positionOffset))));
            if (ViewPager2Wrapper.this.f83625e != null) {
                ViewPager2Wrapper.this.f83625e.onPageScrolled(position, positionOffset, positionOffsetPixels);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int position) {
            if (ViewPager2Wrapper.this.f83625e != null) {
                ViewPager2Wrapper.this.f83625e.onPageSelected(position);
            }
        }
    }

    public ViewPager2Wrapper(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: i */
    public final void m90601i(int endX, int disX, int disY) {
        if (disX <= disY) {
            if (disY > disX) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
        } else {
            int currentItem = this.f83621a.getCurrentItem();
            if (currentItem != 0 || endX - this.f83627g <= 0) {
                getParent().requestDisallowInterceptTouchEvent(!(this.f83621a.getAdapter() == null || currentItem == this.f83621a.getAdapter().getItemCount() - 1) || endX - this.f83627g >= 0);
            } else {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
    }

    /* renamed from: k */
    public void m90603k() {
        this.f83623c = 0;
        this.f83624d.clear();
    }

    public ViewPager2Wrapper(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: g */
    public final int m90599g(int position) {
        Integer numValueOf = this.f83624d.get(Integer.valueOf(position));
        if (numValueOf == null || numValueOf.intValue() == 0) {
            View viewFindViewByPosition = this.f83622b.findViewByPosition(position);
            if (viewFindViewByPosition != null) {
                viewFindViewByPosition.measure(0, 0);
                numValueOf = Integer.valueOf(viewFindViewByPosition.getMeasuredHeight());
                this.f83624d.put(Integer.valueOf(position), numValueOf);
            } else {
                numValueOf = 0;
            }
        }
        return numValueOf.intValue();
    }

    /* renamed from: h */
    public final void m90600h() throws NoSuchFieldException, SecurityException {
        ViewPager2 viewPager2 = new ViewPager2(getContext());
        this.f83621a = viewPager2;
        viewPager2.setOverScrollMode(2);
        this.f83621a.setHorizontalScrollBarEnabled(false);
        this.f83621a.setVerticalScrollBarEnabled(false);
        addView(this.f83621a, new FrameLayout.LayoutParams(-1, -2));
        try {
            Field declaredField = ViewPager2.class.getDeclaredField("mRecyclerView");
            declaredField.setAccessible(true);
            RecyclerView recyclerView = (RecyclerView) declaredField.get(this.f83621a);
            recyclerView.setNestedScrollingEnabled(false);
            this.f83622b = recyclerView.getLayoutManager();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        this.f83621a.setOffscreenPageLimit(1);
        this.f83621a.registerOnPageChangeCallback(this.f83626f);
    }

    /* renamed from: j */
    public void m90602j(@NonNull ViewPager2.OnPageChangeCallback callback) {
        this.f83625e = callback;
    }

    /* renamed from: l */
    public void m90604l(int item, boolean smoothScroll) {
        this.f83621a.setCurrentItem(item, smoothScroll);
    }

    /* renamed from: m */
    public void m90605m(final int item, final boolean smoothScroll, long delay) {
        postDelayed(new Runnable() { // from class: go.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f127963a.m90604l(item, smoothScroll);
            }
        }, delay);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        if (!this.f83621a.isUserInputEnabled() || (this.f83621a.getAdapter() != null && this.f83621a.getAdapter().getItemCount() <= 1)) {
            return super.onInterceptTouchEvent(ev2);
        }
        int action = ev2.getAction();
        if (action == 0) {
            this.f83627g = (int) ev2.getX();
            this.f83628h = (int) ev2.getY();
            getParent().requestDisallowInterceptTouchEvent(false);
        } else if (action == 1) {
            getParent().requestDisallowInterceptTouchEvent(false);
        } else if (action == 2) {
            int x11 = (int) ev2.getX();
            int y11 = (int) ev2.getY();
            int iAbs = Math.abs(x11 - this.f83627g);
            int iAbs2 = Math.abs(y11 - this.f83628h);
            if (this.f83621a.getOrientation() == 0) {
                m90601i(x11, iAbs, iAbs2);
            }
        } else if (action == 3) {
        }
        return super.onInterceptTouchEvent(ev2);
    }

    public void setAdapter(RecyclerView.Adapter<RecyclerView.ViewHolder> adapter) {
        this.f83621a.setAdapter(adapter);
    }

    public void setUserInputEnabled(boolean enabled) {
        this.f83621a.setUserInputEnabled(enabled);
    }

    public void setViewPagerHeight(int height) {
        ViewGroup.LayoutParams layoutParams = this.f83621a.getLayoutParams();
        if (layoutParams != null) {
            if (height == -2 || height == -1) {
                layoutParams.height = height;
                this.f83621a.setLayoutParams(layoutParams);
            } else if (height != this.f83621a.getMeasuredHeight()) {
                layoutParams.height = height;
                this.f83621a.setLayoutParams(layoutParams);
            }
        }
    }

    public ViewPager2Wrapper(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) throws NoSuchFieldException, SecurityException {
        super(context, attrs, defStyleAttr);
        this.f83624d = new HashMap<>();
        this.f83626f = new C22635a();
        m90600h();
    }
}
