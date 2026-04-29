package com.chaoxing.mobile.attachment.view;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8279R;
import com.chaoxing.mobile.attachment.bean.UploadAttachment;
import com.chaoxing.mobile.attachment.callback.IAttVoiceManager;
import com.chaoxing.mobile.attachment.model.AttVoice;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.TimeZone;
import ne.C37916l;
import pe.InterfaceC38986g;
import pe.InterfaceC38987h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ViewAttachmentNewVoice extends AttachmentView implements View.OnClickListener, SeekBar.OnSeekBarChangeListener {

    /* renamed from: A */
    public int f27571A;

    /* renamed from: B */
    public int f27572B;

    /* renamed from: C */
    public View f27573C;

    /* renamed from: D */
    public ProgressBar f27574D;

    /* renamed from: E */
    public TextView f27575E;

    /* renamed from: F */
    public TextView f27576F;

    /* renamed from: G */
    public AnimationDrawable f27577G;

    /* renamed from: H */
    public boolean f27578H;

    /* renamed from: I */
    public TextView f27579I;

    /* renamed from: J */
    public Attachment f27580J;

    /* renamed from: K */
    public InterfaceC38987h f27581K;

    /* renamed from: L */
    public InterfaceC38986g f27582L;

    /* renamed from: m */
    public Context f27583m;

    /* renamed from: n */
    public LayoutInflater f27584n;

    /* renamed from: o */
    public View f27585o;

    /* renamed from: p */
    public ImageView f27586p;

    /* renamed from: q */
    public ImageView f27587q;

    /* renamed from: r */
    public TextView f27588r;

    /* renamed from: s */
    public TextView f27589s;

    /* renamed from: t */
    public View f27590t;

    /* renamed from: u */
    public ImageView f27591u;

    /* renamed from: v */
    public DialogC8106g f27592v;

    /* renamed from: w */
    public boolean f27593w;

    /* renamed from: x */
    public InterfaceC8462i f27594x;

    /* renamed from: y */
    public boolean f27595y;

    /* renamed from: z */
    public String f27596z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.ViewAttachmentNewVoice$a */
    public class ViewOnClickListenerC8454a implements View.OnClickListener {
        public ViewOnClickListenerC8454a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            IAttVoiceManager iAttVoiceManagerM156015c = C37916l.m156015c();
            ViewAttachmentNewVoice viewAttachmentNewVoice = ViewAttachmentNewVoice.this;
            iAttVoiceManagerM156015c.mo31793m(viewAttachmentNewVoice, viewAttachmentNewVoice.f27580J);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.ViewAttachmentNewVoice$b */
    public class ViewOnClickListenerC8455b implements View.OnClickListener {
        public ViewOnClickListenerC8455b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ViewAttachmentNewVoice.this.m32048E();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.view.ViewAttachmentNewVoice$c */
    public class DialogInterfaceOnClickListenerC8456c implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC8456c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            C37916l.m156015c().mo31790f(ViewAttachmentNewVoice.this.f27580J);
            ViewAttachmentNewVoice.this.m31892d();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.view.ViewAttachmentNewVoice$d */
    public class C8457d implements InterfaceC38987h {
        public C8457d() {
        }

        @Override // pe.InterfaceC38987h
        public void onChanged() {
            ViewAttachmentNewVoice.this.m32067G();
        }

        @Override // pe.InterfaceC38987h
        /* renamed from: a */
        public void mo32076a(int i11, int i12) {
            C37916l.m156015c().mo31789d(ViewAttachmentNewVoice.this.f27580J);
            IAttVoiceManager.VoicePlayStatus voicePlayStatus = IAttVoiceManager.VoicePlayStatus.PLAY;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.view.ViewAttachmentNewVoice$e */
    public class C8458e implements InterfaceC38986g {
        public C8458e() {
        }

        /* renamed from: a */
        public final void m32077a(Attachment attachment) {
            List<Attachment> listMo31951a;
            if (ViewAttachmentNewVoice.this.f27594x == null || (listMo31951a = ViewAttachmentNewVoice.this.f27594x.mo31951a()) == null || listMo31951a.isEmpty()) {
                return;
            }
            AttVoice att_voice = ViewAttachmentNewVoice.this.f27580J.getAtt_voice();
            for (int i11 = 0; i11 < listMo31951a.size(); i11++) {
                AttVoice att_voice2 = listMo31951a.get(i11).getAtt_voice();
                if (C33960f.m137127c(att_voice2.getObjectId2()) && C33960f.m137127c(att_voice2.getObjectId()) && Objects.equals(att_voice.getLocal_Path(), att_voice2.getLocal_Path())) {
                    att_voice2.setLocal_Path(null);
                    att_voice2.setObjectId(attachment.getAtt_voice().getObjectId());
                    att_voice2.setObjectId2(attachment.getAtt_voice().getObjectId2());
                }
            }
        }

        @Override // pe.InterfaceC38986g
        /* renamed from: e0 */
        public void mo32042e0(UploadAttachment uploadAttachment) {
            AttVoice att_voice;
            if (uploadAttachment != null && uploadAttachment.getFrom() == ViewAttachmentNewVoice.this.f27571A && ViewAttachmentNewVoice.this.m32060t(uploadAttachment) && uploadAttachment.getAttachmentType() == ViewAttachmentNewVoice.this.f27580J.getAttachmentType() && C33960f.m137129e(ViewAttachmentNewVoice.this.f27580J.getAtt_voice().getObjectId()) && C33960f.m137129e(ViewAttachmentNewVoice.this.f27580J.getAtt_voice().getObjectId2()) && uploadAttachment.getAttachment() != null && (att_voice = uploadAttachment.getAttachment().getAtt_voice()) != null && Objects.equals(att_voice.getLocal_Path(), ViewAttachmentNewVoice.this.f27580J.getAtt_voice().getLocal_Path())) {
                ViewAttachmentNewVoice.this.m32068H();
            }
        }

        @Override // pe.InterfaceC38986g
        /* renamed from: l0 */
        public void mo32043l0(UploadAttachment uploadAttachment, int i11, int i12) {
            AttVoice att_voice;
            if (uploadAttachment != null && uploadAttachment.getFrom() == ViewAttachmentNewVoice.this.f27571A && ViewAttachmentNewVoice.this.m32060t(uploadAttachment) && uploadAttachment.getAttachmentType() == ViewAttachmentNewVoice.this.f27580J.getAttachmentType() && C33960f.m137129e(ViewAttachmentNewVoice.this.f27580J.getAtt_voice().getObjectId()) && C33960f.m137129e(ViewAttachmentNewVoice.this.f27580J.getAtt_voice().getObjectId2()) && uploadAttachment.getAttachment() != null && (att_voice = uploadAttachment.getAttachment().getAtt_voice()) != null && Objects.equals(att_voice.getLocal_Path(), ViewAttachmentNewVoice.this.f27580J.getAtt_voice().getLocal_Path())) {
                ViewAttachmentNewVoice.this.m32070J(i11, i12);
            }
        }

        @Override // pe.InterfaceC38986g
        /* renamed from: n1 */
        public void mo32044n1(UploadAttachment uploadAttachment) {
            AttVoice att_voice;
            if (uploadAttachment != null && uploadAttachment.getFrom() == ViewAttachmentNewVoice.this.f27571A && ViewAttachmentNewVoice.this.m32060t(uploadAttachment) && uploadAttachment.getAttachmentType() == ViewAttachmentNewVoice.this.f27580J.getAttachmentType() && C33960f.m137129e(ViewAttachmentNewVoice.this.f27580J.getAtt_voice().getObjectId()) && !C33960f.m137129e(ViewAttachmentNewVoice.this.f27580J.getAtt_voice().getLocal_Path()) && uploadAttachment.getAttachment() != null && (att_voice = uploadAttachment.getAttachment().getAtt_voice()) != null && Objects.equals(att_voice.getLocal_Path(), ViewAttachmentNewVoice.this.f27580J.getAtt_voice().getLocal_Path())) {
                ViewAttachmentNewVoice.this.m32071K();
                m32077a(uploadAttachment.getAttachment());
                att_voice.setLocal_Path(null);
                ViewAttachmentNewVoice.this.f27580J.setAtt_voice(att_voice);
            }
        }

        @Override // pe.InterfaceC38986g
        /* renamed from: t1 */
        public void mo32045t1(UploadAttachment uploadAttachment) {
            if (uploadAttachment != null && uploadAttachment.getFrom() == ViewAttachmentNewVoice.this.f27571A && ViewAttachmentNewVoice.this.m32060t(uploadAttachment) && uploadAttachment.getAttachmentType() == ViewAttachmentNewVoice.this.f27580J.getAttachmentType() && C33960f.m137129e(ViewAttachmentNewVoice.this.f27580J.getAtt_voice().getObjectId()) && C33960f.m137129e(ViewAttachmentNewVoice.this.f27580J.getAtt_voice().getObjectId2()) && uploadAttachment.getAttachment() != null) {
                ViewAttachmentNewVoice.this.f27580J.getAtt_voice().setStatus(2);
                ViewAttachmentNewVoice.this.m32069I();
            }
        }

        @Override // pe.InterfaceC38986g
        /* renamed from: v1 */
        public void mo32046v1(UploadAttachment uploadAttachment) {
            AttVoice att_voice;
            if (uploadAttachment != null && uploadAttachment.getFrom() == ViewAttachmentNewVoice.this.f27571A && ViewAttachmentNewVoice.this.m32060t(uploadAttachment) && uploadAttachment.getAttachmentType() == ViewAttachmentNewVoice.this.f27580J.getAttachmentType() && uploadAttachment.getAttachment() != null && (att_voice = uploadAttachment.getAttachment().getAtt_voice()) != null && Objects.equals(att_voice.getLocal_Path(), ViewAttachmentNewVoice.this.f27580J.getAtt_voice().getLocal_Path())) {
                ViewAttachmentNewVoice.this.m32066F();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.view.ViewAttachmentNewVoice$f */
    public class DialogInterfaceOnClickListenerC8459f implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f27602a;

        public DialogInterfaceOnClickListenerC8459f(String str) {
            this.f27602a = str;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            String strM31034o = ViewAttachmentNewVoice.this.f27592v.m31034o();
            if (!Objects.equals(strM31034o, this.f27602a)) {
                ViewAttachmentNewVoice.this.f27580J.getAtt_voice().setFileTitle(strM31034o);
                ViewAttachmentNewVoice.this.f27580J.getAtt_voice().setTitleEdited(1);
                ViewAttachmentNewVoice.this.f27589s.setText(strM31034o);
                C37916l.m156015c().mo31788c(ViewAttachmentNewVoice.this.f27596z, ViewAttachmentNewVoice.this.f27580J);
            }
            ViewAttachmentNewVoice.this.f27592v.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.view.ViewAttachmentNewVoice$g */
    public class C8460g implements TextWatcher {

        /* renamed from: d */
        public static final int f27604d = 16;

        /* renamed from: a */
        public int f27605a;

        /* renamed from: b */
        public int f27606b;

        public C8460g() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            this.f27605a = i11;
            this.f27606b = i13;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String strSubstring;
            String string = editable.toString();
            if (!C33960f.m137129e(editable.toString())) {
                ViewAttachmentNewVoice.this.f27592v.m31033n().setClickable(true);
                ViewAttachmentNewVoice.this.f27592v.m31033n().setTextColor(Color.parseColor("#ff0098fe"));
                if (string.length() > 16) {
                    int i11 = this.f27605a;
                    int i12 = this.f27606b;
                    if (i11 + i12 < 16) {
                        strSubstring = string.substring(i11 + i12);
                    } else {
                        strSubstring = "";
                    }
                    String strSubstring2 = string.substring(0, 16 - strSubstring.length());
                    ViewAttachmentNewVoice.this.f27592v.m31035p().setText(strSubstring2 + strSubstring);
                    ViewAttachmentNewVoice.this.f27592v.m31035p().setSelection(strSubstring2.length());
                    ViewAttachmentNewVoice viewAttachmentNewVoice = ViewAttachmentNewVoice.this;
                    Toast toastM32065D = viewAttachmentNewVoice.m32065D(viewAttachmentNewVoice.f27583m, "最多输入16个字");
                    toastM32065D.setGravity(17, 0, 0);
                    toastM32065D.show();
                    return;
                }
                return;
            }
            ViewAttachmentNewVoice.this.f27592v.m31033n().setClickable(false);
            ViewAttachmentNewVoice.this.f27592v.m31033n().setTextColor(Color.parseColor("#666666"));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.ViewAttachmentNewVoice$h */
    public class RunnableC8461h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC8461h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8162a.m31305e(ViewAttachmentNewVoice.this.f27592v.m31035p());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.view.ViewAttachmentNewVoice$i */
    public interface InterfaceC8462i {
        /* renamed from: a */
        List<Attachment> mo31951a();
    }

    public ViewAttachmentNewVoice(Context context) {
        super(context);
        this.f27572B = 0;
        this.f27578H = false;
        this.f27581K = new C8457d();
        this.f27582L = new C8458e();
        m32061y(context);
    }

    /* renamed from: u */
    public final void m32072u() {
        this.f27580J = null;
        Attachment attachment = this.f27118g;
        if (attachment == null) {
            return;
        }
        if (attachment.getAttachmentType() == 26 && this.f27118g.getAtt_voice() != null) {
            this.f27580J = this.f27118g;
        } else if (this.f27118g.getAttachmentType() == 18) {
            this.f27580J = C37916l.m156016d().mo156051q(this.f27118g);
        }
    }

    /* renamed from: x */
    public String m32075x(long j11) {
        int i11 = ((int) j11) / 3600;
        long j12 = j11 % 3600;
        int i12 = (int) (j12 / 60);
        int i13 = (int) (j12 % 60);
        String str = "";
        if (i11 > 0) {
            str = "" + i11 + "时";
        }
        if (i12 > 0) {
            str = str + i12 + "分";
        }
        if (i13 <= 0) {
            return str;
        }
        return str + i13 + "秒";
    }

    /* renamed from: C */
    private void m32047C() {
        AttVoice att_voice = this.f27580J.getAtt_voice();
        if (att_voice.getStatus() == 2) {
            m32069I();
            return;
        }
        if (!C33960f.m137129e(att_voice.getObjectId2()) || !C33960f.m137129e(att_voice.getObjectId())) {
            this.f27573C.setVisibility(8);
            return;
        }
        int iMo31786a = C37916l.m156015c().mo31786a(this.f27580J, this.f27571A, this.f27596z);
        if (iMo31786a == 1) {
            m32068H();
            return;
        }
        if (iMo31786a == 0) {
            this.f27573C.setVisibility(0);
            this.f27575E.setText(C8279R.string.lib_attachment_voiceattachment_wait_upload);
            this.f27575E.setTextColor(-10066330);
            this.f27576F.setVisibility(8);
            return;
        }
        this.f27573C.setVisibility(0);
        this.f27575E.setText(C8279R.string.lib_attachment_voiceattachment_unupload);
        this.f27575E.setTextColor(-50384);
        this.f27576F.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E */
    public void m32048E() {
        new DialogC8106g(this.f27583m).m31044y(C8279R.string.lib_attachment_delete_attachemt_message).m31021F(C8279R.string.lib_attachment_comment_cancle, null).m31026K(C8279R.string.lib_attachment_common_delete, new DialogInterfaceOnClickListenerC8456c()).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public boolean m32060t(UploadAttachment uploadAttachment) {
        if (uploadAttachment == null) {
            return false;
        }
        return Objects.equals(this.f27596z, uploadAttachment.getId());
    }

    /* renamed from: y */
    private void m32061y(Context context) {
        this.f27583m = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f27584n = layoutInflaterFrom;
        this.f27585o = layoutInflaterFrom.inflate(C8279R.layout.lib_attachment_view_newvoice_file, (ViewGroup) null);
        addView(this.f27585o, new FrameLayout.LayoutParams(-1, -2));
        m32062z(this.f27585o);
    }

    /* renamed from: z */
    private void m32062z(View view) {
        this.f27586p = (ImageView) view.findViewById(C8279R.id.ivImage);
        this.f27587q = (ImageView) findViewById(C8279R.id.iv_remove);
        this.f27588r = (TextView) view.findViewById(C8279R.id.tvSize);
        this.f27589s = (TextView) view.findViewById(C8279R.id.tvTitle);
        this.f27579I = (TextView) view.findViewById(C8279R.id.tv_time);
        this.f27590t = view.findViewById(C8279R.id.rlcontainer);
        this.f27591u = (ImageView) view.findViewById(C8279R.id.iv_modify);
        this.f27573C = view.findViewById(C8279R.id.ll_progess);
        ProgressBar progressBar = (ProgressBar) view.findViewById(C8279R.id.f27080pb);
        this.f27574D = progressBar;
        progressBar.setProgress(0);
        this.f27575E = (TextView) view.findViewById(C8279R.id.tvStatus);
        this.f27576F = (TextView) view.findViewById(C8279R.id.tvUploadProcess);
        this.f27591u.setVisibility(8);
        this.f27591u.setOnClickListener(this);
        this.f27573C.setOnClickListener(this);
        this.f27573C.setClickable(false);
    }

    /* renamed from: A */
    public final void m32063A() {
        String fileTitle = this.f27580J.getAtt_voice().getFileTitle();
        String str = this.f27580J.getAtt_voice().getTitleEdited() == 0 ? "" : fileTitle;
        if (this.f27592v == null) {
            this.f27592v = new DialogC8106g(this.f27583m);
        }
        this.f27592v.m31043x(false);
        this.f27592v.m31039t(C8279R.string.lib_attachment_voiceattachment_update_title).m31041v(str).m31026K(C8279R.string.lib_attachment_ok, new DialogInterfaceOnClickListenerC8459f(fileTitle)).m31021F(C8279R.string.lib_attachment_comment_cancle, null);
        if (this.f27580J.getAtt_voice().getTitleEdited() == 0) {
            this.f27592v.m31033n().setClickable(false);
            this.f27592v.m31033n().setTextColor(Color.parseColor("#666666"));
        }
        this.f27592v.m31035p().addTextChangedListener(new C8460g());
        this.f27592v.show();
        new Handler().postDelayed(new RunnableC8461h(), 150L);
    }

    /* renamed from: D */
    public final Toast m32065D(Context context, String str) {
        Toast toast = new Toast(context);
        toast.setGravity(80, 0, 100);
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setBackgroundResource(C8279R.drawable.lib_attachment_bg_toast);
        textView.setTextSize(14.0f);
        textView.setPadding((int) C6514d.m23592a(context, 12.0f), (int) C6514d.m23592a(context, 10.0f), (int) C6514d.m23592a(context, 12.0f), (int) C6514d.m23592a(context, 10.0f));
        textView.setTextColor(-1);
        textView.setMaxWidth((int) (C6515e.m23597b(C6515e.m23600e(getContext())).getWidth() - C6514d.m23592a(context, 40.0f)));
        textView.setGravity(17);
        toast.setView(textView);
        toast.setDuration(0);
        return toast;
    }

    /* renamed from: F */
    public void m32066F() {
        if (this.f27578H) {
            this.f27573C.setClickable(false);
            this.f27573C.setVisibility(0);
            this.f27574D.setMax((int) this.f27580J.getAtt_voice().getFileLength());
            this.f27574D.setProgress(0);
            this.f27575E.setText("正在上传...");
            this.f27575E.setTextColor(-10066330);
            this.f27576F.setVisibility(0);
            this.f27576F.setText(m32073v(0L) + "/" + m32073v(this.f27580J.getAtt_voice().getFileLength()));
        }
    }

    /* renamed from: G */
    public final void m32067G() {
        if (this.f27595y) {
            IAttVoiceManager.VoicePlayStatus voicePlayStatusMo31789d = C37916l.m156015c().mo31789d(this.f27580J);
            if (voicePlayStatusMo31789d == IAttVoiceManager.VoicePlayStatus.PLAY) {
                this.f27573C.setVisibility(8);
                this.f27586p.setImageResource(C8279R.drawable.lib_attachment_anim_voice_play);
                ((AnimationDrawable) this.f27586p.getDrawable()).start();
            } else {
                if (voicePlayStatusMo31789d == IAttVoiceManager.VoicePlayStatus.PAUSE) {
                    if (this.f27586p.getDrawable() instanceof AnimationDrawable) {
                        ((AnimationDrawable) this.f27586p.getDrawable()).stop();
                    }
                    this.f27573C.setVisibility(8);
                    this.f27586p.setImageResource(C8279R.drawable.lib_attachment_icon_attach_voice_pause);
                    return;
                }
                if (this.f27586p.getDrawable() instanceof AnimationDrawable) {
                    ((AnimationDrawable) this.f27586p.getDrawable()).stop();
                }
                this.f27573C.setVisibility(8);
                this.f27586p.setImageResource(C8279R.drawable.lib_attachment_icon_attach_voice_pause);
            }
        }
    }

    /* renamed from: H */
    public void m32068H() {
        if (this.f27578H) {
            this.f27573C.setClickable(true);
            this.f27573C.setVisibility(0);
            this.f27575E.setText(C8279R.string.lib_attachment_voiceattachment_upload_failed);
            this.f27575E.setTextColor(-50384);
            this.f27576F.setVisibility(8);
        }
    }

    /* renamed from: I */
    public void m32069I() {
        if (this.f27578H) {
            this.f27573C.setClickable(false);
            this.f27573C.setVisibility(0);
            this.f27574D.setProgress(0);
            this.f27575E.setText(C8279R.string.lib_attachment_voiceattachment_upload_notExist);
            this.f27575E.setTextColor(-50384);
            this.f27576F.setVisibility(8);
        }
    }

    /* renamed from: J */
    public void m32070J(int i11, int i12) {
        if (this.f27578H) {
            this.f27573C.setClickable(false);
            this.f27573C.setVisibility(0);
            this.f27575E.setText("正在上传...");
            this.f27575E.setTextColor(-10066330);
            this.f27576F.setVisibility(0);
            this.f27576F.setText(m32073v(i11) + "/" + m32073v(i12));
            this.f27574D.setProgress(i11);
        }
    }

    /* renamed from: K */
    public void m32071K() {
        if (this.f27578H) {
            this.f27573C.setClickable(false);
            this.f27573C.setVisibility(8);
        }
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27589s;
    }

    public List<Attachment> getPlayList() {
        InterfaceC8462i interfaceC8462i = this.f27594x;
        return interfaceC8462i != null ? interfaceC8462i.mo31951a() : new ArrayList();
    }

    public View getRlcontainer() {
        return this.f27590t;
    }

    public void setCanEdit(boolean z11) {
        this.f27593w = z11;
        if (z11) {
            this.f27591u.setVisibility(0);
        } else {
            this.f27591u.setVisibility(8);
        }
    }

    public void setCurrentId(String str) {
        this.f27596z = str;
    }

    public void setFrom(int i11) {
        this.f27571A = i11;
    }

    public void setPlaylistCallback(InterfaceC8462i interfaceC8462i) {
        this.f27594x = interfaceC8462i;
    }

    public void setShowProgress(boolean z11) {
        this.f27578H = z11;
    }

    /* renamed from: v */
    public String m32073v(long j11) {
        long j12 = j11 / 1024;
        if (j12 <= 0) {
            return "" + j11 + NBSSpanMetricUnit.Byte;
        }
        long j13 = j11 / 1073741824;
        if (j13 > 0) {
            return "" + j13 + C3734b.f7400h + (((j11 % 1073741824) * 10) / 1073741824) + "GB";
        }
        long j14 = j11 / 1048576;
        if (j14 > 0) {
            return "" + j14 + C3734b.f7400h + (((j11 % 1048576) * 10) / 1048576) + NBSSpanMetricUnit.Megabytes;
        }
        return "" + j12 + C3734b.f7400h + (((j11 % 1024) * 10) / 1024) + NBSSpanMetricUnit.Kilobytes;
    }

    /* renamed from: B */
    public final String m32064B(String str) {
        int iLastIndexOf;
        if (!C33960f.m137127c(str) && (iLastIndexOf = str.lastIndexOf(C3734b.f7400h)) > 0) {
            String strSubstring = str.substring(iLastIndexOf + 1);
            if ("mp3".equals(strSubstring) || "wav".equals(strSubstring) || "ogg".equals(strSubstring) || "amr".equals(strSubstring) || "mp3pro".equals(strSubstring) || "ra".equals(strSubstring) || "rma".equals(strSubstring) || "real".equals(strSubstring) || "midi".equals(strSubstring) || "mid".equals(strSubstring) || "mod".equals(strSubstring) || "flac".equals(strSubstring) || "ape".equals(strSubstring) || "aac".equals(strSubstring) || "aiff".equals(strSubstring) || "m4a".equals(strSubstring) || "wav".equals(strSubstring) || "wma".equals(strSubstring)) {
                return str.substring(0, iLastIndexOf);
            }
        }
        return str;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        m32072u();
        Attachment attachment = this.f27580J;
        if (attachment != null && attachment.getAttachmentType() == 26 && this.f27580J.getAtt_voice() != null) {
            m32067G();
            AttVoice att_voice = this.f27580J.getAtt_voice();
            this.f27588r.setText(m32073v(att_voice.getFileLength()));
            this.f27588r.setVisibility(0);
            String strM32064B = "无标题";
            if (att_voice.getTitleEdited() == 0) {
                this.f27589s.setText("无标题");
            } else {
                String fileTitle = att_voice.getFileTitle();
                TextView textView = this.f27589s;
                if (!C33960f.m137127c(fileTitle)) {
                    strM32064B = m32064B(fileTitle);
                }
                textView.setText(strM32064B);
            }
            this.f27589s.setVisibility(0);
            if (att_voice.getVoiceLength() == 0) {
                this.f27579I.setVisibility(8);
            } else {
                this.f27579I.setVisibility(0);
                this.f27579I.setText(m32074w(att_voice.getVoiceLength() * 1000));
            }
            setOnClickListener(new ViewOnClickListenerC8454a());
            if (C33960f.m137129e(att_voice.getObjectId2()) && C33960f.m137129e(att_voice.getObjectId()) && this.f27578H) {
                this.f27589s.setVisibility(0);
                m32047C();
            } else {
                this.f27573C.setVisibility(8);
            }
            if (this.f27116e == 1) {
                this.f27587q.setVisibility(0);
                this.f27587q.setOnClickListener(new ViewOnClickListenerC8455b());
                return;
            } else {
                this.f27587q.setVisibility(8);
                this.f27587q.setOnClickListener(null);
                return;
            }
        }
        this.f27585o.setVisibility(8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f27595y = true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f27573C) {
            C37916l.m156015c().mo31787b(this.f27580J, this.f27596z, this.f27571A);
            m32047C();
        } else if (view == this.f27591u) {
            m32063A();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f27595y = false;
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i11) {
        super.onWindowVisibilityChanged(i11);
        if (i11 == 0) {
            C37916l.m156015c().mo31791h(this.f27581K);
            try {
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            C37916l.m156015c().mo31792l(this.f27582L);
            this.f27581K.onChanged();
            return;
        }
        C37916l.m156015c().mo31795o(this.f27581K);
        C37916l.m156015c().mo31794n(this.f27582L);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }

    /* renamed from: w */
    public String m32074w(long j11) {
        SimpleDateFormat simpleDateFormat;
        if (j11 >= 3600000) {
            simpleDateFormat = new SimpleDateFormat("H:mm:ss");
        } else {
            simpleDateFormat = new SimpleDateFormat("mm:ss");
        }
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+00:00"));
        return simpleDateFormat.format(Long.valueOf(j11));
    }

    public ViewAttachmentNewVoice(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27572B = 0;
        this.f27578H = false;
        this.f27581K = new C8457d();
        this.f27582L = new C8458e();
        m32061y(context);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
    }
}
