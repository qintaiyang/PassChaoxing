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
public class MarkRecordView extends LinearLayout {

    /* renamed from: a */
    public float f90065a;

    /* renamed from: b */
    public float f90066b;

    /* renamed from: c */
    public float f90067c;

    /* renamed from: d */
    public float f90068d;

    /* renamed from: e */
    public float f90069e;

    /* renamed from: f */
    public float f90070f;

    /* renamed from: g */
    public View.OnClickListener f90071g;

    /* renamed from: h */
    public WindowManager f90072h;

    /* renamed from: i */
    public WindowManager.LayoutParams f90073i;

    /* renamed from: b */
    public final void m97625b() {
        WindowManager.LayoutParams layoutParams = this.f90073i;
        if (layoutParams != null) {
            layoutParams.x = (int) (this.f90067c - this.f90065a);
            layoutParams.y = (int) (this.f90068d - this.f90066b);
            this.f90072h.updateViewLayout(this, layoutParams);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        View.OnClickListener onClickListener;
        Rect rect = new Rect();
        getWindowVisibleDisplayFrame(rect);
        int i11 = rect.top;
        System.out.println("statusBarHeight:" + i11);
        this.f90067c = motionEvent.getRawX();
        this.f90068d = motionEvent.getRawY() - ((float) i11);
        C6335d.m22919d().mo22909i("tag", "currX" + this.f90067c + "====currY" + this.f90068d);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f90065a = motionEvent.getX();
            this.f90066b = motionEvent.getY();
            this.f90069e = this.f90067c;
            this.f90070f = this.f90068d;
            C6335d.m22919d().mo22909i("tag", "startX" + this.f90065a + "====startY" + this.f90066b);
        } else if (action == 1) {
            m97625b();
            this.f90066b = 0.0f;
            this.f90065a = 0.0f;
            if (Math.abs(this.f90067c - this.f90069e) < 5.0f && Math.abs(this.f90068d - this.f90070f) < 5.0f && (onClickListener = this.f90071g) != null) {
                onClickListener.onClick(this);
            }
        } else if (action == 2) {
            m97625b();
        }
        return true;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f90071g = onClickListener;
    }

    public void setWindowManagerParams(WindowManager.LayoutParams layoutParams) {
        this.f90073i = layoutParams;
    }

    public MarkRecordView(Context context) {
        super(context);
        this.f90072h = (WindowManager) getContext().getApplicationContext().getSystemService("window");
        m97624a(context);
    }

    /* renamed from: a */
    public final void m97624a(Context context) {
        LayoutInflater.from(context).inflate(C7662R.layout.voice_recording_mark_ball, this);
    }
}
