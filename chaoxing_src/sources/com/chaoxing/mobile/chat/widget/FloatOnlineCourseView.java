package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.conferencesw.C11350s1;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.conferencesw.UserStatusData;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import p1084xf.C41398q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class FloatOnlineCourseView extends LinearLayout {

    /* renamed from: a */
    public float f34081a;

    /* renamed from: b */
    public float f34082b;

    /* renamed from: c */
    public float f34083c;

    /* renamed from: d */
    public float f34084d;

    /* renamed from: e */
    public float f34085e;

    /* renamed from: f */
    public float f34086f;

    /* renamed from: g */
    public View.OnClickListener f34087g;

    /* renamed from: h */
    public WindowManager f34088h;

    /* renamed from: i */
    public ImageView f34089i;

    /* renamed from: j */
    public WindowManager.LayoutParams f34090j;

    /* renamed from: b */
    public final void m38704b() {
        WindowManager.LayoutParams layoutParams = this.f34090j;
        if (layoutParams != null) {
            layoutParams.x = (int) (this.f34083c - this.f34081a);
            layoutParams.y = (int) (this.f34084d - this.f34082b);
            this.f34088h.updateViewLayout(this, layoutParams);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        View.OnClickListener onClickListener;
        Rect rect = new Rect();
        getWindowVisibleDisplayFrame(rect);
        int i11 = rect.top;
        this.f34083c = event.getRawX();
        this.f34084d = event.getRawY() - i11;
        int action = event.getAction();
        if (action == 0) {
            this.f34081a = event.getX();
            this.f34082b = event.getY();
            this.f34085e = this.f34083c;
            this.f34086f = this.f34084d;
        } else if (action == 1) {
            m38704b();
            this.f34082b = 0.0f;
            this.f34081a = 0.0f;
            if (Math.abs(this.f34083c - this.f34085e) < 5.0f && Math.abs(this.f34084d - this.f34086f) < 5.0f && (onClickListener = this.f34087g) != null) {
                onClickListener.onClick(this);
            }
        } else if (action == 2) {
            m38704b();
        }
        return true;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener l11) {
        this.f34087g = l11;
    }

    public void setWindowManagerParams(WindowManager.LayoutParams windowManagerParams) {
        this.f34090j = windowManagerParams;
    }

    public FloatOnlineCourseView(Context context) {
        super(context);
        this.f34088h = (WindowManager) getContext().getApplicationContext().getSystemService("window");
        LayoutInflater.from(context).inflate(C8207R.layout.float_view_online_course, (ViewGroup) this, true);
        this.f34089i = (ImageView) findViewById(C8207R.id.f26737iv);
        m38703a();
    }

    /* renamed from: a */
    public final void m38703a() {
        UserStatusData userStatusDataM43569G = C11350s1.m43545A().m43569G();
        if (userStatusDataM43569G != null && C11350s1.m43559c0(userStatusDataM43569G.mUid)) {
            if (LessonOnlineManager.m41729V3().f37266m0) {
                this.f34089i.setImageResource(C8207R.drawable.icon_wisdom_pop_stop_cast);
                LessonOnlineManager.m41729V3().f37269n0 = false;
            } else {
                this.f34089i.setImageResource(C8207R.drawable.icon_screen_share_float_btn);
                LessonOnlineManager.m41729V3().f37269n0 = true;
            }
            this.f34089i.setVisibility(0);
            return;
        }
        this.f34089i.setVisibility(8);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void dealEvent(C41398q event) {
        m38703a();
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
}
