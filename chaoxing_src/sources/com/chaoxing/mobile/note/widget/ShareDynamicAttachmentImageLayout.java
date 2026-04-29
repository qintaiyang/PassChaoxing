package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.util.C26119y;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ShareDynamicAttachmentImageLayout extends RelativeLayout {

    /* renamed from: a */
    public ImageView f68977a;

    /* renamed from: b */
    public ImageView f68978b;

    /* renamed from: c */
    public ImageView f68979c;

    /* renamed from: d */
    public ImageView f68980d;

    /* renamed from: e */
    public ImageView[] f68981e;

    /* renamed from: f */
    public ImageView f68982f;

    /* renamed from: g */
    public View f68983g;

    /* renamed from: h */
    public int f68984h;

    /* renamed from: i */
    public int f68985i;

    /* renamed from: j */
    public int f68986j;

    /* renamed from: k */
    public int f68987k;

    /* renamed from: l */
    public int f68988l;

    /* renamed from: m */
    public int f68989m;

    /* renamed from: n */
    public int f68990n;

    public ShareDynamicAttachmentImageLayout(Context context) {
        super(context);
        m74474b();
    }

    public void setImageList(final List<String> image_List) {
        this.f68977a.setVisibility(8);
        if (image_List != null) {
            int size = image_List.size();
            int i11 = size > 2 ? this.f68985i : this.f68984h;
            for (int i12 = 0; i12 < 3; i12++) {
                ImageView imageView = this.f68981e[i12];
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                layoutParams.height = i11;
                layoutParams.width = i11;
                imageView.setLayoutParams(layoutParams);
                if (size != 4 || i12 < 2) {
                    if (i12 < image_List.size()) {
                        m74473a(imageView, image_List.get(i12), layoutParams.width, layoutParams.height);
                    } else {
                        imageView.setVisibility(4);
                    }
                } else if (i12 == 2) {
                    imageView.setVisibility(4);
                } else {
                    int i13 = i12 - 1;
                    if (i13 < image_List.size()) {
                        m74473a(imageView, image_List.get(i13), layoutParams.width, layoutParams.height);
                    } else {
                        imageView.setVisibility(4);
                    }
                }
            }
            ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
            layoutParams2.height = i11;
            setLayoutParams(layoutParams2);
            if (image_List.size() > 3) {
                this.f68982f.setVisibility(0);
            } else {
                this.f68982f.setVisibility(8);
            }
        }
    }

    public ShareDynamicAttachmentImageLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        m74474b();
    }

    /* renamed from: a */
    public final void m74473a(final ImageView iv_note_image, final String imgUrl, int width, int height) {
        if (TextUtils.isEmpty(imgUrl)) {
            return;
        }
        iv_note_image.setVisibility(0);
        Context context = getContext();
        int i11 = C8207R.drawable.bg_img_default;
        C26119y.m106946s(context, imgUrl, iv_note_image, i11, i11, width, height);
    }

    /* renamed from: b */
    public final void m74474b() {
        this.f68987k = C6515e.m23597b(C6515e.m23600e(getContext())).getWidth();
        this.f68988l = C6515e.m23597b(C6515e.m23600e(getContext())).getHeight();
        this.f68986j = (int) (this.f68987k - C6514d.m23592a(getContext(), 30.0f));
        this.f68989m = (int) (this.f68987k - C6514d.m23592a(getContext(), 45.0f));
        this.f68984h = (int) ((this.f68986j - C6514d.m23592a(getContext(), 5.0f)) / 2.0f);
        this.f68985i = (int) ((this.f68986j - C6514d.m23592a(getContext(), 10.0f)) / 3.0f);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f68977a = (ImageView) C6783l.m24761k(this, C8207R.id.iv_image0);
        this.f68978b = (ImageView) C6783l.m24761k(this, C8207R.id.iv_image);
        this.f68979c = (ImageView) C6783l.m24761k(this, C8207R.id.iv_image_2);
        this.f68980d = (ImageView) C6783l.m24761k(this, C8207R.id.iv_image_3);
        this.f68983g = C6783l.m24761k(this, C8207R.id.ll_images);
        this.f68982f = (ImageView) C6783l.m24761k(this, C8207R.id.iv_more);
        this.f68981e = new ImageView[]{this.f68978b, this.f68979c, this.f68980d};
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l11, int t11, int r11, int b11) {
        super.onLayout(changed, l11, t11, r11, b11);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        super.setVisibility(visibility);
    }
}
