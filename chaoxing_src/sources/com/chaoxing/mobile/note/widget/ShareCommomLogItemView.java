package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.view.AttachmentViewLayout;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.LastReply;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.note.C17327c;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.p238ui.NoteReaderFragment;
import com.chaoxing.mobile.resource.flower.StatisUserDataView;
import com.chaoxing.mobile.util.C22785o0;
import com.chaoxing.mobile.util.C22796u;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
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

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ShareCommomLogItemView extends LinearLayout {

    /* renamed from: A */
    public C24207u f68908A;

    /* renamed from: B */
    public ImageView f68909B;

    /* renamed from: C */
    public Handler f68910C;

    /* renamed from: C0 */
    public C17337i f68911C0;

    /* renamed from: D */
    public String f68912D;

    /* renamed from: E */
    public String f68913E;

    /* renamed from: F */
    public View f68914F;

    /* renamed from: G */
    public TextView f68915G;

    /* renamed from: H */
    public TextView f68916H;

    /* renamed from: I */
    public Context f68917I;

    /* renamed from: J */
    public View f68918J;

    /* renamed from: K */
    public LinearLayout f68919K;

    /* renamed from: L */
    public LinearLayout f68920L;

    /* renamed from: M */
    public String f68921M;

    /* renamed from: N */
    public String f68922N;

    /* renamed from: O */
    public TextView f68923O;

    /* renamed from: P */
    public RelativeLayout f68924P;

    /* renamed from: P0 */
    public View f68925P0;

    /* renamed from: Q */
    public TextView f68926Q;

    /* renamed from: R */
    public View f68927R;

    /* renamed from: S */
    public View f68928S;

    /* renamed from: T */
    public View f68929T;

    /* renamed from: U */
    public View f68930U;

    /* renamed from: V */
    public TextView f68931V;

    /* renamed from: V0 */
    public TextView f68932V0;

    /* renamed from: W */
    public TextView f68933W;

    /* renamed from: W0 */
    public View f68934W0;

    /* renamed from: X0 */
    public View f68935X0;

    /* renamed from: Y0 */
    public View f68936Y0;

    /* renamed from: a */
    public TextView f68937a;

    /* renamed from: a0 */
    public boolean f68938a0;

    /* renamed from: b */
    public TextView f68939b;

    /* renamed from: b0 */
    public boolean f68940b0;

    /* renamed from: c */
    public TextView f68941c;

    /* renamed from: c0 */
    public View f68942c0;

    /* renamed from: d */
    public TextView f68943d;

    /* renamed from: e */
    public ImageView f68944e;

    /* renamed from: f */
    public TextView f68945f;

    /* renamed from: g */
    public ViewGroup f68946g;

    /* renamed from: h */
    public TextView f68947h;

    /* renamed from: i */
    public ViewGroup f68948i;

    /* renamed from: j */
    public ViewGroup f68949j;

    /* renamed from: k */
    public TextView f68950k;

    /* renamed from: l */
    public DynamicItemImageAndVideoLayout f68951l;

    /* renamed from: m */
    public CircleImageView f68952m;

    /* renamed from: n */
    public CircleImageView f68953n;

    /* renamed from: o */
    public ImageView f68954o;

    /* renamed from: p */
    public TextView f68955p;

    /* renamed from: q */
    public TextView f68956q;

    /* renamed from: r */
    public StatisUserDataView f68957r;

    /* renamed from: s */
    public NoteInfo f68958s;

    /* renamed from: t */
    public C17327c f68959t;

    /* renamed from: u */
    public AttachmentViewLayout f68960u;

    /* renamed from: v */
    public View f68961v;

    /* renamed from: w */
    public TextView f68962w;

    /* renamed from: x */
    public TextView f68963x;

    /* renamed from: y */
    public TextView f68964y;

    /* renamed from: z */
    public TextView f68965z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareCommomLogItemView$a */
    public class ViewOnClickListenerC18883a implements View.OnClickListener {
        public ViewOnClickListenerC18883a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ShareCommomLogItemView.this.f68959t != null) {
                ShareCommomLogItemView.this.f68959t.mo67078w(ShareCommomLogItemView.this.f68958s);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareCommomLogItemView$b */
    public class ViewOnClickListenerC18884b implements View.OnClickListener {
        public ViewOnClickListenerC18884b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ShareCommomLogItemView.this.f68959t != null) {
                ShareCommomLogItemView.this.f68959t.mo67066k(ShareCommomLogItemView.this.f68958s);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareCommomLogItemView$c */
    public class ViewOnClickListenerC18885c implements View.OnClickListener {
        public ViewOnClickListenerC18885c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (ShareCommomLogItemView.this.f68959t != null) {
                ShareCommomLogItemView.this.f68959t.mo67077v(ShareCommomLogItemView.this.f68958s);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareCommomLogItemView$d */
    public class ViewOnClickListenerC18886d implements View.OnClickListener {
        public ViewOnClickListenerC18886d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ShareCommomLogItemView.this.f68959t != null) {
                ShareCommomLogItemView.this.f68959t.mo67061f(ShareCommomLogItemView.this.f68958s);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareCommomLogItemView$e */
    public class ViewOnClickListenerC18887e implements View.OnClickListener {
        public ViewOnClickListenerC18887e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ShareCommomLogItemView.this.f68959t != null) {
                ShareCommomLogItemView.this.f68959t.mo67076u(ShareCommomLogItemView.this.f68958s, v11);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareCommomLogItemView$f */
    public class ViewOnClickListenerC18888f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f68971a;

        public ViewOnClickListenerC18888f(final NoteInfo val$noteInfo) {
            this.f68971a = val$noteInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ShareCommomLogItemView.this.getContext().startActivity(C24702w.m101054a(ShareCommomLogItemView.this.getContext(), this.f68971a.getCreaterPuid()));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareCommomLogItemView$g */
    public class ViewOnClickListenerC18889g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f68973a;

        public ViewOnClickListenerC18889g(final NoteInfo val$noteInfo) {
            this.f68973a = val$noteInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ShareCommomLogItemView.this.getContext().startActivity(C24702w.m101054a(ShareCommomLogItemView.this.getContext(), this.f68973a.getCreaterPuid()));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareCommomLogItemView$h */
    public class ViewOnClickListenerC18890h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f68975a;

        public ViewOnClickListenerC18890h(final NoteInfo val$noteInfo) {
            this.f68975a = val$noteInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f68975a.getCanClickReadCount() != 1) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("noteId", this.f68975a.getCid());
            bundle.putInt(C37777n.f139418q, this.f68975a.getReadPersonCount());
            bundle.putString("s_readcount", this.f68975a.getS_readcount());
            C8107h.m31046a(ShareCommomLogItemView.this.f68917I, NoteReaderFragment.class, bundle);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public ShareCommomLogItemView(Context context) {
        super(context);
        this.f68910C = new Handler();
        this.f68940b0 = false;
        m74469g(context);
    }

    /* renamed from: e */
    public final int m74467e(List<Attachment> list_attachment) {
        if (list_attachment != null && !list_attachment.isEmpty()) {
            for (int i11 = 0; i11 < list_attachment.size(); i11++) {
                Attachment attachment = list_attachment.get(i11);
                if (attachment.getAttachmentType() != 29 && attachment.getAttachmentType() != 51) {
                    return i11;
                }
            }
            if (list_attachment.size() > 1) {
                return 1;
            }
        }
        return -1;
    }

    /* renamed from: i */
    public static String m74465i(String str) {
        String strTrim = (str != null ? Pattern.compile("(\r?\n(\\s*\r?\n)+)").matcher(str).replaceAll("\n") : "").trim();
        return C26117w.m106867s(strTrim) ? "" : strTrim;
    }

    private void setLastReplyView(LastReply lastReply) {
        if (lastReply == null) {
            this.f68961v.setVisibility(8);
            this.f68936Y0.setVisibility(8);
            return;
        }
        this.f68961v.setVisibility(0);
        this.f68936Y0.setVisibility(0);
        this.f68962w.setText(lastReply.getName() + ": ");
        if (C26117w.m106867s(lastReply.getContent())) {
            this.f68963x.setText("[图片]");
        } else {
            this.f68963x.setText(SmileUtils.getSmiledText(getContext(), (CharSequence) lastReply.getContent(), true));
        }
        this.f68964y.setText(C22785o0.m91436c(lastReply.getTime(), getContext()));
    }

    /* renamed from: d */
    public void m74466d() {
        this.f68918J.setBackgroundResource(C16970h.m65785g(this.f68917I, C8207R.color.background));
        this.f68943d.setTextColor(C16970h.m65782d(this.f68917I, C8207R.color.ShareDynamicTitleItemColor));
        this.f68956q.setTextColor(C16970h.m65782d(this.f68917I, C8207R.color.ShareDynamicContentItemColor));
        this.f68941c.setTextColor(C16970h.m65782d(this.f68917I, C8207R.color.ShareDynamicTimeItemColor));
        this.f68963x.setTextColor(C16970h.m65782d(this.f68917I, C8207R.color.CommentTextColor2));
        this.f68952m.setBackgroundResource(C16970h.m65785g(this.f68917I, C8207R.color.background));
    }

    /* renamed from: f */
    public final ArrayList<Attachment> m74468f(List<Attachment> list_attachment) {
        if (list_attachment == null || list_attachment.isEmpty()) {
            return null;
        }
        ArrayList<Attachment> arrayList = new ArrayList<>();
        for (int i11 = 0; i11 < list_attachment.size(); i11++) {
            Attachment attachment = list_attachment.get(i11);
            if (attachment.getAttachmentType() == 29) {
                arrayList.add(attachment);
            } else if (attachment.getAttachmentType() == 51) {
                arrayList.add(attachment);
            }
        }
        return arrayList;
    }

    /* renamed from: g */
    public final void m74469g(Context context) {
        this.f68917I = context;
        this.f68921M = AccountManager.m97946E().m97969F().getPuid();
        this.f68922N = AccountManager.m97946E().m97969F().getUid();
        this.f68908A = C24207u.m98746M(getContext());
        this.f68911C0 = C17337i.m67293t(this.f68917I);
        LayoutInflater.from(getContext()).inflate(C8207R.layout.item_share_dynamic_new, this);
        this.f68952m = (CircleImageView) findViewById(C8207R.id.ivAvatar);
        this.f68953n = (CircleImageView) findViewById(C8207R.id.ga_avatar);
        this.f68929T = findViewById(C8207R.id.rl_icon);
        View viewFindViewById = findViewById(C8207R.id.cover);
        this.f68942c0 = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f68954o = (ImageView) findViewById(C8207R.id.ivAttention);
        this.f68955p = (TextView) findViewById(C8207R.id.iv_icon);
        this.f68909B = (ImageView) findViewById(C8207R.id.ivDown);
        this.f68965z = (TextView) findViewById(C8207R.id.tvAddFriend);
        this.f68930U = findViewById(C8207R.id.rl_right);
        this.f68926Q = (TextView) findViewById(C8207R.id.tvRecommend);
        this.f68937a = (TextView) findViewById(C8207R.id.tv_creator);
        this.f68939b = (TextView) findViewById(C8207R.id.tv_creator2);
        this.f68941c = (TextView) findViewById(C8207R.id.tv_time);
        this.f68943d = (TextView) findViewById(C8207R.id.tv_note_title);
        this.f68956q = (TextView) findViewById(C8207R.id.tv_note_content);
        this.f68932V0 = (TextView) findViewById(C8207R.id.tv_Folder);
        this.f68925P0 = findViewById(C8207R.id.rlContent);
        this.f68944e = (ImageView) findViewById(C8207R.id.ivPraise);
        this.f68945f = (TextView) findViewById(C8207R.id.tvPraise);
        this.f68947h = (TextView) findViewById(C8207R.id.tvReply);
        this.f68950k = (TextView) findViewById(C8207R.id.tv_notebook);
        this.f68951l = (DynamicItemImageAndVideoLayout) findViewById(C8207R.id.vg_images);
        this.f68960u = (AttachmentViewLayout) C6783l.m24761k(this, C8207R.id.view_forward_info);
        this.f68931V = (TextView) findViewById(C8207R.id.tvReadCount);
        this.f68924P = (RelativeLayout) C6783l.m24761k(this, C8207R.id.ll_bottom);
        this.f68927R = findViewById(C8207R.id.ll_unit);
        this.f68946g = (ViewGroup) findViewById(C8207R.id.rlPraise);
        this.f68948i = (ViewGroup) findViewById(C8207R.id.rlReply);
        this.f68949j = (ViewGroup) findViewById(C8207R.id.rlShare);
        this.f68961v = findViewById(C8207R.id.llComment);
        this.f68962w = (TextView) findViewById(C8207R.id.tvCommentName);
        this.f68963x = (TextView) findViewById(C8207R.id.tvComment);
        this.f68964y = (TextView) findViewById(C8207R.id.tvCommentTime);
        this.f68936Y0 = findViewById(C8207R.id.bottomLine);
        this.f68957r = (StatisUserDataView) findViewById(C8207R.id.userFlower);
        this.f68914F = findViewById(C8207R.id.llRight);
        this.f68935X0 = findViewById(C8207R.id.view);
        this.f68915G = (TextView) findViewById(C8207R.id.tv_Note_Topic);
        this.f68934W0 = findViewById(C8207R.id.ll_Note_Topic);
        this.f68916H = (TextView) findViewById(C8207R.id.tvPrivateNote);
        this.f68918J = findViewById(C8207R.id.container);
        TextView textView = (TextView) findViewById(C8207R.id.tvUploading);
        this.f68933W = textView;
        textView.setVisibility(8);
        this.f68914F.setVisibility(8);
        this.f68935X0.setVisibility(8);
        this.f68912D = AccountManager.m97946E().m97969F().getPuid();
        this.f68913E = AccountManager.m97946E().m97969F().getUid();
        this.f68919K = (LinearLayout) findViewById(C8207R.id.iv_icon_private);
        this.f68920L = (LinearLayout) findViewById(C8207R.id.ll_buttom_rlayout);
        this.f68923O = (TextView) findViewById(C8207R.id.tv_unit);
        this.f68928S = findViewById(C8207R.id.viewline1);
        m74466d();
    }

    /* renamed from: j */
    public final void m74471j() {
        this.f68946g.setOnClickListener(new ViewOnClickListenerC18883a());
        this.f68948i.setOnClickListener(new ViewOnClickListenerC18884b());
        this.f68949j.setOnClickListener(new ViewOnClickListenerC18885c());
        this.f68961v.setOnClickListener(new ViewOnClickListenerC18886d());
        this.f68909B.setOnClickListener(new ViewOnClickListenerC18887e());
    }

    /* renamed from: k */
    public final void m74472k(NoteInfo noteInfo, boolean z11) throws Resources.NotFoundException {
        Resources resources;
        int i11;
        this.f68952m.setVisibility(0);
        this.f68953n.setVisibility(8);
        this.f68939b.setVisibility(8);
        this.f68937a.setVisibility(0);
        this.f68937a.setMaxEms(6);
        this.f68954o.setImageResource(C8207R.drawable.icon_attention_avatars);
        ArrayList<NoteImage> imgs = noteInfo.getImgs();
        ArrayList<Attachment> attachment = noteInfo.getAttachment();
        if (attachment != null) {
            attachment = new ArrayList<>(attachment);
        }
        this.f68951l.m74133n(imgs, attachment);
        if ((imgs == null || imgs.isEmpty()) && (attachment == null || attachment.isEmpty())) {
            this.f68943d.setMaxLines(3);
            this.f68956q.setMaxLines(5);
        } else {
            this.f68943d.setMaxLines(2);
            this.f68956q.setMaxLines(3);
        }
        this.f68937a.setText(noteInfo.getCreaterName());
        this.f68937a.setOnClickListener(new ViewOnClickListenerC18888f(noteInfo));
        this.f68941c.setText(C22785o0.m91435b(noteInfo.getUpdateTime()));
        this.f68952m.setOnClickListener(new ViewOnClickListenerC18889g(noteInfo));
        if (noteInfo.getFlowerData() != null) {
            Account account = new Account();
            account.setUid(noteInfo.getCreaterId());
            account.setName(noteInfo.getCreaterName());
            account.setPuid(noteInfo.getFlowerData().getPuid());
            this.f68957r.m83335l(noteInfo.getFlowerData().getCount(), account, z11 ? 1 : 0);
            this.f68957r.setVisibility(0);
        } else {
            this.f68957r.setVisibility(8);
        }
        this.f68957r.setVisibility(8);
        if (C26117w.m106852d(noteInfo.getCreaterPuid() + "", this.f68921M) && noteInfo.isShowReadCount()) {
            this.f68931V.setVisibility(0);
            this.f68931V.setText(getResources().getString(C8207R.string.topiclist_code_Read) + noteInfo.getS_readcount());
            TextView textView = this.f68931V;
            if (noteInfo.getCanClickReadCount() == 1) {
                resources = this.f68917I.getResources();
                i11 = C8207R.color.chaoxing_blue;
            } else {
                resources = this.f68917I.getResources();
                i11 = C25727R.color.color_999999;
            }
            textView.setTextColor(resources.getColor(i11));
            this.f68931V.setOnClickListener(new ViewOnClickListenerC18890h(noteInfo));
        } else {
            this.f68931V.setVisibility(8);
            this.f68931V.setOnClickListener(null);
        }
        m74470h(noteInfo.getCreaterPic());
        String content = noteInfo.getContent();
        String title = noteInfo.getTitle();
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f68925P0.getLayoutParams();
        if (C26117w.m106865q(title)) {
            this.f68943d.setVisibility(8);
            layoutParams.topMargin = 0;
        } else {
            this.f68943d.setVisibility(0);
            layoutParams.topMargin = (int) C6514d.m23592a(this.f68917I, 10.0f);
            C22796u.m91479f(this.f68943d, title);
        }
        if (TextUtils.isEmpty(content)) {
            this.f68956q.setVisibility(8);
            this.f68925P0.setVisibility(8);
        } else {
            this.f68956q.setVisibility(0);
            this.f68932V0.setVisibility(8);
            String strM74465i = m74465i(content);
            if (C26117w.m106867s(strM74465i)) {
                this.f68956q.setVisibility(8);
                this.f68925P0.setVisibility(8);
            } else {
                C22796u.m91479f(this.f68956q, strM74465i);
            }
        }
        if (attachment == null || attachment.isEmpty()) {
            this.f68960u.setVisibility(8);
        } else {
            boolean z12 = !C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), noteInfo.getCreaterPuid());
            this.f68960u.setCurrentId(noteInfo.getCid());
            this.f68960u.setFrom(C10883e.f36851e);
            if (C26117w.m106852d(noteInfo.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                C17351f.m67364B(attachment.get(0));
            }
            this.f68960u.m31948n(attachment, 0);
            C17351f.m67375k(this.f68960u, z12);
        }
        setLastReplyView(noteInfo.getLastReply());
        if (noteInfo.getIsPraise() == 0) {
            this.f68944e.setImageResource(C8207R.drawable.dynamic_prise);
        } else {
            this.f68944e.setImageResource(C8207R.drawable.dynamic_prised);
        }
        if (noteInfo.isShowPraiseCount2()) {
            this.f68945f.setText(noteInfo.getShowSpraisecount());
        } else {
            this.f68945f.setText(C8207R.string.topic_like);
        }
        if (noteInfo.isShowReplyCount()) {
            this.f68947h.setText(noteInfo.getS_replycount());
        } else {
            this.f68947h.setText(C8207R.string.topic_review);
        }
        Drawable drawable = getResources().getDrawable(C8207R.drawable.dynamic_down_arrow_ss);
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        this.f68950k.setCompoundDrawables(null, null, drawable, null);
        this.f68950k.setText(noteInfo.getNotebookName());
    }

    public void setContentItemListener(C17327c contentItemListener) {
        this.f68959t = contentItemListener;
    }

    public void setNoteInfo(final NoteInfo mNoteInfo) throws Resources.NotFoundException {
        this.f68958s = mNoteInfo;
        this.f68954o.setVisibility(8);
        this.f68909B.setVisibility(8);
        this.f68916H.setVisibility(8);
        this.f68948i.setVisibility(0);
        this.f68946g.setVisibility(0);
        this.f68955p.setVisibility(8);
        this.f68950k.setVisibility(8);
        this.f68923O.setVisibility(8);
        this.f68965z.setVisibility(8);
        this.f68926Q.setVisibility(8);
        this.f68926Q.setText(C8207R.string.btn_Recommend_text);
        this.f68920L.setVisibility(0);
        this.f68927R.setVisibility(0);
        this.f68929T.setVisibility(0);
        this.f68960u.setVisibility(0);
        this.f68960u.setCurrentId(null);
        this.f68960u.setFrom(-1);
        this.f68941c.setVisibility(0);
        this.f68923O.setVisibility(8);
        this.f68925P0.setVisibility(0);
        this.f68932V0.setOnClickListener(null);
        this.f68931V.setVisibility(8);
        this.f68965z.setText("关注");
        m74472k(mNoteInfo, false);
        m74471j();
    }

    /* renamed from: h */
    public final void m74470h(String imageUrl) {
        C26119y.m106942q(getContext(), imageUrl, this.f68952m, C25727R.drawable.icon_user_head_portrait);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f68938a0 = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f68938a0 = false;
    }

    public ShareCommomLogItemView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f68910C = new Handler();
        this.f68940b0 = false;
        m74469g(context);
    }
}
