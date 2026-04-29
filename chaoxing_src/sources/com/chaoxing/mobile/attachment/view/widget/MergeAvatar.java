package com.chaoxing.mobile.attachment.view.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.attachment.C8279R;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import ie.C33960f;
import ie.C33962h;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MergeAvatar extends ViewGroup {

    /* renamed from: a */
    public ImageView f27639a;

    /* renamed from: b */
    public ImageView[] f27640b;

    /* renamed from: c */
    public int f27641c;

    public MergeAvatar(Context context) {
        super(context);
        m32100b();
    }

    public void setImage(String str) {
        ArrayList arrayList = new ArrayList();
        if (!C33960f.m137127c(str)) {
            arrayList.add(str);
        }
        setImage(arrayList);
    }

    /* renamed from: c */
    public final void m32101c() {
        ImageView imageView = new ImageView(getContext());
        this.f27639a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.f27639a.setImageResource(C8279R.drawable.lib_attachment_bg_conversation_head_round);
        this.f27640b = new ImageView[6];
        for (int i11 = 0; i11 < this.f27640b.length; i11++) {
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.f27640b[i11] = imageView2;
            addView(imageView2);
        }
        addView(this.f27639a);
    }

    /* renamed from: e */
    public final void m32103e(ImageView... imageViewArr) {
        ArrayList arrayList = new ArrayList();
        if (imageViewArr != null) {
            arrayList.addAll(Arrays.asList(imageViewArr));
        }
        for (ImageView imageView : this.f27640b) {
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
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        if (z11) {
            m32099a();
        }
    }

    public void setCoverResource(int i11) {
        this.f27639a.setImageResource(i11);
    }

    public void setImageBitmap(Bitmap bitmap) {
        this.f27640b[0].setImageBitmap(bitmap);
        m32103e(this.f27640b[0]);
    }

    public void setImageResource(int i11) {
        this.f27640b[0].setImageResource(i11);
        m32103e(this.f27640b[0]);
    }

    public MergeAvatar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m32100b();
    }

    /* renamed from: a */
    public final void m32099a() {
        int width = (getWidth() - this.f27641c) / 2;
        this.f27640b[0].layout(0, 0, getWidth(), getHeight());
        this.f27640b[1].layout(0, 0, width, width);
        this.f27640b[2].layout(this.f27641c + width, 0, getWidth(), width);
        this.f27640b[3].layout(0, this.f27641c + width, width, getHeight());
        ImageView imageView = this.f27640b[4];
        int i11 = this.f27641c;
        imageView.layout(width + i11, i11 + width, getWidth(), getHeight());
        this.f27640b[5].layout(getWidth() / 4, 0, (getWidth() * 3) / 4, width);
        this.f27639a.layout(0, 0, getWidth(), getHeight());
    }

    /* renamed from: b */
    public void m32100b() {
        this.f27641c = (int) C6514d.m23592a(getContext(), 1.0f);
        m32101c();
    }

    /* renamed from: d */
    public final void m32102d(ImageView imageView, String str) {
        C33962h.m137153b(getContext(), ImageUrlBuilder.m98169l(str).m98180k(120).m98171b(), imageView, C8279R.drawable.lib_attachment_icon_group_head_item);
    }

    public MergeAvatar(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m32100b();
    }

    public void setImage(List<String> list) {
        if (list != null && !list.isEmpty()) {
            if (list.size() == 1) {
                m32102d(this.f27640b[0], list.get(0));
                m32103e(this.f27640b[0]);
                return;
            }
            if (list.size() == 2) {
                m32102d(this.f27640b[1], list.get(0));
                m32102d(this.f27640b[4], list.get(1));
                ImageView[] imageViewArr = this.f27640b;
                m32103e(imageViewArr[1], imageViewArr[4]);
                return;
            }
            if (list.size() == 3) {
                m32102d(this.f27640b[5], list.get(0));
                m32102d(this.f27640b[3], list.get(1));
                m32102d(this.f27640b[4], list.get(2));
                ImageView[] imageViewArr2 = this.f27640b;
                m32103e(imageViewArr2[5], imageViewArr2[3], imageViewArr2[4]);
                return;
            }
            if (list.size() >= 4) {
                m32102d(this.f27640b[1], list.get(0));
                m32102d(this.f27640b[2], list.get(1));
                m32102d(this.f27640b[3], list.get(2));
                m32102d(this.f27640b[4], list.get(3));
                ImageView[] imageViewArr3 = this.f27640b;
                m32103e(imageViewArr3[1], imageViewArr3[2], imageViewArr3[3], imageViewArr3[4]);
                return;
            }
            return;
        }
        setImageResource(C8279R.drawable.lib_attachment_icon_group_head_item);
    }
}
