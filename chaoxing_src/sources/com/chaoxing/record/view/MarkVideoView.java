package com.chaoxing.record.view;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.libhtmleditor.C7662R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MarkVideoView extends LinearLayout {

    /* renamed from: a */
    public float f90074a;

    /* renamed from: b */
    public float f90075b;

    /* renamed from: c */
    public float f90076c;

    /* renamed from: d */
    public float f90077d;

    /* renamed from: e */
    public float f90078e;

    /* renamed from: f */
    public float f90079f;

    /* renamed from: g */
    public View.OnClickListener f90080g;

    /* renamed from: h */
    public WindowManager f90081h;

    /* renamed from: i */
    public WindowManager.LayoutParams f90082i;

    /* renamed from: b */
    public final void m97627b() {
        WindowManager.LayoutParams layoutParams = this.f90082i;
        layoutParams.x = (int) (this.f90076c - this.f90074a);
        layoutParams.y = (int) (this.f90077d - this.f90075b);
        this.f90081h.updateViewLayout(this, layoutParams);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        View.OnClickListener onClickListener;
        Rect rect = new Rect();
        getWindowVisibleDisplayFrame(rect);
        int i11 = rect.top;
        System.out.println("statusBarHeight:" + i11);
        this.f90076c = motionEvent.getRawX();
        this.f90077d = motionEvent.getRawY() - ((float) i11);
        C6335d.m22919d().mo22909i("tag", "currX" + this.f90076c + "====currY" + this.f90077d);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f90074a = motionEvent.getX();
            this.f90075b = motionEvent.getY();
            this.f90078e = this.f90076c;
            this.f90079f = this.f90077d;
            C6335d.m22919d().mo22909i("tag", "startX" + this.f90074a + "====startY" + this.f90075b);
        } else if (action == 1) {
            m97627b();
            this.f90075b = 0.0f;
            this.f90074a = 0.0f;
            if (Math.abs(this.f90076c - this.f90078e) < 5.0f && Math.abs(this.f90077d - this.f90079f) < 5.0f && (onClickListener = this.f90080g) != null) {
                onClickListener.onClick(this);
            }
        } else if (action == 2) {
            m97627b();
        }
        return true;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f90080g = onClickListener;
    }

    public void setWindowManagerParams(WindowManager.LayoutParams layoutParams) {
        this.f90082i = layoutParams;
    }

    public MarkVideoView(Context context) {
        super(context);
        this.f90081h = (WindowManager) getContext().getApplicationContext().getSystemService("window");
        m97626a(context);
    }

    /* renamed from: a */
    public final void m97626a(Context context) {
        LayoutInflater.from(context).inflate(C7662R.layout.view_video_mark_ball, this);
    }
}
