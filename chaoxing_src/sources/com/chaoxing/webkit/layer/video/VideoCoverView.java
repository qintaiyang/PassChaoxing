package com.chaoxing.webkit.layer.video;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.util.TimeFormatter;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.webkit.layer.StorageUnit;
import com.chaoxing.webkit.layer.bean.AttVideoUploadInfo;
import com.chaoxing.webkit.layer.widget.UploadProgressView;
import com.chaoxing.webkit.layer.widget.UploadWaitingView;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class VideoCoverView extends FrameLayout {

    /* renamed from: a */
    public ImageView f95571a;

    /* renamed from: b */
    public ImageView f95572b;

    /* renamed from: c */
    public TextView f95573c;

    /* renamed from: d */
    public TextView f95574d;

    /* renamed from: e */
    public UploadProgressView f95575e;

    /* renamed from: f */
    public UploadWaitingView f95576f;

    /* renamed from: g */
    public View f95577g;

    /* renamed from: h */
    public InterfaceC25081b f95578h;

    /* renamed from: i */
    public AttVideo f95579i;

    /* renamed from: j */
    public boolean f95580j;

    /* renamed from: k */
    public View.OnClickListener f95581k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.webkit.layer.video.VideoCoverView$a */
    public class ViewOnClickListenerC25080a implements View.OnClickListener {
        public ViewOnClickListenerC25080a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.iv_play) {
                if (VideoCoverView.this.f95578h != null) {
                    VideoCoverView.this.f95578h.mo102781a();
                }
            } else if (id2 == C8207R.id.upload_error && VideoCoverView.this.f95578h != null) {
                VideoCoverView.this.f95578h.mo102782b();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.webkit.layer.video.VideoCoverView$b */
    public interface InterfaceC25081b {
        /* renamed from: a */
        void mo102781a();

        /* renamed from: b */
        void mo102782b();
    }

    public VideoCoverView(Context context) {
        this(context, null);
    }

    /* renamed from: g */
    public void m102778g(AttVideo attVideo, boolean delayLoad) {
        this.f95580j = false;
        if (attVideo == null) {
            return;
        }
        this.f95579i = attVideo;
        m102773b();
        if (!delayLoad) {
            m102777f();
        }
        this.f95573c.setText(StorageUnit.BYTES.size(attVideo.getFileLength()));
        this.f95574d.setText(TimeFormatter.m31327f(attVideo.getVideoLength() * 1000, TimeFormatter.Format.TT, 2));
        this.f95575e.setVisibility(8);
        if (C33960f.m137127c(attVideo.getObjectId2())) {
            this.f95572b.setVisibility(8);
            this.f95576f.m102851c();
        } else {
            this.f95572b.setVisibility(0);
            this.f95576f.m102849a();
        }
    }

    public VideoCoverView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: b */
    public final void m102773b() {
        this.f95577g.setVisibility(8);
        this.f95573c.setTextColor(Color.parseColor("#FFFFFF"));
    }

    /* renamed from: c */
    public final void m102774c() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#73000000"));
        gradientDrawable.setCornerRadius(C6514d.m23592a(getContext(), 25.0f));
        gradientDrawable.setShape(1);
        this.f95577g.setBackground(gradientDrawable);
        this.f95577g.setOnClickListener(this.f95581k);
    }

    /* renamed from: d */
    public final void m102775d() {
        this.f95575e.setOuterWidth(C6514d.m23592a(getContext(), 3.0f));
        this.f95575e.setOuterColor("#00000000");
        this.f95575e.setOuterProgressColor("#0082DA");
        this.f95575e.setProgressTextColor("#FFFFFF");
        this.f95575e.setProgressTextSize(C6514d.m23592a(getContext(), 10.0f));
        this.f95575e.setBackgroundColor("#66000000");
    }

    /* renamed from: f */
    public void m102777f() {
        if (this.f95579i != null && !this.f95580j) {
            C26119y.m106940p(getContext(), this.f95579i.getCoverUrl(), this.f95571a);
            this.f95580j = true;
        }
        this.f95571a.setVisibility(0);
    }

    /* renamed from: h */
    public final void m102779h() {
        this.f95577g.setVisibility(0);
        this.f95573c.setTextColor(Color.parseColor("#F33F34"));
        this.f95573c.setText("上传失败！点击重新上传");
        this.f95573c.setVisibility(0);
    }

    /* renamed from: i */
    public void m102780i() {
        if (this.f95580j) {
            ComponentCallbacks2C5403c.m17354E(getContext()).m17596x(this.f95571a);
            this.f95571a.setImageBitmap(null);
            this.f95580j = false;
        }
        this.f95571a.setVisibility(8);
    }

    public void setPlayListener(InterfaceC25081b playListener) {
        this.f95578h = playListener;
    }

    public void setUploadInfo(AttVideoUploadInfo attVideoUploadInfo) {
        if (attVideoUploadInfo != null) {
            AttVideo attVideo = this.f95579i;
            if (attVideo == null || !C33960f.m137137m(attVideo.getObjectId2())) {
                this.f95576f.m102849a();
                if (attVideoUploadInfo.status == 0) {
                    this.f95575e.setVisibility(8);
                    m102779h();
                } else {
                    m102773b();
                }
                if (attVideoUploadInfo.status == 1) {
                    if (attVideoUploadInfo.curProgress == attVideoUploadInfo.totalProgress) {
                        this.f95572b.setVisibility(0);
                        this.f95575e.setVisibility(8);
                        this.f95573c.setText(StorageUnit.BYTES.size(attVideoUploadInfo.totalSize));
                        return;
                    }
                    this.f95572b.setVisibility(8);
                    this.f95575e.setVisibility(0);
                    this.f95575e.setProgress((attVideoUploadInfo.curProgress * 100) / attVideoUploadInfo.totalProgress);
                    if (this.f95575e.m102847f()) {
                        StringBuilder sb2 = new StringBuilder();
                        StorageUnit storageUnit = StorageUnit.BYTES;
                        sb2.append(storageUnit.size(attVideoUploadInfo.curProgress));
                        sb2.append("/");
                        sb2.append(storageUnit.size(attVideoUploadInfo.totalProgress));
                        this.f95573c.setText(sb2.toString());
                    }
                }
            }
        }
    }

    public VideoCoverView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f95581k = new ViewOnClickListenerC25080a();
        m102776e();
    }

    /* renamed from: e */
    public final void m102776e() {
        LayoutInflater.from(getContext()).inflate(C8207R.layout.webview_video_cover_view, this);
        this.f95571a = (ImageView) findViewById(C8207R.id.iv_cover);
        this.f95572b = (ImageView) findViewById(C8207R.id.iv_play);
        this.f95573c = (TextView) findViewById(C8207R.id.tv_size);
        this.f95574d = (TextView) findViewById(C8207R.id.tv_duration);
        this.f95572b.setOnClickListener(this.f95581k);
        this.f95575e = (UploadProgressView) findViewById(C8207R.id.upload_progress);
        this.f95576f = (UploadWaitingView) findViewById(C8207R.id.upload_waiting);
        this.f95577g = findViewById(C8207R.id.upload_error);
        m102775d();
        m102774c();
    }
}
