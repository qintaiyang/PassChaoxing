package com.chaoxing.mobile.group.p230ui;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.request.C5576h;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26118x;
import com.fanzhou.util.C26119y;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupAvatar extends RelativeLayout {

    /* renamed from: p */
    public static final int f51567p = 0;

    /* renamed from: q */
    public static final int f51568q = 1;

    /* renamed from: r */
    public static final int f51569r = 2;

    /* renamed from: s */
    public static final int f51570s = 3;

    /* renamed from: t */
    public static final int f51571t = 4;

    /* renamed from: u */
    public static final int f51572u = 5;

    /* renamed from: a */
    public ImageView f51573a;

    /* renamed from: b */
    public ImageView f51574b;

    /* renamed from: c */
    public ImageView f51575c;

    /* renamed from: d */
    public LinearLayout f51576d;

    /* renamed from: e */
    public ImageView f51577e;

    /* renamed from: f */
    public ImageView f51578f;

    /* renamed from: g */
    public LinearLayout f51579g;

    /* renamed from: h */
    public ImageView f51580h;

    /* renamed from: i */
    public ImageView f51581i;

    /* renamed from: j */
    public ImageView f51582j;

    /* renamed from: k */
    public LinearLayout f51583k;

    /* renamed from: l */
    public ImageView f51584l;

    /* renamed from: m */
    public ImageView f51585m;

    /* renamed from: n */
    public ImageView f51586n;

    /* renamed from: o */
    public ImageView f51587o;

    public GroupAvatar(Context context) {
        super(context);
        m57352a(context);
    }

    /* renamed from: e */
    public void mo38551e(int shape) {
        if (shape == 1) {
            this.f51573a.setImageResource(C26118x.m106878d(getContext(), C25727R.drawable.bg_conversation_head_round));
            setBackgroundColor(-1);
            return;
        }
        if (shape == 3) {
            this.f51573a.setImageResource(R.color.transparent);
            setBackgroundColor(0);
            return;
        }
        if (shape == 2) {
            this.f51573a.setImageResource(C26118x.m106878d(getContext(), C25727R.drawable.bg_conversation_head_round));
            setBackgroundColor(getResources().getColor(C25727R.color.color_dddee0));
        } else if (shape == 4) {
            this.f51573a.setImageResource(C26118x.m106878d(getContext(), C25727R.drawable.fg_gray_group_head));
            setBackgroundColor(getResources().getColor(C25727R.color.color_dddee0));
        } else if (shape == 5) {
            this.f51573a.setImageResource(C26118x.m106878d(getContext(), C25727R.drawable.bg_conversation_head_round_noborder));
            setBackgroundColor(-1);
        } else {
            this.f51573a.setImageResource(C26118x.m106878d(getContext(), C25727R.drawable.fg_group_head));
            setBackgroundResource(C26118x.m106878d(getContext(), C25727R.drawable.bg_group_head_circle));
        }
    }

    /* renamed from: f */
    public void m57356f(int shape, int forceDark) {
        if (shape == 1) {
            if (forceDark == 2) {
                this.f51573a.setImageResource(C26118x.m106878d(getContext(), C25727R.drawable.bg_conversation_head_round_night));
                setBackgroundColor(-1);
                return;
            } else {
                this.f51573a.setImageResource(C26118x.m106878d(getContext(), C25727R.drawable.bg_conversation_head_round));
                setBackgroundColor(-1);
                return;
            }
        }
        if (shape == 3) {
            this.f51573a.setImageResource(R.color.transparent);
            setBackgroundColor(0);
            return;
        }
        if (shape == 2) {
            if (forceDark == 2) {
                this.f51573a.setImageResource(C26118x.m106878d(getContext(), C25727R.drawable.bg_conversation_head_round_night));
                setBackgroundColor(getResources().getColor(C25727R.color.color_dddee0));
                return;
            } else {
                this.f51573a.setImageResource(C26118x.m106878d(getContext(), C25727R.drawable.bg_conversation_head_round));
                setBackgroundColor(getResources().getColor(C25727R.color.color_dddee0));
                return;
            }
        }
        if (shape == 4) {
            this.f51573a.setImageResource(C26118x.m106878d(getContext(), C25727R.drawable.fg_gray_group_head));
            setBackgroundColor(getResources().getColor(C25727R.color.color_dddee0));
        } else if (shape == 5) {
            this.f51573a.setImageResource(C26118x.m106878d(getContext(), C25727R.drawable.bg_conversation_head_round_noborder));
            setBackgroundColor(-1);
        } else if (forceDark == 2) {
            this.f51573a.setBackgroundResource(C26118x.m106878d(getContext(), C25727R.drawable.fg_group_head_dark));
            setBackgroundColor(getResources().getColor(C25727R.color.color_dddee0));
        } else {
            this.f51573a.setBackgroundResource(C26118x.m106878d(getContext(), C25727R.drawable.fg_group_head));
            setBackgroundColor(getResources().getColor(C25727R.color.color_dddee0));
        }
    }

    public void setImage(String imageUrl) {
        m57357g(imageUrl, 0);
    }

    /* renamed from: b */
    public final void m57353b(View view) {
        this.f51573a = (ImageView) view.findViewById(C25727R.id.iv_cover);
        ImageView imageView = (ImageView) view.findViewById(C25727R.id.view_group_avatar_1);
        this.f51574b = imageView;
        this.f51575c = imageView;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(C25727R.id.view_group_avatar_2);
        this.f51576d = linearLayout;
        this.f51577e = (ImageView) linearLayout.findViewById(C25727R.id.iv_avatar2_1);
        this.f51578f = (ImageView) this.f51576d.findViewById(C25727R.id.iv_avatar2_2);
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(C25727R.id.view_group_avatar_3);
        this.f51579g = linearLayout2;
        this.f51580h = (ImageView) linearLayout2.findViewById(C25727R.id.iv_avatar3_1);
        this.f51581i = (ImageView) this.f51579g.findViewById(C25727R.id.iv_avatar3_2);
        this.f51582j = (ImageView) this.f51579g.findViewById(C25727R.id.iv_avatar3_3);
        LinearLayout linearLayout3 = (LinearLayout) view.findViewById(C25727R.id.view_group_avatar_4);
        this.f51583k = linearLayout3;
        this.f51584l = (ImageView) linearLayout3.findViewById(C25727R.id.iv_avatar4_1);
        this.f51585m = (ImageView) this.f51583k.findViewById(C25727R.id.iv_avatar4_2);
        this.f51586n = (ImageView) this.f51583k.findViewById(C25727R.id.iv_avatar4_3);
        this.f51587o = (ImageView) this.f51583k.findViewById(C25727R.id.iv_avatar4_4);
    }

    /* renamed from: g */
    public void m57357g(String imageUrl, int defaultIcon) {
        ArrayList arrayList = new ArrayList();
        if (!C26117w.m106865q(imageUrl)) {
            arrayList.add(imageUrl);
        }
        if (defaultIcon != 0) {
            setImageResource(defaultIcon);
        }
        setImage(arrayList);
    }

    public void setImage(Uri uri) {
        m57358h(uri, 0);
    }

    public void setImageBitmap(Bitmap bitmap) {
        this.f51575c.setImageBitmap(bitmap);
        this.f51574b.setVisibility(0);
        this.f51576d.setVisibility(8);
        this.f51579g.setVisibility(8);
        this.f51583k.setVisibility(8);
    }

    public void setImageResource(int id2) {
        this.f51575c.setImageResource(id2);
        this.f51574b.setVisibility(0);
        this.f51576d.setVisibility(8);
        this.f51579g.setVisibility(8);
        this.f51583k.setVisibility(8);
    }

    public void setImageUris(List<Uri> imageUris) {
        if (imageUris == null || imageUris.isEmpty()) {
            setImageResource(C25727R.drawable.ic_group_head_item);
            return;
        }
        if (imageUris.size() == 1) {
            m57354c(this.f51575c, imageUris.get(0));
            this.f51574b.setVisibility(0);
            this.f51576d.setVisibility(8);
            this.f51579g.setVisibility(8);
            this.f51583k.setVisibility(8);
            return;
        }
        if (imageUris.size() == 2) {
            m57354c(this.f51577e, imageUris.get(0));
            m57354c(this.f51578f, imageUris.get(1));
            this.f51574b.setVisibility(8);
            this.f51576d.setVisibility(0);
            this.f51579g.setVisibility(8);
            this.f51583k.setVisibility(8);
            return;
        }
        if (imageUris.size() == 3) {
            m57354c(this.f51580h, imageUris.get(0));
            m57354c(this.f51581i, imageUris.get(1));
            m57354c(this.f51582j, imageUris.get(2));
            this.f51574b.setVisibility(8);
            this.f51576d.setVisibility(8);
            this.f51579g.setVisibility(0);
            this.f51583k.setVisibility(8);
            return;
        }
        if (imageUris.size() >= 4) {
            m57354c(this.f51584l, imageUris.get(0));
            m57354c(this.f51585m, imageUris.get(1));
            m57354c(this.f51586n, imageUris.get(2));
            m57354c(this.f51587o, imageUris.get(3));
            this.f51574b.setVisibility(8);
            this.f51576d.setVisibility(8);
            this.f51579g.setVisibility(8);
            this.f51583k.setVisibility(0);
        }
    }

    public GroupAvatar(Context context, AttributeSet attrs) {
        super(context, attrs);
        m57352a(context);
    }

    /* renamed from: a */
    public void m57352a(Context context) {
        LayoutInflater.from(context).inflate(C25727R.layout.view_group_avatar, (ViewGroup) this, true);
        m57353b(this);
    }

    /* renamed from: c */
    public final void m57354c(ImageView ivAvatar, Uri imageUri) {
        ComponentCallbacks2C5403c.m17354E(getContext()).mo17592t().mo17509k(imageUri).mo17535b(new C5576h().mo18336x0(C25727R.drawable.ic_group_head_item)).m17547m1(ivAvatar);
    }

    /* renamed from: d */
    public final void m57355d(ImageView ivAvatar, String imageUrl) {
        C26119y.m106942q(getContext(), ImageUrlBuilder.m98169l(imageUrl).m98180k(120).m98171b(), ivAvatar, C25727R.drawable.ic_group_head_item);
    }

    /* renamed from: h */
    public final void m57358h(Uri uri, int defaultIcon) {
        ComponentCallbacks2C5403c.m17354E(getContext()).mo17592t().mo17509k(uri).m17547m1(this.f51575c);
        this.f51574b.setVisibility(0);
        this.f51576d.setVisibility(8);
        this.f51579g.setVisibility(8);
        this.f51583k.setVisibility(8);
    }

    public void setImage(List<String> imageUrls) {
        if (imageUrls != null && !imageUrls.isEmpty()) {
            if (imageUrls.size() == 1) {
                m57355d(this.f51575c, imageUrls.get(0));
                this.f51574b.setVisibility(0);
                this.f51576d.setVisibility(8);
                this.f51579g.setVisibility(8);
                this.f51583k.setVisibility(8);
                return;
            }
            if (imageUrls.size() == 2) {
                m57355d(this.f51577e, imageUrls.get(0));
                m57355d(this.f51578f, imageUrls.get(1));
                this.f51574b.setVisibility(8);
                this.f51576d.setVisibility(0);
                this.f51579g.setVisibility(8);
                this.f51583k.setVisibility(8);
                return;
            }
            if (imageUrls.size() == 3) {
                m57355d(this.f51580h, imageUrls.get(0));
                m57355d(this.f51581i, imageUrls.get(1));
                m57355d(this.f51582j, imageUrls.get(2));
                this.f51574b.setVisibility(8);
                this.f51576d.setVisibility(8);
                this.f51579g.setVisibility(0);
                this.f51583k.setVisibility(8);
                return;
            }
            if (imageUrls.size() >= 4) {
                m57355d(this.f51584l, imageUrls.get(0));
                m57355d(this.f51585m, imageUrls.get(1));
                m57355d(this.f51586n, imageUrls.get(2));
                m57355d(this.f51587o, imageUrls.get(3));
                this.f51574b.setVisibility(8);
                this.f51576d.setVisibility(8);
                this.f51579g.setVisibility(8);
                this.f51583k.setVisibility(0);
                return;
            }
            return;
        }
        setImageResource(C25727R.drawable.ic_group_head_item);
    }

    public GroupAvatar(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m57352a(context);
    }
}
