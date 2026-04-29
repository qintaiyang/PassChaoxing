package com.chaoxing.mobile.main.branch.p232ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.chaoxing.android.util.C6514d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class YoungsterTextView extends AppCompatTextView {

    /* renamed from: a */
    public Paint f60326a;

    /* renamed from: b */
    public int f60327b;

    public YoungsterTextView(Context context) {
        this(context, null);
    }

    public YoungsterTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m65668e();
    }

    /* renamed from: e */
    private void m65668e() {
        Paint paint = new Paint();
        this.f60326a = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f60326a.setColor(-6710887);
        this.f60327b = (int) C6514d.m23592a(getContext(), 5.0f);
        setPadding((int) ((r0 * 2) + C6514d.m23592a(getContext(), 10.0f)), 0, 0, 0);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int lineHeight = getLineHeight();
        int i11 = this.f60327b;
        canvas.drawCircle(i11, lineHeight / 2, i11, this.f60326a);
    }
}
