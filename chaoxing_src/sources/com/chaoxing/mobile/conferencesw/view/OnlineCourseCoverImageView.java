package com.chaoxing.mobile.conferencesw.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class OnlineCourseCoverImageView extends AppCompatImageView {
    public OnlineCourseCoverImageView(Context context) {
        super(context);
    }

    public OnlineCourseCoverImageView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int visibility) {
        boolean z11;
        super.setVisibility(visibility);
        AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("imageView-visivility:");
        if (visibility == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        sb2.append(z11);
        sb2.append("  ");
        sb2.append(getWidth());
        sb2.append(",");
        sb2.append(getHeight());
        abstractC6346oM22919d.mo22909i("OnlineCourseSurfaceView", sb2.toString());
    }
}
