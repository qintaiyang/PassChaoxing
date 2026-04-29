package com.chaoxing.webkit.layer.video;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.cache2.CacheConfig;
import com.chaoxing.videoplayer.model.ClarityItem;
import com.chaoxing.videoplayer.model.VideoAddress;
import com.chaoxing.videoplayer.model.VideoItem;
import com.chaoxing.videoplayer.player.AttachmentVideoPlayer;
import com.chaoxing.webkit.layer.data.VideoData;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import p791nt.C38014g;
import p791nt.InterfaceC38010c;
import tt.C40351b;
import yt.C41769g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class VideoView extends RelativeLayout {

    /* renamed from: a */
    public AttachmentVideoPlayer f95583a;

    /* renamed from: b */
    public C41769g f95584b;

    /* renamed from: c */
    public InterfaceC25085d f95585c;

    /* renamed from: d */
    public C25087b f95586d;

    /* renamed from: e */
    public Attachment f95587e;

    /* renamed from: f */
    public int f95588f;

    /* renamed from: g */
    public VideoItem f95589g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.webkit.layer.video.VideoView$a */
    public class ViewOnClickListenerC25082a implements View.OnClickListener {
        public ViewOnClickListenerC25082a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            VideoView.this.m102799q();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.webkit.layer.video.VideoView$b */
    public class C25083b implements InterfaceC38010c {
        public C25083b() {
        }

        @Override // p791nt.InterfaceC38010c
        /* renamed from: a */
        public void mo80643a(View view, boolean lock) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.webkit.layer.video.VideoView$c */
    public class C25084c extends C38014g {
        public C25084c() {
        }

        public /* synthetic */ C25084c(VideoView videoView, ViewOnClickListenerC25082a viewOnClickListenerC25082a) {
            this();
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: b */
        public void mo80637b(String url, Object... objects) {
            if (VideoView.this.f95585c != null) {
                VideoView.this.f95585c.onComplete();
            }
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: c */
        public void mo80638c(MotionEvent e11) {
            if (VideoView.this.f95585c != null) {
                VideoView.this.f95585c.mo102803a();
            }
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: d */
        public void mo80639d(String url, Object... objects) {
            if (VideoView.this.f95589g != null) {
                if (VideoView.this.f95588f < 3) {
                    VideoView.this.f95583a.m102526M2(VideoView.this.f95589g, CacheConfig.noCache(), VideoView.this.f95589g.getName());
                    VideoView.this.f95583a.mo102327n0();
                } else {
                    C6518a.m23606k(VideoView.this.getContext(), "转码中").m23623s();
                }
                VideoView.m102788f(VideoView.this);
            }
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: e */
        public void mo80709e(String url, Object... objects) {
            if (VideoView.this.f95584b != null) {
                VideoView.this.f95584b.m168974y();
            }
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: h */
        public void mo80640h(String url, Object... objects) {
            super.mo80640h(url, objects);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.webkit.layer.video.VideoView$d */
    public interface InterfaceC25085d {
        /* renamed from: a */
        void mo102803a();

        void onComplete();
    }

    public VideoView(Context context) {
        this(context, null);
    }

    /* renamed from: q */
    public final void m102799q() {
        C25086a.f95594c = true;
        C25086a.m102804b().m102807d(this.f95583a);
        getContext().startActivity(new Intent(getContext(), (Class<?>) LargeVideoActivity.class));
    }

    public VideoView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: f */
    public static /* synthetic */ int m102788f(VideoView videoView) {
        int i11 = videoView.f95588f;
        videoView.f95588f = i11 + 1;
        return i11;
    }

    public Attachment getAttachment() {
        return this.f95587e;
    }

    public C25087b getVideoViewHolder() {
        return this.f95586d;
    }

    /* renamed from: h */
    public void m102790h() {
        AttachmentVideoPlayer attachmentVideoPlayer = this.f95583a;
        if (attachmentVideoPlayer != null) {
            attachmentVideoPlayer.m102248D0();
        }
    }

    /* renamed from: i */
    public final VideoItem m102791i(String name, VideoData data, String puid) {
        VideoItem videoItem = new VideoItem(data.getObjectid());
        VideoAddress videoAddress = new VideoAddress();
        ArrayList arrayList = new ArrayList();
        ClarityItem clarityItem = new ClarityItem();
        clarityItem.setType(ClarityItem.f95263HD);
        clarityItem.setUrl(data.getHd());
        clarityItem.setClarityString(getContext().getString(C24946R.string.clarity_HD));
        arrayList.add(clarityItem);
        if (!C26117w.m106867s(data.getSd())) {
            ClarityItem clarityItem2 = new ClarityItem();
            clarityItem2.setType(ClarityItem.f95265SD);
            clarityItem2.setUrl(data.getSd());
            clarityItem2.setClarityString(getContext().getString(C24946R.string.clarity_SD));
            arrayList.add(clarityItem2);
        }
        videoAddress.setCarityList(arrayList);
        videoItem.setAddress(videoAddress);
        videoItem.setName(name);
        videoItem.setId(data.getObjectid());
        videoItem.setPuid(puid);
        return videoItem;
    }

    /* renamed from: j */
    public boolean m102792j() {
        AttachmentVideoPlayer attachmentVideoPlayer = this.f95583a;
        if (attachmentVideoPlayer == null || !attachmentVideoPlayer.m102304I()) {
            return false;
        }
        this.f95583a.mo90101f();
        return true;
    }

    /* renamed from: l */
    public void m102794l() {
        InterfaceC25085d interfaceC25085d = this.f95585c;
        if (interfaceC25085d != null) {
            interfaceC25085d.onComplete();
        }
    }

    /* renamed from: m */
    public void m102795m(Context context) {
        Attachment attachment = this.f95587e;
        if (attachment != null) {
            C17351f.m67373i(context, attachment);
        }
    }

    /* renamed from: n */
    public void m102796n() {
        AttachmentVideoPlayer attachmentVideoPlayer = this.f95583a;
        if (attachmentVideoPlayer == null || !attachmentVideoPlayer.m102308M() || C25086a.f95594c) {
            return;
        }
        this.f95583a.mo81229a();
    }

    /* renamed from: o */
    public void m102797o() {
        AttachmentVideoPlayer attachmentVideoPlayer = this.f95583a;
        if (attachmentVideoPlayer != null) {
            attachmentVideoPlayer.mo81239n();
        }
    }

    /* renamed from: p */
    public void m102798p() {
        AttachmentVideoPlayer attachmentVideoPlayer = this.f95583a;
        if (attachmentVideoPlayer != null) {
            attachmentVideoPlayer.mo102327n0();
        }
    }

    /* renamed from: r */
    public void m102800r() {
        AttachmentVideoPlayer attachmentVideoPlayer = this.f95583a;
        if (attachmentVideoPlayer != null) {
            attachmentVideoPlayer.mo81228Z();
        }
        C41769g c41769g = this.f95584b;
        if (c41769g != null) {
            c41769g.m168973x();
        }
        this.f95585c = null;
        this.f95586d = null;
    }

    /* renamed from: s */
    public void m102801s(long time) {
        AttachmentVideoPlayer attachmentVideoPlayer = this.f95583a;
        if (attachmentVideoPlayer != null) {
            if (attachmentVideoPlayer.m102305J()) {
                this.f95583a.m102320c0(time);
            } else {
                this.f95583a.setSeekOnStart(time);
                this.f95583a.mo102327n0();
            }
        }
    }

    public void setAttachment(Attachment attachment) {
        this.f95587e = attachment;
    }

    public void setVideoViewHolder(C25087b holder) {
        this.f95586d = holder;
    }

    public void setVideoViewListener(InterfaceC25085d listener) {
        this.f95585c = listener;
    }

    /* renamed from: t */
    public void m102802t(VideoData data, String videoName) {
        if (data == null) {
            return;
        }
        VideoItem videoItemM102791i = m102791i(videoName, data, AccountManager.m97946E().m97969F().getPuid());
        this.f95589g = videoItemM102791i;
        this.f95583a.m102526M2(videoItemM102791i, CacheConfig.noCache(), this.f95589g.getName());
        this.f95583a.m102476c3();
        this.f95583a.mo102327n0();
    }

    public VideoView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f95588f = 0;
        m102793k(context);
    }

    /* renamed from: k */
    public final void m102793k(Context context) {
        View.inflate(getContext(), C8207R.layout.view_note_video, this);
        AttachmentVideoPlayer attachmentVideoPlayer = (AttachmentVideoPlayer) findViewById(C8207R.id.vPlayer);
        this.f95583a = attachmentVideoPlayer;
        if (context instanceof Activity) {
            C41769g c41769g = new C41769g((Activity) context, attachmentVideoPlayer);
            this.f95584b = c41769g;
            c41769g.m168958C(false);
        }
        new C40351b().m163866J(false).m163909p(false).m163915v(true).m163912s(false).m163864H(false).m163911r(new C25083b()).m163877U(true).m163871O(false).m163893f(true).m163858B(false).m163872P(true).m163905l(new ViewOnClickListenerC25082a()).m163868L(true).m163892e0(new C25084c(this, null)).m163873Q(false).m163874R(true).m163860D(true).m163883a(this.f95583a, CacheConfig.noCache());
    }
}
