package com.chaoxing.fanya.aphone.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.chaoxing.android.log.C6335d;
import com.fanzhou.util.C26119y;
import com.nostra13.universalimageloader.core.DisplayImageOptions;
import com.nostra13.universalimageloader.core.ImageLoader;
import com.nostra13.universalimageloader.core.assist.FailReason;
import com.nostra13.universalimageloader.core.listener.ImageLoadingListener;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AsyncImageView extends ImageView implements ImageLoadingListener {

    /* renamed from: a */
    public float f23486a;

    /* renamed from: b */
    public int f23487b;

    /* renamed from: c */
    public ImageLoader f23488c;

    /* renamed from: a */
    public void mo27430a(String url, int defaultImage) {
        if (defaultImage != 0) {
            setImageResource(defaultImage);
        } else {
            setImageBitmap(null);
        }
        try {
            DisplayImageOptions.Builder builderBitmapConfig = new DisplayImageOptions.Builder().cacheInMemory().cacheOnDisc().bitmapConfig(Bitmap.Config.RGB_565);
            if (defaultImage != 0) {
                builderBitmapConfig.showStubImage(defaultImage).showImageForEmptyUri(defaultImage).showImageOnFail(defaultImage);
            }
            builderBitmapConfig.build();
            C26119y.m106942q(getContext(), url, this, defaultImage);
        } catch (Throwable th2) {
            C6335d.m22919d().mo22955z(null, th2);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int defaultSize = View.getDefaultSize(-1, widthMeasureSpec);
        int defaultSize2 = View.getDefaultSize(-1, heightMeasureSpec);
        if (this.f23486a != 0.0f) {
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int paddingTop = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            if (this.f23487b == 0 && defaultSize > 0) {
                defaultSize2 = ((int) (((defaultSize - paddingLeft) - paddingRight) / this.f23486a)) + paddingTop + paddingBottom;
            } else if (defaultSize2 > 0) {
                defaultSize = ((int) (((defaultSize2 - paddingTop) - paddingBottom) * this.f23486a)) + paddingLeft + paddingRight;
            }
        }
        setMeasuredDimension(defaultSize, defaultSize2);
    }

    public void setImageUrl(String url) {
        mo27430a(url, 0);
    }

    public AsyncImageView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f23488c = ImageLoader.getInstance();
        String attributeValue = attrs.getAttributeValue(null, "width_height_ratio");
        if (attributeValue != null) {
            try {
                this.f23486a = Float.parseFloat(attributeValue);
            } catch (NumberFormatException e11) {
                this.f23486a = 0.0f;
                C6335d.m22919d().mo22955z("width_height_ratio must be float:", e11);
            }
        }
        if (this.f23486a != 0.0f) {
            String attributeValue2 = attrs.getAttributeValue(null, "ratio_reference");
            if ("width".equalsIgnoreCase(attributeValue2)) {
                this.f23487b = 0;
                return;
            }
            if ("height".equalsIgnoreCase(attributeValue2)) {
                this.f23487b = 1;
                return;
            }
            this.f23487b = 0;
            C6335d.m22919d().mo22954v("ratio_reference must be width or heigth:ratio_reference=\"" + attributeValue2 + "\"");
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.nostra13.universalimageloader.core.listener.ImageLoadingListener
    public void onLoadingCancelled(String imageUri, View view) {
    }

    @Override // com.nostra13.universalimageloader.core.listener.ImageLoadingListener
    public void onLoadingStarted(String imageUri, View view) {
    }

    @Override // com.nostra13.universalimageloader.core.listener.ImageLoadingListener
    public void onLoadingComplete(String imageUri, View view, Bitmap loadedImage) {
    }

    @Override // com.nostra13.universalimageloader.core.listener.ImageLoadingListener
    public void onLoadingFailed(String imageUri, View view, FailReason failReason) {
    }
}
