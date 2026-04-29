package com.chaoxing.mobile.notify.widget;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.chaoxing.mobile.AppApplication;
import com.chaoxing.mobile.C8207R;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import p658ik.C33984f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class FloatScreenNoticeView extends LinearLayout {

    /* renamed from: a */
    public ImageView f72109a;

    /* renamed from: b */
    public View f72110b;

    /* renamed from: c */
    public float f72111c;

    /* renamed from: d */
    public float f72112d;

    /* renamed from: e */
    public float f72113e;

    /* renamed from: f */
    public float f72114f;

    /* renamed from: g */
    public float f72115g;

    /* renamed from: h */
    public float f72116h;

    /* renamed from: i */
    public View.OnClickListener f72117i;

    /* renamed from: j */
    public WindowManager f72118j;

    /* renamed from: k */
    public WindowManager.LayoutParams f72119k;

    /* renamed from: a */
    public void m77505a() {
        this.f72110b.setVisibility(8);
    }

    /* renamed from: b */
    public void m77506b() {
        this.f72110b.setVisibility(0);
    }

    /* renamed from: c */
    public final void m77507c() {
        WindowManager.LayoutParams layoutParams = this.f72119k;
        layoutParams.x = (int) (this.f72113e - this.f72111c);
        layoutParams.y = (int) (this.f72114f - this.f72112d);
        this.f72118j.updateViewLayout(this, layoutParams);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        View.OnClickListener onClickListener;
        Rect rect = new Rect();
        getWindowVisibleDisplayFrame(rect);
        int i11 = rect.top;
        this.f72113e = event.getRawX();
        this.f72114f = event.getRawY() - i11;
        int action = event.getAction();
        if (action == 0) {
            this.f72111c = event.getX();
            this.f72112d = event.getY();
            this.f72115g = this.f72113e;
            this.f72116h = this.f72114f;
        } else if (action == 1) {
            m77507c();
            this.f72112d = 0.0f;
            this.f72111c = 0.0f;
            if (Math.abs(this.f72113e - this.f72115g) < 5.0f && Math.abs(this.f72114f - this.f72116h) < 5.0f && (onClickListener = this.f72117i) != null) {
                onClickListener.onClick(this);
            }
        } else if (action == 2) {
            m77507c();
        }
        return true;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener l11) {
        this.f72117i = l11;
    }

    public FloatScreenNoticeView(Context context) {
        super(context);
        this.f72118j = (WindowManager) getContext().getApplicationContext().getSystemService("window");
        this.f72119k = ((AppApplication) getContext().getApplicationContext()).m31470e();
        this.f72110b = LayoutInflater.from(context).inflate(C8207R.layout.float_view_notice_screen, (ViewGroup) this, true);
        this.f72109a = (ImageView) findViewById(C8207R.id.notice_screen);
        EventBus.getDefault().register(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        EventBus.getDefault().unregister(this);
        super.onDetachedFromWindow();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void updateCallTime(C33984f event) {
        if (event.m137269a() == 0) {
            this.f72109a.setImageResource(C8207R.drawable.notice_projection_screen);
        } else {
            this.f72109a.setImageResource(C8207R.drawable.notice_close_screen);
        }
    }
}
