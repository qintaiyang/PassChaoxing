package com.chaoxing.fanya.aphone.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import com.chaoxing.android.log.C6335d;
import com.nostra13.universalimageloader.core.DisplayImageOptions;
import com.nostra13.universalimageloader.core.display.RoundedBitmapDisplayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CircleAsyncImageView extends AsyncImageView {
    @Override // com.chaoxing.fanya.aphone.view.AsyncImageView
    /* renamed from: a */
    public void mo27430a(String url, int defaultImage) {
        if (defaultImage != -1) {
            setImageResource(defaultImage);
        } else {
            setImageBitmap(null);
        }
        try {
            DisplayImageOptions.Builder builderBitmapConfig = new DisplayImageOptions.Builder().cacheInMemory().cacheOnDisc().bitmapConfig(Bitmap.Config.RGB_565);
            if (defaultImage != -1) {
                builderBitmapConfig.showStubImage(defaultImage).showImageForEmptyUri(defaultImage).showImageOnFail(defaultImage);
            }
            builderBitmapConfig.displayer(new RoundedBitmapDisplayer(90));
            this.f23488c.displayImage(url, this, builderBitmapConfig.build(), this);
        } catch (Throwable th2) {
            C6335d.m22919d().mo22955z(null, th2);
        }
    }

    public CircleAsyncImageView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }
}
