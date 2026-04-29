package com.chaoxing.aivoiceui.p176ui.chat.selection;

import android.text.Layout;
import android.widget.TextView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5561p {
    /* renamed from: c */
    public static boolean m18301c(Layout layout, int i9) {
        return i9 > 0 && layout.getLineForOffset(i9) == layout.getLineForOffset(i9 - 1) + 1;
    }

    /* renamed from: a */
    public static int m18299a(TextView textView, int i9, int i10, int i11) {
        Layout layout = textView.getLayout();
        if (layout == null) {
            return -1;
        }
        int lineForVertical = layout.getLineForVertical(i10);
        if (m18301c(layout, i11)) {
            int primaryHorizontal = (int) layout.getPrimaryHorizontal(i11 - 1);
            int lineRight = (int) layout.getLineRight(lineForVertical);
            if (i9 > lineRight - ((lineRight - primaryHorizontal) / 2)) {
                i11--;
            }
        }
        int lineForOffset = layout.getLineForOffset(i11);
        int lineTop = layout.getLineTop(lineForOffset);
        int lineBottom = layout.getLineBottom(lineForOffset);
        int i12 = (lineBottom - lineTop) / 2;
        if ((lineForVertical == lineForOffset + 1 && i10 - lineBottom < i12) || (lineForVertical == lineForOffset - 1 && lineTop - i10 < i12)) {
            lineForVertical = lineForOffset;
        }
        int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, i9);
        if (offsetForHorizontal < textView.getText().length() - 1) {
            int i13 = offsetForHorizontal + 1;
            if (m18301c(layout, i13)) {
                int primaryHorizontal2 = (int) layout.getPrimaryHorizontal(offsetForHorizontal);
                int lineRight2 = (int) layout.getLineRight(lineForVertical);
                if (i9 > lineRight2 - ((lineRight2 - primaryHorizontal2) / 2)) {
                    return i13;
                }
            }
        }
        return offsetForHorizontal;
    }

    /* renamed from: b */
    public static int m18300b(TextView textView, int i9, int i10) {
        Layout layout = textView.getLayout();
        if (layout != null) {
            int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(i10), i9);
            if (((int) layout.getPrimaryHorizontal(offsetForHorizontal)) > i9) {
                return layout.getOffsetToLeftOf(offsetForHorizontal);
            }
            return offsetForHorizontal;
        }
        return -1;
    }
}
