package com.chaoxing.mobile.attachment.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8279R;
import com.chaoxing.mobile.attachment.model.AttShareTeacherScreen;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import ie.C33962h;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewShareTeacherScreen extends AttachmentView {

    /* renamed from: m */
    public Context f27419m;

    /* renamed from: n */
    public LayoutInflater f27420n;

    /* renamed from: o */
    public ImageView f27421o;

    /* renamed from: p */
    public TextView f27422p;

    /* renamed from: q */
    public TextView f27423q;

    /* renamed from: r */
    public AttShareTeacherScreen f27424r;

    /* renamed from: s */
    public ImageView f27425s;

    /* renamed from: t */
    public ViewGroup f27426t;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewShareTeacherScreen$a */
    public class ViewOnClickListenerC8421a implements View.OnClickListener {
        public ViewOnClickListenerC8421a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewShareTeacherScreen.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentViewShareTeacherScreen$b */
    public class ViewOnClickListenerC8422b implements View.OnClickListener {
        public ViewOnClickListenerC8422b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            AttachmentViewShareTeacherScreen attachmentViewShareTeacherScreen = AttachmentViewShareTeacherScreen.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = attachmentViewShareTeacherScreen.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(attachmentViewShareTeacherScreen.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AttachmentViewShareTeacherScreen(Context context) {
        super(context);
        m31992j(context);
    }

    /* renamed from: j */
    private void m31992j(Context context) {
        this.f27419m = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f27420n = layoutInflaterFrom;
        layoutInflaterFrom.inflate(C8279R.layout.lib_attachment_view_chat_course, (ViewGroup) this, true);
        m31993k();
    }

    /* renamed from: k */
    private void m31993k() {
        this.f27421o = (ImageView) findViewById(C8279R.id.ivImage);
        this.f27422p = (TextView) findViewById(C8279R.id.tvTitle);
        this.f27423q = (TextView) findViewById(C8279R.id.tvContent);
        this.f27425s = (ImageView) findViewById(C8279R.id.iv_remove);
        this.f27426t = (ViewGroup) findViewById(C8279R.id.rlContainer);
    }

    /* renamed from: l */
    private void m31994l() {
        setOnClickListener(new ViewOnClickListenerC8422b());
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27422p;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        Attachment attachment = this.f27118g;
        if (attachment == null || attachment.getAttachmentType() != 46 || this.f27118g.getAtt_shareTeacherScreen() == null) {
            setVisibility(8);
            setOnClickListener(null);
            setOnLongClickListener(null);
            return;
        }
        AttShareTeacherScreen att_shareTeacherScreen = this.f27118g.getAtt_shareTeacherScreen();
        this.f27424r = att_shareTeacherScreen;
        String logo = att_shareTeacherScreen.getLogo();
        if (C33960f.m137127c(logo)) {
            this.f27421o.setVisibility(8);
        } else {
            C33962h.m137153b(this.f27419m, logo, this.f27421o, C8279R.drawable.lib_attachment_icon_default_image);
            this.f27421o.setVisibility(0);
        }
        String strM31995i = m31995i(this.f27424r.getStartTime());
        if (C33960f.m137127c(strM31995i)) {
            this.f27423q.setVisibility(8);
        } else {
            this.f27423q.setText("(" + strM31995i + ")");
            this.f27423q.setVisibility(0);
        }
        if (C33960f.m137127c(this.f27424r.getTitle())) {
            this.f27422p.setVisibility(8);
        } else {
            this.f27422p.setText(this.f27424r.getTitle());
            this.f27422p.setVisibility(0);
        }
        m31994l();
        if (this.f27116e == 1) {
            this.f27425s.setVisibility(0);
            this.f27425s.setOnClickListener(new ViewOnClickListenerC8421a());
        } else {
            this.f27425s.setVisibility(8);
            this.f27425s.setOnClickListener(null);
        }
        m31895g(this.f27425s, this.f27426t);
    }

    public AttachmentViewShareTeacherScreen(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m31992j(context);
    }

    /* renamed from: i */
    public final String m31995i(long j11) {
        Calendar calendar = Calendar.getInstance();
        int i11 = calendar.get(1);
        calendar.setTimeInMillis(j11);
        if (i11 == calendar.get(1)) {
            return new SimpleDateFormat("MM-dd HH:mm").format(new Date(j11)).toString();
        }
        return new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(j11)).toString();
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }
}
