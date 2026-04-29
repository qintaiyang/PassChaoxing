package com.chaoxing.mobile.note.p238ui;

import android.graphics.Color;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import bi.C2979d;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8280a;
import com.chaoxing.mobile.attachment.view.AttachmentViewLayout;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.common.InterfaceC10884f;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.group.Group4Newest;
import com.chaoxing.mobile.group.LastReply;
import com.chaoxing.mobile.group.Topic4Newest;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.bean.PrefixItem;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.p230ui.TopicReaderFragment;
import com.chaoxing.mobile.note.C17328d;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.note.widget.DynamicItemImageAndVideoLayout;
import com.chaoxing.mobile.resource.flower.StatisUserDataView;
import com.chaoxing.mobile.util.C22785o0;
import com.chaoxing.mobile.util.C22796u;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import ml.C37777n;
import p1099xu.AbstractC41484a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.v1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18570v1 extends AbstractC41484a<Parcelable, BaseViewHolder> {

    /* renamed from: c */
    public C17328d f67288c;

    /* renamed from: g */
    public C24207u f67292g;

    /* renamed from: d */
    public boolean f67289d = false;

    /* renamed from: e */
    public String f67290e = "";

    /* renamed from: f */
    public String f67291f = "";

    /* renamed from: h */
    public boolean f67293h = false;

    /* renamed from: i */
    public boolean f67294i = false;

    /* renamed from: j */
    public ArrayList<DynamicDataInfo> f67295j = new ArrayList<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.v1$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f67296a;

        public a(final DynamicDataInfo val$mNoteInfo) {
            this.f67296a = val$mNoteInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C18570v1.this.f67288c != null) {
                C18570v1.this.f67288c.mo67094m(this.f67296a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.v1$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f67298a;

        public b(final DynamicDataInfo val$mNoteInfo) {
            this.f67298a = val$mNoteInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C18570v1.this.f67288c != null) {
                C18570v1.this.f67288c.mo67107z(this.f67298a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.v1$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f67300a;

        public c(final DynamicDataInfo val$mNoteInfo) {
            this.f67300a = val$mNoteInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C18570v1.this.f67288c != null) {
                C18570v1.this.f67288c.mo67088g(this.f67300a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.v1$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f67302a;

        public d(final DynamicDataInfo val$mNoteInfo) {
            this.f67302a = val$mNoteInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C18570v1.this.f67288c != null) {
                C18570v1.this.f67288c.mo67105x(this.f67302a, v11);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.v1$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ LastReply f67304a;

        public e(final LastReply val$lastReply) {
            this.f67304a = val$lastReply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            String str;
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f67304a.getPuid() > 0) {
                str = this.f67304a.getPuid() + "";
            } else {
                str = null;
            }
            v11.getContext().startActivity(C24702w.m101055b(v11.getContext(), str, this.f67304a.getUid() + ""));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.v1$f */
    public class f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PrefixItem.PrefixFolder f67306a;

        public f(final PrefixItem.PrefixFolder val$finalPrefixFolder) {
            this.f67306a = val$finalPrefixFolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C18570v1.this.m73001l(this.f67306a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.v1$g */
    public class g implements DynamicItemImageAndVideoLayout.InterfaceC18775c {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f67308a;

        /* renamed from: b */
        public final /* synthetic */ BaseViewHolder f67309b;

        public g(final DynamicDataInfo val$dynamicDataInfo, final BaseViewHolder val$baseViewHolder) {
            this.f67308a = val$dynamicDataInfo;
            this.f67309b = val$baseViewHolder;
        }

        @Override // com.chaoxing.mobile.note.widget.DynamicItemImageAndVideoLayout.InterfaceC18775c
        /* renamed from: a */
        public boolean mo52798a(Attachment attachment, View view) {
            if (C18570v1.this.f67288c == null) {
                return true;
            }
            C18570v1.this.f67288c.mo67099r(this.f67308a, this.f67309b.m18688t(C8207R.id.container));
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.v1$h */
    public class h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic4Newest f67311a;

        public h(final Topic4Newest val$topic) {
            this.f67311a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            v11.getContext().startActivity(C24702w.m101055b(v11.getContext(), this.f67311a.getCreate_puid(), this.f67311a.getCreaterId() + ""));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.v1$i */
    public class i implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f67313a;

        public i(final DynamicDataInfo val$dynamicDataInfo) {
            this.f67313a = val$dynamicDataInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C18570v1.this.f67288c != null) {
                C18570v1.this.f67288c.mo67087f(this.f67313a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.v1$j */
    public class j implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic4Newest f67315a;

        public j(final Topic4Newest val$topic) {
            this.f67315a = val$topic;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Bundle bundle = new Bundle();
            bundle.putString("topicId", this.f67315a.getId() + "");
            bundle.putString("uuid", this.f67315a.getUuid() + "");
            bundle.putInt(C37777n.f139418q, this.f67315a.getReadPersonCount());
            bundle.putString("s_readCount", this.f67315a.getS_readcount());
            bundle.putString("bbsid", this.f67315a.getBbsid());
            C8107h.m31046a(C18570v1.this.f150820a, TopicReaderFragment.class, bundle);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.v1$k */
    public class k implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f67317a;

        public k(final DynamicDataInfo val$dynamicDataInfo) {
            this.f67317a = val$dynamicDataInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C18570v1.this.f67288c != null) {
                C18570v1.this.f67288c.mo67087f(this.f67317a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.v1$l */
    public class l implements View.OnClickListener {
        public l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.v1$m */
    public class m implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f67320a;

        public m(final DynamicDataInfo val$mNoteInfo) {
            this.f67320a = val$mNoteInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C26117w.m106852d(this.f67320a.getNote().getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                if (C18570v1.this.f67288c != null) {
                    C18570v1.this.f67288c.mo67104w(this.f67320a);
                }
            } else if (C18570v1.this.f67288c != null) {
                C18570v1.this.f67288c.mo67087f(this.f67320a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.v1$n */
    public class n implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f67322a;

        public n(final DynamicDataInfo val$mNoteInfo) {
            this.f67322a = val$mNoteInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C18570v1.this.f67288c != null) {
                C18570v1.this.f67288c.mo67080A(this.f67322a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: i */
    private int m72993i(List<Attachment> attachments) {
        Object obj = this.f150820a;
        String strMo31697D5 = null;
        InterfaceC10884f interfaceC10884f = obj instanceof InterfaceC10884f ? (InterfaceC10884f) obj : null;
        if (interfaceC10884f != null) {
            strMo31697D5 = interfaceC10884f.mo31697D5();
            if (strMo31697D5.contains(",")) {
                strMo31697D5 = strMo31697D5.split(",")[0];
            }
        }
        int i11 = -1;
        if (attachments != null && !attachments.isEmpty()) {
            for (int i12 = 0; i12 < attachments.size(); i12++) {
                Attachment attachment = attachments.get(i12);
                if (attachment != null && attachment.getAttachmentType() > 0) {
                    if (!C26117w.m106867s(strMo31697D5)) {
                        String strM31747b = C8280a.m31747b(attachment);
                        if (C26117w.m106867s(strM31747b) || !strM31747b.contains(strMo31697D5)) {
                            i11 = 0;
                        }
                    }
                    return i12;
                }
            }
        }
        return i11;
    }

    /* renamed from: j */
    private void m72994j(BaseViewHolder baseViewHolder) {
        baseViewHolder.m18655C(C8207R.id.ivAttention, false);
        baseViewHolder.m18679a0(C8207R.id.ivDown, true);
        baseViewHolder.m18655C(C8207R.id.tvPrivateNote, false);
        baseViewHolder.m18679a0(C8207R.id.rlReply, true);
        baseViewHolder.m18679a0(C8207R.id.rlPraise, true);
        baseViewHolder.m18655C(C8207R.id.iv_icon, false);
        baseViewHolder.m18655C(C8207R.id.tv_notebook, false);
        baseViewHolder.m18655C(C8207R.id.tv_unit, false);
        baseViewHolder.m18655C(C8207R.id.tvAddFriend, false);
        baseViewHolder.m18655C(C8207R.id.tvRecommend, false);
        baseViewHolder.m18679a0(C8207R.id.ll_buttom_rlayout, true);
        baseViewHolder.m18679a0(C8207R.id.ll_unit, true);
        baseViewHolder.m18679a0(C8207R.id.rl_icon, true);
        baseViewHolder.m18679a0(C8207R.id.view_forward_info, true);
        baseViewHolder.m18679a0(C8207R.id.tv_time, true);
        baseViewHolder.m18679a0(C8207R.id.rlContent, true);
        baseViewHolder.m18655C(C8207R.id.tvReadCount, false);
        if (this.f67293h) {
            baseViewHolder.m18655C(C8207R.id.rlCheckContainer, true);
        } else {
            baseViewHolder.m18655C(C8207R.id.rlCheckContainer, false);
        }
    }

    /* renamed from: k */
    private void m72995k(String imageUrl, ImageView ivAvatar) {
        C26119y.m106942q(this.f150820a, imageUrl, ivAvatar, C25727R.drawable.icon_user_head_portrait);
    }

    /* renamed from: q */
    private void m72997q(LastReply lastReply, BaseViewHolder baseViewHolder) {
        if (lastReply == null) {
            baseViewHolder.m18655C(C8207R.id.llComment, false);
            baseViewHolder.m18655C(C8207R.id.bottomLine, false);
            return;
        }
        baseViewHolder.m18679a0(C8207R.id.llComment, true);
        baseViewHolder.m18679a0(C8207R.id.bottomLine, true);
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tvCommentName);
        TextView textView2 = (TextView) baseViewHolder.m18688t(C8207R.id.tvCommentTime);
        TextView textView3 = (TextView) baseViewHolder.m18688t(C8207R.id.tvComment);
        textView.setText(lastReply.getName() + ": ");
        textView.setOnClickListener(new e(lastReply));
        if (C26117w.m106867s(lastReply.getContent())) {
            textView3.setText("[图片]");
        } else {
            textView3.setText(SmileUtils.getSmiledText(this.f150820a, (CharSequence) lastReply.getContent(), true));
        }
        textView2.setText(C22785o0.m91436c(lastReply.getTime(), this.f150820a));
    }

    /* renamed from: s */
    private void m72998s(BaseViewHolder baseViewHolder, DynamicDataInfo mNoteInfo) {
        baseViewHolder.m18688t(C8207R.id.rlCheckContainer).setOnClickListener(new l());
        baseViewHolder.m18688t(C8207R.id.ll_Note_Topic).setOnClickListener(new m(mNoteInfo));
        baseViewHolder.m18688t(C8207R.id.rlPraise).setOnClickListener(new n(mNoteInfo));
        baseViewHolder.m18688t(C8207R.id.rlReply).setOnClickListener(new a(mNoteInfo));
        baseViewHolder.m18688t(C8207R.id.rlShare).setOnClickListener(new b(mNoteInfo));
        baseViewHolder.m18688t(C8207R.id.llComment).setOnClickListener(new c(mNoteInfo));
        baseViewHolder.m18688t(C8207R.id.ivDown).setOnClickListener(new d(mNoteInfo));
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x03db  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m72999t(DynamicDataInfo dynamicDataInfo, BaseViewHolder baseViewHolder) {
        boolean z11;
        PrefixItem.PrefixFolder prefixFolder;
        String str;
        TextView textView;
        int i11;
        StatisUserDataView statisUserDataView;
        int iM72993i;
        int i12;
        int i13;
        Topic4Newest topic = dynamicDataInfo.getTopic();
        Group4Newest circle = dynamicDataInfo.getCircle();
        int recommend = dynamicDataInfo.getRecommend();
        m72994j(baseViewHolder);
        baseViewHolder.m18655C(C8207R.id.ivAvatar, false);
        baseViewHolder.m18679a0(C8207R.id.ga_avatar, true);
        baseViewHolder.m18679a0(C8207R.id.tv_creator2, true);
        baseViewHolder.m18655C(C8207R.id.tv_creator, false);
        ((CheckBox) baseViewHolder.m18688t(C8207R.id.cb_selected)).setButtonDrawable(C25727R.drawable.group_member_mr_checked);
        CircleImageView circleImageView = (CircleImageView) baseViewHolder.m18688t(C8207R.id.ga_avatar);
        TextView textView2 = (TextView) baseViewHolder.m18688t(C8207R.id.tv_creator2);
        TextView textView3 = (TextView) baseViewHolder.m18688t(C8207R.id.tv_note_title);
        TextView textView4 = (TextView) baseViewHolder.m18688t(C8207R.id.tv_note_content);
        TextView textView5 = (TextView) baseViewHolder.m18688t(C8207R.id.tv_time);
        StatisUserDataView statisUserDataView2 = (StatisUserDataView) baseViewHolder.m18688t(C8207R.id.userFlower);
        DynamicItemImageAndVideoLayout dynamicItemImageAndVideoLayout = (DynamicItemImageAndVideoLayout) baseViewHolder.m18688t(C8207R.id.vg_images);
        TextView textView6 = (TextView) baseViewHolder.m18688t(C8207R.id.tvReadCount);
        TextView textView7 = (TextView) baseViewHolder.m18688t(C8207R.id.tv_Folder);
        TextView textView8 = (TextView) baseViewHolder.m18688t(C8207R.id.tv_notebook);
        TextView textView9 = (TextView) baseViewHolder.m18688t(C8207R.id.tvPraise);
        TextView textView10 = (TextView) baseViewHolder.m18688t(C8207R.id.tvReply);
        ImageView imageView = (ImageView) baseViewHolder.m18688t(C8207R.id.ivPraise);
        View viewM18688t = baseViewHolder.m18688t(C8207R.id.view);
        viewM18688t.setVisibility(0);
        View viewM18688t2 = baseViewHolder.m18688t(C8207R.id.llRight);
        viewM18688t2.setVisibility(8);
        baseViewHolder.m18688t(C8207R.id.ll_Note_Topic).setVisibility(8);
        baseViewHolder.m18688t(C8207R.id.iv_icon_private).setVisibility(8);
        baseViewHolder.m18688t(C8207R.id.tvAddFriend).setVisibility(8);
        View viewM18688t3 = baseViewHolder.m18688t(C8207R.id.ivDown);
        baseViewHolder.m18688t(C8207R.id.iv_icon).setVisibility(8);
        TextView textView11 = (TextView) baseViewHolder.m18688t(C8207R.id.tvRecommend);
        textView11.setVisibility(8);
        textView11.setText(C8207R.string.btn_Recommend_text);
        ((TextView) baseViewHolder.m18688t(C8207R.id.tv_unit)).setVisibility(8);
        View viewM18688t4 = baseViewHolder.m18688t(C8207R.id.rlContent);
        AttachmentViewLayout attachmentViewLayout = (AttachmentViewLayout) baseViewHolder.m18688t(C8207R.id.view_forward_info);
        textView8.setVisibility(8);
        baseViewHolder.m18655C(C8207R.id.ivAttention, false);
        viewM18688t3.setVisibility(8);
        if (C26117w.m106852d(this.f67291f, "10")) {
            viewM18688t3.setVisibility(0);
        }
        if (recommend == 1 && !C26117w.m106852d(this.f67291f, "10")) {
            if (this.f67292g.m98822j0(topic.getCreate_puid())) {
                i12 = 8;
                textView11.setVisibility(8);
                i13 = 0;
            } else {
                i12 = 8;
                i13 = 0;
                textView11.setVisibility(0);
            }
            viewM18688t2.setVisibility(i12);
            viewM18688t.setVisibility(i13);
        }
        String strM72996m = m72996m(topic.getContent());
        String strM72996m2 = m72996m(topic.getTitle());
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewM18688t4.getLayoutParams();
        if (C26117w.m106865q(strM72996m2)) {
            textView3.setVisibility(8);
            z11 = false;
            layoutParams.topMargin = 0;
        } else {
            textView3.setVisibility(0);
            layoutParams.topMargin = (int) C6514d.m23592a(this.f150820a, 10.0f);
            C22796u.m91480g(textView3, strM72996m2);
            z11 = true;
        }
        List<PrefixItem> prefix = topic.getPrefix();
        if (prefix == null || prefix.isEmpty() || prefix.get(0) == null || prefix.get(0).getPrefixType() != 1) {
            prefixFolder = null;
            str = null;
        } else {
            prefixFolder = prefix.get(0).getPrefixFolder();
            str = prefixFolder.folderName;
        }
        if ((prefix == null || prefix.isEmpty()) && C26117w.m106867s(strM72996m)) {
            viewM18688t4.setVisibility(8);
        } else {
            viewM18688t4.setVisibility(0);
            if (C26117w.m106867s(str)) {
                textView7.setVisibility(8);
            } else {
                textView7.setVisibility(0);
                textView7.setText(str);
                textView7.setOnClickListener(new f(prefixFolder));
            }
            if (TextUtils.isEmpty(strM72996m)) {
                textView4.setVisibility(8);
                try {
                    if (!C26117w.m106867s(str) && str != null) {
                        textView4.setVisibility(0);
                        SpannableString spannableString = new SpannableString(str);
                        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#ffffffff")), 0, str.length(), 33);
                        textView4.setText(spannableString);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            } else {
                textView4.setVisibility(0);
                try {
                    if (C26117w.m106867s(str) || str == null) {
                        C22796u.m91480g(textView4, strM72996m);
                    } else {
                        SpannableString spannableString2 = new SpannableString(str + strM72996m);
                        spannableString2.setSpan(new ForegroundColorSpan(Color.parseColor("#ffffffff")), 0, str.length(), 33);
                        C22796u.m91480g(textView4, spannableString2);
                    }
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            }
            z11 = true;
        }
        List<TopicImage> content_imgs = topic.getContent_imgs();
        List<Attachment> attachment = topic.getAttachment();
        if (attachment != null) {
            ArrayList arrayList = new ArrayList(attachment);
            z11 = z11 || !arrayList.isEmpty();
            attachment = arrayList;
        }
        dynamicItemImageAndVideoLayout.m74132m(content_imgs, topic.getContent_imgs_size(), attachment, z11);
        if (this.f67294i || ((content_imgs == null || content_imgs.isEmpty()) && (attachment == null || attachment.isEmpty()))) {
            textView3.setMaxLines(3);
            textView4.setMaxLines(5);
            textView7.setMaxLines(5);
        } else {
            textView3.setMaxLines(2);
            textView4.setMaxLines(3);
            textView7.setMaxLines(3);
        }
        dynamicItemImageAndVideoLayout.setOnOperateItemCallbacks(new g(dynamicDataInfo, baseViewHolder));
        if (attachment == null || attachment.isEmpty() || (iM72993i = m72993i(attachment)) < 0) {
            attachmentViewLayout.setVisibility(8);
        } else {
            boolean z12 = !C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), topic.getCreate_puid());
            attachmentViewLayout.setCurrentId(String.valueOf(topic.getId()));
            attachmentViewLayout.setVisibility(0);
            if (C26117w.m106852d(topic.getCreate_puid(), AccountManager.m97946E().m97969F().getPuid())) {
                C17351f.m67364B(attachment.get(iM72993i));
            }
            attachmentViewLayout.m31948n(attachment, iM72993i);
            C17351f.m67375k(attachmentViewLayout, z12);
        }
        if (circle != null) {
            textView = textView8;
            textView.setText(circle.getName());
        } else {
            textView = textView8;
        }
        textView.setVisibility(0);
        textView2.setText(topic.getCreaterName());
        textView2.setOnClickListener(new h(topic));
        textView5.setText(C22785o0.m91435b(topic.getUpdate_time()));
        circleImageView.setOnClickListener(new i(dynamicDataInfo));
        if (!C26117w.m106852d(topic.getCreaterId() + "", AccountManager.m97946E().m97969F().getUid())) {
            if (!C26117w.m106852d(topic.getCreate_puid() + "", AccountManager.m97946E().m97969F().getPuid())) {
                textView6.setVisibility(8);
                textView6.setOnClickListener(null);
            } else if (topic.isShowReadCount()) {
                textView6.setVisibility(0);
                textView6.setText(this.f150820a.getResources().getString(C8207R.string.topiclist_code_Read) + topic.getS_readCount2());
                if (topic.getCanClickReadCount() == 1) {
                    textView6.setOnClickListener(new j(topic));
                } else {
                    textView6.setOnClickListener(null);
                }
            } else {
                i11 = 8;
                textView6.setVisibility(8);
                statisUserDataView = statisUserDataView2;
            }
            statisUserDataView = statisUserDataView2;
            i11 = 8;
        }
        statisUserDataView.setVisibility(i11);
        if (circle != null) {
            m72995k(circle.getLogo(), circleImageView);
        }
        m72997q(topic.getLastReply(), baseViewHolder);
        if (topic.getIsPraise() == 0) {
            imageView.setImageResource(C8207R.drawable.dynamic_prise);
        } else {
            imageView.setImageResource(C8207R.drawable.dynamic_prised);
        }
        if (topic.getPraise_count() <= 0) {
            textView9.setText(C8207R.string.topic_like);
        } else {
            textView9.setText(C2979d.m4411b(topic.getPraise_count()));
        }
        if (topic.getReply_count() <= 0) {
            textView10.setText(C8207R.string.topic_review);
        } else {
            textView10.setText(C2979d.m4411b(topic.getReply_count()));
        }
        textView.setCompoundDrawables(null, null, null, null);
        textView.setText(topic.getCircleName());
        if (this.f67289d) {
            textView.setVisibility(8);
        } else {
            textView.setOnClickListener(new k(dynamicDataInfo));
        }
        if (C26117w.m106852d(this.f67291f, "12")) {
            baseViewHolder.m18655C(C8207R.id.ll_unit, false);
            textView11.setVisibility(8);
        }
        m72998s(baseViewHolder, dynamicDataInfo);
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: b */
    public int mo54678b() {
        return C8207R.layout.item_share_dynamic_new;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: e */
    public int mo54679e() {
        return ShareDynamicListAdapterNew.f65319V0;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void mo54677a(BaseViewHolder baseViewHolder, Parcelable parcelable, int i11) {
        if (parcelable instanceof DynamicDataInfo) {
            DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) parcelable;
            this.f67292g = C24207u.m98746M(this.f150820a);
            if (dynamicDataInfo.getTopic() != null) {
                m72999t(dynamicDataInfo, baseViewHolder);
            }
        }
    }

    /* renamed from: l */
    public final void m73001l(PrefixItem.PrefixFolder prefixFolder) {
        C14125v.m54301p(this.f150820a, prefixFolder.circleId, (int) prefixFolder.folderId, prefixFolder.folderName, null);
    }

    /* renamed from: n */
    public void m73002n(boolean choiceModel) {
        this.f67293h = choiceModel;
    }

    /* renamed from: o */
    public void m73003o(C17328d contentItemListener) {
        this.f67288c = contentItemListener;
    }

    /* renamed from: p */
    public void m73004p(boolean fromNoteBook) {
        this.f67289d = fromNoteBook;
    }

    /* renamed from: r */
    public void m73005r(ArrayList<DynamicDataInfo> listSelected) {
        this.f67295j = listSelected;
    }

    /* renamed from: u */
    public void m73006u(boolean searchMode) {
        this.f67294i = searchMode;
    }

    /* renamed from: v */
    public void m73007v(String tag) {
        this.f67290e = tag;
    }

    /* renamed from: w */
    public void m73008w(String title_type) {
        this.f67291f = title_type;
    }

    /* renamed from: m */
    public static String m72996m(String str) {
        if (C26117w.m106867s(str)) {
            return "";
        }
        String strTrim = Pattern.compile("(\r?\n(\\s*\r?\n)+)").matcher(str).replaceAll("\n").trim();
        if (C26117w.m106867s(strTrim)) {
            return "";
        }
        return strTrim;
    }
}
