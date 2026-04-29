package com.chaoxing.mobile.notify.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.model.AttNotice;
import com.chaoxing.mobile.main.C16970h;
import com.fanzhou.util.C26117w;
import p006a5.C0096f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewAttachmentNoticeForChat extends ViewAttachmentNotice {

    /* renamed from: p */
    public View f72258p;

    public ViewAttachmentNoticeForChat(Context context) {
        super(context);
    }

    public ViewAttachmentNoticeForChat(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewAttachmentNotice
    /* renamed from: i */
    public void mo77588i() {
        this.f72254o.setBackgroundResource(C16970h.m65785g(this.f72247h, C8207R.drawable.bg_circle_border_ff0099ff));
        this.f72258p.setBackgroundResource(C16970h.m65785g(this.f72247h, C8207R.color.background));
        this.f72250k.setTextColor(C16970h.m65782d(this.f72247h, C8207R.color.CommentTextColor));
        this.f72251l.setTextColor(C16970h.m65782d(this.f72247h, C8207R.color.CommentTextColor2));
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewAttachmentNotice
    /* renamed from: k */
    public void mo77590k(Context context) {
        this.f72247h = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f72248i = layoutInflaterFrom;
        View viewInflate = layoutInflaterFrom.inflate(C8207R.layout.view_attachment_chat_course, (ViewGroup) null);
        this.f46801c = viewInflate;
        viewInflate.setMinimumHeight((int) C6514d.m23592a(this.f72247h, 70.0f));
        addView(this.f46801c, new LinearLayout.LayoutParams(-1, -2));
        m77591l(this.f46801c);
        this.f72258p = this.f46801c.findViewById(C8207R.id.vMainContent);
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewAttachmentNotice
    public void setData(AttNotice noticeInfo) {
        this.f72249j.setVisibility(0);
        if ("topicDiscuss".equals(noticeInfo.getTag())) {
            this.f72249j.setImageResource(C8207R.drawable.ic_topic_discuss);
        } else if ("homework".equals(noticeInfo.getTag())) {
            this.f72249j.setImageResource(C8207R.drawable.ic_homework);
        } else {
            this.f72249j.setImageResource(C8207R.drawable.icon_att_notice);
        }
        this.f72250k.setVisibility(0);
        this.f72250k.setText(m77589j(noticeInfo));
        this.f72251l.setVisibility(0);
        if (!C26117w.m106865q(noticeInfo.getTitle())) {
            this.f72251l.setText(noticeInfo.getTitle());
            return;
        }
        if (!C26117w.m106865q(noticeInfo.getContent())) {
            this.f72251l.setText(noticeInfo.getContent());
        } else if (noticeInfo.getImgs() == null || noticeInfo.getImgs().isEmpty()) {
            this.f72251l.setText("附件");
        } else {
            this.f72251l.setText(C0096f.f297g);
        }
    }
}
