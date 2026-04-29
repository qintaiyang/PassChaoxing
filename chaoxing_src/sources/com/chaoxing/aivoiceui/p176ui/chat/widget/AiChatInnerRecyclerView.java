package com.chaoxing.aivoiceui.p176ui.chat.widget;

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
    public int f16716C;

    /* renamed from: D */
    public float f16717D;

    /* renamed from: E */
    public float f16718E;

    /* renamed from: F */
    public int f16719F;

    public AiChatInnerRecyclerView(@NonNull Context context) {
        super(context);
        this.f16719F = 0;
    }

    public AiChatInnerRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16719F = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: B */
    public boolean m18322B() {
        if (getLayoutManager() != null && getLayoutManager().canScrollHorizontally()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked != 0) {
            if (actionMasked != 2) {
                if (actionMasked == 5) {
                    this.f16719F = motionEvent.getPointerId(actionIndex);
                    this.f16717D = motionEvent.getX();
                    this.f16718E = motionEvent.getY();
                }
            } else {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f16719F);
                float x9 = motionEvent.getX(iFindPointerIndex);
                float y9 = motionEvent.getY(iFindPointerIndex);
                if (getScrollState() == 1 || !m18322B() || Math.abs(x9 - this.f16717D) <= this.f16716C || Math.abs(x9 - this.f16717D) <= Math.abs(y9 - this.f16718E) || !super.onInterceptTouchEvent(motionEvent)) {
                    return false;
                }
                return true;
            }
        } else {
            this.f16719F = motionEvent.getPointerId(0);
            this.f16717D = motionEvent.getX();
            this.f16718E = motionEvent.getY();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public AiChatInnerRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f16719F = 0;
        this.f16716C = ViewConfiguration.get(context).getScaledTouchSlop();
    }
}
