package com.chaoxing.aivoiceui.p209ui.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiChatInnerRecyclerView extends SwipeRecyclerView {

    /* renamed from: C */
    public int f18443C;

    /* renamed from: D */
    public float f18444D;

    /* renamed from: E */
    public float f18445E;

    /* renamed from: F */
    public int f18446F;

    public AiChatInnerRecyclerView(@NonNull Context context) {
        super(context);
        this.f18446F = 0;
    }

    public AiChatInnerRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18446F = 0;
    }

    /* renamed from: B */
    public boolean m21571B() {
        if (getLayoutManager() != null && getLayoutManager().canScrollHorizontally()) {
            return true;
        }
        return false;
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked != 0) {
            if (actionMasked != 2) {
                if (actionMasked == 5) {
                    this.f18446F = motionEvent.getPointerId(actionIndex);
                    this.f18444D = motionEvent.getX();
                    this.f18445E = motionEvent.getY();
                }
            } else {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f18446F);
                float x11 = motionEvent.getX(iFindPointerIndex);
                float y11 = motionEvent.getY(iFindPointerIndex);
                if (getScrollState() == 1 || !m21571B() || Math.abs(x11 - this.f18444D) <= this.f18443C || Math.abs(x11 - this.f18444D) <= Math.abs(y11 - this.f18445E) || !super.onInterceptTouchEvent(motionEvent)) {
                    return false;
                }
                return true;
            }
        } else {
            this.f18446F = motionEvent.getPointerId(0);
            this.f18444D = motionEvent.getX();
            this.f18445E = motionEvent.getY();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public AiChatInnerRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f18446F = 0;
        this.f18443C = ViewConfiguration.get(context).getScaledTouchSlop();
    }
}
