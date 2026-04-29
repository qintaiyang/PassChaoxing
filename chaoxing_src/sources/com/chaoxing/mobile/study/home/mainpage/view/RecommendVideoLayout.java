package com.chaoxing.mobile.study.home.mainpage.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendVideo;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.makeramen.roundedimageview.RoundedImageView;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecommendVideoLayout extends LinearLayout {

    /* renamed from: a */
    public int f82267a;

    /* renamed from: b */
    public int f82268b;

    /* renamed from: c */
    public int f82269c;

    /* renamed from: d */
    public int f82270d;

    /* renamed from: e */
    public int f82271e;

    /* renamed from: f */
    public int f82272f;

    /* renamed from: g */
    public int f82273g;

    /* renamed from: h */
    public int f82274h;

    public RecommendVideoLayout(Context context) {
        this(context, null);
    }

    /* renamed from: b */
    public final int[] m88873b(int imageCount) {
        if (imageCount == 1) {
            return new int[]{this.f82267a, this.f82268b};
        }
        if (imageCount == 2) {
            int i11 = this.f82269c;
            return new int[]{i11, i11};
        }
        int i12 = this.f82271e;
        return new int[]{i12, i12};
    }

    /* renamed from: c */
    public final void m88874c(RoundedImageView iv2, int index, int count) {
        if (count == 1) {
            int i11 = this.f82273g;
            iv2.m115392i(i11, i11, i11, i11);
            return;
        }
        if (count == 2) {
            if (index == 0) {
                int i12 = this.f82273g;
                iv2.m115392i(i12, 0.0f, i12, 0.0f);
                return;
            } else {
                int i13 = this.f82273g;
                iv2.m115392i(0.0f, i13, 0.0f, i13);
                return;
            }
        }
        if (index == 0) {
            int i14 = this.f82273g;
            iv2.m115392i(i14, 0.0f, i14, 0.0f);
        } else if (index == 1) {
            iv2.m115392i(0.0f, 0.0f, 0.0f, 0.0f);
        } else {
            int i15 = this.f82273g;
            iv2.m115392i(0.0f, i15, 0.0f, i15);
        }
    }

    public RecommendVideoLayout(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public void setImages(List<RecommendVideo> imageList) {
        if (imageList == null || imageList.isEmpty()) {
            setVisibility(8);
            return;
        }
        removeAllViews();
        int size = imageList.size();
        int[] iArrM88873b = m88873b(size);
        int i11 = iArrM88873b[0];
        int i12 = iArrM88873b[1];
        int i13 = 0;
        while (i13 < size) {
            RecommendVideo recommendVideo = imageList.get(i13);
            HomeVideoImageView homeVideoImageView = new HomeVideoImageView(getContext());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.width = i11;
            layoutParams.height = i12;
            layoutParams.leftMargin = i13 > 0 ? this.f82274h : 0;
            layoutParams.rightMargin = 0;
            homeVideoImageView.setLayoutParams(layoutParams);
            addView(homeVideoImageView);
            recommendVideo.setImageUrl(m88872a(recommendVideo.getImageUrl(), i11, i12));
            homeVideoImageView.m88824b(recommendVideo);
            i13++;
        }
        setVisibility(0);
    }

    public RecommendVideoLayout(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        setOrientation(0);
        setGravity(16);
        int width = C6515e.m23597b(C6515e.m23600e(context)).getWidth();
        this.f82273g = (int) C6514d.m23592a(context, 4.0f);
        this.f82274h = (int) context.getResources().getDimension(C8207R.dimen.home_image_divider);
        this.f82272f = (int) context.getResources().getDimension(C8207R.dimen.home_image_one_min_height);
        this.f82267a = (int) (width - C6514d.m23592a(context, 30.0f));
        this.f82268b = (int) context.getResources().getDimension(C8207R.dimen.home_image_max_height);
        this.f82269c = (this.f82267a - this.f82274h) / 2;
        this.f82270d = (int) context.getResources().getDimension(C8207R.dimen.home_image_Medium_height);
        this.f82271e = (this.f82267a - (this.f82274h * 2)) / 3;
    }

    /* renamed from: a */
    public final String m88872a(String imageUrl, int width, int height) {
        return ImageUrlBuilder.m98169l(imageUrl).m98180k(width).m98174e(height).m98177h(ImageUrlBuilder.ResizeMode.C).m98171b();
    }
}
