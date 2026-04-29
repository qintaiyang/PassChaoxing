package com.chaoxing.mobile.note.views;

import android.R;
import android.content.ClipData;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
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
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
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
import com.chaoxing.mobile.group.CooperateNoteReply;
import com.chaoxing.mobile.group.InterfaceC14132d;
import com.chaoxing.mobile.group.OperationAuth;
import com.chaoxing.mobile.group.ReplyAuth;
import com.chaoxing.mobile.group.TopicImage;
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
import p540e9.C32778a;
import p584ft.C33141a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteSubReplyViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: s */
    public static final long f68126s = 360000;

    /* renamed from: a */
    public View f68127a;

    /* renamed from: b */
    public View f68128b;

    /* renamed from: c */
    public View f68129c;

    /* renamed from: d */
    public TextView f68130d;

    /* renamed from: e */
    public View f68131e;

    /* renamed from: f */
    public ReplyItemImageLayout f68132f;

    /* renamed from: g */
    public AttachmentViewLayout f68133g;

    /* renamed from: h */
    public TextView f68134h;

    /* renamed from: i */
    public View f68135i;

    /* renamed from: j */
    public InterfaceC14132d f68136j;

    /* renamed from: k */
    public String f68137k;

    /* renamed from: l */
    public UserAuth f68138l;

    /* renamed from: m */
    public ReplyAuth f68139m;

    /* renamed from: n */
    public OperationAuth f68140n;

    /* renamed from: o */
    public CooperateNoteReply f68141o;

    /* renamed from: p */
    public Context f68142p;

    /* renamed from: q */
    public int f68143q;

    /* renamed from: r */
    public int f68144r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.views.NoteSubReplyViewHolder$a */
    public class ViewOnClickListenerC18719a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CooperateNoteReply f68145a;

        /* renamed from: b */
        public final /* synthetic */ int f68146b;

        public ViewOnClickListenerC18719a(final CooperateNoteReply val$reply, final int val$position) {
            this.f68145a = val$reply;
            this.f68146b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC14132d interfaceC14132d = NoteSubReplyViewHolder.this.f68136j;
            if (interfaceC14132d != null) {
                interfaceC14132d.mo54330T4(this.f68145a, this.f68146b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.views.NoteSubReplyViewHolder$b */
    public class C18720b implements PopupWindow.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ View f68148a;

        public C18720b(final View val$viewCover) {
            this.f68148a = val$viewCover;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            View view = this.f68148a;
            if (view != null) {
                view.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.views.NoteSubReplyViewHolder$c */
    public class ViewOnClickListenerC18721c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f68150a;

        /* renamed from: b */
        public final /* synthetic */ View f68151b;

        /* renamed from: c */
        public final /* synthetic */ CooperateNoteReply f68152c;

        /* renamed from: d */
        public final /* synthetic */ TopicImage f68153d;

        public ViewOnClickListenerC18721c(final PopupWindow val$pw, final View val$viewContent, final CooperateNoteReply val$reply, final TopicImage val$topicImage) {
            this.f68150a = val$pw;
            this.f68151b = val$viewContent;
            this.f68152c = val$reply;
            this.f68153d = val$topicImage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f68150a.dismiss();
            View view2 = this.f68151b;
            if (view2 instanceof TextView) {
                C32778a.m133243c(NoteSubReplyViewHolder.this.f68142p).m133251i(ClipData.newPlainText(null, this.f68152c.getContent()));
                C6518a.m23605j(NoteSubReplyViewHolder.this.f68142p, C8207R.string.copy_success_tip).m23623s();
            } else if (view2 instanceof ImageView) {
                if (this.f68153d != null) {
                    C17351f.m67371g(NoteSubReplyViewHolder.this.f68142p, this.f68153d.getImgUrl());
                }
            } else if (view2 instanceof AttachmentView) {
                C17351f.m67369e(NoteSubReplyViewHolder.this.f68142p, ((AttachmentView) this.f68151b).getAttachment());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.views.NoteSubReplyViewHolder$d */
    public class ViewOnClickListenerC18722d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f68155a;

        /* renamed from: b */
        public final /* synthetic */ CooperateNoteReply f68156b;

        /* renamed from: c */
        public final /* synthetic */ CooperateNoteReply f68157c;

        /* renamed from: d */
        public final /* synthetic */ int f68158d;

        public ViewOnClickListenerC18722d(final PopupWindow val$pw, final CooperateNoteReply val$reply, final CooperateNoteReply val$parentReply, final int val$position) {
            this.f68155a = val$pw;
            this.f68156b = val$reply;
            this.f68157c = val$parentReply;
            this.f68158d = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f68155a.dismiss();
            InterfaceC14132d interfaceC14132d = NoteSubReplyViewHolder.this.f68136j;
            if (interfaceC14132d != null) {
                interfaceC14132d.mo54331U6(this.f68156b, this.f68157c, this.f68158d);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.views.NoteSubReplyViewHolder$e */
    public class ViewOnClickListenerC18723e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f68160a;

        /* renamed from: b */
        public final /* synthetic */ CooperateNoteReply f68161b;

        public ViewOnClickListenerC18723e(final PopupWindow val$pw, final CooperateNoteReply val$reply) {
            this.f68160a = val$pw;
            this.f68161b = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f68160a.dismiss();
            NoteSubReplyViewHolder.this.m73995o(this.f68161b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.views.NoteSubReplyViewHolder$f */
    public class ViewOnClickListenerC18724f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f68163a;

        /* renamed from: b */
        public final /* synthetic */ View f68164b;

        /* renamed from: c */
        public final /* synthetic */ TopicImage f68165c;

        public ViewOnClickListenerC18724f(final PopupWindow val$pw, final View val$viewContent, final TopicImage val$topicImage) {
            this.f68163a = val$pw;
            this.f68164b = val$viewContent;
            this.f68165c = val$topicImage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f68163a.dismiss();
            View view = this.f68164b;
            if (view instanceof ImageView) {
                C17351f.m67382r(NoteSubReplyViewHolder.this.f68142p, this.f68165c);
            } else if (view instanceof AttachmentView) {
                C17351f.m67373i(NoteSubReplyViewHolder.this.f68142p, ((AttachmentView) this.f68164b).getAttachment());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.views.NoteSubReplyViewHolder$g */
    public class ViewOnClickListenerC18725g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f68167a;

        /* renamed from: b */
        public final /* synthetic */ CooperateNoteReply f68168b;

        public ViewOnClickListenerC18725g(final PopupWindow val$pw, final CooperateNoteReply val$reply) {
            this.f68167a = val$pw;
            this.f68168b = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f68167a.dismiss();
            InterfaceC14132d interfaceC14132d = NoteSubReplyViewHolder.this.f68136j;
            if (interfaceC14132d != null) {
                interfaceC14132d.mo54327M6(this.f68168b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.views.NoteSubReplyViewHolder$h */
    public class DialogInterfaceOnClickListenerC18726h implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f68170a;

        public DialogInterfaceOnClickListenerC18726h(final CustomerDialog val$cd) {
            this.f68170a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f68170a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.views.NoteSubReplyViewHolder$i */
    public class DialogInterfaceOnClickListenerC18727i implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CooperateNoteReply f68172a;

        public DialogInterfaceOnClickListenerC18727i(final CooperateNoteReply val$reply) {
            this.f68172a = val$reply;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            InterfaceC14132d interfaceC14132d = NoteSubReplyViewHolder.this.f68136j;
            if (interfaceC14132d != null) {
                interfaceC14132d.mo54334Y3(this.f68172a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.views.NoteSubReplyViewHolder$j */
    public class ViewOnClickListenerC18728j implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CooperateNoteReply f68174a;

        /* renamed from: b */
        public final /* synthetic */ int f68175b;

        public ViewOnClickListenerC18728j(final CooperateNoteReply val$reply, final int val$position) {
            this.f68174a = val$reply;
            this.f68175b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            InterfaceC14132d interfaceC14132d = NoteSubReplyViewHolder.this.f68136j;
            if (interfaceC14132d != null) {
                interfaceC14132d.mo54330T4(this.f68174a, this.f68175b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.views.NoteSubReplyViewHolder$k */
    public class ViewOnClickListenerC18729k implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CooperateNoteReply f68177a;

        /* renamed from: b */
        public final /* synthetic */ int f68178b;

        public ViewOnClickListenerC18729k(final CooperateNoteReply val$reply, final int val$position) {
            this.f68177a = val$reply;
            this.f68178b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC14132d interfaceC14132d = NoteSubReplyViewHolder.this.f68136j;
            if (interfaceC14132d != null) {
                interfaceC14132d.mo54330T4(this.f68177a, this.f68178b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.views.NoteSubReplyViewHolder$l */
    public class ViewOnLongClickListenerC18730l implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ CooperateNoteReply f68180a;

        /* renamed from: b */
        public final /* synthetic */ int f68181b;

        public ViewOnLongClickListenerC18730l(final CooperateNoteReply val$reply, final int val$position) {
            this.f68180a = val$reply;
            this.f68181b = val$position;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            CooperateNoteReply cooperateNoteReplyM73986p = NoteSubReplyViewHolder.this.m73986p(this.f68180a.getParent_id());
            NoteSubReplyViewHolder noteSubReplyViewHolder = NoteSubReplyViewHolder.this;
            noteSubReplyViewHolder.m73996q(this.f68180a, cooperateNoteReplyM73986p, noteSubReplyViewHolder.f68130d, null, NoteSubReplyViewHolder.this.f68131e, this.f68181b);
            v11.setTag(C25727R.id.tag_on_long_clicked, Boolean.TRUE);
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.views.NoteSubReplyViewHolder$m */
    public class C18731m extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ AtToInfo f68183a;

        public C18731m(final AtToInfo val$info) {
            this.f68183a = val$info;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            InterfaceC14132d interfaceC14132d;
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (widget.getTag(C25727R.id.tag_on_long_clicked) == null && (interfaceC14132d = NoteSubReplyViewHolder.this.f68136j) != null) {
                interfaceC14132d.mo54339l(this.f68183a.getUid(), this.f68183a.getPuid());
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
    /* renamed from: com.chaoxing.mobile.note.views.NoteSubReplyViewHolder$n */
    public class C18732n implements AttachmentViewLayout.InterfaceC8393h {

        /* renamed from: a */
        public final /* synthetic */ CooperateNoteReply f68185a;

        /* renamed from: b */
        public final /* synthetic */ int f68186b;

        public C18732n(final CooperateNoteReply val$reply, final int val$position) {
            this.f68185a = val$reply;
            this.f68186b = val$position;
        }

        @Override // com.chaoxing.mobile.attachment.view.AttachmentViewLayout.InterfaceC8393h
        /* renamed from: a */
        public boolean mo31954a(boolean supported, AttachmentView attachmentView) {
            NoteSubReplyViewHolder.this.m73996q(this.f68185a, NoteSubReplyViewHolder.this.m73986p(this.f68185a.getParent_id()), attachmentView, null, null, this.f68186b);
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.views.NoteSubReplyViewHolder$o */
    public class C18733o extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ CooperateNoteReply f68188a;

        public C18733o(final CooperateNoteReply val$reply) {
            this.f68188a = val$reply;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            InterfaceC14132d interfaceC14132d;
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (widget.getTag(C25727R.id.tag_on_long_clicked) == null && (interfaceC14132d = NoteSubReplyViewHolder.this.f68136j) != null) {
                interfaceC14132d.mo54339l("", this.f68188a.getCreaterPuid() + "");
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
    /* renamed from: com.chaoxing.mobile.note.views.NoteSubReplyViewHolder$p */
    public class C18734p extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ CooperateNoteReply f68190a;

        public C18734p(final CooperateNoteReply val$replyTo) {
            this.f68190a = val$replyTo;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            InterfaceC14132d interfaceC14132d;
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (widget.getTag(C25727R.id.tag_on_long_clicked) == null && (interfaceC14132d = NoteSubReplyViewHolder.this.f68136j) != null) {
                interfaceC14132d.mo54339l(this.f68190a.getReplyToUid() + "", this.f68190a.getReplyToPuid() + "");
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
    /* renamed from: com.chaoxing.mobile.note.views.NoteSubReplyViewHolder$q */
    public class C18735q implements C26101g.d {
        public C18735q() {
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: b */
        public void mo54695b(String link) {
            C23366y.m93668b(NoteSubReplyViewHolder.this.f68142p, link);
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
    /* renamed from: com.chaoxing.mobile.note.views.NoteSubReplyViewHolder$r */
    public class C18736r implements ReplyItemImageLayout.InterfaceC18880c {

        /* renamed from: a */
        public final /* synthetic */ List f68193a;

        /* renamed from: b */
        public final /* synthetic */ CooperateNoteReply f68194b;

        /* renamed from: c */
        public final /* synthetic */ int f68195c;

        public C18736r(final List val$topicImages, final CooperateNoteReply val$reply, final int val$position) {
            this.f68193a = val$topicImages;
            this.f68194b = val$reply;
            this.f68195c = val$position;
        }

        @Override // com.chaoxing.mobile.note.widget.ReplyItemImageLayout.InterfaceC18880c
        /* renamed from: a */
        public void mo54697a(int offset) {
            NoteSubReplyViewHolder.this.m73987r(this.f68193a, offset);
        }

        @Override // com.chaoxing.mobile.note.widget.ReplyItemImageLayout.InterfaceC18880c
        /* renamed from: b */
        public void mo54698b(View view, TopicImage topicImage) {
            NoteSubReplyViewHolder.this.m73996q(this.f68194b, NoteSubReplyViewHolder.this.m73986p(this.f68194b.getParent_id()), view, topicImage, null, this.f68195c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public CooperateNoteReply m73986p(long parent_id) {
        InterfaceC14132d interfaceC14132d = this.f68136j;
        if (interfaceC14132d == null) {
            return null;
        }
        return interfaceC14132d.mo54324F7(parent_id);
    }

    /* renamed from: v */
    private void m73990v(CooperateNoteReply reply, int position) throws Resources.NotFoundException {
        this.f68135i.setVisibility(8);
        if (reply.getId() == this.f68144r) {
            this.f68128b.setBackgroundResource(C8207R.drawable.sub_reply_bg);
        } else {
            this.f68128b.setBackgroundResource(0);
        }
        this.f68128b.setOnClickListener(new ViewOnClickListenerC18728j(reply, position));
        this.f68131e.setVisibility(8);
        m73993C(reply);
        this.f68130d.setOnClickListener(new ViewOnClickListenerC18729k(reply, position));
        this.f68130d.setOnLongClickListener(new ViewOnLongClickListenerC18730l(reply, position));
        this.f68134h.setVisibility(8);
        m73992B(reply, position);
        m73989t(reply, position);
    }

    /* renamed from: A */
    public void m73991A(String searchContent) {
        this.f68137k = searchContent;
    }

    /* renamed from: B */
    public final void m73992B(CooperateNoteReply reply, int position) {
        this.f68132f.setVisibility(8);
        List<TopicImage> img_data = reply.getImg_data();
        if (img_data == null || img_data.isEmpty()) {
            return;
        }
        this.f68132f.setVisibility(0);
        this.f68132f.setData(img_data);
        this.f68132f.setOnClickAndLongClickListener(new C18736r(img_data, reply, position));
        this.f68132f.setOnClickListener(new ViewOnClickListenerC18719a(reply, position));
    }

    /* renamed from: C */
    public final void m73993C(CooperateNoteReply reply) {
        String replyToName;
        String str;
        String creater_name = reply.getCreater_name();
        if (C26117w.m106867s(creater_name)) {
            creater_name = "  ";
        }
        CooperateNoteReply replyTo = reply.getReplyTo();
        if (replyTo == null || reply.getCreaterPuid() == replyTo.getReplyToPuid()) {
            replyToName = "";
            str = "";
        } else {
            replyToName = replyTo.getReplyToName();
            if (C26117w.m106867s(replyToName)) {
                replyToName = "  ";
            }
            str = " " + this.f68142p.getString(C8207R.string.pcenter_letter_reply) + " ";
        }
        String str2 = creater_name + str + replyToName + ": " + reply.getContent() + "  ";
        String strM106920f = C26119y.m106920f(reply.getCreate_time());
        boolean z11 = System.currentTimeMillis() - reply.getCreate_time() <= 360000;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2 + strM106920f);
        spannableStringBuilder.setSpan(new C18733o(reply), 0, creater_name.length(), 17);
        spannableStringBuilder.setSpan(new C18734p(replyTo), (creater_name + str).length(), (creater_name + str + replyToName).length(), 17);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), 0, creater_name.length(), 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FF474747")), creater_name.length(), (creater_name + str).length(), 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), (creater_name + str).length(), (creater_name + str + replyToName + ": ").length(), 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FF474747")), (creater_name + str + replyToName + ": ").length(), str2.length(), 33);
        C23409j c23409j = new C23409j(this.f68142p);
        c23409j.m93936n(12.0f);
        if (z11) {
            c23409j.m93932j(Color.parseColor("#FFFF3333"));
        } else {
            c23409j.m93932j(Color.parseColor("#FF999999"));
        }
        c23409j.m93930h(strM106920f);
        c23409j.setBounds(0, 0, c23409j.getIntrinsicWidth(), c23409j.getIntrinsicHeight() + ((int) C6514d.m23592a(this.f68142p, 3.0f)));
        spannableStringBuilder.setSpan(new ImageSpan(this.f68142p, C33141a.m134557a(c23409j)), str2.length(), (str2 + strM106920f).length(), 17);
        SpannableStringBuilder spannableStringBuilderM106863o = C26117w.m106863o(spannableStringBuilder, this.f68137k, Color.parseColor("#FFFF0000"));
        C26101g.m106626d(spannableStringBuilderM106863o, new C18735q(), null);
        this.f68130d.setText(SmileUtils.getSmiledText(this.f68142p, spannableStringBuilderM106863o));
        this.f68130d.setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* renamed from: D */
    public void m73994D(UserAuth userAuth) {
        this.f68138l = userAuth;
    }

    /* renamed from: o */
    public void m73995o(CooperateNoteReply reply) {
        CustomerDialog customerDialog = new CustomerDialog(this.f68142p);
        customerDialog.m24858C(this.f68142p.getString(C8207R.string.note_delete_reply));
        customerDialog.m24862G(C8207R.string.comment_cancle, new DialogInterfaceOnClickListenerC18726h(customerDialog));
        customerDialog.m24867L(C25727R.string.common_delete, new DialogInterfaceOnClickListenerC18727i(reply));
        customerDialog.show();
    }

    /* renamed from: q */
    public void m73996q(CooperateNoteReply reply, CooperateNoteReply parentReply, View viewContent, final TopicImage topicImage, final View viewCover, int position) {
        CooperateNoteReply cooperateNoteReply;
        ReplyAuth replyAuth;
        ReplyAuth replyAuth2;
        View viewInflate = LayoutInflater.from(this.f68142p).inflate(C8207R.layout.pw_toolbar_5, (ViewGroup) null);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C8207R.id.llItems);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(this.f68142p.getResources().getColor(R.color.transparent)));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setOnDismissListener(new C18720b(viewCover));
        Button button = (Button) viewInflate.findViewById(C8207R.id.btn);
        button.setText(C8207R.string.topiclist_code_Copy);
        button.setOnClickListener(new ViewOnClickListenerC18721c(popupWindow, viewContent, reply, topicImage));
        UserAuth userAuth = this.f68138l;
        if (userAuth != null) {
            this.f68139m = userAuth.getReplyAuth();
            this.f68140n = this.f68138l.getOperationAuth();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(reply.getCreaterPuid());
        sb2.append("");
        boolean z11 = C26117w.m106852d(sb2.toString(), AccountManager.m97946E().m97969F().getPuid()) || ((replyAuth2 = this.f68139m) != null && replyAuth2.getDelete() == 1);
        if (C26117w.m106852d(reply.getCreaterPuid() + "", AccountManager.m97946E().m97969F().getPuid()) || ((replyAuth = this.f68139m) != null && replyAuth.getUpdate() == 1)) {
            View viewInflate2 = LayoutInflater.from(this.f68142p).inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
            Button button2 = (Button) viewInflate2.findViewById(C8207R.id.btn1);
            viewInflate2.findViewById(C8207R.id.show_divler);
            linearLayout.addView(viewInflate2);
            button2.setText(C8207R.string.topiclist_code_Edit);
            cooperateNoteReply = reply;
            button2.setOnClickListener(new ViewOnClickListenerC18722d(popupWindow, cooperateNoteReply, parentReply, position));
        } else {
            cooperateNoteReply = reply;
        }
        if (z11) {
            View viewInflate3 = LayoutInflater.from(this.f68142p).inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
            Button button3 = (Button) viewInflate3.findViewById(C8207R.id.btn1);
            viewInflate3.findViewById(C8207R.id.show_divler);
            linearLayout.addView(viewInflate3);
            button3.setText(C25727R.string.common_delete);
            button3.setOnClickListener(new ViewOnClickListenerC18723e(popupWindow, cooperateNoteReply));
        }
        if ((viewContent instanceof ImageView) || (viewContent instanceof AttachmentView)) {
            View viewInflate4 = LayoutInflater.from(this.f68142p).inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
            Button button4 = (Button) viewInflate4.findViewById(C8207R.id.btn1);
            linearLayout.addView(viewInflate4);
            button4.setText(this.f68142p.getString(C8207R.string.forward_shard));
            button4.setOnClickListener(new ViewOnClickListenerC18724f(popupWindow, viewContent, topicImage));
        }
        View viewInflate5 = LayoutInflater.from(this.f68142p).inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
        Button button5 = (Button) viewInflate5.findViewById(C8207R.id.btn1);
        button5.setText(this.f68142p.getString(C8207R.string.topic_Report));
        viewInflate5.findViewById(C8207R.id.show_divler);
        button5.setOnClickListener(new ViewOnClickListenerC18725g(popupWindow, cooperateNoteReply));
        if (!C26117w.m106852d(cooperateNoteReply.getCreaterPuid() + "", AccountManager.m97946E().m97969F().getPuid())) {
            linearLayout.addView(viewInflate5);
        }
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = viewInflate.getMeasuredWidth();
        int measuredHeight = viewInflate.getMeasuredHeight();
        Rect rect = new Rect();
        if (viewContent != null) {
            viewContent.getGlobalVisibleRect(rect);
            int width = C6515e.m23597b(C6515e.m23600e(this.f68142p)).getWidth();
            int iM23592a = (int) C6514d.m23592a(this.f68142p, 15.0f);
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
            InterfaceC14132d interfaceC14132d = this.f68136j;
            if (interfaceC14132d != null) {
                interfaceC14132d.mo54323F(popupWindow);
            }
        }
    }

    /* renamed from: u */
    public void m73997u(CooperateNoteReply cooperateNoteReply, int position) throws Resources.NotFoundException {
        this.f68141o = cooperateNoteReply;
        this.f68143q = position;
        m73990v(cooperateNoteReply, position);
    }

    /* renamed from: w */
    public void m73998w(OperationAuth mOperationAuth) {
        this.f68140n = mOperationAuth;
    }

    /* renamed from: x */
    public void m73999x(ReplyAuth replyAuth) {
        this.f68139m = replyAuth;
    }

    /* renamed from: y */
    public void m74000y(InterfaceC14132d replyListener) {
        this.f68136j = replyListener;
    }

    /* renamed from: z */
    public void m74001z(int replyMeId) {
        this.f68144r = replyMeId;
    }

    public NoteSubReplyViewHolder(@NonNull View itemView) {
        super(itemView);
        this.f68142p = itemView.getContext();
        this.f68127a = itemView.findViewById(C8207R.id.ll_sub);
        this.f68128b = itemView.findViewById(C8207R.id.rl_sub);
        this.f68129c = itemView.findViewById(C8207R.id.rlReply);
        this.f68130d = (TextView) itemView.findViewById(C8207R.id.tvReply);
        this.f68131e = itemView.findViewById(C8207R.id.viewCover);
        this.f68132f = (ReplyItemImageLayout) itemView.findViewById(C8207R.id.ll_ReplyImage);
        this.f68133g = (AttachmentViewLayout) itemView.findViewById(C8207R.id.attachmentLayout);
        this.f68134h = (TextView) itemView.findViewById(C8207R.id.tvReplyEditTip);
        this.f68135i = itemView.findViewById(C8207R.id.bottomline);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public void m73987r(List<TopicImage> imageUrlList, int offset) {
        for (TopicImage topicImage : imageUrlList) {
            PreviewConfig previewConfig = new PreviewConfig();
            previewConfig.setEdit(1);
            previewConfig.setShowOpt(1);
            topicImage.setConfig(previewConfig);
        }
        TopicImageViewerActivity.m60135G5(this.f68142p, new ArrayList(imageUrlList), offset, true);
    }

    /* renamed from: s */
    private void m73988s(SpannableStringBuilder ss2, List<AtToInfo> atToList) {
        int iIndexOf;
        for (AtToInfo atToInfo : atToList) {
            for (String str : atToInfo.getDisplayNames()) {
                int i11 = 0;
                while (i11 < ss2.length() && (iIndexOf = ss2.toString().indexOf(str, i11)) >= 0) {
                    ss2.setSpan(new C18731m(atToInfo), iIndexOf, str.length() + iIndexOf, 33);
                    int length = iIndexOf + str.length();
                    ss2.insert(length, "\u200b");
                    i11 = length + 1;
                }
            }
        }
    }

    /* renamed from: t */
    private void m73989t(CooperateNoteReply reply, int position) throws Resources.NotFoundException {
        if (reply.getAttachment() != null && !reply.getAttachment().isEmpty()) {
            List<Attachment> attachment = reply.getAttachment();
            this.f68133g.setShowTailView(false);
            this.f68133g.setAttachmentList(attachment);
            this.f68133g.setOnItemLongClickListener(new C18732n(reply, position));
            this.f68133g.setVisibility(0);
            return;
        }
        this.f68133g.setVisibility(8);
    }
}
