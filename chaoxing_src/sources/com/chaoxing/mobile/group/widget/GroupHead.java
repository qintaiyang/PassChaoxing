package com.chaoxing.mobile.group.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import bw.C3030c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import java.util.ArrayList;
import java.util.List;
import p1135yv.C41778e;
import p1135yv.C41782i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupHead extends RelativeLayout {

    /* renamed from: a */
    public List<String> f56975a;

    /* renamed from: b */
    public C25836a f56976b;

    /* renamed from: c */
    public C41778e f56977c;

    /* renamed from: d */
    public Context f56978d;

    /* renamed from: e */
    public boolean f56979e;

    public GroupHead(Context context) {
        this(context, null);
    }

    /* renamed from: c */
    public final int m61836c(ViewGroup view, int position) {
        for (int i11 = 0; i11 < view.getChildCount() && i11 < 4; i11++) {
            View childAt = view.getChildAt(i11);
            if (childAt instanceof LinearLayout) {
                position = m61836c((LinearLayout) childAt, position);
            } else {
                ImageView imageView = (ImageView) childAt;
                setViewParams(imageView);
                m61839f(this.f56975a.get(position), imageView, false);
                position++;
            }
        }
        return position;
    }

    public GroupHead(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    private void setViewParams(ImageView view) {
        view.setImageResource(C25727R.drawable.ic_group_head_item);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = (getLayoutParams().width - 2) / 2;
        layoutParams.height = (getLayoutParams().height - 2) / 2;
        view.setLayoutParams(layoutParams);
    }

    /* renamed from: a */
    public void m61834a() {
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageResource(C25727R.drawable.ic_group_head_item);
        setPadding(0, 0, 0, 0);
        addView(imageView, -1, -1);
    }

    /* renamed from: b */
    public final void m61835b(int resId) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        setPadding(0, 0, 0, 0);
        addView(m61838e(resId), layoutParams);
    }

    /* renamed from: d */
    public final void m61837d() {
        if (this.f56975a.size() == 1) {
            ImageView imageView = new ImageView(getContext());
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            setPadding(0, 0, 0, 0);
            addView(imageView, -1, -1);
            imageView.setImageResource(C25727R.drawable.ic_group_head_item);
            m61839f(this.f56975a.get(0), imageView, true);
            return;
        }
        if (this.f56975a.size() == 2) {
            m61835b(C8207R.layout.group_head_item_2);
        } else if (this.f56975a.size() == 3) {
            m61835b(C8207R.layout.group_head_item_3);
        } else if (this.f56975a.size() >= 4) {
            m61835b(C8207R.layout.group_head_item_4);
        }
    }

    /* renamed from: f */
    public final void m61839f(final String url, final ImageView imageView, final boolean isRound) {
        imageView.setImageResource(C25727R.drawable.ic_group_head_item);
        if (C26117w.m106865q(url)) {
            return;
        }
        Bitmap bitmapM105614s = this.f56976b.m105614s(C3030c.m4697f(url), this.f56977c);
        if (bitmapM105614s == null) {
            C26119y.m106942q(this.f56978d, url, imageView, C25727R.drawable.ic_group_head_item);
        } else if (isRound) {
            new C41782i(10).m169037a(bitmapM105614s, imageView);
        } else {
            imageView.setImageBitmap(bitmapM105614s);
        }
    }

    public void setImageBitmap(Bitmap bmp) {
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        setPadding(0, 0, 0, 0);
        addView(imageView, -1, -1);
        new C41782i(10).m169037a(bmp, imageView);
    }

    public void setImageResource(int imageResource) {
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        if (imageResource < 1) {
            imageResource = C25727R.drawable.ic_group_head_item;
        }
        setPadding(0, 0, 0, 0);
        addView(imageView, -1, -1);
        imageView.setImageResource(imageResource);
    }

    public void setUrl(String url) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(ImageUrlBuilder.m98169l(url).m98180k(120).m98171b());
        setPhotoList(arrayList);
    }

    public GroupHead(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f56978d = context;
        this.f56976b = C25836a.m105597h();
        this.f56977c = new C41778e(context.getResources().getInteger(C8207R.integer.avatar_width), context.getResources().getInteger(C8207R.integer.avatar_height));
    }

    /* renamed from: e */
    public final LinearLayout m61838e(int resId) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(getContext()).inflate(resId, (ViewGroup) null);
        m61836c(linearLayout, 0);
        return linearLayout;
    }

    public void setPhotoList(List<String> photoList) {
        removeAllViews();
        if (photoList != null && !photoList.isEmpty()) {
            this.f56975a = new ArrayList();
            for (int i11 = 0; i11 < photoList.size(); i11++) {
                this.f56975a.add(ImageUrlBuilder.m98169l(photoList.get(i11)).m98180k(120).m98171b());
            }
            m61837d();
            return;
        }
        m61834a();
    }
}
