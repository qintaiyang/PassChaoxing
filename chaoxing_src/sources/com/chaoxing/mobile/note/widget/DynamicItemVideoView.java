package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.alibaba.android.arouter.utils.C3734b;
import com.android.common.utils.CommonUtils;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.InterfaceC5575g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttNoteVideo;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.player.attachment.AttachmentVideoActivity;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.liulishuo.okdownload.core.download.C28841g;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.TimeZone;
import p1144z3.InterfaceC41863p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DynamicItemVideoView extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public AttVideo f68395a;

    /* renamed from: b */
    public Attachment f68396b;

    /* renamed from: c */
    public RoundedImageView f68397c;

    /* renamed from: d */
    public TextView f68398d;

    /* renamed from: e */
    public TextView f68399e;

    /* renamed from: f */
    public ImageView f68400f;

    /* renamed from: g */
    public int f68401g;

    /* renamed from: h */
    public InterfaceC5575g f68402h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.DynamicItemVideoView$a */
    public class C18779a implements InterfaceC5575g {
        @Override // com.bumptech.glide.request.InterfaceC5575g
        /* renamed from: c */
        public boolean mo18349c(@Nullable GlideException e11, Object model, InterfaceC41863p target, boolean isFirstResource) {
            return false;
        }

        public C18779a() {
        }

        @Override // com.bumptech.glide.request.InterfaceC5575g
        /* renamed from: a */
        public boolean mo18348a(Object resource, Object model, InterfaceC41863p target, DataSource dataSource, boolean isFirstResource) {
            DynamicItemVideoView.this.f68400f.setVisibility(8);
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.DynamicItemVideoView$b */
    public class C18780b implements InterfaceC5575g {
        @Override // com.bumptech.glide.request.InterfaceC5575g
        /* renamed from: c */
        public boolean mo18349c(@Nullable GlideException e11, Object model, InterfaceC41863p target, boolean isFirstResource) {
            return false;
        }

        public C18780b() {
        }

        @Override // com.bumptech.glide.request.InterfaceC5575g
        /* renamed from: a */
        public boolean mo18348a(Object resource, Object model, InterfaceC41863p target, DataSource dataSource, boolean isFirstResource) {
            DynamicItemVideoView.this.f68400f.setVisibility(8);
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.DynamicItemVideoView$c */
    public class DialogInterfaceOnClickListenerC18781c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Attachment f68405a;

        public DialogInterfaceOnClickListenerC18781c(final Attachment val$attachment) {
            this.f68405a = val$attachment;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            DynamicItemVideoView.this.m74158g(this.f68405a);
        }
    }

    public DynamicItemVideoView(Context context) {
        this(context, null);
    }

    public DynamicItemVideoView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m74159h();
    }

    /* renamed from: c */
    public final void m74154c() {
        this.f68397c = (RoundedImageView) findViewById(C8207R.id.videoCover);
        this.f68400f = (ImageView) findViewById(C8207R.id.ivDefault);
        this.f68398d = (TextView) findViewById(C8207R.id.tvVideoSize);
        this.f68399e = (TextView) findViewById(C8207R.id.tvTime);
        this.f68400f.setVisibility(8);
    }

    /* renamed from: e */
    public String m74156e(long fileLength) {
        long j11 = fileLength / 1024;
        if (j11 <= 0) {
            return "" + fileLength + NBSSpanMetricUnit.Byte;
        }
        long j12 = fileLength / 1048576;
        if (j12 > 0) {
            return "" + j12 + C3734b.f7400h + (((fileLength % 1048576) * 10) / 1048576) + NBSSpanMetricUnit.Megabytes;
        }
        return "" + j11 + C3734b.f7400h + (((fileLength % 1024) * 10) / 1024) + NBSSpanMetricUnit.Kilobytes;
    }

    /* renamed from: g */
    public final void m74158g(Attachment attachment) {
        Intent intent = new Intent(getContext(), (Class<?>) AttachmentVideoActivity.class);
        intent.putExtra("videoAttachment", attachment);
        getContext().startActivity(intent);
    }

    /* renamed from: i */
    public final void m74160i(final Attachment attachment) {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24883z(C8207R.string.comment_no_wifi_message_without_size);
        customerDialog.m24862G(C8207R.string.cancel, null);
        customerDialog.m24867L(C8207R.string.continuation, new DialogInterfaceOnClickListenerC18781c(attachment));
        customerDialog.show();
    }

    /* renamed from: j */
    public final void m74161j() {
        if (this.f68395a == null || getMeasuredWidth() <= 0) {
            return;
        }
        if (this.f68402h != null) {
            this.f68402h = null;
        }
        String coverUrl = this.f68395a.getCoverUrl();
        this.f68397c.setImageResource(C8207R.drawable.bg_img_default);
        this.f68400f.setVisibility(0);
        if (!C26117w.m106867s(coverUrl) && coverUrl.startsWith("http")) {
            String strM98171b = ImageUrlBuilder.m98169l(this.f68395a.getCoverUrl()).m98180k(getMeasuredWidth()).m98174e(getMeasuredHeight()).m98177h(ImageUrlBuilder.ResizeMode.C).m98171b();
            this.f68402h = new C18779a();
            Context context = getContext();
            RoundedImageView roundedImageView = this.f68397c;
            int i11 = C8207R.drawable.bg_img_default;
            C26119y.m106950u(context, strM98171b, roundedImageView, i11, i11, getMeasuredWidth(), getMeasuredHeight(), true, this.f68402h);
        } else if (C26117w.m106867s(coverUrl) || !new File(coverUrl).exists()) {
            this.f68397c.setImageResource(C8207R.drawable.bg_img_default);
        } else {
            this.f68402h = new C18780b();
            Context context2 = getContext();
            RoundedImageView roundedImageView2 = this.f68397c;
            int i12 = C8207R.drawable.bg_img_default;
            C26119y.m106950u(context2, coverUrl, roundedImageView2, i12, i12, getMeasuredWidth(), getMeasuredHeight(), true, this.f68402h);
        }
        this.f68399e.setText(m74157f(this.f68395a));
        this.f68398d.setText(m74156e(this.f68395a.getFileLength()));
        setOnClickListener(this);
    }

    public void setAttVideo(AttVideo attVideo) {
        this.f68395a = attVideo;
        m74161j();
    }

    public void setAttachment(Attachment mAttachment) {
        this.f68396b = mAttachment;
    }

    public void setType(int type) {
        this.f68401g = type;
    }

    /* renamed from: d */
    public boolean m74155d(Attachment attachment) {
        String objectId;
        long fileLength;
        String objectId2;
        if (attachment.getAttachmentType() == 29) {
            AttVideo att_video = attachment.getAtt_video();
            objectId = att_video.getObjectId();
            objectId2 = att_video.getObjectId2();
            fileLength = att_video.getFileLength();
        } else if (attachment.getAttachmentType() == 51) {
            AttNoteVideo att_noteVideo = attachment.getAtt_noteVideo();
            objectId = att_noteVideo.getObjectId();
            objectId2 = att_noteVideo.getObjectId2();
            fileLength = att_noteVideo.getFileLength();
        } else {
            objectId = "";
            fileLength = 0;
            objectId2 = "";
        }
        if (C33960f.m137135k(getContext())) {
            if ((!C26117w.m106867s(objectId) || !C26117w.m106867s(objectId2)) && fileLength > C28841g.f108548g) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* renamed from: f */
    public final String m74157f(AttVideo attVideo) {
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

    /* renamed from: h */
    public final void m74159h() {
        LayoutInflater.from(getContext()).inflate(C8207R.layout.view_dynamic_item_video, this);
        m74154c();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (!CommonUtils.isFastClick(1000L) && this.f68395a != null && !C26119y.m106919e0(getContext())) {
            if (this.f68401g == 2) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (m74155d(this.f68396b)) {
                m74160i(this.f68396b);
            } else {
                m74158g(this.f68396b);
            }
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        m74161j();
    }
}
