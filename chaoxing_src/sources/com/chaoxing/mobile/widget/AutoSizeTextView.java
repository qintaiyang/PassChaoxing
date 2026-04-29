package com.chaoxing.mobile.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.chaoxing.android.util.C6514d;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AutoSizeTextView extends AppCompatTextView {

    /* renamed from: a */
    public int f86191a;

    /* renamed from: b */
    public int f86192b;

    /* renamed from: c */
    public int f86193c;

    /* renamed from: d */
    public int f86194d;

    /* renamed from: e */
    public boolean f86195e;

    /* renamed from: f */
    public Handler f86196f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.widget.AutoSizeTextView$a */
    public class RunnableC23370a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC23370a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(AutoSizeTextView.this.getContext())) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (AutoSizeTextView.this.getLineCount() > 1) {
                AutoSizeTextView.this.setTextSize(0, r0.f86192b);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public AutoSizeTextView(Context context) {
        this(context, null);
    }

    public AutoSizeTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f86195e = false;
        this.f86196f = new Handler();
        setMaxLines(2);
        if (attrs == null) {
            this.f86191a = (int) C6514d.m23595d(getContext(), 18.0f);
            this.f86192b = (int) C6514d.m23595d(getContext(), 14.0f);
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C25727R.styleable.AutoSizeTextView);
        this.f86191a = typedArrayObtainStyledAttributes.getDimensionPixelSize(C25727R.styleable.AutoSizeTextView_maxTextSize, (int) C6514d.m23595d(getContext(), 18.0f));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C25727R.styleable.AutoSizeTextView_minTextSize, (int) C6514d.m23595d(getContext(), 14.0f));
        this.f86192b = dimensionPixelSize;
        if (this.f86191a < dimensionPixelSize) {
            this.f86191a = dimensionPixelSize;
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        this.f86193c = widthMeasureSpec;
        this.f86194d = heightMeasureSpec;
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    public void setAutoSizeEnable(boolean autoSizeEnable) {
        this.f86195e = autoSizeEnable;
    }

    @Override // android.widget.TextView
    public void setText(CharSequence text, TextView.BufferType type) {
        super.setText(text, type);
        if (this.f86195e) {
            setTextSize(0, this.f86191a);
            Handler handler = this.f86196f;
            if (handler != null) {
                handler.postDelayed(new RunnableC23370a(), 100L);
            }
        }
    }
}
