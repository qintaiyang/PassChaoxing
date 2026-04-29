package com.chaoxing.mobile.notify.widget;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttNotice;
import com.chaoxing.mobile.chat.p217ui.CourseChatActivity;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.ViewAttachment;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.notify.p239ui.NoticeBodyActivity;
import com.chaoxing.mobile.notify.p239ui.TopicDiscussionActivity;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import hk.C33668q;
import p006a5.C0096f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewAttachmentNotice extends ViewAttachment {

    /* renamed from: h */
    public Context f72247h;

    /* renamed from: i */
    public LayoutInflater f72248i;

    /* renamed from: j */
    public ImageView f72249j;

    /* renamed from: k */
    public TextView f72250k;

    /* renamed from: l */
    public TextView f72251l;

    /* renamed from: m */
    public TextView f72252m;

    /* renamed from: n */
    public TextView f72253n;

    /* renamed from: o */
    public View f72254o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.ViewAttachmentNotice$a */
    public class ViewOnClickListenerC19683a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AttNotice f72255a;

        public ViewOnClickListenerC19683a(final AttNotice val$noticeInfo) {
            this.f72255a = val$noticeInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            Intent intent = new Intent(ViewAttachmentNotice.this.getContext(), (Class<?>) NoticeBodyActivity.class);
            intent.putExtra(C33668q.f128738h, this.f72255a.getId());
            intent.putExtra("idCode", this.f72255a.getIdCode());
            if ("topicDiscuss".equals(this.f72255a.getTag())) {
                intent.putExtra(C10883e.f36843a, C10883e.f36818C);
            } else if ("homework".equals(this.f72255a.getTag())) {
                intent.putExtra(C10883e.f36843a, C10883e.f36816B);
                if (ViewAttachmentNotice.this.getContext() instanceof CourseChatActivity) {
                    intent.putExtra("clazzId", CourseChatActivity.f31743U2.classid);
                }
            }
            intent.putExtra(C10883e.f36845b, C10883e.f36891y);
            ViewAttachmentNotice.this.getContext().startActivity(intent);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.ViewAttachmentNotice$b */
    public class ViewOnLongClickListenerC19684b implements View.OnLongClickListener {
        public ViewOnLongClickListenerC19684b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            if (ViewAttachmentNotice.this.f46800b != null) {
                ViewAttachmentNotice.this.f46800b.mo52512a();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    public ViewAttachmentNotice(Context context) {
        super(context);
        mo77590k(context);
    }

    @Override // com.chaoxing.mobile.group.ViewAttachment
    /* renamed from: c */
    public void mo38883c(final Attachment attachment, boolean clickable) {
        if (attachment != null && attachment.getAttachmentType() == 8 && attachment.getAtt_notice() != null) {
            AttNotice att_notice = attachment.getAtt_notice();
            setData(att_notice);
            if (clickable) {
                this.f46801c.setOnClickListener(new ViewOnClickListenerC19683a(att_notice));
                this.f46801c.setOnLongClickListener(new ViewOnLongClickListenerC19684b());
                return;
            }
            return;
        }
        this.f46801c.setVisibility(8);
        this.f46801c.setOnClickListener(null);
        this.f46801c.setOnLongClickListener(null);
        TextView textView = this.f72252m;
        if (textView != null) {
            textView.setOnClickListener(null);
            this.f72252m.setOnLongClickListener(null);
        }
    }

    public View getRlcontainer() {
        return this.f72254o;
    }

    /* renamed from: i */
    public void mo77588i() {
        this.f72254o.setBackgroundResource(C16970h.m65785g(this.f72247h, C8207R.drawable.bg_circle_border_ff0099ff));
        this.f72250k.setTextColor(C16970h.m65782d(this.f72247h, C8207R.color.textcolor_black));
        this.f72251l.setTextColor(C16970h.m65782d(this.f72247h, C8207R.color.CommentTextColor2));
    }

    /* renamed from: j */
    public String m77589j(AttNotice noticeInfo) {
        return "topicDiscuss".equals(noticeInfo.getTag()) ? TopicDiscussionActivity.f71881n2 : "homework".equals(noticeInfo.getTag()) ? "作业" : "通知";
    }

    /* renamed from: k */
    public void mo77590k(Context context) {
        this.f72247h = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f72248i = layoutInflaterFrom;
        View viewInflate = layoutInflaterFrom.inflate(C8207R.layout.view_attachment_topic, (ViewGroup) null);
        this.f46801c = viewInflate;
        viewInflate.setMinimumHeight((int) C6514d.m23592a(this.f72247h, 70.0f));
        addView(this.f46801c, new LinearLayout.LayoutParams(-1, -2));
        m77591l(this.f46801c);
    }

    /* renamed from: l */
    public void m77591l(View view) {
        this.f72249j = (ImageView) view.findViewById(C8207R.id.ivImage);
        this.f72250k = (TextView) view.findViewById(C8207R.id.tvTitle);
        this.f72251l = (TextView) view.findViewById(C8207R.id.tvContent);
        this.f72252m = (TextView) view.findViewById(C8207R.id.tvGroup);
        this.f72253n = (TextView) findViewById(C8207R.id.tv_tag);
        this.f72254o = view.findViewById(C8207R.id.rlcontainer);
    }

    public void setData(AttNotice noticeInfo) {
        this.f72249j.setVisibility(0);
        if ("topicDiscuss".equals(noticeInfo.getTag())) {
            this.f72249j.setImageResource(C8207R.drawable.ic_topic_discuss);
        } else if ("homework".equals(noticeInfo.getTag())) {
            this.f72249j.setImageResource(C8207R.drawable.ic_homework);
        } else if (noticeInfo.getSourceType() == 1000) {
            if (noticeInfo.getSend_sign() == 0) {
                this.f72249j.setImageResource(C8207R.drawable.icon_att_letter);
            } else {
                this.f72249j.setImageResource(C8207R.drawable.icon_att_letter_send);
            }
        } else if (noticeInfo.getSend_sign() == 0) {
            this.f72249j.setImageResource(C8207R.drawable.icon_att_notice);
        } else {
            this.f72249j.setImageResource(C8207R.drawable.icon_att_notice_send);
        }
        if (C26117w.m106865q(noticeInfo.getTitle())) {
            this.f72250k.setVisibility(8);
        } else {
            this.f72250k.setText(noticeInfo.getTitle());
            this.f72250k.setVisibility(0);
        }
        if (C26117w.m106865q(noticeInfo.getContent())) {
            this.f72251l.setVisibility(8);
        } else {
            this.f72251l.setText(noticeInfo.getContent());
            this.f72251l.setVisibility(0);
        }
        if (noticeInfo.getImgs() != null && !noticeInfo.getImgs().isEmpty() && C26117w.m106865q(noticeInfo.getTitle()) && C26117w.m106865q(noticeInfo.getContent())) {
            this.f72250k.setText(C0096f.f297g);
            this.f72250k.setVisibility(0);
        }
        this.f72252m.setVisibility(0);
        String str = "来自-" + m77589j(noticeInfo);
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF999999")), 0, 3, 33);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099ff")), 3, str.length(), 33);
        this.f72252m.setText(spannableString);
        if (this.f72249j.getVisibility() == 8 && this.f72250k.getVisibility() == 8 && this.f72251l.getVisibility() == 8) {
            this.f72250k.setText(m77589j(noticeInfo));
            this.f72250k.setVisibility(0);
        } else {
            this.f72253n.setVisibility(8);
        }
        if (this.f72250k.getVisibility() == 0 && this.f72251l.getVisibility() == 0) {
            this.f72250k.setMaxLines(1);
            this.f72251l.setMaxLines(1);
        } else if (this.f72250k.getVisibility() == 8 && this.f72251l.getVisibility() == 0) {
            this.f72251l.setTextSize(14.0f);
            this.f72251l.setTextColor(Color.parseColor("#333333"));
        } else {
            this.f72251l.setTextSize(12.0f);
            this.f72251l.setTextColor(Color.parseColor("#999999"));
        }
    }

    public ViewAttachmentNotice(Context context, AttributeSet attrs) {
        super(context, attrs);
        mo77590k(context);
    }
}
