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
import com.alibaba.android.arouter.utils.C3734b;
import com.bumptech.glide.load.engine.AbstractC5467h;
import com.bumptech.glide.request.C5576h;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8279R;
import com.chaoxing.mobile.attachment.model.AttNoteVideo;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.liulishuo.okdownload.core.download.C28841g;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import ie.C33962h;
import java.text.SimpleDateFormat;
import java.util.TimeZone;
import ne.C37916l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ViewAttachmentNoteVideo extends AttachmentView {

    /* renamed from: E */
    public static float f27608E = 690.0f;

    /* renamed from: F */
    public static float f27609F = 460.0f;

    /* renamed from: A */
    public View f27610A;

    /* renamed from: B */
    public View f27611B;

    /* renamed from: C */
    public int f27612C;

    /* renamed from: D */
    public int f27613D;

    /* renamed from: m */
    public Context f27614m;

    /* renamed from: n */
    public LayoutInflater f27615n;

    /* renamed from: o */
    public View f27616o;

    /* renamed from: p */
    public ImageView f27617p;

    /* renamed from: q */
    public ImageView f27618q;

    /* renamed from: r */
    public TextView f27619r;

    /* renamed from: s */
    public TextView f27620s;

    /* renamed from: t */
    public View f27621t;

    /* renamed from: u */
    public String f27622u;

    /* renamed from: v */
    public int f27623v;

    /* renamed from: w */
    public boolean f27624w;

    /* renamed from: x */
    public ImageView f27625x;

    /* renamed from: y */
    public TextView f27626y;

    /* renamed from: z */
    public TextView f27627z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.ViewAttachmentNoteVideo$a */
    public class ViewOnClickListenerC8463a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AttNoteVideo f27628a;

        public ViewOnClickListenerC8463a(AttNoteVideo attNoteVideo) {
            this.f27628a = attNoteVideo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C33960f.m137134j(1000L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (!C33960f.m137135k(ViewAttachmentNoteVideo.this.f27614m) || ((C33960f.m137129e(this.f27628a.getObjectId()) && C33960f.m137129e(this.f27628a.getObjectId2())) || this.f27628a.getFileLength() <= C28841g.f108546e)) {
                ViewAttachmentNoteVideo.this.m32082p();
            } else {
                ViewAttachmentNoteVideo.this.m32086t();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.ViewAttachmentNoteVideo$b */
    public class ViewOnClickListenerC8464b implements View.OnClickListener {
        public ViewOnClickListenerC8464b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ViewAttachmentNoteVideo.this.m32085s();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.view.ViewAttachmentNoteVideo$c */
    public class DialogInterfaceOnClickListenerC8465c implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC8465c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            ViewAttachmentNoteVideo.this.m31892d();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.view.ViewAttachmentNoteVideo$d */
    public class DialogInterfaceOnClickListenerC8466d implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC8466d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            ViewAttachmentNoteVideo.this.m32082p();
        }
    }

    public ViewAttachmentNoteVideo(Context context) {
        super(context);
        this.f27624w = false;
        m32083q(context);
    }

    /* renamed from: q */
    private void m32083q(Context context) {
        this.f27614m = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f27615n = layoutInflaterFrom;
        this.f27616o = layoutInflaterFrom.inflate(C8279R.layout.lib_attachment_view_note_video_file, (ViewGroup) null);
        addView(this.f27616o, new FrameLayout.LayoutParams(-1, -2));
        m32084r(this.f27616o);
    }

    /* renamed from: r */
    private void m32084r(View view) {
        this.f27618q = (ImageView) view.findViewById(C8279R.id.iv_remove);
        this.f27619r = (TextView) view.findViewById(C8279R.id.tvSize);
        this.f27627z = (TextView) view.findViewById(C8279R.id.tvSize_expend);
        this.f27621t = view.findViewById(C8279R.id.rlcontainer);
        this.f27611B = view.findViewById(C8279R.id.rlRight);
        this.f27610A = view.findViewById(C8279R.id.rl_expend);
        this.f27625x = (ImageView) view.findViewById(C8279R.id.videoCover);
        this.f27626y = (TextView) view.findViewById(C8279R.id.tvTime);
        this.f27617p = (ImageView) view.findViewById(C8279R.id.ivImage);
        this.f27620s = (TextView) view.findViewById(C8279R.id.tvTitle);
        int width = (int) (C6515e.m23597b(C6515e.m23600e(getContext())).getWidth() - C6514d.m23592a(getContext(), 30.0f));
        this.f27612C = width;
        this.f27613D = (int) ((width / f27608E) * f27609F);
        if (this.f27624w) {
            this.f27610A.setVisibility(0);
            this.f27611B.setVisibility(8);
            this.f27621t.setBackgroundColor(0);
        } else {
            this.f27610A.setVisibility(8);
            this.f27611B.setVisibility(0);
            this.f27621t.setBackgroundResource(C8279R.drawable.lib_attachment_bg_circle_border_f4f5f6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public void m32085s() {
        new DialogC8106g(this.f27614m).m31044y(C8279R.string.lib_attachment_delete_attachemt_message).m31021F(C8279R.string.lib_attachment_comment_cancle, null).m31026K(C8279R.string.lib_attachment_common_delete, new DialogInterfaceOnClickListenerC8465c()).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void m32086t() {
        DialogC8106g dialogC8106g = new DialogC8106g(this.f27614m);
        dialogC8106g.m31044y(C8279R.string.lib_attachment_comment_no_wifi_message_without_size);
        dialogC8106g.m31021F(C8279R.string.lib_attachment_comment_cancle, null);
        dialogC8106g.m31026K(C8279R.string.lib_attachment_continuation, new DialogInterfaceOnClickListenerC8466d());
        dialogC8106g.show();
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27620s;
    }

    public View getRlcontainer() {
        return this.f27621t;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() throws NumberFormatException {
        Attachment attachment = this.f27118g;
        if (attachment == null || attachment.getAttachmentType() != 51 || this.f27118g.getAtt_noteVideo() == null) {
            this.f27616o.setVisibility(8);
            return;
        }
        AttNoteVideo att_noteVideo = this.f27118g.getAtt_noteVideo();
        if (!this.f27624w) {
            this.f27617p.setImageResource(C8279R.drawable.lib_attachment_icon_video);
            if (C33960f.m137127c(att_noteVideo.getFileTitle())) {
                this.f27620s.setVisibility(8);
            } else {
                this.f27620s.setText(att_noteVideo.getFileTitle());
                this.f27620s.setVisibility(0);
            }
        }
        this.f27619r.setText(m32087m(att_noteVideo.getFileLength()));
        this.f27619r.setVisibility(0);
        if (this.f27624w) {
            this.f27626y.setText(m32089o(att_noteVideo));
            this.f27627z.setText(m32087m(att_noteVideo.getFileLength()));
            Point pointM32088n = m32088n(this.f27118g.getAtt_video());
            C5576h c5576hMo18337y = C5576h.m18358Y0(AbstractC5467h.f16001a).mo18336x0(C8279R.drawable.lib_attachment_bg_img_default).mo18257A(C8279R.drawable.lib_attachment_bg_img_default).mo18337y(C8279R.drawable.lib_attachment_bg_img_default);
            if (this.f27612C > 0 && this.f27613D > 0) {
                c5576hMo18337y.mo18334w0(pointM32088n.x, pointM32088n.y);
            }
            c5576hMo18337y.mo18308f();
            ViewGroup.LayoutParams layoutParams = this.f27625x.getLayoutParams();
            layoutParams.height = pointM32088n.y;
            layoutParams.width = pointM32088n.x;
            C33962h.m137157f(getContext(), this.f27118g.getAtt_video().getCoverUrl(), this.f27625x, c5576hMo18337y);
        } else if (!C33960f.m137129e(att_noteVideo.getCoverUrl())) {
            C33962h.m137153b(this.f27614m, att_noteVideo.getCoverUrl(), this.f27617p, C8279R.drawable.lib_attachment_bg_circle_border_f4f5f6);
        }
        setOnClickListener(new ViewOnClickListenerC8463a(att_noteVideo));
        if (this.f27116e == 1) {
            this.f27618q.setVisibility(0);
            this.f27618q.setOnClickListener(new ViewOnClickListenerC8464b());
        } else {
            this.f27618q.setVisibility(8);
            this.f27618q.setOnClickListener(null);
        }
    }

    /* renamed from: m */
    public String m32087m(long j11) {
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

    /* renamed from: n */
    public Point m32088n(AttVideo attVideo) throws NumberFormatException {
        int i11;
        int i12;
        Point point = new Point();
        if (attVideo == null || C33960f.m137129e(attVideo.getCoverUrl())) {
            point.x = this.f27612C;
            point.y = this.f27613D;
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
                int i13 = this.f27612C;
                point.x = i13;
                point.y = i13;
            } else if (i11 >= i12) {
                point.x = this.f27612C;
                point.y = this.f27613D;
            } else if (i11 < i12) {
                float f11 = f27608E + 120.0f;
                point.y = (int) f11;
                point.x = (int) ((f11 / i12) * i11);
            }
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f27621t.getLayoutParams();
        layoutParams.height = point.y;
        layoutParams.gravity = 1;
        return point;
    }

    public void setCurrentId(String str) {
        this.f27622u = str;
    }

    public void setExpend(boolean z11) {
        this.f27624w = z11;
        if (z11) {
            this.f27610A.setVisibility(0);
            this.f27611B.setVisibility(8);
            this.f27621t.setBackgroundColor(0);
        } else {
            this.f27610A.setVisibility(8);
            this.f27611B.setVisibility(0);
            this.f27621t.setBackgroundResource(C8279R.drawable.lib_attachment_bg_circle_border_f4f5f6);
        }
    }

    public void setFrom(int i11) {
        this.f27623v = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public void m32082p() {
        C37916l.m156016d().mo156048n(getContext(), this.f27118g);
    }

    /* renamed from: o */
    public final String m32089o(AttNoteVideo attNoteVideo) {
        SimpleDateFormat simpleDateFormat;
        long videoLength = attNoteVideo.getVideoLength();
        if (videoLength / ((attNoteVideo.getFileLength() / 1024.0f) / 1024.0f) <= 200.0f) {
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

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i11) {
        super.onWindowVisibilityChanged(i11);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }

    public ViewAttachmentNoteVideo(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27624w = false;
        m32083q(context);
    }
}
