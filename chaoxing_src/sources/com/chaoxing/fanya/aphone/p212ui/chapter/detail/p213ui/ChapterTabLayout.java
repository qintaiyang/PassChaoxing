package com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import com.google.android.material.tabs.TabLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChapterTabLayout extends TabLayout {

    /* renamed from: a */
    public Paint f22052a;

    /* renamed from: b */
    public int f22053b;

    public ChapterTabLayout(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final int m25906a(Context context, int dp2) {
        return (int) ((dp2 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public ChapterTabLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public ChapterTabLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        Paint paint = new Paint();
        this.f22052a = paint;
        paint.setAntiAlias(true);
        this.f22052a.setColor(-2960686);
        int iM25906a = m25906a(context, 1);
        this.f22053b = iM25906a;
        this.f22052a.setStrokeWidth(iM25906a);
    }

    @Override // com.google.android.material.tabs.TabLayout, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        getHeight();
    }
}
