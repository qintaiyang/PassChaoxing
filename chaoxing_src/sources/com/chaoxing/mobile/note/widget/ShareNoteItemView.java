package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8280a;
import com.chaoxing.mobile.attachment.view.AttachmentViewLayout;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.InterfaceC10884f;
import com.chaoxing.mobile.group.LastReply;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.note.ContentItems;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.resource.flower.StatisUserDataView;
import com.chaoxing.mobile.util.C22785o0;
import com.chaoxing.mobile.util.C22796u;
import com.chaoxing.mobile.webapp.preload.task.C23293a;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import p1135yv.C41774a;
import p862pp.C39124d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ShareNoteItemView extends LinearLayout {

    /* renamed from: A */
    public ViewGroup f69197A;

    /* renamed from: B */
    public View f69198B;

    /* renamed from: C */
    public TextView f69199C;

    /* renamed from: D */
    public RelativeLayout f69200D;

    /* renamed from: E */
    public CheckBox f69201E;

    /* renamed from: F */
    public boolean f69202F;

    /* renamed from: a */
    public TextView f69203a;

    /* renamed from: b */
    public TextView f69204b;

    /* renamed from: c */
    public TextView f69205c;

    /* renamed from: d */
    public TextView f69206d;

    /* renamed from: e */
    public ImageView f69207e;

    /* renamed from: f */
    public TextView f69208f;

    /* renamed from: g */
    public ViewGroup f69209g;

    /* renamed from: h */
    public TextView f69210h;

    /* renamed from: i */
    public ViewGroup f69211i;

    /* renamed from: j */
    public TextView f69212j;

    /* renamed from: k */
    public TextView f69213k;

    /* renamed from: l */
    public DynamicItemImageAndVideoLayout f69214l;

    /* renamed from: m */
    public CircleImageView f69215m;

    /* renamed from: n */
    public TextView f69216n;

    /* renamed from: o */
    public StatisUserDataView f69217o;

    /* renamed from: p */
    public NoteInfo f69218p;

    /* renamed from: q */
    public C25836a f69219q;

    /* renamed from: r */
    public InterfaceC18927h f69220r;

    /* renamed from: s */
    public boolean f69221s;

    /* renamed from: t */
    public AttachmentViewLayout f69222t;

    /* renamed from: u */
    public Context f69223u;

    /* renamed from: v */
    public C24207u f69224v;

    /* renamed from: w */
    public View f69225w;

    /* renamed from: x */
    public TextView f69226x;

    /* renamed from: y */
    public TextView f69227y;

    /* renamed from: z */
    public TextView f69228z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareNoteItemView$a */
    public class ViewOnClickListenerC18920a implements View.OnClickListener {
        public ViewOnClickListenerC18920a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ShareNoteItemView.this.f69220r != null) {
                ShareNoteItemView.this.f69220r.mo70692B1(ShareNoteItemView.this.f69218p);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareNoteItemView$b */
    public class ViewOnClickListenerC18921b implements View.OnClickListener {
        public ViewOnClickListenerC18921b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ShareNoteItemView.this.f69220r != null) {
                ShareNoteItemView.this.f69220r.mo70697j0(ShareNoteItemView.this.f69218p);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareNoteItemView$c */
    public class ViewOnClickListenerC18922c implements View.OnClickListener {
        public ViewOnClickListenerC18922c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (ShareNoteItemView.this.f69220r != null) {
                ShareNoteItemView.this.f69220r.mo70696g0(ShareNoteItemView.this.f69218p);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareNoteItemView$d */
    public class ViewOnClickListenerC18923d implements View.OnClickListener {
        public ViewOnClickListenerC18923d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ShareNoteItemView.this.f69220r != null) {
                ShareNoteItemView.this.f69220r.mo70695b(ShareNoteItemView.this.f69218p);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareNoteItemView$e */
    public class ViewOnClickListenerC18924e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f69233a;

        public ViewOnClickListenerC18924e(final NoteInfo val$mNoteInfo) {
            this.f69233a = val$mNoteInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ShareNoteItemView.this.f69220r != null) {
                ShareNoteItemView.this.f69220r.mo70694a(this.f69233a.getNotebookCid(), this.f69233a.getNotebookName() + "(" + this.f69233a.getCreaterName() + ")");
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareNoteItemView$f */
    public class ViewOnClickListenerC18925f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f69235a;

        public ViewOnClickListenerC18925f(final NoteInfo val$mNoteInfo) {
            this.f69235a = val$mNoteInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ShareNoteItemView.this.getContext().startActivity(C24702w.m101055b(ShareNoteItemView.this.getContext(), this.f69235a.getCreaterPuid(), this.f69235a.getCreaterId()));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ShareNoteItemView$g */
    public class ViewOnClickListenerC18926g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f69237a;

        public ViewOnClickListenerC18926g(final NoteInfo val$mNoteInfo) {
            this.f69237a = val$mNoteInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ShareNoteItemView.this.getContext().startActivity(C24702w.m101055b(ShareNoteItemView.this.getContext(), this.f69237a.getCreaterPuid(), this.f69237a.getCreaterId()));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.ShareNoteItemView$h */
    public interface InterfaceC18927h {
        /* renamed from: B1 */
        void mo70692B1(NoteInfo noteInfo);

        /* renamed from: V1 */
        void mo70693V1(NoteInfo noteInfo);

        /* renamed from: a */
        void mo70694a(String cid, String name);

        /* renamed from: b */
        void mo70695b(NoteInfo noteInfo);

        /* renamed from: g0 */
        void mo70696g0(NoteInfo noteInfo);

        /* renamed from: j0 */
        void mo70697j0(NoteInfo noteInfo);
    }

    public ShareNoteItemView(Context context) {
        super(context);
        this.f69219q = C25836a.m105597h();
        this.f69221s = false;
        m74528e(context);
    }

    /* renamed from: g */
    public static String m74526g(String str) {
        String strReplaceAll = str != null ? Pattern.compile("(\r?\n(\\s*\r?\n)+)").matcher(str).replaceAll("\n") : "";
        if (C26117w.m106867s(strReplaceAll.trim())) {
            return "";
        }
        if (!C26117w.m106867s(strReplaceAll) && strReplaceAll.charAt(0) == '\n') {
            strReplaceAll = strReplaceAll.substring(1, strReplaceAll.length());
        }
        return (C26117w.m106867s(strReplaceAll) || strReplaceAll.charAt(strReplaceAll.length() - 1) != '\n') ? strReplaceAll : strReplaceAll.substring(0, strReplaceAll.length() - 1);
    }

    private void setLastReplyView(LastReply lastReply) {
        if (lastReply == null) {
            this.f69225w.setVisibility(8);
            this.f69198B.setVisibility(8);
            return;
        }
        this.f69225w.setVisibility(0);
        this.f69198B.setVisibility(0);
        this.f69226x.setText(lastReply.getName() + ": ");
        if (C26117w.m106867s(lastReply.getContent())) {
            this.f69227y.setText("[图片]");
        } else {
            this.f69227y.setText(SmileUtils.getSmiledText(getContext(), (CharSequence) lastReply.getContent(), true));
        }
        this.f69228z.setText(C22785o0.m91436c(lastReply.getTime(), getContext()));
    }

    /* renamed from: d */
    public final int m74527d(List<Attachment> attachments) {
        Object obj = this.f69223u;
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

    /* renamed from: e */
    public final void m74528e(Context context) {
        this.f69223u = context;
        LayoutInflater.from(getContext()).inflate(C8207R.layout.item_share_note, this);
        this.f69224v = C24207u.m98746M(context);
        this.f69215m = (CircleImageView) findViewById(C8207R.id.ivAvatar);
        this.f69203a = (TextView) findViewById(C8207R.id.tv_creator);
        this.f69204b = (TextView) findViewById(C8207R.id.tvOrganization);
        this.f69205c = (TextView) findViewById(C8207R.id.tv_time);
        this.f69206d = (TextView) findViewById(C8207R.id.tv_note_title);
        this.f69216n = (TextView) findViewById(C8207R.id.tv_note_content);
        this.f69212j = (TextView) findViewById(C8207R.id.tv_delete);
        this.f69207e = (ImageView) findViewById(C8207R.id.ivPraise);
        this.f69208f = (TextView) findViewById(C8207R.id.tvPraise);
        this.f69210h = (TextView) findViewById(C8207R.id.tvReply);
        this.f69200D = (RelativeLayout) findViewById(C8207R.id.rlCheckContainer);
        this.f69201E = (CheckBox) C6783l.m24761k(this, C8207R.id.cb_selected);
        this.f69213k = (TextView) findViewById(C8207R.id.tv_notebook);
        this.f69199C = (TextView) findViewById(C8207R.id.tvTagTop);
        this.f69214l = (DynamicItemImageAndVideoLayout) findViewById(C8207R.id.vg_images);
        this.f69225w = findViewById(C8207R.id.llComment);
        this.f69226x = (TextView) findViewById(C8207R.id.tvCommentName);
        this.f69227y = (TextView) findViewById(C8207R.id.tvComment);
        this.f69228z = (TextView) findViewById(C8207R.id.tvCommentTime);
        this.f69198B = findViewById(C8207R.id.bottomLine);
        this.f69222t = (AttachmentViewLayout) C6783l.m24761k(this, C8207R.id.view_forward_info);
        this.f69209g = (ViewGroup) findViewById(C8207R.id.rlPraise);
        this.f69211i = (ViewGroup) findViewById(C8207R.id.rlReply);
        this.f69197A = (ViewGroup) findViewById(C8207R.id.rlShare);
        this.f69217o = (StatisUserDataView) findViewById(C8207R.id.userFlower);
        m74530h();
    }

    /* renamed from: h */
    public final void m74530h() {
        this.f69209g.setOnClickListener(new ViewOnClickListenerC18920a());
        this.f69211i.setOnClickListener(new ViewOnClickListenerC18921b());
        this.f69197A.setOnClickListener(new ViewOnClickListenerC18922c());
        this.f69225w.setOnClickListener(new ViewOnClickListenerC18923d());
        this.f69200D.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.note.widget.l0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShareNoteItemView.m74523a(this.f69575a, view);
            }
        });
    }

    public void setChoiceModel(boolean choiceModel) {
        this.f69202F = choiceModel;
    }

    public void setContentItemListener(InterfaceC18927h contentItemListener) {
        this.f69220r = contentItemListener;
    }

    public void setFromNoteBook(boolean fromNoteBook) {
        this.f69221s = fromNoteBook;
    }

    public void setNoteInfo(final NoteInfo mNoteInfo) {
        String createrName;
        boolean z11;
        int iM74527d;
        this.f69218p = mNoteInfo;
        if (mNoteInfo != null && mNoteInfo.isCooperateNote()) {
            C39124d.m159282d().m159283b(new C23293a(mNoteInfo.getCid(), mNoteInfo.getVersion(), mNoteInfo.isCooperateNote()));
        }
        if (this.f69221s) {
            this.f69213k.setVisibility(8);
        } else {
            this.f69213k.setOnClickListener(new ViewOnClickListenerC18924e(mNoteInfo));
        }
        C24207u c24207u = this.f69224v;
        if (c24207u != null) {
            createrName = c24207u.m98815b0(mNoteInfo.getCreaterId() + "", mNoteInfo.getCreaterName());
        } else {
            createrName = mNoteInfo.getCreaterName();
        }
        this.f69203a.setText(createrName);
        this.f69203a.setOnClickListener(new ViewOnClickListenerC18925f(mNoteInfo));
        this.f69205c.setText(C22785o0.m91435b(mNoteInfo.getUpdateTime()));
        this.f69204b.setText(mNoteInfo.getSchoolname());
        this.f69215m.setOnClickListener(new ViewOnClickListenerC18926g(mNoteInfo));
        this.f69217o.setVisibility(8);
        m74529f(mNoteInfo);
        new ContentItems(getContext()).setContentText(mNoteInfo.getContent());
        Pattern.compile("((http[s]{0,1}|ftp)://)?(((?:(?:25[0-5]|2[0-4]\\d|((1\\d{2})|([1-9]?\\d)))\\.){3}(?:25[0-5]|2[0-4]\\d|((1\\d{2})|([1-9]?\\d)))(:\\d+)?)|(([a-zA-Z0-9\\-]+\\.)+((hk)|(tw)|(cn\\.com)|(com\\.cn)|(com)|(top)|(cn)|(wang)|(net)|(org)|(co)|(cc)|(me)|(pw)|(la)|(asia)|(biz)|(mobi)|(name)|(info)|(tm)|(tv)|(tel)|(us)|(website)|(host)|(press)|(ren)))(:\\d+)?)(/[a-zA-Z0-9\\.\\-~!@#$%^&#$%^&amp;*+?:_/=&#$%^&amp;*+?:_/=&lt;&#$%^&amp;*+?:_/=&lt;&gt;]*)?");
        String title = C26117w.m106865q(mNoteInfo.getTitle()) ? "" : mNoteInfo.getTitle();
        if (C26117w.m106865q(title)) {
            this.f69206d.setVisibility(8);
            z11 = false;
        } else {
            this.f69206d.setVisibility(0);
            C22796u.m91479f(this.f69206d, title);
            z11 = true;
        }
        String content = mNoteInfo.getContent();
        if (TextUtils.isEmpty(mNoteInfo.getContent())) {
            this.f69216n.setVisibility(8);
        } else {
            this.f69216n.setVisibility(0);
            String strM74526g = m74526g(content);
            if (C26117w.m106867s(strM74526g)) {
                this.f69216n.setVisibility(8);
            } else {
                C22796u.m91479f(this.f69216n, strM74526g);
                z11 = true;
            }
        }
        ArrayList<NoteImage> imgs = mNoteInfo.getImgs();
        ArrayList<Attachment> attachment = mNoteInfo.getAttachment();
        if (attachment != null) {
            ArrayList<Attachment> arrayList = new ArrayList<>(attachment);
            z11 = z11 || !arrayList.isEmpty();
            attachment = arrayList;
        }
        if (mNoteInfo.getTag() != null) {
            try {
                this.f69214l.setTagType(new JSONObject(mNoteInfo.getTag()).optInt("type"));
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        } else {
            this.f69214l.setTagType(0);
        }
        this.f69214l.m74132m(imgs, mNoteInfo.getImgs_size(), attachment, z11);
        if ((imgs == null || imgs.isEmpty()) && (attachment == null || attachment.isEmpty())) {
            this.f69206d.setMaxLines(3);
            this.f69216n.setMaxLines(5);
        } else {
            this.f69206d.setMaxLines(2);
            this.f69216n.setMaxLines(3);
        }
        if (attachment == null || attachment.isEmpty() || (iM74527d = m74527d(attachment)) < 0) {
            this.f69222t.setVisibility(8);
        } else {
            boolean z12 = !C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), mNoteInfo.getCreaterPuid());
            this.f69222t.setCurrentId(mNoteInfo.getCid());
            this.f69222t.setFrom(C10883e.f36851e);
            this.f69222t.setVisibility(0);
            if (C26117w.m106852d(mNoteInfo.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                C17351f.m67364B(attachment.get(iM74527d));
            }
            this.f69222t.m31948n(attachment, iM74527d);
            C17351f.m67375k(this.f69222t, z12);
        }
        setLastReplyView(mNoteInfo.getLastReply());
        if (mNoteInfo.getIsPraise() == 0) {
            this.f69207e.setImageResource(C8207R.drawable.dynamic_prise);
        } else {
            this.f69207e.setImageResource(C8207R.drawable.dynamic_prised);
        }
        if (mNoteInfo.isShowPraiseCount2()) {
            this.f69208f.setText(mNoteInfo.getShowSpraisecount());
        } else {
            this.f69208f.setText(C8207R.string.topic_like);
        }
        if (mNoteInfo.isShowReplyCount()) {
            this.f69210h.setText(mNoteInfo.getS_replycount());
        } else {
            this.f69210h.setText(C8207R.string.topic_review);
        }
        this.f69213k.setText(mNoteInfo.getNotebookName());
        this.f69199C.setVisibility(mNoteInfo.getTop() == 1 ? 0 : 8);
    }

    /* renamed from: a */
    public static /* synthetic */ void m74523a(ShareNoteItemView shareNoteItemView, View view) {
        shareNoteItemView.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC18927h interfaceC18927h = shareNoteItemView.f69220r;
        if (interfaceC18927h != null) {
            interfaceC18927h.mo70693V1(shareNoteItemView.f69218p);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: f */
    public final void m74529f(NoteInfo mNoteInfo) {
        if (TextUtils.isEmpty(mNoteInfo.getCreaterPic())) {
            this.f69215m.setBackgroundResource(C25727R.drawable.icon_user_head_portrait);
            return;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        C41774a c41774aM169017l = new C41774a.b().m169019n(false).m169018m(false).m169020o(options).m169017l();
        String createrPic = mNoteInfo.getCreaterPic();
        Bitmap bitmapM105613r = this.f69219q.m105613r(C3030c.m4697f(createrPic), c41774aM169017l);
        if (bitmapM105613r != null) {
            this.f69215m.setImageBitmap(bitmapM105613r);
        } else {
            C26119y.m106942q(getContext(), createrPic, this.f69215m, C25727R.drawable.icon_user_head_portrait);
        }
    }

    public ShareNoteItemView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f69219q = C25836a.m105597h();
        this.f69221s = false;
        m74528e(context);
    }
}
