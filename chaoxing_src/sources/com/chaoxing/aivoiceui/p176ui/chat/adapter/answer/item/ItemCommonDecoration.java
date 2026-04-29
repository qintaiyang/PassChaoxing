package com.chaoxing.aivoiceui.p176ui.chat.adapter.answer.item;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicommon.utils.C5133d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ItemCommonDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    public final int f16293a;

    /* renamed from: b */
    public Paint f16294b;

    /* renamed from: c */
    public C5503a f16295c;

    /* renamed from: d */
    public boolean f16296d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.adapter.answer.item.ItemCommonDecoration$a */
    public static class C5503a {

        /* renamed from: a */
        public float f16297a = 1.0f;

        /* renamed from: b */
        public float f16298b = 10.0f;

        /* renamed from: c */
        @ColorInt
        public int f16299c = -657672;
    }

    public ItemCommonDecoration(Context context, int i9) {
        this.f16293a = (int) C5133d.m15540a(context, i9);
    }

    /* renamed from: a */
    public void m17798a(boolean z9) {
        this.f16296d = z9;
    }

    public ItemCommonDecoration(Context context, int i9, C5503a c5503a) {
        this(context, i9);
        this.f16295c = c5503a;
        Paint paint = new Paint();
        this.f16294b = paint;
        paint.setColor(c5503a.f16299c);
        this.f16294b.setStrokeWidth(c5503a.f16297a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        int i9;
        if (recyclerView.getChildAdapterPosition(view) == 0) {
            i9 = 0;
        } else {
            i9 = this.f16293a;
        }
        rect.top = i9;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        Canvas canvas2;
        super.onDraw(canvas, recyclerView, state);
        if (this.f16296d && this.f16295c != null) {
            int childCount = recyclerView.getChildCount();
            int i9 = 0;
            while (i9 < childCount) {
                View childAt = recyclerView.getChildAt(i9);
                if (childAt == null || recyclerView.getChildAdapterPosition(childAt) == 0) {
                    canvas2 = canvas;
                } else {
                    canvas2 = canvas;
                    canvas2.drawLine(childAt.getLeft() + this.f16295c.f16298b, childAt.getTop() - (this.f16293a / 2.0f), childAt.getRight() - this.f16295c.f16298b, childAt.getTop(), this.f16294b);
                }
                i9++;
                canvas = canvas2;
            }
        }
    }
}
