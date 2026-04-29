package rw;

import android.graphics.Rect;
import android.view.View;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rw.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C39620a {
    /* renamed from: a */
    public static void m160853a(@NonNull PopupWindow popupWindow, @NonNull View parent) {
        m160854b(popupWindow, parent, 0, 0);
    }

    /* renamed from: b */
    public static void m160854b(@NonNull PopupWindow popupWindow, @NonNull View parent, int xoff, int yoff) {
        Rect rect = new Rect();
        parent.getWindowVisibleDisplayFrame(rect);
        Rect rect2 = new Rect();
        parent.getGlobalVisibleRect(rect2);
        popupWindow.setHeight(rect.bottom - rect2.bottom);
        popupWindow.showAtLocation(parent, 8388659, xoff, rect2.bottom + yoff);
    }

    /* renamed from: c */
    public static void m160855c(PopupWindow popupWindow, View parent, View backgroundView) {
        View contentView = popupWindow.getContentView();
        contentView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredHeight = contentView.getMeasuredHeight();
        Rect rect = new Rect();
        parent.getGlobalVisibleRect(rect);
        if (rect.top >= measuredHeight) {
            backgroundView.setBackgroundResource(C25727R.drawable.popupwindow_bg_selection_down);
            popupWindow.showAtLocation(parent, 49, 0, rect.top - measuredHeight);
            return;
        }
        Rect rect2 = new Rect();
        parent.getWindowVisibleDisplayFrame(rect2);
        backgroundView.setBackgroundResource(C25727R.drawable.popupwindow_bg_selection_up);
        int i11 = rect2.bottom;
        int i12 = rect.bottom;
        if (i11 - i12 >= measuredHeight) {
            popupWindow.showAtLocation(parent, 49, 0, i12 + measuredHeight);
        } else {
            popupWindow.showAtLocation(parent, 49, 0, rect.top + measuredHeight);
        }
    }
}
