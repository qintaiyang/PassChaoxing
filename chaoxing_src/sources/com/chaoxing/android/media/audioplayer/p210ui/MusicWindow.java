package com.chaoxing.android.media.audioplayer.p210ui;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Size;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MusicWindow extends FloatWindow {

    /* renamed from: a */
    public ImageView f19667a;

    /* renamed from: b */
    public ObjectAnimator f19668b;

    /* renamed from: c */
    public GestureDetector f19669c;

    /* renamed from: d */
    public InterfaceC6391b f19670d;

    /* renamed from: e */
    public final GestureDetector.SimpleOnGestureListener f19671e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.ui.MusicWindow$a */
    public class C6390a extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a */
        public final WindowManager f19672a;

        /* renamed from: b */
        public int f19673b;

        /* renamed from: c */
        public int f19674c;

        public C6390a() {
            this.f19672a = (WindowManager) MusicWindow.this.getContext().getSystemService("window");
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(@NonNull MotionEvent motionEvent) {
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) MusicWindow.this.getLayoutParams();
            this.f19673b = layoutParams.x;
            this.f19674c = layoutParams.y;
            return super.onDown(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(@NonNull MotionEvent motionEvent) {
            if (MusicWindow.this.f19670d == null) {
                return false;
            }
            MusicWindow.this.f19670d.mo23218a();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(@NonNull MotionEvent motionEvent, @NonNull MotionEvent motionEvent2, float f11, float f12) {
            float rawX = motionEvent2.getRawX() - motionEvent.getRawX();
            float rawY = motionEvent2.getRawY() - motionEvent.getRawY();
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) MusicWindow.this.getLayoutParams();
            layoutParams.x = (int) (this.f19673b + rawX);
            layoutParams.y = (int) (this.f19674c + rawY);
            this.f19672a.updateViewLayout(MusicWindow.this, layoutParams);
            return super.onScroll(motionEvent, motionEvent2, f11, f12);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.ui.MusicWindow$b */
    public interface InterfaceC6391b {
        /* renamed from: a */
        void mo23218a();
    }

    public MusicWindow(@NonNull Context context) {
        this(context, null);
    }

    public MusicWindow(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: e */
    public void m23214e() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f19667a, "rotation", -360.0f, 0.0f);
        this.f19668b = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        this.f19668b.setDuration(5000L);
        this.f19668b.setRepeatCount(-1);
        this.f19668b.setRepeatMode(1);
        this.f19669c = new GestureDetector(getContext(), this.f19671e);
    }

    /* renamed from: g */
    public void m23216g() {
        this.f19668b.pause();
    }

    /* renamed from: h */
    public void m23217h() {
        if (this.f19668b.isPaused()) {
            this.f19668b.resume();
        } else {
            if (this.f19668b.isRunning()) {
                return;
            }
            this.f19668b.start();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f19669c.onTouchEvent(motionEvent);
    }

    public void setWindowClickListener(@NonNull InterfaceC6391b interfaceC6391b) {
        this.f19670d = interfaceC6391b;
    }

    public MusicWindow(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    @Override // com.chaoxing.android.media.audioplayer.p210ui.FloatWindow
    /* renamed from: a */
    public void mo23211a() {
        int i11;
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        if (Build.VERSION.SDK_INT >= 26) {
            i11 = 2038;
        } else {
            i11 = 2002;
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.type = i11;
        layoutParams.flags = 40;
        layoutParams.format = 1;
        layoutParams.gravity = 8388659;
        Size sizeM23210b = FloatWindow.m23210b(windowManager);
        measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        layoutParams.x = sizeM23210b.getWidth() - measuredWidth;
        layoutParams.y = (sizeM23210b.getHeight() - measuredHeight) - ((int) TypedValue.applyDimension(1, 80.0f, getResources().getDisplayMetrics()));
        windowManager.addView(this, layoutParams);
    }

    /* renamed from: f */
    public void m23215f() {
        LayoutInflater.from(getContext()).inflate(C6396R.layout.cx_audio_player_window_music, this);
        this.f19667a = (ImageView) findViewById(C6396R.id.ivMusic);
    }

    public MusicWindow(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f19671e = new C6390a();
        m23215f();
        m23214e();
    }
}
