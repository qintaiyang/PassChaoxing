package com.chaoxing.webkit.layer.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.webkit.layer.bean.AttDom;
import com.chaoxing.webkit.layer.bean.AttVideoUploadInfo;
import com.chaoxing.webkit.layer.data.VideoData;
import com.chaoxing.webkit.layer.video.C25087b;
import com.chaoxing.webkit.layer.video.VideoCoverView;
import com.chaoxing.webkit.layer.video.VideoView;
import com.chaoxing.webkit.layer.view.AttVideoDomView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AttVideoDomView extends FrameLayout implements VideoCoverView.InterfaceC25081b {

    /* renamed from: a */
    public VideoCoverView f95608a;

    /* renamed from: b */
    public FrameLayout f95609b;

    /* renamed from: c */
    public InterfaceC25094c f95610c;

    /* renamed from: d */
    public C25087b f95611d;

    /* renamed from: e */
    public VideoView f95612e;

    /* renamed from: f */
    public AttDom f95613f;

    /* renamed from: g */
    public View.OnLongClickListener f95614g;

    /* renamed from: h */
    public boolean f95615h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.webkit.layer.view.AttVideoDomView$a */
    public class C25092a implements InterfaceC25094c.a {
        public C25092a() {
        }

        @Override // com.chaoxing.webkit.layer.view.AttVideoDomView.InterfaceC25094c.a
        /* renamed from: a */
        public void mo102841a(VideoData videoData) {
            if (videoData != null) {
                if (videoData.getResult() == 1) {
                    AttVideoDomView.this.m102840m(videoData);
                } else {
                    C6518a.m23606k(C8104e.m30969l().m30979m(), videoData.getMsg()).m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.webkit.layer.view.AttVideoDomView$b */
    public class C25093b implements VideoView.InterfaceC25085d {
        public C25093b() {
        }

        @Override // com.chaoxing.webkit.layer.video.VideoView.InterfaceC25085d
        /* renamed from: a */
        public void mo102803a() {
            if (AttVideoDomView.this.f95614g != null) {
                AttVideoDomView.this.f95614g.onLongClick(AttVideoDomView.this);
            }
        }

        @Override // com.chaoxing.webkit.layer.video.VideoView.InterfaceC25085d
        public void onComplete() {
            if (AttVideoDomView.this.f95612e != null) {
                AttVideoDomView.this.f95612e.setVisibility(8);
            }
            AttVideoDomView.this.f95608a.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.webkit.layer.view.AttVideoDomView$c */
    public interface InterfaceC25094c {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.webkit.layer.view.AttVideoDomView$c$a */
        public interface a {
            /* renamed from: a */
            void mo102841a(VideoData videoData);
        }

        /* renamed from: a */
        void mo59946a(Attachment video);

        /* renamed from: b */
        void mo59947b(Attachment video, a callback);
    }

    public AttVideoDomView(@NonNull Context context) {
        this(context, null);
    }

    public AttVideoDomView(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: c */
    public static /* synthetic */ void m102830c(AttVideoDomView attVideoDomView) {
        attVideoDomView.f95608a.setVisibility(0);
        attVideoDomView.f95612e = null;
    }

    private String getVideoTitle() {
        Attachment attachment = this.f95613f.getAttachment();
        return attachment.getAtt_video() != null ? attachment.getAtt_video().getFileTitle() : attachment.getAtt_clouddisk() != null ? attachment.getAtt_clouddisk().getName() : "";
    }

    @Override // com.chaoxing.webkit.layer.video.VideoCoverView.InterfaceC25081b
    /* renamed from: a */
    public void mo102781a() {
        AttDom attDom;
        InterfaceC25094c interfaceC25094c = this.f95610c;
        if (interfaceC25094c == null || (attDom = this.f95613f) == null) {
            return;
        }
        interfaceC25094c.mo59947b(attDom.getAttachment(), new C25092a());
    }

    @Override // com.chaoxing.webkit.layer.video.VideoCoverView.InterfaceC25081b
    /* renamed from: b */
    public void mo102782b() {
        AttDom attDom;
        InterfaceC25094c interfaceC25094c = this.f95610c;
        if (interfaceC25094c == null || (attDom = this.f95613f) == null) {
            return;
        }
        interfaceC25094c.mo59946a(attDom.getAttachment());
    }

    public AttDom getAttachmentDom() {
        return this.f95613f;
    }

    public int getVideoWidth() {
        AttDom attDom = this.f95613f;
        if (attDom != null) {
            return attDom.getDomBounds().getWidth();
        }
        return 0;
    }

    /* renamed from: h */
    public final void m102835h() {
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f95609b = frameLayout;
        addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        VideoCoverView videoCoverView = new VideoCoverView(getContext());
        this.f95608a = videoCoverView;
        addView(videoCoverView, new FrameLayout.LayoutParams(-1, -1));
        setBackgroundColor(-16777216);
    }

    /* renamed from: i */
    public boolean m102836i() {
        return this.f95615h;
    }

    /* renamed from: j */
    public void m102837j() {
        this.f95608a.m102777f();
    }

    /* renamed from: k */
    public void m102838k(AttDom attDom, boolean delayLoad) {
        this.f95613f = attDom;
        if (attDom == null || attDom.getAttachment() == null) {
            return;
        }
        AttVideo att_video = this.f95613f.getAttachment().getAtt_video();
        this.f95615h = att_video.getVideoWidth() < att_video.getVideoHeight();
        this.f95608a.m102778g(att_video, delayLoad);
        this.f95608a.setPlayListener(this);
        VideoView videoView = this.f95612e;
        if (videoView != null) {
            videoView.setAttachment(this.f95613f.getAttachment());
        }
    }

    /* renamed from: l */
    public void m102839l() {
        this.f95608a.m102780i();
    }

    /* renamed from: m */
    public final void m102840m(VideoData data) {
        this.f95608a.setVisibility(8);
        if (this.f95611d == null) {
            C25087b c25087b = new C25087b();
            this.f95611d = c25087b;
            c25087b.m102818k(new C25087b.a() { // from class: fu.a
                @Override // com.chaoxing.webkit.layer.video.C25087b.a
                /* renamed from: a */
                public final void mo102819a() {
                    AttVideoDomView.m102830c(this.f127507a);
                }
            });
        }
        if (!this.f95611d.m102815b()) {
            this.f95612e = this.f95611d.m102816c(getContext());
            this.f95609b.addView(this.f95612e, new ViewGroup.LayoutParams(-1, -1));
        }
        String videoTitle = getVideoTitle();
        VideoView videoView = this.f95612e;
        if (videoView != null) {
            videoView.setVideoViewListener(new C25093b());
            VideoView videoView2 = this.f95612e;
            AttDom attDom = this.f95613f;
            videoView2.setAttachment(attDom == null ? null : attDom.getAttachment());
            this.f95612e.m102790h();
            this.f95612e.m102802t(data, videoTitle);
            this.f95612e.setVisibility(0);
        }
    }

    @Override // android.view.View
    public void setOnLongClickListener(@Nullable View.OnLongClickListener listener) {
        this.f95614g = listener;
        super.setOnLongClickListener(listener);
    }

    public void setUploadInfo(AttVideoUploadInfo attVideoUploadInfo) {
        VideoCoverView videoCoverView = this.f95608a;
        if (videoCoverView != null) {
            videoCoverView.setUploadInfo(attVideoUploadInfo);
        }
    }

    public void setVideoListener(InterfaceC25094c listener) {
        this.f95610c = listener;
    }

    public AttVideoDomView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m102835h();
    }
}
