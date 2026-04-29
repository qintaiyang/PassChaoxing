package com.chaoxing.mobile.note.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ReplyItemTextView extends AppCompatTextView {

    /* renamed from: i */
    public static int f68232i = 7;

    /* renamed from: j */
    public static String f68233j = "...";

    /* renamed from: a */
    public boolean f68234a;

    /* renamed from: b */
    public CharSequence f68235b;

    /* renamed from: c */
    public int f68236c;

    /* renamed from: d */
    public int f68237d;

    /* renamed from: e */
    public TextView.BufferType f68238e;

    /* renamed from: f */
    public MutableLiveData<Boolean> f68239f;

    /* renamed from: g */
    public Drawable f68240g;

    /* renamed from: h */
    public float f68241h;

    public ReplyItemTextView(Context context) {
        this(context, null);
    }

    /* renamed from: e */
    public final void m74015e() {
        int alpha = 0;
        View view = this;
        while (true) {
            if ((view.getBackground() != null && (alpha = view.getBackground().getAlpha()) != 0) || view.getParent() == null) {
                break;
            } else {
                view = (View) view.getParent();
            }
        }
        if (alpha == 0) {
            this.f68240g = new ColorDrawable(-1);
        } else {
            this.f68240g = view.getBackground();
        }
    }

    public ReplyItemTextView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.f68239f = new MutableLiveData<>();
        if (getMaxLines() > 0) {
            f68232i = getMaxLines();
        }
        setEllipsize(TextUtils.TruncateAt.END);
        this.f68241h = getPaint().measureText(f68233j);
    }

    /* renamed from: f */
    public boolean m74016f() {
        return this.f68234a;
    }

    /* renamed from: g */
    public void m74017g(boolean show) {
        this.f68234a = show;
        if (show) {
            setMaxLines(Integer.MAX_VALUE);
        } else {
            setMaxLines(f68232i);
        }
        if (TextUtils.isEmpty(this.f68235b)) {
            return;
        }
        setText(this.f68235b);
    }

    public LiveData<Boolean> getIsEllipsizedLiveData() {
        return this.f68239f;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f68240g == null) {
            m74015e();
        }
        if (getLineCount() > f68232i) {
            this.f68239f.postValue(Boolean.TRUE);
        }
        if (!this.f68234a) {
            Layout layout = getLayout();
            int lineCount = getLineCount();
            int i11 = f68232i;
            if (lineCount > i11) {
                float lineRight = layout.getLineRight(i11 - 1);
                float width = layout.getWidth() - this.f68241h;
                if (lineRight > width) {
                    int lineStart = layout.getLineStart(f68232i - 1);
                    for (int lineEnd = layout.getLineEnd(f68232i - 1) - 1; lineEnd >= lineStart; lineEnd--) {
                        lineRight = getPaint().measureText(this.f68235b, lineStart, lineEnd);
                        if (lineRight <= width) {
                            break;
                        }
                    }
                }
                Rect rect = new Rect();
                layout.getLineBounds(f68232i - 1, rect);
                rect.left = (int) lineRight;
                rect.right = layout.getWidth();
                this.f68240g.setBounds(rect);
                this.f68240g.draw(canvas);
                canvas.drawText(f68233j, rect.left, layout.getLineBaseline(f68232i - 1), getPaint());
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onLayout(boolean changed, int left, int top2, int right, int bottom) {
        super.onLayout(changed, left, top2, right, bottom);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence text, TextView.BufferType type) {
        super.setText(text, type);
        this.f68238e = type;
        this.f68235b = text;
        this.f68237d = 0;
        this.f68236c = 0;
        MutableLiveData<Boolean> mutableLiveData = this.f68239f;
        if (mutableLiveData != null) {
            mutableLiveData.postValue(Boolean.FALSE);
        }
    }

    @Override // android.view.View
    public void scrollTo(int x11, int y11) {
    }
}
