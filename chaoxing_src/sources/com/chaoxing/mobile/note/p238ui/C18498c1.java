package com.chaoxing.mobile.note.p238ui;

import android.R;
import android.content.ClipData;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.mobile.attachment.view.AttachmentViewLayout;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.chat.widget.C10217h;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.group.AtToInfo;
import com.chaoxing.mobile.group.InterfaceC14165e;
import com.chaoxing.mobile.group.OperationAuth;
import com.chaoxing.mobile.group.ReplyAuth;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.group.UserAuth;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.views.ReplyItemView;
import com.chaoxing.mobile.note.widget.ReplyItemImageLayout;
import com.chaoxing.mobile.resource.flower.StatisUserDataView;
import com.chaoxing.mobile.webapp.C23366y;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.C24207u;
import com.fanzhou.C25727R;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.util.C26101g;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import p1099xu.AbstractC41484a;
import p540e9.C32778a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.c1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18498c1 extends AbstractC41484a<Parcelable, BaseViewHolder> {

    /* renamed from: l */
    public static final long f66590l = 360000;

    /* renamed from: m */
    public static Executor f66591m = C10881c.m41487g();

    /* renamed from: c */
    public C24207u f66592c;

    /* renamed from: d */
    public InterfaceC14165e f66593d;

    /* renamed from: e */
    public String f66594e;

    /* renamed from: f */
    public UserAuth f66595f;

    /* renamed from: g */
    public ReplyAuth f66596g;

    /* renamed from: h */
    public LayoutInflater f66597h;

    /* renamed from: i */
    public OperationAuth f66598i;

    /* renamed from: j */
    public long f66599j;

    /* renamed from: k */
    public NoteInfo f66600k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.c1$a */
    public class a implements C26101g.d {

        /* renamed from: a */
        public final /* synthetic */ TextView f66601a;

        public a(final TextView val$tvReplyContent) {
            this.f66601a = val$tvReplyContent;
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: b */
        public void mo54695b(String link) {
            if (this.f66601a.getTag(C25727R.id.tag_on_long_clicked) == null) {
                C23366y.m93668b(C18498c1.this.f150820a, link);
            }
            this.f66601a.setTag(C25727R.id.tag_on_long_clicked, null);
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: a */
        public void mo54694a(String email) {
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: c */
        public void mo54696c(String phone) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.c1$a0 */
    public class a0 implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f66603a;

        /* renamed from: b */
        public final /* synthetic */ TextView f66604b;

        /* renamed from: c */
        public final /* synthetic */ View f66605c;

        /* renamed from: d */
        public final /* synthetic */ int f66606d;

        public a0(final TopicReply val$reply, final TextView val$tvReplyContent, final View val$viewCover, final int val$position) {
            this.f66603a = val$reply;
            this.f66604b = val$tvReplyContent;
            this.f66605c = val$viewCover;
            this.f66606d = val$position;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            C18498c1.this.m72577m(this.f66603a, null, this.f66604b, null, this.f66605c, this.f66606d);
            v11.setTag(C25727R.id.tag_on_long_clicked, Boolean.TRUE);
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.c1$b */
    public class b implements C26101g.d {

        /* renamed from: a */
        public final /* synthetic */ TextView f66608a;

        public b(final TextView val$tvReplyContent) {
            this.f66608a = val$tvReplyContent;
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: b */
        public void mo54695b(String link) {
            if (this.f66608a.getTag(C25727R.id.tag_on_long_clicked) == null) {
                C23366y.m93668b(C18498c1.this.f150820a, link);
            }
            this.f66608a.setTag(C25727R.id.tag_on_long_clicked, null);
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: a */
        public void mo54694a(String email) {
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: c */
        public void mo54696c(String phone) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.c1$c */
    public class c extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ AtToInfo f66610a;

        public c(final AtToInfo val$info) {
            this.f66610a = val$info;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            InterfaceC14165e interfaceC14165e;
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (widget.getTag(C25727R.id.tag_on_long_clicked) == null && (interfaceC14165e = C18498c1.this.f66593d) != null) {
                interfaceC14165e.mo54578l(this.f66610a.getUid(), this.f66610a.getPuid());
            }
            widget.setTag(C25727R.id.tag_on_long_clicked, null);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            ds2.setColor(-16737793);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.c1$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f66612a;

        /* renamed from: b */
        public final /* synthetic */ int f66613b;

        public d(final TopicReply val$reply, final int val$position) {
            this.f66612a = val$reply;
            this.f66613b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            InterfaceC14165e interfaceC14165e = C18498c1.this.f66593d;
            if (interfaceC14165e != null) {
                interfaceC14165e.mo54567a(this.f66612a, this.f66613b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.c1$e */
    public class e implements ReplyItemImageLayout.InterfaceC18880c {

        /* renamed from: a */
        public final /* synthetic */ List f66615a;

        /* renamed from: b */
        public final /* synthetic */ TopicReply f66616b;

        /* renamed from: c */
        public final /* synthetic */ int f66617c;

        public e(final List val$topicImages, final TopicReply val$reply, final int val$position) {
            this.f66615a = val$topicImages;
            this.f66616b = val$reply;
            this.f66617c = val$position;
        }

        @Override // com.chaoxing.mobile.note.widget.ReplyItemImageLayout.InterfaceC18880c
        /* renamed from: a */
        public void mo54697a(int offset) {
            C18498c1.this.m72560n(this.f66615a, offset);
        }

        @Override // com.chaoxing.mobile.note.widget.ReplyItemImageLayout.InterfaceC18880c
        /* renamed from: b */
        public void mo54698b(View view, TopicImage topicImage) {
            C18498c1.this.m72577m(this.f66616b, null, view, topicImage, null, this.f66617c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.c1$f */
    public class f implements PopupWindow.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ View f66619a;

        public f(final View val$viewCover) {
            this.f66619a = val$viewCover;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            View view = this.f66619a;
            if (view != null) {
                view.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.c1$g */
    public class g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ View f66621a;

        /* renamed from: b */
        public final /* synthetic */ TopicReply f66622b;

        /* renamed from: c */
        public final /* synthetic */ TopicImage f66623c;

        public g(final View val$viewContent, final TopicReply val$reply, final TopicImage val$topicImage) {
            this.f66621a = val$viewContent;
            this.f66622b = val$reply;
            this.f66623c = val$topicImage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            View view = this.f66621a;
            if (view instanceof TextView) {
                C32778a.m133243c(C18498c1.this.f150820a).m133251i(ClipData.newPlainText(null, this.f66622b.getContent()));
                C6518a.m23605j(C18498c1.this.f150820a, C8207R.string.copy_success_tip).m23623s();
            } else if (view instanceof ImageView) {
                TopicImage topicImage = this.f66623c;
                if (topicImage != null) {
                    C17351f.m67371g(C18498c1.this.f150820a, topicImage.getImgUrl());
                }
            } else if (view instanceof AttachmentView) {
                C17351f.m67369e(C18498c1.this.f150820a, ((AttachmentView) view).getAttachment());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.c1$h */
    public class h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f66625a;

        /* renamed from: b */
        public final /* synthetic */ TopicReply f66626b;

        /* renamed from: c */
        public final /* synthetic */ int f66627c;

        public h(final TopicReply val$reply, final TopicReply val$parentReply, final int val$position) {
            this.f66625a = val$reply;
            this.f66626b = val$parentReply;
            this.f66627c = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC14165e interfaceC14165e = C18498c1.this.f66593d;
            if (interfaceC14165e != null) {
                interfaceC14165e.mo54575i(this.f66625a, this.f66626b, this.f66627c);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.c1$i */
    public class i implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f66629a;

        public i(final TopicReply val$reply) {
            this.f66629a = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC14165e interfaceC14165e = C18498c1.this.f66593d;
            if (interfaceC14165e != null) {
                interfaceC14165e.mo54582p(this.f66629a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.c1$j */
    public class j implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f66631a;

        public j(final TopicReply val$reply) {
            this.f66631a = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC14165e interfaceC14165e = C18498c1.this.f66593d;
            if (interfaceC14165e != null) {
                interfaceC14165e.mo54577k(this.f66631a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.c1$k */
    public class k implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f66633a;

        public k(final TopicReply val$item) {
            this.f66633a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            InterfaceC14165e interfaceC14165e = C18498c1.this.f66593d;
            if (interfaceC14165e != null) {
                interfaceC14165e.mo54578l(this.f66633a.getCreater_id() + "", this.f66633a.getCreaterPuid() + "");
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.c1$l */
    public class l implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f66635a;

        public l(final TopicReply val$reply) {
            this.f66635a = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C18498c1.this.m72575j(this.f66635a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.c1$m */
    public class m implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ View f66637a;

        /* renamed from: b */
        public final /* synthetic */ TopicImage f66638b;

        public m(final View val$viewContent, final TopicImage val$topicImage) {
            this.f66637a = val$viewContent;
            this.f66638b = val$topicImage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            View view = this.f66637a;
            if (view instanceof ImageView) {
                C17351f.m67382r(C18498c1.this.f150820a, this.f66638b);
            } else if (view instanceof AttachmentView) {
                C17351f.m67373i(C18498c1.this.f150820a, ((AttachmentView) view).getAttachment());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.c1$n */
    public class n implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f66640a;

        public n(final TopicReply val$reply) {
            this.f66640a = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC14165e interfaceC14165e = C18498c1.this.f66593d;
            if (interfaceC14165e != null) {
                interfaceC14165e.mo54568b(this.f66640a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.c1$o */
    public class o implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f66642a;

        public o(final CustomerDialog val$cd) {
            this.f66642a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f66642a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.c1$p */
    public class p implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f66644a;

        public p(final TopicReply val$reply) {
            this.f66644a = val$reply;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            InterfaceC14165e interfaceC14165e = C18498c1.this.f66593d;
            if (interfaceC14165e != null) {
                interfaceC14165e.mo54570d(this.f66644a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.c1$q */
    public class q implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f66646a;

        /* renamed from: b */
        public final /* synthetic */ BaseViewHolder f66647b;

        public q(final TopicReply val$reply, final BaseViewHolder val$baseViewHolder) {
            this.f66646a = val$reply;
            this.f66647b = val$baseViewHolder;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean friends) {
            if (!friends.booleanValue()) {
                C18498c1.this.m72573H(this.f66646a, this.f66647b);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.c1$r */
    public class r implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f66649a;

        public r(final TopicReply val$reply) {
            this.f66649a = val$reply;
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x004c  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Boolean m72584a() {
            boolean z11;
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = 1;
            if (!C18498c1.this.f66592c.m98821i0(this.f66649a.getCreater_id() + "")) {
                if (!C18498c1.this.f66592c.m98822j0(this.f66649a.getCreaterPuid() + "")) {
                    z11 = false;
                } else {
                    z11 = true;
                }
            }
            TopicReply topicReply = this.f66649a;
            if (z11) {
                i11 = 2;
            }
            topicReply.setAttentionStatus(i11);
            Boolean boolValueOf = Boolean.valueOf(z11);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM72584a = m72584a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM72584a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.c1$s */
    public class s implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f66651a;

        public s(final TopicReply val$reply) {
            this.f66651a = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC14165e interfaceC14165e = C18498c1.this.f66593d;
            if (interfaceC14165e != null) {
                interfaceC14165e.mo54571e(this.f66651a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.c1$t */
    public class t implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f66653a;

        /* renamed from: b */
        public final /* synthetic */ int f66654b;

        public t(final TopicReply val$item, final int val$position) {
            this.f66653a = val$item;
            this.f66654b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            InterfaceC14165e interfaceC14165e = C18498c1.this.f66593d;
            if (interfaceC14165e != null) {
                interfaceC14165e.mo54567a(this.f66653a, this.f66654b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.c1$u */
    public class u implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f66656a;

        /* renamed from: b */
        public final /* synthetic */ int f66657b;

        public u(final TopicReply val$item, final int val$position) {
            this.f66656a = val$item;
            this.f66657b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            InterfaceC14165e interfaceC14165e = C18498c1.this.f66593d;
            if (interfaceC14165e != null) {
                interfaceC14165e.mo54567a(this.f66656a, this.f66657b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.c1$v */
    public class v implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f66659a;

        /* renamed from: b */
        public final /* synthetic */ int f66660b;

        public v(final TopicReply val$item, final int val$position) {
            this.f66659a = val$item;
            this.f66660b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC14165e interfaceC14165e = C18498c1.this.f66593d;
            if (interfaceC14165e != null) {
                interfaceC14165e.mo54567a(this.f66659a, this.f66660b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.c1$w */
    public class w implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f66662a;

        /* renamed from: b */
        public final /* synthetic */ int f66663b;

        public w(final TopicReply val$item, final int val$position) {
            this.f66662a = val$item;
            this.f66663b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            InterfaceC14165e interfaceC14165e = C18498c1.this.f66593d;
            if (interfaceC14165e != null) {
                interfaceC14165e.mo54567a(this.f66662a, this.f66663b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.c1$x */
    public class x implements AttachmentViewLayout.InterfaceC8393h {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f66665a;

        /* renamed from: b */
        public final /* synthetic */ int f66666b;

        public x(final TopicReply val$reply, final int val$position) {
            this.f66665a = val$reply;
            this.f66666b = val$position;
        }

        @Override // com.chaoxing.mobile.attachment.view.AttachmentViewLayout.InterfaceC8393h
        /* renamed from: a */
        public boolean mo31954a(boolean supported, AttachmentView attachmentView) {
            C18498c1.this.m72577m(this.f66665a, null, attachmentView, null, null, this.f66666b);
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.c1$y */
    public class y implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f66668a;

        public y(final TopicReply val$reply) {
            this.f66668a = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            InterfaceC14165e interfaceC14165e = C18498c1.this.f66593d;
            if (interfaceC14165e != null) {
                interfaceC14165e.mo54572f(this.f66668a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.c1$z */
    public class z implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f66670a;

        /* renamed from: b */
        public final /* synthetic */ int f66671b;

        public z(final TopicReply val$reply, final int val$position) {
            this.f66670a = val$reply;
            this.f66671b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC14165e interfaceC14165e = C18498c1.this.f66593d;
            if (interfaceC14165e != null) {
                interfaceC14165e.mo54567a(this.f66670a, this.f66671b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: A */
    private void m72554A(TopicReply reply, BaseViewHolder baseViewHolder) {
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tvReplyTime);
        textView.setText(C26119y.m106920f(reply.getCreate_time()));
        if (System.currentTimeMillis() - reply.getCreate_time() > 360000) {
            textView.setTextColor(Color.parseColor("#FF999999"));
        } else {
            textView.setTextColor(Color.parseColor("#FFFF3333"));
        }
    }

    /* renamed from: F */
    private void m72555F(TopicReply reply, BaseViewHolder baseViewHolder) {
        ((StatisUserDataView) baseViewHolder.m18688t(C8207R.id.userFlower)).setVisibility(8);
    }

    /* renamed from: p */
    private void m72562p(final TopicReply reply, BaseViewHolder baseViewHolder, int position) throws Resources.NotFoundException {
        AttachmentViewLayout attachmentViewLayout = (AttachmentViewLayout) baseViewHolder.m18688t(C8207R.id.attachmentLayout);
        if (reply.getAttachment() == null || reply.getAttachment().isEmpty()) {
            attachmentViewLayout.setVisibility(8);
            return;
        }
        List<Attachment> attachment = reply.getAttachment();
        attachmentViewLayout.setShowTailView(false);
        attachmentViewLayout.setAttachmentList(attachment);
        attachmentViewLayout.setOnItemLongClickListener(new x(reply, position));
        attachmentViewLayout.setVisibility(0);
    }

    /* renamed from: s */
    private void m72563s(final TopicReply reply, BaseViewHolder baseViewHolder) {
        baseViewHolder.m18655C(C8207R.id.btnFriends, false);
        if (this.f66592c == null) {
            return;
        }
        if (C26117w.m106852d(AccountManager.m97946E().m97969F().getUid(), reply.getCreater_id() + "")) {
            return;
        }
        if (C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), reply.getCreaterPuid() + "")) {
            return;
        }
        m72559l(reply, baseViewHolder);
    }

    /* renamed from: u */
    private void m72564u(final TopicReply reply, BaseViewHolder baseViewHolder) {
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.btnPraise);
        if (reply.getIsPraise() == 0) {
            textView.setCompoundDrawablesWithIntrinsicBounds(this.f150820a.getResources().getDrawable(C8207R.drawable.ic_do_praise_null_new), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds(this.f150820a.getResources().getDrawable(C8207R.drawable.ic_group_do_praised_new), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        textView.setText(reply.getShowSpraisecount());
        textView.setOnClickListener(new y(reply));
    }

    /* renamed from: y */
    private void m72566y(final TopicReply reply, BaseViewHolder baseViewHolder, int position) {
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tvReplyContent);
        ((ReplyItemView) baseViewHolder.m18688t(C8207R.id.vReplyContent)).setTopicReply(reply);
        if ((reply.getAtTo() == null || reply.getAtTo().isEmpty()) && C26117w.m106865q(reply.getContent())) {
            textView.setVisibility(8);
            textView.setText("");
            textView.setOnClickListener(null);
            textView.setOnLongClickListener(null);
            return;
        }
        try {
            View viewM18688t = baseViewHolder.m18688t(C8207R.id.viewCover);
            m72567z(reply, baseViewHolder);
            textView.setOnClickListener(new z(reply, position));
            textView.setOnLongClickListener(new a0(reply, textView, viewM18688t, position));
            textView.setVisibility(0);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: B */
    public void m72568B(String searchContent) {
        this.f66594e = searchContent;
    }

    /* renamed from: C */
    public void m72569C(int margin, BaseViewHolder baseViewHolder) {
        RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.m18688t(C8207R.id.rlTag);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) relativeLayout.getLayoutParams();
        int iM23592a = (int) C6514d.m23592a(this.f150820a, margin);
        if (marginLayoutParams == null) {
            marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        }
        baseViewHolder.m18688t(C8207R.id.tvOrganization).setPadding(0, 0, iM23592a, 0);
        marginLayoutParams.leftMargin = -iM23592a;
        relativeLayout.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: D */
    public void m72570D(TopicReply topicReply, BaseViewHolder baseViewHolder) {
        baseViewHolder.m18688t(C8207R.id.tvTopTag).setVisibility(topicReply.getTop() == 1 ? 0 : 8);
    }

    /* renamed from: E */
    public void m72571E(UserAuth userAuth) {
        this.f66595f = userAuth;
    }

    /* renamed from: G */
    public void m72572G(OperationAuth mOperationAuth) {
        this.f66598i = mOperationAuth;
    }

    /* renamed from: H */
    public final void m72573H(TopicReply reply, BaseViewHolder baseViewHolder) {
        baseViewHolder.m18679a0(C8207R.id.btnFriends, true);
        baseViewHolder.m18688t(C8207R.id.btnFriends).setOnClickListener(new s(reply));
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: b */
    public int mo54678b() {
        return C8207R.layout.item_note_main_reply;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: e */
    public int mo54679e() {
        return 400;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void mo54677a(BaseViewHolder baseViewHolder, Parcelable parcelable, int i11) throws Resources.NotFoundException {
        this.f66592c = C24207u.m98746M(this.f150820a);
        this.f66597h = LayoutInflater.from(this.f150820a);
        m72579r((TopicReply) parcelable, baseViewHolder, i11);
    }

    /* renamed from: j */
    public void m72575j(final TopicReply reply) {
        CustomerDialog customerDialog = new CustomerDialog(this.f150820a);
        customerDialog.m24858C(this.f150820a.getString(C8207R.string.note_delete_reply));
        customerDialog.m24862G(C8207R.string.comment_cancle, new o(customerDialog));
        customerDialog.m24867L(C25727R.string.common_delete, new p(reply));
        customerDialog.show();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m72577m(final TopicReply reply, final TopicReply parentReply, View viewContent, final TopicImage topicImage, final View viewCover, int position) {
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        InterfaceC14165e interfaceC14165e;
        ReplyAuth replyAuth;
        ReplyAuth replyAuth2;
        UserAuth userAuth = this.f66595f;
        if (userAuth != null) {
            this.f66596g = userAuth.getReplyAuth();
            this.f66598i = this.f66595f.getOperationAuth();
        }
        if (!C26117w.m106852d(reply.getCreater_id() + "", AccountManager.m97946E().m97969F().getUid())) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(reply.getCreaterPuid());
            sb2.append("");
            z11 = C26117w.m106852d(sb2.toString(), AccountManager.m97946E().m97969F().getPuid()) || ((replyAuth2 = this.f66596g) != null && replyAuth2.getDelete() == 1);
        }
        if (!C26117w.m106852d(reply.getCreater_id() + "", AccountManager.m97946E().m97969F().getUid())) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(reply.getCreaterPuid());
            sb3.append("");
            z12 = C26117w.m106852d(sb3.toString(), AccountManager.m97946E().m97969F().getPuid()) || ((replyAuth = this.f66596g) != null && replyAuth.getUpdate() == 1);
        }
        ReplyAuth replyAuth3 = this.f66596g;
        if (replyAuth3 != null) {
            z13 = replyAuth3.getTopSet() == 1 && parentReply == null;
            int choiceSet = this.f66596g.getChoiceSet();
            if (this.f66600k.getCategory() == 3 && choiceSet == 1) {
                z14 = true;
            }
            z15 = !(viewContent instanceof ImageView) || (viewContent instanceof AttachmentView);
            C10217h c10217h = new C10217h(this.f150820a);
            c10217h.setBackgroundDrawable(new ColorDrawable(this.f150820a.getResources().getColor(R.color.transparent)));
            c10217h.setOutsideTouchable(true);
            c10217h.setOnDismissListener(new f(viewCover));
            c10217h.m39036c(C8207R.string.topiclist_code_Copy, new g(viewContent, reply, topicImage));
            if (z12) {
                c10217h.m39036c(C8207R.string.topiclist_code_Edit, new h(reply, parentReply, position));
            }
            if (z13) {
                int top2 = reply.getTop();
                c10217h.m39036c(top2 == 0 ? C8207R.string.topic_Top : top2 == 1 ? C8207R.string.topic_Unpin : 0, new i(reply));
            }
            if (z14) {
                int choice = reply.getChoice();
                c10217h.m39036c(choice == 0 ? C8207R.string.topiclist_code_Highlight : choice == 1 ? C8207R.string.topiclist_code_Dimmed : 0, new j(reply));
            }
            if (z11) {
                c10217h.m39036c(C25727R.string.common_delete, new l(reply));
            }
            if (z15) {
                c10217h.m39036c(C8207R.string.forward_shard, new m(viewContent, topicImage));
            }
            if (!C26117w.m106852d(reply.getCreater_id() + "", AccountManager.m97946E().m97969F().getUid())) {
                if (!C26117w.m106852d(reply.getCreaterPuid() + "", AccountManager.m97946E().m97969F().getPuid())) {
                    c10217h.m39036c(C8207R.string.topic_Report, new n(reply));
                }
            }
            c10217h.m39046m();
            if (viewCover != null) {
                viewCover.setVisibility(0);
            }
            c10217h.m39044k(viewContent, false);
            C6778g.m24682d().m24684b(c10217h);
            interfaceC14165e = this.f66593d;
            if (interfaceC14165e == null) {
                interfaceC14165e.mo54565F(c10217h);
                return;
            }
            return;
        }
        z13 = false;
        z14 = false;
        if (viewContent instanceof ImageView) {
        }
        C10217h c10217h2 = new C10217h(this.f150820a);
        c10217h2.setBackgroundDrawable(new ColorDrawable(this.f150820a.getResources().getColor(R.color.transparent)));
        c10217h2.setOutsideTouchable(true);
        c10217h2.setOnDismissListener(new f(viewCover));
        c10217h2.m39036c(C8207R.string.topiclist_code_Copy, new g(viewContent, reply, topicImage));
        if (z12) {
        }
        if (z13) {
        }
        if (z14) {
        }
        if (z11) {
        }
        if (z15) {
        }
        if (!C26117w.m106852d(reply.getCreater_id() + "", AccountManager.m97946E().m97969F().getUid())) {
        }
        c10217h2.m39046m();
        if (viewCover != null) {
        }
        c10217h2.m39044k(viewContent, false);
        C6778g.m24682d().m24684b(c10217h2);
        interfaceC14165e = this.f66593d;
        if (interfaceC14165e == null) {
        }
    }

    /* renamed from: r */
    public void m72579r(final TopicReply item, BaseViewHolder baseViewHolder, int position) throws Resources.NotFoundException {
        String strM98815b0;
        TopicReply topicReply;
        baseViewHolder.m18679a0(C8207R.id.topline, false);
        baseViewHolder.m18679a0(C8207R.id.bottomline, false);
        List<T> list = this.f150821b;
        if (list != 0 && !list.isEmpty()) {
            Iterator it = this.f150821b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    topicReply = null;
                    break;
                }
                Parcelable parcelable = (Parcelable) it.next();
                if (parcelable instanceof TopicReply) {
                    topicReply = (TopicReply) parcelable;
                    break;
                }
            }
            if (topicReply == null || topicReply.getId() != item.getId()) {
                baseViewHolder.m18679a0(C8207R.id.topline, true);
            } else {
                baseViewHolder.m18679a0(C8207R.id.topline, false);
            }
            List<T> list2 = this.f150821b;
            Parcelable parcelable2 = (Parcelable) list2.get(list2.size() - 1);
            if (parcelable2 instanceof TopicReply) {
                if (((TopicReply) parcelable2).getId() == item.getId()) {
                    baseViewHolder.m18679a0(C8207R.id.bottomline, true);
                } else {
                    baseViewHolder.m18679a0(C8207R.id.bottomline, false);
                }
            }
        }
        C26119y.m106942q(this.f150820a, ImageUrlBuilder.m98169l(item.getPhoto()).m98180k(120).m98171b(), (ImageView) baseViewHolder.m18688t(C8207R.id.ivAvatar), C25727R.drawable.icon_user_head_portrait);
        baseViewHolder.m18688t(C8207R.id.ivAvatar).setOnClickListener(new k(item));
        if (this.f66592c != null) {
            if (item.getCreaterPuid() != 0) {
                strM98815b0 = this.f66592c.m98813Z(item.getCreaterPuid() + "", item.getCreater_name());
            } else {
                strM98815b0 = this.f66592c.m98815b0(item.getCreater_id() + "", item.getCreater_name());
            }
            baseViewHolder.m18675W(C8207R.id.tvAuthor, strM98815b0);
        } else {
            baseViewHolder.m18675W(C8207R.id.tvAuthor, item.getCreater_name());
        }
        ((TextView) baseViewHolder.m18688t(C8207R.id.tvOrganization)).setVisibility(8);
        m72569C(0, baseViewHolder);
        m72555F(item, baseViewHolder);
        m72563s(item, baseViewHolder);
        baseViewHolder.m18675W(C8207R.id.tvFloor, item.getFloor());
        NoteInfo noteInfo = this.f66600k;
        if (noteInfo == null || noteInfo.getShowFloor() != 1) {
            baseViewHolder.m18655C(C8207R.id.tvFloor, false);
        } else {
            baseViewHolder.m18679a0(C8207R.id.tvFloor, true);
        }
        m72554A(item, baseViewHolder);
        m72564u(item, baseViewHolder);
        baseViewHolder.m18688t(C8207R.id.btnReply).setOnClickListener(new t(item, position));
        baseViewHolder.m18688t(C8207R.id.rlReply).setOnClickListener(new u(item, position));
        baseViewHolder.m18688t(C8207R.id.rlReplyHeader).setOnClickListener(new v(item, position));
        m72566y(item, baseViewHolder, position);
        m72565v(item, baseViewHolder, position);
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tvReplyEditTip);
        if (C26117w.m106865q(item.getUpdateText())) {
            textView.setVisibility(8);
            textView.setText("");
        } else {
            textView.setText(item.getUpdateText());
            textView.setVisibility(0);
        }
        baseViewHolder.m18655C(C8207R.id.viewCover, false);
        baseViewHolder.m18685q().setOnClickListener(new w(item, position));
        m72570D(item, baseViewHolder);
        m72578q(item, baseViewHolder);
        m72562p(item, baseViewHolder, position);
    }

    /* renamed from: t */
    public void m72580t(NoteInfo noteInfo) {
        this.f66600k = noteInfo;
    }

    /* renamed from: w */
    public void m72581w(InterfaceC14165e replyListener) {
        this.f66593d = replyListener;
    }

    /* renamed from: x */
    public void m72582x(long replyMeId) {
        this.f66599j = replyMeId;
    }

    /* renamed from: l */
    private void m72559l(TopicReply reply, BaseViewHolder baseViewHolder) {
        C40496a.m164887c().m31224b(new r(reply), f66591m).mo31205b(new q(reply, baseViewHolder));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m72560n(List<TopicImage> imageUrlList, int offset) {
        for (TopicImage topicImage : imageUrlList) {
            PreviewConfig previewConfig = new PreviewConfig();
            previewConfig.setEdit(1);
            previewConfig.setShowOpt(1);
            topicImage.setConfig(previewConfig);
        }
        TopicImageViewerActivity.m60135G5(this.f150820a, new ArrayList(imageUrlList), offset, true);
    }

    /* renamed from: o */
    private void m72561o(SpannableStringBuilder ss2, List<AtToInfo> atToList) {
        int iIndexOf;
        for (AtToInfo atToInfo : atToList) {
            for (String str : atToInfo.getDisplayNames()) {
                int i11 = 0;
                while (i11 < ss2.length() && (iIndexOf = ss2.toString().indexOf(str, i11)) >= 0) {
                    ss2.setSpan(new c(atToInfo), iIndexOf, str.length() + iIndexOf, 33);
                    int length = iIndexOf + str.length();
                    ss2.insert(length, "\u200b");
                    i11 = length + 1;
                }
            }
        }
    }

    /* renamed from: v */
    private void m72565v(final TopicReply reply, BaseViewHolder baseViewHolder, int position) {
        List<TopicImage> img_data = reply.getImg_data();
        ReplyItemImageLayout replyItemImageLayout = (ReplyItemImageLayout) baseViewHolder.m18688t(C8207R.id.ll_ReplyImage);
        if (img_data != null && !img_data.isEmpty()) {
            replyItemImageLayout.setVisibility(0);
            replyItemImageLayout.setData(img_data);
            replyItemImageLayout.setOnClickListener(new d(reply, position));
            replyItemImageLayout.setOnClickAndLongClickListener(new e(img_data, reply, position));
            return;
        }
        replyItemImageLayout.setVisibility(8);
    }

    /* renamed from: z */
    private void m72567z(TopicReply reply, BaseViewHolder baseViewHolder) {
        if (reply.getContent() == null) {
            reply.setContent("");
        }
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tvReplyContent);
        List<AtToInfo> atTo = reply.getAtTo();
        if (atTo != null && !atTo.isEmpty()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(reply.getContent());
            m72561o(spannableStringBuilder, atTo);
            SpannableStringBuilder spannableStringBuilderM106863o = C26117w.m106863o(spannableStringBuilder, this.f66594e, Color.parseColor("#FFFF0000"));
            textView.setText(spannableStringBuilderM106863o);
            C26101g.m106626d(spannableStringBuilderM106863o, new b(textView), null);
            Spannable smiledText = SmileUtils.getSmiledText(this.f150820a, spannableStringBuilderM106863o);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            textView.setText(smiledText);
            return;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(reply.getContent());
        C26117w.m106863o(spannableStringBuilder2, this.f66594e, Color.parseColor("#FFFF0000"));
        C26101g.m106626d(spannableStringBuilder2, new a(textView), null);
        Spannable smiledText2 = SmileUtils.getSmiledText(this.f150820a, spannableStringBuilder2);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(smiledText2);
    }

    /* renamed from: q */
    public final void m72578q(TopicReply item, BaseViewHolder baseViewHolder) {
        if (item.getChoice() == 1) {
            baseViewHolder.m18679a0(C8207R.id.tvChoiceTag, true);
        } else {
            baseViewHolder.m18655C(C8207R.id.tvChoiceTag, false);
        }
    }

    /* renamed from: k */
    public void m72576k() {
    }
}
