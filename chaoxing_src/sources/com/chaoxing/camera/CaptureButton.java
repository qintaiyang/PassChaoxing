package com.chaoxing.camera;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.camera.listener.CaptureListener;
import com.chaoxing.camera.util.CheckPermission;
import com.chaoxing.camera.util.LogUtil;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CaptureButton extends View {
    public static final int STATE_BAN = 5;
    public static final int STATE_IDLE = 1;
    public static final int STATE_LONG_PRESS = 3;
    public static final int STATE_PRESS = 2;
    public static final int STATE_RECODER_PREPARE = 6;
    public static final int STATE_RECORDERING = 4;
    private float button_inside_radius;
    private float button_outside_radius;
    private float button_radius;
    private int button_size;
    private int button_state;
    private CaptureListener captureLisenter;
    private float center_X;
    private float center_Y;
    private int duration;
    private float event_Y;
    private int inside_color;
    private int inside_reduce_size;
    private LongPressRunnable longPressRunnable;
    private Paint mPaint;
    private int min_duration;
    private int outside_add_size;
    private int outside_color;
    private float progress;
    private int progress_color;
    private int record_end;
    private int recorded_time;
    private RectF rectF;
    private RectF rectFEnd;
    private RectF rectWhiteBorder;
    private int state;
    private float strokeWidth;
    private RecordCountDownTimer timer;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class RecordCountDownTimer extends CountDownTimer {
        public RecordCountDownTimer(long j11, long j12) {
            super(j11, j12);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            CaptureButton.this.updateProgress(0L);
            CaptureButton.this.recordEnd();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j11) {
            CaptureButton.this.updateProgress(j11);
        }
    }

    public CaptureButton(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getErrorType(int i11) {
        return i11 == -1 ? "录音机被占用" : i11 == -2 ? "录音不能进入初始化" : "未知错误";
    }

    private void resetRecordAnim() {
        this.state = 5;
        this.progress = 0.0f;
        invalidate();
        float f11 = this.button_outside_radius;
        float f12 = this.button_radius;
        startRecordAnimation(f11, f12, this.button_inside_radius, 0.75f * f12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startRecordAnimation(float f11, float f12, float f13, float f14) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f11, f12);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f13, f14);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.chaoxing.camera.CaptureButton.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                CaptureButton.this.button_outside_radius = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                CaptureButton.this.invalidate();
            }
        });
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.chaoxing.camera.CaptureButton.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                CaptureButton.this.button_inside_radius = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                CaptureButton.this.invalidate();
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.chaoxing.camera.CaptureButton.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (CaptureButton.this.state == 3) {
                    if (CaptureButton.this.captureLisenter != null) {
                        CaptureButton.this.captureLisenter.recordStart();
                    }
                    CaptureButton.this.state = 4;
                    CaptureButton.this.timer.start();
                }
            }
        });
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.setDuration(100L);
        animatorSet.start();
    }

    public void resetCaptureState() {
        this.state = 1;
        invalidate();
        float f11 = this.button_outside_radius;
        float f12 = this.button_radius;
        startRecordAnimation(f11, f12, this.button_inside_radius, 0.75f * f12);
        cancelTimer();
    }

    public void resetState() {
        this.state = 1;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class LongPressRunnable implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private LongPressRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() throws IllegalStateException {
            NBSRunnableInstrumentation.preRunMethod(this);
            CaptureButton.this.state = 3;
            if (CaptureButton.this.button_state != 260 && CaptureButton.this.button_state != 258) {
                CaptureButton.this.state = 1;
                if (CaptureButton.this.captureLisenter != null) {
                    CaptureButton.this.captureLisenter.onlyTakePicturesToast();
                }
            } else {
                if (CaptureButton.this.captureLisenter != null && !CaptureButton.this.captureLisenter.hasAudioPermission()) {
                    CaptureButton.this.state = 6;
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                int recordState = CheckPermission.getRecordState();
                if (recordState != 1) {
                    CaptureButton.this.state = 1;
                    if (CaptureButton.this.captureLisenter != null) {
                        CaptureButton.this.captureLisenter.recordError(CaptureButton.this.getErrorType(recordState));
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                }
                CaptureButton captureButton = CaptureButton.this;
                captureButton.startRecordAnimation(captureButton.button_outside_radius, CaptureButton.this.button_outside_radius + CaptureButton.this.outside_add_size, CaptureButton.this.button_inside_radius, CaptureButton.this.button_inside_radius - CaptureButton.this.inside_reduce_size);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public CaptureButton(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.progress_color = -16737793;
        this.outside_color = 1728053247;
        this.inside_color = -1;
        this.record_end = SupportMenu.CATEGORY_MASK;
        int buttonSize = getButtonSize(context);
        this.button_size = buttonSize;
        float f11 = buttonSize / 2.0f;
        this.button_radius = f11;
        this.button_outside_radius = f11;
        this.button_inside_radius = f11 * 0.75f;
        this.strokeWidth = buttonSize / 15;
        this.outside_add_size = buttonSize / 5;
        this.inside_reduce_size = buttonSize / 8;
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        this.progress = 0.0f;
        this.longPressRunnable = new LongPressRunnable();
        this.state = 1;
        this.button_state = 260;
        LogUtil.m24517i("CaptureButtom start");
        this.duration = 10000;
        LogUtil.m24517i("CaptureButtom end");
        this.min_duration = 1500;
        int i11 = this.button_size;
        int i12 = this.outside_add_size;
        this.center_X = ((i12 * 2) + i11) / 2;
        this.center_Y = (i11 + (i12 * 2)) / 2;
        float f12 = this.center_X;
        float f13 = this.button_radius;
        int i13 = this.outside_add_size;
        float f14 = this.strokeWidth;
        float f15 = this.center_Y;
        this.rectF = new RectF(f12 - ((i13 + f13) - (f14 / 2.0f)), f15 - ((i13 + f13) - (f14 / 2.0f)), f12 + ((i13 + f13) - (f14 / 2.0f)), f15 + ((f13 + i13) - (f14 / 2.0f)));
        float f16 = this.center_X;
        float f17 = this.button_radius;
        float f18 = this.center_Y;
        this.rectFEnd = new RectF(f16 - (f17 / 4.0f), f18 - (f17 / 4.0f), f16 + (f17 / 4.0f), f18 + (f17 / 4.0f));
        float f19 = this.center_X;
        float f21 = this.button_inside_radius;
        int i14 = this.outside_add_size;
        float f22 = this.strokeWidth;
        float f23 = this.center_Y;
        this.rectWhiteBorder = new RectF(f19 - (((i14 / 2) + f21) - (f22 / 2.0f)), f23 - (((i14 / 2) + f21) - (f22 / 2.0f)), f19 + (((i14 / 2) + f21) - (f22 / 2.0f)), f23 + ((f21 + (i14 / 2)) - (f22 / 2.0f)));
        this.timer = new RecordCountDownTimer(this.duration, r14 / 360);
    }

    private int getButtonSize(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        windowManager.getDefaultDisplay().getMetrics(new DisplayMetrics());
        return (int) ((getResources().getConfiguration().orientation == 1 ? r0.widthPixels : r0.widthPixels / 2) / 4.5f);
    }

    private void handlerUnpressByState() throws IllegalStateException {
        removeCallbacks(this.longPressRunnable);
        int i11 = this.state;
        if (i11 != 2) {
            if (i11 == 3) {
                this.timer.cancel();
                recordEnd();
                return;
            } else {
                if (i11 != 4) {
                    return;
                }
                this.timer.cancel();
                resetCaptureState();
                returnCaptureData();
                return;
            }
        }
        if (C33960f.m137133i()) {
            return;
        }
        int i12 = this.button_state;
        if (i12 == 259) {
            startRecordVideo();
        } else if (this.captureLisenter == null || !(i12 == 257 || i12 == 260)) {
            this.state = 1;
        } else {
            startCaptureAnimation(this.button_inside_radius);
        }
    }

    private void returnCaptureData() {
        CaptureListener captureListener = this.captureLisenter;
        if (captureListener != null) {
            int i11 = this.recorded_time;
            if (i11 < this.min_duration) {
                if (this.button_state != 257) {
                    captureListener.recordShort(i11);
                }
            } else {
                C6335d.m22919d().mo22905d("xxxxxxx", (this.duration - this.recorded_time) + "");
                this.captureLisenter.recordEnd((long) (this.duration - this.recorded_time));
            }
        }
    }

    private void startCaptureAnimation(float f11) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f11, 0.75f * f11, f11);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.chaoxing.camera.CaptureButton.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                CaptureButton.this.button_inside_radius = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                CaptureButton.this.invalidate();
            }
        });
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.chaoxing.camera.CaptureButton.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                CaptureButton.this.state = 5;
                CaptureButton.this.captureLisenter.takePictures();
            }
        });
        valueAnimatorOfFloat.setDuration(100L);
        valueAnimatorOfFloat.start();
    }

    private void startRecordVideo() throws IllegalStateException {
        CaptureListener captureListener = this.captureLisenter;
        if (captureListener != null && !captureListener.hasAudioPermission()) {
            this.state = 6;
            return;
        }
        int recordState = CheckPermission.getRecordState();
        if (recordState != 1) {
            this.state = 1;
            if (this.captureLisenter != null) {
                this.captureLisenter.recordError(getErrorType(recordState));
                return;
            }
        }
        CaptureListener captureListener2 = this.captureLisenter;
        if (captureListener2 != null) {
            captureListener2.recordStart();
        }
        this.state = 4;
        this.timer.start();
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateProgress(long j11) {
        int i11 = this.duration;
        this.recorded_time = (int) (i11 - j11);
        if (this.button_state != 259) {
            this.progress = 360.0f - ((j11 / i11) * 360.0f);
            invalidate();
        } else {
            CaptureListener captureListener = this.captureLisenter;
            if (captureListener != null) {
                captureListener.onRecordTimeChange(i11 - j11);
            }
        }
    }

    public void cancelTimer() {
        RecordCountDownTimer recordCountDownTimer = this.timer;
        if (recordCountDownTimer != null) {
            recordCountDownTimer.cancel();
        }
    }

    public boolean isIdle() {
        return this.state == 1;
    }

    public void setButtonFeatures(int i11) {
        if (i11 == this.button_state) {
            return;
        }
        this.button_state = i11;
        if (i11 == 259) {
            this.timer = new RecordCountDownTimer(this.duration, 1000L);
        } else {
            this.timer = new RecordCountDownTimer(this.duration, r14 / 360);
        }
    }

    public void setCaptureLisenter(CaptureListener captureListener) {
        this.captureLisenter = captureListener;
    }

    public void setDuration(int i11) {
        if (this.duration == i11) {
            return;
        }
        this.duration = i11;
        if (this.button_state == 259) {
            this.timer = new RecordCountDownTimer(i11, 1000L);
        } else {
            this.timer = new RecordCountDownTimer(i11, i11 / 360);
        }
    }

    public void setMinDuration(int i11) {
        this.min_duration = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void recordEnd() {
        resetRecordAnim();
        returnCaptureData();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.state == 4) {
            if (this.button_state == 259) {
                this.mPaint.setColor(this.record_end);
                this.mPaint.setStyle(Paint.Style.FILL);
                Paint paint = this.mPaint;
                Paint.Cap cap = Paint.Cap.ROUND;
                paint.setStrokeCap(cap);
                this.mPaint.setStrokeWidth(this.strokeWidth);
                canvas.drawRoundRect(this.rectFEnd, C6514d.m23592a(getContext(), 4.0f), C6514d.m23592a(getContext(), 4.0f), this.mPaint);
                this.mPaint.setColor(this.inside_color);
                this.mPaint.setStyle(Paint.Style.STROKE);
                this.mPaint.setStrokeWidth(this.strokeWidth);
                this.mPaint.setStrokeCap(cap);
                canvas.drawArc(this.rectWhiteBorder, -90.0f, 360.0f, false, this.mPaint);
                return;
            }
            this.mPaint.setStyle(Paint.Style.FILL);
            this.mPaint.setColor(this.outside_color);
            canvas.drawCircle(this.center_X, this.center_Y, this.button_outside_radius, this.mPaint);
            this.mPaint.setColor(this.inside_color);
            canvas.drawCircle(this.center_X, this.center_Y, this.button_inside_radius, this.mPaint);
            this.mPaint.setColor(this.progress_color);
            this.mPaint.setStyle(Paint.Style.STROKE);
            this.mPaint.setStrokeWidth(this.strokeWidth);
            this.mPaint.setStrokeCap(Paint.Cap.ROUND);
            canvas.drawArc(this.rectF, -90.0f, this.progress, false, this.mPaint);
            return;
        }
        this.mPaint.setStyle(Paint.Style.FILL);
        this.mPaint.setColor(this.outside_color);
        canvas.drawCircle(this.center_X, this.center_Y, this.button_outside_radius, this.mPaint);
        this.mPaint.setColor(this.inside_color);
        canvas.drawCircle(this.center_X, this.center_Y, this.button_inside_radius, this.mPaint);
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int i13 = this.button_size;
        int i14 = this.outside_add_size;
        setMeasuredDimension((i14 * 2) + i13, i13 + (i14 * 2));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) throws IllegalStateException {
        CaptureListener captureListener;
        int i11;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2 && (captureListener = this.captureLisenter) != null && this.state == 4 && ((i11 = this.button_state) == 258 || i11 == 260)) {
                    captureListener.recordZoom(this.event_Y - motionEvent.getY());
                }
            } else {
                handlerUnpressByState();
            }
        } else {
            LogUtil.m24517i("state = " + this.state);
            if (motionEvent.getPointerCount() <= 1 && this.state == 1) {
                this.event_Y = motionEvent.getY();
                this.state = 2;
                postDelayed(this.longPressRunnable, 200L);
            }
        }
        return true;
    }
}
