package com.chaoxing.mobile.course.p225ui.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class FloatingAIAssistantView extends ConstraintLayout {

    /* renamed from: a */
    public ImageView f41034a;

    /* renamed from: b */
    public int f41035b;

    /* renamed from: c */
    public int f41036c;

    /* renamed from: d */
    public int f41037d;

    /* renamed from: e */
    public GestureDetector f41038e;

    /* renamed from: f */
    public GestureDetector.SimpleOnGestureListener f41039f;

    /* renamed from: g */
    public InterfaceC11945b f41040g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.view.FloatingAIAssistantView$a */
    public class C11944a extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a */
        public float f41041a;

        /* renamed from: b */
        public float f41042b;

        /* renamed from: c */
        public float f41043c;

        /* renamed from: d */
        public float f41044d;

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent e11) {
            FloatingAIAssistantView.this.getLocationOnScreen(new int[2]);
            this.f41041a = FloatingAIAssistantView.this.getX();
            this.f41042b = FloatingAIAssistantView.this.getY();
            this.f41043c = e11.getRawX();
            this.f41044d = e11.getRawY();
            FloatingAIAssistantView.this.f41036c = (int) e11.getRawX();
            FloatingAIAssistantView.this.f41037d = (int) e11.getRawY();
            return true;
        }

        public C11944a() {
        }

        /* renamed from: a */
        public final boolean m45905a() {
            Rect rect = new Rect();
            FloatingAIAssistantView.this.f41034a.getGlobalVisibleRect(rect);
            return rect.contains(FloatingAIAssistantView.this.f41036c, FloatingAIAssistantView.this.f41037d);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent e11) {
            if (FloatingAIAssistantView.this.f41040g != null && m45905a()) {
                FloatingAIAssistantView.this.f41040g.onClick();
            }
            return super.onSingleTapUp(e11);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent e11) {
            super.onLongPress(e11);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
            if (m45905a()) {
                FloatingAIAssistantView.this.f41036c = (int) e22.getRawX();
                FloatingAIAssistantView.this.f41037d = (int) e22.getRawY();
                FloatingAIAssistantView.this.animate().x(this.f41041a + (e22.getRawX() - this.f41043c)).y(FloatingAIAssistantView.this.m45904g(this.f41042b + (e22.getRawY() - this.f41044d))).setDuration(0L).start();
            }
            return super.onScroll(e12, e22, distanceX, distanceY);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onShowPress(MotionEvent e11) {
            super.onShowPress(e11);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent e11) {
            return super.onSingleTapConfirmed(e11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.view.FloatingAIAssistantView$b */
    public interface InterfaceC11945b {
        void onClick();
    }

    public FloatingAIAssistantView(Context context) {
        this(context, null);
    }

    public FloatingAIAssistantView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: h */
    private void m45903h() {
        this.f41038e = new GestureDetector(getContext(), this.f41039f);
        this.f41034a = (ImageView) LayoutInflater.from(getContext()).inflate(C8207R.layout.my_floating_ai_assistant_view, (ViewGroup) this, true).findViewById(C8207R.id.iv_ai_assistant);
        setClickable(true);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        this.f41038e.onTouchEvent(event);
        if (event.getAction() == 1 || event.getAction() == 3) {
            this.f41035b = ((View) getParent()).getWidth();
            animate().x(this.f41035b - getWidth()).setDuration(200L).start();
        }
        return super.onTouchEvent(event);
    }

    public void setOnTouchListener(InterfaceC11945b mOnTouchListener) {
        this.f41040g = mOnTouchListener;
    }

    public FloatingAIAssistantView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f41039f = new C11944a();
        m45903h();
    }

    /* renamed from: g */
    public float m45904g(float y11) {
        if (y11 < C6514d.m23592a(getContext(), 48.0f)) {
            return C6514d.m23592a(getContext(), 48.0f);
        }
        if (y11 > (((View) getParent()).getHeight() - getHeight()) - C6514d.m23592a(getContext(), 20.0f)) {
            return (((View) getParent()).getHeight() - getHeight()) - C6514d.m23592a(getContext(), 20.0f);
        }
        return y11;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f41035b = ((ViewGroup) getParent()).getWidth();
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        if (h11 > oldh && oldh > 0 && this.f41037d > 0) {
            animate().y(m45904g(this.f41037d)).setDuration(0L).start();
        }
    }
}
