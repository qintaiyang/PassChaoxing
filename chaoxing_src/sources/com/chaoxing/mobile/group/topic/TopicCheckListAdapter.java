package com.chaoxing.mobile.group.topic;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.mobile.attachment.view.AttachmentViewLayout;
import com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.TopicTagsInfo;
import com.chaoxing.mobile.group.bean.CourseGroupClassItem;
import com.chaoxing.mobile.group.bean.PrefixItem;
import com.chaoxing.mobile.group.bean.TopicRepleCheckBean;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.mobileoa.approval.C17202j;
import com.chaoxing.mobile.note.widget.DynamicItemImageAndVideoLayout;
import com.chaoxing.mobile.resource.flower.StatisUserDataView;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.zhy.view.flowlayout.AbstractC32285a;
import com.zhy.view.flowlayout.FlowLayout;
import com.zhy.view.flowlayout.TagFlowLayout;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicCheckListAdapter extends BaseArrayRecyclerViewAdapter {

    /* renamed from: f */
    public List<TopicCheck> f49580f;

    /* renamed from: g */
    public Context f49581g;

    /* renamed from: h */
    public int f49582h;

    /* renamed from: i */
    public String f49583i;

    /* renamed from: j */
    public InterfaceC14370s f49584j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckListAdapter$a */
    public class ViewOnClickListenerC14352a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicCheck f49585a;

        public ViewOnClickListenerC14352a(final TopicCheck val$topic) {
            this.f49585a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicCheckListAdapter.this.f49584j != null) {
                TopicCheckListAdapter.this.f49584j.mo55505f(this.f49585a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckListAdapter$b */
    public class ViewOnClickListenerC14353b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicCheck f49587a;

        public ViewOnClickListenerC14353b(final TopicCheck val$topic) {
            this.f49587a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicCheckListAdapter.this.f49584j != null) {
                TopicCheckListAdapter.this.f49584j.mo55505f(this.f49587a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckListAdapter$c */
    public class C14354c extends AbstractC32285a {
        public C14354c(List datas) {
            super(datas);
        }

        @Override // com.zhy.view.flowlayout.AbstractC32285a
        /* renamed from: d */
        public View mo53768d(FlowLayout parent, final int position, Object sf1) {
            View viewInflate = LayoutInflater.from(TopicCheckListAdapter.this.f49581g).inflate(C8207R.layout.layout_topic_list_tabs, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tv_tab_name);
            if (sf1 instanceof TopicTagsInfo) {
                textView.setText("" + ((TopicTagsInfo) sf1).getName());
            }
            return viewInflate;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckListAdapter$d */
    public class ViewOnClickListenerC14355d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicCheck f49590a;

        public ViewOnClickListenerC14355d(final TopicCheck val$topic) {
            this.f49590a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicCheckListAdapter.this.f49584j != null) {
                TopicCheckListAdapter.this.f49584j.mo55508i(this.f49590a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckListAdapter$e */
    public class C14356e extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ PrefixItem.PrefixFolder f49592a;

        public C14356e(final PrefixItem.PrefixFolder val$prefixFolder) {
            this.f49592a = val$prefixFolder;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            TopicCheckListAdapter.this.m55489H(this.f49592a);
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
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckListAdapter$f */
    public class C14357f implements DynamicItemImageAndVideoLayout.InterfaceC18776d {
        public C14357f() {
        }

        @Override // com.chaoxing.mobile.note.widget.DynamicItemImageAndVideoLayout.InterfaceC18776d
        /* renamed from: a */
        public void mo53971a(List<TopicImage> list, int offset) {
            if (list == null || list.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<TopicImage> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getImgUrl());
            }
            TopicImageViewerActivity.m60132C5(TopicCheckListAdapter.this.f49581g, arrayList, offset);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckListAdapter$g */
    public class C14358g implements AttachmentViewLayout.InterfaceC8393h {
        @Override // com.chaoxing.mobile.attachment.view.AttachmentViewLayout.InterfaceC8393h
        /* renamed from: a */
        public boolean mo31954a(boolean supported, AttachmentView attachmentView) {
            return false;
        }

        public C14358g() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckListAdapter$h */
    public class ViewOnClickListenerC14359h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicCheck f49596a;

        public ViewOnClickListenerC14359h(final TopicCheck val$topic) {
            this.f49596a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (TopicCheckListAdapter.this.f49584j != null) {
                TopicCheckListAdapter.this.f49584j.mo55510k(this.f49596a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckListAdapter$i */
    public class ViewOnClickListenerC14360i implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicCheck f49598a;

        public ViewOnClickListenerC14360i(final TopicCheck val$topic) {
            this.f49598a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicCheckListAdapter.this.f49584j != null) {
                TopicCheckListAdapter.this.f49584j.mo55504e(this.f49598a.getCreate_puid());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckListAdapter$j */
    public class ViewOnClickListenerC14361j implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicCheck f49600a;

        public ViewOnClickListenerC14361j(final TopicCheck val$topic) {
            this.f49600a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicCheckListAdapter.this.f49584j != null) {
                TopicCheckListAdapter.this.f49584j.mo55504e(this.f49600a.getCreate_puid());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckListAdapter$k */
    public class ViewOnClickListenerC14362k implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicCheck f49602a;

        public ViewOnClickListenerC14362k(final TopicCheck val$topic) {
            this.f49602a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicCheckListAdapter.this.f49584j != null) {
                TopicCheckListAdapter.this.f49584j.mo55508i(this.f49602a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckListAdapter$l */
    public class ViewOnClickListenerC14363l implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicCheck f49604a;

        public ViewOnClickListenerC14363l(final TopicCheck val$topic) {
            this.f49604a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicCheckListAdapter.this.f49584j != null) {
                TopicCheckListAdapter.this.f49584j.mo55507h(this.f49604a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckListAdapter$m */
    public class ViewOnClickListenerC14364m implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicCheck f49606a;

        public ViewOnClickListenerC14364m(final TopicCheck val$topic) {
            this.f49606a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicCheckListAdapter.this.f49584j != null) {
                TopicCheckListAdapter.this.f49584j.mo55506g(this.f49606a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckListAdapter$n */
    public class C14365n extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ TopicRepleCheckBean.C13726b f49608a;

        public C14365n(final TopicRepleCheckBean.C13726b val$bbsInvitation) {
            this.f49608a = val$bbsInvitation;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (TopicCheckListAdapter.this.f49584j != null) {
                TopicCheckListAdapter.this.f49584j.mo55504e(this.f49608a.m52695e() + "");
            }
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
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckListAdapter$o */
    public class C14366o extends ClickableSpan {
        public C14366o() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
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
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckListAdapter$p */
    public class ViewOnClickListenerC14367p implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicCheck f49611a;

        public ViewOnClickListenerC14367p(final TopicCheck val$topic) {
            this.f49611a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicCheckListAdapter.this.f49584j != null) {
                TopicCheckListAdapter.this.f49584j.mo55505f(this.f49611a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckListAdapter$q */
    public class ViewOnClickListenerC14368q implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicCheck f49613a;

        public ViewOnClickListenerC14368q(final TopicCheck val$topic) {
            this.f49613a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (TopicCheckListAdapter.this.f49584j != null) {
                TopicCheckListAdapter.this.f49584j.mo55505f(this.f49613a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckListAdapter$r */
    public class C14369r extends RecyclerView.ViewHolder {

        /* renamed from: A */
        public View f49615A;

        /* renamed from: a */
        public View f49617a;

        /* renamed from: b */
        public View f49618b;

        /* renamed from: c */
        public CircleImageView f49619c;

        /* renamed from: d */
        public TextView f49620d;

        /* renamed from: e */
        public TextView f49621e;

        /* renamed from: f */
        public TextView f49622f;

        /* renamed from: g */
        public RelativeLayout f49623g;

        /* renamed from: h */
        public TextView f49624h;

        /* renamed from: i */
        public TextView f49625i;

        /* renamed from: j */
        public RelativeLayout f49626j;

        /* renamed from: k */
        public FrameLayout f49627k;

        /* renamed from: l */
        public AttachmentViewLayout f49628l;

        /* renamed from: m */
        public View f49629m;

        /* renamed from: n */
        public StatisUserDataView f49630n;

        /* renamed from: o */
        public TextView f49631o;

        /* renamed from: p */
        public TextView f49632p;

        /* renamed from: q */
        public TextView f49633q;

        /* renamed from: r */
        public TextView f49634r;

        /* renamed from: s */
        public DynamicItemImageAndVideoLayout f49635s;

        /* renamed from: t */
        public View f49636t;

        /* renamed from: u */
        public TagFlowLayout f49637u;

        /* renamed from: v */
        public View f49638v;

        /* renamed from: w */
        public TextView f49639w;

        /* renamed from: x */
        public TextView f49640x;

        /* renamed from: y */
        public TextView f49641y;

        /* renamed from: z */
        public TextView f49642z;

        public C14369r(View convertView) {
            super(convertView);
            this.f49617a = convertView;
            this.f49618b = convertView.findViewById(C8207R.id.content_view);
            this.f49619c = (CircleImageView) convertView.findViewById(C8207R.id.ivAvatar);
            this.f49620d = (TextView) convertView.findViewById(C8207R.id.tvAuthor);
            this.f49621e = (TextView) convertView.findViewById(C8207R.id.tvPublishTime);
            this.f49622f = (TextView) convertView.findViewById(C8207R.id.tvOrganization);
            this.f49623g = (RelativeLayout) convertView.findViewById(C8207R.id.rlContentBody);
            this.f49624h = (TextView) convertView.findViewById(C8207R.id.tvTitle);
            this.f49625i = (TextView) convertView.findViewById(C8207R.id.tvContent);
            this.f49626j = (RelativeLayout) convertView.findViewById(C8207R.id.rlImage);
            this.f49627k = (FrameLayout) convertView.findViewById(C8207R.id.flAttachment);
            this.f49628l = (AttachmentViewLayout) convertView.findViewById(C8207R.id.viewAttachment);
            this.f49629m = convertView.findViewById(C8207R.id.viewCover);
            this.f49630n = (StatisUserDataView) convertView.findViewById(C8207R.id.userFlower);
            this.f49632p = (TextView) convertView.findViewById(C8207R.id.tvTitleDigest);
            this.f49633q = (TextView) convertView.findViewById(C8207R.id.tvDelete);
            this.f49634r = (TextView) convertView.findViewById(C8207R.id.tvRelease);
            this.f49631o = (TextView) convertView.findViewById(C8207R.id.tvContentDigest);
            this.f49635s = (DynamicItemImageAndVideoLayout) convertView.findViewById(C8207R.id.vg_images);
            this.f49636t = convertView.findViewById(C8207R.id.ll_tabs_view);
            this.f49637u = (TagFlowLayout) convertView.findViewById(C8207R.id.id_flowlayout_tags);
            this.f49638v = convertView.findViewById(C8207R.id.llReply_content);
            this.f49639w = (TextView) convertView.findViewById(C8207R.id.tvReplyTitle);
            this.f49640x = (TextView) convertView.findViewById(C8207R.id.tvReplyContent);
            this.f49641y = (TextView) convertView.findViewById(C8207R.id.tvFromInfo);
            this.f49642z = (TextView) convertView.findViewById(C8207R.id.tv_fj_fold);
            this.f49615A = convertView.findViewById(C8207R.id.view_segmentation);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicCheckListAdapter$s */
    public interface InterfaceC14370s {
        /* renamed from: a */
        CourseGroupClassItem mo55503a();

        /* renamed from: e */
        void mo55504e(String uId);

        /* renamed from: f */
        void mo55505f(TopicCheck item);

        /* renamed from: g */
        void mo55506g(TopicCheck topic);

        /* renamed from: h */
        void mo55507h(TopicCheck topic);

        /* renamed from: i */
        void mo55508i(TopicCheck item);

        /* renamed from: j */
        UserFlower mo55509j(TopicCheck topic);

        /* renamed from: k */
        void mo55510k(TopicCheck topic);
    }

    /* renamed from: E */
    public final int m55486E(List<Attachment> list_attachment) {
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

    @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
    /* renamed from: u */
    public int mo26339u(int position) {
        return 0;
    }

    /* renamed from: D */
    private String m55485D(long time) {
        return time <= 0 ? "" : new SimpleDateFormat(C17202j.f61501f).format(new Date()).toString().equals(new SimpleDateFormat(C17202j.f61501f).format(new Date(time)).toString()) ? new SimpleDateFormat("MM-dd HH:mm").format(Long.valueOf(time)).toString() : new SimpleDateFormat("yyyy-MM-dd HH:mm").format(Long.valueOf(time)).toString();
    }

    /* renamed from: F */
    public final ArrayList<Attachment> m55487F(List<Attachment> list_attachment) {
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

    /* renamed from: G */
    public final void m55488G(String content, TextView tvContent, PrefixItem.PrefixFolder prefixFolder) {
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
                    spannableString.setSpan(new C14356e(prefixFolder), iIndexOf, prefixFolder.folderName.length() + iIndexOf, 33);
                    tvContent.setMovementMethod(LinkMovementMethod.getInstance());
                    tvContent.setText(spannableString);
                    return;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
        if (C26117w.m106867s(this.f49583i)) {
            tvContent.setText(content);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(content);
        String lowerCase = this.f49583i.toLowerCase();
        tvContent.setText(C26117w.m106863o(C26117w.m106863o(spannableStringBuilder, lowerCase, Color.parseColor(WheelView.f45509w)), this.f49583i.toUpperCase(), Color.parseColor(WheelView.f45509w)));
    }

    /* renamed from: H */
    public final void m55489H(PrefixItem.PrefixFolder prefixFolder) {
        InterfaceC14370s interfaceC14370s = this.f49584j;
        if (interfaceC14370s != null) {
            C14125v.m54301p(this.f49581g, prefixFolder.circleId, (int) prefixFolder.folderId, prefixFolder.folderName, interfaceC14370s.mo55503a());
        } else {
            C14125v.m54301p(this.f49581g, prefixFolder.circleId, (int) prefixFolder.folderId, prefixFolder.folderName, null);
        }
    }

    /* renamed from: K */
    public final void m55492K(final C14369r holder, final List<TopicImage> imgData, final TopicCheck topic) {
        if (imgData == null || imgData.isEmpty()) {
            holder.f49635s.setVisibility(8);
            holder.f49626j.setVisibility(8);
        } else {
            holder.f49626j.setVisibility(0);
            holder.f49635s.setVisibility(0);
        }
    }

    /* renamed from: M */
    public void m55494M(String searchContent) {
        this.f49583i = searchContent;
    }

    /* renamed from: N */
    public void m55495N(int showReplyTopic) {
        this.f49582h = showReplyTopic;
    }

    /* renamed from: O */
    public final void m55496O(final C14369r holder, final TopicCheck topic) throws Resources.NotFoundException {
        holder.f49626j.setVisibility(8);
        holder.f49632p.setVisibility(8);
        holder.f49631o.setVisibility(8);
        holder.f49620d.setText(topic.getCreaterName());
        if (this.f49582h != 1) {
            C26119y.m106942q(this.f49581g, topic.getPhoto(), holder.f49619c, C25727R.drawable.icon_user_head_portrait);
        } else if (topic.getTopic() != null) {
            String pic = topic.getTopic().getPic();
            if (!TextUtils.isEmpty(pic)) {
                C26119y.m106942q(this.f49581g, pic, holder.f49619c, C25727R.drawable.icon_user_head_portrait);
            }
        }
        holder.f49619c.setOnClickListener(new ViewOnClickListenerC14360i(topic));
        holder.f49620d.setOnClickListener(new ViewOnClickListenerC14361j(topic));
        m55500S(holder, topic);
        holder.f49622f.setText(topic.getCreaterFacility());
        holder.f49622f.setVisibility(8);
        m55493L(holder, topic);
        m55491J(holder, topic);
        m55490I(holder, topic);
        m55501T(holder, topic);
        holder.f49618b.setOnClickListener(new ViewOnClickListenerC14362k(topic));
        holder.f49633q.setOnClickListener(new ViewOnClickListenerC14363l(topic));
        holder.f49634r.setOnClickListener(new ViewOnClickListenerC14364m(topic));
        m55498Q(holder, topic);
        m55499R(holder, topic);
    }

    /* renamed from: P */
    public void m55497P(InterfaceC14370s topicItemListener) {
        this.f49584j = topicItemListener;
    }

    /* renamed from: Q */
    public final void m55498Q(C14369r holder, final TopicCheck topic) {
        if (topic != null) {
            List<TopicTagsInfo> label = topic.getLabel();
            if (label == null || label.isEmpty()) {
                holder.f49636t.setVisibility(8);
                return;
            }
            holder.f49636t.setVisibility(0);
            holder.f49637u.setAdapter(new C14354c(label));
        }
    }

    /* renamed from: R */
    public final void m55499R(C14369r holder, TopicCheck topic) {
        String str;
        if (this.f49582h == 1) {
            holder.f49638v.setVisibility(0);
        } else {
            holder.f49638v.setVisibility(8);
        }
        TopicRepleCheckBean topic2 = topic.getTopic();
        if (topic2 != null) {
            if (topic.getRoot_id() <= -1) {
                String title = topic2.getTitle();
                if (TextUtils.isEmpty(title)) {
                    holder.f49639w.setVisibility(8);
                } else {
                    holder.f49639w.setText(title);
                    holder.f49639w.setVisibility(0);
                }
            } else if (topic2.getBbsInvitation() != null) {
                TopicRepleCheckBean.C13726b bbsInvitation = topic2.getBbsInvitation();
                if (TextUtils.isEmpty(bbsInvitation.m52694d())) {
                    str = "";
                } else {
                    str = bbsInvitation.m52694d() + ": ";
                }
                SpannableString spannableString = new SpannableString(str + bbsInvitation.m52692b());
                if (!TextUtils.isEmpty(str)) {
                    spannableString.setSpan(new C14365n(bbsInvitation), 0, str.length(), 33);
                }
                holder.f49639w.setMovementMethod(LinkMovementMethod.getInstance());
                holder.f49639w.setText(spannableString);
                holder.f49639w.setVisibility(0);
            }
            String content = topic2.getContent();
            if (TextUtils.isEmpty(content)) {
                holder.f49640x.setVisibility(8);
            } else {
                holder.f49640x.setText(content + "");
                holder.f49640x.setVisibility(0);
            }
            String circleName = topic2.getCircleName();
            if (TextUtils.isEmpty(circleName)) {
                holder.f49641y.setVisibility(8);
            } else {
                holder.f49641y.setVisibility(0);
                SpannableString spannableString2 = new SpannableString(String.format("来自-%s的小组话题", circleName));
                spannableString2.setSpan(new C14366o(), 3, circleName.length() + 3, 33);
                holder.f49641y.setMovementMethod(LinkMovementMethod.getInstance());
                holder.f49641y.setText(spannableString2);
            }
        }
        holder.f49641y.setOnClickListener(new ViewOnClickListenerC14367p(topic));
        holder.f49639w.setOnClickListener(new ViewOnClickListenerC14368q(topic));
        holder.f49640x.setOnClickListener(new ViewOnClickListenerC14352a(topic));
        holder.f49638v.setOnClickListener(new ViewOnClickListenerC14353b(topic));
    }

    /* renamed from: S */
    public final void m55500S(C14369r holder, TopicCheck topic) {
        PrefixItem.PrefixFolder prefixFolder;
        PrefixItem prefixItem;
        holder.f49624h.setMaxLines(4);
        holder.f49625i.setMaxLines(4);
        String title = topic.getTitle();
        holder.f49624h.setText(title);
        String content = topic.getContent();
        holder.f49625i.setText(content);
        int measuredHeight = 0;
        if (topic.getPrefix() == null || topic.getPrefix().isEmpty() || (prefixItem = topic.getPrefix().get(0)) == null || prefixItem.getPrefixType() != 1 || prefixItem.getPrefixFolder() == null) {
            prefixFolder = null;
        } else {
            prefixFolder = prefixItem.getPrefixFolder();
            content = prefixFolder.folderName + content;
        }
        if (C26117w.m106865q(title)) {
            holder.f49624h.setVisibility(8);
        } else {
            holder.f49624h.setVisibility(0);
        }
        if (C26117w.m106865q(content)) {
            holder.f49625i.setVisibility(8);
        } else {
            holder.f49625i.setVisibility(0);
        }
        if (topic.getChoice() == 1) {
            if (holder.f49624h.getVisibility() == 0) {
                title = "      " + title;
                holder.f49632p.setVisibility(0);
            } else if (holder.f49625i.getVisibility() == 0) {
                content = "      " + content;
                holder.f49631o.setVisibility(0);
            } else {
                holder.f49632p.setVisibility(0);
            }
        }
        m55488G(title, holder.f49624h, null);
        m55488G(content, holder.f49625i, prefixFolder);
        if (holder.f49624h.getVisibility() == 0) {
            holder.f49624h.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            measuredHeight = (int) (holder.f49624h.getMeasuredHeight() / C6514d.m23595d(this.f49581g, 18.0f));
        }
        if (measuredHeight < 4) {
            holder.f49625i.setMaxLines(4 - measuredHeight);
        } else {
            holder.f49625i.setVisibility(8);
        }
        holder.f49625i.setOnClickListener(new ViewOnClickListenerC14355d(topic));
    }

    /* renamed from: T */
    public final void m55501T(C14369r holder, TopicCheck topic) {
        holder.f49630n.setVisibility(8);
        InterfaceC14370s interfaceC14370s = this.f49584j;
        if (interfaceC14370s != null) {
            UserFlower userFlowerMo55509j = interfaceC14370s.mo55509j(topic);
            if (userFlowerMo55509j == null) {
                return;
            }
            Account account = new Account();
            account.setUid(topic.getCreaterId() + "");
            account.setPuid(userFlowerMo55509j.getPuid());
            account.setName(topic.getCreaterName());
            if (holder.f49630n.m83334k(userFlowerMo55509j.getCount(), account) == 1) {
                holder.f49630n.setVisibility(0);
            }
        }
        holder.f49630n.setVisibility(8);
    }

    /* renamed from: U */
    public final void m55502U(boolean isShow, final TopicCheck reply, int attachmentsSize, final C14369r holder) {
        if (!isShow) {
            holder.f49642z.setVisibility(8);
            return;
        }
        holder.f49642z.setVisibility(0);
        if (reply.getIsAttachmentFold() == 1) {
            holder.f49642z.setCompoundDrawablesWithIntrinsicBounds(this.f49581g.getResources().getDrawable(C8207R.drawable.icon_more_atts), (Drawable) null, this.f49581g.getResources().getDrawable(C8207R.drawable.gray_ic_up_reply), (Drawable) null);
        } else {
            holder.f49642z.setCompoundDrawablesWithIntrinsicBounds(this.f49581g.getResources().getDrawable(C8207R.drawable.icon_more_atts), (Drawable) null, this.f49581g.getResources().getDrawable(C8207R.drawable.gray_ic_down_reply), (Drawable) null);
        }
        holder.f49642z.setText("共" + attachmentsSize + "个附件");
    }

    @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
    /* renamed from: r */
    public int mo26338r() {
        return this.f49580f.size();
    }

    @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
    /* renamed from: x */
    public void mo26340x(@NonNull RecyclerView.ViewHolder holder, int position) throws Resources.NotFoundException {
        if (holder instanceof C14369r) {
            C14369r c14369r = (C14369r) holder;
            TopicCheck topicCheck = this.f49580f.get(position);
            if (topicCheck == null) {
                return;
            }
            m55496O(c14369r, topicCheck);
        }
    }

    public TopicCheckListAdapter(List<TopicCheck> topicList, Context mContext) {
        this.f49580f = topicList;
        this.f49581g = mContext;
        if (topicList == null) {
            this.f49580f = new ArrayList();
        }
    }

    /* renamed from: I */
    public final void m55490I(final C14369r holder, final TopicCheck topic) throws Resources.NotFoundException {
        if (topic.getAttachment() != null && !topic.getAttachment().isEmpty()) {
            holder.f49628l.setOnItemLongClickListener(new C14358g());
            List<Attachment> attachment = topic.getAttachment();
            holder.f49628l.setShowTailView(false);
            if (topic.getIsAttachmentFold() == 1) {
                m55502U(true, topic, attachment.size(), holder);
                holder.f49628l.setAttachmentList(attachment);
            } else if (attachment != null && attachment.size() > 1) {
                m55502U(true, topic, attachment.size(), holder);
                ArrayList arrayList = new ArrayList();
                arrayList.add(attachment.get(0));
                holder.f49628l.setAttachmentList(arrayList);
            } else {
                m55502U(false, topic, 0, holder);
                holder.f49628l.setAttachmentList(attachment);
            }
            holder.f49615A.setVisibility(0);
            holder.f49628l.setVisibility(0);
            holder.f49642z.setOnClickListener(new ViewOnClickListenerC14359h(topic));
            return;
        }
        holder.f49628l.setVisibility(8);
        holder.f49642z.setVisibility(8);
    }

    /* renamed from: J */
    public final void m55491J(final C14369r holder, final TopicCheck topic) {
        List<TopicImage> content_imgs = topic.getContent_imgs();
        List<Attachment> attachment = topic.getAttachment();
        ArrayList<Attachment> arrayListM55487F = m55487F(attachment);
        if (content_imgs != null && !content_imgs.isEmpty()) {
            holder.f49626j.setVisibility(0);
            holder.f49635s.setVisibility(0);
            content_imgs.size();
            if (arrayListM55487F != null && !arrayListM55487F.isEmpty()) {
                holder.f49635s.m74133n(content_imgs, arrayListM55487F);
            } else {
                holder.f49635s.m74133n(content_imgs, null);
            }
        } else if (attachment != null && !attachment.isEmpty() && arrayListM55487F != null && !arrayListM55487F.isEmpty()) {
            holder.f49635s.m74133n(null, arrayListM55487F);
            holder.f49626j.setVisibility(0);
            holder.f49635s.setVisibility(0);
        } else {
            holder.f49626j.setVisibility(8);
            holder.f49635s.setVisibility(8);
        }
        if (this.f49582h == 1) {
            holder.f49635s.setTypeReply(1);
            holder.f49635s.setOnOperateItemImageCallbacks(new C14357f());
        }
    }

    /* renamed from: L */
    public final void m55493L(C14369r holder, TopicCheck topic) {
        if (topic.getCreate_time() > 0) {
            holder.f49621e.setText(m55485D(topic.getCreate_time()));
            holder.f49621e.setVisibility(0);
        } else {
            holder.f49621e.setText("");
            holder.f49621e.setVisibility(8);
        }
    }

    @Override // com.chaoxing.mobile.fanya.BaseArrayRecyclerViewAdapter
    /* renamed from: y */
    public RecyclerView.ViewHolder mo26341y(@NonNull ViewGroup parent, int viewType) {
        return new C14369r(LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_topic_check, (ViewGroup) null));
    }
}
