package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AdjustVIewpager extends ViewPager {

    /* renamed from: a */
    public int f42377a;

    /* renamed from: b */
    public int f42378b;

    /* renamed from: c */
    public int f42379c;

    /* renamed from: d */
    public int f42380d;

    /* renamed from: e */
    public InterfaceC12322a f42381e;

    /* renamed from: f */
    public int f42382f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.AdjustVIewpager$a */
    public interface InterfaceC12322a {
        /* renamed from: a */
        boolean m47651a();

        /* renamed from: b */
        boolean m47652b();

        void onClick();
    }

    public AdjustVIewpager(Context context) {
        super(context);
        this.f42377a = 0;
        this.f42378b = 0;
        this.f42379c = 0;
        this.f42380d = 0;
        this.f42382f = 0;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        if (this.f42382f == 0 && event.getAction() == 0) {
            return true;
        }
        return super.onInterceptTouchEvent(event);
    }

    /* renamed from: q */
    public final boolean m47650q() throws Resources.NotFoundException {
        if (this.f42381e == null) {
            return true;
        }
        int i11 = this.f42377a - this.f42378b;
        int i12 = this.f42380d - this.f42379c;
        this.f42377a = 0;
        this.f42378b = 0;
        this.f42379c = 0;
        this.f42380d = 0;
        int currentItem = getCurrentItem();
        int count = getAdapter().getCount();
        if (i11 < -100) {
            if (this.f42381e.m47652b() && currentItem > 0) {
                setCurrentItem(currentItem - 1);
                return true;
            }
        } else if (i11 > 100) {
            if (this.f42381e.m47651a() && currentItem < count) {
                setCurrentItem(currentItem + 1);
                return true;
            }
        } else if (Math.abs(i12) <= 100 && i11 > -10 && i11 < 10) {
            this.f42381e.onClick();
        }
        return false;
    }

    public void setOnMotionToNextPageListener(InterfaceC12322a onMotionToNextPageListener) {
        this.f42381e = onMotionToNextPageListener;
    }

    public void setSmallWindow(int smallWindow) {
        this.f42382f = smallWindow;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    return false;
                }
            } else {
                this.f42378b = (int) event.getX();
                this.f42379c = (int) event.getY();
                if (this.f42382f == 1) {
                    return false;
                }
                return m47650q();
            }
        } else {
            this.f42377a = (int) event.getX();
            this.f42380d = (int) event.getY();
        }
        if (this.f42382f == 1) {
            return false;
        }
        return true;
    }

    public AdjustVIewpager(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f42377a = 0;
        this.f42378b = 0;
        this.f42379c = 0;
        this.f42380d = 0;
        this.f42382f = 0;
    }
}
