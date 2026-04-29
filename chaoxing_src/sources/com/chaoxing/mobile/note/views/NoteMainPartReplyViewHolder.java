package com.chaoxing.mobile.note.views;

import android.R;
import android.content.ClipData;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import bi.C2979d;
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
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.C24207u;
import com.fanzhou.C25727R;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.util.C26101g;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;
import p540e9.C32778a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteMainPartReplyViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: M */
    public static final long f68033M = 360000;

    /* renamed from: A */
    public AttachmentViewLayout f68034A;

    /* renamed from: B */
    public TextView f68035B;

    /* renamed from: C */
    public View f68036C;

    /* renamed from: D */
    public TextView f68037D;

    /* renamed from: E */
    public CooperateNoteReply f68038E;

    /* renamed from: F */
    public Context f68039F;

    /* renamed from: G */
    public String f68040G;

    /* renamed from: H */
    public UserAuth f68041H;

    /* renamed from: I */
    public ReplyAuth f68042I;

    /* renamed from: J */
    public OperationAuth f68043J;

    /* renamed from: K */
    public int f68044K;

    /* renamed from: L */
    public InterfaceC14132d f68045L;

    /* renamed from: a */
    public View f68046a;

    /* renamed from: b */
    public View f68047b;

    /* renamed from: c */
    public CircleImageView f68048c;

    /* renamed from: d */
    public View f68049d;

    /* renamed from: e */
    public TextView f68050e;

    /* renamed from: f */
    public TextView f68051f;

    /* renamed from: g */
    public Button f68052g;

    /* renamed from: h */
    public TextView f68053h;

    /* renamed from: i */
    public TextView f68054i;

    /* renamed from: j */
    public View f68055j;

    /* renamed from: k */
    public TextView f68056k;

    /* renamed from: l */
    public RelativeLayout f68057l;

    /* renamed from: m */
    public TextView f68058m;

    /* renamed from: n */
    public TextView f68059n;

    /* renamed from: o */
    public View f68060o;

    /* renamed from: p */
    public View f68061p;

    /* renamed from: q */
    public ImageView f68062q;

    /* renamed from: r */
    public TextView f68063r;

    /* renamed from: s */
    public TextView f68064s;

    /* renamed from: t */
    public TextView f68065t;

    /* renamed from: u */
    public TextView f68066u;

    /* renamed from: v */
    public View f68067v;

    /* renamed from: w */
    public View f68068w;

    /* renamed from: x */
    public ReplyItemView f68069x;

    /* renamed from: y */
    public View f68070y;

    /* renamed from: z */
    public ReplyItemImageLayout f68071z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.views.NoteMainPartReplyViewHolder$a */
    public class C18695a implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ CooperateNoteReply f68072a;

        public C18695a(final CooperateNoteReply val$reply) {
            this.f68072a = val$reply;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean friends) {
            if (!friends.booleanValue()) {
                NoteMainPartReplyViewHolder.this.m73970N(this.f68072a);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.views.NoteMainPartReplyViewHolder$b */
    public class C18696b implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ CooperateNoteReply f68074a;

        public C18696b(final CooperateNoteReply val$reply) {
            this.f68074a = val$reply;
        }

        /* renamed from: a */
        public Boolean m73980a() {
            int i11;
            NBSRunnableInstrumentation.preRunMethod(this);
            boolean zM98822j0 = C24207u.m98746M(NoteMainPartReplyViewHolder.this.f68039F).m98822j0(this.f68074a.getCreaterPuid() + "");
            CooperateNoteReply cooperateNoteReply = this.f68074a;
            if (zM98822j0) {
                i11 = 2;
            } else {
                i11 = 1;
            }
            cooperateNoteReply.setAttentionStatus(i11);
            Boolean boolValueOf = Boolean.valueOf(zM98822j0);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM73980a = m73980a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM73980a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.views.NoteMainPartReplyViewHolder$c */
    public class ViewOnClickListenerC18697c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CooperateNoteReply f68076a;

        public ViewOnClickListenerC18697c(final CooperateNoteReply val$reply) {
            this.f68076a = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NoteMainPartReplyViewHolder.this.f68045L != null) {
                NoteMainPartReplyViewHolder.this.f68045L.mo54337f4(this.f68076a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.views.NoteMainPartReplyViewHolder$d */
    public class ViewOnClickListenerC18698d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CooperateNoteReply f68078a;

        /* renamed from: b */
        public final /* synthetic */ int f68079b;

        public ViewOnClickListenerC18698d(final CooperateNoteReply val$reply, final int val$position) {
            this.f68078a = val$reply;
            this.f68079b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NoteMainPartReplyViewHolder.this.f68045L != null) {
                NoteMainPartReplyViewHolder.this.f68045L.mo54330T4(this.f68078a, this.f68079b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.views.NoteMainPartReplyViewHolder$e */
    public class ViewOnLongClickListenerC18699e implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ CooperateNoteReply f68081a;

        /* renamed from: b */
        public final /* synthetic */ int f68082b;

        public ViewOnLongClickListenerC18699e(final CooperateNoteReply val$reply, final int val$position) {
            this.f68081a = val$reply;
            this.f68082b = val$position;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            NoteMainPartReplyViewHolder noteMainPartReplyViewHolder = NoteMainPartReplyViewHolder.this;
            noteMainPartReplyViewHolder.m73973t(this.f68081a, null, noteMainPartReplyViewHolder.f68037D, null, NoteMainPartReplyViewHolder.this.f68070y, this.f68082b);
            v11.setTag(C25727R.id.tag_on_long_clicked, Boolean.TRUE);
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.views.NoteMainPartReplyViewHolder$f */
    public class C18700f implements PopupWindow.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ View f68084a;

        public C18700f(final View val$viewCover) {
            this.f68084a = val$viewCover;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            View view = this.f68084a;
            if (view != null) {
                view.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.views.NoteMainPartReplyViewHolder$g */
    public class ViewOnClickListenerC18701g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ View f68086a;

        /* renamed from: b */
        public final /* synthetic */ CooperateNoteReply f68087b;

        /* renamed from: c */
        public final /* synthetic */ TopicImage f68088c;

        public ViewOnClickListenerC18701g(final View val$viewContent, final CooperateNoteReply val$reply, final TopicImage val$topicImage) {
            this.f68086a = val$viewContent;
            this.f68087b = val$reply;
            this.f68088c = val$topicImage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            View view = this.f68086a;
            if (view instanceof TextView) {
                C32778a.m133243c(NoteMainPartReplyViewHolder.this.f68039F).m133251i(ClipData.newPlainText(null, this.f68087b.getContent()));
                C6518a.m23605j(NoteMainPartReplyViewHolder.this.f68039F, C8207R.string.copy_success_tip).m23623s();
            } else if (view instanceof ImageView) {
                if (this.f68088c != null) {
                    C17351f.m67371g(NoteMainPartReplyViewHolder.this.f68039F, this.f68088c.getImgUrl());
                }
            } else if (view instanceof AttachmentView) {
                C17351f.m67369e(NoteMainPartReplyViewHolder.this.f68039F, ((AttachmentView) this.f68086a).getAttachment());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.views.NoteMainPartReplyViewHolder$h */
    public class ViewOnClickListenerC18702h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CooperateNoteReply f68090a;

        /* renamed from: b */
        public final /* synthetic */ CooperateNoteReply f68091b;

        /* renamed from: c */
        public final /* synthetic */ int f68092c;

        public ViewOnClickListenerC18702h(final CooperateNoteReply val$reply, final CooperateNoteReply val$parentReply, final int val$position) {
            this.f68090a = val$reply;
            this.f68091b = val$parentReply;
            this.f68092c = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NoteMainPartReplyViewHolder.this.f68045L != null) {
                NoteMainPartReplyViewHolder.this.f68045L.mo54331U6(this.f68090a, this.f68091b, this.f68092c);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.views.NoteMainPartReplyViewHolder$i */
    public class ViewOnClickListenerC18703i implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CooperateNoteReply f68094a;

        public ViewOnClickListenerC18703i(final CooperateNoteReply val$reply) {
            this.f68094a = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NoteMainPartReplyViewHolder.this.f68045L != null) {
                NoteMainPartReplyViewHolder.this.f68045L.mo54338f7(this.f68094a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.views.NoteMainPartReplyViewHolder$j */
    public class ViewOnClickListenerC18704j implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CooperateNoteReply f68096a;

        public ViewOnClickListenerC18704j(final CooperateNoteReply val$reply) {
            this.f68096a = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NoteMainPartReplyViewHolder.this.m73971r(this.f68096a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.views.NoteMainPartReplyViewHolder$k */
    public class ViewOnClickListenerC18705k implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CooperateNoteReply f68098a;

        public ViewOnClickListenerC18705k(final CooperateNoteReply val$item) {
            this.f68098a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NoteMainPartReplyViewHolder.this.f68045L != null) {
                NoteMainPartReplyViewHolder.this.f68045L.mo54339l("", this.f68098a.getCreaterPuid() + "");
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.views.NoteMainPartReplyViewHolder$l */
    public class ViewOnClickListenerC18706l implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ View f68100a;

        /* renamed from: b */
        public final /* synthetic */ TopicImage f68101b;

        public ViewOnClickListenerC18706l(final View val$viewContent, final TopicImage val$topicImage) {
            this.f68100a = val$viewContent;
            this.f68101b = val$topicImage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            View view = this.f68100a;
            if (view instanceof ImageView) {
                C17351f.m67382r(NoteMainPartReplyViewHolder.this.f68039F, this.f68101b);
            } else if (view instanceof AttachmentView) {
                C17351f.m67373i(NoteMainPartReplyViewHolder.this.f68039F, ((AttachmentView) this.f68100a).getAttachment());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.views.NoteMainPartReplyViewHolder$m */
    public class ViewOnClickListenerC18707m implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CooperateNoteReply f68103a;

        public ViewOnClickListenerC18707m(final CooperateNoteReply val$reply) {
            this.f68103a = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NoteMainPartReplyViewHolder.this.f68045L != null) {
                NoteMainPartReplyViewHolder.this.f68045L.mo54327M6(this.f68103a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.views.NoteMainPartReplyViewHolder$n */
    public class DialogInterfaceOnClickListenerC18708n implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f68105a;

        public DialogInterfaceOnClickListenerC18708n(final CustomerDialog val$cd) {
            this.f68105a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f68105a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.views.NoteMainPartReplyViewHolder$o */
    public class DialogInterfaceOnClickListenerC18709o implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CooperateNoteReply f68107a;

        public DialogInterfaceOnClickListenerC18709o(final CooperateNoteReply val$reply) {
            this.f68107a = val$reply;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (NoteMainPartReplyViewHolder.this.f68045L != null) {
                NoteMainPartReplyViewHolder.this.f68045L.mo54334Y3(this.f68107a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.views.NoteMainPartReplyViewHolder$p */
    public class C18710p implements C26101g.d {
        public C18710p() {
        }

        @Override // com.fanzhou.util.C26101g.d
        /* renamed from: b */
        public void mo54695b(String link) {
            if (NoteMainPartReplyViewHolder.this.f68037D.getTag(C25727R.id.tag_on_long_clicked) == null) {
                C23366y.m93668b(NoteMainPartReplyViewHolder.this.f68039F, link);
            }
            NoteMainPartReplyViewHolder.this.f68037D.setTag(C25727R.id.tag_on_long_clicked, null);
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
    /* renamed from: com.chaoxing.mobile.note.views.NoteMainPartReplyViewHolder$q */
    public class ViewOnClickListenerC18711q implements View.OnClickListener {
        public ViewOnClickListenerC18711q() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NoteMainPartReplyViewHolder.this.f68045L != null) {
                NoteMainPartReplyViewHolder.this.f68045L.mo54330T4(NoteMainPartReplyViewHolder.this.f68038E, NoteMainPartReplyViewHolder.this.f68044K);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.views.NoteMainPartReplyViewHolder$r */
    public class ViewOnClickListenerC18712r implements View.OnClickListener {
        public ViewOnClickListenerC18712r() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NoteMainPartReplyViewHolder.this.f68045L != null) {
                NoteMainPartReplyViewHolder.this.f68045L.mo54330T4(NoteMainPartReplyViewHolder.this.f68038E, NoteMainPartReplyViewHolder.this.f68044K);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.views.NoteMainPartReplyViewHolder$s */
    public class ViewOnClickListenerC18713s implements View.OnClickListener {
        public ViewOnClickListenerC18713s() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NoteMainPartReplyViewHolder.this.f68045L != null) {
                NoteMainPartReplyViewHolder.this.f68045L.mo54330T4(NoteMainPartReplyViewHolder.this.f68038E, NoteMainPartReplyViewHolder.this.f68044K);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.views.NoteMainPartReplyViewHolder$t */
    public class ViewOnClickListenerC18714t implements View.OnClickListener {
        public ViewOnClickListenerC18714t() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NoteMainPartReplyViewHolder.this.f68045L != null) {
                NoteMainPartReplyViewHolder.this.f68045L.mo54330T4(NoteMainPartReplyViewHolder.this.f68038E, NoteMainPartReplyViewHolder.this.f68044K);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.views.NoteMainPartReplyViewHolder$u */
    public class C18715u implements AttachmentViewLayout.InterfaceC8393h {

        /* renamed from: a */
        public final /* synthetic */ CooperateNoteReply f68114a;

        /* renamed from: b */
        public final /* synthetic */ int f68115b;

        public C18715u(final CooperateNoteReply val$reply, final int val$position) {
            this.f68114a = val$reply;
            this.f68115b = val$position;
        }

        @Override // com.chaoxing.mobile.attachment.view.AttachmentViewLayout.InterfaceC8393h
        /* renamed from: a */
        public boolean mo31954a(boolean supported, AttachmentView attachmentView) {
            NoteMainPartReplyViewHolder.this.m73973t(this.f68114a, null, attachmentView, null, null, this.f68115b);
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.views.NoteMainPartReplyViewHolder$v */
    public class ViewOnClickListenerC18716v implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CooperateNoteReply f68117a;

        /* renamed from: b */
        public final /* synthetic */ int f68118b;

        public ViewOnClickListenerC18716v(final CooperateNoteReply val$reply, final int val$position) {
            this.f68117a = val$reply;
            this.f68118b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NoteMainPartReplyViewHolder.this.f68045L != null) {
                NoteMainPartReplyViewHolder.this.f68045L.mo54330T4(this.f68117a, this.f68118b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.views.NoteMainPartReplyViewHolder$w */
    public class C18717w implements ReplyItemImageLayout.InterfaceC18880c {

        /* renamed from: a */
        public final /* synthetic */ List f68120a;

        /* renamed from: b */
        public final /* synthetic */ CooperateNoteReply f68121b;

        /* renamed from: c */
        public final /* synthetic */ int f68122c;

        public C18717w(final List val$topicImages, final CooperateNoteReply val$reply, final int val$position) {
            this.f68120a = val$topicImages;
            this.f68121b = val$reply;
            this.f68122c = val$position;
        }

        @Override // com.chaoxing.mobile.note.widget.ReplyItemImageLayout.InterfaceC18880c
        /* renamed from: a */
        public void mo54697a(int offset) {
            NoteMainPartReplyViewHolder.this.m73957u(this.f68120a, offset);
        }

        @Override // com.chaoxing.mobile.note.widget.ReplyItemImageLayout.InterfaceC18880c
        /* renamed from: b */
        public void mo54698b(View view, TopicImage topicImage) {
            NoteMainPartReplyViewHolder.this.m73973t(this.f68121b, null, view, topicImage, null, this.f68122c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.views.NoteMainPartReplyViewHolder$x */
    public class ViewOnClickListenerC18718x implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CooperateNoteReply f68124a;

        public ViewOnClickListenerC18718x(final CooperateNoteReply val$reply) {
            this.f68124a = val$reply;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NoteMainPartReplyViewHolder.this.f68045L != null) {
                NoteMainPartReplyViewHolder.this.f68045L.mo54333W4(this.f68124a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: B */
    private void m73948B() {
        this.itemView.setOnClickListener(new ViewOnClickListenerC18711q());
        this.f68066u.setOnClickListener(new ViewOnClickListenerC18712r());
        this.f68067v.setOnClickListener(new ViewOnClickListenerC18713s());
        this.f68047b.setOnClickListener(new ViewOnClickListenerC18714t());
    }

    /* renamed from: A */
    public final void m73958A(CooperateNoteReply reply) {
        this.f68052g.setVisibility(8);
        if (C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), reply.getCreaterPuid() + "")) {
            return;
        }
        m73972s(reply);
    }

    /* renamed from: D */
    public void m73960D(ReplyAuth replyAuth) {
        this.f68042I = replyAuth;
    }

    /* renamed from: F */
    public void m73962F(InterfaceC14132d replyListener) {
        this.f68045L = replyListener;
    }

    /* renamed from: G */
    public final void m73963G(CooperateNoteReply reply, int position) {
        this.f68069x.setTopicReply(reply);
        if (C26117w.m106865q(reply.getContent())) {
            this.f68037D.setVisibility(8);
            this.f68037D.setText("");
            this.f68037D.setOnClickListener(null);
            this.f68037D.setOnLongClickListener(null);
            return;
        }
        try {
            m73964H(reply);
            this.f68037D.setOnClickListener(new ViewOnClickListenerC18698d(reply, position));
            this.f68037D.setOnLongClickListener(new ViewOnLongClickListenerC18699e(reply, position));
            this.f68037D.setVisibility(0);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: I */
    public final void m73965I(CooperateNoteReply reply) {
        this.f68059n.setText(C26119y.m106920f(reply.getCreate_time()));
        if (System.currentTimeMillis() - reply.getCreate_time() > 360000) {
            this.f68059n.setTextColor(Color.parseColor("#FF999999"));
        } else {
            this.f68059n.setTextColor(Color.parseColor("#FFFF3333"));
        }
    }

    /* renamed from: J */
    public void m73966J(int margin) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f68057l.getLayoutParams();
        int iM23592a = (int) C6514d.m23592a(this.f68039F, margin);
        if (marginLayoutParams == null) {
            marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        }
        this.f68056k.setPadding(0, 0, iM23592a, 0);
        marginLayoutParams.leftMargin = -iM23592a;
        this.f68057l.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: K */
    public void m73967K(CooperateNoteReply topicReply) {
        this.f68053h.setVisibility(topicReply.getTop() == 1 ? 0 : 8);
    }

    /* renamed from: L */
    public void m73968L(UserAuth userAuth) {
        this.f68041H = userAuth;
    }

    /* renamed from: M */
    public void m73969M(OperationAuth mOperationAuth) {
        this.f68043J = mOperationAuth;
    }

    /* renamed from: N */
    public final void m73970N(CooperateNoteReply reply) {
        this.f68052g.setVisibility(0);
        this.f68052g.setOnClickListener(new ViewOnClickListenerC18697c(reply));
    }

    /* renamed from: r */
    public void m73971r(final CooperateNoteReply reply) {
        CustomerDialog customerDialog = new CustomerDialog(this.f68039F);
        customerDialog.m24858C(this.f68039F.getString(C8207R.string.note_delete_reply));
        customerDialog.m24862G(C8207R.string.comment_cancle, new DialogInterfaceOnClickListenerC18708n(customerDialog));
        customerDialog.m24867L(C25727R.string.common_delete, new DialogInterfaceOnClickListenerC18709o(reply));
        customerDialog.show();
    }

    /* renamed from: t */
    public void m73973t(CooperateNoteReply reply, CooperateNoteReply parentReply, View viewContent, TopicImage topicImage, final View viewCover, int position) {
        ReplyAuth replyAuth;
        ReplyAuth replyAuth2;
        UserAuth userAuth = this.f68041H;
        if (userAuth != null) {
            this.f68042I = userAuth.getReplyAuth();
            this.f68043J = this.f68041H.getOperationAuth();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(reply.getCreaterPuid());
        sb2.append("");
        boolean z11 = C26117w.m106852d(sb2.toString(), AccountManager.m97946E().m97969F().getPuid()) || ((replyAuth2 = this.f68042I) != null && replyAuth2.getDelete() == 1);
        StringBuilder sb3 = new StringBuilder();
        sb3.append(reply.getCreaterPuid());
        sb3.append("");
        boolean z12 = C26117w.m106852d(sb3.toString(), AccountManager.m97946E().m97969F().getPuid()) || ((replyAuth = this.f68042I) != null && replyAuth.getUpdate() == 1);
        ReplyAuth replyAuth3 = this.f68042I;
        if (replyAuth3 != null) {
            replyAuth3.getTopSet();
            this.f68042I.getChoiceSet();
        }
        boolean z13 = (viewContent instanceof ImageView) || (viewContent instanceof AttachmentView);
        C10217h c10217h = new C10217h(this.f68039F);
        c10217h.setBackgroundDrawable(new ColorDrawable(this.f68039F.getResources().getColor(R.color.transparent)));
        c10217h.setOutsideTouchable(true);
        c10217h.setOnDismissListener(new C18700f(viewCover));
        c10217h.m39036c(C8207R.string.topiclist_code_Copy, new ViewOnClickListenerC18701g(viewContent, reply, topicImage));
        if (z12) {
            c10217h.m39036c(C8207R.string.topiclist_code_Edit, new ViewOnClickListenerC18702h(reply, parentReply, position));
        }
        if (z11) {
            c10217h.m39036c(C25727R.string.common_delete, new ViewOnClickListenerC18704j(reply));
        }
        if (z13) {
            c10217h.m39036c(C8207R.string.forward_shard, new ViewOnClickListenerC18706l(viewContent, topicImage));
        }
        if (!C26117w.m106852d(reply.getCreaterPuid() + "", AccountManager.m97946E().m97969F().getPuid())) {
            c10217h.m39036c(C8207R.string.topic_Report, new ViewOnClickListenerC18707m(reply));
        }
        c10217h.m39046m();
        if (viewCover != null) {
            viewCover.setVisibility(0);
        }
        c10217h.m39044k(viewContent, false);
        C6778g.m24682d().m24684b(c10217h);
        InterfaceC14132d interfaceC14132d = this.f68045L;
        if (interfaceC14132d != null) {
            interfaceC14132d.mo54323F(c10217h);
        }
    }

    /* renamed from: w */
    public void m73975w(int visible) {
        this.f68036C.setVisibility(visible);
    }

    /* renamed from: x */
    public final void m73976x(CooperateNoteReply item) {
        this.f68054i.setVisibility(8);
    }

    /* renamed from: y */
    public void m73977y(CooperateNoteReply cooperateNoteReply, int position) throws Resources.NotFoundException {
        this.f68038E = cooperateNoteReply;
        this.f68044K = position;
        m73978z(cooperateNoteReply, position);
    }

    /* renamed from: z */
    public final void m73978z(CooperateNoteReply item, int position) throws Resources.NotFoundException {
        String strM98815b0;
        this.f68046a.setVisibility(8);
        this.f68036C.setVisibility(8);
        C26119y.m106942q(this.f68039F, ImageUrlBuilder.m98169l(item.getPhoto()).m98180k(120).m98171b(), this.f68048c, C25727R.drawable.icon_user_head_portrait);
        this.f68048c.setOnClickListener(new ViewOnClickListenerC18705k(item));
        if (item.getCreaterPuid() != 0) {
            strM98815b0 = C24207u.m98746M(this.f68039F).m98813Z(item.getCreaterPuid() + "", item.getCreater_name());
        } else {
            strM98815b0 = C24207u.m98746M(this.f68039F).m98815b0("", item.getCreater_name());
        }
        this.f68050e.setText(strM98815b0);
        this.f68056k.setVisibility(8);
        m73966J(0);
        m73958A(item);
        this.f68058m.setText(item.getFloor());
        this.f68058m.setVisibility(8);
        m73965I(item);
        m73959C(item);
        m73963G(item, position);
        m73961E(item, position);
        this.f68035B.setVisibility(8);
        this.f68035B.setText("");
        this.f68070y.setVisibility(8);
        m73967K(item);
        m73976x(item);
        m73974v(item, position);
        m73948B();
    }

    public NoteMainPartReplyViewHolder(@NonNull View itemView) {
        super(itemView);
        this.f68039F = itemView.getContext();
        this.f68046a = itemView.findViewById(C8207R.id.topline);
        this.f68047b = itemView.findViewById(C8207R.id.rlReplyHeader);
        this.f68048c = (CircleImageView) itemView.findViewById(C8207R.id.ivAvatar);
        this.f68049d = itemView.findViewById(C8207R.id.rlTop);
        this.f68050e = (TextView) itemView.findViewById(C8207R.id.tvAuthor);
        this.f68051f = (TextView) itemView.findViewById(C8207R.id.tvMemberTag);
        this.f68052g = (Button) itemView.findViewById(C8207R.id.btnFriends);
        this.f68053h = (TextView) itemView.findViewById(C8207R.id.tvTopTag);
        this.f68054i = (TextView) itemView.findViewById(C8207R.id.tvChoiceTag);
        this.f68055j = itemView.findViewById(C8207R.id.rlBottom);
        this.f68056k = (TextView) itemView.findViewById(C8207R.id.tvOrganization);
        this.f68057l = (RelativeLayout) itemView.findViewById(C8207R.id.rlTag);
        this.f68058m = (TextView) itemView.findViewById(C8207R.id.tvFloor);
        this.f68059n = (TextView) itemView.findViewById(C8207R.id.tvReplyTime);
        this.f68060o = itemView.findViewById(C8207R.id.rlRight);
        this.f68061p = itemView.findViewById(C8207R.id.ll_screen);
        this.f68062q = (ImageView) itemView.findViewById(C8207R.id.iv_screen);
        this.f68063r = (TextView) itemView.findViewById(C8207R.id.tv_screen);
        this.f68064s = (TextView) itemView.findViewById(C8207R.id.ivMark);
        this.f68065t = (TextView) itemView.findViewById(C8207R.id.btnPraise);
        this.f68066u = (TextView) itemView.findViewById(C8207R.id.btnReply);
        this.f68067v = itemView.findViewById(C8207R.id.rlReply);
        this.f68068w = itemView.findViewById(C8207R.id.rlReplyContent);
        this.f68069x = (ReplyItemView) itemView.findViewById(C8207R.id.vReplyContent);
        this.f68037D = (TextView) itemView.findViewById(C8207R.id.tvReplyContent);
        this.f68070y = itemView.findViewById(C8207R.id.viewCover);
        this.f68071z = (ReplyItemImageLayout) itemView.findViewById(C8207R.id.ll_ReplyImage);
        this.f68034A = (AttachmentViewLayout) itemView.findViewById(C8207R.id.attachmentLayout);
        this.f68035B = (TextView) itemView.findViewById(C8207R.id.tvReplyEditTip);
        this.f68036C = itemView.findViewById(C8207R.id.bottomline);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public void m73957u(List<TopicImage> imageUrlList, int offset) {
        for (TopicImage topicImage : imageUrlList) {
            PreviewConfig previewConfig = new PreviewConfig();
            previewConfig.setEdit(1);
            previewConfig.setShowOpt(1);
            topicImage.setConfig(previewConfig);
        }
        TopicImageViewerActivity.m60135G5(this.f68039F, new ArrayList(imageUrlList), offset, true);
    }

    /* renamed from: C */
    public final void m73959C(CooperateNoteReply reply) {
        if (reply.getIsPraise() == 0) {
            this.f68065t.setCompoundDrawablesWithIntrinsicBounds(this.f68039F.getResources().getDrawable(C8207R.drawable.ic_do_praise_null_new), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            this.f68065t.setCompoundDrawablesWithIntrinsicBounds(this.f68039F.getResources().getDrawable(C8207R.drawable.ic_group_do_praised_new), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        if (reply.getPraiseCount() <= 0) {
            this.f68065t.setText("");
        } else {
            this.f68065t.setText(C2979d.m4410a(reply.getPraiseCount()));
        }
        this.f68065t.setOnClickListener(new ViewOnClickListenerC18718x(reply));
    }

    /* renamed from: E */
    public final void m73961E(CooperateNoteReply reply, int position) {
        List<TopicImage> img_data = reply.getImg_data();
        if (img_data != null && !img_data.isEmpty()) {
            this.f68071z.setVisibility(0);
            this.f68071z.setData(img_data);
            this.f68071z.setOnClickListener(new ViewOnClickListenerC18716v(reply, position));
            this.f68071z.setOnClickAndLongClickListener(new C18717w(img_data, reply, position));
            return;
        }
        this.f68071z.setVisibility(8);
    }

    /* renamed from: H */
    public final void m73964H(CooperateNoteReply reply) {
        if (reply.getContent() == null) {
            reply.setContent("");
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(reply.getContent());
        C26117w.m106863o(spannableStringBuilder, this.f68040G, Color.parseColor("#FFFF0000"));
        C26101g.m106626d(spannableStringBuilder, new C18710p(), null);
        Spannable smiledText = SmileUtils.getSmiledText(this.f68039F, spannableStringBuilder);
        this.f68037D.setMovementMethod(LinkMovementMethod.getInstance());
        this.f68037D.setText(smiledText);
    }

    /* renamed from: s */
    public final void m73972s(CooperateNoteReply reply) {
        C40496a.m164886b().mo31222a(new C18696b(reply)).mo31205b(new C18695a(reply));
    }

    /* renamed from: v */
    public final void m73974v(CooperateNoteReply reply, int position) throws Resources.NotFoundException {
        if (reply.getAttachment() != null && !reply.getAttachment().isEmpty()) {
            List<Attachment> attachment = reply.getAttachment();
            this.f68034A.setShowTailView(false);
            this.f68034A.setAttachmentList(attachment);
            this.f68034A.setOnItemLongClickListener(new C18715u(reply, position));
            this.f68034A.setVisibility(0);
            return;
        }
        this.f68034A.setVisibility(8);
    }
}
