package com.chaoxing.mobile.chat.p217ui.picker;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.chat.p217ui.picker.CalendarView;
import com.p434rd.animation.type.C29916b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class DatePickerItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a */
    public Paint f33271a = new Paint();

    /* renamed from: b */
    public Paint f33272b = new Paint();

    /* renamed from: c */
    public Paint f33273c = new Paint();

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDrawOver(@NonNull Canvas c11, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
        String strM139349g;
        int top2;
        super.onDrawOver(c11, parent, state);
        if (parent.getChildCount() <= 0) {
            return;
        }
        float f11 = parent.getContext().getResources().getDisplayMetrics().density;
        int i11 = (int) ((50 * f11) + 0.5f);
        CalendarView.CalendarAdapter calendarAdapter = (CalendarView.CalendarAdapter) parent.getAdapter();
        String strM139349g2 = calendarAdapter.f33252a.get(parent.getChildAdapterPosition(parent.getChildAt(0))).m139349g();
        int i12 = 0;
        while (true) {
            if (i12 >= parent.getChildCount()) {
                strM139349g = "";
                top2 = 0;
                break;
            }
            View childAt = parent.getChildAt(i12);
            if (2 == parent.getChildViewHolder(childAt).getItemViewType()) {
                strM139349g = calendarAdapter.f33252a.get(parent.getChildAdapterPosition(childAt)).m139349g();
                top2 = childAt.getTop();
                break;
            }
            i12++;
        }
        int i13 = 0 - ((strM139349g.equals(strM139349g2) || top2 >= i11) ? 0 : i11 - top2);
        c11.drawRect(parent.getLeft(), i13, parent.getRight(), i13 + i11, this.f33271a);
        this.f33272b.setTextAlign(Paint.Align.CENTER);
        this.f33272b.setTextSize((f11 * 15.0f) + 0.5f);
        c11.drawText(strM139349g2, parent.getRight() / 2, r6 / 2, this.f33272b);
    }

    public DatePickerItemDecoration() {
        this.f33271a.setColor(Color.parseColor(C29916b.f113391i));
        this.f33271a.setStyle(Paint.Style.FILL);
        this.f33272b.setColor(Color.parseColor("#333333"));
        this.f33272b.setAntiAlias(true);
        this.f33273c.setAntiAlias(true);
        this.f33273c.setColor(Color.parseColor("#dddddd"));
    }
}
