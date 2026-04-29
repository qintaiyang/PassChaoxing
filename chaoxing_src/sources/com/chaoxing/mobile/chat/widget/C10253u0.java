package com.chaoxing.mobile.chat.widget;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.widget.CircleImageView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.widget.u0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10253u0 {

    /* renamed from: a */
    public RelativeLayout f34784a;

    /* renamed from: b */
    public ImageView f34785b;

    /* renamed from: c */
    public CircleImageView f34786c;

    /* renamed from: d */
    public TextView f34787d;

    /* renamed from: e */
    public TextView f34788e;

    /* renamed from: f */
    public TextView f34789f;

    /* renamed from: g */
    public TextView f34790g;

    /* renamed from: h */
    public TextView f34791h;

    /* renamed from: i */
    public ImageView f34792i;

    /* renamed from: j */
    public RelativeLayout f34793j;

    /* renamed from: k */
    public TextView f34794k;

    public C10253u0(View view) {
        this.f34784a = (RelativeLayout) view.findViewById(C8207R.id.vMain);
        this.f34785b = (ImageView) view.findViewById(C8207R.id.btnClose);
        this.f34786c = (CircleImageView) this.f34784a.findViewById(C8207R.id.iv_avatar);
        this.f34787d = (TextView) this.f34784a.findViewById(C8207R.id.tv_user_name);
        this.f34788e = (TextView) this.f34784a.findViewById(C8207R.id.tv_send_desc);
        this.f34789f = (TextView) this.f34784a.findViewById(C8207R.id.tv_packet_title);
        this.f34790g = (TextView) this.f34784a.findViewById(C8207R.id.tv_packet_tip_msg);
        this.f34791h = (TextView) this.f34784a.findViewById(C8207R.id.tv_more_info);
        this.f34792i = (ImageView) this.f34784a.findViewById(C8207R.id.iv_open);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(C8207R.id.viewLoading);
        this.f34793j = relativeLayout;
        this.f34794k = (TextView) relativeLayout.findViewById(C8207R.id.tvLoading);
    }
}
