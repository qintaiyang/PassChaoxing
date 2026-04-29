package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.note.NoteImage;
import com.fanzhou.util.C26119y;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ShareNoteItemImageLayout extends RelativeLayout {

    /* renamed from: a */
    public final String f69190a;

    /* renamed from: b */
    public Handler f69191b;

    /* renamed from: c */
    public ImageView f69192c;

    /* renamed from: d */
    public ImageView f69193d;

    /* renamed from: e */
    public ImageView f69194e;

    /* renamed from: f */
    public ImageView[] f69195f;

    /* renamed from: g */
    public ImageView f69196g;

    public ShareNoteItemImageLayout(Context context) {
        super(context);
        this.f69190a = "origin";
        this.f69191b = new Handler();
    }

    /* renamed from: a */
    public final void m74521a(final ImageView iv_note_image, final NoteImage noteImg) {
        if (noteImg == null) {
            return;
        }
        iv_note_image.setVisibility(0);
        if (TextUtils.isEmpty(noteImg.getImgUrl())) {
            return;
        }
        C26119y.m106942q(getContext().getApplicationContext(), noteImg.getLitimg(), iv_note_image, C8207R.drawable.ic_default_image);
    }

    /* renamed from: b */
    public final void m74522b(final ImageView iv_note_image, final TopicImage topicImg) {
        if (topicImg == null) {
            return;
        }
        iv_note_image.setVisibility(0);
        String litimg = topicImg.getLitimg();
        if (TextUtils.isEmpty(litimg)) {
            return;
        }
        C26119y.m106942q(getContext(), litimg, iv_note_image, C8207R.drawable.ic_default_image);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        this.f69192c = (ImageView) C6783l.m24761k(this, C8207R.id.iv_image);
        this.f69193d = (ImageView) C6783l.m24761k(this, C8207R.id.iv_image_2);
        this.f69194e = (ImageView) C6783l.m24761k(this, C8207R.id.iv_image_3);
        this.f69196g = (ImageView) C6783l.m24761k(this, C8207R.id.iv_more);
        this.f69195f = new ImageView[]{this.f69192c, this.f69193d, this.f69194e};
    }

    public void setImageList(final List<NoteImage> image_List) {
        if (image_List != null) {
            for (int i11 = 0; i11 < 3; i11++) {
                ImageView imageView = this.f69195f[i11];
                if (i11 < image_List.size()) {
                    m74521a(imageView, image_List.get(i11));
                } else {
                    imageView.setVisibility(8);
                }
            }
            if (image_List.size() > 3) {
                this.f69196g.setVisibility(0);
            } else {
                this.f69196g.setVisibility(8);
            }
        }
    }

    public void setTopicImageList(final List<TopicImage> image_List) {
        if (image_List != null) {
            for (int i11 = 0; i11 < 3; i11++) {
                ImageView imageView = this.f69195f[i11];
                if (i11 < image_List.size()) {
                    m74522b(imageView, image_List.get(i11));
                } else {
                    imageView.setVisibility(8);
                }
            }
            if (image_List.size() > 3) {
                this.f69196g.setVisibility(0);
            } else {
                this.f69196g.setVisibility(8);
            }
        }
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

    public ShareNoteItemImageLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f69190a = "origin";
        this.f69191b = new Handler();
    }
}
