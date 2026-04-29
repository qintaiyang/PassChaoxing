package com.chaoxing.mobile.note.p238ui;

import android.R;
import android.content.ClipData;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.mobile.attachment.view.AttachmentViewLayout;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.group.AtToInfo;
import com.chaoxing.mobile.group.InterfaceC14165e;
import com.chaoxing.mobile.group.OperationAuth;
import com.chaoxing.mobile.group.ReplyAuth;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.group.UserAuth;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.note.widget.ReplyItemImageLayout;
import com.chaoxing.mobile.webapp.C23366y;
import com.chaoxing.mobile.widget.C23409j;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.util.C26101g;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import p1099xu.AbstractC41484a;
import p540e9.C32778a;
import p584ft.C33141a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.g1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18514g1 extends AbstractC41484a<Parcelable, BaseViewHolder> {

    /* renamed from: j */
    public static final long f66785j = 360000;

    /* renamed from: c */
    public InterfaceC14165e f66786c;

    /* renamed from: d */
    public String f66787d;

    /* renamed from: e */
    public UserAuth f66788e;

    /* renamed from: f */
    public ReplyAuth f66789f;

    /* renamed from: g */
    public OperationAuth f66790g;

    /* renamed from: h */
    public LayoutInflater f66791h;

    /* renamed from: i */
    public long f66792i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.g1$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f66793a;

        /* renamed from: b */
        public final /* synthetic */ int f66794b;

        public a(final TopicReply val$reply, final int val$position) {
            this.f66793a = val$reply;
            this.f66794b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC14165e interfaceC14165e = C18514g1.this.f66786c;
            if (interfaceC14165e != null) {
                interfaceC14165e.mo54567a(this.f66793a, this.f66794b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.g1$b */
    public class b implements PopupWindow.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ View f66796a;

        public b(final View val$viewCover) {
            this.f66796a = val$viewCover;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            View view = this.f66796a;
            if (view != null) {
                view.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.g1$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f66798a;

        /* renamed from: b */
        public final /* synthetic */ View f66799b;

        /* renamed from: c */
        public final /* synthetic */ TopicReply f66800c;

        /* renamed from: d */
        public final /* synthetic */ TopicImage f66801d;

        public c(final PopupWindow val$pw, final View val$viewContent, final TopicReply val$reply, final TopicImage val$topicImage) {
            this.f66798a = val$pw;
            this.f66799b = val$viewContent;
            this.f66800c = val$reply;
            this.f66801d = val$topicImage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f66798a.dismiss();
            View view2 = this.f66799b;
            if (view2 instanceof TextView) {
                C32778a.m133243c(C18514g1.this.f150820a).m133251i(ClipData.newPlainText(null, this.f66800c.getContent()));
                C6518a.m23605j(C18514g1.this.f150820a, C8207R.string.copy_success_tip).m23623s();
            } else if (view2 instanceof ImageView) {
                TopicImage topicImage = this.f66801d;
                if (topicImage != null) {
                    C17351f.m67371g(C18514g1.this.f150820a, topicImage.getImgUrl());
                }
            } else if (view2 instanceof AttachmentView) {
                C17351f.m67369e(C18514g1.this.f150820a, ((AttachmentView) view2).getAttachment());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.g1$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f66803a;

        /* renamed from: b */
        public final /* synthetic */ TopicReply f66804b;

        /* renamed from: c */
        public final /* synthetic */ TopicReply f66805c;

        /* renamed from: d */
        public final /* synthetic */ int f66806d;

        public d(final PopupWindow val$pw, final TopicReply val$reply, final TopicReply val$parentReply, final int val$position) {
            this.f66803a = val$pw;
            this.f66804b = val$reply;
            this.f66805c = val$parentReply;
            this.f66806d = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f66803a.dismiss();
            InterfaceC14165e interfaceC14165e = C18514g1.this.f66786c;
            if (interfaceC14165e != null) {
                interfaceC14165e.mo54575i(this.f66804b, this.f66805c, this.f66806d);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.g1$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f66808a;

        /* renamed from: b */
        public final /* synthetic */ TopicReply f66809b;

        public e(final PopupWindow val$pw, final TopicReply val$reply) {
            this.f66808a = val$pw;
            this.f66809b = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f66808a.dismiss();
            C18514g1.this.m72678h(this.f66809b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.g1$f */
    public class f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f66811a;

        /* renamed from: b */
        public final /* synthetic */ View f66812b;

        /* renamed from: c */
        public final /* synthetic */ TopicImage f66813c;

        public f(final PopupWindow val$pw, final View val$viewContent, final TopicImage val$topicImage) {
            this.f66811a = val$pw;
            this.f66812b = val$viewContent;
            this.f66813c = val$topicImage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f66811a.dismiss();
            View view = this.f66812b;
            if (view instanceof ImageView) {
                C17351f.m67382r(C18514g1.this.f150820a, this.f66813c);
            } else if (view instanceof AttachmentView) {
                C17351f.m67373i(C18514g1.this.f150820a, ((AttachmentView) view).getAttachment());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.g1$g */
    public class g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f66815a;

        /* renamed from: b */
        public final /* synthetic */ TopicReply f66816b;

        public g(final PopupWindow val$pw, final TopicReply val$reply) {
            this.f66815a = val$pw;
            this.f66816b = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f66815a.dismiss();
            InterfaceC14165e interfaceC14165e = C18514g1.this.f66786c;
            if (interfaceC14165e != null) {
                interfaceC14165e.mo54568b(this.f66816b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.g1$h */
    public class h implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f66818a;

        public h(final CustomerDialog val$cd) {
            this.f66818a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f66818a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.g1$i */
    public class i implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f66820a;

        public i(final TopicReply val$reply) {
            this.f66820a = val$reply;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            InterfaceC14165e interfaceC14165e = C18514g1.this.f66786c;
            if (interfaceC14165e != null) {
                interfaceC14165e.mo54570d(this.f66820a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.g1$j */
    public class j extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ AtToInfo f66822a;

        public j(final AtToInfo val$info) {
            this.f66822a = val$info;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            InterfaceC14165e interfaceC14165e;
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (widget.getTag(C25727R.id.tag_on_long_clicked) == null && (interfaceC14165e = C18514g1.this.f66786c) != null) {
                interfaceC14165e.mo54578l(this.f66822a.getUid(), this.f66822a.getPuid());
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
    /* renamed from: com.chaoxing.mobile.note.ui.g1$k */
    public class k implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f66824a;

        /* renamed from: b */
        public final /* synthetic */ int f66825b;

        public k(final TopicReply val$reply, final int val$position) {
            this.f66824a = val$reply;
            this.f66825b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            InterfaceC14165e interfaceC14165e = C18514g1.this.f66786c;
            if (interfaceC14165e != null) {
                interfaceC14165e.mo54567a(this.f66824a, this.f66825b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.g1$l */
    public class l implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f66827a;

        /* renamed from: b */
        public final /* synthetic */ int f66828b;

        public l(final TopicReply val$reply, final int val$position) {
            this.f66827a = val$reply;
            this.f66828b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC14165e interfaceC14165e = C18514g1.this.f66786c;
            if (interfaceC14165e != null) {
                interfaceC14165e.mo54567a(this.f66827a, this.f66828b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.g1$m */
    public class m implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f66830a;

        /* renamed from: b */
        public final /* synthetic */ TopicReply f66831b;

        /* renamed from: c */
        public final /* synthetic */ TextView f66832c;

        /* renamed from: d */
        public final /* synthetic */ View f66833d;

        /* renamed from: e */
        public final /* synthetic */ int f66834e;

        public m(final TopicReply val$reply, final TopicReply val$parentReply, final TextView val$tvReply, final View val$viewCover, final int val$position) {
            this.f66830a = val$reply;
            this.f66831b = val$parentReply;
            this.f66832c = val$tvReply;
            this.f66833d = val$viewCover;
            this.f66834e = val$position;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            C18514g1.this.m72679k(this.f66830a, this.f66831b, this.f66832c, null, this.f66833d, this.f66834e);
            v11.setTag(C25727R.id.tag_on_long_clicked, Boolean.TRUE);
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.g1$n */
    public class n implements AttachmentViewLayout.InterfaceC8393h {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f66836a;

        /* renamed from: b */
        public final /* synthetic */ TopicReply f66837b;

        /* renamed from: c */
        public final /* synthetic */ int f66838c;

        public n(final TopicReply val$reply, final TopicReply val$parentReply, final int val$position) {
            this.f66836a = val$reply;
            this.f66837b = val$parentReply;
            this.f66838c = val$position;
        }

        @Override // com.chaoxing.mobile.attachment.view.AttachmentViewLayout.InterfaceC8393h
        /* renamed from: a */
        public boolean mo31954a(boolean supported, AttachmentView attachmentView) {
            C18514g1.this.m72679k(this.f66836a, this.f66837b, attachmentView, null, null, this.f66838c);
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.g1$o */
    public class o extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f66840a;

        public o(final TopicReply val$reply) {
            this.f66840a = val$reply;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            InterfaceC14165e interfaceC14165e;
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (widget.getTag(C25727R.id.tag_on_long_clicked) == null && (interfaceC14165e = C18514g1.this.f66786c) != null) {
                interfaceC14165e.mo54578l(this.f66840a.getCreater_id() + "", this.f66840a.getCreaterPuid() + "");
            }
            widget.setTag(C25727R.id.tag_on_long_clicked, null);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            super.updateDrawState(ds2);
            ds2.setUnderlineText(false);
            ds2.bgColor = Color.parseColor("#00000000");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.g1$p */
    public class p extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ TopicReply f66842a;

        public p(final TopicReply val$replyTo) {
            this.f66842a = val$replyTo;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            InterfaceC14165e interfaceC14165e;
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (widget.getTag(C25727R.id.tag_on_long_clicked) == null && (interfaceC14165e = C18514g1.this.f66786c) != null) {
                interfaceC14165e.mo54578l(this.f66842a.getReplyToUid() + "", this.f66842a.getReplyToPuid() + "");
            }
            widget.setTag(C25727R.id.tag_on_long_clicked, null);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            super.updateDrawState(ds2);
            ds2.setUnderlineText(false);
            ds2.bgColor = Color.parseColor("#00000000");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.g1$q */
    public class q implements C26101g.d {
        public q() {
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: b */
        public void mo54695b(String link) {
            C23366y.m93668b(C18514g1.this.f150820a, link);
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
    /* renamed from: com.chaoxing.mobile.note.ui.g1$r */
    public class r implements ReplyItemImageLayout.InterfaceC18880c {

        /* renamed from: a */
        public final /* synthetic */ List f66845a;

        /* renamed from: b */
        public final /* synthetic */ TopicReply f66846b;

        /* renamed from: c */
        public final /* synthetic */ TopicReply f66847c;

        /* renamed from: d */
        public final /* synthetic */ int f66848d;

        public r(final List val$topicImages, final TopicReply val$reply, final TopicReply val$parentReply, final int val$position) {
            this.f66845a = val$topicImages;
            this.f66846b = val$reply;
            this.f66847c = val$parentReply;
            this.f66848d = val$position;
        }

        @Override // com.chaoxing.mobile.note.widget.ReplyItemImageLayout.InterfaceC18880c
        /* renamed from: a */
        public void mo54697a(int offset) {
            C18514g1.this.m72671l(this.f66845a, offset);
        }

        @Override // com.chaoxing.mobile.note.widget.ReplyItemImageLayout.InterfaceC18880c
        /* renamed from: b */
        public void mo54698b(View view, TopicImage topicImage) {
            C18514g1.this.m72679k(this.f66846b, this.f66847c, view, topicImage, null, this.f66848d);
        }
    }

    /* renamed from: i */
    private TopicReply m72669i(long parent_id) {
        TopicReply topicReply = null;
        if (parent_id < 0) {
            return null;
        }
        List<T> list = this.f150821b;
        if (list != 0 && !list.isEmpty()) {
            for (T t11 : this.f150821b) {
                if (t11 instanceof TopicReply) {
                    TopicReply topicReply2 = (TopicReply) t11;
                    if (topicReply2.getId() == parent_id) {
                        topicReply = topicReply2;
                    }
                }
            }
        }
        return topicReply;
    }

    /* renamed from: n */
    private void m72673n(final TopicReply reply, final TopicReply parentReply, BaseViewHolder baseViewHolder, int position) throws Resources.NotFoundException {
        AttachmentViewLayout attachmentViewLayout = (AttachmentViewLayout) baseViewHolder.m18688t(C8207R.id.attachmentLayout);
        if (reply.getAttachment() == null || reply.getAttachment().isEmpty()) {
            attachmentViewLayout.setVisibility(8);
            return;
        }
        List<Attachment> attachment = reply.getAttachment();
        attachmentViewLayout.setShowTailView(false);
        attachmentViewLayout.setAttachmentList(attachment);
        attachmentViewLayout.setOnItemLongClickListener(new n(reply, parentReply, position));
        attachmentViewLayout.setVisibility(0);
    }

    /* renamed from: r */
    private void m72674r(final TopicReply reply, BaseViewHolder baseViewHolder, int position) throws Resources.NotFoundException {
        baseViewHolder.m18679a0(C8207R.id.bottomline, false);
        List<T> list = this.f150821b;
        if (list != 0 && !list.isEmpty()) {
            List<T> list2 = this.f150821b;
            Parcelable parcelable = (Parcelable) list2.get(list2.size() - 1);
            if (parcelable instanceof TopicReply) {
                if (((TopicReply) parcelable).getId() == reply.getId()) {
                    baseViewHolder.m18679a0(C8207R.id.bottomline, true);
                } else {
                    baseViewHolder.m18679a0(C8207R.id.bottomline, false);
                }
            }
        }
        View viewM18688t = baseViewHolder.m18688t(C8207R.id.rl_sub);
        if (reply.getId() == this.f66792i) {
            viewM18688t.setBackgroundResource(C8207R.drawable.sub_reply_bg);
        } else {
            viewM18688t.setBackgroundResource(0);
        }
        viewM18688t.setOnClickListener(new k(reply, position));
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tvReply);
        View viewM18688t2 = baseViewHolder.m18688t(C8207R.id.viewCover);
        baseViewHolder.m18655C(C8207R.id.viewCover, false);
        TextView textView2 = (TextView) baseViewHolder.m18688t(C8207R.id.tvReplyEditTip);
        m72676t(baseViewHolder, reply);
        textView.setOnClickListener(new l(reply, position));
        TopicReply topicReplyM72669i = m72669i(reply.getParent_id());
        textView.setOnLongClickListener(new m(reply, topicReplyM72669i, textView, viewM18688t2, position));
        if (C26117w.m106865q(reply.getUpdateText())) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(reply.getUpdateText());
            textView2.setVisibility(0);
        }
        m72675s(reply, topicReplyM72669i, baseViewHolder, position);
        m72673n(reply, topicReplyM72669i, baseViewHolder, position);
    }

    /* renamed from: s */
    private void m72675s(final TopicReply reply, final TopicReply parentReply, BaseViewHolder baseViewHolder, int position) {
        ReplyItemImageLayout replyItemImageLayout = (ReplyItemImageLayout) baseViewHolder.m18688t(C8207R.id.ll_ReplyImage);
        replyItemImageLayout.setVisibility(8);
        List<TopicImage> img_data = reply.getImg_data();
        if (img_data == null || img_data.isEmpty()) {
            return;
        }
        replyItemImageLayout.setVisibility(0);
        replyItemImageLayout.setData(img_data);
        replyItemImageLayout.setOnClickAndLongClickListener(new r(img_data, reply, parentReply, position));
        replyItemImageLayout.setOnClickListener(new a(reply, position));
    }

    /* renamed from: t */
    private void m72676t(BaseViewHolder baseViewHolder, final TopicReply reply) {
        String replyToName;
        String str;
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tvReply);
        String creater_name = reply.getCreater_name();
        if (C26117w.m106867s(creater_name)) {
            creater_name = "  ";
        }
        TopicReply replyTo = reply.getReplyTo();
        if (replyTo == null || (reply.getCreater_id() == replyTo.getReplyToUid() && reply.getCreaterPuid() == replyTo.getReplyToPuid())) {
            replyToName = "";
            str = "";
        } else {
            replyToName = replyTo.getReplyToName();
            if (C26117w.m106867s(replyToName)) {
                replyToName = "  ";
            }
            str = " " + this.f150820a.getString(C8207R.string.pcenter_letter_reply) + " ";
        }
        String str2 = creater_name + str + replyToName + ": " + reply.getContent() + "  ";
        String strM106920f = C26119y.m106920f(reply.getCreate_time());
        boolean z11 = System.currentTimeMillis() - reply.getCreate_time() <= 360000;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2 + strM106920f);
        spannableStringBuilder.setSpan(new o(reply), 0, creater_name.length(), 17);
        spannableStringBuilder.setSpan(new p(replyTo), (creater_name + str).length(), (creater_name + str + replyToName).length(), 17);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), 0, creater_name.length(), 33);
        boolean z12 = z11;
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FF474747")), creater_name.length(), (creater_name + str).length(), 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), (creater_name + str).length(), (creater_name + str + replyToName + ": ").length(), 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FF474747")), (creater_name + str + replyToName + ": ").length(), str2.length(), 33);
        C23409j c23409j = new C23409j(this.f150820a);
        c23409j.m93936n(12.0f);
        if (z12) {
            c23409j.m93932j(Color.parseColor("#FFFF3333"));
        } else {
            c23409j.m93932j(Color.parseColor("#FF999999"));
        }
        c23409j.m93930h(strM106920f);
        c23409j.setBounds(0, 0, c23409j.getIntrinsicWidth(), c23409j.getIntrinsicHeight() + ((int) C6514d.m23592a(this.f150820a, 3.0f)));
        spannableStringBuilder.setSpan(new ImageSpan(this.f150820a, C33141a.m134557a(c23409j)), str2.length(), (str2 + strM106920f).length(), 17);
        SpannableStringBuilder spannableStringBuilderM106863o = C26117w.m106863o(spannableStringBuilder, this.f66787d, Color.parseColor("#FFFF0000"));
        C26101g.m106626d(spannableStringBuilderM106863o, new q(), null);
        if (reply.getAtTo() != null && !reply.getAtTo().isEmpty()) {
            m72672m(spannableStringBuilderM106863o, reply.getAtTo());
        }
        textView.setText(SmileUtils.getSmiledText(this.f150820a, spannableStringBuilderM106863o));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: b */
    public int mo54678b() {
        return C8207R.layout.item_topic_sub_reply;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: e */
    public int mo54679e() {
        return 450;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void mo54677a(BaseViewHolder baseViewHolder, Parcelable parcelable, int i11) throws Resources.NotFoundException {
        this.f66791h = LayoutInflater.from(this.f150820a);
        m72674r((TopicReply) parcelable, baseViewHolder, i11);
    }

    /* renamed from: h */
    public void m72678h(final TopicReply reply) {
        CustomerDialog customerDialog = new CustomerDialog(this.f150820a);
        customerDialog.m24858C(this.f150820a.getString(C8207R.string.note_delete_reply));
        customerDialog.m24862G(C8207R.string.comment_cancle, new h(customerDialog));
        customerDialog.m24867L(C25727R.string.common_delete, new i(reply));
        customerDialog.show();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x011f  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m72679k(final TopicReply reply, final TopicReply parentReply, View viewContent, final TopicImage topicImage, final View viewCover, int position) {
        boolean z11;
        TopicReply topicReply;
        ReplyAuth replyAuth;
        ReplyAuth replyAuth2;
        View viewInflate = this.f66791h.inflate(C8207R.layout.pw_toolbar_5, (ViewGroup) null);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C8207R.id.llItems);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(this.f150820a.getResources().getColor(R.color.transparent)));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setOnDismissListener(new b(viewCover));
        Button button = (Button) viewInflate.findViewById(C8207R.id.btn);
        button.setText(C8207R.string.topiclist_code_Copy);
        button.setOnClickListener(new c(popupWindow, viewContent, reply, topicImage));
        UserAuth userAuth = this.f66788e;
        if (userAuth != null) {
            this.f66789f = userAuth.getReplyAuth();
            this.f66790g = this.f66788e.getOperationAuth();
        }
        if (!C26117w.m106852d(reply.getCreater_id() + "", AccountManager.m97946E().m97969F().getUid())) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(reply.getCreaterPuid());
            sb2.append("");
            z11 = C26117w.m106852d(sb2.toString(), AccountManager.m97946E().m97969F().getPuid()) || ((replyAuth2 = this.f66789f) != null && replyAuth2.getDelete() == 1);
        }
        if (!C26117w.m106852d(reply.getCreater_id() + "", AccountManager.m97946E().m97969F().getUid())) {
            if (C26117w.m106852d(reply.getCreaterPuid() + "", AccountManager.m97946E().m97969F().getPuid()) || ((replyAuth = this.f66789f) != null && replyAuth.getUpdate() == 1)) {
                View viewInflate2 = this.f66791h.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
                Button button2 = (Button) viewInflate2.findViewById(C8207R.id.btn1);
                viewInflate2.findViewById(C8207R.id.show_divler);
                linearLayout.addView(viewInflate2);
                button2.setText(C8207R.string.topiclist_code_Edit);
                topicReply = reply;
                button2.setOnClickListener(new d(popupWindow, topicReply, parentReply, position));
            } else {
                topicReply = reply;
            }
        }
        if (z11) {
            View viewInflate3 = this.f66791h.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
            Button button3 = (Button) viewInflate3.findViewById(C8207R.id.btn1);
            viewInflate3.findViewById(C8207R.id.show_divler);
            linearLayout.addView(viewInflate3);
            button3.setText(C25727R.string.common_delete);
            button3.setOnClickListener(new e(popupWindow, topicReply));
        }
        if ((viewContent instanceof ImageView) || (viewContent instanceof AttachmentView)) {
            View viewInflate4 = this.f66791h.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
            Button button4 = (Button) viewInflate4.findViewById(C8207R.id.btn1);
            linearLayout.addView(viewInflate4);
            button4.setText(this.f150820a.getString(C8207R.string.forward_shard));
            button4.setOnClickListener(new f(popupWindow, viewContent, topicImage));
        }
        View viewInflate5 = this.f66791h.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
        Button button5 = (Button) viewInflate5.findViewById(C8207R.id.btn1);
        button5.setText(this.f150820a.getString(C8207R.string.topic_Report));
        viewInflate5.findViewById(C8207R.id.show_divler);
        button5.setOnClickListener(new g(popupWindow, topicReply));
        if (!C26117w.m106852d(topicReply.getCreater_id() + "", AccountManager.m97946E().m97969F().getUid())) {
            if (!C26117w.m106852d(topicReply.getCreaterPuid() + "", AccountManager.m97946E().m97969F().getPuid())) {
                linearLayout.addView(viewInflate5);
            }
        }
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = viewInflate.getMeasuredWidth();
        int measuredHeight = viewInflate.getMeasuredHeight();
        Rect rect = new Rect();
        if (viewContent != null) {
            viewContent.getGlobalVisibleRect(rect);
            int width = C6515e.m23597b(C6515e.m23600e(this.f150820a)).getWidth();
            int iM23592a = (int) C6514d.m23592a(this.f150820a, 15.0f);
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
            if (viewCover != null) {
                viewCover.setVisibility(0);
            }
            C6778g.m24682d().m24684b(popupWindow);
            InterfaceC14165e interfaceC14165e = this.f66786c;
            if (interfaceC14165e != null) {
                interfaceC14165e.mo54565F(popupWindow);
            }
        }
    }

    /* renamed from: o */
    public void m72680o(InterfaceC14165e replyListener) {
        this.f66786c = replyListener;
    }

    /* renamed from: p */
    public void m72681p(long replyMeId) {
        this.f66792i = replyMeId;
    }

    /* renamed from: q */
    public void m72682q(String searchContent) {
        this.f66787d = searchContent;
    }

    /* renamed from: u */
    public void m72683u(UserAuth userAuth) {
        this.f66788e = userAuth;
    }

    /* renamed from: v */
    public void m72684v(OperationAuth mOperationAuth) {
        this.f66790g = mOperationAuth;
    }

    /* renamed from: j */
    private void m72670j(ImageView ivImage, int width, int height) {
        ViewGroup.LayoutParams layoutParams = ivImage.getLayoutParams();
        layoutParams.width = width;
        layoutParams.height = height;
        ivImage.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m72671l(List<TopicImage> imageUrlList, int offset) {
        for (TopicImage topicImage : imageUrlList) {
            PreviewConfig previewConfig = new PreviewConfig();
            previewConfig.setEdit(1);
            previewConfig.setShowOpt(1);
            topicImage.setConfig(previewConfig);
        }
        TopicImageViewerActivity.m60135G5(this.f150820a, new ArrayList(imageUrlList), offset, true);
    }

    /* renamed from: m */
    private void m72672m(SpannableStringBuilder ss2, List<AtToInfo> atToList) {
        int iIndexOf;
        for (AtToInfo atToInfo : atToList) {
            for (String str : atToInfo.getDisplayNames()) {
                int i11 = 0;
                while (i11 < ss2.length() && (iIndexOf = ss2.toString().indexOf(str, i11)) >= 0) {
                    ss2.setSpan(new j(atToInfo), iIndexOf, str.length() + iIndexOf, 33);
                    int length = iIndexOf + str.length();
                    ss2.insert(length, "\u200b");
                    i11 = length + 1;
                }
            }
        }
    }
}
