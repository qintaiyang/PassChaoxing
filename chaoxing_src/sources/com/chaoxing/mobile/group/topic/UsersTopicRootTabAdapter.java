package com.chaoxing.mobile.group.topic;

import android.content.Context;
import android.graphics.Color;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.mobile.attachment.view.AttachmentViewLayout;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.LastReply;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.TopicTagsInfo;
import com.chaoxing.mobile.group.bean.CourseGroupClassItem;
import com.chaoxing.mobile.group.bean.PrefixItem;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.widget.TopicRootItemView;
import com.chaoxing.mobile.note.widget.DynamicItemImageAndVideoLayout;
import com.chaoxing.mobile.resource.flower.StatisUserDataView;
import com.chaoxing.mobile.util.C22785o0;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.C24207u;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.zhy.view.flowlayout.AbstractC32285a;
import com.zhy.view.flowlayout.FlowLayout;
import com.zhy.view.flowlayout.TagFlowLayout;
import java.util.ArrayList;
import java.util.List;
import junit.framework.C35212b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class UsersTopicRootTabAdapter extends BaseAdapter {

    /* renamed from: b */
    public int f50020b;

    /* renamed from: c */
    public boolean f50021c;

    /* renamed from: d */
    public Context f50022d;

    /* renamed from: e */
    public LayoutInflater f50023e;

    /* renamed from: f */
    public InterfaceC14504q f50024f;

    /* renamed from: g */
    public C24207u f50025g;

    /* renamed from: h */
    public List<Topic> f50026h;

    /* renamed from: a */
    public List<View> f50019a = new ArrayList();

    /* renamed from: i */
    public ArrayList<Topic> f50027i = new ArrayList<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter$a */
    public class ViewOnClickListenerC14488a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f50066a;

        public ViewOnClickListenerC14488a(final Topic val$topic) {
            this.f50066a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            UsersTopicRootTabAdapter.this.f50024f.mo55930h(this.f50066a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter$b */
    public class ViewOnClickListenerC14489b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f50068a;

        /* renamed from: b */
        public final /* synthetic */ TopicHolder f50069b;

        public ViewOnClickListenerC14489b(final Topic val$topic, final TopicHolder val$holder) {
            this.f50068a = val$topic;
            this.f50069b = val$holder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (UsersTopicRootTabAdapter.this.m55906j()) {
                this.f50069b.f50034G.setChecked(!UsersTopicRootTabAdapter.this.f50024f.mo55926d(this.f50068a));
            } else {
                UsersTopicRootTabAdapter.this.f50024f.mo55934l(this.f50068a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter$c */
    public class ViewOnClickListenerC14490c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f50071a;

        public ViewOnClickListenerC14490c(final Topic val$topic) {
            this.f50071a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            UsersTopicRootTabAdapter.this.f50024f.mo55925c(this.f50071a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter$d */
    public class ViewOnClickListenerC14491d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f50073a;

        public ViewOnClickListenerC14491d(final Topic val$topic) {
            this.f50073a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            UsersTopicRootTabAdapter.this.f50024f.mo55924b(this.f50073a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter$e */
    public class ViewOnClickListenerC14492e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f50075a;

        /* renamed from: b */
        public final /* synthetic */ TopicHolder f50076b;

        public ViewOnClickListenerC14492e(final Topic val$pTopic, final TopicHolder val$finalTopicHolder2) {
            this.f50075a = val$pTopic;
            this.f50076b = val$finalTopicHolder2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (UsersTopicRootTabAdapter.this.m55906j()) {
                this.f50076b.f50034G.setChecked(!UsersTopicRootTabAdapter.this.f50024f.mo55926d(this.f50075a));
            } else {
                UsersTopicRootTabAdapter.this.f50024f.mo55929g(this.f50075a, false, v11);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter$f */
    public class ViewOnLongClickListenerC14493f implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicHolder f50078a;

        /* renamed from: b */
        public final /* synthetic */ Topic f50079b;

        public ViewOnLongClickListenerC14493f(final TopicHolder val$finalTopicHolder, final Topic val$pTopic) {
            this.f50078a = val$finalTopicHolder;
            this.f50079b = val$pTopic;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            InterfaceC14504q interfaceC14504q = UsersTopicRootTabAdapter.this.f50024f;
            TopicHolder topicHolder = this.f50078a;
            boolean zMo55936n = interfaceC14504q.mo55936n(topicHolder.itemView, topicHolder.f50033F, topicHolder.f50064y, this.f50079b);
            NBSActionInstrumentation.onLongClickEventExit();
            return zMo55936n;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter$g */
    public class C14494g implements DynamicItemImageAndVideoLayout.InterfaceC18775c {

        /* renamed from: a */
        public final /* synthetic */ TopicHolder f50081a;

        /* renamed from: b */
        public final /* synthetic */ Topic f50082b;

        public C14494g(final TopicHolder val$finalTopicHolder1, final Topic val$pTopic) {
            this.f50081a = val$finalTopicHolder1;
            this.f50082b = val$pTopic;
        }

        @Override // com.chaoxing.mobile.note.widget.DynamicItemImageAndVideoLayout.InterfaceC18775c
        /* renamed from: a */
        public boolean mo52798a(Attachment attachment, View view) {
            InterfaceC14504q interfaceC14504q = UsersTopicRootTabAdapter.this.f50024f;
            TopicHolder topicHolder = this.f50081a;
            return interfaceC14504q.mo55936n(topicHolder.itemView, topicHolder.f50033F, topicHolder.f50064y, this.f50082b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter$h */
    public class C14495h implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f50084a;

        public C14495h(final Topic val$topic) {
            this.f50084a = val$topic;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean checked) {
            if (UsersTopicRootTabAdapter.this.f50024f != null) {
                UsersTopicRootTabAdapter.this.f50024f.mo55939q(this.f50084a, checked);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter$i */
    public class ViewOnClickListenerC14496i implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f50086a;

        public ViewOnClickListenerC14496i(final Topic val$topic) {
            this.f50086a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            UsersTopicRootTabAdapter.this.f50024f.mo55937o(this.f50086a.getCreate_puid());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter$j */
    public class ViewOnClickListenerC14497j implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f50088a;

        public ViewOnClickListenerC14497j(final Topic val$topic) {
            this.f50088a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            UsersTopicRootTabAdapter.this.f50024f.mo55937o(this.f50088a.getCreate_puid());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter$k */
    public class ViewOnClickListenerC14498k implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f50090a;

        public ViewOnClickListenerC14498k(final Topic val$topic) {
            this.f50090a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (UsersTopicRootTabAdapter.this.f50024f != null) {
                UsersTopicRootTabAdapter.this.f50024f.mo55940r(this.f50090a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter$l */
    public class C14499l extends AbstractC32285a {
        public C14499l(List datas) {
            super(datas);
        }

        @Override // com.zhy.view.flowlayout.AbstractC32285a
        /* renamed from: d */
        public View mo53768d(FlowLayout parent, final int position, Object sf1) {
            View viewInflate = LayoutInflater.from(UsersTopicRootTabAdapter.this.f50022d).inflate(C8207R.layout.layout_topic_list_tabs, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tv_tab_name);
            if (sf1 instanceof TopicTagsInfo) {
                textView.setText("" + ((TopicTagsInfo) sf1).getName());
            }
            return viewInflate;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter$m */
    public class C14500m extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ PrefixItem.PrefixFolder f50093a;

        public C14500m(final PrefixItem.PrefixFolder val$prefixFolder) {
            this.f50093a = val$prefixFolder;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            Context context = UsersTopicRootTabAdapter.this.f50022d;
            PrefixItem.PrefixFolder prefixFolder = this.f50093a;
            C14125v.m54301p(context, prefixFolder.circleId, (int) prefixFolder.folderId, prefixFolder.folderName, UsersTopicRootTabAdapter.this.f50024f.mo55923a());
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            super.updateDrawState(ds2);
            ds2.setUnderlineText(false);
            ds2.setColor(Color.parseColor(WheelView.f45509w));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter$n */
    public class C14501n implements AttachmentViewLayout.InterfaceC8393h {

        /* renamed from: a */
        public final /* synthetic */ TopicHolder f50095a;

        /* renamed from: b */
        public final /* synthetic */ Topic f50096b;

        public C14501n(final TopicHolder val$holder, final Topic val$topic) {
            this.f50095a = val$holder;
            this.f50096b = val$topic;
        }

        @Override // com.chaoxing.mobile.attachment.view.AttachmentViewLayout.InterfaceC8393h
        /* renamed from: a */
        public boolean mo31954a(boolean supported, AttachmentView attachmentView) {
            if (UsersTopicRootTabAdapter.this.f50024f == null) {
                return false;
            }
            InterfaceC14504q interfaceC14504q = UsersTopicRootTabAdapter.this.f50024f;
            TopicHolder topicHolder = this.f50095a;
            interfaceC14504q.mo55933k(topicHolder.f50056q, topicHolder.f50064y, this.f50096b, attachmentView.getAttachment());
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter$o */
    public class ViewOnClickListenerC14502o implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ LastReply f50098a;

        public ViewOnClickListenerC14502o(final LastReply val$lastReply) {
            this.f50098a = val$lastReply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            UsersTopicRootTabAdapter.this.f50024f.mo55937o(this.f50098a.getPuid() + "");
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter$p */
    public class ViewOnClickListenerC14503p implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f50100a;

        public ViewOnClickListenerC14503p(final Topic val$topic) {
            this.f50100a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            UsersTopicRootTabAdapter.this.f50024f.mo55932j(this.f50100a, false);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.UsersTopicRootTabAdapter$q */
    public interface InterfaceC14504q {
        /* renamed from: a */
        CourseGroupClassItem mo55923a();

        /* renamed from: b */
        void mo55924b(Topic topic);

        /* renamed from: c */
        void mo55925c(Topic topic);

        /* renamed from: d */
        boolean mo55926d(Topic item);

        /* renamed from: e */
        boolean mo55927e();

        /* renamed from: f */
        boolean mo55928f();

        /* renamed from: g */
        void mo55929g(Topic topic, boolean isTopTopic, View v11);

        /* renamed from: h */
        void mo55930h(Topic topic);

        /* renamed from: i */
        boolean mo55931i(Topic topic);

        /* renamed from: j */
        void mo55932j(Topic topic, boolean isTopTopic);

        /* renamed from: k */
        void mo55933k(View contentCover, View attachmentCover, Topic topic, Attachment attachment);

        /* renamed from: l */
        void mo55934l(Topic topic);

        /* renamed from: m */
        void mo55935m(Topic topic);

        /* renamed from: n */
        boolean mo55936n(View mItemView, View contentCover, View attachmentCover, Topic topic);

        /* renamed from: o */
        void mo55937o(String userId);

        /* renamed from: p */
        boolean mo55938p();

        /* renamed from: q */
        void mo55939q(Topic topic, boolean checked);

        /* renamed from: r */
        void mo55940r(Topic topic);
    }

    /* renamed from: e */
    public final int m55901e(List<Attachment> list_attachment) {
        if (list_attachment != null && !list_attachment.isEmpty()) {
            for (int i11 = 0; i11 < list_attachment.size(); i11++) {
                if (list_attachment.get(i11).getAttachmentType() != 29) {
                    return i11;
                }
            }
            if (list_attachment.size() > 6) {
                return 6;
            }
        }
        return -1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: l */
    public final void m55908l(CheckBox pCheckBox, Topic topic) {
        pCheckBox.setOnCheckedChangeListener(null);
        if (m55906j()) {
            pCheckBox.setVisibility(0);
        } else {
            pCheckBox.setVisibility(8);
        }
        if (topic != null ? this.f50024f.mo55931i(topic) : false) {
            pCheckBox.setChecked(true);
        } else {
            pCheckBox.setChecked(topic != null ? this.f50024f.mo55926d(topic) : false);
        }
        if (!pCheckBox.isEnabled()) {
            pCheckBox.setButtonDrawable(C8207R.drawable.checkbox_unnable);
        } else {
            pCheckBox.setButtonDrawable(C25727R.drawable.checkbox_group_member);
            pCheckBox.setOnCheckedChangeListener(new C14495h(topic));
        }
    }

    /* renamed from: w */
    public final int m55919w(Topic pTopic) {
        if (pTopic != null) {
            List<Attachment> arrayList = pTopic.getAttachment() == null ? new ArrayList<>() : pTopic.getAttachment();
            List<TopicImage> arrayList2 = pTopic.getContent_imgs() == null ? new ArrayList<>() : pTopic.getContent_imgs();
            if (!TextUtils.isEmpty(pTopic.getTitle()) && TextUtils.isEmpty(pTopic.getContent()) && arrayList.isEmpty() && arrayList2.isEmpty()) {
                return 0;
            }
            if (!TextUtils.isEmpty(pTopic.getTitle()) && !TextUtils.isEmpty(pTopic.getContent()) && arrayList.isEmpty() && arrayList2.isEmpty()) {
                return 1;
            }
            if (!arrayList.isEmpty() || !arrayList2.isEmpty()) {
                return 2;
            }
        }
        return 0;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class TopicHolder extends RecyclerView.ViewHolder {

        /* renamed from: A */
        public FrameLayout f50028A;

        /* renamed from: B */
        public FrameLayout f50029B;

        /* renamed from: C */
        public FrameLayout f50030C;

        /* renamed from: D */
        public View f50031D;

        /* renamed from: E */
        public View f50032E;

        /* renamed from: F */
        public View f50033F;

        /* renamed from: G */
        public CheckBox f50034G;

        /* renamed from: H */
        public View f50035H;

        /* renamed from: I */
        public View f50036I;

        /* renamed from: J */
        public TagFlowLayout f50037J;

        /* renamed from: K */
        public TextView f50038K;

        /* renamed from: L */
        public View f50039L;

        /* renamed from: a */
        public TextView f50040a;

        /* renamed from: b */
        public DynamicItemImageAndVideoLayout f50041b;

        /* renamed from: c */
        public View f50042c;

        /* renamed from: d */
        public CircleImageView f50043d;

        /* renamed from: e */
        public TextView f50044e;

        /* renamed from: f */
        public StatisUserDataView f50045f;

        /* renamed from: g */
        public Button f50046g;

        /* renamed from: h */
        public TextView f50047h;

        /* renamed from: i */
        public View f50048i;

        /* renamed from: j */
        public TextView f50049j;

        /* renamed from: k */
        public TextView f50050k;

        /* renamed from: l */
        public TextView f50051l;

        /* renamed from: m */
        public View f50052m;

        /* renamed from: n */
        public TextView f50053n;

        /* renamed from: o */
        public TextView f50054o;

        /* renamed from: p */
        public View f50055p;

        /* renamed from: q */
        public AttachmentViewLayout f50056q;

        /* renamed from: r */
        public View f50057r;

        /* renamed from: s */
        public TextView f50058s;

        /* renamed from: t */
        public TextView f50059t;

        /* renamed from: u */
        public TextView f50060u;

        /* renamed from: v */
        public TextView f50061v;

        /* renamed from: w */
        public TextView f50062w;

        /* renamed from: x */
        public View f50063x;

        /* renamed from: y */
        public View f50064y;

        /* renamed from: z */
        public ImageView f50065z;

        public TopicHolder(View itemView) {
            super(itemView);
            this.f50042c = itemView;
            this.f50043d = (CircleImageView) itemView.findViewById(C8207R.id.iv_avatar);
            this.f50044e = (TextView) itemView.findViewById(C8207R.id.tv_author);
            this.f50045f = (StatisUserDataView) itemView.findViewById(C8207R.id.flower);
            this.f50046g = (Button) itemView.findViewById(C8207R.id.btn_attention);
            this.f50047h = (TextView) itemView.findViewById(C8207R.id.tv_unit);
            this.f50048i = itemView.findViewById(C8207R.id.title);
            this.f50049j = (TextView) itemView.findViewById(C8207R.id.tv_title);
            this.f50050k = (TextView) itemView.findViewById(C8207R.id.tv_title_tag);
            this.f50051l = (TextView) itemView.findViewById(C8207R.id.tv_usersTopicFolderDes);
            this.f50052m = itemView.findViewById(C8207R.id.text);
            this.f50053n = (TextView) itemView.findViewById(C8207R.id.tv_text);
            this.f50054o = (TextView) itemView.findViewById(C8207R.id.tv_text_tag);
            this.f50055p = itemView.findViewById(C8207R.id.image);
            this.f50041b = (DynamicItemImageAndVideoLayout) itemView.findViewById(C8207R.id.vg_images);
            this.f50056q = (AttachmentViewLayout) itemView.findViewById(C8207R.id.attachment);
            this.f50057r = itemView.findViewById(C8207R.id.reply);
            this.f50058s = (TextView) itemView.findViewById(C8207R.id.tv_replier);
            this.f50059t = (TextView) itemView.findViewById(C8207R.id.tv_reply_text);
            this.f50060u = (TextView) itemView.findViewById(C8207R.id.tv_publish_time);
            this.f50040a = (TextView) itemView.findViewById(C8207R.id.btn_share);
            this.f50061v = (TextView) itemView.findViewById(C8207R.id.btn_praise);
            this.f50062w = (TextView) itemView.findViewById(C8207R.id.btn_reply);
            this.f50063x = itemView.findViewById(C8207R.id.content_cover);
            this.f50064y = itemView.findViewById(C8207R.id.attachment_cover);
            this.f50065z = (ImageView) itemView.findViewById(C8207R.id.ivUnreadTag);
            this.f50028A = (FrameLayout) itemView.findViewById(C8207R.id.flPraise);
            this.f50029B = (FrameLayout) itemView.findViewById(C8207R.id.flShare);
            this.f50030C = (FrameLayout) itemView.findViewById(C8207R.id.flReply);
            this.f50031D = itemView.findViewById(C8207R.id.dliver);
            this.f50032E = itemView.findViewById(C8207R.id.bottom_dliver);
            this.f50035H = itemView.findViewById(C8207R.id.view_deliver);
            this.f50033F = itemView.findViewById(C8207R.id.view_cover);
            this.f50034G = (CheckBox) itemView.findViewById(C8207R.id.cb_selector);
            this.f50036I = itemView.findViewById(C8207R.id.ll_tabs_view);
            this.f50037J = (TagFlowLayout) itemView.findViewById(C8207R.id.id_flowlayout_tags);
            this.f50038K = (TextView) itemView.findViewById(C8207R.id.tv_delete_reason);
            this.f50039L = itemView.findViewById(C8207R.id.count);
        }
    }

    /* renamed from: A */
    public final void m55897A(TopicHolder holder, Topic topic) {
        holder.f50045f.setVisibility(8);
    }

    /* renamed from: B */
    public void m55898B(ArrayList<Topic> mSelectTopics) {
        this.f50027i = mSelectTopics;
    }

    /* renamed from: c */
    public void m55899c(View footer) {
        this.f50019a.add(footer);
    }

    /* renamed from: f */
    public List<View> m55902f() {
        return this.f50019a;
    }

    /* renamed from: g */
    public final ArrayList<Attachment> m55903g(List<Attachment> list_attachment) {
        if (list_attachment == null || list_attachment.isEmpty()) {
            return null;
        }
        ArrayList<Attachment> arrayList = new ArrayList<>();
        for (int i11 = 0; i11 < list_attachment.size(); i11++) {
            Attachment attachment = list_attachment.get(i11);
            if (attachment.getAttachmentType() == 29) {
                arrayList.add(attachment);
            }
        }
        return arrayList;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<Topic> list = this.f50026h;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        List<Topic> list = this.f50026h;
        if (list == null) {
            return null;
        }
        return list.get(position);
    }

    /* renamed from: h */
    public ArrayList<Topic> m55904h() {
        return this.f50027i;
    }

    /* renamed from: j */
    public boolean m55906j() {
        return this.f50021c;
    }

    /* renamed from: k */
    public final void m55907k(Topic topic) {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(1);
        sourceData.setTopic(topic);
        C13449m.m51823M(this.f50022d, sourceData);
    }

    /* renamed from: n */
    public final void m55910n(TopicHolder holder, final Topic topic) {
        holder.f50046g.setVisibility(8);
    }

    /* renamed from: o */
    public void m55911o(boolean pChoiceModel) {
        this.f50021c = pChoiceModel;
    }

    /* renamed from: s */
    public void m55915s(InterfaceC14504q onOperateCallbacks) {
        this.f50024f = onOperateCallbacks;
    }

    /* renamed from: t */
    public void m55916t(int recycleType) {
        this.f50020b = recycleType;
    }

    /* renamed from: v */
    public final void m55918v(TopicHolder holder, Topic topic) {
        String content;
        PrefixItem.PrefixFolder prefixFolder;
        int measuredHeight;
        PrefixItem prefixItem;
        if (topic == null || holder == null) {
            return;
        }
        int iM55919w = m55919w(topic);
        if (iM55919w == 0) {
            holder.f50053n.setMaxLines(3);
            holder.f50049j.setMaxLines(3);
        } else if (iM55919w == 1) {
            holder.f50053n.setMaxLines(5);
            holder.f50049j.setMaxLines(3);
        } else if (iM55919w == 2) {
            holder.f50053n.setMaxLines(3);
            holder.f50049j.setMaxLines(2);
        } else {
            holder.f50053n.setMaxLines(4);
            holder.f50049j.setMaxLines(4);
        }
        if (TextUtils.isEmpty(topic.getContent())) {
            holder.f50053n.setText("");
            content = "";
        } else {
            content = topic.getContent();
            holder.f50053n.setText(content.trim());
        }
        String strM55917u = m55917u(topic.getTitle());
        String str = C26117w.m106867s(strM55917u) ? "" : strM55917u;
        holder.f50049j.setText(str);
        if (C26117w.m106865q(str) || topic.isActiveTopic()) {
            holder.f50048i.setVisibility(8);
        } else {
            holder.f50048i.setVisibility(0);
        }
        if (topic.getPrefix() == null || topic.getPrefix().isEmpty() || (prefixItem = topic.getPrefix().get(0)) == null || prefixItem.getPrefixType() != 1 || prefixItem.getPrefixFolder() == null) {
            prefixFolder = null;
        } else {
            prefixFolder = prefixItem.getPrefixFolder();
            content = prefixFolder.folderName + content;
        }
        if (C26117w.m106865q(content) || topic.isActiveTopic()) {
            holder.f50052m.setVisibility(8);
        } else {
            holder.f50052m.setVisibility(0);
        }
        if (holder.f50048i.getVisibility() == 0) {
            holder.f50049j.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            measuredHeight = (int) (holder.f50049j.getMeasuredHeight() / C6514d.m23595d(this.f50022d, 18.0f));
        } else {
            measuredHeight = 0;
        }
        if (measuredHeight >= 4) {
            holder.f50052m.setVisibility(8);
        }
        holder.f50050k.setVisibility(8);
        holder.f50054o.setVisibility(8);
        if (topic.getChoice() == 1) {
            if (holder.f50048i.getVisibility() == 0 || (holder.f50048i.getVisibility() == 8 && holder.f50052m.getVisibility() == 8)) {
                holder.f50050k.setVisibility(0);
                holder.f50054o.setVisibility(8);
                str = "      " + str;
                holder.f50048i.setVisibility(0);
            } else if (holder.f50052m.getVisibility() == 0) {
                holder.f50054o.setVisibility(0);
                content = "      " + content;
            }
        }
        m55905i(str, holder.f50049j, null);
        m55905i(content, holder.f50053n, prefixFolder);
    }

    /* renamed from: x */
    public final void m55920x(TopicHolder holder, final Topic topic) {
        holder.f50063x.setBackgroundColor(0);
        holder.f50064y.setBackgroundColor(0);
        C26119y.m106942q(this.f50022d, ImageUrlBuilder.m98169l(topic.getPhoto()).m98180k(120).m98171b(), holder.f50043d, C25727R.drawable.icon_user_head_portrait);
        holder.f50043d.setOnClickListener(new ViewOnClickListenerC14496i(topic));
        holder.f50044e.setText(topic.getCreaterName());
        holder.f50044e.setOnClickListener(new ViewOnClickListenerC14497j(topic));
        m55897A(holder, topic);
        m55910n(holder, topic);
        m55922z(holder.f50065z, topic);
        holder.f50047h.setText(topic.getCreaterFacility());
        holder.f50047h.setVisibility(8);
        m55918v(holder, topic);
        m55913q(holder, topic);
        m55909m(holder, topic);
        m55914r(holder, topic);
        m55912p(holder, topic);
        m55908l(holder.f50034G, topic);
        m55921y(holder, topic);
        int i11 = this.f50020b;
        if (i11 == 2 || i11 == 3) {
            holder.f50039L.setVisibility(8);
            if (TextUtils.isEmpty(topic.getReason())) {
                holder.f50038K.setVisibility(8);
            } else {
                holder.f50038K.setVisibility(0);
                holder.f50038K.setText("" + topic.getReason());
            }
        } else {
            holder.f50038K.setVisibility(8);
        }
        int i12 = this.f50020b;
        if ((i12 != 0 && i12 != 1) || TextUtils.isEmpty(topic.getFolderUUID()) || TextUtils.isEmpty(topic.getFolderName())) {
            holder.f50051l.setVisibility(8);
        } else {
            holder.f50051l.setVisibility(0);
            holder.f50051l.setText(m55900d(topic.getFolderName()));
        }
        holder.f50051l.setOnClickListener(new ViewOnClickListenerC14498k(topic));
    }

    /* renamed from: y */
    public final void m55921y(TopicHolder holder, final Topic topic) {
        if (topic != null) {
            List<TopicTagsInfo> label = topic.getLabel();
            if (label == null || label.isEmpty()) {
                holder.f50036I.setVisibility(8);
                return;
            }
            holder.f50036I.setVisibility(0);
            holder.f50037J.setAdapter(new C14499l(label));
        }
    }

    public UsersTopicRootTabAdapter(Context context, List<Topic> topicList) {
        this.f50026h = new ArrayList();
        this.f50022d = context;
        this.f50023e = LayoutInflater.from(context);
        this.f50026h = topicList;
        this.f50025g = C24207u.m98746M(context);
    }

    /* renamed from: d */
    public final String m55900d(String name) {
        if (!C26117w.m106867s(name) && name.length() > 10) {
            return name.substring(0, 10).concat(C35212b.f133044f);
        }
        return name;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        TopicHolder topicHolder;
        Object item = getItem(position);
        if (item != null && (item instanceof Topic)) {
            if (convertView == null) {
                convertView = this.f50023e.inflate(C8207R.layout.item_root_topic, (ViewGroup) null);
                topicHolder = new TopicHolder(convertView);
                convertView.setTag(topicHolder);
            } else {
                topicHolder = (TopicHolder) convertView.getTag();
            }
            ((TopicRootItemView) convertView).setChoiceModel(this.f50021c);
            Topic topic = (Topic) item;
            if (m55906j()) {
                topicHolder.f50035H.setVisibility(0);
                topicHolder.f50031D.setVisibility(8);
                topicHolder.f50032E.setVisibility(8);
            } else {
                topicHolder.f50031D.setVisibility(8);
                topicHolder.f50035H.setVisibility(8);
                topicHolder.f50032E.setVisibility(0);
            }
            m55920x(topicHolder, topic);
            topicHolder.f50042c.setOnClickListener(new ViewOnClickListenerC14492e(topic, topicHolder));
            topicHolder.f50042c.setOnLongClickListener(new ViewOnLongClickListenerC14493f(topicHolder, topic));
            topicHolder.f50041b.setType(this.f50020b);
            topicHolder.f50041b.setOnOperateItemCallbacks(new C14494g(topicHolder, topic));
        }
        return convertView;
    }

    /* renamed from: i */
    public final void m55905i(String content, TextView tvContent, PrefixItem.PrefixFolder prefixFolder) {
        if (C26117w.m106865q(content)) {
            content = "";
        }
        if (prefixFolder != null) {
            try {
                if (!C26117w.m106867s(prefixFolder.folderName)) {
                    int iIndexOf = content.indexOf(prefixFolder.folderName);
                    if (iIndexOf < 0) {
                        return;
                    }
                    SpannableString spannableString = new SpannableString(content);
                    spannableString.setSpan(new C14500m(prefixFolder), iIndexOf, prefixFolder.folderName.length() + iIndexOf, 33);
                    tvContent.setMovementMethod(LinkMovementMethod.getInstance());
                    tvContent.setText(spannableString.toString().trim());
                    return;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
        tvContent.setText(content.trim());
    }

    /* renamed from: m */
    public final void m55909m(final TopicHolder holder, final Topic topic) {
        if (topic.getAttachment() != null && !topic.getAttachment().isEmpty()) {
            holder.f50056q.setOnItemLongClickListener(new C14501n(holder, topic));
            List<Attachment> attachment = topic.getAttachment();
            int iM55901e = m55901e(attachment);
            if (iM55901e != -1) {
                holder.f50056q.setVisibility(0);
                holder.f50056q.m31948n(attachment, iM55901e);
            } else {
                holder.f50056q.setVisibility(8);
            }
            for (int i11 = 0; i11 < holder.f50056q.getAttachmentListSize(); i11++) {
                AttachmentView attachmentViewM31944j = holder.f50056q.m31944j(i11);
                if (attachmentViewM31944j != null && topic.isClickable()) {
                    attachmentViewM31944j.setOperationCallback(null);
                }
            }
            return;
        }
        holder.f50056q.setVisibility(8);
    }

    /* renamed from: p */
    public final void m55912p(TopicHolder holder, final Topic topic) {
        long create_time = topic.getCreate_time();
        if (create_time > 0) {
            holder.f50060u.setText(C22785o0.m91434a(create_time));
            holder.f50060u.setVisibility(0);
        } else {
            holder.f50060u.setVisibility(8);
        }
        holder.f50029B.setOnClickListener(new ViewOnClickListenerC14489b(topic, holder));
        holder.f50040a.setText(C8207R.string.topic_share);
        holder.f50061v.setText(C8207R.string.topic_like);
        holder.f50061v.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.dynamic_prise, 0, 0, 0);
        if (!topic.isShowPraiseCount()) {
            holder.f50061v.setText(C8207R.string.topic_like);
        } else {
            holder.f50061v.setText(topic.getS_praiseCount2());
        }
        if (topic.getIsPraise() == 0) {
            holder.f50061v.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.dynamic_prise, 0, 0, 0);
        } else {
            holder.f50061v.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.dynamic_prised, 0, 0, 0);
        }
        holder.f50028A.setOnClickListener(new ViewOnClickListenerC14490c(topic));
        holder.f50062w.setText(this.f50022d.getString(C8207R.string.topic_review));
        if (!topic.isShowReplyCount()) {
            holder.f50062w.setText(this.f50022d.getString(C8207R.string.topic_review));
        } else {
            holder.f50062w.setText(topic.getS_replyCount2());
        }
        holder.f50030C.setOnClickListener(new ViewOnClickListenerC14491d(topic));
    }

    /* renamed from: q */
    public final void m55913q(final TopicHolder holder, final Topic topic) {
        List<TopicImage> content_imgs = topic.getContent_imgs();
        List<Attachment> attachment = topic.getAttachment();
        m55901e(attachment);
        ArrayList<Attachment> arrayListM55903g = m55903g(attachment);
        if (content_imgs != null && !content_imgs.isEmpty()) {
            holder.f50055p.setVisibility(0);
            holder.f50041b.setVisibility(0);
            content_imgs.size();
            if (arrayListM55903g != null && !arrayListM55903g.isEmpty()) {
                holder.f50041b.m74133n(content_imgs, arrayListM55903g);
                return;
            } else {
                holder.f50041b.m74133n(content_imgs, null);
                return;
            }
        }
        if (attachment != null && !attachment.isEmpty()) {
            if (arrayListM55903g != null && !arrayListM55903g.isEmpty()) {
                holder.f50041b.m74133n(null, arrayListM55903g);
                holder.f50055p.setVisibility(0);
                holder.f50041b.setVisibility(0);
                return;
            } else {
                holder.f50055p.setVisibility(8);
                holder.f50041b.setVisibility(8);
                return;
            }
        }
        holder.f50055p.setVisibility(8);
        holder.f50041b.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0074  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m55914r(TopicHolder holder, final Topic topic) {
        String content;
        LastReply lastReply = topic.getLastReply();
        if (lastReply != null && lastReply.getUid() != 0) {
            String name = lastReply.getName();
            if (C26117w.m106865q(name)) {
                name = lastReply.getNick();
            }
            if (name == null) {
                name = "";
            }
            holder.f50058s.setText(name + ": ");
            holder.f50058s.setOnClickListener(new ViewOnClickListenerC14502o(lastReply));
            if (lastReply.getContent() == null) {
                content = "";
            } else {
                content = lastReply.getContent();
            }
            Spannable smiledText = SmileUtils.getSmiledText(this.f50022d, (CharSequence) content, true);
            if (smiledText != null) {
                if (!C26117w.m106867s(((Object) smiledText) + "")) {
                    holder.f50059t.setText(smiledText);
                } else {
                    holder.f50059t.setText(content);
                }
            }
            holder.f50042c.setTag(holder);
            holder.f50059t.setTag(holder);
            holder.f50059t.setOnClickListener(new ViewOnClickListenerC14503p(topic));
            holder.f50057r.setOnClickListener(new ViewOnClickListenerC14488a(topic));
            holder.f50057r.setVisibility(0);
            return;
        }
        holder.f50057r.setVisibility(8);
    }

    /* renamed from: u */
    public final String m55917u(String title) {
        String str = "";
        if (TextUtils.isEmpty(title)) {
            return "";
        }
        if (title.contains("\n")) {
            String[] strArrSplit = title.split("\n");
            for (int i11 = 0; i11 < strArrSplit.length; i11++) {
                if (!TextUtils.isEmpty(strArrSplit[i11])) {
                    str = str + "\n" + strArrSplit[i11];
                }
            }
            if (!TextUtils.isEmpty(str)) {
                return str.substring(1, str.length());
            }
            return str;
        }
        return title;
    }

    /* renamed from: z */
    public final void m55922z(ImageView ivUnreadTag, Topic item) {
        if (item.getAlreadlyRead() == 1) {
            ivUnreadTag.setVisibility(8);
        } else {
            ivUnreadTag.setVisibility(8);
        }
    }
}
