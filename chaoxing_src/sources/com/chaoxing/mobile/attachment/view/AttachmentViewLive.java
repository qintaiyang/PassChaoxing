package com.chaoxing.mobile.attachment.view;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8279R;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.mobile.attachment.view.widget.AttBadgeView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import ne.C37916l;
import pe.InterfaceC38982c;
import pe.InterfaceC38983d;
import pe.InterfaceC38985f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewLive extends AttachmentView implements InterfaceC38985f {

    /* renamed from: A */
    public InterfaceC38983d f27298A;

    /* renamed from: B */
    public View f27299B;

    /* renamed from: C */
    public RelativeLayout f27300C;

    /* renamed from: D */
    public boolean f27301D;

    /* renamed from: E */
    public View f27302E;

    /* renamed from: F */
    public ImageView f27303F;

    /* renamed from: m */
    public Context f27304m;

    /* renamed from: n */
    public LayoutInflater f27305n;

    /* renamed from: o */
    public ViewGroup f27306o;

    /* renamed from: p */
    public ViewGroup f27307p;

    /* renamed from: q */
    public ImageView f27308q;

    /* renamed from: r */
    public TextView f27309r;

    /* renamed from: s */
    public TextView f27310s;

    /* renamed from: t */
    public AttBadgeView f27311t;

    /* renamed from: u */
    public View f27312u;

    /* renamed from: v */
    public TextView f27313v;

    /* renamed from: w */
    public TextView f27314w;

    /* renamed from: x */
    public TextView f27315x;

    /* renamed from: y */
    public AttChatCourse f27316y;

    /* renamed from: z */
    public boolean f27317z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewLive$a */
    public class ViewOnClickListenerC8395a implements View.OnClickListener {
        public ViewOnClickListenerC8395a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewLive.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewLive$b */
    public class ViewOnClickListenerC8396b implements View.OnClickListener {
        public ViewOnClickListenerC8396b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewLive attachmentViewLive = AttachmentViewLive.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewLive.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewLive.f27118g);
            }
            AttachmentViewLive.this.f27311t.setVisibility(8);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewLive$c */
    public class DialogInterfaceOnClickListenerC8397c implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC8397c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
        }
    }

    public AttachmentViewLive(Context context) {
        super(context);
        this.f27317z = true;
        this.f27301D = false;
        m31957m(context);
    }

    /* renamed from: m */
    private void m31957m(Context context) {
        this.f27304m = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f27305n = layoutInflaterFrom;
        this.f27302E = layoutInflaterFrom.inflate(C8279R.layout.lib_attachment_view_live, (ViewGroup) null);
        addView(this.f27302E, new FrameLayout.LayoutParams(-1, -2));
        m31958n(this.f27302E);
    }

    /* renamed from: n */
    private void m31958n(View view) {
        this.f27308q = (ImageView) view.findViewById(C8279R.id.ivImage);
        this.f27309r = (TextView) view.findViewById(C8279R.id.tvTitle);
        this.f27310s = (TextView) view.findViewById(C8279R.id.tvContent);
        this.f27307p = (ViewGroup) view.findViewById(C8279R.id.llImage);
        this.f27312u = view.findViewById(C8279R.id.llSeeDetails);
        this.f27315x = (TextView) view.findViewById(C8279R.id.tvTip);
        this.f27306o = (ViewGroup) view.findViewById(C8279R.id.vMainContent);
        this.f27313v = (TextView) view.findViewById(C8279R.id.tvTime);
        this.f27314w = (TextView) view.findViewById(C8279R.id.tvAnchor);
        this.f27299B = view.findViewById(C8279R.id.rlcontainer);
        this.f27300C = (RelativeLayout) view.findViewById(C8279R.id.rlBottomBackgroud);
        this.f27303F = (ImageView) findViewById(C8279R.id.iv_remove);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27309r;
    }

    public View getRlcontainer() {
        return this.f27299B;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        Attachment attachment = this.f27118g;
        if (attachment == null || (!(attachment.getAttachmentType() == 15 || this.f27118g.getAttachmentType() == 30) || this.f27118g.getAtt_chat_course() == null)) {
            this.f27302E.setVisibility(8);
            return;
        }
        if (this.f27311t == null) {
            AttBadgeView attBadgeView = new AttBadgeView(getContext());
            this.f27311t = attBadgeView;
            attBadgeView.setTargetView(this);
        }
        AttChatCourse att_chat_course = this.f27118g.getAtt_chat_course();
        this.f27316y = att_chat_course;
        if (C33960f.m137127c(att_chat_course.getSubTitle())) {
            this.f27310s.setVisibility(8);
        } else {
            this.f27310s.setText(this.f27316y.getSubTitle());
            this.f27310s.setVisibility(0);
        }
        if (C33960f.m137127c(this.f27316y.getTitle())) {
            this.f27309r.setText(this.f27304m.getString(C8279R.string.lib_attachment_live));
        } else {
            this.f27309r.setText(this.f27316y.getTitle());
            this.f27309r.setVisibility(0);
        }
        if (this.f27316y.getStatus() == 0 && C37916l.m156016d().mo156040f(this.f27304m)) {
            this.f27311t.setVisibility(0);
        } else {
            this.f27311t.setVisibility(8);
        }
        if (!C33960f.m137129e(this.f27316y.getCardStatusTip())) {
            this.f27315x.setText(this.f27316y.getCardStatusTip());
        }
        this.f27313v.setVisibility(8);
        InterfaceC38983d interfaceC38983dMo156059p = C37916l.m156013a().mo156059p(this.f27316y);
        this.f27298A = interfaceC38983dMo156059p;
        if (interfaceC38983dMo156059p == null) {
            this.f27301D = true;
        }
        setCardStatus(interfaceC38983dMo156059p);
        InterfaceC38982c interfaceC38982cMo156057j = C37916l.m156013a().mo156057j(this.f27316y);
        if (interfaceC38982cMo156057j != null) {
            if (this.f27301D) {
                C37916l.m156013a().mo156056i(this.f27316y, this);
            }
            String strMo158963a = interfaceC38982cMo156057j.mo158963a();
            if (C33960f.m137127c(strMo158963a)) {
                strMo158963a = "";
            }
            this.f27314w.setText(this.f27304m.getString(C8279R.string.lib_attachment_host) + strMo158963a);
        }
        setClickable(true);
        m31962l(this.f27316y);
        if (this.f27116e == 1) {
            this.f27303F.setVisibility(0);
            this.f27303F.setOnClickListener(new ViewOnClickListenerC8395a());
        } else {
            this.f27303F.setVisibility(8);
            this.f27303F.setOnClickListener(null);
        }
        m31895g(this.f27303F, this.f27306o);
    }

    /* renamed from: j */
    public boolean m31960j() {
        InterfaceC38983d interfaceC38983d = this.f27298A;
        return interfaceC38983d != null && interfaceC38983d.mo158966b() == 1;
    }

    /* renamed from: k */
    public boolean m31961k() {
        InterfaceC38983d interfaceC38983d = this.f27298A;
        return interfaceC38983d != null && interfaceC38983d.mo158970f() == 1;
    }

    /* renamed from: p */
    public final void m31964p() {
        DialogC8106g dialogC8106g = new DialogC8106g(getContext());
        dialogC8106g.m31040u("该直播已删除");
        dialogC8106g.m31028M(C7649b.f24733I, new DialogInterfaceOnClickListenerC8397c());
        dialogC8106g.show();
    }

    public void setCardStatus(InterfaceC38983d interfaceC38983d) {
        if (interfaceC38983d == null) {
            interfaceC38983d = C37916l.m156013a().mo156054e();
        }
        this.f27298A = interfaceC38983d;
        this.f27316y.setLiveStatus(interfaceC38983d.mo158969e());
        int iMo158971g = interfaceC38983d.mo158971g();
        if (interfaceC38983d.mo158967c() == 1) {
            this.f27302E.setBackgroundResource(C8279R.drawable.lib_attachment_bg_live_not_start);
            this.f27308q.setImageResource(C8279R.drawable.lib_attachment_icon_live_not_start);
            this.f27309r.setTextColor(-13421773);
            this.f27310s.setTextColor(-6710887);
            this.f27315x.setText(this.f27304m.getString(C8279R.string.lib_attachment_live_status_delete));
            return;
        }
        if (iMo158971g == 1) {
            this.f27302E.setBackgroundResource(C8279R.drawable.lib_attachment_bg_live_streaming);
            this.f27312u.setBackgroundResource(C8279R.drawable.lib_attachment_bg_live_streaming_tip);
            this.f27315x.setText(this.f27304m.getString(C8279R.string.lib_attachment_live_status_living));
            this.f27308q.setImageResource(C8279R.drawable.lib_attachment_icon_live_steaming);
            this.f27309r.setTextColor(-1);
            this.f27310s.setTextColor(-1);
            this.f27300C.setBackgroundResource(C8279R.drawable.lib_attachment_bg_circle_border_white);
            return;
        }
        if (iMo158971g == 3) {
            this.f27312u.setBackgroundResource(C8279R.drawable.lib_attachment_bg_live_streaming_tip);
            this.f27300C.setBackgroundResource(C8279R.drawable.lib_attachment_bg_circle_border_white);
            this.f27315x.setText("直播中断");
            this.f27302E.setBackgroundResource(C8279R.drawable.lib_attachment_bg_live_not_start);
            this.f27308q.setImageResource(C8279R.drawable.lib_attachment_icon_live_not_start);
            this.f27309r.setTextColor(-13421773);
            this.f27310s.setTextColor(-6710887);
            return;
        }
        if (iMo158971g == 4) {
            this.f27312u.setBackgroundResource(C8279R.drawable.lib_attachment_bg_live_streaming_tip);
            this.f27300C.setBackgroundResource(C8279R.drawable.lib_attachment_bg_circle_border_white);
            if (interfaceC38983d.mo158968d() == 0) {
                this.f27315x.setText(this.f27304m.getString(C8279R.string.lib_attachment_live_status_review));
                this.f27302E.setBackgroundResource(C8279R.drawable.lib_attachment_bg_live_streaming);
                this.f27308q.setImageResource(C8279R.drawable.lib_attachment_icon_live_steaming);
                this.f27309r.setTextColor(-1);
                this.f27310s.setTextColor(-1);
                return;
            }
            this.f27302E.setBackgroundResource(C8279R.drawable.lib_attachment_bg_live_not_start);
            this.f27308q.setImageResource(C8279R.drawable.lib_attachment_icon_live_not_start);
            this.f27309r.setTextColor(-13421773);
            this.f27310s.setTextColor(-6710887);
            this.f27315x.setText(this.f27304m.getString(C8279R.string.lib_attachment_live_status_finish));
            return;
        }
        if (iMo158971g == 0) {
            this.f27302E.setBackgroundResource(C8279R.drawable.lib_attachment_bg_live_not_start);
            this.f27312u.setBackgroundResource(C8279R.drawable.lib_attachment_bg_live_streaming_tip);
            this.f27315x.setText(this.f27304m.getString(C8279R.string.lib_attachment_live_status_not_start));
            this.f27308q.setImageResource(C8279R.drawable.lib_attachment_icon_live_not_start);
            this.f27300C.setBackgroundResource(C8279R.drawable.lib_attachment_bg_circle_border_white);
            this.f27309r.setTextColor(-13421773);
            this.f27310s.setTextColor(-6710887);
            return;
        }
        this.f27302E.setBackgroundResource(C8279R.drawable.lib_attachment_bg_live_not_start);
        this.f27312u.setBackgroundResource(C8279R.drawable.lib_attachment_bg_live_streaming_tip);
        this.f27300C.setBackgroundResource(C8279R.drawable.lib_attachment_bg_circle_border_white);
        this.f27315x.setText(this.f27304m.getString(C8279R.string.lib_attachment_live_status_details));
        this.f27308q.setImageResource(C8279R.drawable.lib_attachment_icon_live_not_start);
        this.f27309r.setTextColor(-13421773);
        this.f27310s.setTextColor(-6710887);
    }

    @Override // pe.InterfaceC38985f
    /* renamed from: a */
    public void mo31959a(InterfaceC38983d interfaceC38983d) {
        setCardStatus(interfaceC38983d);
    }

    /* renamed from: l */
    public final void m31962l(AttChatCourse attChatCourse) {
        if (isClickable()) {
            setOnClickListener(new ViewOnClickListenerC8396b());
        }
    }

    /* renamed from: o */
    public void m31963o(int i11, int i12) {
        int iM23592a = (int) C6514d.m23592a(getContext(), 10.0f);
        this.f27306o.setPadding(i11 + iM23592a, 0, iM23592a + i12, 0);
        this.f27312u.setPadding(i11, 0, i12, 0);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i11) {
        super.onWindowVisibilityChanged(i11);
        if (this.f27301D) {
            if (i11 == 0) {
                if (this.f27316y != null && C37916l.m156013a().mo156057j(this.f27316y) != null) {
                    C37916l.m156013a().mo156056i(this.f27316y, this);
                    return;
                }
                return;
            }
            C37916l.m156013a().mo156055g(this);
        }
    }

    public AttachmentViewLive(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27317z = true;
        this.f27301D = false;
        m31957m(context);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
    }
}
