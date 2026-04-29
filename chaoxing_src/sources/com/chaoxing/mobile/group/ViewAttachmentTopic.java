package com.chaoxing.mobile.group;

import android.content.Context;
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
import com.chaoxing.mobile.attachment.model.AttTopic;
import com.chaoxing.mobile.group.ViewAttachment;
import com.chaoxing.mobile.group.p230ui.TopicBodyFragment;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p006a5.C0096f;
import p1100xv.C41488a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ViewAttachmentTopic extends ViewAttachment {

    /* renamed from: h */
    public C25836a f46851h;

    /* renamed from: i */
    public Context f46852i;

    /* renamed from: j */
    public LayoutInflater f46853j;

    /* renamed from: k */
    public TextView f46854k;

    /* renamed from: l */
    public ImageView f46855l;

    /* renamed from: m */
    public TextView f46856m;

    /* renamed from: n */
    public TextView f46857n;

    /* renamed from: o */
    public TextView f46858o;

    /* renamed from: p */
    public String f46859p;

    /* renamed from: q */
    public View f46860q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ViewAttachmentTopic$a */
    public class RunnableC13666a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC13666a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26117w.m106865q(ViewAttachmentTopic.this.f46859p)) {
                ViewAttachmentTopic.this.f46855l.setVisibility(8);
            } else {
                if (ViewAttachmentTopic.this.f46857n.getLineCount() == 2) {
                    ViewGroup.LayoutParams layoutParams = ViewAttachmentTopic.this.f46855l.getLayoutParams();
                    layoutParams.width = (int) C6514d.m23592a(ViewAttachmentTopic.this.f46852i, 60.0f);
                    layoutParams.height = (int) C6514d.m23592a(ViewAttachmentTopic.this.f46852i, 60.0f);
                    ViewAttachmentTopic.this.f46855l.setLayoutParams(layoutParams);
                }
                ViewAttachmentTopic viewAttachmentTopic = ViewAttachmentTopic.this;
                C26119y.m106942q(viewAttachmentTopic.f46852i, viewAttachmentTopic.f46859p, ViewAttachmentTopic.this.f46855l, C8207R.drawable.bg_img_default_att_header);
                ViewAttachmentTopic.this.f46855l.setVisibility(0);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ViewAttachmentTopic$b */
    public class ViewOnClickListenerC13667b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AttTopic f46861a;

        public ViewOnClickListenerC13667b(final AttTopic val$attTopic) {
            this.f46861a = val$attTopic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ViewAttachmentTopic.this.getContext().startActivity(TopicBodyFragment.m59459xc(ViewAttachmentTopic.this.f46852i, this.f46861a.getAtt_group(), this.f46861a, 2));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ViewAttachmentTopic$c */
    public class ViewOnLongClickListenerC13668c implements View.OnLongClickListener {
        public ViewOnLongClickListenerC13668c() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            ViewAttachment.InterfaceC13654a interfaceC13654a = ViewAttachmentTopic.this.f46800b;
            if (interfaceC13654a != null) {
                interfaceC13654a.mo52512a();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    public ViewAttachmentTopic(Context context) {
        super(context);
        this.f46851h = C25836a.m105597h();
        m52538k(context);
    }

    /* renamed from: k */
    private void m52538k(Context context) {
        this.f46852i = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f46853j = layoutInflaterFrom;
        this.f46801c = layoutInflaterFrom.inflate(C8207R.layout.view_attachment_topic, (ViewGroup) null);
        addView(this.f46801c, new LinearLayout.LayoutParams(-1, -2));
        m52539l(this.f46801c);
    }

    /* renamed from: l */
    private void m52539l(View view) {
        this.f46854k = (TextView) view.findViewById(C8207R.id.tv_tag);
        this.f46855l = (ImageView) view.findViewById(C8207R.id.ivImage);
        this.f46856m = (TextView) view.findViewById(C8207R.id.tvTitle);
        this.f46857n = (TextView) view.findViewById(C8207R.id.tvContent);
        this.f46858o = (TextView) view.findViewById(C8207R.id.tvGroup);
        this.f46860q = view.findViewById(C8207R.id.rlcontainer);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    @Override // com.chaoxing.mobile.group.ViewAttachment
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo38883c(final Attachment attachment, boolean clickable) {
        int i11;
        String strM167905e;
        if (attachment == null || attachment.getAttachmentType() != 1 || attachment.getAtt_topic() == null) {
            this.f46801c.setVisibility(8);
            this.f46801c.setOnClickListener(null);
            this.f46801c.setOnLongClickListener(null);
            this.f46858o.setOnClickListener(null);
            this.f46858o.setOnLongClickListener(null);
            return;
        }
        AttTopic att_topic = attachment.getAtt_topic();
        int iM23592a = (int) C6514d.m23592a(this.f46852i, 68.0f);
        if (att_topic.getImages() != null && !att_topic.getImages().isEmpty()) {
            String str = att_topic.getImages().get(0);
            this.f46859p = str;
            if (!C26117w.m106865q(str)) {
                try {
                    String strM167905e2 = C41488a.m167905e(this.f46859p, "rw", "");
                    i11 = !C26117w.m106865q(strM167905e2) ? Integer.parseInt(strM167905e2) : 0;
                } catch (Exception e11) {
                    e = e11;
                    i11 = 0;
                }
                try {
                    strM167905e = C41488a.m167905e(this.f46859p, "rh", "");
                } catch (Exception e12) {
                    e = e12;
                    e.printStackTrace();
                    if (i11 != 0) {
                        this.f46859p = ImageUrlBuilder.m98169l(this.f46859p).m98180k(iM23592a).m98174e((i11 != 0 || i == 0) ? iM23592a : Math.round((i * iM23592a) / i11)).m98177h(ImageUrlBuilder.ResizeMode.C).m98171b();
                    }
                    if (C26117w.m106865q(att_topic.getTitle())) {
                    }
                    if (C26117w.m106865q(att_topic.getContent())) {
                    }
                    if (att_topic.getImages() != null) {
                        this.f46856m.setText(C0096f.f297g);
                        this.f46856m.setVisibility(0);
                    }
                    String str2 = "来自-" + att_topic.getAtt_group().getName();
                    SpannableString spannableString = new SpannableString(str2);
                    spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF999999")), 0, 3, 33);
                    spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099ff")), 3, str2.length(), 33);
                    this.f46858o.setText(spannableString);
                    if (this.f46856m.getVisibility() != 8) {
                        this.f46854k.setVisibility(8);
                    }
                    if (this.f46856m.getVisibility() == 0) {
                        if (C26117w.m106865q(this.f46859p)) {
                        }
                        if (this.f46856m.getVisibility() == 8) {
                            this.f46857n.setTextSize(12.0f);
                            this.f46857n.setTextColor(Color.parseColor("#999999"));
                        }
                    }
                    if (clickable) {
                    }
                }
                int i12 = !C26117w.m106865q(strM167905e) ? Integer.parseInt(strM167905e) : 0;
                this.f46859p = ImageUrlBuilder.m98169l(this.f46859p).m98180k(iM23592a).m98174e((i11 != 0 || i12 == 0) ? iM23592a : Math.round((i12 * iM23592a) / i11)).m98177h(ImageUrlBuilder.ResizeMode.C).m98171b();
            }
        }
        if (C26117w.m106865q(att_topic.getTitle())) {
            this.f46856m.setText(att_topic.getTitle());
            this.f46856m.setVisibility(0);
        } else {
            this.f46856m.setVisibility(8);
        }
        if (C26117w.m106865q(att_topic.getContent())) {
            this.f46857n.setText(att_topic.getContent());
            this.f46857n.setVisibility(0);
        } else {
            this.f46857n.setVisibility(8);
        }
        if (att_topic.getImages() != null && !att_topic.getImages().isEmpty() && C26117w.m106865q(att_topic.getTitle()) && C26117w.m106865q(att_topic.getContent())) {
            this.f46856m.setText(C0096f.f297g);
            this.f46856m.setVisibility(0);
        }
        String str22 = "来自-" + att_topic.getAtt_group().getName();
        SpannableString spannableString2 = new SpannableString(str22);
        spannableString2.setSpan(new ForegroundColorSpan(Color.parseColor("#FF999999")), 0, 3, 33);
        spannableString2.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099ff")), 3, str22.length(), 33);
        this.f46858o.setText(spannableString2);
        if (this.f46856m.getVisibility() != 8 && this.f46857n.getVisibility() == 8 && this.f46855l.getVisibility() == 8) {
            this.f46856m.setText("话题");
            this.f46856m.setVisibility(0);
        } else {
            this.f46854k.setVisibility(8);
        }
        if (this.f46856m.getVisibility() == 0 || this.f46857n.getVisibility() != 0) {
            if (C26117w.m106865q(this.f46859p)) {
                C26119y.m106942q(this.f46852i, this.f46859p, this.f46855l, C8207R.drawable.bg_img_default_att_header);
                this.f46855l.setVisibility(0);
            } else {
                this.f46855l.setVisibility(8);
            }
            if (this.f46856m.getVisibility() == 8 || this.f46857n.getVisibility() != 0) {
                this.f46857n.setTextSize(12.0f);
                this.f46857n.setTextColor(Color.parseColor("#999999"));
            } else {
                this.f46857n.setTextSize(14.0f);
                this.f46857n.setTextColor(Color.parseColor("#333333"));
            }
        } else {
            this.f46856m.setMaxLines(1);
            this.f46857n.post(new RunnableC13666a());
        }
        if (clickable) {
            return;
        }
        this.f46801c.setOnClickListener(new ViewOnClickListenerC13667b(att_topic));
        this.f46801c.setOnLongClickListener(new ViewOnLongClickListenerC13668c());
    }

    public View getRlcontainer() {
        return this.f46860q;
    }

    /* renamed from: j */
    public void m52540j() {
        this.f46860q.setBackgroundResource(C16970h.m65785g(this.f46852i, C8207R.drawable.bg_circle_border_ff0099ff));
        this.f46856m.setTextColor(C16970h.m65782d(this.f46852i, C8207R.color.textcolor_black));
        this.f46857n.setTextColor(C16970h.m65782d(this.f46852i, C8207R.color.CommentTextColor2));
    }

    public ViewAttachmentTopic(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f46851h = C25836a.m105597h();
        m52538k(context);
    }
}
