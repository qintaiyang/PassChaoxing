package com.chaoxing.mobile.attachment.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8279R;
import com.chaoxing.mobile.attachment.bean.CardInfo;
import com.chaoxing.mobile.attachment.model.MeetingNote;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import ne.C37916l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentMeetingNote extends AttachmentView {

    /* renamed from: m */
    public View f27096m;

    /* renamed from: n */
    public RoundedImageView f27097n;

    /* renamed from: o */
    public TextView f27098o;

    /* renamed from: p */
    public TextView f27099p;

    /* renamed from: q */
    public TextView f27100q;

    /* renamed from: r */
    public ImageView f27101r;

    /* renamed from: s */
    public ViewGroup f27102s;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentMeetingNote$a */
    public class ViewOnClickListenerC8340a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ MeetingNote f27103a;

        public ViewOnClickListenerC8340a(MeetingNote meetingNote) {
            this.f27103a = meetingNote;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentMeetingNote.this.m31888k(this.f27103a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentMeetingNote$b */
    public class ViewOnClickListenerC8341b implements View.OnClickListener {
        public ViewOnClickListenerC8341b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentMeetingNote.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentMeetingNote$c */
    public class ViewOnClickListenerC8342c implements View.OnClickListener {
        public ViewOnClickListenerC8342c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentMeetingNote attachmentMeetingNote = AttachmentMeetingNote.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentMeetingNote.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentMeetingNote.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AttachmentMeetingNote(@NonNull Context context) {
        this(context, null);
    }

    public AttachmentMeetingNote(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: l */
    public static List<Integer> m31885l(String str, String str2, int i11, List<Integer> list) {
        String upperCase = str2.replaceAll(" ", "").toUpperCase();
        String upperCase2 = str.toUpperCase();
        int iIndexOf = upperCase2.indexOf(upperCase, i11);
        if (iIndexOf >= 0) {
            list.add(Integer.valueOf(iIndexOf));
        }
        return (iIndexOf < 0 || iIndexOf == str.length() + (-1)) ? list : m31885l(upperCase2, upperCase, iIndexOf + 1, list);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27098o;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        Attachment attachment = this.f27118g;
        if (attachment == null || attachment.getCardInfo() == null) {
            mo31894f();
            return;
        }
        CardInfo cardInfo = this.f27118g.getCardInfo();
        MeetingNote att_meeting_note = this.f27118g.getAtt_meeting_note();
        if (att_meeting_note.getNotetype() == 2) {
            this.f27097n.setImageResource(C8279R.drawable.lib_attachment_icon_meeting_note);
        } else {
            this.f27097n.setImageResource(C8279R.drawable.lib_attachment_icon_meeting_comment);
        }
        this.f27098o.setText(att_meeting_note.getTitle());
        if (C33960f.m137129e(cardInfo.getContent())) {
            this.f27099p.setVisibility(8);
        } else {
            this.f27099p.setVisibility(0);
            this.f27099p.setText(cardInfo.getContent());
        }
        if (C33960f.m137129e(cardInfo.getSource())) {
            this.f27100q.setVisibility(8);
        } else {
            this.f27100q.setVisibility(0);
            this.f27100q.setText(m31887j(cardInfo.getSource(), cardInfo.getSourcekey(), new SpannableString(cardInfo.getSource())));
            this.f27100q.setOnClickListener(new ViewOnClickListenerC8340a(att_meeting_note));
        }
        if (this.f27116e == 1) {
            this.f27101r.setVisibility(0);
            this.f27101r.setOnClickListener(new ViewOnClickListenerC8341b());
        } else {
            this.f27101r.setVisibility(8);
            this.f27101r.setOnClickListener(null);
        }
        m31895g(this.f27101r, this.f27102s);
        m31889m();
    }

    /* renamed from: j */
    public final SpannableString m31887j(String str, String str2, SpannableString spannableString) {
        if (str == null) {
            str = "";
        }
        if (!C33960f.m137127c(str2)) {
            ArrayList<Integer> arrayList = new ArrayList();
            m31885l(str, str2, 0, arrayList);
            for (Integer num : arrayList) {
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), num.intValue(), num.intValue() + str2.length(), 33);
            }
        }
        return spannableString;
    }

    /* renamed from: m */
    public final void m31889m() {
        setOnClickListener(new ViewOnClickListenerC8342c());
    }

    public AttachmentMeetingNote(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LayoutInflater.from(context).inflate(C8279R.layout.lib_attachment_view_meeting_note, (ViewGroup) this, true);
        this.f27096m = findViewById(C8279R.id.meeting_note);
        this.f27097n = (RoundedImageView) findViewById(C8279R.id.iv_logo);
        this.f27098o = (TextView) findViewById(C8279R.id.tv_title);
        this.f27099p = (TextView) findViewById(C8279R.id.tv_subtitle);
        this.f27100q = (TextView) findViewById(C8279R.id.tvGroup);
        this.f27101r = (ImageView) findViewById(C8279R.id.iv_remove);
        this.f27102s = (ViewGroup) findViewById(C8279R.id.llContentContainer);
    }

    /* renamed from: k */
    public final void m31888k(MeetingNote meetingNote) {
        C37916l.m156016d().mo156049o(getContext(), "", meetingNote.getUserid());
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }
}
