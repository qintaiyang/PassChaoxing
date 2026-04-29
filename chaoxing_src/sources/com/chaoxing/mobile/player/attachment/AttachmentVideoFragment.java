package com.chaoxing.mobile.player.attachment;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ax.C2815a;
import bw.C3030c;
import com.alibaba.android.arouter.utils.C3734b;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.load.engine.AbstractC5467h;
import com.bumptech.glide.request.C5576h;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttCloudDiskFile;
import com.chaoxing.mobile.attachment.model.AttNoteVideo;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.clouddisk.C10365p;
import com.chaoxing.mobile.clouddisk.C10400s;
import com.chaoxing.mobile.clouddisk.CloudObject;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.ForwardVideoInfo;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.live.voicelive.DanmakuTagModel;
import com.chaoxing.mobile.player.C20595d;
import com.chaoxing.mobile.player.attachment.C20397k;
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
import com.chaoxing.videoplayer.player.AttachmentVideoPlayer;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.InterfaceC28851d;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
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
import p791nt.C38016i;
import p791nt.InterfaceC38010c;
import p791nt.InterfaceC38017j;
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
public class AttachmentVideoFragment extends BaseFragment {

    /* renamed from: e */
    public AttachmentVideoPlayer f75098e;

    /* renamed from: f */
    public C41769g f75099f;

    /* renamed from: h */
    public Attachment f75101h;

    /* renamed from: i */
    public C20397k f75102i;

    /* renamed from: j */
    public VideoItem f75103j;

    /* renamed from: k */
    public C28854g f75104k;

    /* renamed from: l */
    public File f75105l;

    /* renamed from: n */
    public ChatRoomHelper f75107n;

    /* renamed from: o */
    public CloudObject f75108o;

    /* renamed from: p */
    public InterfaceC20376v f75109p;

    /* renamed from: q */
    public PopupWindow f75110q;

    /* renamed from: g */
    public Handler f75100g = new Handler();

    /* renamed from: m */
    public int f75106m = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoFragment$a */
    public class C20355a implements ChatRoomHelper.InterfaceC20619x {
        public C20355a() {
        }

        @Override // com.chaoxing.mobile.player.danmu.ChatRoomHelper.InterfaceC20619x
        /* renamed from: a */
        public void mo80627a(boolean switchState) {
            AttachmentVideoFragment.this.f75098e.m102484V2();
        }

        @Override // com.chaoxing.mobile.player.danmu.ChatRoomHelper.InterfaceC20619x
        /* renamed from: b */
        public long mo80628b() {
            if (AttachmentVideoFragment.this.f75098e.m102305J()) {
                return AttachmentVideoFragment.this.f75098e.getCurrentPositionWhenPlaying();
            }
            return -1L;
        }

        @Override // com.chaoxing.mobile.player.danmu.ChatRoomHelper.InterfaceC20619x
        /* renamed from: c */
        public void mo80629c() {
            if (AttachmentVideoFragment.this.f75098e == null || !AttachmentVideoFragment.this.f75098e.m102305J()) {
                return;
            }
            AttachmentVideoFragment.this.f75098e.mo81239n();
        }

        @Override // com.chaoxing.mobile.player.danmu.ChatRoomHelper.InterfaceC20619x
        /* renamed from: d */
        public void mo80630d() {
            if (AttachmentVideoFragment.this.f75098e == null || !AttachmentVideoFragment.this.f75098e.m102305J()) {
                return;
            }
            AttachmentVideoFragment.this.f75098e.mo81229a();
        }

        @Override // com.chaoxing.mobile.player.danmu.ChatRoomHelper.InterfaceC20619x
        /* renamed from: e */
        public void mo80631e(VideoReportView reportView) {
            if (reportView == null && AttachmentVideoFragment.this.f75098e.getUpperView() == null) {
                return;
            }
            AttachmentVideoFragment.this.f75098e.getUpperView().removeAllViews();
            AttachmentVideoFragment.this.f75098e.getUpperView().addView(reportView);
            AttachmentVideoFragment.this.f75098e.getUpperView().setVisibility(0);
        }

        @Override // com.chaoxing.mobile.player.danmu.ChatRoomHelper.InterfaceC20619x
        /* renamed from: f */
        public boolean mo80632f() {
            return AttachmentVideoFragment.this.f75098e.m102308M();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoFragment$b */
    public class C20356b implements C40279a.h {
        public C20356b() {
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, AttachmentVideoFragment.this.getResources().getString(C8207R.string.save_cloud))) {
                AttachmentVideoFragment.this.m80676ga();
            } else if (C26117w.m106852d(item, AttachmentVideoFragment.this.getResources().getString(C8207R.string.save_image_to_gallery))) {
                AttachmentVideoFragment.this.m80677ha();
            } else if (C26117w.m106852d(item, AttachmentVideoFragment.this.getResources().getString(C8207R.string.grouplist_forward))) {
                AttachmentVideoFragment.this.m80664P9();
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoFragment$c */
    public class C20357c implements C10365p.a {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoFragment$c$a */
        public class a implements C10400s.h0 {
            public a() {
            }

            @Override // com.chaoxing.mobile.clouddisk.C10400s.h0
            /* renamed from: a */
            public void mo34947a(int code, String message) {
                C6518a.m23606k(AttachmentVideoFragment.this.getContext(), message).m23623s();
            }
        }

        public C20357c() {
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
            C10400s.m39658n(AttachmentVideoFragment.this.getContext()).m39680s(AttachmentVideoFragment.this.getContext(), AttachmentVideoFragment.this.f75101h, chooseFolder, rootFolder, new a());
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoFragment$d */
    public class C20358d implements C10365p.a {

        /* renamed from: a */
        public final /* synthetic */ File f75115a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoFragment$d$a */
        public class a implements C10400s.h0 {
            public a() {
            }

            @Override // com.chaoxing.mobile.clouddisk.C10400s.h0
            /* renamed from: a */
            public void mo34947a(int code, String message) {
                C6518a.m23606k(AttachmentVideoFragment.this.getContext(), message).m23623s();
            }
        }

        public C20358d(final File val$file) {
            this.f75115a = val$file;
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
            C10400s.m39658n(AttachmentVideoFragment.this.getContext()).m39687z(AttachmentVideoFragment.this.getContext(), Uri.fromFile(this.f75115a), chooseFolder, rootFolder, new a());
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoFragment$e */
    public class C20359e implements InterfaceC40499d<Uri> {
        public C20359e() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Uri uri) {
            if (uri != null) {
                C6518a.m23606k(AttachmentVideoFragment.this.getContext(), "视频已保存到相册").m23623s();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoFragment$f */
    public class C20360f implements InterfaceC40498c<Uri> {

        /* renamed from: a */
        public final /* synthetic */ File f75119a;

        /* renamed from: b */
        public final /* synthetic */ Context f75120b;

        public C20360f(final File val$videoFile, final Context val$appContext) {
            this.f75119a = val$videoFile;
            this.f75120b = val$appContext;
        }

        /* renamed from: a */
        public Uri m80706a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Long.valueOf(System.currentTimeMillis()));
            String name = this.f75119a.getName();
            if (!this.f75119a.getName().contains(".mp4")) {
                name = str + ".mp4";
            }
            Uri uriM135924s = C33617e.m135924s(this.f75120b, this.f75119a, name);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return uriM135924s;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Uri doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Uri uriM80706a = m80706a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return uriM80706a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoFragment$g */
    public class C20361g implements InterfaceC28851d {

        /* renamed from: a */
        public final /* synthetic */ int f75122a;

        public C20361g(final int val$type) {
            this.f75122a = val$type;
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void taskEnd(@NonNull C28854g task, @NonNull EndCause cause, @Nullable Exception realCause) {
            if (cause == EndCause.COMPLETED && AttachmentVideoFragment.this.f75105l != null && AttachmentVideoFragment.this.f75105l.exists()) {
                if (this.f75122a == 2) {
                    AttachmentVideoFragment attachmentVideoFragment = AttachmentVideoFragment.this;
                    attachmentVideoFragment.m80675fa(attachmentVideoFragment.f75105l.getAbsolutePath());
                } else {
                    AttachmentVideoFragment attachmentVideoFragment2 = AttachmentVideoFragment.this;
                    attachmentVideoFragment2.m80674ea(attachmentVideoFragment2.f75105l.getAbsolutePath());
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
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoFragment$h */
    public class C20362h extends C2815a<Attachment> {
        public C20362h() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoFragment$i */
    public class C20363i implements C20397k.f {
        public C20363i() {
        }

        @Override // com.chaoxing.mobile.player.attachment.C20397k.f
        /* renamed from: a */
        public void mo71855a(String path, CloudObject cloudFile) {
            String httphd;
            String objectid;
            String httpmd;
            String http;
            AttachmentVideoFragment.this.f75108o = cloudFile;
            AttachmentVideoFragment.this.f75098e.getLoadingView().setVisibility(8);
            if (cloudFile != null) {
                httphd = cloudFile.getHttphd();
                httpmd = cloudFile.getHttpmd();
                http = cloudFile.getHttp();
                objectid = cloudFile.getObjectid();
            } else {
                httphd = "";
                objectid = null;
                httpmd = "";
                http = httpmd;
            }
            if (AttachmentVideoFragment.this.m80700aa(httphd, http, httpmd)) {
                AttachmentVideoFragment.this.m80673da(path, cloudFile.getHttphd(), cloudFile.getHttp(), cloudFile.getHttpmd());
                return;
            }
            if (!C33960f.m137127c(path)) {
                Uri uri = Uri.parse(path);
                if (UriFile.isFileUri(uri) || UriFile.isMediaUri(uri)) {
                    AttachmentVideoFragment.this.m80701ca();
                    return;
                }
            }
            if (AttachmentVideoFragment.this.f75098e.getThumbImageViewLayout().getVisibility() == 8) {
                AttachmentVideoFragment.this.m80681la();
            }
            AttachmentVideoFragment.this.m80671Y9(path, httphd, http, objectid);
        }

        @Override // com.chaoxing.mobile.player.attachment.C20397k.f
        public void onError() {
            AttachmentVideoFragment.this.f75098e.getLoadingView().setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoFragment$j */
    public class RunnableC20364j implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC20364j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AttachmentVideoFragment.this.getActivity().finish();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoFragment$k */
    public class ViewOnClickListenerC20365k implements View.OnClickListener {
        public ViewOnClickListenerC20365k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            AttachmentVideoFragment.this.m80661M9();
            AttachmentVideoFragment.this.getActivity().finish();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoFragment$l */
    public class C20366l extends AbstractC41861n<Bitmap> {
        public C20366l() {
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(Bitmap bitmap, InterfaceC0070f<? super Bitmap> transition) {
            if (C26119y.m106919e0(AttachmentVideoFragment.this.getActivity()) || bitmap == null || bitmap.isRecycled()) {
                return;
            }
            AttachmentVideoFragment.this.m80659K9(bitmap);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoFragment$m */
    public class C20367m extends AbstractC41861n<Bitmap> {
        public C20367m() {
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(Bitmap bitmap, InterfaceC0070f<? super Bitmap> transition) {
            if (C26119y.m106919e0(AttachmentVideoFragment.this.getActivity()) || bitmap == null || bitmap.isRecycled()) {
                return;
            }
            AttachmentVideoFragment.this.m80659K9(bitmap);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoFragment$n */
    public class ViewOnClickListenerC20368n implements View.OnClickListener {
        public ViewOnClickListenerC20368n() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            AttachmentVideoFragment.this.m80669W9();
            AttachmentVideoFragment.this.f75099f.m168974y();
            AttachmentVideoFragment.this.f75098e.mo81230b2(AttachmentVideoFragment.this.getContext(), true, true);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoFragment$o */
    public class C20369o extends C38014g {
        public C20369o() {
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: b */
        public void mo80637b(String url, Object... objects) {
            AttachmentVideoFragment.this.f75098e.getThumbImageViewLayout().removeAllViews();
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: c */
        public void mo80638c(MotionEvent e11) {
            AttachmentVideoFragment.this.m80683ma();
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: d */
        public void mo80639d(String url, Object... objects) {
            AttachmentVideoFragment.m80656H9(AttachmentVideoFragment.this);
            if (AttachmentVideoFragment.this.f75106m >= 3) {
                C6518a.m23606k(AttachmentVideoFragment.this.getContext(), "视频播放线路存在错误").m23623s();
                return;
            }
            AttachmentVideoFragment.this.f75098e.setDefaultClarity(ClarityItem.f95265SD);
            AttachmentVideoFragment.this.f75098e.m102526M2(AttachmentVideoFragment.this.f75103j, CacheConfig.noCache(), AttachmentVideoFragment.this.f75103j.getName());
            AttachmentVideoFragment.this.f75098e.mo102327n0();
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: e */
        public void mo80709e(String url, Object... objects) {
            AttachmentVideoFragment.this.f75099f.m168974y();
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: h */
        public void mo80640h(String url, Object... objects) {
            if (AttachmentVideoFragment.this.f75107n != null && AttachmentVideoFragment.this.f75107n.m81583S()) {
                AttachmentVideoFragment.this.f75107n.m81592c0(AttachmentVideoFragment.this.f75098e.getCurrentPositionWhenPlaying());
            }
            AttachmentVideoFragment.this.f75098e.getShotScreenButton().setVisibility(8);
            if (AttachmentVideoFragment.this.f75109p != null) {
                AttachmentVideoFragment.this.f75109p.mo69074a();
            }
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: m */
        public void mo80641m(String url, Object... objects) {
            if (AttachmentVideoFragment.this.f75107n != null) {
                AttachmentVideoFragment.this.f75107n.m81570A();
            }
        }

        @Override // p791nt.C38014g, p791nt.InterfaceC38013f
        /* renamed from: s */
        public void mo80642s(String url, Object... objects) {
            if (AttachmentVideoFragment.this.f75107n != null) {
                AttachmentVideoFragment.this.f75107n.m81570A();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoFragment$p */
    public class C20370p implements InterfaceC38010c {
        public C20370p() {
        }

        @Override // p791nt.InterfaceC38010c
        /* renamed from: a */
        public void mo80643a(View view, boolean lock) {
            AttachmentVideoFragment.this.f75099f.m168958C(!lock);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoFragment$q */
    public class ViewOnClickListenerC20371q implements View.OnClickListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoFragment$q$a */
        public class a implements InterfaceC38017j {
            public a() {
            }

            @Override // p791nt.InterfaceC38017j
            /* renamed from: a */
            public void mo69072a(Bitmap bitmap) {
                if (bitmap != null) {
                    C20595d.m81541b(AttachmentVideoFragment.this.getActivity(), bitmap);
                }
            }
        }

        public ViewOnClickListenerC20371q() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            AttachmentVideoFragment.this.f75098e.m102527N2(new a());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoFragment$r */
    public class ViewOnClickListenerC20372r implements View.OnClickListener {
        public ViewOnClickListenerC20372r() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            AttachmentVideoFragment.this.m80664P9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoFragment$s */
    public class C20373s implements InterfaceC40564b {
        public C20373s() {
        }

        @Override // p998ut.InterfaceC40564b
        /* renamed from: b */
        public void mo80645b() {
            AttachmentVideoFragment.this.getActivity().finish();
        }

        @Override // p998ut.InterfaceC40564b
        /* renamed from: a */
        public void mo80644a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoFragment$t */
    public class C20374t implements InterfaceC40091a {
        public C20374t() {
        }

        @Override // st.InterfaceC40091a
        /* renamed from: a */
        public void mo80646a(boolean isOpen) {
            String objectId2;
            String resid;
            if (AttachmentVideoFragment.this.f75101h.getAtt_video() != null) {
                objectId2 = AttachmentVideoFragment.this.f75101h.getAtt_video().getObjectId2();
                resid = AttachmentVideoFragment.this.f75101h.getAtt_video().getResid();
            } else if (AttachmentVideoFragment.this.f75101h.getAtt_clouddisk() != null) {
                objectId2 = AttachmentVideoFragment.this.f75101h.getAtt_clouddisk().getFileId();
                resid = AttachmentVideoFragment.this.f75101h.getAtt_clouddisk().getResid();
            } else if (AttachmentVideoFragment.this.f75101h.getAtt_noteVideo() != null) {
                objectId2 = AttachmentVideoFragment.this.f75101h.getAtt_noteVideo().getObjectId2();
                resid = AttachmentVideoFragment.this.f75101h.getAtt_noteVideo().getResid();
            } else {
                objectId2 = "";
                resid = "";
            }
            if (AttachmentVideoFragment.this.f75107n != null) {
                AttachmentVideoFragment.this.f75107n.m81599j0(AttachmentVideoFragment.this.getContext(), objectId2, resid, isOpen);
            }
        }

        @Override // st.InterfaceC40091a
        /* renamed from: b */
        public void mo80647b() {
            if (AttachmentVideoFragment.this.f75107n != null) {
                AttachmentVideoFragment.this.f75107n.m81602m0(AttachmentVideoFragment.this.getContext());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoFragment$u */
    public class C20375u implements C24974a.a {
        public C20375u() {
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

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoFragment$v */
    public interface InterfaceC20376v {
        /* renamed from: a */
        void mo69074a();

        void onProgress(long curTime, long duration);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.attachment.AttachmentVideoFragment$w */
    public class C20377w extends C38016i {
        public C20377w() {
        }

        public /* synthetic */ C20377w(AttachmentVideoFragment attachmentVideoFragment, ViewOnClickListenerC20365k viewOnClickListenerC20365k) {
            this();
        }

        @Override // p791nt.C38016i, p791nt.InterfaceC38015h
        /* renamed from: b */
        public void mo80710b(int progress, int currentPosition, int duration) {
            if (AttachmentVideoFragment.this.f75109p != null) {
                AttachmentVideoFragment.this.f75109p.onProgress(currentPosition, duration);
            }
        }
    }

    /* renamed from: H9 */
    public static /* synthetic */ int m80656H9(AttachmentVideoFragment attachmentVideoFragment) {
        int i11 = attachmentVideoFragment.f75106m;
        attachmentVideoFragment.f75106m = i11 + 1;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K9 */
    public void m80659K9(Bitmap bitmap) {
        if (bitmap == null) {
            return;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float width2 = width > height ? C6515e.m23596a(requireActivity()).getWidth() / width : C6515e.m23596a(requireActivity()).getHeight() / height;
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
        this.f75098e.setThumbImageView(relativeLayout);
        this.f75098e.getThumbImageViewLayout().setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M9 */
    public void m80661M9() {
        C41769g c41769g = this.f75099f;
        if (c41769g != null && c41769g.m168965p() == 0) {
            this.f75098e.m102252K0();
            return;
        }
        C28854g c28854g = this.f75104k;
        if (c28854g != null) {
            c28854g.m115293m();
        }
        this.f75098e.setVideoAllCallBack(null);
    }

    /* renamed from: N9 */
    private VideoItem m80662N9(String url, String name, String hd2, String sd2, String objectId) {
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

    /* renamed from: O9 */
    private void m80663O9(String videoPath, int type) {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        arrayList.add(C26107m.f100226a);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(C32522f.m132397d());
        map.put("User-Agent", arrayList);
        map.put(HttpHeaders.ACCEPT_LANGUAGE, arrayList2);
        C28854g c28854gM115306b = new C28854g.a(videoPath, this.f75105l).m115309e(this.f75103j.getFileName()).m115313i(30).m115314j(false).m115312h(map).m115306b();
        this.f75104k = c28854gM115306b;
        c28854gM115306b.m115295p(new C20361g(type));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P9 */
    public void m80664P9() {
        VideoItem videoItem = this.f75103j;
        if (videoItem == null || videoItem.getAddress() == null || this.f75103j.getAddress().getCarityList() == null) {
            C6518a.m23606k(getContext(), "视频不存在!").m23623s();
            return;
        }
        if (this.f75103j != null) {
            String strM80666R9 = m80666R9();
            if (C26117w.m106867s(strM80666R9)) {
                strM80666R9 = m80668U9();
            }
            if (C26117w.m106867s(strM80666R9)) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            Attachment attachment = this.f75101h;
            if (attachment != null) {
                if (attachment.getAtt_noteVideo() != null) {
                    String subObjectJsonString = this.f75101h.getAtt_noteVideo().getSubObjectJsonString();
                    if (!C26117w.m106865q(subObjectJsonString)) {
                        attachment = (Attachment) C41243d.m166798a().m107936s(subObjectJsonString, new C20362h().m2969g());
                    }
                }
                if (attachment == null) {
                    return;
                }
                if (attachment.getAtt_video() == null) {
                    if (attachment.getAtt_clouddisk() != null) {
                        SourceData sourceData = new SourceData();
                        sourceData.setSourceType(18);
                        arrayList.add(attachment);
                        C13449m.m51821K(getActivity(), 1, sourceData, arrayList, 0);
                        return;
                    }
                    return;
                }
                arrayList.add(attachment);
                ArrayList arrayList2 = new ArrayList();
                ForwardVideoInfo forwardVideoInfo = new ForwardVideoInfo();
                forwardVideoInfo.setLocalPath(strM80666R9);
                forwardVideoInfo.setImgUrl(attachment.getAtt_video().getCoverUrl());
                forwardVideoInfo.setThumbnailUrl(attachment.getAtt_video().getCoverUrl());
                arrayList2.add(forwardVideoInfo);
                SourceData sourceData2 = new SourceData();
                sourceData2.setVideoInfoList(arrayList2);
                C13449m.m51821K(getActivity(), 3, sourceData2, arrayList, 0);
            }
        }
    }

    /* renamed from: Q9 */
    private void m80665Q9() {
        String objectId2;
        String resid;
        if (this.f75101h.getAtt_video() != null) {
            objectId2 = this.f75101h.getAtt_video().getObjectId2();
            resid = this.f75101h.getAtt_video().getResid();
        } else if (this.f75101h.getAtt_clouddisk() != null) {
            objectId2 = this.f75101h.getAtt_clouddisk().getFileId();
            resid = this.f75101h.getAtt_clouddisk().getResid();
        } else if (this.f75101h.getAtt_noteVideo() != null) {
            objectId2 = this.f75101h.getAtt_noteVideo().getObjectId2();
            resid = this.f75101h.getAtt_noteVideo().getResid();
        } else {
            objectId2 = "";
            resid = "";
        }
        ChatRoomHelper chatRoomHelper = this.f75107n;
        if (chatRoomHelper != null) {
            chatRoomHelper.m81575H(resid, objectId2, false);
        }
    }

    /* renamed from: R9 */
    private String m80666R9() {
        VideoAddress address = this.f75103j.getAddress();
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

    /* renamed from: S9 */
    private List<String> m80667S9() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getResources().getString(C8207R.string.save_cloud));
        arrayList.add(getResources().getString(C8207R.string.save_image_to_gallery));
        return arrayList;
    }

    /* renamed from: U9 */
    private String m80668U9() {
        VideoAddress address = this.f75103j.getAddress();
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

    /* renamed from: X9 */
    private void m80670X9(C24975b danmuManager) {
        if (this.f75098e == null) {
            return;
        }
        this.f75107n = ChatRoomHelper.m81544I(getContext());
        this.f75098e.m102482T2(false, true);
        this.f75107n.m81598i0(true);
        this.f75107n.m81581P(getContext(), danmuManager, new C20375u());
        this.f75107n.m81600k0(new C20355a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y9 */
    public void m80671Y9(String path, String hd2, String sd2, String objectId) {
        VideoItem videoItemM80662N9 = m80662N9(path, this.f75101h.getAtt_video() != null ? this.f75101h.getAtt_video().getFileTitle() : this.f75101h.getAtt_clouddisk() != null ? this.f75101h.getAtt_clouddisk().getName() : this.f75101h.getAtt_noteVideo() != null ? this.f75101h.getAtt_noteVideo().getFileTitle() : "", hd2, sd2, objectId);
        this.f75103j = videoItemM80662N9;
        this.f75098e.m102526M2(videoItemM80662N9, CacheConfig.noCache(), this.f75103j.getName());
        if (!C26117w.m106867s(this.f75103j.getSubtitleUrl())) {
            this.f75098e.m102262V0(this.f75103j.getSubtitleUrl());
        }
        this.f75098e.setDismissControlTime(4000);
        this.f75098e.getTitleTextView().setVisibility(0);
        this.f75098e.getBackButton().setVisibility(0);
        this.f75098e.getSpeedButton().setVisibility(0);
        this.f75098e.setFullscreenButtonVisibility(0);
        this.f75098e.mo102327n0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: da */
    public void m80673da(String path, String hd2, String sd2, String md2) {
        ClassCastScreenManager.m101093h().m101115T(getContext(), path, hd2, sd2, md2, this.f75101h.getAtt_video() != null ? this.f75101h.getAtt_video().getFileTitle() : this.f75101h.getAtt_clouddisk() != null ? this.f75101h.getAtt_clouddisk().getName() : this.f75101h.getAtt_noteVideo() != null ? this.f75101h.getAtt_noteVideo().getFileTitle() : "");
        getActivity().finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ea */
    public void m80674ea(String videoPath) {
        File file = new File(videoPath);
        if (file.exists()) {
            C10365p.m39541a(getContext(), new C20358d(file));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ga */
    public void m80676ga() {
        Attachment attachment = this.f75101h;
        if (attachment == null) {
            new C38876c(this).m158743q("android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.player.attachment.f
                @Override // r40.InterfaceC39432g
                public final void accept(Object obj) {
                    AttachmentVideoFragment.m80678j9(this.f75157a, (Boolean) obj);
                }
            });
        } else if (attachment.getAtt_video() != null) {
            C10365p.m39541a(getContext(), new C20357c());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ha */
    public void m80677ha() {
        new C38876c(this).m158743q("android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.player.attachment.e
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                AttachmentVideoFragment.m80680l9(this.f75156a, (Boolean) obj);
            }
        });
    }

    private void initView(View rootView) {
        AttachmentVideoPlayer attachmentVideoPlayer = (AttachmentVideoPlayer) rootView.findViewById(C8207R.id.videoPlayer);
        this.f75098e = attachmentVideoPlayer;
        attachmentVideoPlayer.getBackButton().setOnClickListener(new ViewOnClickListenerC20365k());
        this.f75098e.setShowFullAnimation(false);
        this.f75098e.setRotateViewAuto(false);
        this.f75098e.setAutoFullWithSize(true);
        C41769g c41769g = new C41769g(getActivity(), this.f75098e);
        this.f75099f = c41769g;
        c41769g.m168958C(false);
        this.f75098e.setFullscreenButtonListener(new ViewOnClickListenerC20368n());
        this.f75098e.setVideoAllCallBack(new C20369o());
        this.f75098e.setLockClickListener(new C20370p());
        this.f75098e.setShotscreenEnable(Boolean.FALSE);
        this.f75098e.setShotScreenButtonListener(new ViewOnClickListenerC20371q());
        this.f75098e.setShowCenterPlayButton(true);
        this.f75098e.setIsTouchWiget(true);
        if (this.f75098e.getShareButton() != null) {
            this.f75098e.getShareButton().setVisibility(0);
            this.f75098e.setShareButtonClickListener(new ViewOnClickListenerC20372r());
        }
        this.f75098e.setWifiDialogClickListener(new C20373s());
        this.f75098e.setDanmuListener(new C20374t());
        this.f75098e.setVideoProgressListener(new C20377w(this, null));
        if (this.f75098e.getMoreButton() != null) {
            this.f75098e.getMoreButton().setVisibility(0);
        }
        m80670X9(this.f75098e.getDanmuManager());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: la */
    public void m80681la() {
        String coverUrl;
        String strM4697f;
        Attachment attachment = this.f75101h;
        if (attachment == null) {
            return;
        }
        AttVideo att_video = attachment.getAtt_video();
        AttCloudDiskFile att_clouddisk = this.f75101h.getAtt_clouddisk();
        AttNoteVideo att_noteVideo = this.f75101h.getAtt_noteVideo();
        if (att_video == null && att_clouddisk == null && att_noteVideo == null) {
            return;
        }
        this.f75098e.getThumbImageViewLayout().setVisibility(8);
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
            ComponentCallbacks2C5403c.m17356G(this).mo17582U(C5576h.m18358Y0(AbstractC5467h.f16004d).mo18336x0(C8207R.drawable.dynamic_place_holder).mo18337y(C8207R.drawable.ic_default_chat_image).mo18308f()).mo17592t().mo17506c(file).m17544j1(new C20366l());
        } else {
            if (C26117w.m106867s(coverUrl)) {
                return;
            }
            ComponentCallbacks2C5403c.m17356G(this).mo17582U(C5576h.m18358Y0(AbstractC5467h.f16004d).mo18336x0(C8207R.drawable.dynamic_place_holder).mo18337y(C8207R.drawable.ic_default_chat_image).mo18308f()).mo17592t().load(coverUrl).m17544j1(new C20367m());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ma */
    public void m80683ma() {
        C40279a c40279a = new C40279a();
        c40279a.m163559i(getContext(), m80667S9());
        c40279a.m163576z(this.f75098e);
        c40279a.m163574x(new C20356b());
    }

    /* renamed from: T9 */
    public long m80697T9() {
        if (this.f75098e != null) {
            return r0.getCurrentPositionWhenPlaying();
        }
        return 0L;
    }

    /* renamed from: V9 */
    public Attachment m80698V9() {
        String fileId;
        if (this.f75101h.getAttachmentType() == 51) {
            return this.f75101h;
        }
        if (this.f75108o == null) {
            return null;
        }
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(51);
        AttNoteVideo attNoteVideo = new AttNoteVideo();
        String resid = "";
        String fileTitle = C26117w.m106865q(this.f75108o.getFilename()) ? this.f75101h.getAtt_video() != null ? this.f75101h.getAtt_video().getFileTitle() : this.f75101h.getAtt_clouddisk() != null ? this.f75101h.getAtt_clouddisk().getName() : "" : this.f75108o.getFilename();
        attNoteVideo.setFileTitle(fileTitle);
        if (!C26117w.m106865q(fileTitle)) {
            attNoteVideo.setType(fileTitle.substring(fileTitle.lastIndexOf(C3734b.f7400h) + 1));
        }
        attNoteVideo.setCoverUrl(this.f75108o.getScreenshot());
        if (this.f75098e != null) {
            attNoteVideo.setVideoLength(r2.getDuration());
            attNoteVideo.setVideoWidth(this.f75098e.getCurrentVideoWidth());
            attNoteVideo.setVideoHeight(this.f75098e.getCurrentVideoHeight());
        }
        attNoteVideo.setFileLength(this.f75108o.getLength());
        if (this.f75101h.getAtt_video() != null) {
            resid = this.f75101h.getAtt_video().getResid();
            fileId = this.f75101h.getAtt_video().getObjectId2();
        } else if (this.f75101h.getAtt_clouddisk() != null) {
            resid = this.f75101h.getAtt_clouddisk().getResid();
            fileId = this.f75101h.getAtt_clouddisk().getFileId();
        } else {
            fileId = "";
        }
        attNoteVideo.setResid(resid);
        attNoteVideo.setObjectId2(fileId);
        attNoteVideo.setSubObjectJsonString(C41243d.m166798a().m107913D(this.f75101h));
        attachment.setAtt_noteVideo(attNoteVideo);
        return attachment;
    }

    /* renamed from: Z9 */
    public boolean m80699Z9() {
        return this.f75098e.m102304I();
    }

    /* renamed from: ca */
    public final void m80701ca() {
        Intent intent = new Intent(getContext(), (Class<?>) AttachmentVideoActivity.class);
        intent.putExtra("videoAttachment", this.f75101h);
        getContext().startActivity(intent);
        new Handler().postDelayed(new RunnableC20364j(), 1200L);
    }

    /* renamed from: ia */
    public void m80702ia(long time) {
        AttachmentVideoPlayer attachmentVideoPlayer = this.f75098e;
        if (attachmentVideoPlayer != null) {
            if (attachmentVideoPlayer.m102305J()) {
                this.f75098e.m102320c0(time);
            } else {
                this.f75098e.setSeekOnStart(time);
                this.f75098e.mo102327n0();
            }
        }
    }

    /* renamed from: ja */
    public void m80703ja(InterfaceC20376v videoStartPlayingListener) {
        this.f75109p = videoStartPlayingListener;
    }

    /* renamed from: ka */
    public void m80704ka(InterfaceC38017j listener) {
        this.f75098e.m102527N2(listener);
    }

    /* renamed from: L9 */
    private void m80660L9(String videoPath, int type) {
        File file = new File(C3030c.m4703l(videoPath));
        this.f75105l = file;
        if (file.exists()) {
            if (type == 2) {
                m80675fa(this.f75105l.getAbsolutePath());
                return;
            } else {
                m80674ea(this.f75105l.getAbsolutePath());
                return;
            }
        }
        m80663O9(videoPath, type);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W9 */
    public void m80669W9() {
        InputMethodManager inputMethodManager = (InputMethodManager) getActivity().getSystemService("input_method");
        View currentFocus = getActivity().getCurrentFocus();
        if (currentFocus != null) {
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
    }

    /* renamed from: ba */
    private void m80672ba() {
        m80681la();
        if (this.f75101h.getAtt_video() == null && this.f75101h.getAtt_clouddisk() == null && this.f75101h.getAtt_noteVideo() == null) {
            return;
        }
        this.f75098e.getLoadingView().setVisibility(0);
        this.f75102i.m80749u(new C20363i());
        new C38876c(this).m158743q("android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.player.attachment.g
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                AttachmentVideoFragment.m80679k9(this.f75158a, (Boolean) obj);
            }
        });
        m80665Q9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fa */
    public void m80675fa(String videoPath) {
        if (!C33960f.m137129e(videoPath)) {
            if (videoPath.startsWith("file://")) {
                videoPath = videoPath.replace("file://", "");
            }
            File file = new File(videoPath);
            if (file.exists()) {
                C40496a.m164887c().mo31222a(new C20360f(file, getContext().getApplicationContext())).mo31204a(this, new C20359e());
            }
        }
    }

    /* renamed from: j9 */
    public static /* synthetic */ void m80678j9(AttachmentVideoFragment attachmentVideoFragment, Boolean bool) {
        attachmentVideoFragment.getClass();
        if (bool.booleanValue()) {
            if (attachmentVideoFragment.f75103j != null) {
                String strM80666R9 = attachmentVideoFragment.m80666R9();
                if (!C26117w.m106867s(strM80666R9)) {
                    if (!strM80666R9.startsWith("http") && !strM80666R9.startsWith("https")) {
                        attachmentVideoFragment.m80674ea(strM80666R9);
                        return;
                    } else {
                        attachmentVideoFragment.f75098e.mo81229a();
                        attachmentVideoFragment.m80660L9(strM80666R9, 1);
                        return;
                    }
                }
                C6518a.m23606k(attachmentVideoFragment.getContext(), attachmentVideoFragment.getResources().getString(C8207R.string.public_permission_external_storage_failed)).m23623s();
                return;
            }
            return;
        }
        C6518a.m23606k(attachmentVideoFragment.getContext(), attachmentVideoFragment.getResources().getString(C8207R.string.public_permission_external_storage_failed)).m23623s();
    }

    /* renamed from: k9 */
    public static /* synthetic */ void m80679k9(AttachmentVideoFragment attachmentVideoFragment, Boolean bool) {
        attachmentVideoFragment.getClass();
        if (bool.booleanValue()) {
            attachmentVideoFragment.f75102i.m80742n(attachmentVideoFragment.getActivity(), attachmentVideoFragment.f75101h);
        } else {
            C6518a.m23606k(attachmentVideoFragment.getContext(), attachmentVideoFragment.getResources().getString(C8207R.string.public_permission_external_storage_failed)).m23623s();
        }
    }

    /* renamed from: l9 */
    public static /* synthetic */ void m80680l9(AttachmentVideoFragment attachmentVideoFragment, Boolean bool) {
        attachmentVideoFragment.getClass();
        if (bool.booleanValue()) {
            if (attachmentVideoFragment.f75103j != null) {
                String strM80666R9 = attachmentVideoFragment.m80666R9();
                if (!C26117w.m106867s(strM80666R9)) {
                    if (!strM80666R9.startsWith("http") && !strM80666R9.startsWith("https")) {
                        attachmentVideoFragment.m80675fa(strM80666R9);
                        return;
                    } else {
                        attachmentVideoFragment.f75098e.mo81229a();
                        attachmentVideoFragment.m80660L9(strM80666R9, 2);
                        return;
                    }
                }
                C6518a.m23606k(attachmentVideoFragment.getContext(), attachmentVideoFragment.getResources().getString(C8207R.string.public_permission_external_storage_failed)).m23623s();
                return;
            }
            return;
        }
        C6518a.m23606k(attachmentVideoFragment.getContext(), attachmentVideoFragment.getResources().getString(C8207R.string.public_permission_external_storage_failed)).m23623s();
    }

    /* renamed from: aa */
    public final boolean m80700aa(String hd2, String sd2, String md2) {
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

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_normal_video, (ViewGroup) null);
        initView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        m80661M9();
        this.f75098e.mo81228Z();
        C41769g c41769g = this.f75099f;
        if (c41769g != null) {
            c41769g.m168973x();
        }
        ChatRoomHelper chatRoomHelper = this.f75107n;
        if (chatRoomHelper != null) {
            chatRoomHelper.m81590a0();
        }
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f75098e.mo81229a();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        this.f75098e.mo81239n();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        this.f75102i = new C20397k(getActivity());
        if (arguments != null) {
            Attachment attachment = (Attachment) arguments.getParcelable("videoAttachment");
            this.f75101h = attachment;
            if (attachment != null) {
                if (attachment.getAtt_video() == null && this.f75101h.getAtt_clouddisk() == null && this.f75101h.getAtt_noteVideo() == null) {
                    return;
                }
                m80672ba();
                return;
            }
            getActivity().finish();
            return;
        }
        getActivity().finish();
    }
}
