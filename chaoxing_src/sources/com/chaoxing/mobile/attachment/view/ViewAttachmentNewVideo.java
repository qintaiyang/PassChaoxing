package com.chaoxing.mobile.attachment.view;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import com.alibaba.android.arouter.utils.C3734b;
import com.bumptech.glide.load.engine.AbstractC5467h;
import com.bumptech.glide.request.C5576h;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8279R;
import com.chaoxing.mobile.attachment.bean.UploadAttachment;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.attachment.view.widget.VoicePlayProgressView;
import com.liulishuo.okdownload.core.download.C28841g;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import ie.C33962h;
import io.noties.markwon.image.C34306j;
import java.text.SimpleDateFormat;
import java.util.Objects;
import java.util.TimeZone;
import ne.C37916l;
import pe.InterfaceC38986g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ViewAttachmentNewVideo extends AttachmentView implements View.OnClickListener {

    /* renamed from: M */
    public static float f27537M = 690.0f;

    /* renamed from: N */
    public static float f27538N = 460.0f;

    /* renamed from: A */
    public boolean f27539A;

    /* renamed from: B */
    public ImageView f27540B;

    /* renamed from: C */
    public TextView f27541C;

    /* renamed from: D */
    public TextView f27542D;

    /* renamed from: E */
    public TextView f27543E;

    /* renamed from: F */
    public View f27544F;

    /* renamed from: G */
    public VoicePlayProgressView f27545G;

    /* renamed from: H */
    public View f27546H;

    /* renamed from: I */
    public View f27547I;

    /* renamed from: J */
    public int f27548J;

    /* renamed from: K */
    public int f27549K;

    /* renamed from: L */
    public InterfaceC38986g f27550L;

    /* renamed from: m */
    public Context f27551m;

    /* renamed from: n */
    public LayoutInflater f27552n;

    /* renamed from: o */
    public View f27553o;

    /* renamed from: p */
    public ImageView f27554p;

    /* renamed from: q */
    public ImageView f27555q;

    /* renamed from: r */
    public TextView f27556r;

    /* renamed from: s */
    public TextView f27557s;

    /* renamed from: t */
    public TextView f27558t;

    /* renamed from: u */
    public View f27559u;

    /* renamed from: v */
    public VoicePlayProgressView f27560v;

    /* renamed from: w */
    public TextView f27561w;

    /* renamed from: x */
    public View f27562x;

    /* renamed from: y */
    public String f27563y;

    /* renamed from: z */
    public int f27564z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.ViewAttachmentNewVideo$a */
    public class ViewOnClickListenerC8449a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AttVideo f27565a;

        public ViewOnClickListenerC8449a(AttVideo attVideo) {
            this.f27565a = attVideo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C33960f.m137134j(1000L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (!C33960f.m137135k(ViewAttachmentNewVideo.this.f27551m) || ((C33960f.m137129e(this.f27565a.getObjectId()) && C33960f.m137129e(this.f27565a.getObjectId2())) || this.f27565a.getFileLength() <= C28841g.f108546e)) {
                ViewAttachmentNewVideo.this.m32036s();
            } else {
                ViewAttachmentNewVideo.this.m32039x();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.ViewAttachmentNewVideo$b */
    public class ViewOnClickListenerC8450b implements View.OnClickListener {
        public ViewOnClickListenerC8450b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ViewAttachmentNewVideo.this.m32038w();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.view.ViewAttachmentNewVideo$c */
    public class DialogInterfaceOnClickListenerC8451c implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC8451c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            ViewAttachmentNewVideo.this.m31892d();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.view.ViewAttachmentNewVideo$d */
    public class DialogInterfaceOnClickListenerC8452d implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC8452d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            ViewAttachmentNewVideo.this.m32036s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.view.ViewAttachmentNewVideo$e */
    public class C8453e implements InterfaceC38986g {
        public C8453e() {
        }

        @Override // pe.InterfaceC38986g
        /* renamed from: e0 */
        public void mo32042e0(UploadAttachment uploadAttachment) {
            AttVideo att_video;
            if (uploadAttachment != null && uploadAttachment.getFrom() == ViewAttachmentNewVideo.this.f27564z && ViewAttachmentNewVideo.this.m32032o(uploadAttachment) && uploadAttachment.getAttachmentType() == ViewAttachmentNewVideo.this.f27118g.getAttachmentType() && C33960f.m137129e(ViewAttachmentNewVideo.this.f27118g.getAtt_video().getObjectId()) && C33960f.m137129e(ViewAttachmentNewVideo.this.f27118g.getAtt_video().getObjectId2()) && uploadAttachment.getAttachment() != null && (att_video = uploadAttachment.getAttachment().getAtt_video()) != null && !C33960f.m137129e(att_video.getFile_path()) && Objects.equals(att_video.getFile_path(), ViewAttachmentNewVideo.this.f27118g.getAtt_video().getFile_path())) {
                ViewAttachmentNewVideo.this.m32041z();
            }
        }

        @Override // pe.InterfaceC38986g
        /* renamed from: l0 */
        public void mo32043l0(UploadAttachment uploadAttachment, int i11, int i12) {
            AttVideo att_video;
            if (uploadAttachment != null && uploadAttachment.getFrom() == ViewAttachmentNewVideo.this.f27564z && ViewAttachmentNewVideo.this.m32032o(uploadAttachment) && uploadAttachment.getAttachmentType() == ViewAttachmentNewVideo.this.f27118g.getAttachmentType() && C33960f.m137129e(ViewAttachmentNewVideo.this.f27118g.getAtt_video().getObjectId()) && C33960f.m137129e(ViewAttachmentNewVideo.this.f27118g.getAtt_video().getObjectId2()) && uploadAttachment.getAttachment() != null && (att_video = uploadAttachment.getAttachment().getAtt_video()) != null && !C33960f.m137129e(att_video.getFile_path()) && Objects.equals(att_video.getFile_path(), ViewAttachmentNewVideo.this.f27118g.getAtt_video().getFile_path())) {
                ViewAttachmentNewVideo.this.m32030B(i11, i12);
            }
        }

        @Override // pe.InterfaceC38986g
        /* renamed from: n1 */
        public void mo32044n1(UploadAttachment uploadAttachment) throws NumberFormatException {
            AttVideo att_video;
            if (uploadAttachment == null || uploadAttachment.getFrom() != ViewAttachmentNewVideo.this.f27564z || !ViewAttachmentNewVideo.this.m32032o(uploadAttachment) || uploadAttachment.getAttachmentType() != ViewAttachmentNewVideo.this.f27118g.getAttachmentType() || !C33960f.m137129e(ViewAttachmentNewVideo.this.f27118g.getAtt_video().getObjectId()) || ViewAttachmentNewVideo.this.f27118g.getAtt_video().getFile_path() == null || uploadAttachment.getAttachment() == null || (att_video = uploadAttachment.getAttachment().getAtt_video()) == null || C33960f.m137129e(att_video.getFile_path()) || !Objects.equals(att_video.getFile_path(), ViewAttachmentNewVideo.this.f27118g.getAtt_video().getFile_path())) {
                return;
            }
            ViewAttachmentNewVideo.this.m32031C();
            att_video.setFile_path(null);
            ViewAttachmentNewVideo.this.f27118g.setAtt_video(att_video);
        }

        @Override // pe.InterfaceC38986g
        /* renamed from: t1 */
        public void mo32045t1(UploadAttachment uploadAttachment) throws NumberFormatException {
            AttVideo att_video;
            if (uploadAttachment != null && uploadAttachment.getFrom() == ViewAttachmentNewVideo.this.f27564z && ViewAttachmentNewVideo.this.m32032o(uploadAttachment) && uploadAttachment.getAttachmentType() == ViewAttachmentNewVideo.this.f27118g.getAttachmentType() && C33960f.m137129e(ViewAttachmentNewVideo.this.f27118g.getAtt_video().getObjectId()) && C33960f.m137129e(ViewAttachmentNewVideo.this.f27118g.getAtt_video().getObjectId2()) && uploadAttachment.getAttachment() != null && (att_video = uploadAttachment.getAttachment().getAtt_video()) != null && !C33960f.m137129e(att_video.getFile_path()) && Objects.equals(att_video.getFile_path(), ViewAttachmentNewVideo.this.f27118g.getAtt_video().getFile_path())) {
                ViewAttachmentNewVideo.this.m32029A();
            }
        }

        @Override // pe.InterfaceC38986g
        /* renamed from: v1 */
        public void mo32046v1(UploadAttachment uploadAttachment) {
            AttVideo att_video;
            if (uploadAttachment == null || uploadAttachment.getFrom() != ViewAttachmentNewVideo.this.f27564z || !ViewAttachmentNewVideo.this.m32032o(uploadAttachment) || uploadAttachment.getAttachmentType() != ViewAttachmentNewVideo.this.f27118g.getAttachmentType() || uploadAttachment.getAttachment() == null || (att_video = uploadAttachment.getAttachment().getAtt_video()) == null || C33960f.m137129e(att_video.getFile_path()) || !Objects.equals(att_video.getFile_path(), ViewAttachmentNewVideo.this.f27118g.getAtt_video().getFile_path())) {
                return;
            }
            ViewAttachmentNewVideo.this.m32040y();
        }
    }

    public ViewAttachmentNewVideo(Context context) {
        super(context);
        this.f27539A = false;
        this.f27550L = new C8453e();
        m32027t(context);
    }

    /* renamed from: t */
    private void m32027t(Context context) {
        this.f27551m = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f27552n = layoutInflaterFrom;
        this.f27553o = layoutInflaterFrom.inflate(C8279R.layout.lib_attachment_view_newvideo_file, (ViewGroup) null);
        addView(this.f27553o, new FrameLayout.LayoutParams(-1, -2));
        m32028u(this.f27553o);
    }

    /* renamed from: u */
    private void m32028u(View view) {
        this.f27555q = (ImageView) view.findViewById(C8279R.id.iv_remove);
        this.f27556r = (TextView) view.findViewById(C8279R.id.tvSize);
        this.f27542D = (TextView) view.findViewById(C8279R.id.tvSize_expend);
        this.f27559u = view.findViewById(C8279R.id.rlcontainer);
        this.f27547I = view.findViewById(C8279R.id.rlRight);
        this.f27546H = view.findViewById(C8279R.id.rl_expend);
        this.f27560v = (VoicePlayProgressView) view.findViewById(C8279R.id.vPlayProgressView);
        this.f27545G = (VoicePlayProgressView) view.findViewById(C8279R.id.vPlayProgressView_expend);
        this.f27561w = (TextView) view.findViewById(C8279R.id.tv_process);
        this.f27543E = (TextView) view.findViewById(C8279R.id.tv_process_expend);
        this.f27562x = view.findViewById(C8279R.id.rl_process);
        this.f27544F = view.findViewById(C8279R.id.rl_process_expend);
        this.f27562x.setVisibility(8);
        this.f27562x.setOnClickListener(this);
        this.f27562x.setClickable(false);
        this.f27544F.setOnClickListener(this);
        this.f27544F.setClickable(false);
        this.f27544F.setVisibility(8);
        this.f27540B = (ImageView) view.findViewById(C8279R.id.videoCover);
        this.f27541C = (TextView) view.findViewById(C8279R.id.tvTime);
        this.f27554p = (ImageView) view.findViewById(C8279R.id.ivImage);
        this.f27557s = (TextView) view.findViewById(C8279R.id.tvTitle);
        TextView textView = (TextView) view.findViewById(C8279R.id.tvProcess);
        this.f27558t = textView;
        textView.setVisibility(8);
        int width = (int) (C6515e.m23597b(C6515e.m23600e(getContext())).getWidth() - C6514d.m23592a(getContext(), 30.0f));
        this.f27548J = width;
        this.f27549K = (int) ((width / f27537M) * f27538N);
        if (this.f27539A) {
            this.f27546H.setVisibility(0);
            this.f27547I.setVisibility(8);
            this.f27562x.setVisibility(8);
            this.f27559u.setBackgroundColor(0);
            return;
        }
        this.f27546H.setVisibility(8);
        this.f27547I.setVisibility(0);
        this.f27562x.setVisibility(0);
        this.f27559u.setBackgroundResource(C8279R.drawable.lib_attachment_bg_circle_border_f4f5f6);
    }

    /* renamed from: A */
    public void m32029A() throws NumberFormatException {
        if (!this.f27539A) {
            this.f27560v.setShowProgress(false);
            this.f27556r.setText(C8279R.string.lib_attachment_voiceattachment_upload_notExist);
            this.f27556r.setTextColor(-50384);
            this.f27562x.setVisibility(8);
            this.f27562x.setClickable(false);
            if (C33960f.m137129e(this.f27118g.getAtt_video().getCoverUrl())) {
                return;
            }
            C33962h.m137153b(this.f27551m, this.f27118g.getAtt_video().getCoverUrl(), this.f27554p, C8279R.drawable.lib_attachment_bg_circle_border_f4f5f6);
            return;
        }
        this.f27545G.setShowProgress(false);
        this.f27542D.setText(C8279R.string.lib_attachment_voiceattachment_upload_notExist);
        this.f27542D.setTextColor(-50384);
        this.f27543E.setVisibility(4);
        this.f27544F.setVisibility(8);
        this.f27544F.setClickable(false);
        this.f27541C.setText(m32035r(this.f27118g.getAtt_video()));
        Point pointM32034q = m32034q(this.f27118g.getAtt_video());
        C5576h c5576hMo18337y = C5576h.m18358Y0(AbstractC5467h.f16001a).mo18336x0(C8279R.drawable.lib_attachment_bg_img_default).mo18257A(C8279R.drawable.lib_attachment_bg_img_default).mo18337y(C8279R.drawable.lib_attachment_bg_img_default);
        if (this.f27548J > 0 && this.f27549K > 0) {
            c5576hMo18337y.mo18334w0(pointM32034q.x, pointM32034q.y);
        }
        c5576hMo18337y.mo18308f();
        ViewGroup.LayoutParams layoutParams = this.f27540B.getLayoutParams();
        layoutParams.height = pointM32034q.y;
        layoutParams.width = pointM32034q.x;
        C33962h.m137157f(getContext(), this.f27118g.getAtt_video().getCoverUrl(), this.f27540B, c5576hMo18337y);
    }

    /* renamed from: B */
    public void m32030B(int i11, int i12) {
        if (this.f27539A) {
            this.f27545G.setShowProgress(true);
            this.f27545G.setImageResource(C8279R.drawable.lib_attachment_voice_upload_bg);
            long j11 = i12;
            this.f27545G.setMaxLength(j11);
            long j12 = i11;
            this.f27545G.setCurLength(j12);
            this.f27543E.setText(m32033p(j12) + "/" + m32033p(j11));
            this.f27543E.setTextColor(-6710887);
            this.f27543E.setVisibility(0);
            this.f27544F.setVisibility(0);
            this.f27543E.setText(((int) (((i11 * 1.0d) / i12) * 100.0d)) + C34306j.f129810a);
            this.f27544F.setClickable(false);
            return;
        }
        this.f27560v.setShowProgress(true);
        this.f27560v.setImageResource(C8279R.drawable.lib_attachment_voice_upload_bg);
        long j13 = i12;
        this.f27560v.setMaxLength(j13);
        long j14 = i11;
        this.f27560v.setCurLength(j14);
        this.f27556r.setText(m32033p(j14) + "/" + m32033p(j13));
        this.f27556r.setTextColor(-6710887);
        this.f27562x.setVisibility(0);
        this.f27561w.setVisibility(0);
        this.f27561w.setText(((int) (((i11 * 1.0d) / i12) * 100.0d)) + C34306j.f129810a);
        this.f27562x.setClickable(false);
    }

    /* renamed from: C */
    public void m32031C() throws NumberFormatException {
        if (!this.f27539A) {
            this.f27560v.setShowProgress(false);
            this.f27556r.setText(m32033p(this.f27118g.getAtt_video().getFileLength()));
            this.f27556r.setTextColor(-6710887);
            this.f27562x.setVisibility(8);
            this.f27562x.setClickable(false);
            if (C33960f.m137129e(this.f27118g.getAtt_video().getCoverUrl())) {
                return;
            }
            C33962h.m137153b(this.f27551m, this.f27118g.getAtt_video().getCoverUrl(), this.f27554p, C8279R.drawable.lib_attachment_bg_circle_border_f4f5f6);
            return;
        }
        this.f27545G.setShowProgress(false);
        this.f27542D.setText(m32033p(this.f27118g.getAtt_video().getFileLength()));
        this.f27542D.setTextColor(-6710887);
        this.f27543E.setVisibility(4);
        this.f27544F.setVisibility(8);
        this.f27544F.setClickable(false);
        this.f27541C.setText(m32035r(this.f27118g.getAtt_video()));
        Point pointM32034q = m32034q(this.f27118g.getAtt_video());
        C5576h c5576hMo18337y = C5576h.m18358Y0(AbstractC5467h.f16001a).mo18336x0(C8279R.drawable.lib_attachment_bg_img_default).mo18257A(C8279R.drawable.lib_attachment_bg_img_default).mo18337y(C8279R.drawable.lib_attachment_bg_img_default);
        if (this.f27548J > 0 && this.f27549K > 0) {
            c5576hMo18337y.mo18334w0(pointM32034q.x, pointM32034q.y);
        }
        c5576hMo18337y.mo18308f();
        ViewGroup.LayoutParams layoutParams = this.f27540B.getLayoutParams();
        layoutParams.height = pointM32034q.y;
        layoutParams.width = pointM32034q.x;
        C33962h.m137157f(getContext(), this.f27118g.getAtt_video().getCoverUrl(), this.f27540B, c5576hMo18337y);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27557s;
    }

    public View getRlcontainer() {
        return this.f27559u;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() throws NumberFormatException {
        Attachment attachment = this.f27118g;
        if (attachment == null || (!(attachment.getAttachmentType() == 29 || this.f27118g.getAttachmentType() == 28) || this.f27118g.getAtt_video() == null)) {
            this.f27553o.setVisibility(8);
            return;
        }
        AttVideo att_video = this.f27118g.getAtt_video();
        if (!this.f27539A) {
            this.f27554p.setImageResource(C8279R.drawable.lib_attachment_icon_video);
            if (C33960f.m137127c(att_video.getFileTitle())) {
                this.f27557s.setVisibility(8);
            } else {
                this.f27557s.setText(att_video.getFileTitle());
                this.f27557s.setVisibility(0);
            }
        }
        this.f27556r.setText(m32033p(att_video.getFileLength()));
        this.f27556r.setVisibility(0);
        if (this.f27539A) {
            this.f27541C.setText(m32035r(att_video));
            this.f27542D.setText(m32033p(att_video.getFileLength()));
            Point pointM32034q = m32034q(this.f27118g.getAtt_video());
            C5576h c5576hMo18337y = C5576h.m18358Y0(AbstractC5467h.f16001a).mo18336x0(C8279R.drawable.lib_attachment_bg_img_default).mo18257A(C8279R.drawable.lib_attachment_bg_img_default).mo18337y(C8279R.drawable.lib_attachment_bg_img_default);
            if (this.f27548J > 0 && this.f27549K > 0) {
                c5576hMo18337y.mo18334w0(pointM32034q.x, pointM32034q.y);
            }
            c5576hMo18337y.mo18308f();
            ViewGroup.LayoutParams layoutParams = this.f27540B.getLayoutParams();
            layoutParams.height = pointM32034q.y;
            layoutParams.width = pointM32034q.x;
            C33962h.m137157f(getContext(), this.f27118g.getAtt_video().getCoverUrl(), this.f27540B, c5576hMo18337y);
        } else if (!C33960f.m137129e(att_video.getCoverUrl())) {
            C33962h.m137153b(this.f27551m, att_video.getCoverUrl(), this.f27554p, C8279R.drawable.lib_attachment_bg_circle_border_f4f5f6);
        }
        setOnClickListener(new ViewOnClickListenerC8449a(att_video));
        m32037v();
        if (this.f27116e == 1) {
            this.f27555q.setVisibility(0);
            this.f27555q.setOnClickListener(new ViewOnClickListenerC8450b());
        } else {
            this.f27555q.setVisibility(8);
            this.f27555q.setOnClickListener(null);
        }
    }

    /* renamed from: o */
    public final boolean m32032o(UploadAttachment uploadAttachment) {
        if (uploadAttachment == null) {
            return false;
        }
        return Objects.equals(this.f27563y, uploadAttachment.getId());
    }

    /* renamed from: p */
    public String m32033p(long j11) {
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

    /* renamed from: q */
    public Point m32034q(AttVideo attVideo) throws NumberFormatException {
        int i11;
        int i12;
        Point point = new Point();
        if (attVideo == null || C33960f.m137129e(attVideo.getCoverUrl())) {
            point.x = this.f27548J;
            point.y = this.f27549K;
        } else {
            String coverUrl = attVideo.getCoverUrl();
            String queryParameter = Uri.parse(coverUrl).getQueryParameter("rw");
            String queryParameter2 = Uri.parse(coverUrl).getQueryParameter("rh");
            if (C33960f.m137129e(queryParameter) || C33960f.m137129e(queryParameter2)) {
                i11 = 0;
                i12 = 0;
            } else {
                i11 = Integer.parseInt(queryParameter);
                i12 = Integer.parseInt(queryParameter2);
            }
            if (i11 == 0 || i12 == 0) {
                int i13 = this.f27548J;
                point.x = i13;
                point.y = i13;
            } else if (i11 >= i12) {
                point.x = this.f27548J;
                point.y = this.f27549K;
            } else if (i11 < i12) {
                float f11 = f27537M + 120.0f;
                point.y = (int) f11;
                point.x = (int) ((f11 / i12) * i11);
            }
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f27559u.getLayoutParams();
        layoutParams.height = point.y;
        layoutParams.gravity = 1;
        return point;
    }

    public void setCurrentId(String str) {
        this.f27563y = str;
    }

    public void setExpend(boolean z11) {
        this.f27539A = z11;
        if (z11) {
            this.f27546H.setVisibility(0);
            this.f27547I.setVisibility(8);
            this.f27562x.setVisibility(8);
            this.f27559u.setBackgroundColor(0);
            return;
        }
        this.f27546H.setVisibility(8);
        this.f27547I.setVisibility(0);
        this.f27562x.setVisibility(0);
        this.f27559u.setBackgroundResource(C8279R.drawable.lib_attachment_bg_circle_border_f4f5f6);
    }

    public void setFrom(int i11) {
        this.f27564z = i11;
    }

    /* renamed from: v */
    public final void m32037v() throws NumberFormatException {
        this.f27553o.setVisibility(0);
        AttVideo att_video = this.f27118g.getAtt_video();
        if (att_video.getStatus() == 2) {
            m32029A();
            return;
        }
        if (this.f27539A) {
            if (!C33960f.m137129e(att_video.getObjectId2()) || !C33960f.m137129e(att_video.getObjectId())) {
                this.f27562x.setVisibility(8);
                this.f27562x.setClickable(false);
                this.f27556r.setText(m32033p(att_video.getFileLength()));
                this.f27556r.setVisibility(0);
                this.f27556r.setTextColor(-6710887);
                return;
            }
            int iMo31786a = C37916l.m156014b().mo31786a(this.f27118g, this.f27564z, this.f27563y);
            if (iMo31786a == 1) {
                this.f27545G.setImageResource(C8279R.drawable.lib_attachment_voice_upload_refresh_bg);
                this.f27543E.setText(C8279R.string.lib_attachment_voiceattachment_upload_failed);
                this.f27543E.setTextColor(-50384);
                this.f27544F.setVisibility(0);
                this.f27544F.setClickable(true);
                return;
            }
            if (iMo31786a == 0) {
                this.f27544F.setVisibility(8);
                this.f27543E.setVisibility(4);
                this.f27543E.setText(C8279R.string.lib_attachment_voiceattachment_wait_upload);
                this.f27543E.setTextColor(-6710887);
                this.f27544F.setClickable(false);
                return;
            }
            this.f27543E.setText(C8279R.string.lib_attachment_voiceattachment_unupload);
            this.f27543E.setTextColor(-50384);
            this.f27543E.setVisibility(4);
            this.f27545G.setImageResource(C8279R.drawable.lib_attachment_voice_upload_refresh_bg);
            this.f27544F.setVisibility(0);
            this.f27544F.setClickable(true);
            return;
        }
        if (!C33960f.m137129e(att_video.getObjectId2()) || !C33960f.m137129e(att_video.getObjectId())) {
            this.f27562x.setVisibility(8);
            this.f27562x.setClickable(false);
            this.f27556r.setText(m32033p(att_video.getFileLength()));
            this.f27556r.setVisibility(0);
            this.f27556r.setTextColor(-6710887);
            return;
        }
        int iMo31786a2 = C37916l.m156014b().mo31786a(this.f27118g, this.f27564z, this.f27563y);
        if (iMo31786a2 == 1) {
            this.f27560v.setImageResource(C8279R.drawable.lib_attachment_voice_upload_refresh_bg);
            this.f27543E.setText(C8279R.string.lib_attachment_voiceattachment_upload_failed);
            this.f27556r.setTextColor(-50384);
            this.f27562x.setVisibility(0);
            this.f27561w.setVisibility(8);
            this.f27562x.setClickable(true);
            return;
        }
        if (iMo31786a2 == 0) {
            this.f27562x.setVisibility(8);
            this.f27561w.setVisibility(8);
            this.f27543E.setText(C8279R.string.lib_attachment_voiceattachment_wait_upload);
            this.f27556r.setTextColor(-6710887);
            this.f27562x.setClickable(false);
            return;
        }
        this.f27543E.setText(C8279R.string.lib_attachment_voiceattachment_unupload);
        this.f27556r.setTextColor(-50384);
        this.f27561w.setVisibility(8);
        this.f27560v.setImageResource(C8279R.drawable.lib_attachment_voice_upload_refresh_bg);
        this.f27562x.setVisibility(0);
        this.f27562x.setClickable(true);
    }

    /* renamed from: w */
    public final void m32038w() {
        new DialogC8106g(this.f27551m).m31044y(C8279R.string.lib_attachment_delete_attachemt_message).m31021F(C8279R.string.lib_attachment_comment_cancle, null).m31026K(C8279R.string.lib_attachment_common_delete, new DialogInterfaceOnClickListenerC8451c()).show();
    }

    /* renamed from: x */
    public final void m32039x() {
        DialogC8106g dialogC8106g = new DialogC8106g(this.f27551m);
        dialogC8106g.m31044y(C8279R.string.lib_attachment_comment_no_wifi_message_without_size);
        dialogC8106g.m31021F(C8279R.string.lib_attachment_comment_cancle, null);
        dialogC8106g.m31026K(C8279R.string.lib_attachment_continuation, new DialogInterfaceOnClickListenerC8452d());
        dialogC8106g.show();
    }

    /* renamed from: y */
    public void m32040y() {
        if (this.f27539A) {
            this.f27545G.setShowProgress(true);
            this.f27545G.setImageResource(C8279R.drawable.lib_attachment_voice_upload_bg);
            this.f27544F.setVisibility(0);
            this.f27543E.setVisibility(0);
            this.f27544F.setClickable(false);
            return;
        }
        this.f27560v.setShowProgress(true);
        this.f27560v.setImageResource(C8279R.drawable.lib_attachment_voice_upload_bg);
        this.f27562x.setVisibility(0);
        this.f27561w.setVisibility(0);
        this.f27562x.setClickable(false);
    }

    /* renamed from: z */
    public void m32041z() {
        if (this.f27539A) {
            this.f27545G.setShowProgress(false);
            this.f27545G.setImageResource(C8279R.drawable.lib_attachment_voice_upload_refresh_bg);
            this.f27543E.setText(C8279R.string.lib_attachment_voiceattachment_upload_failed);
            this.f27543E.setTextColor(-50384);
            this.f27544F.setVisibility(0);
            this.f27543E.setVisibility(0);
            this.f27544F.setClickable(true);
            return;
        }
        this.f27560v.setShowProgress(false);
        this.f27560v.setImageResource(C8279R.drawable.lib_attachment_voice_upload_refresh_bg);
        this.f27543E.setText(C8279R.string.lib_attachment_voiceattachment_upload_failed);
        this.f27543E.setTextColor(-50384);
        this.f27562x.setVisibility(0);
        this.f27561w.setVisibility(8);
        this.f27562x.setClickable(true);
    }

    @Override // android.view.View.OnClickListener
    @RequiresApi(api = 19)
    public void onClick(View view) throws NumberFormatException {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f27562x || view == this.f27544F) {
            C37916l.m156014b().mo31787b(this.f27118g, this.f27563y, this.f27564z);
            m32037v();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i11) {
        super.onWindowVisibilityChanged(i11);
        if (i11 == 0) {
            if (C37916l.m156014b() != null) {
                C37916l.m156014b().mo156060q(this.f27550L);
            }
        } else if (C37916l.m156014b() != null) {
            C37916l.m156014b().mo156058k(this.f27550L);
        }
    }

    /* renamed from: r */
    public final String m32035r(AttVideo attVideo) {
        SimpleDateFormat simpleDateFormat;
        long videoLength = attVideo.getVideoLength();
        if (videoLength / ((attVideo.getFileLength() / 1024.0f) / 1024.0f) <= 200.0f) {
            videoLength *= 1000;
        }
        if (videoLength >= 3600000) {
            simpleDateFormat = new SimpleDateFormat("HH:mm:ss");
        } else {
            simpleDateFormat = new SimpleDateFormat("mm:ss");
        }
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+00:00"));
        return simpleDateFormat.format(Long.valueOf(videoLength));
    }

    /* renamed from: s */
    public final void m32036s() {
        C37916l.m156016d().mo156048n(getContext(), this.f27118g);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }

    public ViewAttachmentNewVideo(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27539A = false;
        this.f27550L = new C8453e();
        m32027t(context);
    }
}
