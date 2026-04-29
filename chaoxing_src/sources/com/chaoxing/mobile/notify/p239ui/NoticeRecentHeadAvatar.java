package com.chaoxing.mobile.notify.p239ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26118x;
import com.fanzhou.util.C26119y;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeRecentHeadAvatar extends RelativeLayout {

    /* renamed from: d */
    public static final int f70858d = 1;

    /* renamed from: e */
    public static final int f70859e = 2;

    /* renamed from: a */
    public ImageView f70860a;

    /* renamed from: b */
    public ImageView f70861b;

    /* renamed from: c */
    public ImageView f70862c;

    public NoticeRecentHeadAvatar(Context context) {
        super(context);
        m76284a(context);
    }

    /* renamed from: d */
    public void m76287d(int shape, int forceDark) {
        if (shape == 1) {
            if (forceDark == 2) {
                this.f70860a.setBackgroundResource(C26118x.m106878d(getContext(), C8207R.drawable.fg_group_head_dark));
                return;
            } else {
                this.f70860a.setBackgroundResource(C26118x.m106878d(getContext(), C25727R.drawable.fg_group_head));
                return;
            }
        }
        if (shape == 2) {
            if (forceDark == 2) {
                this.f70860a.setImageResource(C26118x.m106878d(getContext(), C25727R.drawable.bg_conversation_head_round_night));
                setBackgroundColor(-1);
            } else {
                this.f70860a.setImageResource(C26118x.m106878d(getContext(), C8207R.drawable.bg_conversation_head_round_new));
                setBackgroundColor(-1);
            }
        }
    }

    public void setImage(String imageUrl) {
        m76288e(imageUrl, 0);
    }

    /* renamed from: b */
    public final void m76285b(View view) {
        this.f70860a = (ImageView) view.findViewById(C25727R.id.iv_cover);
        ImageView imageView = (ImageView) view.findViewById(C25727R.id.view_group_avatar_1);
        this.f70861b = imageView;
        this.f70862c = imageView;
    }

    /* renamed from: e */
    public void m76288e(String imageUrl, int defaultIcon) {
        ArrayList arrayList = new ArrayList();
        if (!C26117w.m106865q(imageUrl)) {
            arrayList.add(imageUrl);
        }
        if (defaultIcon != 0) {
            setImageResource(defaultIcon);
        }
        setImage(arrayList);
    }

    public void setImage(List<String> imageUrls) {
        if (imageUrls == null || imageUrls.isEmpty()) {
            setImageResource(C25727R.drawable.ic_group_head_item);
        } else if (imageUrls.size() == 1) {
            m76286c(this.f70862c, imageUrls.get(0));
            this.f70861b.setVisibility(0);
        }
    }

    public void setImageResource(int id2) {
        this.f70862c.setImageResource(id2);
        this.f70861b.setVisibility(0);
    }

    public NoticeRecentHeadAvatar(Context context, AttributeSet attrs) {
        super(context, attrs);
        m76284a(context);
    }

    /* renamed from: a */
    public void m76284a(Context context) {
        LayoutInflater.from(context).inflate(C8207R.layout.view_notice_head_avatar, (ViewGroup) this, true);
        m76285b(this);
    }

    /* renamed from: c */
    public final void m76286c(ImageView ivAvatar, String imageUrl) {
        C26119y.m106942q(getContext(), ImageUrlBuilder.m98169l(imageUrl).m98180k(120).m98171b(), ivAvatar, C25727R.drawable.ic_group_head_item);
    }

    public NoticeRecentHeadAvatar(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m76284a(context);
    }
}
