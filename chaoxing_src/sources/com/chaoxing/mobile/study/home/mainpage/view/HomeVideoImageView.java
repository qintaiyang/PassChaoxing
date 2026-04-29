package com.chaoxing.mobile.study.home.mainpage.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendVideo;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class HomeVideoImageView extends RelativeLayout {

    /* renamed from: a */
    public int f82208a;

    /* renamed from: b */
    public int f82209b;

    /* renamed from: c */
    public int f82210c;

    /* renamed from: d */
    public RoundedImageView f82211d;

    /* renamed from: e */
    public AppCompatTextView f82212e;

    public HomeVideoImageView(Context context) {
        this(context, null);
    }

    public HomeVideoImageView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public final void m88823a(Context context, AttributeSet attrs) {
        View.inflate(context, C8207R.layout.item_recommend_video_image, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C8207R.styleable.HomeVideo);
        this.f82208a = (int) C6514d.m23592a(context, 8.0f);
        this.f82209b = (int) C6514d.m23592a(context, 5.0f);
        this.f82210c = (int) C6514d.m23592a(context, 40.0f);
        if (typedArrayObtainStyledAttributes != null) {
            this.f82208a = (int) typedArrayObtainStyledAttributes.getDimension(C8207R.styleable.HomeVideo_video_duration_margin_end, this.f82208a);
            this.f82209b = (int) typedArrayObtainStyledAttributes.getDimension(C8207R.styleable.HomeVideo_video_duration_margin_bottom, this.f82209b);
            this.f82210c = (int) typedArrayObtainStyledAttributes.getDimension(C8207R.styleable.HomeVideo_video_shadow_height, this.f82210c);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: b */
    public void m88824b(RecommendVideo video) {
        setVisibility(8);
        if (video == null) {
            return;
        }
        C26119y.m106942q(getContext(), video.getImageUrl(), this.f82211d, C8207R.drawable.bg_img_default);
        this.f82212e.setText(video.getDuration());
        setVisibility(0);
    }

    /* renamed from: c */
    public final void m88825c(Context context) {
        this.f82211d = (RoundedImageView) findViewById(C8207R.id.iv_video);
        AppCompatTextView appCompatTextView = (AppCompatTextView) findViewById(C8207R.id.tv_duration);
        this.f82212e = appCompatTextView;
        appCompatTextView.setPadding(0, 0, this.f82208a, this.f82209b);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f82212e.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        }
        layoutParams.height = this.f82210c;
        this.f82212e.setLayoutParams(layoutParams);
        this.f82211d.setBorderWidth(C8207R.dimen.home_image_border);
        this.f82211d.setBorderColor(getResources().getColor(C8207R.color.home_image_border));
    }

    public HomeVideoImageView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f82208a = 0;
        this.f82209b = 0;
        this.f82210c = 0;
        m88823a(context, attrs);
        m88825c(context);
    }

    /* renamed from: d */
    public void m88826d(int rightDp, int bottomDp) {
        this.f82208a = (int) C6514d.m23592a(getContext(), rightDp);
        int iM23592a = (int) C6514d.m23592a(getContext(), bottomDp);
        this.f82209b = iM23592a;
        this.f82212e.setPadding(0, 0, this.f82208a, iM23592a);
        invalidate();
    }

    public void setDurationShadowHeight(int dp2) {
        this.f82210c = (int) C6514d.m23592a(getContext(), dp2);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f82212e.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        }
        layoutParams.height = this.f82210c;
        invalidate();
    }
}
