package com.chaoxing.mobile.office.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PuncherNumberLayout extends LinearLayout {

    /* renamed from: a */
    public TextView f74324a;

    /* renamed from: b */
    public TextView f74325b;

    public PuncherNumberLayout(Context context) {
        this(context, null);
    }

    public PuncherNumberLayout(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: c */
    public PuncherNumberLayout m79945c(String number) {
        if (this.f74325b.getWidth() > 0) {
            TextView textView = this.f74325b;
            textView.setTextSize(m79943a(textView, number));
        }
        this.f74325b.setText(number);
        return this;
    }

    /* renamed from: d */
    public PuncherNumberLayout m79946d(String number) {
        if (this.f74324a.getWidth() > 0) {
            TextView textView = this.f74324a;
            textView.setTextSize(m79943a(textView, number));
        }
        this.f74324a.setText(number);
        return this;
    }

    public PuncherNumberLayout(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m79944b();
    }

    /* renamed from: a */
    public final float m79943a(TextView textView, String number) {
        float f11;
        float textSize = textView.getTextSize();
        if (getContext().getResources().getDisplayMetrics().density >= 3.0f) {
            f11 = 50.0f;
        } else {
            f11 = 30.0f;
        }
        float fMeasureText = textView.getPaint().measureText(number, 0, number.length());
        while (((int) fMeasureText) > textView.getWidth() - (2.0f * f11)) {
            textSize -= 1.0f;
            textView.getPaint().setTextSize(textSize);
            fMeasureText = textView.getPaint().measureText(number, 0, number.length());
        }
        if (textSize <= 0.0f) {
            textSize = textView.getTextSize();
        }
        return textSize / getContext().getResources().getDisplayMetrics().density;
    }

    /* renamed from: b */
    public final void m79944b() {
        View.inflate(getContext(), C8207R.layout.item_punch_number, this);
        this.f74325b = (TextView) findViewById(C8207R.id.punchAfterWorkTv);
        this.f74324a = (TextView) findViewById(C8207R.id.punchCardTv);
    }
}
