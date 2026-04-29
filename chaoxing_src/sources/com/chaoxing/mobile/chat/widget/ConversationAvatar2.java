package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.settings.C22002o;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ConversationAvatar2 extends ViewGroup {

    /* renamed from: a */
    public ImageView f33850a;

    /* renamed from: b */
    public ImageView[] f33851b;

    /* renamed from: c */
    public int f33852c;

    public ConversationAvatar2(Context context) {
        super(context);
        m38553b();
    }

    public void setImage(String imageUrl) {
        ArrayList arrayList = new ArrayList();
        if (!C26117w.m106865q(imageUrl)) {
            arrayList.add(imageUrl);
        }
        setImage(arrayList);
        if (C22002o.m87784a().m87790f(getContext())) {
            setCoverResource(C25727R.drawable.bg_conversation_head_round_night);
        } else {
            setCoverResource(C8207R.drawable.bg_conversation_head_round_new);
        }
    }

    /* renamed from: c */
    public final void m38554c() {
        this.f33850a = new ImageView(getContext());
        if (C22002o.m87784a().m87790f(getContext())) {
            this.f33850a.setImageResource(C25727R.drawable.bg_conversation_head_round_night);
        } else {
            this.f33850a.setImageResource(C8207R.drawable.bg_conversation_head_round_new);
        }
        this.f33851b = new ImageView[6];
        for (int i11 = 0; i11 < this.f33851b.length; i11++) {
            ImageView imageView = new ImageView(getContext());
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.f33851b[i11] = imageView;
            addView(imageView);
        }
        addView(this.f33850a);
    }

    /* renamed from: e */
    public final void m38556e(ImageView... imgs) {
        ArrayList arrayList = new ArrayList();
        if (imgs != null) {
            arrayList.addAll(Arrays.asList(imgs));
        }
        for (ImageView imageView : this.f33851b) {
            int i11 = 0;
            while (true) {
                if (i11 >= arrayList.size()) {
                    imageView.setVisibility(8);
                    break;
                } else {
                    if (arrayList.get(i11) == imageView) {
                        imageView.setVisibility(0);
                        arrayList.remove(i11);
                        break;
                    }
                    i11++;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l11, int t11, int r11, int b11) {
        if (changed) {
            m38552a();
        }
    }

    public void setCoverResource(int resourceId) {
        this.f33850a.setImageResource(resourceId);
    }

    public void setImageBitmap(Bitmap bitmap) {
        this.f33851b[0].setImageBitmap(bitmap);
        m38556e(this.f33851b[0]);
    }

    public void setImageDrawable(Drawable drawable) {
        this.f33851b[0].setImageDrawable(drawable);
        m38556e(this.f33851b[0]);
    }

    public void setImageResource(int id2) {
        this.f33851b[0].setImageResource(id2);
        m38556e(this.f33851b[0]);
    }

    public ConversationAvatar2(Context context, AttributeSet attrs) {
        super(context, attrs);
        m38553b();
    }

    /* renamed from: a */
    public final void m38552a() {
        int width = (getWidth() - (this.f33852c * 3)) / 2;
        this.f33851b[0].layout(0, 0, getWidth(), getHeight());
        ImageView imageView = this.f33851b[1];
        int i11 = this.f33852c;
        imageView.layout(i11, i11, width + i11, width + i11);
        ImageView imageView2 = this.f33851b[2];
        int i12 = this.f33852c;
        int width2 = getWidth();
        int i13 = this.f33852c;
        imageView2.layout((i12 * 2) + width, i12, width2 - i13, i13 + width);
        ImageView imageView3 = this.f33851b[3];
        int i14 = this.f33852c;
        imageView3.layout(i14, (i14 * 2) + width, width + i14, getHeight() - this.f33852c);
        ImageView imageView4 = this.f33851b[4];
        int i15 = this.f33852c;
        imageView4.layout((i15 * 2) + width, (i15 * 2) + width, getWidth() - this.f33852c, getHeight() - this.f33852c);
        this.f33851b[5].layout(getWidth() / 4, this.f33852c, (getWidth() * 3) / 4, width + this.f33852c);
        this.f33850a.layout(0, 0, getWidth(), getHeight());
    }

    /* renamed from: b */
    public void m38553b() {
        this.f33852c = (int) C6514d.m23592a(getContext(), 1.0f);
        m38554c();
    }

    /* renamed from: d */
    public final void m38555d(ImageView ivAvatar, String imageUrl) {
        C26119y.m106942q(getContext(), ImageUrlBuilder.m98169l(imageUrl).m98180k(120).m98171b(), ivAvatar, C25727R.drawable.ic_group_head_item);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        if (C22002o.m87784a().m87790f(getContext())) {
            this.f33850a.setImageResource(C25727R.drawable.bg_conversation_head_round_night);
        } else {
            this.f33850a.setImageResource(C8207R.drawable.bg_conversation_head_round_new);
        }
    }

    public ConversationAvatar2(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m38553b();
    }

    public void setImage(List<String> imageUrls) {
        if (imageUrls != null && !imageUrls.isEmpty()) {
            if (imageUrls.size() == 1) {
                m38555d(this.f33851b[0], imageUrls.get(0));
                m38556e(this.f33851b[0]);
                return;
            }
            if (imageUrls.size() == 2) {
                m38555d(this.f33851b[1], imageUrls.get(0));
                m38555d(this.f33851b[4], imageUrls.get(1));
                ImageView[] imageViewArr = this.f33851b;
                m38556e(imageViewArr[1], imageViewArr[4]);
                return;
            }
            if (imageUrls.size() == 3) {
                m38555d(this.f33851b[5], imageUrls.get(0));
                m38555d(this.f33851b[3], imageUrls.get(1));
                m38555d(this.f33851b[4], imageUrls.get(2));
                ImageView[] imageViewArr2 = this.f33851b;
                m38556e(imageViewArr2[5], imageViewArr2[3], imageViewArr2[4]);
                return;
            }
            if (imageUrls.size() >= 4) {
                m38555d(this.f33851b[1], imageUrls.get(0));
                m38555d(this.f33851b[2], imageUrls.get(1));
                m38555d(this.f33851b[3], imageUrls.get(2));
                m38555d(this.f33851b[4], imageUrls.get(3));
                ImageView[] imageViewArr3 = this.f33851b;
                m38556e(imageViewArr3[1], imageViewArr3[2], imageViewArr3[3], imageViewArr3[4]);
                return;
            }
            return;
        }
        setImageResource(C25727R.drawable.ic_group_head_item);
    }
}
