package com.chaoxing.mobile.note.widget;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.media.audioplayer.p210ui.C6414o;
import com.chaoxing.android.media.audioplayer.p210ui.InterfaceC6418t;
import com.chaoxing.download.C6857d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttVoice;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.group.ViewAttachment;
import com.chaoxing.mobile.main.C16970h;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import ne.C37911g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewAttachmentVoice extends ViewAttachment {

    /* renamed from: s */
    public static final String f69304s = "voicefile";

    /* renamed from: t */
    public static Executor f69305t = C10881c.m41487g();

    /* renamed from: h */
    public Context f69306h;

    /* renamed from: i */
    public LayoutInflater f69307i;

    /* renamed from: j */
    public ImageView f69308j;

    /* renamed from: k */
    public TextView f69309k;

    /* renamed from: l */
    public TextView f69310l;

    /* renamed from: m */
    public TextView f69311m;

    /* renamed from: n */
    public C6857d f69312n;

    /* renamed from: o */
    public View f69313o;

    /* renamed from: p */
    public Attachment f69314p;

    /* renamed from: q */
    public boolean f69315q;

    /* renamed from: r */
    public final InterfaceC6418t f69316r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ViewAttachmentVoice$a */
    public class ViewOnClickListenerC18944a implements View.OnClickListener {
        public ViewOnClickListenerC18944a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C37911g.m155910D(v11.getContext()).m155935v(ViewAttachmentVoice.this.f69314p)) {
                if (C37911g.m155910D(v11.getContext()).m155933t(ViewAttachmentVoice.this.f69314p)) {
                    if (C37911g.m155910D(v11.getContext()).m155932q().m23292J().m23064M()) {
                        C37911g.m155910D(v11.getContext()).m155932q().m23292J().m23066O();
                    } else {
                        C37911g.m155910D(v11.getContext()).m155932q().m23292J().m23067P();
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ViewAttachmentVoice.this.f69314p);
                    C37911g.m155910D(v11.getContext()).m155937x((Activity) v11.getContext(), arrayList, 0);
                }
            } else {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(ViewAttachmentVoice.this.f69314p);
                C37911g.m155910D(v11.getContext()).m155937x((Activity) v11.getContext(), arrayList2, 0);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ViewAttachmentVoice$b */
    public class ViewOnLongClickListenerC18945b implements View.OnLongClickListener {
        public ViewOnLongClickListenerC18945b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (ViewAttachmentVoice.this.f46800b != null) {
                ViewAttachmentVoice.this.f46800b.mo52512a();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.ViewAttachmentVoice$c */
    public class C18946c implements InterfaceC6418t {
        public C18946c() {
        }

        @Override // com.chaoxing.android.media.audioplayer.p210ui.InterfaceC6418t
        /* renamed from: a */
        public void mo23312a(C6414o client, int state) {
            if (ViewAttachmentVoice.this.f69315q) {
                ViewAttachmentVoice.this.m74590q();
            }
        }
    }

    public ViewAttachmentVoice(Context context) {
        super(context);
        this.f69316r = new C18946c();
        m74588o(context);
    }

    /* renamed from: n */
    public String m74593n(long time) {
        int i11 = (int) time;
        int i12 = i11 % 60;
        int i13 = i11 / 60;
        String str = "";
        if (i13 > 0) {
            str = "" + i13 + "分";
        }
        if (i12 <= 0) {
            return str;
        }
        return str + i12 + "秒";
    }

    /* renamed from: o */
    private void m74588o(Context context) {
        this.f69306h = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f69307i = layoutInflaterFrom;
        this.f46801c = layoutInflaterFrom.inflate(C8207R.layout.view_attachment_voice_file, (ViewGroup) null);
        addView(this.f46801c, new LinearLayout.LayoutParams(-1, -2));
        m74589p(this.f46801c);
    }

    /* renamed from: p */
    private void m74589p(View mContainer) {
        this.f69308j = (ImageView) mContainer.findViewById(C8207R.id.ivImage);
        this.f69309k = (TextView) mContainer.findViewById(C8207R.id.tvSize);
        this.f69310l = (TextView) mContainer.findViewById(C8207R.id.tvTitle);
        TextView textView = (TextView) mContainer.findViewById(C8207R.id.tvProcess);
        this.f69311m = textView;
        textView.setVisibility(8);
        this.f69313o = mContainer.findViewById(C8207R.id.rlcontainer);
    }

    @Override // com.chaoxing.mobile.group.ViewAttachment
    /* renamed from: c */
    public void mo38883c(final Attachment attachment, boolean clickable) {
        this.f69314p = attachment;
        if (attachment == null || attachment.getAttachmentType() != 26 || attachment.getAtt_voice() == null) {
            this.f46801c.setVisibility(8);
            this.f46801c.setOnClickListener(null);
            this.f46801c.setOnLongClickListener(null);
            return;
        }
        m74590q();
        AttVoice att_voice = attachment.getAtt_voice();
        this.f69309k.setText(m74592m(att_voice.getFileLength()));
        this.f69309k.setVisibility(0);
        this.f69310l.setText(m74593n(att_voice.getVoiceLength()));
        this.f69310l.setVisibility(0);
        this.f46801c.setOnClickListener(new ViewOnClickListenerC18944a());
        if (clickable) {
            this.f46801c.setOnLongClickListener(new ViewOnLongClickListenerC18945b());
        }
    }

    public View getRlcontainer() {
        return this.f69313o;
    }

    /* renamed from: l */
    public void m74591l() {
        this.f69313o.setBackgroundResource(C16970h.m65785g(this.f69306h, C8207R.drawable.bg_circle_border_ff0099ff));
        this.f69310l.setTextColor(C16970h.m65782d(this.f69306h, C8207R.color.textcolor_black));
        this.f69309k.setTextColor(C16970h.m65782d(this.f69306h, C8207R.color.CommentTextColor2));
    }

    /* renamed from: m */
    public String m74592m(long bytes) {
        long j11 = bytes / 1024;
        if (j11 <= 0) {
            return "" + bytes + NBSSpanMetricUnit.Byte;
        }
        long j12 = bytes / 1048576;
        if (j12 > 0) {
            return "" + j12 + C3734b.f7400h + (((bytes % 1048576) * 10) / 1048576) + NBSSpanMetricUnit.Megabytes;
        }
        return "" + j11 + C3734b.f7400h + (((bytes % 1024) * 10) / 1024) + NBSSpanMetricUnit.Kilobytes;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public void m74590q() {
        if (C37911g.m155910D(getContext()).m155933t(this.f69314p)) {
            if (C37911g.m155910D(getContext()).m155932q().m23292J().m23064M()) {
                this.f69308j.setImageResource(C8207R.drawable.icon_att_record_pause);
                return;
            } else {
                this.f69308j.setImageResource(C8207R.drawable.icon_att_pause);
                return;
            }
        }
        this.f69308j.setImageResource(C8207R.drawable.icon_att_record);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f69315q = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f69315q = false;
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int visibility) {
        super.onWindowVisibilityChanged(visibility);
        if (visibility == 0) {
            C37911g.m155910D(getContext()).m155928m(this.f69316r);
        } else {
            C37911g.m155910D(getContext()).m155924A(this.f69316r);
        }
    }

    public ViewAttachmentVoice(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f69316r = new C18946c();
        m74588o(context);
    }
}
