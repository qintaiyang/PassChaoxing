package com.chaoxing.mobile.conferencesw.view;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.conferencesw.C11350s1;
import com.chaoxing.mobile.conferencesw.UserStatusData;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p1084xf.C41398q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class FloatOnlineCourseMiniumVideoView extends LinearLayout {

    /* renamed from: l */
    public static final String f38556l = "FloatOnlineCourseMiniumVideoView";

    /* renamed from: a */
    public float f38557a;

    /* renamed from: b */
    public float f38558b;

    /* renamed from: c */
    public float f38559c;

    /* renamed from: d */
    public float f38560d;

    /* renamed from: e */
    public float f38561e;

    /* renamed from: f */
    public float f38562f;

    /* renamed from: g */
    public View.OnClickListener f38563g;

    /* renamed from: h */
    public WindowManager f38564h;

    /* renamed from: i */
    public WindowManager.LayoutParams f38565i;

    /* renamed from: j */
    public RelativeLayout f38566j;

    /* renamed from: k */
    public UserStatusData f38567k;

    /* renamed from: a */
    public void m43633a(int width, int height) {
        ViewGroup.LayoutParams layoutParams = this.f38566j.getLayoutParams();
        layoutParams.width = width;
        layoutParams.height = height;
        this.f38566j.setLayoutParams(layoutParams);
    }

    /* renamed from: b */
    public final void m43634b() {
        WindowManager.LayoutParams layoutParams = this.f38565i;
        if (layoutParams != null) {
            layoutParams.x = (int) (this.f38559c - this.f38557a);
            layoutParams.y = (int) (this.f38560d - this.f38558b);
            this.f38564h.updateViewLayout(this, layoutParams);
        }
    }

    public UserStatusData getUserStatusData() {
        return this.f38567k;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        View.OnClickListener onClickListener;
        Rect rect = new Rect();
        getWindowVisibleDisplayFrame(rect);
        int i11 = rect.top;
        this.f38559c = event.getRawX();
        this.f38560d = event.getRawY() - i11;
        int action = event.getAction();
        if (action == 0) {
            this.f38557a = event.getX();
            this.f38558b = event.getY();
            this.f38561e = this.f38559c;
            this.f38562f = this.f38560d;
        } else if (action == 1) {
            m43634b();
            this.f38558b = 0.0f;
            this.f38557a = 0.0f;
            if (Math.abs(this.f38559c - this.f38561e) < 5.0f && Math.abs(this.f38560d - this.f38562f) < 5.0f && (onClickListener = this.f38563g) != null) {
                onClickListener.onClick(this);
            }
        } else if (action == 2) {
            m43634b();
        }
        return true;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener l11) {
        this.f38563g = l11;
    }

    public void setStatusData(UserStatusData statusData) {
        if (this.f38567k == statusData) {
            return;
        }
        this.f38567k = statusData;
        if (statusData != null) {
            if (C11350s1.m43560d0(statusData.mUid)) {
                MainView mainView = new MainView(getContext());
                mainView.setShowMinium(true);
                mainView.setStatusData(statusData);
                this.f38566j.removeAllViews();
                this.f38566j.addView(mainView, new RelativeLayout.LayoutParams(-1, -1));
                return;
            }
            MeetGridItemView meetGridItemView = new MeetGridItemView(getContext());
            meetGridItemView.setShowMinium(true);
            meetGridItemView.setStatusData(statusData);
            this.f38566j.removeAllViews();
            this.f38566j.addView(meetGridItemView, new RelativeLayout.LayoutParams(-1, -1));
            return;
        }
        int childCount = this.f38566j.getChildCount();
        if (childCount > 0) {
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = this.f38566j.getChildAt(0);
                if (childAt != null && (childAt instanceof MainView)) {
                    ((MainView) childAt).setStatusData(null);
                } else if (childAt != null && (childAt instanceof MeetGridItemView)) {
                    ((MeetGridItemView) childAt).setStatusData(null);
                }
                this.f38566j.removeView(childAt);
            }
        }
    }

    public void setWindowManagerParams(WindowManager.LayoutParams windowManagerParams) {
        this.f38565i = windowManagerParams;
    }

    public FloatOnlineCourseMiniumVideoView(Context context) {
        super(context);
        this.f38564h = (WindowManager) getContext().getApplicationContext().getSystemService("window");
        LayoutInflater.from(context).inflate(C8207R.layout.float_view_online_course_minium_video, (ViewGroup) this, true);
        this.f38566j = (RelativeLayout) findViewById(C8207R.id.rl_container);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBus.getDefault().register(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBus.getDefault().unregister(this);
    }

    @Subscribe
    public void dealEvent(C41398q event) {
    }
}
