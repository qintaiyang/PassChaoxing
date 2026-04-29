package com.chaoxing.mobile.player.attachment;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import bw.C3030c;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.load.engine.AbstractC5467h;
import com.bumptech.glide.request.C5576h;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.CloudObject;
import com.chaoxing.mobile.player.C20595d;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.cache2.CacheConfig;
import com.chaoxing.videoplayer.model.ClarityItem;
import com.chaoxing.videoplayer.model.VideoAddress;
import com.chaoxing.videoplayer.model.VideoItem;
import com.chaoxing.videoplayer.player.AttachmentVideoPlayer;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.util.ArrayList;
import p005a4.InterfaceC0070f;
import p1144z3.AbstractC41861n;
import p791nt.C38014g;
import p791nt.C38016i;
import p791nt.InterfaceC38010c;
import p791nt.InterfaceC38017j;
import tt.C40351b;
import yt.C41769g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AttachmentVideoView extends RelativeLayout {

    /* renamed from: a */
    public AttachmentVideoPlayer f75139a;

    /* renamed from: b */
    public C41769g f75140b;

    /* renamed from: c */
    public ViewGroup f75141c;

    /* renamed from: d */
    public FragmentActivity f75142d;

    /* renamed from: e */
    public InterfaceC20386i f75143e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoView$a */
    public class ViewOnClickListenerC20378a implements View.OnClickListener {
        public ViewOnClickListenerC20378a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (AttachmentVideoView.this.f75140b != null && AttachmentVideoView.this.f75142d != null) {
                AttachmentVideoView.this.f75140b.m168974y();
                AttachmentVideoView.this.f75139a.mo81230b2(AttachmentVideoView.this.f75142d, true, true);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoView$b */
    public class C20379b implements InterfaceC38010c {
        public C20379b() {
        }

        @Override // p791nt.InterfaceC38010c
        /* renamed from: a */
        public void mo80643a(View view, boolean lock) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoView$c */
    public class ViewOnClickListenerC20380c implements View.OnClickListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoView$c$a */
        public class a implements InterfaceC38017j {
            public a() {
            }

            @Override // p791nt.InterfaceC38017j
            /* renamed from: a */
            public void mo69072a(Bitmap bitmap) {
                if (bitmap != null) {
                    C20595d.m81541b(AttachmentVideoView.this.f75142d, bitmap);
                }
            }
        }

        public ViewOnClickListenerC20380c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            AttachmentVideoView.this.f75139a.m102527N2(new a());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoView$d */
    public class ViewOnClickListenerC20381d implements View.OnClickListener {
        public ViewOnClickListenerC20381d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (AttachmentVideoView.this.f75143e != null) {
                AttachmentVideoView.this.f75143e.mo71862a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoView$e */
    public class C20382e extends AbstractC41861n<Bitmap> {
        public C20382e() {
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(Bitmap bitmap, InterfaceC0070f<? super Bitmap> transition) {
            if (bitmap == null || bitmap.isRecycled()) {
                return;
            }
            AttachmentVideoView.this.m80716f(bitmap);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoView$f */
    public class C20383f extends AbstractC41861n<Bitmap> {
        public C20383f() {
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(Bitmap bitmap, InterfaceC0070f<? super Bitmap> transition) {
            if (bitmap == null || bitmap.isRecycled()) {
                return;
            }
            AttachmentVideoView.this.m80716f(bitmap);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoView$g */
    public class C20384g extends C38016i {
        public C20384g() {
        }

        public /* synthetic */ C20384g(AttachmentVideoView attachmentVideoView, ViewOnClickListenerC20378a viewOnClickListenerC20378a) {
            this();
        }

        @Override // p791nt.C38016i, p791nt.InterfaceC38015h
        /* renamed from: b */
        public void mo80710b(int progress, int currentPosition, int duration) {
            if (AttachmentVideoView.this.f75143e != null) {
                AttachmentVideoView.this.f75143e.onProgress(currentPosition, duration);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoView$h */
    public class C20385h extends C38014g {
        public C20385h() {
        }

        public /* synthetic */ C20385h(AttachmentVideoView attachmentVideoView, ViewOnClickListenerC20378a viewOnClickListenerC20378a) {
            this();
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: e */
        public void mo80709e(String url, Object... objects) {
            if (AttachmentVideoView.this.f75140b != null) {
                AttachmentVideoView.this.f75140b.m168974y();
            }
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: h */
        public void mo80640h(String url, Object... objects) {
            super.mo80640h(url, objects);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoView$i */
    public interface InterfaceC20386i {
        /* renamed from: a */
        void mo71862a();

        void onProgress(long curTime, long duration);
    }

    public AttachmentVideoView(Context context) {
        super(context);
        m80718h();
    }

    /* renamed from: f */
    public final void m80716f(Bitmap bitmap) {
        if (bitmap == null) {
            return;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float width2 = width > height ? C6515e.m23597b(C6515e.m23600e(getContext())).getWidth() / width : C6515e.m23597b(C6515e.m23600e(getContext())).getHeight() / height;
        Matrix matrix = new Matrix();
        matrix.setScale(width2, width2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
        layoutParams.addRule(13);
        ImageView imageView = new ImageView(getContext());
        imageView.setImageBitmap(bitmapCreateBitmap);
        imageView.setLayoutParams(layoutParams);
        relativeLayout.addView(imageView);
        this.f75139a.setThumbImageView(relativeLayout);
        this.f75139a.getThumbImageViewLayout().setVisibility(0);
    }

    /* renamed from: g */
    public final VideoItem m80717g(String name, String hd2, String sd2, String objectId) {
        VideoItem videoItem = new VideoItem(objectId);
        VideoAddress videoAddress = new VideoAddress();
        ArrayList arrayList = new ArrayList();
        ClarityItem clarityItem = new ClarityItem();
        clarityItem.setType(ClarityItem.f95263HD);
        clarityItem.setUrl(hd2);
        clarityItem.setClarityString(getContext().getString(C24946R.string.clarity_HD));
        arrayList.add(clarityItem);
        if (!C26117w.m106867s(sd2)) {
            ClarityItem clarityItem2 = new ClarityItem();
            clarityItem2.setType(ClarityItem.f95265SD);
            clarityItem2.setUrl(sd2);
            clarityItem2.setClarityString(getContext().getString(C24946R.string.clarity_SD));
            arrayList.add(clarityItem2);
        }
        videoAddress.setCarityList(arrayList);
        videoItem.setAddress(videoAddress);
        videoItem.setName(name);
        return videoItem;
    }

    /* renamed from: j */
    public void m80720j() {
        AttachmentVideoPlayer attachmentVideoPlayer = this.f75139a;
        if (attachmentVideoPlayer == null || !attachmentVideoPlayer.m102305J()) {
            return;
        }
        this.f75139a.mo81229a();
    }

    /* renamed from: k */
    public void m80721k() {
        AttachmentVideoPlayer attachmentVideoPlayer = this.f75139a;
        if (attachmentVideoPlayer != null) {
            attachmentVideoPlayer.mo81239n();
        }
    }

    /* renamed from: l */
    public void m80722l() {
        this.f75139a.mo81228Z();
        C41769g c41769g = this.f75140b;
        if (c41769g != null) {
            c41769g.m168973x();
        }
    }

    /* renamed from: m */
    public void m80723m(long time) {
        AttachmentVideoPlayer attachmentVideoPlayer = this.f75139a;
        if (attachmentVideoPlayer != null) {
            if (attachmentVideoPlayer.m102305J()) {
                this.f75139a.m102320c0(time);
            } else {
                this.f75139a.setSeekOnStart(time);
                this.f75139a.mo102327n0();
            }
        }
    }

    /* renamed from: o */
    public void m80725o(FragmentActivity activity, CloudObject videofile, String videoName) {
        if (videofile == null) {
            return;
        }
        this.f75142d = activity;
        C41769g c41769g = new C41769g(activity, this.f75139a);
        this.f75140b = c41769g;
        c41769g.m168958C(false);
        m80724n(videofile.getScreenshot());
        VideoItem videoItemM80717g = m80717g(videoName, videofile.getHttphd(), videofile.getHttp(), videofile.getObjectid());
        this.f75139a.m102526M2(videoItemM80717g, CacheConfig.noCache(), videoItemM80717g.getName());
        this.f75139a.m102476c3();
    }

    public void setContainerVisible(int visible) {
        this.f75141c.setVisibility(visible);
    }

    public void setVideoListener(InterfaceC20386i videoListener) {
        this.f75143e = videoListener;
    }

    public AttachmentVideoView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m80718h();
    }

    /* renamed from: h */
    public final void m80718h() {
        View.inflate(getContext(), C8207R.layout.view_note_video, this);
        this.f75139a = (AttachmentVideoPlayer) findViewById(C8207R.id.vPlayer);
        this.f75141c = (ViewGroup) findViewById(C8207R.id.llContainer);
        m80719i();
        ViewOnClickListenerC20378a viewOnClickListenerC20378a = null;
        new C40351b().m163866J(false).m163909p(true).m163915v(true).m163912s(false).m163864H(false).m163865I(new ViewOnClickListenerC20380c()).m163911r(new C20379b()).m163877U(true).m163871O(false).m163893f(true).m163858B(false).m163872P(true).m163905l(new ViewOnClickListenerC20378a()).m163898h0(new C20384g(this, viewOnClickListenerC20378a)).m163868L(true).m163892e0(new C20385h(this, viewOnClickListenerC20378a)).m163873Q(true).m163883a(this.f75139a, CacheConfig.noCache());
        this.f75139a.getStartButton().setOnClickListener(new ViewOnClickListenerC20381d());
    }

    /* renamed from: i */
    public final void m80719i() {
        ViewGroup.LayoutParams layoutParams = this.f75139a.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = ((int) (C6515e.m23597b(C6515e.m23600e(getContext())).getWidth() / 16.0f)) * 9;
        this.f75139a.setLayoutParams(layoutParams);
    }

    /* renamed from: n */
    public final void m80724n(String coverUrl) {
        if (!C26117w.m106865q(coverUrl)) {
            this.f75139a.getThumbImageViewLayout().setVisibility(8);
            String strM4697f = C3030c.m4697f(coverUrl);
            if (C26117w.m106867s(strM4697f)) {
                return;
            }
            File file = new File(strM4697f);
            if (!C26117w.m106867s(strM4697f) && file.isFile()) {
                ComponentCallbacks2C5403c.m17355F(this).mo17582U(C5576h.m18358Y0(AbstractC5467h.f16004d).mo18336x0(C8207R.drawable.dynamic_place_holder).mo18337y(C8207R.drawable.ic_default_chat_image).mo18308f()).mo17592t().mo17506c(file).m17544j1(new C20382e());
            } else {
                ComponentCallbacks2C5403c.m17355F(this).mo17582U(C5576h.m18358Y0(AbstractC5467h.f16004d).mo18336x0(C8207R.drawable.dynamic_place_holder).mo18337y(C8207R.drawable.ic_default_chat_image).mo18308f()).mo17592t().load(coverUrl).m17544j1(new C20383f());
            }
        }
    }

    public AttachmentVideoView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m80718h();
    }
}
