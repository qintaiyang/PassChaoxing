package com.chaoxing.aivoiceui.p209ui.chat.selection;

import android.text.Layout;
import android.widget.TextView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6087p {
    /* renamed from: c */
    public static boolean m21550c(Layout layout, int i11) {
        return i11 > 0 && layout.getLineForOffset(i11) == layout.getLineForOffset(i11 - 1) + 1;
    }

    /* renamed from: a */
    public static int m21548a(TextView textView, int i11, int i12, int i13) {
        Layout layout = textView.getLayout();
        if (layout == null) {
            return -1;
        }
        int lineForVertical = layout.getLineForVertical(i12);
        if (m21550c(layout, i13)) {
            int primaryHorizontal = (int) layout.getPrimaryHorizontal(i13 - 1);
            int lineRight = (int) layout.getLineRight(lineForVertical);
            if (i11 > lineRight - ((lineRight - primaryHorizontal) / 2)) {
                i13--;
            }
        }
        int lineForOffset = layout.getLineForOffset(i13);
        int lineTop = layout.getLineTop(lineForOffset);
        int lineBottom = layout.getLineBottom(lineForOffset);
        int i14 = (lineBottom - lineTop) / 2;
        if ((lineForVertical == lineForOffset + 1 && i12 - lineBottom < i14) || (lineForVertical == lineForOffset - 1 && lineTop - i12 < i14)) {
            lineForVertical = lineForOffset;
        }
        int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, i11);
        if (offsetForHorizontal < textView.getText().length() - 1) {
            int i15 = offsetForHorizontal + 1;
            if (m21550c(layout, i15)) {
                int primaryHorizontal2 = (int) layout.getPrimaryHorizontal(offsetForHorizontal);
                int lineRight2 = (int) layout.getLineRight(lineForVertical);
                if (i11 > lineRight2 - ((lineRight2 - primaryHorizontal2) / 2)) {
                    return i15;
                }
            }
        }
        return offsetForHorizontal;
    }

    /* renamed from: b */
    public static int m21549b(TextView textView, int i11, int i12) {
        Layout layout = textView.getLayout();
        if (layout != null) {
            int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(i12), i11);
            if (((int) layout.getPrimaryHorizontal(offsetForHorizontal)) > i11) {
                return layout.getOffsetToLeftOf(offsetForHorizontal);
            }
            return offsetForHorizontal;
        }
        return -1;
    }
}
