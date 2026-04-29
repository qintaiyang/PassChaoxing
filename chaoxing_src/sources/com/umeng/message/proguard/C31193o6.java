package com.umeng.message.proguard;

import android.app.Application;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.umeng.message.push.C31318R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.o6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31193o6 extends C31214q5 {

    /* renamed from: c */
    public final ImageView f120122c;

    /* renamed from: d */
    public final ImageView f120123d;

    /* renamed from: e */
    public final ImageView f120124e;

    public void setAdImage(Bitmap bitmap) {
        if (bitmap == null || bitmap.getWidth() == 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.f120123d.getLayoutParams();
        int iM126813a = AbstractC31231s0.m126813a(64.0f);
        layoutParams.width = iM126813a;
        layoutParams.height = Math.min((bitmap.getHeight() * iM126813a) / bitmap.getWidth(), layoutParams.width * 2);
        this.f120123d.setLayoutParams(layoutParams);
        this.f120123d.setScaleType(ImageView.ScaleType.FIT_XY);
        this.f120123d.setImageBitmap(bitmap);
    }

    public void setAdMarkVisibility(boolean z11) {
        ImageView imageView = this.f120124e;
        if (imageView != null) {
            if (z11) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
        }
    }

    public void setCloseClickListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.f120122c;
        if (imageView != null) {
            imageView.setTag(onClickListener);
            this.f120122c.setOnClickListener(onClickListener);
        }
    }

    public void setIconClickListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.f120123d;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        }
    }

    public C31193o6(Application application) {
        super(application);
        View.inflate(getContext(), C31318R.layout.umeng_p_fi_layout, this);
        this.f120122c = (ImageView) findViewById(C31318R.id.umeng_fi_close);
        this.f120123d = (ImageView) findViewById(C31318R.id.umeng_fi_img);
        this.f120124e = (ImageView) findViewById(C31318R.id.umeng_fi_mark);
    }
}
