package com.chaoxing.mobile.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.widget.CircleImageView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MsgImageView extends RelativeLayout {

    /* renamed from: a */
    public CircleImageView f86357a;

    /* renamed from: b */
    public ProgressBar f86358b;

    public MsgImageView(Context context) {
        super(context);
    }

    public MsgImageView(Context context, AttributeSet attrs) {
        super(context, attrs);
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(C8207R.layout.msg_imageview, this);
        this.f86357a = (CircleImageView) findViewById(C8207R.id.imageView);
        this.f86358b = (ProgressBar) findViewById(C8207R.id.progress_bar);
    }

    /* renamed from: a */
    public void m93777a(int maxWidth, int maxHeight) {
        this.f86357a.setMaxWidth(maxWidth);
        this.f86357a.setMaxHeight(maxHeight);
    }

    public ImageView getImageView() {
        return this.f86357a;
    }

    public void setImageBitmap(Bitmap bitmap) {
        this.f86357a.setImageBitmap(bitmap);
    }

    public void setImageResource(int resId) {
        this.f86357a.setImageResource(resId);
    }

    public void setProgressBarVisibility(int state) {
        this.f86358b.setVisibility(state);
    }
}
