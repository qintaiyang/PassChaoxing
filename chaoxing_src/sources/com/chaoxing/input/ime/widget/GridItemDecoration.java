package com.chaoxing.input.ime.widget;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class GridItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    public final int f24659a;

    /* renamed from: b */
    public final Rect f24660b = new Rect();

    /* renamed from: c */
    public final Paint f24661c;

    public GridItemDecoration(String str, int i11) {
        Paint paint = new Paint(1);
        this.f24661c = paint;
        this.f24659a = i11;
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(Color.parseColor(str));
    }

    private void drawHorizontal(Canvas canvas, RecyclerView recyclerView) {
        canvas.save();
        int childCount = recyclerView.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = recyclerView.getChildAt(i11);
            recyclerView.getDecoratedBoundsWithMargins(childAt, this.f24660b);
            int i12 = this.f24660b.left;
            int width = childAt.getWidth() + i12;
            canvas.drawRect(i12, this.f24660b.bottom, width, this.f24659a + r4, this.f24661c);
        }
        canvas.restore();
    }

    public final void drawVertical(Canvas canvas, RecyclerView recyclerView) {
        canvas.save();
        int childCount = recyclerView.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = recyclerView.getChildAt(i11);
            recyclerView.getDecoratedBoundsWithMargins(childAt, this.f24660b);
            int i12 = this.f24660b.top;
            int height = childAt.getHeight() + i12;
            canvas.drawRect(this.f24660b.right, i12, this.f24659a + r4, height, this.f24661c);
        }
        canvas.restore();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDrawOver(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        drawVertical(canvas, recyclerView);
        drawHorizontal(canvas, recyclerView);
    }
}
