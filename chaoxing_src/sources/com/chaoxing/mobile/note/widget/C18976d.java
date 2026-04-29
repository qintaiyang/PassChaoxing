package com.chaoxing.mobile.note.widget;

import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.widget.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18976d extends LinkMovementMethod {

    /* renamed from: a */
    public static C18976d f69438a;

    /* renamed from: a */
    public static C18976d m74677a() {
        if (f69438a == null) {
            f69438a = new C18976d();
        }
        return f69438a;
    }

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean onTouchEvent(TextView widget, Spannable buffer, MotionEvent event) {
        boolean zOnTouchEvent = super.onTouchEvent(widget, buffer, event);
        if (!zOnTouchEvent && event.getAction() == 1) {
            ViewParent parent = widget.getParent();
            if (parent != null) {
                parent = parent.getParent();
            }
            if (parent != null) {
                parent = parent.getParent();
            }
            if (parent instanceof ViewGroup) {
                return ((ViewGroup) parent).performClick();
            }
        }
        return zOnTouchEvent;
    }
}
