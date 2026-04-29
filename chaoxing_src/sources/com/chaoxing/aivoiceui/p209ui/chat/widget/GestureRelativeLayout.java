package com.chaoxing.aivoiceui.p209ui.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aivoiceui.C5947R;
import com.hjq.shape.layout.ShapeRelativeLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class GestureRelativeLayout extends ShapeRelativeLayout {

    /* renamed from: c */
    public RecyclerView f18519c;

    /* renamed from: d */
    public float f18520d;

    /* renamed from: e */
    public final float f18521e;

    /* renamed from: f */
    public boolean f18522f;

    /* renamed from: g */
    public InterfaceC6103b f18523g;

    /* renamed from: h */
    public final GestureDetector f18524h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.widget.GestureRelativeLayout$a */
    public class C6102a extends GestureDetector.SimpleOnGestureListener {
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(@Nullable MotionEvent motionEvent, @NonNull MotionEvent motionEvent2, float f11, float f12) {
            if (f12 >= 0.0f || Math.abs(f12) <= GestureRelativeLayout.this.f18521e) {
                return false;
            }
            if (GestureRelativeLayout.this.f18523g == null) {
                return true;
            }
            GestureRelativeLayout.this.f18523g.mo21636a();
            return true;
        }

        public C6102a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(@NonNull MotionEvent motionEvent) {
            return GestureRelativeLayout.this.f18522f;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(@NonNull MotionEvent motionEvent) {
            if (!GestureRelativeLayout.this.f18522f) {
                return false;
            }
            if (GestureRelativeLayout.this.f18523g == null) {
                return true;
            }
            GestureRelativeLayout.this.f18523g.mo21636a();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.widget.GestureRelativeLayout$b */
    public interface InterfaceC6103b {
        /* renamed from: a */
        void mo21636a();
    }

    public GestureRelativeLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i11) {
        RecyclerView recyclerView;
        if (i11 == 2 && (recyclerView = this.f18519c) != null && recyclerView.canScrollVertically(-1)) {
            return true;
        }
        return super.onStartNestedScroll(view, view2, i11);
    }

    public GestureRelativeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f18524h.onTouchEvent(motionEvent);
    }

    public void setCallback(InterfaceC6103b interfaceC6103b) {
        this.f18523g = interfaceC6103b;
    }

    public void setKeyboardState(boolean z11) {
        this.f18522f = z11;
    }

    public GestureRelativeLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f18524h = new GestureDetector(getContext(), new C6102a());
        this.f18521e = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f18519c = (RecyclerView) findViewById(C5947R.id.rv_chat);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float rawY = motionEvent.getRawY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 2) {
                float f11 = rawY - this.f18520d;
                if (this.f18522f && f11 > 0.0f && Math.abs(f11) > this.f18521e) {
                    return true;
                }
            }
        } else {
            this.f18520d = rawY;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }
}
