package com.chaoxing.mobile.group.p230ui;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.util.SparseIntArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bi.C2979d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.mobile.attachment.view.AttachmentViewLayout;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.AtToInfo;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.OperationAuth;
import com.chaoxing.mobile.group.ReplyAuth;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.group.bean.ScoreItem;
import com.chaoxing.mobile.note.views.ReplyItemView;
import com.chaoxing.mobile.note.widget.ReplyItemImageLayout;
import com.chaoxing.mobile.resource.flower.StatisUserDataView;
import com.chaoxing.mobile.widget.C23409j;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24207u;
import com.fanzhou.C25727R;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.util.C26109o;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p584ft.C33141a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.j3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15890j3 extends BaseAdapter {

    /* renamed from: p */
    public static final long f56285p = 360000;

    /* renamed from: q */
    public static int f56286q = C8207R.layout.item_topic_reply_batch_score;

    /* renamed from: a */
    public String f56287a;

    /* renamed from: b */
    public Context f56288b;

    /* renamed from: c */
    public LayoutInflater f56289c;

    /* renamed from: d */
    public OperationAuth f56290d;

    /* renamed from: e */
    public long f56291e;

    /* renamed from: f */
    public C24207u f56292f;

    /* renamed from: g */
    public Topic f56293g;

    /* renamed from: h */
    public Group f56294h;

    /* renamed from: i */
    public boolean f56295i;

    /* renamed from: j */
    public List<TopicReply> f56296j;

    /* renamed from: k */
    public List<TopicReply> f56297k;

    /* renamed from: l */
    public Map<Long, Boolean> f56298l;

    /* renamed from: m */
    public c f56299m;

    /* renamed from: n */
    public boolean f56300n;

    /* renamed from: o */
    public boolean f56301o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.j3$a */
    public class a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f56302a;

        public a(final TopicReply val$topicReply) {
            this.f56302a = val$topicReply;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean checked) {
            C15890j3.this.f56299m.mo60430b(compoundButton, this.f56302a, checked);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.j3$b */
    public class b implements PopupWindow.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ View f56304a;

        public b(final View val$viewCover) {
            this.f56304a = val$viewCover;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            View view = this.f56304a;
            if (view != null) {
                view.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.j3$c */
    public interface c {
        /* renamed from: a */
        boolean mo60429a(TopicReply item);

        /* renamed from: b */
        void mo60430b(CompoundButton compoundButton, TopicReply item, boolean checked);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.j3$d */
    public static final class d {

        /* renamed from: A */
        public CheckBox f56306A;

        /* renamed from: B */
        public RelativeLayout f56307B;

        /* renamed from: a */
        public CircleImageView f56308a;

        /* renamed from: b */
        public TextView f56309b;

        /* renamed from: c */
        public TextView f56310c;

        /* renamed from: d */
        public StatisUserDataView f56311d;

        /* renamed from: e */
        public Button f56312e;

        /* renamed from: f */
        public Button f56313f;

        /* renamed from: g */
        public Button f56314g;

        /* renamed from: h */
        public TextView f56315h;

        /* renamed from: i */
        public TextView f56316i;

        /* renamed from: j */
        public RelativeLayout f56317j;

        /* renamed from: k */
        public RelativeLayout f56318k;

        /* renamed from: l */
        public ReplyItemView f56319l;

        /* renamed from: m */
        public TextView f56320m;

        /* renamed from: n */
        public ReplyItemImageLayout f56321n;

        /* renamed from: o */
        public TextView f56322o;

        /* renamed from: p */
        public View f56323p;

        /* renamed from: q */
        public LinearLayout f56324q;

        /* renamed from: r */
        public TextView f56325r;

        /* renamed from: s */
        public TextView f56326s;

        /* renamed from: t */
        public RelativeLayout f56327t;

        /* renamed from: u */
        public RelativeLayout f56328u;

        /* renamed from: v */
        public TextView f56329v;

        /* renamed from: w */
        public ImageView f56330w;

        /* renamed from: x */
        public TextView f56331x;

        /* renamed from: y */
        public LinearLayout f56332y;

        /* renamed from: z */
        public AttachmentViewLayout f56333z;
    }

    public C15890j3(Context context, List<TopicReply> replyList, OperationAuth operationAuth) {
        this(context, replyList, null, operationAuth);
    }

    /* renamed from: b */
    public int m61362b() {
        for (int i11 = 0; i11 < this.f56296j.size() + this.f56297k.size(); i11++) {
            long id2 = ((TopicReply) getItem(i11)).getId();
            if (this.f56298l.get(Long.valueOf(id2)) != null && this.f56298l.get(Long.valueOf(id2)).booleanValue()) {
                return i11;
            }
        }
        return -1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    public C15890j3(Context context, List<TopicReply> replyList, List<TopicReply> topReplys, OperationAuth operationAuth) {
        this.f56298l = new HashMap();
        this.f56300n = false;
        this.f56297k = replyList;
        this.f56288b = context;
        this.f56289c = LayoutInflater.from(context);
        this.f56296j = topReplys;
        this.f56290d = operationAuth;
        this.f56292f = C24207u.m98746M(context);
        if (this.f56297k == null) {
            this.f56297k = new ArrayList();
        }
        if (this.f56296j == null) {
            this.f56296j = new ArrayList();
        }
    }

    /* renamed from: A */
    public void m61350A(long replyId, boolean check) {
        this.f56298l.clear();
        this.f56298l.put(Long.valueOf(replyId), Boolean.valueOf(check));
    }

    /* renamed from: C */
    public void m61352C(String searchContent) {
        this.f56287a = searchContent;
    }

    /* renamed from: E */
    public final void m61354E(final TopicReply reply, final TopicReply parentReply, View viewParent, View viewCover, TextView tvReply, int position) throws Resources.NotFoundException {
        AttachmentViewLayout attachmentViewLayout = (AttachmentViewLayout) viewParent.findViewById(C8207R.id.attachmentLayout);
        if (reply.getAttachment() == null || reply.getAttachment().isEmpty()) {
            attachmentViewLayout.setVisibility(8);
            return;
        }
        List<Attachment> attachment = reply.getAttachment();
        attachmentViewLayout.setShowTailView(false);
        attachmentViewLayout.setAttachmentList(attachment);
        attachmentViewLayout.setVisibility(0);
    }

    /* renamed from: G */
    public final void m61356G(TextView tvReply, final TopicReply reply) throws Resources.NotFoundException {
        String replyToName;
        String string;
        String creater_name = reply.getCreater_name();
        if (C26117w.m106867s(creater_name)) {
            creater_name = "  ";
        }
        TopicReply replyTo = reply.getReplyTo();
        if (replyTo == null || (reply.getCreater_id() == replyTo.getReplyToUid() && reply.getCreaterPuid() == replyTo.getReplyToPuid())) {
            replyToName = "";
            string = "";
        } else {
            replyToName = replyTo.getReplyToName();
            if (C26117w.m106867s(replyToName)) {
                replyToName = "  ";
            }
            string = this.f56288b.getResources().getString(C8207R.string.topiclist_code_reply);
        }
        String str = creater_name + string + replyToName + ": " + reply.getContent() + "  ";
        String strM106920f = C26119y.m106920f(reply.getCreate_time());
        boolean z11 = System.currentTimeMillis() - reply.getCreate_time() <= 360000;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str + strM106920f);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), 0, creater_name.length(), 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#ff474747")), creater_name.length(), (creater_name + string).length(), 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), (creater_name + string).length(), (creater_name + string + replyToName + ": ").length(), 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#ff474747")), (creater_name + string + replyToName + ": ").length(), str.length(), 33);
        C23409j c23409j = new C23409j(this.f56288b);
        c23409j.m93936n(12.0f);
        if (z11) {
            c23409j.m93932j(Color.parseColor("#FFFF3333"));
        } else {
            c23409j.m93932j(Color.parseColor("#FF999999"));
        }
        c23409j.m93930h(strM106920f);
        c23409j.setBounds(0, 0, c23409j.getIntrinsicWidth(), c23409j.getIntrinsicHeight() + ((int) C6514d.m23592a(this.f56288b, 3.0f)));
        spannableStringBuilder.setSpan(new ImageSpan(this.f56288b, C33141a.m134557a(c23409j)), str.length(), (str + strM106920f).length(), 17);
        SpannableStringBuilder spannableStringBuilderM106863o = C26117w.m106863o(spannableStringBuilder, this.f56287a, Color.parseColor("#FFFF0000"));
        if (reply.getAtTo() != null && !reply.getAtTo().isEmpty()) {
            m61369i(spannableStringBuilderM106863o, reply.getAtTo());
        }
        tvReply.setText(SmileUtils.getSmiledText(this.f56288b, spannableStringBuilderM106863o));
        tvReply.setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* renamed from: H */
    public void m61357H(int margin, d viewHolder) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewHolder.f56328u.getLayoutParams();
        int iM23592a = (int) C6514d.m23592a(this.f56288b, margin);
        if (marginLayoutParams == null) {
            marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        }
        viewHolder.f56310c.setPadding(0, 0, iM23592a, 0);
        marginLayoutParams.leftMargin = -iM23592a;
        viewHolder.f56328u.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: I */
    public void m61358I(d viewHolder, TopicReply topicReply) {
        viewHolder.f56326s.setVisibility(topicReply.getTop() == 1 ? 0 : 8);
    }

    /* renamed from: J */
    public void m61359J(Topic topic) {
        this.f56293g = topic;
    }

    /* renamed from: K */
    public final void m61360K(d viewHolder, TopicReply reply) {
        viewHolder.f56311d.setVisibility(8);
    }

    /* renamed from: e */
    public boolean m61365e() {
        return this.f56300n;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x011b  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m61366f(final TopicReply reply, final TopicReply parentReply, View viewContent, final TopicImage topicImage, final View viewCover, int position) {
        boolean z11;
        boolean z12;
        View viewInflate = this.f56289c.inflate(C8207R.layout.pw_toolbar_5, (ViewGroup) null);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C8207R.id.llItems);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(this.f56288b.getResources().getColor(R.color.transparent)));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setOnDismissListener(new b(viewCover));
        Topic topic = this.f56293g;
        ReplyAuth replyAuth = (topic == null || topic.getUserAuth() == null) ? null : this.f56293g.getUserAuth().getReplyAuth();
        if (replyAuth == null) {
            replyAuth = new ReplyAuth();
        }
        ((Button) viewInflate.findViewById(C8207R.id.btn)).setText(this.f56288b.getString(C8207R.string.topiclist_code_Copy));
        if (!C26117w.m106852d(reply.getCreater_id() + "", AccountManager.m97946E().m97969F().getUid())) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(reply.getCreaterPuid());
            sb2.append("");
            z11 = C26117w.m106852d(sb2.toString(), AccountManager.m97946E().m97969F().getPuid()) || replyAuth.getUpdate() == 1;
        }
        if (!this.f56295i) {
            if (!C26117w.m106852d(reply.getCreater_id() + "", AccountManager.m97946E().m97969F().getUid())) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(reply.getCreaterPuid());
                sb3.append("");
                z12 = C26117w.m106852d(sb3.toString(), AccountManager.m97946E().m97969F().getPuid()) || replyAuth.getDelete() == 1;
            }
        }
        boolean zM106852d = C26117w.m106852d(reply.getCreaterPuid() + "", AccountManager.m97946E().m97969F().getPuid());
        if (z11) {
            View viewInflate2 = this.f56289c.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
            Button button = (Button) viewInflate2.findViewById(C8207R.id.btn1);
            viewInflate2.findViewById(C8207R.id.show_divler);
            linearLayout.addView(viewInflate2);
            button.setText(this.f56288b.getString(C8207R.string.topiclist_code_Edit));
        }
        if (replyAuth.getTopSet() == 1 && parentReply == null) {
            View viewInflate3 = this.f56289c.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
            linearLayout.addView(viewInflate3);
            viewInflate3.findViewById(C8207R.id.show_divler);
            Button button2 = (Button) viewInflate3.findViewById(C8207R.id.btn1);
            int top2 = reply.getTop();
            if (top2 == 0) {
                button2.setText(this.f56288b.getString(C8207R.string.topic_Top));
            } else if (top2 == 1) {
                button2.setText(this.f56288b.getString(C8207R.string.topic_Unpin));
            }
        }
        if (z12) {
            View viewInflate4 = this.f56289c.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
            Button button3 = (Button) viewInflate4.findViewById(C8207R.id.btn1);
            linearLayout.addView(viewInflate4);
            viewInflate4.findViewById(C8207R.id.show_divler);
            button3.setText(this.f56288b.getString(C8207R.string.topiclist_code_Delete));
        }
        if ((viewContent instanceof ImageView) || (viewContent instanceof AttachmentView)) {
            View viewInflate5 = this.f56289c.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
            Button button4 = (Button) viewInflate5.findViewById(C8207R.id.btn1);
            linearLayout.addView(viewInflate5);
            button4.setText(this.f56288b.getString(C8207R.string.forward_shard));
        }
        if (!zM106852d) {
            View viewInflate6 = this.f56289c.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
            ((Button) viewInflate6.findViewById(C8207R.id.btn1)).setText(this.f56288b.getString(C8207R.string.topic_Report));
            viewInflate6.findViewById(C8207R.id.show_divler);
            linearLayout.addView(viewInflate6);
        }
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = viewInflate.getMeasuredWidth();
        int measuredHeight = viewInflate.getMeasuredHeight();
        Rect rect = new Rect();
        if (viewContent != null) {
            viewContent.getGlobalVisibleRect(rect);
            int width = C6515e.m23597b(C6515e.m23600e(this.f56288b)).getWidth();
            int iM23592a = (int) C6514d.m23592a(this.f56288b, 15.0f);
            int i11 = rect.right;
            int i12 = rect.left;
            int i13 = i11 - i12;
            int i14 = (i11 + i12) / 2;
            int i15 = measuredWidth / 2;
            int i16 = i14 - i15;
            int i17 = (i16 <= iM23592a || i14 + i15 >= width - iM23592a) ? i16 < iM23592a ? iM23592a - i12 : ((width - iM23592a) - measuredWidth) - i12 : (i13 - measuredWidth) / 2;
            View viewFindViewById = viewInflate.findViewById(C8207R.id.vArrow);
            ((LinearLayout.LayoutParams) viewFindViewById.getLayoutParams()).leftMargin = ((i13 / 2) - i17) - (viewFindViewById.getMeasuredWidth() / 2);
            popupWindow.showAsDropDown(viewContent, i17, (-viewContent.getHeight()) - measuredHeight);
            C6778g.m24682d().m24684b(popupWindow);
            if (viewCover != null) {
                viewCover.setVisibility(0);
            }
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f56296j.size() + this.f56297k.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        if (position < this.f56296j.size()) {
            return this.f56296j.get(position);
        }
        List<TopicReply> list = this.f56297k;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return this.f56297k.get(position - this.f56296j.size());
    }

    @Override // android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) throws Resources.NotFoundException {
        View viewInflate;
        d dVar;
        Group group;
        String strM98815b0;
        if (convertView == null) {
            dVar = new d();
            viewInflate = this.f56289c.inflate(f56286q, (ViewGroup) null);
            dVar.f56308a = (CircleImageView) viewInflate.findViewById(C8207R.id.ivAvatar);
            dVar.f56309b = (TextView) viewInflate.findViewById(C8207R.id.tvAuthor);
            dVar.f56310c = (TextView) viewInflate.findViewById(C8207R.id.tvOrganization);
            dVar.f56311d = (StatisUserDataView) viewInflate.findViewById(C8207R.id.userFlower);
            dVar.f56312e = (Button) viewInflate.findViewById(C8207R.id.btnFriends);
            dVar.f56313f = (Button) viewInflate.findViewById(C8207R.id.btnPraise);
            dVar.f56314g = (Button) viewInflate.findViewById(C8207R.id.btnReply);
            dVar.f56315h = (TextView) viewInflate.findViewById(C8207R.id.tvFloor);
            dVar.f56316i = (TextView) viewInflate.findViewById(C8207R.id.tvReplyTime);
            dVar.f56317j = (RelativeLayout) viewInflate.findViewById(C8207R.id.rlReply);
            dVar.f56318k = (RelativeLayout) viewInflate.findViewById(C8207R.id.rlReplyContent);
            dVar.f56320m = (TextView) viewInflate.findViewById(C8207R.id.tvReplyContent);
            dVar.f56319l = (ReplyItemView) viewInflate.findViewById(C8207R.id.vReplyContent);
            dVar.f56321n = (ReplyItemImageLayout) viewInflate.findViewById(C8207R.id.llReplyImage);
            dVar.f56326s = (TextView) viewInflate.findViewById(C8207R.id.tvTopTag);
            dVar.f56327t = (RelativeLayout) viewInflate.findViewById(C8207R.id.rlBottom);
            dVar.f56328u = (RelativeLayout) viewInflate.findViewById(C8207R.id.rlTag);
            dVar.f56322o = (TextView) viewInflate.findViewById(C8207R.id.tvReplyEditTip);
            dVar.f56323p = viewInflate.findViewById(C8207R.id.viewCover);
            dVar.f56324q = (LinearLayout) viewInflate.findViewById(C8207R.id.llSubReplies);
            dVar.f56325r = (TextView) viewInflate.findViewById(C8207R.id.tvReplyMore);
            dVar.f56329v = (TextView) viewInflate.findViewById(C8207R.id.ivMark);
            dVar.f56330w = (ImageView) viewInflate.findViewById(C8207R.id.iv_screen);
            dVar.f56331x = (TextView) viewInflate.findViewById(C8207R.id.tv_screen);
            dVar.f56332y = (LinearLayout) viewInflate.findViewById(C8207R.id.ll_screen);
            dVar.f56306A = (CheckBox) viewInflate.findViewById(C8207R.id.cb_selector);
            dVar.f56307B = (RelativeLayout) viewInflate.findViewById(C8207R.id.topic_reply_item);
            dVar.f56333z = (AttachmentViewLayout) viewInflate.findViewById(C8207R.id.attachmentLayout);
            viewInflate.setTag(dVar);
        } else {
            viewInflate = convertView;
            dVar = (d) convertView.getTag();
        }
        TopicReply topicReply = (TopicReply) getItem(position);
        C26119y.m106942q(this.f56288b, topicReply.getPhoto(), dVar.f56308a, C25727R.drawable.icon_user_head_portrait);
        if (this.f56292f != null) {
            if (topicReply.getCreaterPuid() != 0) {
                strM98815b0 = this.f56292f.m98813Z(topicReply.getCreaterPuid() + "", topicReply.getCreater_name());
            } else {
                strM98815b0 = this.f56292f.m98815b0(topicReply.getCreater_id() + "", topicReply.getCreater_name());
            }
            m61377q(dVar, strM98815b0);
        } else {
            m61377q(dVar, topicReply.getCreater_name());
        }
        m61357H(0, dVar);
        if (C26117w.m106867s(topicReply.getCreaterFacility()) || C26117w.m106852d("超星集团", topicReply.getCreaterFacility()) || (group = this.f56294h) == null || group.getIsShowCompanyValue() != 1) {
            dVar.f56310c.setVisibility(8);
        } else {
            dVar.f56310c.setText(topicReply.getCreaterFacility());
            dVar.f56310c.setVisibility(0);
            m61357H(110, dVar);
        }
        ImageView imageView = dVar.f56330w;
        if (this.f56301o) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        m61351B(imageView, dVar.f56331x, this.f56298l.get(Long.valueOf(topicReply.getId())) == null ? false : this.f56298l.get(Long.valueOf(topicReply.getId())).booleanValue());
        m61360K(dVar, topicReply);
        m61372l(dVar, topicReply);
        dVar.f56315h.setText(topicReply.getFloor());
        m61385y(dVar, topicReply);
        m61380t(dVar, topicReply);
        m61384x(dVar, topicReply, position);
        m61381u(dVar, topicReply, position);
        if (C26117w.m106865q(topicReply.getUpdateText())) {
            dVar.f56322o.setVisibility(8);
            dVar.f56322o.setText("");
        } else {
            dVar.f56322o.setText(topicReply.getUpdateText());
            dVar.f56322o.setVisibility(0);
        }
        dVar.f56323p.setVisibility(8);
        m61353D(dVar, topicReply, position);
        m61358I(dVar, topicReply);
        m61370j(topicReply, dVar, position);
        Topic topic = this.f56293g;
        if (topic != null) {
            m61376p(dVar, topicReply, topic, position);
        }
        m61375o(dVar, viewInflate);
        if (m61365e()) {
            m61368h(dVar, topicReply, parent);
        }
        return viewInflate;
    }

    /* renamed from: h */
    public final void m61368h(d viewHolder, TopicReply topicReply, ViewGroup parent) {
        viewHolder.f56307B.setClickable(false);
        viewHolder.f56307B.setEnabled(false);
        viewHolder.f56307B.setDescendantFocusability(393216);
        parent.setDescendantFocusability(393216);
        viewHolder.f56306A.setOnCheckedChangeListener(null);
        viewHolder.f56306A.setVisibility(0);
        viewHolder.f56313f.setVisibility(8);
        viewHolder.f56306A.setChecked(this.f56299m.mo60429a(topicReply));
        viewHolder.f56306A.setOnCheckedChangeListener(new a(topicReply));
    }

    /* renamed from: k */
    public void m61371k(boolean pChoiceModel) {
        this.f56300n = pChoiceModel;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0049  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m61372l(d viewHolder, final TopicReply reply) {
        boolean z11;
        viewHolder.f56312e.setVisibility(8);
        C24207u c24207u = this.f56292f;
        if (c24207u == null) {
            return;
        }
        boolean z12 = true;
        if (!c24207u.m98821i0(reply.getCreater_id() + "")) {
            C24207u c24207u2 = this.f56292f;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(reply.getCreaterPuid());
            sb2.append("");
            z11 = c24207u2.m98822j0(sb2.toString());
        }
        if (!C26117w.m106852d(AccountManager.m97946E().m97969F().getUid(), reply.getCreater_id() + "")) {
            if (!C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), reply.getCreaterPuid() + "")) {
                z12 = false;
            }
        }
        if (z11 || z12) {
            return;
        }
        viewHolder.f56312e.setVisibility(0);
    }

    /* renamed from: m */
    public void m61373m(Group pGroup) {
        this.f56294h = pGroup;
    }

    /* renamed from: n */
    public void m61374n(boolean isSuperMan) {
        this.f56295i = isSuperMan;
    }

    /* renamed from: o */
    public final void m61375o(d viewHolder, View convertView) {
        if (this.f56288b == null) {
            return;
        }
        CharSequence text = viewHolder.f56309b.getText();
        CharSequence text2 = viewHolder.f56315h.getText();
        CharSequence text3 = viewHolder.f56320m.getText();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f56288b.getString(C8207R.string.message_tag_from));
        sb2.append(text);
        sb2.append(text2);
        sb2.append(text3);
        convertView.setContentDescription(sb2);
    }

    /* renamed from: p */
    public final void m61376p(d viewHolder, final TopicReply item, Topic topic, final int pos) {
        viewHolder.f56329v.setVisibility(8);
        viewHolder.f56329v.setText("");
        ScoreItem score = item.getScore();
        if (score != null) {
            if (score.getAvg_score() != 0.0d) {
                if (AccountManager.m97946E().m97969F().getUid().equals(item.getCreater_id() + "")) {
                    viewHolder.f56329v.setVisibility(0);
                }
                String strValueOf = String.valueOf(score.getAvg_score());
                if (strValueOf.endsWith(".0")) {
                    strValueOf = strValueOf.substring(0, strValueOf.indexOf(".0"));
                }
                viewHolder.f56329v.setText(score.getAvg_score() != 0.0d ? strValueOf : "");
                viewHolder.f56329v.setCompoundDrawablesWithIntrinsicBounds(this.f56288b.getResources().getDrawable(C8207R.drawable.icon_res_marked), (Drawable) null, (Drawable) null, (Drawable) null);
            } else {
                viewHolder.f56329v.setCompoundDrawablesWithIntrinsicBounds(this.f56288b.getResources().getDrawable(C8207R.drawable.icon_res_unmark), (Drawable) null, (Drawable) null, (Drawable) null);
            }
        }
        if (topic.getUserAuth() == null || topic.getGroup() == null || topic.getGroup().getIsShowPrice() != 1 || topic.getUserAuth().getOperationAuth().getScoreSet() != 1) {
            return;
        }
        viewHolder.f56329v.setVisibility(0);
    }

    /* renamed from: r */
    public void m61378r(c onCheckedChangeListener) {
        this.f56299m = onCheckedChangeListener;
    }

    /* renamed from: s */
    public void m61379s(OperationAuth operationAuth) {
        this.f56290d = operationAuth;
    }

    /* renamed from: v */
    public void m61382v(long replyMeId) {
        this.f56291e = replyMeId;
    }

    /* renamed from: x */
    public final void m61384x(final d viewHolder, final TopicReply reply, final int position) {
        viewHolder.f56319l.setTopicReply(reply);
        if ((reply.getAtTo() == null || reply.getAtTo().isEmpty()) && C26117w.m106865q(reply.getContent())) {
            viewHolder.f56320m.setVisibility(8);
            viewHolder.f56320m.setText("");
            viewHolder.f56320m.setOnClickListener(null);
            viewHolder.f56320m.setOnLongClickListener(null);
            return;
        }
        try {
            m61383w(viewHolder, reply);
            viewHolder.f56320m.setVisibility(0);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: y */
    public final void m61385y(d viewHolder, TopicReply reply) {
        viewHolder.f56316i.setText(C26119y.m106918e(reply.getCreate_time()));
        if (System.currentTimeMillis() - reply.getCreate_time() > 360000) {
            viewHolder.f56316i.setTextColor(Color.parseColor("#FF999999"));
        } else {
            viewHolder.f56316i.setTextColor(Color.parseColor("#FFFF3333"));
        }
    }

    /* renamed from: z */
    public void m61386z(boolean screenShowOrHide) {
        this.f56301o = screenShowOrHide;
    }

    /* renamed from: B */
    public final void m61351B(ImageView icScreen, TextView tvScreen, boolean state) {
        icScreen.setSelected(state);
        if (state) {
            tvScreen.setVisibility(0);
        } else {
            tvScreen.setVisibility(8);
        }
    }

    /* renamed from: D */
    public final void m61353D(d viewHolder, final TopicReply parentReply, final int position) throws Resources.NotFoundException {
        List<TopicReply> second_data = parentReply.getSecond_data();
        viewHolder.f56325r.setVisibility(8);
        viewHolder.f56324q.removeAllViews();
        if (second_data != null && !second_data.isEmpty()) {
            if (!parentReply.isExpend() && second_data.size() > 5) {
                second_data = second_data.subList(0, 5);
            }
            List<TopicReply> list = second_data;
            for (int i11 = 0; i11 < list.size(); i11++) {
                TopicReply topicReply = list.get(i11);
                View viewInflate = this.f56289c.inflate(C8207R.layout.item_sub_reply, (ViewGroup) null);
                if (topicReply.getId() == this.f56291e) {
                    viewInflate.setBackgroundResource(C8207R.drawable.sub_reply_bg);
                } else {
                    viewInflate.setBackgroundResource(0);
                }
                viewHolder.f56324q.addView(viewInflate);
                TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tvReply);
                ReplyItemImageLayout replyItemImageLayout = (ReplyItemImageLayout) viewInflate.findViewById(C8207R.id.rlImage);
                View viewFindViewById = viewInflate.findViewById(C8207R.id.viewCover);
                viewFindViewById.setVisibility(8);
                TextView textView2 = (TextView) viewInflate.findViewById(C8207R.id.tvReplyEditTip);
                m61356G(textView, topicReply);
                if (C26117w.m106865q(topicReply.getUpdateText())) {
                    textView2.setVisibility(8);
                } else {
                    textView2.setText(topicReply.getUpdateText());
                    textView2.setVisibility(0);
                }
                m61355F(topicReply, position, parentReply, replyItemImageLayout, viewInflate, textView, viewFindViewById);
                m61354E(topicReply, parentReply, viewInflate, viewFindViewById, textView, position);
            }
            if (!parentReply.isExpend() && parentReply.getSecond_data() != null && parentReply.getSecond_data().size() > 5) {
                viewHolder.f56325r.setVisibility(0);
            }
            viewHolder.f56324q.setVisibility(0);
            return;
        }
        viewHolder.f56324q.setVisibility(8);
    }

    /* renamed from: F */
    public final void m61355F(final TopicReply reply, final int position, final TopicReply parentReply, ReplyItemImageLayout replyItemImageLayout, final View viewParent, final TextView tvText, final View viewCover) {
        List<TopicImage> img_data = reply.getImg_data();
        if (img_data != null && !img_data.isEmpty()) {
            replyItemImageLayout.setVisibility(0);
            replyItemImageLayout.setData(img_data);
        } else {
            replyItemImageLayout.setVisibility(8);
        }
    }

    /* renamed from: c */
    public final SpannableStringBuilder m61363c(String content) {
        SparseIntArray sparseIntArrayM106688h = C26109o.m106688h(content);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(content);
        spannableStringBuilder.setSpan(null, 0, content.length(), 33);
        if (sparseIntArrayM106688h != null && sparseIntArrayM106688h.size() > 0) {
            for (int i11 = 0; i11 < sparseIntArrayM106688h.size(); i11++) {
                int iKeyAt = sparseIntArrayM106688h.keyAt(i11);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), iKeyAt, sparseIntArrayM106688h.get(iKeyAt), 33);
            }
        }
        return spannableStringBuilder;
    }

    /* renamed from: d */
    public final void m61364d(ImageView ivImage, int width, int height) {
        ViewGroup.LayoutParams layoutParams = ivImage.getLayoutParams();
        layoutParams.width = width;
        layoutParams.height = height;
        ivImage.setLayoutParams(layoutParams);
    }

    /* renamed from: g */
    public final void m61367g(List<TopicImage> imageUrlList, int offset) {
        for (TopicImage topicImage : imageUrlList) {
            PreviewConfig previewConfig = new PreviewConfig();
            previewConfig.setEdit(1);
            previewConfig.setShowOpt(1);
            topicImage.setConfig(previewConfig);
        }
        TopicImageViewerActivity.m60135G5(this.f56288b, new ArrayList(imageUrlList), offset, true);
    }

    /* renamed from: i */
    public final void m61369i(SpannableStringBuilder ss2, List<AtToInfo> atToList) {
        int iIndexOf;
        Iterator<AtToInfo> it = atToList.iterator();
        while (it.hasNext()) {
            for (String str : it.next().getDisplayNames()) {
                int i11 = 0;
                while (i11 < ss2.length() && (iIndexOf = ss2.toString().indexOf(str, i11)) >= 0) {
                    int length = iIndexOf + str.length();
                    ss2.insert(length, "\u200b");
                    i11 = length + 1;
                }
            }
        }
    }

    /* renamed from: j */
    public final void m61370j(final TopicReply reply, final d holder, int position) throws Resources.NotFoundException {
        if (reply.getAttachment() != null && !reply.getAttachment().isEmpty()) {
            List<Attachment> attachment = reply.getAttachment();
            holder.f56333z.setShowTailView(false);
            holder.f56333z.setAttachmentList(attachment);
            holder.f56333z.setVisibility(0);
            holder.f56333z.setOnItemClickListener(null);
            holder.f56333z.setOnItemLongClickListener(null);
            return;
        }
        holder.f56333z.setVisibility(8);
    }

    /* renamed from: q */
    public final void m61377q(d viewHolder, String content) {
        if (!C26117w.m106865q(content)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(content);
            C26117w.m106863o(spannableStringBuilder, this.f56287a, Color.parseColor(WheelView.f45509w));
            viewHolder.f56309b.setText(SmileUtils.getSmiledText(this.f56288b, spannableStringBuilder));
        }
    }

    /* renamed from: t */
    public final void m61380t(d viewHolder, final TopicReply reply) {
        if (reply.getIsPraise() == 0) {
            viewHolder.f56313f.setCompoundDrawablesWithIntrinsicBounds(this.f56288b.getResources().getDrawable(C8207R.drawable.ic_do_praise_null_new), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            viewHolder.f56313f.setCompoundDrawablesWithIntrinsicBounds(this.f56288b.getResources().getDrawable(C8207R.drawable.ic_group_do_praised_new), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        if (reply.getPraiseCount() <= 0) {
            viewHolder.f56313f.setText("");
        } else {
            viewHolder.f56313f.setText(C2979d.m4410a(reply.getPraiseCount()));
        }
    }

    /* renamed from: u */
    public final void m61381u(final d viewHolder, final TopicReply reply, final int position) {
        List<TopicImage> img_data = reply.getImg_data();
        if (img_data != null && !img_data.isEmpty()) {
            viewHolder.f56321n.setVisibility(0);
            viewHolder.f56321n.setData(img_data);
        } else {
            viewHolder.f56321n.setVisibility(8);
        }
    }

    /* renamed from: w */
    public final void m61383w(d viewHolder, TopicReply reply) {
        if (reply.getContent() == null) {
            reply.setContent("");
        }
        List<AtToInfo> atTo = reply.getAtTo();
        if (atTo != null && !atTo.isEmpty()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(reply.getContent());
            m61369i(spannableStringBuilder, atTo);
            SpannableStringBuilder spannableStringBuilderM106863o = C26117w.m106863o(spannableStringBuilder, this.f56287a, Color.parseColor(WheelView.f45509w));
            viewHolder.f56320m.setText(spannableStringBuilderM106863o);
            Spannable smiledText = SmileUtils.getSmiledText(this.f56288b, spannableStringBuilderM106863o);
            viewHolder.f56320m.setMovementMethod(LinkMovementMethod.getInstance());
            viewHolder.f56320m.setText(smiledText);
            return;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(reply.getContent());
        C26117w.m106863o(spannableStringBuilder2, this.f56287a, Color.parseColor(WheelView.f45509w));
        Spannable smiledText2 = SmileUtils.getSmiledText(this.f56288b, spannableStringBuilder2);
        viewHolder.f56320m.setMovementMethod(LinkMovementMethod.getInstance());
        viewHolder.f56320m.setText(smiledText2);
    }

    /* renamed from: L */
    public void m61361L(boolean viewProfile) {
    }
}
