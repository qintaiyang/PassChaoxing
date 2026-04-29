package com.chaoxing.mobile.player.attachment;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ax.C2815a;
import bw.C3030c;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.load.engine.AbstractC5467h;
import com.bumptech.glide.request.C5576h;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.helper.C8163b;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttCloudDiskFile;
import com.chaoxing.mobile.attachment.model.AttNoteVideo;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.clouddisk.C10365p;
import com.chaoxing.mobile.clouddisk.C10400s;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.IllegalParams;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.ForwardVideoInfo;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.live.voicelive.DanmakuTagModel;
import com.chaoxing.mobile.note.util.C18599q;
import com.chaoxing.mobile.player.attachment.C20401o;
import com.chaoxing.mobile.player.danmu.ChatRoomHelper;
import com.chaoxing.mobile.player.danmu.view.VideoReportView;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.cache2.CacheConfig;
import com.chaoxing.videoplayer.danmu.C24974a;
import com.chaoxing.videoplayer.danmu.C24975b;
import com.chaoxing.videoplayer.model.ClarityItem;
import com.chaoxing.videoplayer.model.VideoAddress;
import com.chaoxing.videoplayer.model.VideoItem;
import com.chaoxing.videoplayer.player.ExtendVideoPlayer;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.InterfaceC28851d;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32522f;
import ie.C33960f;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import l70.AbstractC37394d;
import org.apache.http.HttpHeaders;
import p005a4.InterfaceC0070f;
import p1063wv.C41243d;
import p1144z3.AbstractC41861n;
import p20.C38876c;
import p559ez.C32918c;
import p620ha.C33617e;
import p791nt.C38014g;
import p791nt.InterfaceC38010c;
import p791nt.InterfaceC38017j;
import p812of.C38141a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import p998ut.InterfaceC40564b;
import r40.InterfaceC39432g;
import st.InterfaceC40091a;
import tf.C40279a;
import yt.C41769g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AttachmentVideoActivity extends BaseActivity {

    /* renamed from: a */
    public ExtendVideoPlayer f75060a;

    /* renamed from: b */
    public C41769g f75061b;

    /* renamed from: d */
    public Attachment f75063d;

    /* renamed from: e */
    public C20401o f75064e;

    /* renamed from: f */
    public VideoItem f75065f;

    /* renamed from: g */
    public C28854g f75066g;

    /* renamed from: h */
    public File f75067h;

    /* renamed from: j */
    public ChatRoomHelper f75069j;

    /* renamed from: c */
    public Handler f75062c = new Handler();

    /* renamed from: i */
    public int f75068i = 0;

    /* renamed from: k */
    public boolean f75070k = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoActivity$a */
    public class C20335a implements ChatRoomHelper.InterfaceC20619x {
        public C20335a() {
        }

        @Override // com.chaoxing.mobile.player.danmu.ChatRoomHelper.InterfaceC20619x
        /* renamed from: a */
        public void mo80627a(boolean switchState) {
            AttachmentVideoActivity.this.f75060a.m102484V2();
        }

        @Override // com.chaoxing.mobile.player.danmu.ChatRoomHelper.InterfaceC20619x
        /* renamed from: b */
        public long mo80628b() {
            return AttachmentVideoActivity.this.f75060a.getCurrentPositionWhenPlaying();
        }

        @Override // com.chaoxing.mobile.player.danmu.ChatRoomHelper.InterfaceC20619x
        /* renamed from: c */
        public void mo80629c() {
            if (AttachmentVideoActivity.this.f75060a == null || !AttachmentVideoActivity.this.f75060a.m102305J()) {
                return;
            }
            AttachmentVideoActivity.this.f75060a.mo81239n();
        }

        @Override // com.chaoxing.mobile.player.danmu.ChatRoomHelper.InterfaceC20619x
        /* renamed from: d */
        public void mo80630d() {
            if (AttachmentVideoActivity.this.f75060a == null || !AttachmentVideoActivity.this.f75060a.m102305J()) {
                return;
            }
            AttachmentVideoActivity.this.f75060a.mo81229a();
        }

        @Override // com.chaoxing.mobile.player.danmu.ChatRoomHelper.InterfaceC20619x
        /* renamed from: e */
        public void mo80631e(VideoReportView reportView) {
            if (reportView == null && AttachmentVideoActivity.this.f75060a.getUpperView() == null) {
                return;
            }
            AttachmentVideoActivity.this.f75060a.getUpperView().removeAllViews();
            AttachmentVideoActivity.this.f75060a.getUpperView().addView(reportView);
            AttachmentVideoActivity.this.f75060a.getUpperView().setVisibility(0);
        }

        @Override // com.chaoxing.mobile.player.danmu.ChatRoomHelper.InterfaceC20619x
        /* renamed from: f */
        public boolean mo80632f() {
            return AttachmentVideoActivity.this.f75060a.m102308M();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoActivity$b */
    public class C20336b implements C40279a.h {
        public C20336b() {
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, AttachmentVideoActivity.this.getResources().getString(C8207R.string.save_cloud))) {
                AttachmentVideoActivity.this.m80623Z5();
            } else if (C26117w.m106852d(item, AttachmentVideoActivity.this.getResources().getString(C8207R.string.save_image_to_gallery))) {
                AttachmentVideoActivity.this.m80624a6();
            } else if (C26117w.m106852d(item, AttachmentVideoActivity.this.getResources().getString(C8207R.string.grouplist_forward))) {
                AttachmentVideoActivity.this.m80610H5();
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoActivity$c */
    public class C20337c implements C10365p.a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoActivity$c$a */
        public class a implements C10400s.h0 {
            public a() {
            }

            @Override // com.chaoxing.mobile.clouddisk.C10400s.h0
            /* renamed from: a */
            public void mo34947a(int code, String message) {
                C6518a.m23606k(AttachmentVideoActivity.this, message).m23623s();
            }
        }

        public C20337c() {
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
            C10400s c10400sM39658n = C10400s.m39658n(AttachmentVideoActivity.this);
            AttachmentVideoActivity attachmentVideoActivity = AttachmentVideoActivity.this;
            c10400sM39658n.m39680s(attachmentVideoActivity, attachmentVideoActivity.f75063d, chooseFolder, rootFolder, new a());
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoActivity$d */
    public class C20338d implements C10365p.a {

        /* renamed from: a */
        public final /* synthetic */ File f75075a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoActivity$d$a */
        public class a implements C10400s.h0 {
            public a() {
            }

            @Override // com.chaoxing.mobile.clouddisk.C10400s.h0
            /* renamed from: a */
            public void mo34947a(int code, String message) {
                C6518a.m23606k(AttachmentVideoActivity.this, message).m23623s();
            }
        }

        public C20338d(final File val$file) {
            this.f75075a = val$file;
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
            C10400s.m39658n(AttachmentVideoActivity.this).m39687z(AttachmentVideoActivity.this, Uri.fromFile(this.f75075a), chooseFolder, rootFolder, new a());
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoActivity$e */
    public class C20339e implements InterfaceC40499d<Uri> {
        public C20339e() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Uri uri) {
            if (uri != null) {
                C6518a.m23606k(AttachmentVideoActivity.this, "视频已保存到相册").m23623s();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            C6518a.m23606k(AttachmentVideoActivity.this, "保存失败,错误码1002").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoActivity$f */
    public class C20340f implements InterfaceC40498c<Uri> {

        /* renamed from: a */
        public final /* synthetic */ File f75079a;

        /* renamed from: b */
        public final /* synthetic */ Context f75080b;

        public C20340f(final File val$videoFile, final Context val$appContext) {
            this.f75079a = val$videoFile;
            this.f75080b = val$appContext;
        }

        /* renamed from: a */
        public Uri m80634a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Long.valueOf(System.currentTimeMillis()));
            String name = this.f75079a.getName();
            if (!this.f75079a.getName().contains(".mp4")) {
                name = str + ".mp4";
            }
            Uri uriM135924s = C33617e.m135924s(this.f75080b, this.f75079a, name);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return uriM135924s;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Uri doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Uri uriM80634a = m80634a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return uriM80634a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoActivity$g */
    public class C20341g implements InterfaceC28851d {

        /* renamed from: a */
        public final /* synthetic */ int f75082a;

        public C20341g(final int val$type) {
            this.f75082a = val$type;
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void taskEnd(@NonNull C28854g task, @NonNull EndCause cause, @Nullable Exception realCause) {
            if (cause != EndCause.COMPLETED) {
                if (cause == EndCause.ERROR) {
                    C6518a.m23606k(AttachmentVideoActivity.this, "保存失败,错误码1001").m23623s();
                }
            } else {
                if (AttachmentVideoActivity.this.f75067h == null || !AttachmentVideoActivity.this.f75067h.exists()) {
                    return;
                }
                if (this.f75082a == 2) {
                    AttachmentVideoActivity attachmentVideoActivity = AttachmentVideoActivity.this;
                    attachmentVideoActivity.m80621X5(attachmentVideoActivity.f75067h.getAbsolutePath());
                } else {
                    AttachmentVideoActivity attachmentVideoActivity2 = AttachmentVideoActivity.this;
                    attachmentVideoActivity2.m80620W5(attachmentVideoActivity2.f75067h.getAbsolutePath());
                }
            }
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void taskStart(@NonNull C28854g task) {
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void connectTrialStart(@NonNull C28854g task, @NonNull Map<String, List<String>> requestHeaderFields) {
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void downloadFromBreakpoint(@NonNull C28854g task, @NonNull C32918c info) {
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void connectStart(@NonNull C28854g task, int blockIndex, @NonNull Map<String, List<String>> requestHeaderFields) {
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void connectTrialEnd(@NonNull C28854g task, int responseCode, @NonNull Map<String, List<String>> responseHeaderFields) {
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void downloadFromBeginning(@NonNull C28854g task, @NonNull C32918c info, @NonNull ResumeFailedCause cause) {
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void fetchEnd(@NonNull C28854g task, int blockIndex, long contentLength) {
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void fetchProgress(@NonNull C28854g task, int blockIndex, long increaseBytes) {
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void fetchStart(@NonNull C28854g task, int blockIndex, long contentLength) {
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void connectEnd(@NonNull C28854g task, int blockIndex, int responseCode, @NonNull Map<String, List<String>> responseHeaderFields) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoActivity$h */
    public class C20342h extends C2815a<Attachment> {
        public C20342h() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoActivity$i */
    public class C20343i implements C20401o.f {
        public C20343i() {
        }

        @Override // com.chaoxing.mobile.player.attachment.C20401o.f
        /* renamed from: a */
        public void mo63311a(String path, String hd2, String sd2, String md2, String objectId) {
            AttachmentVideoActivity.this.f75060a.getLoadingView().setVisibility(8);
            if (AttachmentVideoActivity.this.m80617T5(path, hd2, sd2, md2)) {
                AttachmentVideoActivity.this.m80619V5(path, hd2, sd2, md2);
            } else {
                AttachmentVideoActivity.this.m80615P5(path, hd2, sd2, objectId);
            }
        }

        @Override // com.chaoxing.mobile.player.attachment.C20401o.f
        public void onError() {
            AttachmentVideoActivity.this.f75060a.getLoadingView().setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoActivity$j */
    public class C20344j extends AbstractC41861n<Bitmap> {
        public C20344j() {
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(Bitmap bitmap, InterfaceC0070f<? super Bitmap> transition) {
            if (C26119y.m106919e0(AttachmentVideoActivity.this) || bitmap == null || bitmap.isRecycled()) {
                return;
            }
            AttachmentVideoActivity.this.m80605A5(bitmap);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoActivity$k */
    public class ViewOnClickListenerC20345k implements View.OnClickListener {
        public ViewOnClickListenerC20345k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            AttachmentVideoActivity.this.m80607E5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoActivity$l */
    public class C20346l extends AbstractC41861n<Bitmap> {
        public C20346l() {
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(Bitmap bitmap, InterfaceC0070f<? super Bitmap> transition) {
            if (C26119y.m106919e0(AttachmentVideoActivity.this) || bitmap == null || bitmap.isRecycled()) {
                return;
            }
            AttachmentVideoActivity.this.m80605A5(bitmap);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoActivity$m */
    public class ViewOnClickListenerC20347m implements View.OnClickListener {
        public ViewOnClickListenerC20347m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            AttachmentVideoActivity.this.f75061b.m168974y();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoActivity$n */
    public class C20348n extends C38014g {
        public C20348n() {
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: b */
        public void mo80637b(String url, Object... objects) {
            AttachmentVideoActivity.this.f75060a.getThumbImageViewLayout().removeAllViews();
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: c */
        public void mo80638c(MotionEvent e11) {
            if (AttachmentVideoActivity.this.f75070k) {
                AttachmentVideoActivity.this.m80625d6();
            }
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: d */
        public void mo80639d(String url, Object... objects) {
            if (AttachmentVideoActivity.this.f75068i < 3) {
                AttachmentVideoActivity.this.f75060a.setDefaultClarity(ClarityItem.f95265SD);
                AttachmentVideoActivity.this.f75060a.m102526M2(AttachmentVideoActivity.this.f75065f, CacheConfig.noCache(), AttachmentVideoActivity.this.f75065f.getName());
                AttachmentVideoActivity.this.f75060a.mo102327n0();
            } else {
                C6518a.m23606k(AttachmentVideoActivity.this, "转码中").m23623s();
            }
            AttachmentVideoActivity.m80601w5(AttachmentVideoActivity.this);
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: h */
        public void mo80640h(String url, Object... objects) {
            if (AttachmentVideoActivity.this.f75069j != null && AttachmentVideoActivity.this.f75069j.m81583S()) {
                AttachmentVideoActivity.this.f75069j.m81592c0(AttachmentVideoActivity.this.f75060a.getCurrentPositionWhenPlaying());
            }
            AttachmentVideoActivity.this.f75060a.getShotScreenButton().setVisibility(0);
            if (AttachmentVideoActivity.this.f75069j == null || !AttachmentVideoActivity.this.f75069j.m81583S()) {
                return;
            }
            AttachmentVideoActivity.this.f75069j.m81601l0(AttachmentVideoActivity.this.f75060a.getCurrentPositionWhenPlaying());
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: m */
        public void mo80641m(String url, Object... objects) {
            if (AttachmentVideoActivity.this.f75069j != null) {
                AttachmentVideoActivity.this.f75069j.m81570A();
            }
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: s */
        public void mo80642s(String url, Object... objects) {
            if (AttachmentVideoActivity.this.f75069j != null) {
                AttachmentVideoActivity.this.f75069j.m81570A();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoActivity$o */
    public class C20349o implements InterfaceC38010c {
        public C20349o() {
        }

        @Override // p791nt.InterfaceC38010c
        /* renamed from: a */
        public void mo80643a(View view, boolean lock) {
            AttachmentVideoActivity.this.f75061b.m168958C(!lock);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoActivity$p */
    public class ViewOnClickListenerC20350p implements View.OnClickListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoActivity$p$a */
        public class a implements InterfaceC38017j {
            public a() {
            }

            @Override // p791nt.InterfaceC38017j
            /* renamed from: a */
            public void mo69072a(Bitmap bitmap) {
                if (bitmap != null) {
                    AttachmentVideoActivity.this.m80622Y5(bitmap);
                }
            }
        }

        public ViewOnClickListenerC20350p() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            AttachmentVideoActivity.this.f75060a.m102527N2(new a());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoActivity$q */
    public class ViewOnClickListenerC20351q implements View.OnClickListener {
        public ViewOnClickListenerC20351q() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            AttachmentVideoActivity.this.m80610H5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoActivity$r */
    public class C20352r implements InterfaceC40564b {
        public C20352r() {
        }

        @Override // p998ut.InterfaceC40564b
        /* renamed from: b */
        public void mo80645b() {
            AttachmentVideoActivity.this.finish();
        }

        @Override // p998ut.InterfaceC40564b
        /* renamed from: a */
        public void mo80644a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoActivity$s */
    public class C20353s implements InterfaceC40091a {
        public C20353s() {
        }

        @Override // st.InterfaceC40091a
        /* renamed from: a */
        public void mo80646a(boolean isOpen) {
            String objectId2;
            String resid;
            if (AttachmentVideoActivity.this.f75063d.getAtt_video() != null) {
                objectId2 = AttachmentVideoActivity.this.f75063d.getAtt_video().getObjectId2();
                resid = AttachmentVideoActivity.this.f75063d.getAtt_video().getResid();
            } else if (AttachmentVideoActivity.this.f75063d.getAtt_clouddisk() != null) {
                objectId2 = AttachmentVideoActivity.this.f75063d.getAtt_clouddisk().getFileId();
                resid = AttachmentVideoActivity.this.f75063d.getAtt_clouddisk().getResid();
            } else if (AttachmentVideoActivity.this.f75063d.getAtt_noteVideo() != null) {
                objectId2 = AttachmentVideoActivity.this.f75063d.getAtt_noteVideo().getObjectId2();
                resid = AttachmentVideoActivity.this.f75063d.getAtt_noteVideo().getResid();
            } else {
                objectId2 = "";
                resid = "";
            }
            if (AttachmentVideoActivity.this.f75069j != null) {
                AttachmentVideoActivity.this.f75069j.m81599j0(AttachmentVideoActivity.this.getApplicationContext(), objectId2, resid, isOpen);
            }
        }

        @Override // st.InterfaceC40091a
        /* renamed from: b */
        public void mo80647b() {
            if (AttachmentVideoActivity.this.f75069j != null) {
                AttachmentVideoActivity.this.f75069j.m81602m0(AttachmentVideoActivity.this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoActivity$t */
    public class C20354t implements C24974a.a {
        public C20354t() {
        }

        @Override // com.chaoxing.videoplayer.danmu.C24974a.a
        /* renamed from: a */
        public boolean mo80648a(AbstractC37394d baseDanmaku) {
            String uid = AccountManager.m97946E().m97969F().getUid();
            Object objM153638j = baseDanmaku.m153638j(1);
            if (objM153638j != null && (objM153638j instanceof DanmakuTagModel) && C26117w.m106852d(uid, ((DanmakuTagModel) objM153638j).getSendUid())) {
                return true;
            }
            return false;
        }
    }

    /* renamed from: e6 */
    public final void m80626e6(String objectId) {
        C18599q.m73235x(this, null, 11, objectId, null, false, true, true, true, true, null, false, -1, "", null, null, "");
    }

    /* renamed from: K5 */
    private List<String> m80578K5() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getResources().getString(C8207R.string.save_cloud));
        arrayList.add(getResources().getString(C8207R.string.save_image_to_gallery));
        return arrayList;
    }

    /* renamed from: b6 */
    public static void m80585b6(Activity activity) {
        if (Build.VERSION.SDK_INT < 23) {
            return;
        }
        activity.getWindow().setNavigationBarColor(-16777216);
    }

    /* renamed from: c6 */
    private void m80587c6() {
        String coverUrl;
        String strM4697f;
        Attachment attachment = this.f75063d;
        if (attachment == null) {
            return;
        }
        AttVideo att_video = attachment.getAtt_video();
        AttCloudDiskFile att_clouddisk = this.f75063d.getAtt_clouddisk();
        AttNoteVideo att_noteVideo = this.f75063d.getAtt_noteVideo();
        if (att_video == null && att_clouddisk == null && att_noteVideo == null) {
            return;
        }
        this.f75060a.getThumbImageViewLayout().setVisibility(8);
        if (att_video != null && !C26117w.m106865q(att_video.getCoverUrl())) {
            coverUrl = att_video.getCoverUrl();
            strM4697f = C3030c.m4697f(att_video.getCoverUrl());
        } else if (att_clouddisk != null && !C26117w.m106865q(att_clouddisk.getThumbnail())) {
            String thumbnail = att_clouddisk.getThumbnail();
            String strM4697f2 = C3030c.m4697f(att_clouddisk.getThumbnail());
            coverUrl = thumbnail;
            strM4697f = strM4697f2;
        } else if (att_noteVideo == null || C26117w.m106865q(att_noteVideo.getCoverUrl())) {
            coverUrl = "";
            strM4697f = "";
        } else {
            coverUrl = att_noteVideo.getCoverUrl();
            strM4697f = C3030c.m4697f(att_noteVideo.getCoverUrl());
        }
        if (C26117w.m106867s(strM4697f)) {
            return;
        }
        File file = new File(strM4697f);
        if (!C26117w.m106867s(strM4697f) && file.isFile()) {
            ComponentCallbacks2C5403c.m17357H(this).mo17582U(C5576h.m18358Y0(AbstractC5467h.f16004d).mo18336x0(C8207R.drawable.dynamic_place_holder).mo18337y(C8207R.drawable.ic_default_chat_image).mo18308f()).mo17592t().mo17506c(file).m17544j1(new C20344j());
        } else {
            if (C26117w.m106867s(coverUrl)) {
                return;
            }
            ComponentCallbacks2C5403c.m17357H(this).mo17582U(C5576h.m18358Y0(AbstractC5467h.f16004d).mo18336x0(C8207R.drawable.dynamic_place_holder).mo18337y(C8207R.drawable.ic_default_chat_image).mo18308f()).mo17592t().load(coverUrl).m17544j1(new C20346l());
        }
    }

    /* renamed from: w5 */
    public static /* synthetic */ int m80601w5(AttachmentVideoActivity attachmentVideoActivity) {
        int i11 = attachmentVideoActivity.f75068i;
        attachmentVideoActivity.f75068i = i11 + 1;
        return i11;
    }

    /* renamed from: A5 */
    public final void m80605A5(Bitmap bitmap) {
        if (bitmap == null) {
            return;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float width2 = width > height ? C6515e.m23596a(this).getWidth() / width : C6515e.m23596a(this).getHeight() / height;
        Matrix matrix = new Matrix();
        matrix.setScale(width2, width2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        RelativeLayout relativeLayout = new RelativeLayout(getApplicationContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
        layoutParams.addRule(13);
        ImageView imageView = new ImageView(this);
        imageView.setImageBitmap(bitmapCreateBitmap);
        imageView.setLayoutParams(layoutParams);
        relativeLayout.addView(imageView);
        this.f75060a.setThumbImageView(relativeLayout);
        this.f75060a.getThumbImageViewLayout().setVisibility(0);
    }

    /* renamed from: E5 */
    public final void m80607E5() {
        C41769g c41769g = this.f75061b;
        if (c41769g == null || c41769g.m168965p() != 0) {
            onBackPressed();
        } else {
            this.f75060a.m102252K0();
        }
    }

    /* renamed from: F5 */
    public final VideoItem m80608F5(String url, String name, String hd2, String sd2, String objectId) {
        VideoItem videoItem = new VideoItem(objectId);
        VideoAddress videoAddress = new VideoAddress();
        ArrayList arrayList = new ArrayList();
        ClarityItem clarityItem = new ClarityItem();
        clarityItem.setType(ClarityItem.f95263HD);
        clarityItem.setUrl(url);
        clarityItem.setClarityString(getString(C24946R.string.clarity_HD));
        arrayList.add(clarityItem);
        if (!C26117w.m106867s(sd2)) {
            ClarityItem clarityItem2 = new ClarityItem();
            clarityItem2.setType(ClarityItem.f95265SD);
            clarityItem2.setUrl(sd2);
            clarityItem2.setClarityString(getString(C24946R.string.clarity_SD));
            arrayList.add(clarityItem2);
        }
        videoAddress.setCarityList(arrayList);
        videoItem.setAddress(videoAddress);
        videoItem.setName(name);
        return videoItem;
    }

    /* renamed from: G5 */
    public final void m80609G5(String videoPath, int type) {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        arrayList.add(C26107m.f100226a);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(C32522f.m132397d());
        map.put("User-Agent", arrayList);
        map.put(HttpHeaders.ACCEPT_LANGUAGE, arrayList2);
        C28854g c28854gM115306b = new C28854g.a(videoPath, this.f75067h).m115309e(this.f75065f.getFileName()).m115313i(30).m115314j(false).m115312h(map).m115308d(1).m115306b();
        this.f75066g = c28854gM115306b;
        c28854gM115306b.m115295p(new C20341g(type));
    }

    /* renamed from: H5 */
    public final void m80610H5() {
        String objectId;
        String name;
        VideoItem videoItem = this.f75065f;
        if (videoItem == null || videoItem.getAddress() == null || this.f75065f.getAddress().getCarityList() == null) {
            C6518a.m23606k(this, "视频不存在!").m23623s();
            return;
        }
        if (this.f75065f != null) {
            String strM80612J5 = m80612J5();
            if (C26117w.m106867s(strM80612J5)) {
                strM80612J5 = m80613L5();
            }
            if (C26117w.m106867s(strM80612J5)) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            Attachment attachment = this.f75063d;
            if (attachment != null) {
                if (attachment.getAtt_noteVideo() != null) {
                    String subObjectJsonString = this.f75063d.getAtt_noteVideo().getSubObjectJsonString();
                    if (!C26117w.m106865q(subObjectJsonString)) {
                        attachment = (Attachment) C41243d.m166798a().m107936s(subObjectJsonString, new C20342h().m2969g());
                    }
                }
                if (attachment == null) {
                    return;
                }
                if (attachment.getAtt_video() != null) {
                    objectId = attachment.getAtt_video().getObjectId2();
                    name = attachment.getAtt_video().getFileTitle();
                    arrayList.add(attachment);
                    ArrayList arrayList2 = new ArrayList();
                    ForwardVideoInfo forwardVideoInfo = new ForwardVideoInfo();
                    forwardVideoInfo.setLocalPath(strM80612J5);
                    forwardVideoInfo.setImgUrl(attachment.getAtt_video().getCoverUrl());
                    forwardVideoInfo.setThumbnailUrl(attachment.getAtt_video().getCoverUrl());
                    arrayList2.add(forwardVideoInfo);
                    SourceData sourceData = new SourceData();
                    sourceData.setVideoInfoList(arrayList2);
                    C13449m.m51821K(this, 3, sourceData, arrayList, 0);
                } else if (attachment.getAtt_clouddisk() != null) {
                    objectId = attachment.getAtt_clouddisk().getObjectId();
                    name = attachment.getAtt_clouddisk().getName();
                    SourceData sourceData2 = new SourceData();
                    sourceData2.setSourceType(18);
                    arrayList.add(attachment);
                    C13449m.m51821K(this, 1, sourceData2, arrayList, 0);
                } else {
                    objectId = "";
                    name = "";
                }
                ArrayList arrayList3 = new ArrayList();
                IllegalParams illegalParams = new IllegalParams();
                illegalParams.setFileName(name);
                illegalParams.setObjectId(objectId);
                arrayList3.add(illegalParams);
                if (C33960f.m137137m(objectId)) {
                    C38141a.m157018b().m157019a(AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getFid(), arrayList3);
                }
            }
        }
    }

    /* renamed from: I5 */
    public final void m80611I5() {
        String objectId2;
        String resid;
        if (this.f75063d.getAtt_video() != null) {
            objectId2 = this.f75063d.getAtt_video().getObjectId2();
            resid = this.f75063d.getAtt_video().getResid();
        } else if (this.f75063d.getAtt_clouddisk() != null) {
            objectId2 = this.f75063d.getAtt_clouddisk().getFileId();
            resid = this.f75063d.getAtt_clouddisk().getResid();
        } else if (this.f75063d.getAtt_noteVideo() != null) {
            objectId2 = this.f75063d.getAtt_noteVideo().getObjectId2();
            resid = this.f75063d.getAtt_noteVideo().getResid();
        } else {
            objectId2 = "";
            resid = "";
        }
        if (C33960f.m137127c(objectId2)) {
            ExtendVideoPlayer extendVideoPlayer = this.f75060a;
            if (extendVideoPlayer != null) {
                extendVideoPlayer.m102482T2(false, false);
                return;
            }
            return;
        }
        ChatRoomHelper chatRoomHelper = this.f75069j;
        if (chatRoomHelper != null) {
            chatRoomHelper.m81575H(resid, objectId2, false);
        }
    }

    /* renamed from: J5 */
    public final String m80612J5() {
        VideoAddress address = this.f75065f.getAddress();
        if (address == null) {
            return "";
        }
        for (ClarityItem clarityItem : address.getCarityList()) {
            if (C26117w.m106852d(ClarityItem.f95263HD, clarityItem.getType())) {
                return clarityItem.getUrl();
            }
        }
        return "";
    }

    /* renamed from: L5 */
    public final String m80613L5() {
        VideoAddress address = this.f75065f.getAddress();
        if (address == null) {
            return "";
        }
        for (ClarityItem clarityItem : address.getCarityList()) {
            if (C26117w.m106852d(ClarityItem.f95265SD, clarityItem.getType())) {
                return clarityItem.getUrl();
            }
        }
        return "";
    }

    /* renamed from: O5 */
    public final void m80614O5(C24975b danmuManager) {
        if (this.f75060a == null) {
            return;
        }
        this.f75069j = ChatRoomHelper.m81544I(getApplicationContext());
        this.f75060a.m102482T2(true, true);
        this.f75069j.m81598i0(false);
        this.f75069j.m81581P(this, danmuManager, new C20354t());
        this.f75069j.m81600k0(new C20335a());
    }

    /* renamed from: P5 */
    public final void m80615P5(String path, String hd2, String sd2, String objectId) {
        VideoItem videoItemM80608F5 = m80608F5(path, this.f75063d.getAtt_video() != null ? this.f75063d.getAtt_video().getFileTitle() : this.f75063d.getAtt_clouddisk() != null ? this.f75063d.getAtt_clouddisk().getName() : this.f75063d.getAtt_noteVideo() != null ? this.f75063d.getAtt_noteVideo().getFileTitle() : "", hd2, sd2, objectId);
        this.f75065f = videoItemM80608F5;
        this.f75060a.m102526M2(videoItemM80608F5, CacheConfig.noCache(), this.f75065f.getName());
        if (!C26117w.m106867s(this.f75065f.getSubtitleUrl())) {
            this.f75060a.m102262V0(this.f75065f.getSubtitleUrl());
        }
        this.f75060a.setDismissControlTime(4000);
        this.f75060a.getTitleTextView().setVisibility(0);
        this.f75060a.getBackButton().setVisibility(0);
        this.f75060a.getSpeedButton().setVisibility(0);
        this.f75060a.setFullscreenButtonVisibility(0);
        this.f75060a.mo102327n0();
    }

    /* renamed from: R5 */
    public final void m80616R5() {
        ExtendVideoPlayer extendVideoPlayer = (ExtendVideoPlayer) findViewById(C8207R.id.videoPlayer);
        this.f75060a = extendVideoPlayer;
        extendVideoPlayer.getBackButton().setOnClickListener(new ViewOnClickListenerC20345k());
        C41769g c41769g = new C41769g(this, this.f75060a);
        this.f75061b = c41769g;
        c41769g.m168958C(false);
        this.f75060a.setFullscreenButtonListener(new ViewOnClickListenerC20347m());
        this.f75060a.setVideoAllCallBack(new C20348n());
        this.f75060a.setLockClickListener(new C20349o());
        this.f75060a.setShotscreenEnable(Boolean.TRUE);
        this.f75060a.getShotScreenButton().setOnClickListener(new ViewOnClickListenerC20350p());
        this.f75060a.setShowCenterPlayButton(false);
        this.f75060a.setIsTouchWiget(true);
        if (this.f75060a.getShareButton() != null) {
            this.f75060a.getShareButton().setVisibility(this.f75070k ? 0 : 8);
            this.f75060a.getShareButton().setOnClickListener(new ViewOnClickListenerC20351q());
        }
        this.f75060a.setWifiDialogClickListener(new C20352r());
        this.f75060a.setDanmuListener(new C20353s());
        m80614O5(this.f75060a.getDanmuManager());
    }

    /* renamed from: V5 */
    public final void m80619V5(String path, String hd2, String sd2, String md2) {
        ClassCastScreenManager.m101093h().m101115T(this, path, hd2, sd2, md2, this.f75063d.getAtt_video() != null ? this.f75063d.getAtt_video().getFileTitle() : this.f75063d.getAtt_clouddisk() != null ? this.f75063d.getAtt_clouddisk().getName() : this.f75063d.getAtt_noteVideo() != null ? this.f75063d.getAtt_noteVideo().getFileTitle() : "");
        finish();
    }

    /* renamed from: W5 */
    public final void m80620W5(String videoPath) {
        File file = new File(videoPath);
        if (file.exists()) {
            C10365p.m39541a(this, new C20338d(file));
        }
    }

    /* renamed from: Z5 */
    public final void m80623Z5() {
        Attachment attachment = this.f75063d;
        if (attachment == null) {
            new C38876c(this).m158743q("android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.player.attachment.b
                @Override // r40.InterfaceC39432g
                public final void accept(Object obj) {
                    AttachmentVideoActivity.m80579T4(this.f75153a, (Boolean) obj);
                }
            });
        } else if (attachment.getAtt_video() != null) {
            C10365p.m39541a(this, new C20337c());
        }
    }

    /* renamed from: a6 */
    public final void m80624a6() {
        new C38876c(this).m158743q("android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.player.attachment.c
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                AttachmentVideoActivity.m80581W4(this.f75154a, (Boolean) obj);
            }
        });
    }

    /* renamed from: d6 */
    public final void m80625d6() {
        C40279a c40279a = new C40279a();
        c40279a.m163559i(this, m80578K5());
        c40279a.m163576z(this.f75060a);
        c40279a.m163574x(new C20336b());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        C28854g c28854g = this.f75066g;
        if (c28854g != null) {
            c28854g.m115293m();
        }
        this.f75060a.setVideoAllCallBack(null);
        super.onBackPressed();
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m80579T4(AttachmentVideoActivity attachmentVideoActivity, Boolean bool) {
        attachmentVideoActivity.getClass();
        if (bool.booleanValue()) {
            if (attachmentVideoActivity.f75065f != null) {
                String strM80612J5 = attachmentVideoActivity.m80612J5();
                if (!C26117w.m106867s(strM80612J5)) {
                    if (!strM80612J5.startsWith("http") && !strM80612J5.startsWith("https")) {
                        attachmentVideoActivity.m80620W5(strM80612J5);
                        return;
                    } else {
                        attachmentVideoActivity.f75060a.mo81229a();
                        attachmentVideoActivity.m80606C5(strM80612J5, 1);
                        return;
                    }
                }
                C6518a.m23606k(attachmentVideoActivity, attachmentVideoActivity.getResources().getString(C8207R.string.public_permission_external_storage_failed)).m23623s();
                return;
            }
            return;
        }
        C6518a.m23606k(attachmentVideoActivity, attachmentVideoActivity.getResources().getString(C8207R.string.public_permission_external_storage_failed)).m23623s();
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m80580U4(AttachmentVideoActivity attachmentVideoActivity, Boolean bool) {
        attachmentVideoActivity.getClass();
        if (bool.booleanValue()) {
            attachmentVideoActivity.f75064e.m80768n(attachmentVideoActivity, attachmentVideoActivity.f75063d);
        } else {
            C6518a.m23606k(attachmentVideoActivity, attachmentVideoActivity.getResources().getString(C8207R.string.public_permission_external_storage_failed)).m23623s();
        }
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m80581W4(AttachmentVideoActivity attachmentVideoActivity, Boolean bool) {
        attachmentVideoActivity.getClass();
        if (bool.booleanValue()) {
            if (attachmentVideoActivity.f75065f != null) {
                String strM80612J5 = attachmentVideoActivity.m80612J5();
                if (C26117w.m106867s(strM80612J5)) {
                    strM80612J5 = attachmentVideoActivity.m80613L5();
                }
                if (!C26117w.m106867s(strM80612J5)) {
                    if (!strM80612J5.startsWith("http") && !strM80612J5.startsWith("https")) {
                        attachmentVideoActivity.m80621X5(strM80612J5);
                        return;
                    } else {
                        attachmentVideoActivity.f75060a.mo81229a();
                        attachmentVideoActivity.m80606C5(strM80612J5, 2);
                        return;
                    }
                }
                C6518a.m23606k(attachmentVideoActivity, attachmentVideoActivity.getResources().getString(C8207R.string.save_gallery_failed)).m23623s();
                return;
            }
            return;
        }
        C6518a.m23606k(attachmentVideoActivity, attachmentVideoActivity.getResources().getString(C8207R.string.public_permission_external_storage_failed)).m23623s();
    }

    /* renamed from: C5 */
    public final void m80606C5(String videoPath, int type) {
        File file = new File(C3030c.m4703l(videoPath));
        this.f75067h = file;
        if (file.exists()) {
            if (type == 2) {
                m80621X5(this.f75067h.getAbsolutePath());
                return;
            } else {
                m80620W5(this.f75067h.getAbsolutePath());
                return;
            }
        }
        m80609G5(videoPath, type);
    }

    /* renamed from: T5 */
    public final boolean m80617T5(String path, String hd2, String sd2, String md2) {
        if (C26117w.m106867s(hd2)) {
            if (!C26117w.m106867s(sd2)) {
                hd2 = sd2;
            } else if (!C26117w.m106867s(md2)) {
                hd2 = md2;
            } else {
                hd2 = "";
            }
        }
        if ((!hd2.startsWith("http") && !hd2.startsWith("https")) || ClassCastScreenManager.m101093h().m101129m() != 1) {
            return false;
        }
        return true;
    }

    /* renamed from: U5 */
    public final void m80618U5() {
        m80587c6();
        if (this.f75063d.getAtt_video() == null && this.f75063d.getAtt_clouddisk() == null && this.f75063d.getAtt_noteVideo() == null) {
            return;
        }
        this.f75060a.getLoadingView().setVisibility(0);
        this.f75064e.m80776v(new C20343i());
        new C38876c(this).m158743q("android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.player.attachment.d
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                AttachmentVideoActivity.m80580U4(this.f75155a, (Boolean) obj);
            }
        });
        m80611I5();
    }

    /* renamed from: X5 */
    public final void m80621X5(String videoPath) {
        if (!C33960f.m137129e(videoPath)) {
            if (videoPath.startsWith("file://")) {
                videoPath = videoPath.replace("file://", "");
            }
            File file = new File(videoPath);
            if (file.exists()) {
                C40496a.m164887c().mo31222a(new C20340f(file, getApplicationContext())).mo31204a(this, new C20339e());
            }
        }
    }

    /* renamed from: Y5 */
    public final void m80622Y5(Bitmap bitmap) {
        C33617e.m135919n(this, bitmap);
        C6518a.m23606k(this, getString(C8207R.string.shot_image_save)).m23623s();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        C8163b.m31317j(getWindow(), -16777216, false);
        m80585b6(this);
        setContentView(C8207R.layout.activity_normal_video);
        Bundle extras = getIntent().getExtras();
        this.f75064e = new C20401o(this);
        if (extras != null) {
            this.f75063d = (Attachment) extras.getParcelable("videoAttachment");
            this.f75070k = extras.getBoolean("canDownload", true);
        }
        m80616R5();
        Attachment attachment = this.f75063d;
        if (attachment != null) {
            if (attachment.getAtt_video() != null || this.f75063d.getAtt_clouddisk() != null || this.f75063d.getAtt_noteVideo() != null) {
                m80618U5();
            }
        } else {
            finish();
        }
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f75060a.mo81228Z();
        C41769g c41769g = this.f75061b;
        if (c41769g != null) {
            c41769g.m168973x();
        }
        ChatRoomHelper chatRoomHelper = this.f75069j;
        if (chatRoomHelper != null) {
            chatRoomHelper.m81590a0();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        NBSActionInstrumentation.onKeyDownAction(keyCode);
        if (keyCode == 4) {
            m80607E5();
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f75060a.mo81229a();
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        this.f75060a.mo81239n();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
