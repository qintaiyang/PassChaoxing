package com.chaoxing.mobile.notify.widget;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.view.AttachmentViewLayout;
import com.chaoxing.mobile.chat.util.C10025l;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.bean.NoticePersonnelInfo;
import com.chaoxing.mobile.util.C22789q0;
import com.chaoxing.mobile.util.C22802x;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p054c0.C3046g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeBaseItem extends RelativeLayout {

    /* renamed from: a */
    public Context f72128a;

    /* renamed from: b */
    public TextView f72129b;

    /* renamed from: c */
    public View f72130c;

    /* renamed from: d */
    public View f72131d;

    /* renamed from: e */
    public TextView f72132e;

    /* renamed from: f */
    public TextView f72133f;

    /* renamed from: g */
    public View f72134g;

    /* renamed from: h */
    public TextView f72135h;

    /* renamed from: i */
    public View f72136i;

    /* renamed from: j */
    public TextView f72137j;

    /* renamed from: k */
    public TextView f72138k;

    /* renamed from: l */
    public LinearLayout f72139l;

    /* renamed from: m */
    public View f72140m;

    /* renamed from: n */
    public TextView f72141n;

    /* renamed from: o */
    public TextView f72142o;

    /* renamed from: p */
    public AttachmentViewLayout f72143p;

    /* renamed from: q */
    public NoticeInfo f72144q;

    /* renamed from: r */
    public ArrayList<String> f72145r;

    /* renamed from: s */
    public LayoutInflater f72146s;

    /* renamed from: t */
    public int f72147t;

    /* renamed from: u */
    public boolean f72148u;

    /* renamed from: v */
    public View f72149v;

    /* renamed from: w */
    public TextView f72150w;

    /* renamed from: x */
    public TextView f72151x;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.NoticeBaseItem$a */
    public class ViewOnClickListenerC19666a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f72152a;

        public ViewOnClickListenerC19666a(final NoticeInfo val$noticeInfo) {
            this.f72152a = val$noticeInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NoticeBaseItem.this.m77518g(this.f72152a.getCreaterPuid() + "");
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.widget.NoticeBaseItem$b */
    public class C19667b extends C22789q0.b {
        public C19667b() {
        }

        @Override // com.chaoxing.mobile.util.C22789q0.b
        /* renamed from: d */
        public void mo38480d(String url) {
            NoticeBaseItem.this.f72148u = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.NoticeBaseItem$c */
    public class C19668c extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ String f72155a;

        public C19668c(final String val$puid) {
            this.f72155a = val$puid;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            NoticeBaseItem.this.m77518g(this.f72155a);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint ds2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.NoticeBaseItem$d */
    public class ViewOnClickListenerC19669d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f72157a;

        public ViewOnClickListenerC19669d(final int val$offset) {
            this.f72157a = val$offset;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NoticeBaseItem noticeBaseItem = NoticeBaseItem.this;
            noticeBaseItem.m77520i(this.f72157a, noticeBaseItem.f72145r);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public NoticeBaseItem(Context context) {
        super(context);
        this.f72148u = false;
        this.f72128a = context;
        m77516e();
    }

    /* renamed from: d */
    public final CharSequence m77515d(ArrayList<NoticePersonnelInfo> infoList) {
        if (C33960f.m137131g(infoList)) {
            return "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Iterator<NoticePersonnelInfo> it = infoList.iterator();
        while (it.hasNext()) {
            NoticePersonnelInfo next = it.next();
            if (next != null) {
                String name = next.getName();
                int type = next.getType();
                String puid = next.getPuid();
                if (name != null) {
                    if (type != 1 || C26117w.m106867s(puid)) {
                        spannableStringBuilder.append((CharSequence) name).append((CharSequence) "、");
                    } else {
                        spannableStringBuilder.append((CharSequence) m77514c(puid, name)).append((CharSequence) "、");
                    }
                }
            }
        }
        if (spannableStringBuilder.length() > 0) {
            spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
        }
        SpannableString spannableString = new SpannableString(spannableStringBuilder);
        spannableString.setSpan(new ForegroundColorSpan(getResources().getColor(C25727R.color.color_999999)), 0, spannableString.length(), 33);
        return spannableString;
    }

    /* renamed from: c */
    public final SpannableString m77514c(String puid, String userName) {
        SpannableString spannableString = new SpannableString(userName);
        spannableString.setSpan(new C19668c(puid), 0, userName.length(), 33);
        return spannableString;
    }

    /* renamed from: f */
    public final void m77517f(List<TopicImage> imgData) {
        int i11;
        int i12;
        this.f72145r = new ArrayList<>();
        this.f72139l.removeAllViews();
        if (imgData != null && imgData.size() > 0) {
            for (int i13 = 0; i13 < imgData.size(); i13++) {
                TopicImage topicImage = imgData.get(i13);
                View viewInflate = this.f72146s.inflate(C8207R.layout.topic_image, (ViewGroup) null);
                this.f72139l.addView(viewInflate);
                ImageView imageView = (ImageView) viewInflate.findViewById(C8207R.id.ivImage);
                if (topicImage.getLitHeight() > 0) {
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    int litWidth = topicImage.getLitWidth();
                    int i14 = this.f72147t;
                    if (litWidth > i14 / 3) {
                        layoutParams.width = i14;
                        layoutParams.height = (i14 * topicImage.getLitHeight()) / topicImage.getLitWidth();
                    } else {
                        layoutParams.width = topicImage.getLitWidth();
                        layoutParams.height = topicImage.getLitHeight();
                    }
                    if (layoutParams.height > C22802x.m91548m()) {
                        layoutParams.height = C22802x.m91548m();
                        layoutParams.width = (topicImage.getLitWidth() * layoutParams.height) / topicImage.getLitHeight();
                    }
                    if (layoutParams.height == 0) {
                        layoutParams.height = 1;
                    }
                    int i15 = layoutParams.width;
                    int i16 = layoutParams.height;
                    imageView.setLayoutParams(layoutParams);
                    i12 = i16;
                    i11 = i15;
                } else {
                    i11 = 0;
                    i12 = 0;
                }
                this.f72145r.add(topicImage.getImgUrl());
                m77519h(i13, imageView, topicImage.getLitimg(), i11, i12);
            }
        }
        if (imgData == null || imgData.isEmpty()) {
            this.f72139l.setVisibility(8);
        } else {
            this.f72139l.setVisibility(0);
        }
    }

    /* renamed from: i */
    public final void m77520i(int offset, ArrayList<String> imageUrlList) {
        if (CommonUtils.isFastClick(C23470c.f86893b)) {
            return;
        }
        TopicImageViewerActivity.m60133E5(this.f72128a, imageUrlList, offset, true);
    }

    /* renamed from: j */
    public final void m77521j() throws Resources.NotFoundException {
        ArrayList<Attachment> list_attachment = this.f72144q.getList_attachment();
        if (list_attachment == null) {
            this.f72143p.setAttachmentList(null);
            return;
        }
        String puid = AccountManager.m97946E().m97969F().getPuid();
        C17351f.m67375k(this.f72143p, !C26117w.m106852d(puid, this.f72144q.getCreaterPuid() + ""));
        this.f72143p.setShowTailView(false);
        this.f72143p.setAttachmentList(list_attachment);
    }

    public void setData(final NoticeInfo noticeInfo) throws Resources.NotFoundException {
        this.f72144q = noticeInfo;
        if (noticeInfo == null) {
            return;
        }
        if (!C26117w.m106865q(noticeInfo.getTitle())) {
            this.f72129b.setText(noticeInfo.getTitle());
        } else if (noticeInfo.getSourceType() == 1000) {
            this.f72129b.setText(getResources().getString(C8207R.string.pcenter_letter));
        } else if (noticeInfo.getSourceType() == 4000 || noticeInfo.getSourceType() == 4001 || noticeInfo.getSourceType() == 4002) {
            this.f72129b.setText(getResources().getString(C8207R.string.pcenter_notice_shenpi));
        } else {
            this.f72129b.setText(getResources().getString(C8207R.string.message_notice));
        }
        this.f72140m.setVisibility(0);
        this.f72136i.setVisibility(0);
        NoticeInfo noticeInfo2 = this.f72144q;
        if (noticeInfo2 == null || noticeInfo2.getReceiverArray() == null || this.f72144q.getReceiverArray().size() != 1) {
            this.f72138k.setTextColor(-10066330);
        }
        NoticeInfo noticeInfo3 = this.f72144q;
        if (noticeInfo3 == null || noticeInfo3.getTocc() == null || this.f72144q.getTocc().size() != 1) {
            this.f72150w.setTextColor(-10066330);
        }
        if (noticeInfo.getCount_read() > 100000) {
            this.f72135h.setText("100000+");
        } else {
            this.f72135h.setText(noticeInfo.getCount_read() + "");
        }
        String strM98813Z = C24207u.m98746M(this.f72128a).m98813Z(noticeInfo.getCreaterPuid() + "", noticeInfo.getCreaterName());
        if (noticeInfo.getSourceType() == 10000 || noticeInfo.getSourceType() == 20000) {
            this.f72132e.setVisibility(8);
            this.f72136i.setVisibility(8);
            this.f72149v.setVisibility(8);
            this.f72140m.setVisibility(8);
            this.f72134g.setVisibility(0);
            this.f72133f.setTextSize(14.0f);
        } else {
            this.f72132e.setVisibility(0);
            this.f72136i.setVisibility(0);
            this.f72141n.setText(noticeInfo.getCount_read() + "/" + noticeInfo.getCount_all());
            this.f72134g.setVisibility(8);
            NoticeInfo noticeInfo4 = this.f72144q;
            if (noticeInfo4 == null || noticeInfo4.getReceiverArray() == null || C26117w.m106867s(noticeInfo.getReceiverStr())) {
                this.f72136i.setVisibility(8);
            } else {
                this.f72138k.setText(m77515d(this.f72144q.getReceiverArray()));
            }
            NoticeInfo noticeInfo5 = this.f72144q;
            if (noticeInfo5 == null || noticeInfo5.getTocc() == null || C26117w.m106867s(noticeInfo.getToccName())) {
                this.f72149v.setVisibility(8);
            } else {
                this.f72150w.setText(m77515d(this.f72144q.getTocc()));
                this.f72149v.setVisibility(0);
            }
        }
        this.f72132e.setText(strM98813Z);
        this.f72132e.setOnClickListener(new ViewOnClickListenerC19666a(noticeInfo));
        this.f72133f.setText(C10025l.m38273f(noticeInfo.getInsertTime()));
        if (C26117w.m106865q(noticeInfo.getContent())) {
            this.f72142o.setVisibility(8);
        } else {
            String strReplaceAll = noticeInfo.getContent().replaceAll(C3046g.f3414d, "\n");
            noticeInfo.setContent(strReplaceAll);
            SpannableString spannableString = new SpannableString(strReplaceAll);
            if (noticeInfo.getSourceType() == 3007) {
                m77522k(strReplaceAll, spannableString);
            }
            C22789q0.m91452e(getContext(), this.f72142o, spannableString, new C19667b());
            this.f72142o.setVisibility(0);
        }
        if (noticeInfo.getStatus() == 0 || noticeInfo.getStatus() == 1) {
            this.f72141n.setText(noticeInfo.getCount_read() + "/" + noticeInfo.getCount_all());
            this.f72140m.setClickable(true);
        } else {
            this.f72141n.setText(noticeInfo.getCount_read() + "");
            this.f72140m.setClickable(false);
        }
        m77517f(noticeInfo.getImgs());
        m77521j();
        if (noticeInfo.getSourceType() == 1000) {
            this.f72151x.setText(C8207R.string.message_original_letter);
        } else if (noticeInfo.getSourceType() == 4000 || noticeInfo.getSourceType() == 4001 || noticeInfo.getSourceType() == 4002) {
            this.f72151x.setText("审批申请");
            this.f72140m.setVisibility(8);
        }
        if (noticeInfo.getExtendParam() == null || noticeInfo.getExtendParam().getShowRead() != 1) {
            return;
        }
        this.f72140m.setVisibility(8);
    }

    /* renamed from: e */
    public void m77516e() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.create_notify_base_item, this);
        this.f72129b = (TextView) viewInflate.findViewById(C8207R.id.tvTitle);
        this.f72130c = viewInflate.findViewById(C8207R.id.vg_sender);
        this.f72131d = viewInflate.findViewById(C8207R.id.vg_sender_name);
        this.f72132e = (TextView) viewInflate.findViewById(C8207R.id.tv_sender_name);
        this.f72133f = (TextView) viewInflate.findViewById(C8207R.id.tv_sender_time);
        this.f72134g = viewInflate.findViewById(C8207R.id.ll_read);
        this.f72135h = (TextView) viewInflate.findViewById(C8207R.id.tv_sender);
        this.f72136i = viewInflate.findViewById(C8207R.id.vg_send_name);
        this.f72137j = (TextView) viewInflate.findViewById(C8207R.id.tv_send);
        TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tv_reader_names);
        this.f72138k = textView;
        textView.setMovementMethod(C19725a.m77689a());
        this.f72138k.setHighlightColor(0);
        this.f72139l = (LinearLayout) viewInflate.findViewById(C8207R.id.llImage);
        this.f72140m = viewInflate.findViewById(C8207R.id.vg_reader_count);
        this.f72141n = (TextView) viewInflate.findViewById(C8207R.id.tv_reader_count);
        this.f72142o = (TextView) viewInflate.findViewById(C8207R.id.tvContent);
        this.f72143p = (AttachmentViewLayout) viewInflate.findViewById(C8207R.id.view_attachments);
        TextView textView2 = (TextView) viewInflate.findViewById(C8207R.id.tv_reader_names_cs);
        this.f72150w = textView2;
        textView2.setMovementMethod(C19725a.m77689a());
        this.f72150w.setHighlightColor(0);
        this.f72149v = viewInflate.findViewById(C8207R.id.vg_send_name_cs);
        this.f72151x = (TextView) viewInflate.findViewById(C8207R.id.tv_name);
        this.f72146s = LayoutInflater.from(this.f72128a);
        this.f72147t = (int) (C6515e.m23597b(C6515e.m23600e(this.f72128a)).getWidth() - C6514d.m23592a(this.f72128a, 24.0f));
    }

    /* renamed from: g */
    public void m77518g(String puid) {
        getContext().startActivity(C24702w.m101054a(getContext(), puid));
    }

    /* renamed from: h */
    public final void m77519h(final int offset, final ImageView ivImage, final String imageUrl, int width, int height) {
        C26119y.m106946s(getContext(), imageUrl, ivImage, C8207R.drawable.ic_default_image, 0, width, height);
        ivImage.setOnClickListener(new ViewOnClickListenerC19669d(offset));
    }

    public NoticeBaseItem(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f72148u = false;
        m77516e();
    }

    /* renamed from: k */
    public final void m77522k(String content, SpannableString spannableString) {
    }
}
