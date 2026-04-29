package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.AttGroup;
import com.chaoxing.mobile.attachment.model.AttNote;
import com.chaoxing.mobile.attachment.model.AttTopic;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.Group4Newest;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.note.C17328d;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.note.p238ui.ShowNoteActivity;
import com.chaoxing.mobile.util.C22785o0;
import com.chaoxing.mobile.util.C22796u;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.List;
import ne.C37913i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ShareDynamicAttachmentItemView extends LinearLayout implements View.OnClickListener, View.OnLongClickListener {

    /* renamed from: A */
    public Attachment f68991A;

    /* renamed from: a */
    public TextView f68992a;

    /* renamed from: b */
    public TextView f68993b;

    /* renamed from: c */
    public TextView f68994c;

    /* renamed from: d */
    public TextView f68995d;

    /* renamed from: e */
    public TextView f68996e;

    /* renamed from: f */
    public ShareDynamicAttachmentImageLayout f68997f;

    /* renamed from: g */
    public CircleImageView f68998g;

    /* renamed from: h */
    public CircleImageView f68999h;

    /* renamed from: i */
    public TextView f69000i;

    /* renamed from: j */
    public C17328d f69001j;

    /* renamed from: k */
    public boolean f69002k;

    /* renamed from: l */
    public boolean f69003l;

    /* renamed from: m */
    public String f69004m;

    /* renamed from: n */
    public String f69005n;

    /* renamed from: o */
    public String f69006o;

    /* renamed from: p */
    public Context f69007p;

    /* renamed from: q */
    public View f69008q;

    /* renamed from: r */
    public String f69009r;

    /* renamed from: s */
    public String f69010s;

    /* renamed from: t */
    public String f69011t;

    /* renamed from: u */
    public TextView f69012u;

    /* renamed from: v */
    public View f69013v;

    /* renamed from: w */
    public View f69014w;

    /* renamed from: x */
    public View f69015x;

    /* renamed from: y */
    public View f69016y;

    /* renamed from: z */
    public TextView f69017z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareDynamicAttachmentItemView$a */
    public class ViewOnClickListenerC18891a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AttTopic f69018a;

        public ViewOnClickListenerC18891a(final AttTopic val$topic) {
            this.f69018a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ShareDynamicAttachmentItemView.this.getContext().startActivity(C24702w.m101055b(ShareDynamicAttachmentItemView.this.getContext(), this.f69018a.getCreatorPId(), this.f69018a.getCreatorId()));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareDynamicAttachmentItemView$b */
    public class ViewOnClickListenerC18892b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AttGroup f69020a;

        public ViewOnClickListenerC18892b(final AttGroup val$group) {
            this.f69020a = val$group;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f69020a == null) {
                NBSActionInstrumentation.onClickEventExit();
            } else {
                C14125v.m54296k(ShareDynamicAttachmentItemView.this.f69007p, this.f69020a.getId(), null, this.f69020a.getName());
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareDynamicAttachmentItemView$c */
    public class ViewOnClickListenerC18893c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AttGroup f69022a;

        public ViewOnClickListenerC18893c(final AttGroup val$group) {
            this.f69022a = val$group;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f69022a == null) {
                NBSActionInstrumentation.onClickEventExit();
            } else {
                C14125v.m54296k(ShareDynamicAttachmentItemView.this.f69007p, this.f69022a.getId(), null, this.f69022a.getName());
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareDynamicAttachmentItemView$d */
    public class ViewOnClickListenerC18894d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AttNote f69024a;

        public ViewOnClickListenerC18894d(final AttNote val$noteInfo) {
            this.f69024a = val$noteInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ShareDynamicAttachmentItemView.this.getContext().startActivity(C24702w.m101055b(ShareDynamicAttachmentItemView.this.getContext(), null, this.f69024a.getCreatorId()));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareDynamicAttachmentItemView$e */
    public class ViewOnClickListenerC18895e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AttNote f69026a;

        public ViewOnClickListenerC18895e(final AttNote val$noteInfo) {
            this.f69026a = val$noteInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ShareDynamicAttachmentItemView.this.getContext().startActivity(C24702w.m101055b(ShareDynamicAttachmentItemView.this.getContext(), null, this.f69026a.getCreatorId()));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public ShareDynamicAttachmentItemView(Context context) {
        super(context);
        this.f69002k = false;
        this.f69003l = true;
        this.f69006o = "";
        this.f69011t = "";
        m74477c(context);
    }

    private void setNoteInfo(final AttNote noteInfo) {
        this.f68998g.setVisibility(0);
        this.f68999h.setVisibility(8);
        this.f68993b.setVisibility(8);
        this.f68992a.setVisibility(0);
        this.f68992a.setMaxEms(6);
        List<String> images = noteInfo.getImages();
        if (images == null || images.isEmpty()) {
            this.f68997f.setVisibility(8);
            this.f68995d.setMaxLines(3);
            this.f69000i.setMaxLines(5);
        } else {
            this.f68997f.setVisibility(0);
            this.f68997f.setImageList(images);
            this.f68995d.setMaxLines(2);
            this.f69000i.setMaxLines(3);
        }
        this.f68992a.setText(noteInfo.getCreatorName());
        this.f68992a.setOnClickListener(new ViewOnClickListenerC18894d(noteInfo));
        this.f68994c.setText(C22785o0.m91435b(noteInfo.getCreateTime()));
        this.f68998g.setOnClickListener(new ViewOnClickListenerC18895e(noteInfo));
        m74479e(noteInfo.getCreatorAvatar());
        String contentTxt = noteInfo.getContentTxt();
        String title = noteInfo.getTitle();
        if (C26117w.m106865q(title)) {
            this.f68995d.setVisibility(8);
        } else {
            this.f68995d.setVisibility(0);
            C22796u.m91479f(this.f68995d, title);
        }
        if (TextUtils.isEmpty(contentTxt)) {
            this.f69000i.setVisibility(8);
        } else {
            this.f69000i.setVisibility(0);
            C22796u.m91479f(this.f69000i, contentTxt);
        }
        this.f68996e.setVisibility(8);
    }

    /* renamed from: b */
    public void m74476b() {
        this.f69008q.setBackgroundResource(C16970h.m65785g(this.f69007p, C8207R.color.background));
        this.f68995d.setTextColor(C16970h.m65782d(this.f69007p, C8207R.color.ShareDynamicTitleItemColor));
        this.f69000i.setTextColor(C16970h.m65782d(this.f69007p, C8207R.color.ShareDynamicContentItemColor));
        this.f68994c.setTextColor(C16970h.m65782d(this.f69007p, C8207R.color.ShareDynamicTimeItemColor));
        this.f68998g.setBackgroundResource(C16970h.m65785g(this.f69007p, C8207R.color.background));
    }

    /* renamed from: c */
    public final void m74477c(Context context) {
        this.f69007p = context;
        this.f69009r = AccountManager.m97946E().m97969F().getPuid();
        this.f69010s = AccountManager.m97946E().m97969F().getUid();
        LayoutInflater.from(getContext()).inflate(C8207R.layout.item_share_dynamic_attachment_new, this);
        this.f68998g = (CircleImageView) findViewById(C8207R.id.ivAvatar);
        this.f68999h = (CircleImageView) findViewById(C8207R.id.ga_avatar);
        this.f69014w = findViewById(C8207R.id.rl_icon);
        this.f69015x = findViewById(C8207R.id.rl_right);
        this.f68992a = (TextView) findViewById(C8207R.id.tv_creator);
        this.f68993b = (TextView) findViewById(C8207R.id.tv_creator2);
        this.f68994c = (TextView) findViewById(C8207R.id.tv_time);
        this.f68995d = (TextView) findViewById(C8207R.id.tv_note_title);
        this.f69000i = (TextView) findViewById(C8207R.id.tv_note_content);
        this.f68996e = (TextView) findViewById(C8207R.id.tv_notebook);
        this.f69016y = findViewById(C8207R.id.mTailView);
        this.f69017z = (TextView) findViewById(C8207R.id.tv_attachment_count);
        this.f68997f = (ShareDynamicAttachmentImageLayout) findViewById(C8207R.id.vg_images);
        this.f69013v = findViewById(C8207R.id.ll_unit);
        this.f69008q = findViewById(C8207R.id.container);
        this.f69004m = AccountManager.m97946E().m97969F().getPuid();
        this.f69005n = AccountManager.m97946E().m97969F().getUid();
        this.f69012u = (TextView) findViewById(C8207R.id.tv_unit);
        setOnClickListener(this);
        setOnLongClickListener(this);
    }

    /* renamed from: f */
    public void m74480f(Attachment attachment, int count) {
        this.f68991A = attachment;
        int attachmentType = attachment.getAttachmentType();
        this.f68996e.setVisibility(8);
        this.f69012u.setVisibility(8);
        this.f69013v.setVisibility(0);
        this.f69014w.setVisibility(0);
        this.f69016y.setVisibility(8);
        this.f68994c.setVisibility(0);
        this.f69012u.setVisibility(8);
        if (attachmentType == 1) {
            AttTopic att_topic = attachment.getAtt_topic();
            m74481g(att_topic, att_topic.getAtt_group());
        } else if (attachmentType == 2) {
            AttNote att_note = attachment.getAtt_note();
            setNoteInfo(att_note);
            String creatorOrganization = att_note.getCreatorOrganization();
            if (!C26117w.m106867s(creatorOrganization) && !C26117w.m106852d(creatorOrganization, "超星集团")) {
                this.f69012u.setVisibility(0);
                this.f69012u.setText(creatorOrganization);
            }
        }
        if (count <= 1) {
            this.f69016y.setVisibility(8);
        } else {
            this.f69016y.setVisibility(0);
            this.f69017z.setText(count);
        }
    }

    /* renamed from: g */
    public final void m74481g(final AttTopic topic, final AttGroup group) {
        this.f68998g.setVisibility(8);
        this.f68999h.setVisibility(0);
        this.f68993b.setVisibility(0);
        this.f68992a.setVisibility(8);
        List<String> images = topic.getImages();
        if (images == null || images.isEmpty()) {
            this.f68997f.setVisibility(8);
            this.f68995d.setMaxLines(3);
            this.f69000i.setMaxLines(5);
        } else {
            this.f68997f.setVisibility(0);
            this.f68997f.setImageList(images);
            this.f68995d.setMaxLines(2);
            this.f69000i.setMaxLines(3);
        }
        if (group != null) {
            this.f68996e.setText(group.getName());
        }
        this.f68996e.setVisibility(0);
        this.f68993b.setText(topic.getCreatorName());
        this.f68993b.setOnClickListener(new ViewOnClickListenerC18891a(topic));
        this.f68994c.setText(C22785o0.m91435b(topic.getCreateTime()));
        this.f68999h.setOnClickListener(new ViewOnClickListenerC18892b(group));
        this.f68996e.setOnClickListener(new ViewOnClickListenerC18893c(group));
        if (group != null && group.getAvatars() != null) {
            m74479e(group.getAvatars().get(0));
        }
        String content = topic.getContent();
        String title = topic.getTitle();
        if (C26117w.m106865q(title)) {
            this.f68995d.setVisibility(8);
        } else {
            this.f68995d.setVisibility(0);
            C22796u.m91479f(this.f68995d, title);
        }
        if (TextUtils.isEmpty(content)) {
            this.f69000i.setVisibility(8);
        } else {
            this.f69000i.setVisibility(0);
            C22796u.m91479f(this.f69000i, content);
        }
        if (group == null || C26117w.m106867s(group.getName())) {
            this.f68996e.setVisibility(8);
        } else {
            this.f68996e.setText(group.getName());
        }
    }

    public void setContentItemListener(C17328d contentItemListener) {
        this.f69001j = contentItemListener;
    }

    public void setFromHomeDynamic(boolean fromHomeDynamic) {
        this.f69003l = fromHomeDynamic;
    }

    public void setFromNoteBook(boolean fromNoteBook) {
        this.f69002k = fromNoteBook;
    }

    public void setTag(String tag) {
        this.f69006o = tag;
    }

    /* renamed from: d */
    public final void m74478d(Group4Newest group) {
        C26119y.m106942q(getContext(), group.getLogo(), this.f68999h, C25727R.drawable.icon_user_head_portrait);
    }

    /* renamed from: e */
    public final void m74479e(String imageUrl) {
        C26119y.m106942q(getContext(), imageUrl, this.f68998g, C25727R.drawable.icon_user_head_portrait);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (C33960f.m137134j(1000L)) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        Attachment attachment = this.f68991A;
        if (attachment != null) {
            int attachmentType = attachment.getAttachmentType();
            if (attachmentType == 2) {
                AttNote att_note = this.f68991A.getAtt_note();
                Intent intent = new Intent(getContext(), (Class<?>) ShowNoteActivity.class);
                intent.putExtra(C10883e.f36843a, C10883e.f36891y);
                intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, att_note.isCooperateNote());
                intent.putExtra("notebookCid", att_note.getNoteBookCid());
                intent.putExtra("notebookName", att_note.getNoteBookName());
                intent.putExtra("noteId", att_note.getCid());
                this.f69007p.startActivity(intent);
            } else if (attachmentType == 1) {
                C37913i.m155973d0(this.f69007p, this.f68991A);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View v11) {
        NBSActionInstrumentation.onLongClickEventEnter(v11);
        Attachment attachment = this.f68991A;
        if (attachment != null) {
            C17351f.m67389y(this, attachment);
        }
        NBSActionInstrumentation.onLongClickEventExit();
        return true;
    }

    public ShareDynamicAttachmentItemView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f69002k = false;
        this.f69003l = true;
        this.f69006o = "";
        this.f69011t = "";
        m74477c(context);
    }
}
