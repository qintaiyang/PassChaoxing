package com.chaoxing.mobile.chat.p217ui;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.bean.ChatRecordSearchByAttachmentBean;
import com.chaoxing.mobile.chat.util.C10025l;
import com.chaoxing.mobile.chat.widget.AttachmentMessageForSearchView;
import com.chaoxing.mobile.chat.widget.ConversationAvatar2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.ui.j3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C9909j3 {

    /* renamed from: a */
    public ConversationAvatar2 f33120a;

    /* renamed from: b */
    public TextView f33121b;

    /* renamed from: c */
    public TextView f33122c;

    /* renamed from: d */
    public AttachmentMessageForSearchView f33123d;

    /* renamed from: a */
    public ConversationAvatar2 m37987a() {
        return this.f33120a;
    }

    /* renamed from: b */
    public TextView m37988b() {
        return this.f33121b;
    }

    /* renamed from: c */
    public TextView m37989c() {
        return this.f33122c;
    }

    /* renamed from: d */
    public AttachmentMessageForSearchView m37990d() {
        return this.f33123d;
    }

    public C9909j3(View view) {
        this.f33120a = (ConversationAvatar2) view.findViewById(C8207R.id.iv_icon);
        this.f33121b = (TextView) view.findViewById(C8207R.id.tvName);
        this.f33122c = (TextView) view.findViewById(C8207R.id.tvTime);
        this.f33123d = (AttachmentMessageForSearchView) view.findViewById(C8207R.id.viewAttachment);
    }

    /* renamed from: e */
    public void m37991e(ChatRecordSearchByAttachmentBean itemBean) {
        String showName;
        String pic;
        String strM32366j = itemBean.m32366j();
        if (itemBean.m32365i() != null) {
            pic = itemBean.m32365i().getPic();
            showName = itemBean.m32365i().getShowName();
        } else {
            showName = strM32366j;
            pic = null;
        }
        this.f33120a.setImage(pic);
        this.f33121b.setText(showName);
        String strM38270c = C10025l.m38270c(itemBean.m32364h(), this.f33122c.getContext());
        if (TextUtils.isEmpty(strM38270c)) {
            this.f33122c.setVisibility(8);
        } else {
            this.f33122c.setText(strM38270c);
            this.f33122c.setVisibility(0);
        }
        this.f33123d.setAttachment(itemBean.m32360b());
    }
}
