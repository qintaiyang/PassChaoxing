package com.chaoxing.mobile.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.Gallery;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SlidePageGallery extends Gallery {
    public SlidePageGallery(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    public SlidePageGallery(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public SlidePageGallery(Context context) {
        super(context);
    }

    /* renamed from: a */
    public final boolean m93828a(MotionEvent e12, MotionEvent e22) {
        if (e22.getX() > e12.getX()) {
            return true;
        }
        return false;
    }

    @Override // android.widget.Gallery, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent e12, MotionEvent e22, float velocityX, float velocityY) {
        int i11;
        if (m93828a(e12, e22)) {
            i11 = 21;
        } else {
            i11 = 22;
        }
        onKeyDown(i11, null);
        return true;
    }
}
