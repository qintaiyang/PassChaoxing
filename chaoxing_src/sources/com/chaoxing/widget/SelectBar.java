package com.chaoxing.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.C0264s;
import com.chaoxing.android.log.C6335d;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SelectBar extends LinearLayout {
    protected static final String TAG = "SelectBar";
    private Rect currentRect;
    private boolean moveOver;
    public int offSetX;
    private Paint paint;
    private Drawable selectedDrawable;
    private SelectedViewOnClickListener selectedViewOnClick;
    private int targetPosition;
    private Rect targetRect;
    private List<TextView> textViews;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface SelectedViewOnClickListener {
        void moveAnimationOver();

        void onClick(View view);
    }

    public SelectBar(Context context) {
        this(context, null);
    }

    private void setTextColor(View v11) {
        for (int i11 = 0; i11 < this.textViews.size(); i11++) {
            TextView textViewAt = getTextViewAt(i11);
            if (C0264s.m968a(textViewAt)) {
                if (textViewAt.equals(v11)) {
                    textViewAt.setTextColor(-1);
                } else {
                    textViewAt.setTextColor(Color.rgb(14, 111, 231));
                }
            }
        }
    }

    public SelectBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.moveOver = false;
        this.targetPosition = 0;
        setWillNotDraw(false);
        this.textViews = new ArrayList();
        Paint paint = new Paint();
        this.paint = paint;
        paint.setAntiAlias(true);
        this.offSetX = computeVerticalScrollOffset();
    }

    private void initRect(View initRectView) {
        if (this.currentRect == null) {
            this.currentRect = new Rect(initLeft(initRectView), initTop(initRectView), initRight(initRectView), initBottom(initRectView));
        }
        if (this.targetRect == null) {
            this.targetRect = new Rect(initLeft(initRectView), initTop(initRectView), initRight(initRectView), initBottom(initRectView));
        }
    }

    public Drawable getSelectedDrawable() {
        return this.selectedDrawable;
    }

    public TextView getTextViewAt(int position) {
        return this.textViews.get(position);
    }

    public void setCurItem(final int position) {
        this.targetPosition = position;
        post(new Runnable() { // from class: com.chaoxing.widget.SelectBar.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                SelectBar selectBar = SelectBar.this;
                selectBar.setRectLocation(selectBar.getTextViewAt(position), SelectBar.this.targetRect);
                SelectBar selectBar2 = SelectBar.this;
                selectBar2.setRectLocation(selectBar2.getTextViewAt(position), SelectBar.this.currentRect);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void setSelectedDrawable(Drawable selectedDrawable) {
        this.selectedDrawable = selectedDrawable;
    }

    public void setSelectedViewOnClickListener(SelectedViewOnClickListener selectedViewOnClickListener) {
        this.selectedViewOnClick = selectedViewOnClickListener;
    }

    private int initBottom(View v11) {
        return v11.getBottom();
    }

    private int initLeft(View v11) {
        return v11.getLeft();
    }

    private int initRight(View v11) {
        return v11.getRight();
    }

    private int initTop(View v11) {
        return v11.getTop();
    }

    private void initView() {
        int childCount = getChildCount();
        if (childCount != 0) {
            for (int i11 = 0; i11 < childCount; i11++) {
                if (getChildAt(i11) instanceof TextView) {
                    TextView textView = (TextView) getChildAt(i11);
                    View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.chaoxing.widget.SelectBar.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View v11) {
                            NBSActionInstrumentation.onClickEventEnter(v11);
                            SelectBar.this.changeSelectedView(((Integer) v11.getTag()).intValue());
                            if (SelectBar.this.selectedViewOnClick != null) {
                                SelectBar.this.selectedViewOnClick.onClick(v11);
                            } else {
                                C6335d.m22919d().mo22907e(SelectBar.TAG, "selectedViewOnClick is null, is it should be null?");
                            }
                            NBSActionInstrumentation.onClickEventExit();
                        }
                    };
                    textView.setTag(Integer.valueOf(this.textViews.size()));
                    textView.setOnClickListener(onClickListener);
                    this.textViews.add(textView);
                }
            }
            setTextColor(getTextViewAt(0));
            return;
        }
        throw new RuntimeException("at least put one text view in the xml for SelectBar");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRectLocation(View v11, Rect rect) {
        rect.left = initLeft(v11);
        rect.right = initRight(v11);
        rect.top = initTop(v11);
        rect.bottom = initBottom(v11);
    }

    public void changeSelectedView(int position) {
        TextView textViewAt = getTextViewAt(position);
        setRectLocation(textViewAt, this.targetRect);
        setTextColor(textViewAt);
        this.moveOver = true;
        invalidate();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth() / 10;
        this.paint.setColor(Color.rgb(14, 111, 231));
        this.paint.setStyle(Paint.Style.FILL);
        initRect(getTextViewAt(this.targetPosition));
        if (Math.abs(this.currentRect.left - this.targetRect.left) < width) {
            Rect rect = this.currentRect;
            Rect rect2 = this.targetRect;
            rect.left = rect2.left;
            rect.right = rect2.right;
        }
        Rect rect3 = this.currentRect;
        int i11 = rect3.left;
        if (i11 > this.targetRect.left) {
            rect3.left = i11 - width;
            rect3.right -= width;
            invalidate();
        }
        Rect rect4 = this.currentRect;
        int i12 = rect4.left;
        if (i12 < this.targetRect.left) {
            rect4.left = i12 + width;
            rect4.right += width;
            invalidate();
        }
        if (this.currentRect.left == this.targetRect.left && this.moveOver) {
            SelectedViewOnClickListener selectedViewOnClickListener = this.selectedViewOnClick;
            if (selectedViewOnClickListener != null) {
                selectedViewOnClickListener.moveAnimationOver();
            } else {
                C6335d.m22919d().mo22907e(TAG, "selectedViewOnClick is null, is it should be null?");
            }
            this.moveOver = false;
        }
        Drawable drawable = this.selectedDrawable;
        Rect rect5 = this.currentRect;
        drawable.setBounds(rect5.left, rect5.top, rect5.right, rect5.bottom);
        this.selectedDrawable.draw(canvas);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        initView();
    }
}
