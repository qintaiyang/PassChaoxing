package com.chaoxing.mobile.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.RadioButton;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RadioButtonCenter extends RadioButton {

    /* renamed from: a */
    public Drawable f86400a;

    public void setCenterDrawable(Drawable d11) {
        this.f86400a = d11;
    }

    public RadioButtonCenter(Context context, AttributeSet attrs) {
        super(context, attrs);
        setButtonDrawable(C8207R.color.transparent);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        int height;
        super.onDraw(canvas);
        Drawable drawable = this.f86400a;
        if (drawable != null) {
            drawable.setState(getDrawableState());
            int gravity = getGravity() & 112;
            int intrinsicHeight = this.f86400a.getIntrinsicHeight();
            if (gravity != 16) {
                if (gravity != 80) {
                    height = 0;
                } else {
                    height = getHeight() - intrinsicHeight;
                }
            } else {
                height = (getHeight() - intrinsicHeight) / 2;
            }
            int intrinsicWidth = this.f86400a.getIntrinsicWidth();
            int width = (getWidth() - intrinsicWidth) / 2;
            this.f86400a.setBounds(width, height, intrinsicWidth + width, intrinsicHeight + height);
            this.f86400a.draw(canvas);
        }
    }
}
