package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatSeekBar;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ClickUnableSeekBar extends AppCompatSeekBar {
    public ClickUnableSeekBar(Context context) {
        super(context);
    }

    public ClickUnableSeekBar(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public ClickUnableSeekBar(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent event) {
        if (event.getAction() == 0) {
            int i11 = getThumb().getBounds().left;
            int i12 = getThumb().getBounds().right;
            int x11 = (int) event.getX();
            if (x11 <= i11 - 5 || x11 >= i12 + 5) {
                return false;
            }
        }
        return super.dispatchTouchEvent(event);
    }
}
