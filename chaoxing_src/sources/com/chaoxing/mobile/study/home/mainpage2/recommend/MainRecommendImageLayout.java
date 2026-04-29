package com.chaoxing.mobile.study.home.mainpage2.recommend;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.util.TimeFormatter;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.player.attachment.AttachmentVideoActivity;
import com.chaoxing.mobile.study.home.mainpage2.recommend.bean.ImageItem;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.webkit.layer.StorageUnit;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainRecommendImageLayout extends LinearLayout {

    /* renamed from: a */
    public int f82846a;

    /* renamed from: b */
    public int f82847b;

    /* renamed from: c */
    public int f82848c;

    /* renamed from: d */
    public int f82849d;

    /* renamed from: e */
    public int f82850e;

    /* renamed from: f */
    public int f82851f;

    /* renamed from: g */
    public int f82852g;

    /* renamed from: h */
    public int f82853h;

    /* renamed from: i */
    public int f82854i;

    /* renamed from: j */
    public List<ImageItem> f82855j;

    public MainRecommendImageLayout(Context context) {
        this(context, null);
    }

    /* renamed from: f */
    public final int[] m89645f(int imageCount, List<ImageItem> itemList) {
        if (imageCount == 1) {
            return m89646g(itemList.get(0).getUrl());
        }
        if (imageCount == 2) {
            int i11 = this.f82848c;
            return new int[]{i11, i11};
        }
        int i12 = this.f82850e;
        return new int[]{i12, i12};
    }

    public MainRecommendImageLayout(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: c */
    public final View m89642c(ImageItem item, int width, int height, int leftMargin, int topMargin) {
        RoundedImageView roundedImageView = new RoundedImageView(getContext());
        roundedImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        roundedImageView.setBorderWidth(C8207R.dimen.home_image_border);
        roundedImageView.setCornerRadius(C6514d.m23592a(getContext(), 4.0f));
        roundedImageView.setBorderColor(getResources().getColor(C8207R.color.home_image_border));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.width = width;
        layoutParams.height = height;
        layoutParams.leftMargin = leftMargin;
        layoutParams.topMargin = topMargin;
        roundedImageView.setLayoutParams(layoutParams);
        C26119y.m106942q(getContext(), m89641b(item.getUrl(), width, height), roundedImageView, C8207R.drawable.bg_img_default);
        return roundedImageView;
    }

    /* renamed from: d */
    public final View m89643d(List<ImageItem> itemList, int width, int height, int topMargin) {
        int i11;
        int i12;
        int i13;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        int i14 = 0;
        while (i14 < itemList.size()) {
            final ImageItem imageItem = itemList.get(i14);
            if (imageItem.isVideo()) {
                i11 = width;
                i12 = height;
                i13 = topMargin;
                View viewM89644e = m89644e(imageItem, i11, i12, i14 > 0 ? this.f82854i : 0, i13);
                if (viewM89644e != null) {
                    viewM89644e.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.study.home.mainpage2.recommend.c
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            MainRecommendImageLayout.m89640a(this.f82861a, imageItem, view);
                        }
                    });
                    linearLayout.addView(viewM89644e);
                }
            } else {
                i11 = width;
                i12 = height;
                i13 = topMargin;
                linearLayout.addView(m89642c(imageItem, i11, i12, i14 > 0 ? this.f82854i : 0, i13));
            }
            i14++;
            width = i11;
            height = i12;
            topMargin = i13;
        }
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        return linearLayout;
    }

    /* renamed from: h */
    public final void m89647h(Attachment attachment) {
        Intent intent = new Intent(getContext(), (Class<?>) AttachmentVideoActivity.class);
        intent.putExtra("videoAttachment", attachment);
        getContext().startActivity(intent);
    }

    public void setImages(List<ImageItem> itemList) {
        this.f82855j = itemList;
        if (itemList == null || itemList.isEmpty()) {
            setVisibility(8);
            return;
        }
        removeAllViews();
        setVisibility(0);
        if (this.f82846a <= 0) {
            return;
        }
        int size = itemList.size();
        int[] iArrM89645f = m89645f(size, itemList);
        int i11 = iArrM89645f[0];
        int i12 = iArrM89645f[1];
        if (size <= 3) {
            addView(m89643d(itemList, i11, i12, 0));
        } else if (size == 4) {
            addView(m89643d(itemList.subList(0, 2), i11, i12, 0));
            addView(m89643d(itemList.subList(2, size), i11, i12, this.f82854i));
        } else {
            addView(m89643d(itemList.subList(0, 3), i11, i12, 0));
            addView(m89643d(itemList.subList(3, itemList.size()), i11, i12, this.f82854i));
        }
    }

    public MainRecommendImageLayout(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        setOrientation(1);
        this.f82854i = (int) C6514d.m23592a(getContext(), 5.0f);
        this.f82851f = (int) context.getResources().getDimension(C8207R.dimen.home_image_one_min_height);
        this.f82847b = (int) context.getResources().getDimension(C8207R.dimen.home_image_max_height);
        this.f82849d = (int) context.getResources().getDimension(C8207R.dimen.home_image_Medium_height);
        this.f82852g = (int) C6514d.m23592a(context, 202.5f);
        this.f82853h = (int) C6514d.m23592a(context, 140.0f);
    }

    /* renamed from: a */
    public static /* synthetic */ void m89640a(MainRecommendImageLayout mainRecommendImageLayout, ImageItem imageItem, View view) {
        mainRecommendImageLayout.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        mainRecommendImageLayout.m89647h(imageItem.getAttachment());
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: b */
    public final String m89641b(String imageUrl, int width, int height) {
        return ImageUrlBuilder.m98169l(imageUrl).m98180k(width).m98174e(height).m98177h(ImageUrlBuilder.ResizeMode.C).m98171b();
    }

    /* renamed from: e */
    public final View m89644e(ImageItem item, int width, int height, int leftMargin, int topMargin) {
        if (item.getAttachment() == null || item.getAttachment().getAtt_video() == null) {
            return null;
        }
        AttVideo att_video = item.getAttachment().getAtt_video();
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.view_main_record_recommend_video, (ViewGroup) null);
        RoundedImageView roundedImageView = (RoundedImageView) viewInflate.findViewById(C8207R.id.iv_video);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.width = width;
        layoutParams.height = height;
        layoutParams.leftMargin = leftMargin;
        layoutParams.topMargin = topMargin;
        viewInflate.setLayoutParams(layoutParams);
        TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tv_size);
        TextView textView2 = (TextView) viewInflate.findViewById(C8207R.id.tv_time);
        C26119y.m106942q(getContext(), m89641b(item.getUrl(), width, height), roundedImageView, C8207R.drawable.bg_img_default);
        textView.setText(StorageUnit.BYTES.size(att_video.getFileLength()));
        textView2.setText(TimeFormatter.m31327f(att_video.getVideoLength() * 1000, TimeFormatter.Format.TT, 2));
        return viewInflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006d A[PHI: r0 r1
  0x006d: PHI (r0v4 int) = (r0v3 int), (r0v5 int) binds: [B:30:0x007b, B:23:0x0069] A[DONT_GENERATE, DONT_INLINE]
  0x006d: PHI (r1v8 int) = (r1v6 int), (r1v10 int) binds: [B:30:0x007b, B:23:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int[] m89646g(String url) throws NumberFormatException {
        int i11;
        int i12;
        int i13;
        if (C33960f.m137127c(url)) {
            return new int[]{this.f82852g, this.f82853h};
        }
        int i14 = this.f82846a;
        String queryParameter = Uri.parse(url).getQueryParameter("rw");
        String queryParameter2 = Uri.parse(url).getQueryParameter("rh");
        if (queryParameter != null && TextUtils.isDigitsOnly(queryParameter) && queryParameter2 != null && TextUtils.isDigitsOnly(queryParameter2)) {
            int i15 = Integer.parseInt(queryParameter);
            int i16 = Integer.parseInt(queryParameter2);
            if (i15 == 0) {
                i15 = 720;
            }
            if (i16 == 0) {
                i16 = 1280;
            }
            if (i15 == i16) {
                i13 = (int) (i14 * 0.6d);
                i11 = i13;
            } else if (i16 > i15) {
                double d11 = i14;
                i11 = (int) (0.65d * d11);
                i12 = (i15 * i11) / i16;
                double d12 = d11 * 0.5d;
                if (i12 <= d12) {
                    i13 = (int) d12;
                } else {
                    i13 = i12;
                }
            } else {
                i11 = (int) (i14 * 0.5d);
                i12 = (i15 * i11) / i16;
                if (i12 <= 0) {
                    i12 = 1;
                }
                i13 = this.f82846a;
                if (i12 <= i13) {
                }
            }
            return new int[]{i13, i11};
        }
        return new int[]{this.f82852g, this.f82853h};
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        List<ImageItem> list = this.f82855j;
        if (list != null && w11 > 0 && w11 != this.f82846a) {
            this.f82846a = w11;
            int i11 = this.f82854i;
            this.f82848c = (w11 - i11) / 2;
            this.f82850e = (w11 - (i11 * 2)) / 3;
            setImages(list);
        }
    }
}
