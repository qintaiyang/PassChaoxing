package com.chaoxing.mobile.note.widget;

import android.R;
import android.content.ClipData;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bi.C2979d;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.view.AttachmentViewLayout;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.OperationAuth;
import com.chaoxing.mobile.group.PraiseUser;
import com.chaoxing.mobile.group.UserAuth;
import com.chaoxing.mobile.mobileoa.approval.C17202j;
import com.chaoxing.mobile.note.C17328d;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.note.ContentItems;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.NoteText;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.p238ui.NotePraiseUserFragment;
import com.chaoxing.mobile.note.p238ui.NoteReaderFragment;
import com.chaoxing.mobile.util.C22789q0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24207u;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import l30.C37317b;
import ml.C37777n;
import p1135yv.C41774a;
import p1135yv.C41778e;
import p540e9.C32778a;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewNoteBody extends RelativeLayout implements View.OnClickListener {

    /* renamed from: A */
    public TextView f69330A;

    /* renamed from: B */
    public TextView f69331B;

    /* renamed from: C */
    public View f69332C;

    /* renamed from: D */
    public Button f69333D;

    /* renamed from: E */
    public TextView f69334E;

    /* renamed from: F */
    public TextView f69335F;

    /* renamed from: G */
    public boolean f69336G;

    /* renamed from: H */
    public Button f69337H;

    /* renamed from: I */
    public TextView f69338I;

    /* renamed from: J */
    public TextView f69339J;

    /* renamed from: K */
    public C24207u f69340K;

    /* renamed from: L */
    public TextView f69341L;

    /* renamed from: M */
    public LinearLayout f69342M;

    /* renamed from: N */
    public boolean f69343N;

    /* renamed from: a */
    public Context f69344a;

    /* renamed from: b */
    public View f69345b;

    /* renamed from: c */
    public CircleImageView f69346c;

    /* renamed from: d */
    public TextView f69347d;

    /* renamed from: e */
    public TextView f69348e;

    /* renamed from: f */
    public TextView f69349f;

    /* renamed from: g */
    public TextView f69350g;

    /* renamed from: h */
    public ContentView f69351h;

    /* renamed from: i */
    public RelativeLayout f69352i;

    /* renamed from: j */
    public TextView f69353j;

    /* renamed from: k */
    public LayoutInflater f69354k;

    /* renamed from: l */
    public C25836a f69355l;

    /* renamed from: m */
    public InterfaceC18969u f69356m;

    /* renamed from: n */
    public C41778e f69357n;

    /* renamed from: o */
    public C41774a f69358o;

    /* renamed from: p */
    public NoteInfo f69359p;

    /* renamed from: q */
    public Note f69360q;

    /* renamed from: r */
    public OperationAuth f69361r;

    /* renamed from: s */
    public TextView f69362s;

    /* renamed from: t */
    public AttachmentViewLayout f69363t;

    /* renamed from: u */
    public Button f69364u;

    /* renamed from: v */
    public TextView f69365v;

    /* renamed from: w */
    public C17337i f69366w;

    /* renamed from: x */
    public C17328d f69367x;

    /* renamed from: y */
    public boolean f69368y;

    /* renamed from: z */
    public int f69369z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ViewNoteBody$a */
    public class ViewOnClickListenerC18949a implements View.OnClickListener {
        public ViewOnClickListenerC18949a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC18969u interfaceC18969u = ViewNoteBody.this.f69356m;
            if (interfaceC18969u != null) {
                interfaceC18969u.mo71871g();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.ViewNoteBody$b */
    public class C18950b implements PopupWindow.OnDismissListener {
        public C18950b() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            ViewNoteBody.this.f69350g.setBackgroundColor(-1);
            ViewNoteBody.this.f69351h.setBackgroundColor(-1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ViewNoteBody$c */
    public class ViewOnClickListenerC18951c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f69372a;

        public ViewOnClickListenerC18951c(final PopupWindow val$pw) {
            this.f69372a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f69372a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f69372a.dismiss();
            }
            ViewNoteBody.this.m74612k();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ViewNoteBody$d */
    public class ViewOnClickListenerC18952d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f69374a;

        public ViewOnClickListenerC18952d(final PopupWindow val$pw) {
            this.f69374a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f69374a.dismiss();
            ViewNoteBody viewNoteBody = ViewNoteBody.this;
            InterfaceC18969u interfaceC18969u = viewNoteBody.f69356m;
            if (interfaceC18969u != null) {
                interfaceC18969u.mo71873i(viewNoteBody.f69359p);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.ViewNoteBody$e */
    public class C18953e implements PopupWindow.OnDismissListener {
        public C18953e() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            ViewNoteBody.this.f69350g.setBackgroundColor(-1);
            ViewNoteBody.this.f69351h.setBackgroundColor(-1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ViewNoteBody$f */
    public class ViewOnClickListenerC18954f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f69377a;

        public ViewOnClickListenerC18954f(final PopupWindow val$pw) {
            this.f69377a = val$pw;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f69377a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f69377a.dismiss();
            }
            ViewNoteBody.this.m74613l();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ViewNoteBody$g */
    public class ViewOnClickListenerC18955g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f69379a;

        public ViewOnClickListenerC18955g(final NoteInfo val$note) {
            this.f69379a = val$note;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f69379a.getClickPraise() != 1) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("noteId", this.f69379a.getCid());
            bundle.putInt(C37777n.f139416o, this.f69379a.getPraise_count());
            bundle.putString("s_PraiseUserCount", this.f69379a.getS_praisecount());
            C8107h.m31046a(ViewNoteBody.this.f69344a, NotePraiseUserFragment.class, bundle);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ViewNoteBody$h */
    public class ViewOnClickListenerC18956h implements View.OnClickListener {
        public ViewOnClickListenerC18956h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC18969u interfaceC18969u = ViewNoteBody.this.f69356m;
            if (interfaceC18969u != null) {
                interfaceC18969u.mo71869e();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.ViewNoteBody$i */
    public class C18957i extends C22789q0.b {
        public C18957i() {
        }

        @Override // com.chaoxing.mobile.util.C22789q0.b
        /* renamed from: d */
        public void mo38480d(String url) {
            ViewNoteBody.this.f69336G = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ViewNoteBody$j */
    public class ViewOnClickListenerC18958j implements View.OnClickListener {
        public ViewOnClickListenerC18958j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ViewNoteBody.this.f69359p.getCanClickReadCount() != 1) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("noteId", ViewNoteBody.this.f69359p.getCid());
            bundle.putInt(C37777n.f139418q, ViewNoteBody.this.f69359p.getReadPersonCount());
            bundle.putString("s_readcount", ViewNoteBody.this.f69359p.getS_readcount());
            C8107h.m31046a(ViewNoteBody.this.f69344a, NoteReaderFragment.class, bundle);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.ViewNoteBody$k */
    public class ViewTreeObserverOnGlobalLayoutListenerC18959k implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC18959k() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ViewNoteBody.this.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ViewNoteBody$l */
    public class C18960l extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ int f69385a;

        public C18960l(final int val$count) {
            this.f69385a = val$count;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            InterfaceC18969u interfaceC18969u = ViewNoteBody.this.f69356m;
            if (interfaceC18969u != null) {
                interfaceC18969u.mo71874j(this.f69385a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            ds2.setColor(-16737793);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ViewNoteBody$m */
    public class ViewOnClickListenerC18961m implements View.OnClickListener {
        public ViewOnClickListenerC18961m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC18969u interfaceC18969u = ViewNoteBody.this.f69356m;
            if (interfaceC18969u != null) {
                interfaceC18969u.mo71870f();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ViewNoteBody$n */
    public class ViewOnClickListenerC18962n implements View.OnClickListener {
        public ViewOnClickListenerC18962n() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC18969u interfaceC18969u = ViewNoteBody.this.f69356m;
            if (interfaceC18969u != null) {
                interfaceC18969u.mo71866b();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ViewNoteBody$o */
    public class ViewOnClickListenerC18963o implements View.OnClickListener {
        public ViewOnClickListenerC18963o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ViewNoteBody.this.m74614m(-1);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.ViewNoteBody$p */
    public class C18964p extends C17328d {
        public C18964p() {
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: i */
        public void mo67090i(NoteImage noteImage, int position) {
            ViewNoteBody.this.m74611j(position + 1);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: j */
        public void mo67091j(NoteText noteText, int position) {
            ViewNoteBody.this.m74611j(position);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: p */
        public void mo67097p(NoteImage noteImage, int position) {
            ViewNoteBody.this.f69351h.m74113t(position / 2, noteImage);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: q */
        public boolean mo67098q(NoteImage noteImage, int position) {
            ViewNoteBody.this.m74618q();
            return true;
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: s */
        public boolean mo67100s(NoteImage noteImage, int position) {
            ViewNoteBody.this.m74618q();
            return true;
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: t */
        public boolean mo67101t(NoteText noteText, int position) {
            ViewNoteBody.this.m74618q();
            return true;
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: u */
        public boolean mo67102u() {
            ViewNoteBody.this.m74618q();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ViewNoteBody$q */
    public class ViewOnLongClickListenerC18965q implements View.OnLongClickListener {
        public ViewOnLongClickListenerC18965q() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (ViewNoteBody.this.f69359p != null && !TextUtils.isEmpty(ViewNoteBody.this.f69359p.getTitle())) {
                ViewNoteBody.this.m74619r();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ViewNoteBody$r */
    public class ViewOnLongClickListenerC18966r implements View.OnLongClickListener {
        public ViewOnLongClickListenerC18966r() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            ViewNoteBody.this.m74618q();
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ViewNoteBody$s */
    public class ViewOnClickListenerC18967s implements View.OnClickListener {
        public ViewOnClickListenerC18967s() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            InterfaceC18969u interfaceC18969u = ViewNoteBody.this.f69356m;
            if (interfaceC18969u != null) {
                interfaceC18969u.mo71867c();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ViewNoteBody$t */
    public class ViewOnClickListenerC18968t implements View.OnClickListener {
        public ViewOnClickListenerC18968t() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC18969u interfaceC18969u = ViewNoteBody.this.f69356m;
            if (interfaceC18969u != null) {
                interfaceC18969u.mo71868d();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.ViewNoteBody$u */
    public interface InterfaceC18969u {
        /* renamed from: a */
        void mo71865a(int pos);

        /* renamed from: b */
        void mo71866b();

        /* renamed from: c */
        void mo71867c();

        /* renamed from: d */
        void mo71868d();

        /* renamed from: e */
        void mo71869e();

        /* renamed from: f */
        void mo71870f();

        /* renamed from: g */
        void mo71871g();

        /* renamed from: h */
        void mo71872h();

        /* renamed from: i */
        void mo71873i(NoteInfo mNote);

        /* renamed from: j */
        void mo71874j(int rewardCount);
    }

    public ViewNoteBody(Context context) {
        super(context);
        this.f69355l = C25836a.m105597h();
        this.f69368y = false;
        this.f69336G = false;
        this.f69343N = true;
        m74616o(context);
    }

    public void setPraiseState(int state) {
        if (state == 0) {
            this.f69337H.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.ic_do_praise), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            this.f69337H.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.ic_do_praised), (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    public void setReplyOrder(int order) {
        if (order == 0) {
            this.f69364u.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.ic_topic_reply_order_asc), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            this.f69364u.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.ic_topic_reply_order_desc), (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    /* renamed from: j */
    public void m74611j(int pos) {
        if (this.f69368y) {
            m74614m(pos);
            return;
        }
        InterfaceC18969u interfaceC18969u = this.f69356m;
        if (interfaceC18969u != null) {
            interfaceC18969u.mo71872h();
        }
    }

    /* renamed from: k */
    public final void m74612k() {
        C32778a c32778aM133243c = C32778a.m133243c(this.f69344a);
        String txtContentText = this.f69351h.getContentItems().getTxtContentText();
        if (C26117w.m106865q(txtContentText)) {
            txtContentText = "";
        }
        c32778aM133243c.m133251i(ClipData.newPlainText(null, txtContentText));
        C6518a.m23605j(this.f69344a, C8207R.string.copy_success_tip).m23623s();
    }

    /* renamed from: l */
    public final void m74613l() {
        C32778a c32778aM133243c = C32778a.m133243c(this.f69344a);
        String strTrim = this.f69350g.getText().toString().trim();
        if (C26117w.m106865q(strTrim)) {
            strTrim = "";
        }
        c32778aM133243c.m133251i(ClipData.newPlainText(null, strTrim));
        C6518a.m23605j(this.f69344a, C8207R.string.copy_success_tip).m23623s();
    }

    /* renamed from: m */
    public final void m74614m(int pos) {
        InterfaceC18969u interfaceC18969u = this.f69356m;
        if (interfaceC18969u != null) {
            interfaceC18969u.mo71865a(pos);
        }
    }

    /* renamed from: n */
    public final String m74615n(long time) {
        return new SimpleDateFormat(C17202j.f61501f).format(new Date()).toString().equals(new SimpleDateFormat(C17202j.f61501f).format(new Date(time)).toString()) ? new SimpleDateFormat("MM-dd HH:mm").format(new Date(time)).toString() : new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(time)).toString();
    }

    /* renamed from: p */
    public final void m74617p(View view) {
        this.f69346c = (CircleImageView) view.findViewById(C8207R.id.ivAvatar);
        this.f69347d = (TextView) view.findViewById(C8207R.id.tvAuthor);
        this.f69348e = (TextView) view.findViewById(C8207R.id.tvLevel);
        this.f69349f = (TextView) view.findViewById(C8207R.id.tvPublishTime);
        this.f69365v = (TextView) findViewById(C8207R.id.tv_read_count);
        this.f69330A = (TextView) view.findViewById(C8207R.id.tv_delete);
        this.f69331B = (TextView) view.findViewById(C8207R.id.tv_edit);
        this.f69350g = (TextView) view.findViewById(C8207R.id.tvTitle);
        this.f69363t = (AttachmentViewLayout) C6783l.m24761k(this, C8207R.id.view_forward_info);
        this.f69351h = (ContentView) view.findViewById(C8207R.id.vContent);
        this.f69362s = (TextView) view.findViewById(C8207R.id.TvTopicEditTip);
        this.f69352i = (RelativeLayout) view.findViewById(C8207R.id.rlPraiseUser);
        this.f69342M = (LinearLayout) view.findViewById(C8207R.id.llPraiseUser);
        this.f69353j = (TextView) view.findViewById(C8207R.id.tvPraiseUser);
        this.f69341L = (TextView) view.findViewById(C8207R.id.tvPraiseCount);
        this.f69364u = (Button) view.findViewById(C8207R.id.btnReplyOrder);
        this.f69332C = view.findViewById(C8207R.id.viewLoadAll);
        this.f69333D = (Button) view.findViewById(C8207R.id.btnReward);
        this.f69334E = (TextView) view.findViewById(C8207R.id.tvRewardTag);
        TextView textView = (TextView) view.findViewById(C8207R.id.tv_private);
        this.f69335F = textView;
        textView.setVisibility(8);
        this.f69337H = (Button) view.findViewById(C8207R.id.btnPraise);
        this.f69338I = (TextView) view.findViewById(C8207R.id.tv_praise_count);
        this.f69339J = (TextView) view.findViewById(C8207R.id.tvReplyCount);
        if (!C39327a.f143035m) {
            this.f69333D.setVisibility(8);
        }
        m74620s();
    }

    /* renamed from: q */
    public final void m74618q() {
        InterfaceC18969u interfaceC18969u = this.f69356m;
        if (interfaceC18969u != null) {
            interfaceC18969u.mo71872h();
        }
        if (this.f69359p == null || C26117w.m106865q(this.f69351h.getContentItems().getTxtContentText())) {
            return;
        }
        this.f69351h.setBackgroundColor(-6710887);
        View viewInflate = this.f69354k.inflate(C8207R.layout.pw_toolbar_1, (ViewGroup) null);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C8207R.id.llItems);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(this.f69344a.getResources().getColor(R.color.transparent)));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setOnDismissListener(new C18950b());
        Button button = (Button) viewInflate.findViewById(C8207R.id.btn);
        button.setText("复制");
        button.setOnClickListener(new ViewOnClickListenerC18951c(popupWindow));
        View viewInflate2 = this.f69354k.inflate(C8207R.layout.pw_toolbar_item, (ViewGroup) null);
        Button button2 = (Button) viewInflate2.findViewById(C8207R.id.btn1);
        button2.setText(this.f69344a.getString(C8207R.string.topic_Report));
        button2.setOnClickListener(new ViewOnClickListenerC18952d(popupWindow));
        if (!C26117w.m106852d(this.f69359p.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid()) && !C26117w.m106852d(this.f69359p.getCreaterPuid(), AccountManager.m97946E().m97969F().getUid())) {
            linearLayout.addView(viewInflate2);
        }
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        viewInflate.getMeasuredWidth();
        int measuredHeight = viewInflate.getMeasuredHeight();
        Rect rect = new Rect();
        if (this.f69351h.getVisibility() == 0) {
            this.f69351h.getGlobalVisibleRect(rect);
        }
        int i11 = (-measuredHeight) + rect.top;
        int iM23592a = (int) C6514d.m23592a(getContext(), 30.0f);
        if (i11 < iM23592a) {
            i11 = iM23592a;
        }
        popupWindow.showAtLocation(this, 48, 0, i11);
        C6778g.m24682d().m24684b(popupWindow);
    }

    /* renamed from: r */
    public final void m74619r() {
        InterfaceC18969u interfaceC18969u = this.f69356m;
        if (interfaceC18969u != null) {
            interfaceC18969u.mo71872h();
        }
        if (this.f69359p == null || C26117w.m106865q(this.f69350g.getText().toString())) {
            return;
        }
        this.f69350g.setBackgroundColor(Color.parseColor("#FF999999"));
        View viewInflate = this.f69354k.inflate(C8207R.layout.pw_toolbar_1, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(this.f69344a.getResources().getColor(R.color.transparent)));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setOnDismissListener(new C18953e());
        Button button = (Button) viewInflate.findViewById(C8207R.id.btn);
        button.setText("复制");
        button.setOnClickListener(new ViewOnClickListenerC18954f(popupWindow));
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        viewInflate.getMeasuredWidth();
        int measuredHeight = viewInflate.getMeasuredHeight();
        Rect rect = new Rect();
        if (this.f69350g.getVisibility() == 0) {
            this.f69350g.getGlobalVisibleRect(rect);
        }
        int i11 = (-measuredHeight) + rect.top;
        int iM23592a = (int) C6514d.m23592a(getContext(), 30.0f);
        if (i11 < iM23592a) {
            i11 = iM23592a;
        }
        popupWindow.showAtLocation(this, 48, 0, i11);
        C6778g.m24682d().m24684b(popupWindow);
    }

    /* renamed from: s */
    public final void m74620s() {
        this.f69330A.setOnClickListener(new ViewOnClickListenerC18961m());
        this.f69337H.setOnClickListener(new ViewOnClickListenerC18962n());
        this.f69331B.setOnClickListener(new ViewOnClickListenerC18963o());
        this.f69350g.setOnClickListener(this);
        this.f69351h.setOnClickListener(this);
        this.f69351h.setContentItemListener(new C18964p());
        this.f69350g.setOnLongClickListener(new ViewOnLongClickListenerC18965q());
        this.f69351h.setOnLongClickListener(new ViewOnLongClickListenerC18966r());
        this.f69364u.setOnClickListener(new ViewOnClickListenerC18967s());
        this.f69332C.setOnClickListener(new ViewOnClickListenerC18968t());
        this.f69333D.setOnClickListener(new ViewOnClickListenerC18949a());
    }

    public void setContentItemListener(C17328d contentItemListener) {
        this.f69367x = contentItemListener;
    }

    public void setData(final NoteInfo note) throws Resources.NotFoundException {
        String createrName;
        OperationAuth operationAuth;
        this.f69359p = note;
        if (note == null) {
            return;
        }
        ContentItems contentItems = new ContentItems(getContext());
        contentItems.setContentText(note.getContent());
        this.f69342M.setOnClickListener(new ViewOnClickListenerC18955g(note));
        C24207u c24207u = this.f69340K;
        if (c24207u != null) {
            createrName = c24207u.m98815b0(note.getCreaterId() + "", note.getCreaterName());
        } else {
            createrName = note.getCreaterName();
        }
        this.f69347d.setText(createrName);
        this.f69347d.setOnClickListener(new ViewOnClickListenerC18956h());
        this.f69349f.setText(m74615n(note.getCreateTime()));
        this.f69350g.setMovementMethod(LinkMovementMethod.getInstance());
        C22789q0.m91452e(getContext(), this.f69350g, note.getTitle(), new C18957i());
        if (this.f69343N && (this.f69359p.getOpenedState() == 0 || this.f69359p.getOpenedState() == 1 || this.f69359p.getOpenedState() == 2)) {
            if (!TextUtils.isEmpty(note.getTitle())) {
                this.f69350g.append(" ");
            }
            SpannableString spannableString = new SpannableString(" ");
            Drawable drawable = this.f69359p.getOpenedState() == 0 ? getResources().getDrawable(C8207R.drawable.ic_private_dynamic) : this.f69359p.getOpenedState() == 2 ? getResources().getDrawable(C8207R.drawable.ic_part_share) : this.f69359p.getOpenedState() == 1 ? getResources().getDrawable(C8207R.drawable.ic_friend_share) : null;
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                spannableString.setSpan(new ImageSpan(drawable, 1), 0, 1, 17);
                this.f69350g.append(spannableString);
                if (TextUtils.isEmpty(note.getTitle())) {
                    this.f69350g.append(" ");
                }
            }
        }
        if (note.isShowReadCount()) {
            this.f69365v.setTextColor(this.f69359p.getCanClickReadCount() == 1 ? -16737793 : -6710887);
        } else {
            this.f69365v.setTextColor(-6710887);
        }
        if (note.isShowReadCount()) {
            this.f69365v.setText(this.f69344a.getString(C8207R.string.topiclist_code_Read) + note.getS_readcount());
            this.f69365v.setOnClickListener(new ViewOnClickListenerC18958j());
        } else {
            this.f69365v.setText("");
            this.f69365v.setOnClickListener(null);
        }
        this.f69351h.setContentItems(contentItems);
        m74624w();
        if (C26117w.m106865q(this.f69359p.getUpdateText())) {
            this.f69362s.setVisibility(8);
        } else {
            this.f69362s.setText(this.f69359p.getUpdateText());
            this.f69362s.setVisibility(0);
        }
        if (this.f69369z == C10883e.f36861j) {
            this.f69352i.setVisibility(8);
        } else {
            if (this.f69359p.getIsPraise() == 0) {
                this.f69337H.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.ic_do_praise), (Drawable) null, (Drawable) null, (Drawable) null);
            } else {
                this.f69337H.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.ic_do_praised), (Drawable) null, (Drawable) null, (Drawable) null);
            }
            setPraiseUsers(note);
            m74626y(this.f69359p);
        }
        if (this.f69368y) {
            this.f69330A.setVisibility(0);
            this.f69331B.setVisibility(0);
        }
        UserAuth userAuth = this.f69359p.getUserAuth();
        if (userAuth == null || (operationAuth = userAuth.getOperationAuth()) == null || operationAuth.getDelete() != 1) {
            return;
        }
        this.f69330A.setVisibility(0);
    }

    public void setFrom(int from) {
        this.f69369z = from;
    }

    public void setLoadAllVisibility(int visibility) {
        View view = this.f69332C;
        if (view != null) {
            view.setVisibility(visibility);
        }
    }

    public void setNoteBodyListener(InterfaceC18969u noteBodyListener) {
        this.f69356m = noteBodyListener;
    }

    public void setPraisePanelVisiable(int visibility) {
        this.f69342M.setVisibility(visibility);
    }

    public void setReplyCount(int count) {
        this.f69339J.setText("回复:" + C2979d.m4410a(count));
    }

    public void setReplyOrderEnable(boolean enable) {
        this.f69364u.setEnabled(enable);
    }

    public void setShowSign(boolean showSign) {
        this.f69343N = showSign;
    }

    /* renamed from: t */
    public void m74621t(String personText, final int count) {
        if (count == 0) {
            this.f69334E.setVisibility(8);
            return;
        }
        String str = personText + String.format(getContext().getString(C8207R.string.how_user_reward), Integer.valueOf(count));
        C18960l c18960l = new C18960l(count);
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(c18960l, personText.length(), str.length(), 33);
        this.f69334E.setText(spannableString);
        this.f69334E.setMovementMethod(LinkMovementMethod.getInstance());
        this.f69334E.setVisibility(0);
    }

    /* renamed from: u */
    public void m74622u(boolean show) {
        if (this.f69369z == C10883e.f36861j) {
            this.f69364u.setVisibility(8);
            if (this.f69342M.getVisibility() == 8) {
                this.f69352i.setVisibility(8);
                return;
            }
            return;
        }
        this.f69364u.setVisibility(show ? 0 : 8);
        if (show) {
            this.f69352i.setVisibility(0);
        } else if (this.f69342M.getVisibility() == 8) {
            this.f69352i.setVisibility(8);
        }
    }

    /* renamed from: w */
    public final void m74624w() throws Resources.NotFoundException {
        ArrayList<Attachment> attachment = this.f69359p.getAttachment();
        if (attachment == null) {
            return;
        }
        C17351f.m67375k(this.f69363t, !C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), this.f69359p.getCreaterPuid()));
        this.f69363t.setShowTailView(false);
        this.f69363t.setAttachmentList(attachment);
    }

    /* renamed from: x */
    public void m74625x(int count) {
        if (count <= 0) {
            this.f69338I.setVisibility(8);
        } else {
            this.f69338I.setText(C2979d.m4410a(count));
            this.f69338I.setVisibility(8);
        }
    }

    /* renamed from: y */
    public void m74626y(NoteInfo noteInfo) {
        if (noteInfo == null || !noteInfo.isShowPraiseCount2()) {
            this.f69338I.setVisibility(8);
        } else {
            this.f69338I.setText(noteInfo.getShowSpraisecount());
            this.f69338I.setVisibility(8);
        }
    }

    /* renamed from: o */
    public final void m74616o(Context context) {
        this.f69366w = C17337i.m67293t(context);
        this.f69340K = C24207u.m98746M(context);
        this.f69344a = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f69354k = layoutInflaterFrom;
        this.f69345b = layoutInflaterFrom.inflate(C8207R.layout.view_note_body, (ViewGroup) null);
        addView(this.f69345b, new RelativeLayout.LayoutParams(-1, -2));
        this.f69357n = new C41778e(this.f69344a.getResources().getInteger(C8207R.integer.avatar_width), this.f69344a.getResources().getInteger(C8207R.integer.avatar_height));
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        this.f69358o = new C41774a.b().m169018m(true).m169019n(false).m169020o(options).m169017l();
        m74617p(this.f69345b);
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC18959k());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.tvTitle) {
            if (CommonUtils.isFastClick(500L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            } else if (this.f69336G) {
                this.f69336G = false;
            } else {
                m74611j(-2);
                InterfaceC18969u interfaceC18969u = this.f69356m;
                if (interfaceC18969u != null) {
                    interfaceC18969u.mo71872h();
                }
            }
        } else if (id2 == C8207R.id.tvContent) {
            if (CommonUtils.isFastClick(500L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            m74611j(-1);
            InterfaceC18969u interfaceC18969u2 = this.f69356m;
            if (interfaceC18969u2 != null) {
                interfaceC18969u2.mo71872h();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    public void setPraiseUsers(NoteInfo note) {
        List<PraiseUser> praise_users = note.getPraise_users();
        String str = "";
        if (praise_users != null && !praise_users.isEmpty()) {
            this.f69342M.setVisibility(0);
            for (int i11 = 0; i11 < praise_users.size() && i11 < 3; i11++) {
                String uname = praise_users.get(i11).getUname();
                if (uname != null) {
                    if (i11 < 2 && i11 < praise_users.size() - 1) {
                        str = str + uname + "、";
                    } else {
                        str = str + uname;
                    }
                }
            }
            this.f69353j.setText(str + " ");
            if (note.getPraise_count() <= 3) {
                this.f69341L.setText(note.getS_praisecount() + this.f69344a.getString(C8207R.string.pcenter_contents_peoplelikethis));
            } else {
                this.f69341L.setText(this.f69344a.getString(C8207R.string.pcenter_contents_and) + note.getS_praisecount() + this.f69344a.getString(C8207R.string.pcenter_contents_peoplelikethis));
            }
            this.f69352i.setVisibility(0);
            return;
        }
        this.f69353j.setText("");
        this.f69341L.setText("");
        this.f69342M.setVisibility(8);
        if (this.f69364u.getVisibility() == 8) {
            this.f69352i.setVisibility(8);
        }
    }

    /* renamed from: v */
    public final String m74623v(long time) {
        long jCurrentTimeMillis = System.currentTimeMillis() - time;
        if (jCurrentTimeMillis <= 60000) {
            return "刚刚";
        }
        if (jCurrentTimeMillis < 3600000) {
            return (jCurrentTimeMillis / 60000) + "分钟前";
        }
        if (jCurrentTimeMillis < 86400000) {
            return (jCurrentTimeMillis / 3600000) + "小时前";
        }
        if (new SimpleDateFormat(C17202j.f61501f).format(new Date()).toString().equals(new SimpleDateFormat(C17202j.f61501f).format(new Date(time)).toString())) {
            return new SimpleDateFormat(C17202j.f61500e).format(new Date(time)).toString();
        }
        return new SimpleDateFormat(C37317b.f137893b).format(new Date(time)).toString();
    }

    public ViewNoteBody(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f69355l = C25836a.m105597h();
        this.f69368y = false;
        this.f69336G = false;
        this.f69343N = true;
        m74616o(context);
    }

    public ViewNoteBody(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f69355l = C25836a.m105597h();
        this.f69368y = false;
        this.f69336G = false;
        this.f69343N = true;
        m74616o(context);
    }
}
