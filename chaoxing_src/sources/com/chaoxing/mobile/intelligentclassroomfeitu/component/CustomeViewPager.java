package com.chaoxing.mobile.intelligentclassroomfeitu.component;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.viewpager.widget.ViewPager;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CustomeViewPager extends ViewPager {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.component.CustomeViewPager$a */
    public class C16234a extends Scroller {
        @Override // android.widget.Scroller
        public void startScroll(int startX, int startY, int dx2, int dy2, int duration) {
            super.startScroll(startX, startY, dx2, dy2, 0);
        }

        public C16234a(Context context) {
            super(context, new DecelerateInterpolator());
        }
    }

    public CustomeViewPager(Context context) {
        super(context);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int item, boolean smoothScroll) throws Resources.NotFoundException {
        super.setCurrentItem(item, smoothScroll);
    }

    public CustomeViewPager(Context context, AttributeSet attrs) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super(context, attrs);
        m62805q();
    }

    /* renamed from: q */
    public final void m62805q() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Field declaredField = ViewPager.class.getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            declaredField.set(this, new C16234a(getContext()));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int item) throws Resources.NotFoundException {
        super.setCurrentItem(item, false);
    }
}
