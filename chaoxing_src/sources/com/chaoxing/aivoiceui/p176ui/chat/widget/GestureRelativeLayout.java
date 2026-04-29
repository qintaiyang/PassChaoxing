package com.chaoxing.aivoiceui.p176ui.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aivoiceui.C5421R;
import com.hjq.shape.layout.ShapeRelativeLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class GestureRelativeLayout extends ShapeRelativeLayout {

    /* renamed from: c */
    public RecyclerView f16792c;

    /* renamed from: d */
    public float f16793d;

    /* renamed from: e */
    public final float f16794e;

    /* renamed from: f */
    public boolean f16795f;

    /* renamed from: g */
    public InterfaceC5577b f16796g;

    /* renamed from: h */
    public final GestureDetector f16797h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.widget.GestureRelativeLayout$a */
    public class C5576a extends GestureDetector.SimpleOnGestureListener {
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(@Nullable MotionEvent motionEvent, @NonNull MotionEvent motionEvent2, float f10, float f11) {
            if (f11 >= 0.0f || Math.abs(f11) <= GestureRelativeLayout.this.f16794e) {
                return false;
            }
            if (GestureRelativeLayout.this.f16796g == null) {
                return true;
            }
            GestureRelativeLayout.this.f16796g.mo18387a();
            return true;
        }

        public C5576a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(@NonNull MotionEvent motionEvent) {
            return GestureRelativeLayout.this.f16795f;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(@NonNull MotionEvent motionEvent) {
            if (!GestureRelativeLayout.this.f16795f) {
                return false;
            }
            if (GestureRelativeLayout.this.f16796g == null) {
                return true;
            }
            GestureRelativeLayout.this.f16796g.mo18387a();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.widget.GestureRelativeLayout$b */
    public interface InterfaceC5577b {
        /* renamed from: a */
        void mo18387a();
    }

    public GestureRelativeLayout(Context context) {
        this(context, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onStartNestedScroll(View view, View view2, int i9) {
        RecyclerView recyclerView;
        if (i9 == 2 && (recyclerView = this.f16792c) != null && recyclerView.canScrollVertically(-1)) {
            return true;
        }
        return super/*android.widget.RelativeLayout*/.onStartNestedScroll(view, view2, i9);
    }

    public GestureRelativeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f16797h.onTouchEvent(motionEvent);
    }

    public void setCallback(InterfaceC5577b interfaceC5577b) {
        this.f16796g = interfaceC5577b;
    }

    public void setKeyboardState(boolean z9) {
        this.f16795f = z9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GestureRelativeLayout(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f16797h = new GestureDetector(getContext(), new C5576a());
        this.f16794e = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onFinishInflate() {
        super/*android.widget.RelativeLayout*/.onFinishInflate();
        this.f16792c = (RecyclerView) findViewById(C5421R.id.rv_chat);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float rawY = motionEvent.getRawY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 2) {
                float f10 = rawY - this.f16793d;
                if (this.f16795f && f10 > 0.0f && Math.abs(f10) > this.f16794e) {
                    return true;
                }
            }
        } else {
            this.f16793d = rawY;
        }
        return super/*android.widget.RelativeLayout*/.onInterceptTouchEvent(motionEvent);
    }
}
