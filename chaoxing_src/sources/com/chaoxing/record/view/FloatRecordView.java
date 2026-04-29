package com.chaoxing.record.view;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.AnimationDrawable;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.libhtmleditor.C7662R;
import java.text.SimpleDateFormat;
import java.util.TimeZone;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class FloatRecordView extends LinearLayout {

    /* renamed from: a */
    public View.OnClickListener f90051a;

    /* renamed from: b */
    public ImageView f90052b;

    /* renamed from: c */
    public TextView f90053c;

    /* renamed from: d */
    public AnimationDrawable f90054d;

    /* renamed from: e */
    public WindowManager f90055e;

    /* renamed from: f */
    public WindowManager.LayoutParams f90056f;

    /* renamed from: g */
    public boolean f90057g;

    /* renamed from: h */
    public GestureDetector f90058h;

    /* renamed from: i */
    public View f90059i;

    /* renamed from: j */
    public int f90060j;

    /* renamed from: k */
    public GestureDetector.OnGestureListener f90061k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.record.view.FloatRecordView$a */
    public class C23929a extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a */
        public int f90062a;

        /* renamed from: b */
        public int f90063b;

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            int[] iArr = new int[2];
            FloatRecordView.this.f90059i.getLocationOnScreen(iArr);
            this.f90062a = iArr[0];
            this.f90063b = iArr[1];
            return super.onDown(motionEvent);
        }

        public C23929a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            if (FloatRecordView.this.f90051a == null) {
                return true;
            }
            FloatRecordView.this.f90051a.onClick(FloatRecordView.this);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            float rawX = motionEvent2.getRawX() - motionEvent.getRawX();
            float rawY = (motionEvent2.getRawY() - motionEvent.getRawY()) - FloatRecordView.this.f90060j;
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) FloatRecordView.this.f90059i.getLayoutParams();
            layoutParams.x = (int) (this.f90062a + rawX);
            layoutParams.y = (int) (this.f90063b + rawY);
            FloatRecordView.this.f90055e.updateViewLayout(FloatRecordView.this.f90059i, layoutParams);
            return super.onScroll(motionEvent, motionEvent2, f11, f12);
        }
    }

    /* renamed from: f */
    public void m97621f() {
        AnimationDrawable animationDrawable = this.f90054d;
        if (animationDrawable != null) {
            animationDrawable.stop();
        }
        this.f90053c.setText(C7662R.string.record_continue_record);
        this.f90052b.setBackgroundResource(C7662R.drawable.view_record_pause);
    }

    /* renamed from: g */
    public void m97622g() {
        this.f90052b.setBackgroundResource(C7662R.drawable.voice_record_ball_anim);
        AnimationDrawable animationDrawable = (AnimationDrawable) this.f90052b.getBackground();
        this.f90054d = animationDrawable;
        animationDrawable.setOneShot(false);
        this.f90054d.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        AnimationDrawable animationDrawable = this.f90054d;
        if (animationDrawable != null) {
            animationDrawable.stop();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        getWindowVisibleDisplayFrame(new Rect());
        return this.f90058h.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f90051a = onClickListener;
    }

    public void setPause(boolean z11) {
        this.f90057g = z11;
    }

    public void setText(String str) {
        this.f90053c.setText(str);
    }

    public void setWindowManagerParams(WindowManager.LayoutParams layoutParams) {
        this.f90056f = layoutParams;
    }

    public FloatRecordView(Context context) {
        super(context);
        this.f90055e = (WindowManager) getContext().getApplicationContext().getSystemService("window");
        this.f90056f = null;
        this.f90057g = false;
        this.f90061k = new C23929a();
        this.f90058h = new GestureDetector(getContext(), this.f90061k);
        this.f90060j = C6515e.m23599d(getContext());
        m97620e(context);
    }

    /* renamed from: e */
    public final void m97620e(Context context) {
        this.f90059i = LayoutInflater.from(context).inflate(C7662R.layout.voice_recording_ball, (ViewGroup) this, true);
        this.f90052b = (ImageView) findViewById(C7662R.id.f24861iv);
        this.f90053c = (TextView) findViewById(C7662R.id.tvTime);
    }

    /* renamed from: h */
    public void m97623h(long j11) {
        SimpleDateFormat simpleDateFormat;
        if (j11 >= 3600000) {
            simpleDateFormat = new SimpleDateFormat("H:mm:ss");
        } else {
            simpleDateFormat = new SimpleDateFormat("mm:ss");
        }
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+00:00"));
        this.f90053c.setText(simpleDateFormat.format(Long.valueOf(j11)));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.f90057g) {
            this.f90052b.setBackgroundResource(C7662R.drawable.voice_record_ball_anim);
            AnimationDrawable animationDrawable = (AnimationDrawable) this.f90052b.getBackground();
            this.f90054d = animationDrawable;
            animationDrawable.setOneShot(false);
            this.f90054d.start();
            return;
        }
        m97621f();
    }
}
