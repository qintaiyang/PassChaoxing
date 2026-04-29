package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.mobile.AppApplication;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.CallManager;
import com.chaoxing.mobile.chat.manager.VoiceCallManager;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import p514df.C32538a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class FloatVoiceCallView extends LinearLayout {

    /* renamed from: a */
    public TextView f34121a;

    /* renamed from: b */
    public float f34122b;

    /* renamed from: c */
    public float f34123c;

    /* renamed from: d */
    public float f34124d;

    /* renamed from: e */
    public float f34125e;

    /* renamed from: f */
    public float f34126f;

    /* renamed from: g */
    public float f34127g;

    /* renamed from: h */
    public View.OnClickListener f34128h;

    /* renamed from: i */
    public WindowManager f34129i;

    /* renamed from: j */
    public WindowManager.LayoutParams f34130j;

    /* renamed from: a */
    public final void m38750a() {
        WindowManager.LayoutParams layoutParams = this.f34130j;
        layoutParams.x = (int) (this.f34124d - this.f34122b);
        layoutParams.y = (int) (this.f34125e - this.f34123c);
        this.f34129i.updateViewLayout(this, layoutParams);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        View.OnClickListener onClickListener;
        Rect rect = new Rect();
        getWindowVisibleDisplayFrame(rect);
        int i11 = rect.top;
        this.f34124d = event.getRawX();
        this.f34125e = event.getRawY() - i11;
        int action = event.getAction();
        if (action == 0) {
            this.f34122b = event.getX();
            this.f34123c = event.getY();
            this.f34126f = this.f34124d;
            this.f34127g = this.f34125e;
        } else if (action == 1) {
            m38750a();
            this.f34123c = 0.0f;
            this.f34122b = 0.0f;
            if (Math.abs(this.f34124d - this.f34126f) < 5.0f && Math.abs(this.f34125e - this.f34127g) < 5.0f && (onClickListener = this.f34128h) != null) {
                onClickListener.onClick(this);
            }
        } else if (action == 2) {
            m38750a();
        }
        return true;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener l11) {
        this.f34128h = l11;
    }

    public FloatVoiceCallView(Context context) {
        super(context);
        this.f34129i = (WindowManager) getContext().getApplicationContext().getSystemService("window");
        this.f34130j = ((AppApplication) getContext().getApplicationContext()).m31470e();
        LayoutInflater.from(context).inflate(C8207R.layout.float_view_voice_call, (ViewGroup) this, true);
        this.f34121a = (TextView) findViewById(C8207R.id.float_voice_tv);
        EventBus.getDefault().register(this);
        if (VoiceCallManager.m32812L(context).m32551b() != CallManager.CallingState.IN_CALL) {
            this.f34121a.setText(C8207R.string.wait_answer);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        EventBus.getDefault().unregister(this);
        super.onDetachedFromWindow();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void updateCallTime(C32538a event) {
        this.f34121a.setText(event.m132437a());
    }
}
