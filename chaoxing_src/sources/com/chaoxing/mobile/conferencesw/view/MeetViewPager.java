package com.chaoxing.mobile.conferencesw.view;

import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MeetViewPager extends ViewPager {

    /* renamed from: a */
    public int f38767a;

    /* renamed from: b */
    public int f38768b;

    /* renamed from: c */
    public InterfaceC11395a f38769c;

    /* renamed from: d */
    public long f38770d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.MeetViewPager$a */
    public interface InterfaceC11395a {
        /* renamed from: a */
        boolean mo42729a();

        /* renamed from: b */
        boolean mo42730b();
    }

    public MeetViewPager(@NonNull Context context) {
        super(context);
    }

    public MeetViewPager(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        if (this.f38769c == null) {
            return super.dispatchTouchEvent(ev2);
        }
        if (ev2.getPointerCount() == 1) {
            if (ev2.getAction() == 0) {
                this.f38770d = SystemClock.elapsedRealtime();
                this.f38767a = (int) ev2.getRawX();
                this.f38768b = (int) ev2.getRawY();
            } else if (ev2.getAction() != 2 && ev2.getAction() == 1) {
                if (SystemClock.elapsedRealtime() - this.f38770d > 500) {
                    return super.dispatchTouchEvent(ev2);
                }
                if (Math.abs(ev2.getRawX() - this.f38767a) > 5.0f || Math.abs(ev2.getRawY() - this.f38768b) > 5.0f) {
                    return super.dispatchTouchEvent(ev2);
                }
                InterfaceC11395a interfaceC11395a = this.f38769c;
                if (interfaceC11395a != null) {
                    if (!interfaceC11395a.mo42730b()) {
                        boolean zDispatchTouchEvent = false;
                        for (int i11 = 0; i11 < getChildCount(); i11++) {
                            zDispatchTouchEvent |= getChildAt(i11).dispatchTouchEvent(ev2);
                        }
                        if (!zDispatchTouchEvent) {
                            this.f38769c.mo42729a();
                        }
                        return zDispatchTouchEvent;
                    }
                    if (this.f38769c.mo42729a()) {
                        return super.dispatchTouchEvent(ev2);
                    }
                }
            }
        }
        return super.dispatchTouchEvent(ev2);
    }

    public void setViewTouchListener(InterfaceC11395a viewTouchListener) {
        this.f38769c = viewTouchListener;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        if (ev2.getAction() == 2 && LessonOnlineManager.m41732W3(getContext()).m41864F4() > 1.1f) {
            return false;
        }
        return super.onInterceptTouchEvent(ev2);
    }
}
