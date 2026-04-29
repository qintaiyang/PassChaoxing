package com.chaoxing.mobile.study.home.mainpage2.active;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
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
public class HotImageLayout extends LinearLayout {

    /* renamed from: a */
    public int f82561a;

    /* renamed from: b */
    public int f82562b;

    /* renamed from: c */
    public int f82563c;

    /* renamed from: d */
    public int f82564d;

    /* renamed from: e */
    public int f82565e;

    /* renamed from: f */
    public int f82566f;

    /* renamed from: g */
    public int f82567g;

    /* renamed from: h */
    public int f82568h;

    /* renamed from: i */
    public int f82569i;

    public HotImageLayout(Context context) {
        this(context, null);
    }

    /* renamed from: c */
    public final int[] m89282c(int imageCount, String styleType, List<String> imageList) {
        if (imageCount == 1) {
            return RecommendType.InterfaceC22187e.f81774c.equals(styleType) ? new int[]{this.f82561a, this.f82562b} : m89283d(imageList.get(0));
        }
        if (imageCount == 2) {
            int i11 = this.f82563c;
            return new int[]{i11, i11};
        }
        int i12 = this.f82565e;
        return new int[]{i12, i12};
    }

    public HotImageLayout(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: b */
    public final View m89281b(List<String> imageList, int width, int height, int topMargin) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        int i11 = 0;
        while (i11 < imageList.size()) {
            RoundedImageView roundedImageView = new RoundedImageView(getContext());
            roundedImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            roundedImageView.setBorderWidth(C8207R.dimen.home_image_border);
            roundedImageView.setBorderColor(getResources().getColor(C8207R.color.home_image_border));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.width = width;
            layoutParams.height = height;
            layoutParams.leftMargin = i11 > 0 ? this.f82569i : 0;
            layoutParams.rightMargin = 0;
            layoutParams.topMargin = topMargin;
            roundedImageView.setLayoutParams(layoutParams);
            linearLayout.addView(roundedImageView);
            C26119y.m106942q(getContext(), m89280a(imageList.get(i11), width, height), roundedImageView, C8207R.drawable.bg_img_default);
            i11++;
        }
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        return linearLayout;
    }

    /* renamed from: e */
    public void m89284e(List<String> imageList, String styleType) {
        if (imageList == null || imageList.isEmpty()) {
            setVisibility(8);
            return;
        }
        removeAllViews();
        int size = imageList.size();
        int[] iArrM89282c = m89282c(size, styleType, imageList);
        int i11 = iArrM89282c[0];
        int i12 = iArrM89282c[1];
        if (size <= 3) {
            addView(m89281b(imageList, i11, i12, 0));
        } else if (size == 4) {
            addView(m89281b(imageList.subList(0, 2), i11, i12, 0));
            addView(m89281b(imageList.subList(2, size), i11, i12, this.f82569i));
        } else {
            addView(m89281b(imageList.subList(0, 3), i11, i12, 0));
            addView(m89281b(imageList.subList(3, imageList.size()), i11, i12, this.f82569i));
        }
        setVisibility(0);
    }

    public HotImageLayout(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        setOrientation(1);
        int width = C6515e.m23597b(C6515e.m23600e(context)).getWidth();
        this.f82569i = (int) C6514d.m23592a(getContext(), 5.0f);
        this.f82566f = (int) context.getResources().getDimension(C8207R.dimen.home_image_one_min_height);
        this.f82561a = (int) (width - C6514d.m23592a(context, 30.0f));
        this.f82562b = (int) context.getResources().getDimension(C8207R.dimen.home_image_max_height);
        this.f82563c = (this.f82561a - this.f82569i) / 2;
        this.f82564d = (int) context.getResources().getDimension(C8207R.dimen.home_image_Medium_height);
        this.f82565e = (this.f82561a - (this.f82569i * 2)) / 3;
        this.f82567g = (int) C6514d.m23592a(context, 202.5f);
        this.f82568h = (int) C6514d.m23592a(context, 140.0f);
    }

    /* renamed from: a */
    public final String m89280a(String imageUrl, int width, int height) {
        return ImageUrlBuilder.m98169l(imageUrl).m98180k(width).m98174e(height).m98177h(ImageUrlBuilder.ResizeMode.C).m98171b();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007b A[PHI: r0 r1
  0x007b: PHI (r0v7 int) = (r0v6 int), (r0v8 int) binds: [B:30:0x0089, B:23:0x0077] A[DONT_GENERATE, DONT_INLINE]
  0x007b: PHI (r1v8 int) = (r1v6 int), (r1v10 int) binds: [B:30:0x0089, B:23:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int[] m89283d(String url) throws NumberFormatException {
        int i11;
        int i12;
        int i13;
        if (C33960f.m137127c(url)) {
            return new int[]{this.f82567g, this.f82568h};
        }
        int width = C6515e.m23597b(C6515e.m23600e(getContext())).getWidth();
        String queryParameter = Uri.parse(url).getQueryParameter("rw");
        String queryParameter2 = Uri.parse(url).getQueryParameter("rh");
        if (queryParameter != null && TextUtils.isDigitsOnly(queryParameter) && queryParameter2 != null && TextUtils.isDigitsOnly(queryParameter2)) {
            int i14 = Integer.parseInt(queryParameter);
            int i15 = Integer.parseInt(queryParameter2);
            if (i14 == 0) {
                i14 = 720;
            }
            if (i15 == 0) {
                i15 = 1280;
            }
            if (i14 == i15) {
                i13 = (int) (width * 0.6d);
                i11 = i13;
            } else if (i15 > i14) {
                double d11 = width;
                i11 = (int) (0.65d * d11);
                i12 = (i14 * i11) / i15;
                double d12 = d11 * 0.5d;
                if (i12 <= d12) {
                    i13 = (int) d12;
                } else {
                    i13 = i12;
                }
            } else {
                i11 = (int) (width * 0.5d);
                i12 = (i14 * i11) / i15;
                if (i12 <= 0) {
                    i12 = 1;
                }
                i13 = this.f82561a;
                if (i12 <= i13) {
                }
            }
            return new int[]{i13, i11};
        }
        return new int[]{this.f82567g, this.f82568h};
    }
}
