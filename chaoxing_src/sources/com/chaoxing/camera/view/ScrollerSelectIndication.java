package com.chaoxing.camera.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.chaoxing.camera.C6738R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ScrollerSelectIndication extends HorizontalScrollView {
    private int count;
    private int currentSelected;
    private int currentX;
    private int leftSpace;
    private int mLastSelectPosition;
    private OnScrollerListener onPageSelectListener;
    private int rightSpace;
    private Runnable scrollRunnable;
    private int scrollType;
    private List<Integer> selectPoint;
    private List<TextView> selectTextView;
    private int tabSelectPoint;
    private int tabWidth;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnScrollerListener {
        void onPageSelect(String str);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ScrollType {
        IDLE,
        TOUCH_SCROLL,
        FLING
    }

    public ScrollerSelectIndication(Context context) {
        this(context, null);
    }

    private void updateTextView(int i11) {
        for (int i12 = 0; i12 < this.selectTextView.size(); i12++) {
            TextView textView = this.selectTextView.get(i12);
            if (i11 == i12) {
                textView.setAlpha(1.0f);
                textView.setTextColor(ContextCompat.getColor(getContext(), C6738R.color.study_jcamera_white));
            } else {
                textView.setTextColor(ContextCompat.getColor(getContext(), C6738R.color.study_jcamera_alpha_white_80));
            }
        }
    }

    public ScrollerSelectIndication(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scrollToPosition(int i11, int i12) {
        this.currentSelected = i12;
        scrollTo(i11, 0);
        updateTextView(i12);
        OnScrollerListener onScrollerListener = this.onPageSelectListener;
        if (onScrollerListener == null || this.mLastSelectPosition == i12) {
            return;
        }
        this.mLastSelectPosition = i12;
        onScrollerListener.onPageSelect(this.selectTextView.get(i12).getText().toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void smoothScrollToPosition(int i11, int i12) {
        this.currentSelected = i12;
        smoothScrollTo(i11, 0);
        updateTextView(i12);
        OnScrollerListener onScrollerListener = this.onPageSelectListener;
        if (onScrollerListener == null || this.mLastSelectPosition == i12) {
            return;
        }
        this.mLastSelectPosition = i12;
        onScrollerListener.onPageSelect(this.selectTextView.get(i12).getText().toString());
    }

    @Override // android.widget.HorizontalScrollView
    public void fling(int i11) {
        super.fling(i11 / 5);
    }

    public void setCurrentPosition(int i11) {
        this.currentSelected = i11;
    }

    public void setOnPageSelectListener(OnScrollerListener onScrollerListener) {
        this.onPageSelectListener = onScrollerListener;
    }

    public ScrollerSelectIndication(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.count = 0;
        this.tabWidth = 0;
        this.tabSelectPoint = 0;
        this.selectPoint = new ArrayList();
        this.selectTextView = new ArrayList();
        this.leftSpace = 0;
        this.rightSpace = 0;
        this.currentX = -9999;
        this.scrollType = ScrollType.IDLE.ordinal();
        this.currentSelected = 1;
        this.scrollRunnable = new Runnable() { // from class: com.chaoxing.camera.view.ScrollerSelectIndication.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (ScrollerSelectIndication.this.getScrollX() == ScrollerSelectIndication.this.currentX) {
                    ScrollerSelectIndication.this.scrollType = ScrollType.IDLE.ordinal();
                    int i12 = 0;
                    while (true) {
                        if (i12 >= ScrollerSelectIndication.this.selectPoint.size()) {
                            break;
                        }
                        if (Math.abs((ScrollerSelectIndication.this.getScrollX() + ScrollerSelectIndication.this.tabSelectPoint) - ((Integer) ScrollerSelectIndication.this.selectPoint.get(i12)).intValue()) <= ScrollerSelectIndication.this.tabWidth / 2) {
                            ScrollerSelectIndication scrollerSelectIndication = ScrollerSelectIndication.this;
                            scrollerSelectIndication.smoothScrollToPosition(((Integer) scrollerSelectIndication.selectPoint.get(i12)).intValue() - ScrollerSelectIndication.this.tabSelectPoint, i12);
                            break;
                        } else if (ScrollerSelectIndication.this.getScrollX() + ScrollerSelectIndication.this.tabSelectPoint <= ScrollerSelectIndication.this.leftSpace) {
                            ScrollerSelectIndication scrollerSelectIndication2 = ScrollerSelectIndication.this;
                            scrollerSelectIndication2.smoothScrollToPosition(((Integer) scrollerSelectIndication2.selectPoint.get(0)).intValue() - ScrollerSelectIndication.this.tabSelectPoint, 0);
                            break;
                        } else {
                            if (ScrollerSelectIndication.this.getScrollX() + ScrollerSelectIndication.this.tabSelectPoint >= ScrollerSelectIndication.this.rightSpace) {
                                ScrollerSelectIndication scrollerSelectIndication3 = ScrollerSelectIndication.this;
                                scrollerSelectIndication3.smoothScrollToPosition(((Integer) scrollerSelectIndication3.selectPoint.get(ScrollerSelectIndication.this.count - 1)).intValue() - ScrollerSelectIndication.this.tabSelectPoint, ScrollerSelectIndication.this.count - 1);
                                break;
                            }
                            i12++;
                        }
                    }
                    ScrollerSelectIndication.this.getHandler().removeCallbacks(this);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                ScrollerSelectIndication.this.scrollType = ScrollType.FLING.ordinal();
                ScrollerSelectIndication scrollerSelectIndication4 = ScrollerSelectIndication.this;
                scrollerSelectIndication4.currentX = scrollerSelectIndication4.getScrollX();
                ScrollerSelectIndication.this.getHandler().postDelayed(this, 50L);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
    }

    /* renamed from: a */
    public static /* synthetic */ void m24521a(ScrollerSelectIndication scrollerSelectIndication, int i11, View view) {
        scrollerSelectIndication.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        scrollerSelectIndication.smoothScrollToPosition(scrollerSelectIndication.selectPoint.get(i11).intValue() - scrollerSelectIndication.tabSelectPoint, i11);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        this.selectPoint.clear();
        this.tabSelectPoint = getMeasuredWidth() / 2;
        LinearLayout linearLayout = (LinearLayout) getChildAt(0);
        for (int i15 = 0; i15 < linearLayout.getChildCount(); i15++) {
            if (linearLayout.getChildAt(i15) instanceof TextView) {
                TextView textView = (TextView) linearLayout.getChildAt(i15);
                if (textView.getVisibility() == 0) {
                    int i16 = textView.getLayoutParams().width;
                    this.tabWidth = i16;
                    List<Integer> list = this.selectPoint;
                    int i17 = this.leftSpace + (i16 / 2);
                    int i18 = this.count;
                    this.count = i18 + 1;
                    list.add(Integer.valueOf(i17 + (i18 * i16)));
                    this.selectTextView.add(textView);
                }
            } else if (linearLayout.getChildAt(i15) instanceof Space) {
                Space space = (Space) linearLayout.getChildAt(i15);
                int i19 = this.leftSpace;
                if (i19 == 0) {
                    this.leftSpace = space.getLayoutParams().width;
                } else if (this.rightSpace == 0) {
                    this.rightSpace = i19 + (this.count * this.tabWidth);
                }
            }
        }
        for (final int i21 = 0; i21 < this.selectTextView.size(); i21++) {
            this.selectTextView.get(i21).setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.camera.view.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ScrollerSelectIndication.m24521a(this.f20912a, i21, view);
                }
            });
        }
        postDelayed(new Runnable() { // from class: com.chaoxing.camera.view.ScrollerSelectIndication.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ScrollerSelectIndication scrollerSelectIndication = ScrollerSelectIndication.this;
                scrollerSelectIndication.scrollToPosition(((Integer) scrollerSelectIndication.selectPoint.get(ScrollerSelectIndication.this.currentSelected)).intValue() - ScrollerSelectIndication.this.tabSelectPoint, ScrollerSelectIndication.this.currentSelected);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, 20L);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action == 2) {
                this.scrollType = ScrollType.TOUCH_SCROLL.ordinal();
                getHandler().removeCallbacks(this.scrollRunnable);
            }
        } else {
            getHandler().post(this.scrollRunnable);
        }
        return super.onTouchEvent(motionEvent);
    }
}
