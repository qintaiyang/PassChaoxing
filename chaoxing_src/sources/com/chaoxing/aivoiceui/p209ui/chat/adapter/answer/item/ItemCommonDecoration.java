package com.chaoxing.aivoiceui.p209ui.chat.adapter.answer.item;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.aicommon.utils.C5659d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ItemCommonDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    public final int f18020a;

    /* renamed from: b */
    public Paint f18021b;

    /* renamed from: c */
    public C6029a f18022c;

    /* renamed from: d */
    public boolean f18023d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.adapter.answer.item.ItemCommonDecoration$a */
    public static class C6029a {

        /* renamed from: a */
        public float f18024a = 1.0f;

        /* renamed from: b */
        public float f18025b = 10.0f;

        /* renamed from: c */
        @ColorInt
        public int f18026c = -657672;
    }

    public ItemCommonDecoration(Context context, int i11) {
        this.f18020a = (int) C5659d.m18810a(context, i11);
    }

    /* renamed from: a */
    public void m21049a(boolean z11) {
        this.f18023d = z11;
    }

    public ItemCommonDecoration(Context context, int i11, C6029a c6029a) {
        this(context, i11);
        this.f18022c = c6029a;
        Paint paint = new Paint();
        this.f18021b = paint;
        paint.setColor(c6029a.f18026c);
        this.f18021b.setStrokeWidth(c6029a.f18024a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        int i11;
        if (recyclerView.getChildAdapterPosition(view) == 0) {
            i11 = 0;
        } else {
            i11 = this.f18020a;
        }
        rect.top = i11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        Canvas canvas2;
        super.onDraw(canvas, recyclerView, state);
        if (this.f18023d && this.f18022c != null) {
            int childCount = recyclerView.getChildCount();
            int i11 = 0;
            while (i11 < childCount) {
                View childAt = recyclerView.getChildAt(i11);
                if (childAt == null || recyclerView.getChildAdapterPosition(childAt) == 0) {
                    canvas2 = canvas;
                } else {
                    canvas2 = canvas;
                    canvas2.drawLine(childAt.getLeft() + this.f18022c.f18025b, childAt.getTop() - (this.f18020a / 2.0f), childAt.getRight() - this.f18022c.f18025b, childAt.getTop(), this.f18021b);
                }
                i11++;
                canvas = canvas2;
            }
        }
    }
}
