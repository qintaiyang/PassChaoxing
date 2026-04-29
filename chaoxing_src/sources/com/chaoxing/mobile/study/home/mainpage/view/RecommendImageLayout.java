package com.chaoxing.mobile.study.home.mainpage.view;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.mainpage.RecommendType;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import ie.C33960f;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecommendImageLayout extends LinearLayout {

    /* renamed from: a */
    public int f82257a;

    /* renamed from: b */
    public int f82258b;

    /* renamed from: c */
    public int f82259c;

    /* renamed from: d */
    public int f82260d;

    /* renamed from: e */
    public int f82261e;

    /* renamed from: f */
    public int f82262f;

    /* renamed from: g */
    public int f82263g;

    /* renamed from: h */
    public int f82264h;

    /* renamed from: i */
    public int f82265i;

    /* renamed from: j */
    public int f82266j;

    public RecommendImageLayout(Context context) {
        this(context, null);
    }

    /* renamed from: b */
    public final int[] m88868b(int imageCount, String styleType, List<String> imageList) {
        if (imageCount == 1) {
            return RecommendType.InterfaceC22187e.f81774c.equals(styleType) ? new int[]{this.f82257a, this.f82258b} : m88869c(imageList.get(0));
        }
        if (imageCount == 2) {
            int i11 = this.f82259c;
            return new int[]{i11, i11};
        }
        int i12 = this.f82261e;
        return new int[]{i12, i12};
    }

    /* renamed from: e */
    public final void m88871e(RoundedImageView iv2, int index, int count) {
        if (count == 1) {
            int i11 = this.f82265i;
            iv2.m115392i(i11, i11, i11, i11);
            return;
        }
        if (count == 2) {
            if (index == 0) {
                int i12 = this.f82265i;
                iv2.m115392i(i12, 0.0f, i12, 0.0f);
                return;
            } else {
                int i13 = this.f82265i;
                iv2.m115392i(0.0f, i13, 0.0f, i13);
                return;
            }
        }
        if (index == 0) {
            int i14 = this.f82265i;
            iv2.m115392i(i14, 0.0f, i14, 0.0f);
        } else if (index == 1) {
            iv2.m115392i(0.0f, 0.0f, 0.0f, 0.0f);
        } else {
            int i15 = this.f82265i;
            iv2.m115392i(0.0f, i15, 0.0f, i15);
        }
    }

    public RecommendImageLayout(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: d */
    public void m88870d(List<String> imageList, String styleType) {
        if (imageList == null || imageList.isEmpty()) {
            setVisibility(8);
            return;
        }
        removeAllViews();
        int size = imageList.size();
        int[] iArrM88868b = m88868b(size, styleType, imageList);
        int i11 = iArrM88868b[0];
        int i12 = iArrM88868b[1];
        int i13 = 0;
        while (i13 < size) {
            RoundedImageView roundedImageView = new RoundedImageView(getContext());
            roundedImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            roundedImageView.setCornerRadius(this.f82265i);
            roundedImageView.setBorderWidth(C8207R.dimen.home_image_border);
            roundedImageView.setBorderColor(getResources().getColor(C8207R.color.home_image_border));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.width = i11;
            layoutParams.height = i12;
            layoutParams.leftMargin = i13 > 0 ? this.f82266j : 0;
            layoutParams.rightMargin = 0;
            roundedImageView.setLayoutParams(layoutParams);
            addView(roundedImageView);
            C26119y.m106942q(getContext(), m88867a(imageList.get(i13), i11, i12), roundedImageView, C8207R.drawable.bg_img_default);
            i13++;
        }
        setVisibility(0);
    }

    public RecommendImageLayout(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        setOrientation(0);
        setGravity(16);
        int width = C6515e.m23597b(C6515e.m23600e(context)).getWidth();
        this.f82265i = (int) C6514d.m23592a(context, 4.0f);
        this.f82266j = (int) context.getResources().getDimension(C8207R.dimen.home_image_divider);
        this.f82262f = (int) context.getResources().getDimension(C8207R.dimen.home_image_one_min_height);
        this.f82257a = (int) (width - C6514d.m23592a(context, 30.0f));
        this.f82258b = (int) context.getResources().getDimension(C8207R.dimen.home_image_max_height);
        this.f82259c = (this.f82257a - this.f82266j) / 2;
        this.f82260d = (int) context.getResources().getDimension(C8207R.dimen.home_image_Medium_height);
        this.f82261e = (this.f82257a - (this.f82266j * 2)) / 3;
        this.f82263g = (int) C6514d.m23592a(context, 202.5f);
        this.f82264h = (int) C6514d.m23592a(context, 140.0f);
    }

    /* renamed from: a */
    public final String m88867a(String imageUrl, int width, int height) {
        return ImageUrlBuilder.m98169l(imageUrl).m98180k(width).m98174e(height).m98177h(ImageUrlBuilder.ResizeMode.C).m98171b();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0077 A[PHI: r0 r1
  0x0077: PHI (r0v8 int) = (r0v7 int), (r0v9 int) binds: [B:28:0x0087, B:20:0x0073] A[DONT_GENERATE, DONT_INLINE]
  0x0077: PHI (r1v8 int) = (r1v6 int), (r1v10 int) binds: [B:28:0x0087, B:20:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int[] m88869c(String url) throws NumberFormatException {
        int i11;
        int i12;
        int i13;
        if (C33960f.m137127c(url)) {
            return new int[]{this.f82263g, this.f82264h};
        }
        int width = C6515e.m23597b(C6515e.m23600e(getContext())).getWidth();
        String queryParameter = Uri.parse(url).getQueryParameter("rw");
        String queryParameter2 = Uri.parse(url).getQueryParameter("rh");
        if (!TextUtils.isEmpty(queryParameter) && !TextUtils.isEmpty(queryParameter2)) {
            int i14 = Integer.parseInt(queryParameter);
            int i15 = Integer.parseInt(queryParameter2);
            if (i14 == 0) {
                i14 = 720;
            }
            if (i15 == 0) {
                i15 = 1280;
            }
            if (i14 == i15) {
                i11 = (int) (width * 0.6d);
                i12 = i11;
            } else if (i15 > i14) {
                double d11 = width;
                i12 = (int) (0.65d * d11);
                i13 = (i14 * i12) / i15;
                double d12 = d11 * 0.5d;
                if (i13 <= d12) {
                    i11 = (int) d12;
                } else {
                    i11 = i13;
                }
            } else if (i14 > i15) {
                i12 = (int) (width * 0.5d);
                i13 = (i14 * i12) / i15;
                if (i13 <= 0) {
                    i13 = 1;
                }
                i11 = this.f82257a;
                if (i13 <= i11) {
                }
            } else {
                i11 = 0;
                i12 = 0;
            }
            return new int[]{i11, i12};
        }
        return new int[]{this.f82263g, this.f82264h};
    }
}
