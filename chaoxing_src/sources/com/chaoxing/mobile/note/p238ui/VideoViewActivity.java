package com.chaoxing.mobile.note.p238ui;

import android.app.LoaderManager;
import android.content.Context;
import android.content.Loader;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.Display;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import bw.C3030c;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.load.engine.AbstractC5467h;
import com.bumptech.glide.request.C5576h;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.download.C6857d;
import com.chaoxing.download.InterfaceC6842a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.clouddisk.C10365p;
import com.chaoxing.mobile.clouddisk.C10400s;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.ForwardVideoInfo;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.note.manager.C17363e;
import com.chaoxing.mobile.note.p238ui.VideoViewActivity;
import com.chaoxing.mobile.widget.SectorProgressView;
import com.chaoxing.mobile.widget.media.InterfaceC23414a;
import com.chaoxing.mobile.widget.media.TextureRenderView;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataLoader;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32522f;
import ht.C33688c;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import org.apache.http.HttpHeaders;
import org.json.JSONException;
import org.json.JSONObject;
import p005a4.InterfaceC0070f;
import p1144z3.AbstractC41861n;
import p20.C38875b;
import p20.C38876c;
import p620ha.C33617e;
import p624he.C33627c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import r40.InterfaceC39432g;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class VideoViewActivity extends BaseActivity implements View.OnClickListener, SeekBar.OnSeekBarChangeListener {

    /* renamed from: b1 */
    public static final int f66428b1 = 0;

    /* renamed from: c1 */
    public static final int f66429c1 = 1;

    /* renamed from: d1 */
    public static final int f66430d1 = 2;

    /* renamed from: e1 */
    public static final int f66431e1 = 3;

    /* renamed from: f1 */
    public static final int f66432f1 = 4;

    /* renamed from: g1 */
    public static final int f66433g1 = 5;

    /* renamed from: h1 */
    public static final int f66434h1 = 152;

    /* renamed from: i1 */
    public static final int f66435i1 = -1;

    /* renamed from: j1 */
    public static final String f66436j1 = "videofile";

    /* renamed from: k1 */
    public static final int f66437k1 = 0;

    /* renamed from: l1 */
    public static final int f66438l1 = 1;

    /* renamed from: m1 */
    public static final String f66439m1 = "show_bottom_panel";

    /* renamed from: n1 */
    public static final int f66440n1 = 1;

    /* renamed from: o1 */
    public static final int f66441o1 = 2;

    /* renamed from: A */
    public View f66442A;

    /* renamed from: B */
    public View f66443B;

    /* renamed from: C */
    public TextView f66444C;

    /* renamed from: D */
    public ImageView f66446D;

    /* renamed from: E */
    public Attachment f66447E;

    /* renamed from: F */
    public C17363e f66448F;

    /* renamed from: H */
    public View f66450H;

    /* renamed from: I */
    public SectorProgressView f66451I;

    /* renamed from: J */
    public View f66452J;

    /* renamed from: M */
    public int f66455M;

    /* renamed from: N */
    public int f66456N;

    /* renamed from: O */
    public int f66457O;

    /* renamed from: P */
    public int f66458P;

    /* renamed from: Q */
    public int f66460Q;

    /* renamed from: R */
    public int f66461R;

    /* renamed from: S */
    public int f66462S;

    /* renamed from: T */
    public int f66463T;

    /* renamed from: Y */
    public int f66471Y;

    /* renamed from: Z */
    public boolean f66473Z;

    /* renamed from: a0 */
    public boolean f66476a0;

    /* renamed from: b */
    public TextureRenderView f66478b;

    /* renamed from: c */
    public FrameLayout f66480c;

    /* renamed from: c0 */
    public PopupWindow f66481c0;

    /* renamed from: d */
    public View f66482d;

    /* renamed from: e */
    public InterfaceC23414a.b f66483e;

    /* renamed from: f */
    public IjkMediaPlayer f66484f;

    /* renamed from: g */
    public C6857d f66485g;

    /* renamed from: h */
    public Display f66486h;

    /* renamed from: i */
    public int f66487i;

    /* renamed from: j */
    public int f66488j;

    /* renamed from: k */
    public View f66489k;

    /* renamed from: l */
    public ImageButton f66490l;

    /* renamed from: m */
    public TextView f66491m;

    /* renamed from: n */
    public TextView f66492n;

    /* renamed from: o */
    public SeekBar f66493o;

    /* renamed from: p */
    public String f66494p;

    /* renamed from: q */
    public String f66495q;

    /* renamed from: s */
    public boolean f66497s;

    /* renamed from: u */
    public int f66499u;

    /* renamed from: v */
    public View f66500v;

    /* renamed from: w */
    public ProgressBar f66501w;

    /* renamed from: x */
    public TextView f66502x;

    /* renamed from: y */
    public TextView f66503y;

    /* renamed from: z */
    public View f66504z;

    /* renamed from: a */
    public String f66475a = "";

    /* renamed from: r */
    public int f66496r = 0;

    /* renamed from: t */
    public boolean f66498t = false;

    /* renamed from: G */
    public int f66449G = 0;

    /* renamed from: K */
    public int f66453K = 0;

    /* renamed from: L */
    public int f66454L = 0;

    /* renamed from: U */
    public long f66464U = 0;

    /* renamed from: V */
    public long f66465V = 0;

    /* renamed from: W */
    public long f66467W = 0;

    /* renamed from: X */
    public long f66469X = 0;

    /* renamed from: b0 */
    public HandlerC18484w f66479b0 = new HandlerC18484w(this, null);

    /* renamed from: C0 */
    public IMediaPlayer.OnVideoSizeChangedListener f66445C0 = new C18467f();

    /* renamed from: P0 */
    public IMediaPlayer.OnPreparedListener f66459P0 = new C18468g();

    /* renamed from: V0 */
    public IMediaPlayer.OnCompletionListener f66466V0 = new C18470i();

    /* renamed from: W0 */
    public IMediaPlayer.OnInfoListener f66468W0 = new C18471j();

    /* renamed from: X0 */
    public IMediaPlayer.OnErrorListener f66470X0 = new C18472k();

    /* renamed from: Y0 */
    public IMediaPlayer.OnBufferingUpdateListener f66472Y0 = new C18473l();

    /* renamed from: Z0 */
    public IMediaPlayer.OnSeekCompleteListener f66474Z0 = new C18474m();

    /* renamed from: a1 */
    public InterfaceC23414a.a f66477a1 = new C18475n();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.VideoViewActivity$a */
    public class C18462a implements C17363e.i {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.VideoViewActivity$a$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ AttVideo val$attVideo;

            public a(final AttVideo val$attVideo) {
                this.val$attVideo = val$attVideo;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C26119y.m106919e0(VideoViewActivity.this)) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } else {
                    VideoViewActivity.this.f66448F.m67466o(this.val$attVideo);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        }

        @Override // com.chaoxing.mobile.note.manager.C17363e.i
        /* renamed from: b */
        public boolean mo67485b(AttVideo attVideo) {
            return false;
        }

        public C18462a() {
        }

        @Override // com.chaoxing.mobile.note.manager.C17363e.i
        /* renamed from: a */
        public boolean mo67484a(String filepath, AttVideo attVideo) {
            VideoViewActivity.this.f66475a = filepath;
            VideoViewActivity.this.m72499x6();
            return true;
        }

        @Override // com.chaoxing.mobile.note.manager.C17363e.i
        /* renamed from: c */
        public boolean mo67486c(final AttVideo attVideo) {
            if (C26119y.m106919e0(VideoViewActivity.this)) {
                return false;
            }
            VideoViewActivity.m72465u5(VideoViewActivity.this);
            if (VideoViewActivity.this.f66449G > 20) {
                C6518a.m23605j(VideoViewActivity.this, C8207R.string.video_load_fail).m23623s();
                return false;
            }
            VideoViewActivity.this.f66479b0.postDelayed(new a(attVideo), C23470c.f86893b);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.VideoViewActivity$b */
    public class C18463b implements C10365p.a {
        public C18463b() {
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(final CloudDiskFile1 chooseFolder, final CloudDiskFile1 rootFolder) {
            if (TextUtils.isEmpty(VideoViewActivity.this.f66475a)) {
                return;
            }
            new C38876c(VideoViewActivity.this).m158744r("android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.note.ui.n2
                @Override // r40.InterfaceC39432g
                public final void accept(Object obj) {
                    VideoViewActivity.C18463b.m72502b(this.f67006a, chooseFolder, rootFolder, (C38875b) obj);
                }
            });
        }

        /* renamed from: b */
        public static /* synthetic */ void m72502b(C18463b c18463b, CloudDiskFile1 cloudDiskFile1, CloudDiskFile1 cloudDiskFile12, C38875b c38875b) {
            c18463b.getClass();
            if (c38875b.f141759b) {
                VideoViewActivity.this.m72473C6(cloudDiskFile1, cloudDiskFile12);
            } else if (c38875b.f141760c) {
                C6518a.m23605j(VideoViewActivity.this, C8207R.string.public_permission_external_storage_failed).m23623s();
            } else {
                C6518a.m23605j(VideoViewActivity.this, C8207R.string.public_permission_external_storage_failed).m23623s();
            }
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.VideoViewActivity$c */
    public class C18464c implements C10400s.h0 {
        public C18464c() {
        }

        @Override // com.chaoxing.mobile.clouddisk.C10400s.h0
        /* renamed from: a */
        public void mo34947a(int code, String message) {
            C6518a.m23606k(VideoViewActivity.this, message).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.VideoViewActivity$d */
    public class C18465d implements InterfaceC40499d<Uri> {
        public C18465d() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Uri uri) {
            if (uri != null) {
                C6518a.m23606k(VideoViewActivity.this, "视频已保存到相册").m23623s();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.VideoViewActivity$e */
    public class C18466e implements InterfaceC40498c<Uri> {

        /* renamed from: a */
        public final /* synthetic */ File f66509a;

        /* renamed from: b */
        public final /* synthetic */ Context f66510b;

        public C18466e(final File val$videoFile, final Context val$appContext) {
            this.f66509a = val$videoFile;
            this.f66510b = val$appContext;
        }

        /* renamed from: a */
        public Uri m72504a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Long.valueOf(System.currentTimeMillis()));
            String name = this.f66509a.getName();
            if (!this.f66509a.getName().contains(".mp4")) {
                name = str + ".mp4";
            }
            Uri uriM135924s = C33617e.m135924s(this.f66510b, this.f66509a, name);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return uriM135924s;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Uri doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Uri uriM72504a = m72504a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return uriM72504a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.VideoViewActivity$f */
    public class C18467f implements IMediaPlayer.OnVideoSizeChangedListener {
        public C18467f() {
        }

        @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(IMediaPlayer mp2, int width, int height, int sarNum, int sarDen) {
            VideoViewActivity.this.f66456N = mp2.getVideoWidth();
            VideoViewActivity.this.f66457O = mp2.getVideoHeight();
            VideoViewActivity.this.f66462S = mp2.getVideoSarNum();
            VideoViewActivity.this.f66463T = mp2.getVideoSarDen();
            if (VideoViewActivity.this.f66456N == 0 || VideoViewActivity.this.f66457O == 0) {
                return;
            }
            if (VideoViewActivity.this.f66478b != null) {
                VideoViewActivity.this.f66478b.mo93949a(VideoViewActivity.this.f66456N, VideoViewActivity.this.f66457O);
                VideoViewActivity.this.f66478b.mo93953e(VideoViewActivity.this.f66462S, VideoViewActivity.this.f66463T);
            }
            VideoViewActivity.this.f66478b.requestLayout();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.VideoViewActivity$g */
    public class C18468g implements IMediaPlayer.OnPreparedListener {
        public C18468g() {
        }

        @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnPreparedListener
        public void onPrepared(IMediaPlayer mp2) throws IllegalStateException {
            VideoViewActivity.this.f66465V = System.currentTimeMillis();
            VideoViewActivity.this.f66453K = 2;
            VideoViewActivity.this.m72476F6(0);
            VideoViewActivity.this.m72484R6();
            VideoViewActivity.this.m72494s6();
            VideoViewActivity.this.f66490l.setImageResource(C25727R.drawable.video_view_play);
            VideoViewActivity.this.m72429N6(false);
            VideoViewActivity.this.f66456N = mp2.getVideoWidth();
            VideoViewActivity.this.f66457O = mp2.getVideoHeight();
            int i11 = VideoViewActivity.this.f66471Y;
            if (i11 != 0) {
                VideoViewActivity.this.m72475E6(i11);
            }
            if (VideoViewActivity.this.f66456N == 0 || VideoViewActivity.this.f66457O == 0) {
                if (VideoViewActivity.this.f66454L == 3) {
                    VideoViewActivity.this.m72482P6();
                    return;
                }
                return;
            }
            if (VideoViewActivity.this.f66478b != null) {
                VideoViewActivity.this.f66478b.mo93949a(VideoViewActivity.this.f66456N, VideoViewActivity.this.f66457O);
                VideoViewActivity.this.f66478b.mo93953e(VideoViewActivity.this.f66462S, VideoViewActivity.this.f66463T);
                if (!VideoViewActivity.this.f66478b.mo93951c() || (VideoViewActivity.this.f66458P == VideoViewActivity.this.f66456N && VideoViewActivity.this.f66460Q == VideoViewActivity.this.f66457O)) {
                    if (VideoViewActivity.this.f66454L == 3) {
                        VideoViewActivity.this.m72482P6();
                    } else {
                        if (VideoViewActivity.this.m72492q6() || i11 != 0) {
                            return;
                        }
                        VideoViewActivity.this.m72488j6();
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.VideoViewActivity$h */
    public class RunnableC18469h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC18469h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            VideoViewActivity.this.f66479b0.sendEmptyMessage(1);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.VideoViewActivity$i */
    public class C18470i implements IMediaPlayer.OnCompletionListener {
        public C18470i() {
        }

        @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnCompletionListener
        public void onCompletion(IMediaPlayer mp2) {
            VideoViewActivity.this.f66453K = 5;
            VideoViewActivity.this.f66454L = 5;
            VideoViewActivity.this.f66497s = false;
            VideoViewActivity.this.m72472B6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.VideoViewActivity$j */
    public class C18471j implements IMediaPlayer.OnInfoListener {
        public C18471j() {
        }

        @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnInfoListener
        public boolean onInfo(IMediaPlayer mp2, int arg1, int arg2) {
            if (arg1 != 10001) {
                return true;
            }
            VideoViewActivity.this.f66461R = arg2;
            if (VideoViewActivity.this.f66478b == null) {
                return true;
            }
            VideoViewActivity.this.f66478b.setVideoRotation(arg2);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.VideoViewActivity$k */
    public class C18472k implements IMediaPlayer.OnErrorListener {
        public C18472k() {
        }

        @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnErrorListener
        public boolean onError(IMediaPlayer mp2, int framework_err, int impl_err) {
            VideoViewActivity.this.f66453K = -1;
            VideoViewActivity.this.f66454L = -1;
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.VideoViewActivity$l */
    public class C18473l implements IMediaPlayer.OnBufferingUpdateListener {
        public C18473l() {
        }

        @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(IMediaPlayer mp2, int percent) {
            VideoViewActivity.this.f66455M = percent;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.VideoViewActivity$m */
    public class C18474m implements IMediaPlayer.OnSeekCompleteListener {
        public C18474m() {
        }

        @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(IMediaPlayer mp2) {
            VideoViewActivity.this.f66469X = System.currentTimeMillis();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.VideoViewActivity$n */
    public class C18475n implements InterfaceC23414a.a {
        public C18475n() {
        }

        @Override // com.chaoxing.mobile.widget.media.InterfaceC23414a.a
        /* renamed from: a */
        public void mo68183a(@NonNull InterfaceC23414a.b holder, int format, int w11, int h11) throws IllegalStateException {
            boolean z11;
            if (holder.getRenderView() == VideoViewActivity.this.f66478b) {
                VideoViewActivity.this.f66458P = w11;
                VideoViewActivity.this.f66460Q = h11;
                boolean z12 = false;
                if (VideoViewActivity.this.f66454L == 3) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (!VideoViewActivity.this.f66478b.mo93951c() || (VideoViewActivity.this.f66456N == w11 && VideoViewActivity.this.f66457O == h11)) {
                    z12 = true;
                }
                if (VideoViewActivity.this.f66484f != null && z11 && z12) {
                    if (VideoViewActivity.this.f66471Y != 0) {
                        VideoViewActivity videoViewActivity = VideoViewActivity.this;
                        videoViewActivity.m72475E6(videoViewActivity.f66471Y);
                    }
                    VideoViewActivity.this.m72482P6();
                }
            }
        }

        @Override // com.chaoxing.mobile.widget.media.InterfaceC23414a.a
        /* renamed from: b */
        public void mo68184b(@NonNull InterfaceC23414a.b holder, int width, int height) {
            if (holder.getRenderView() == VideoViewActivity.this.f66478b) {
                VideoViewActivity.this.f66483e = holder;
                if (VideoViewActivity.this.f66484f != null) {
                    VideoViewActivity videoViewActivity = VideoViewActivity.this;
                    videoViewActivity.m72450d6(videoViewActivity.f66484f, holder);
                } else {
                    VideoViewActivity.this.m72495t6();
                }
            }
        }

        @Override // com.chaoxing.mobile.widget.media.InterfaceC23414a.a
        /* renamed from: c */
        public void mo68185c(@NonNull InterfaceC23414a.b holder) {
            if (holder.getRenderView() == VideoViewActivity.this.f66478b) {
                VideoViewActivity.this.f66483e = null;
                VideoViewActivity.this.m72501z6();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.VideoViewActivity$o */
    public class C18476o extends AbstractC41861n<Bitmap> {
        public C18476o() {
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(Bitmap bitmap, InterfaceC0070f<? super Bitmap> transition) {
            if (C26119y.m106919e0(VideoViewActivity.this) || bitmap == null || bitmap.isRecycled()) {
                return;
            }
            if (VideoViewActivity.this.f66484f == null || !VideoViewActivity.this.f66484f.isPlaying()) {
                VideoViewActivity.this.f66446D.setImageBitmap(bitmap);
                VideoViewActivity.this.f66446D.setVisibility(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.VideoViewActivity$p */
    public class C18477p extends Thread {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.VideoViewActivity$p$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                VideoViewActivity.this.f66446D.setVisibility(8);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C18477p() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws InterruptedException {
            try {
                VideoViewActivity.this.f66497s = true;
                while (VideoViewActivity.this.f66497s) {
                    int currentPosition = (int) VideoViewActivity.this.f66484f.getCurrentPosition();
                    if (currentPosition > 0) {
                        VideoViewActivity.this.f66479b0.post(new a());
                    }
                    VideoViewActivity.this.f66493o.setProgress(currentPosition);
                    Thread.sleep(500L);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.VideoViewActivity$q */
    public class ViewOnLongClickListenerC18478q implements View.OnLongClickListener {
        public ViewOnLongClickListenerC18478q() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View pView) {
            NBSActionInstrumentation.onLongClickEventEnter(pView);
            if (VideoViewActivity.this.f66476a0) {
                VideoViewActivity.this.m72479K6();
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.VideoViewActivity$r */
    public class ViewOnClickListenerC18479r implements View.OnClickListener {
        public ViewOnClickListenerC18479r() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            VideoViewActivity.this.m72486g6();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.VideoViewActivity$s */
    public class ViewOnClickListenerC18480s implements View.OnClickListener {
        public ViewOnClickListenerC18480s() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            VideoViewActivity.this.m72486g6();
            VideoViewActivity.this.m72485S6();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.VideoViewActivity$t */
    public class ViewOnClickListenerC18481t implements View.OnClickListener {
        public ViewOnClickListenerC18481t() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            VideoViewActivity.this.m72486g6();
            VideoViewActivity.this.m72452e6();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.VideoViewActivity$u */
    public class ViewOnClickListenerC18482u implements View.OnClickListener {
        public ViewOnClickListenerC18482u() {
        }

        /* renamed from: a */
        public static /* synthetic */ void m72506a(ViewOnClickListenerC18482u viewOnClickListenerC18482u, C38875b c38875b) throws IllegalStateException {
            viewOnClickListenerC18482u.getClass();
            if (c38875b.f141759b) {
                VideoViewActivity.this.m72474D6();
            } else if (c38875b.f141760c) {
                C6518a.m23605j(VideoViewActivity.this, C8207R.string.public_permission_external_storage_failed).m23623s();
            } else {
                C6518a.m23605j(VideoViewActivity.this, C8207R.string.public_permission_external_storage_failed).m23623s();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            VideoViewActivity.this.m72486g6();
            new C38876c(VideoViewActivity.this).m158744r("android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.note.ui.o2
                @Override // r40.InterfaceC39432g
                public final void accept(Object obj) throws IllegalStateException {
                    VideoViewActivity.ViewOnClickListenerC18482u.m72506a(this.f67019a, (C38875b) obj);
                }
            });
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.VideoViewActivity$v */
    public class ViewOnClickListenerC18483v implements View.OnClickListener {
        public ViewOnClickListenerC18483v() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            VideoViewActivity.this.m72486g6();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.VideoViewActivity$w */
    public class HandlerC18484w extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private HandlerC18484w() {
        }

        public /* synthetic */ HandlerC18484w(VideoViewActivity videoViewActivity, C18462a c18462a) {
            this();
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            if (i11 != 1) {
                if (i11 == 2 && VideoViewActivity.this.f66484f != null) {
                    VideoViewActivity.this.f66452J.setVisibility(0);
                    VideoViewActivity.this.m72494s6();
                }
            } else if (VideoViewActivity.this.f66484f != null) {
                VideoViewActivity.this.f66452J.setVisibility(8);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.VideoViewActivity$x */
    public class C18485x implements DataLoader.OnLoadingListener {

        /* renamed from: a */
        public AttVideo f66527a;

        public C18485x(AttVideo attVideo) {
            this.f66527a = attVideo;
        }

        @Override // com.fanzhou.loader.DataLoader.OnLoadingListener
        public void onLoadingInBackground(DataLoader loader, Result result) {
            if (loader.getId() == 152) {
                VideoViewActivity.this.m72497v6(result, this.f66527a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.VideoViewActivity$y */
    public class C18486y implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public AttVideo f66529a;

        public C18486y(AttVideo attVideo) {
            this.f66529a = attVideo;
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            VideoViewActivity.this.getLoaderManager().destroyLoader(loader.getId());
            if (loader.getId() != 152) {
                return;
            }
            VideoViewActivity.this.m72489k6(data);
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(VideoViewActivity.this, args);
            dataLoader.setOnLoadingListener(VideoViewActivity.this.new C18485x(this.f66529a));
            return dataLoader;
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.VideoViewActivity$z */
    public class C18487z implements InterfaceC6842a {

        /* renamed from: a */
        public File f66531a;

        @Override // com.chaoxing.download.InterfaceC6842a
        /* renamed from: i */
        public boolean mo23744i(String id2, Context context, long existLength, long totalLength) {
            return false;
        }

        public C18487z(File file) {
            this.f66531a = file;
        }

        @Override // com.chaoxing.download.InterfaceC6842a
        /* renamed from: b */
        public void mo23738b(String id2) {
            if (id2.equals(VideoViewActivity.f66436j1) && this.f66531a.exists()) {
                this.f66531a.delete();
            }
        }

        @Override // com.chaoxing.download.InterfaceC6842a
        /* renamed from: d */
        public void mo23739d(String id2) throws IllegalStateException {
            if (VideoViewActivity.this.isFinishing()) {
                return;
            }
            VideoViewActivity.this.f66450H.setVisibility(8);
            VideoViewActivity.this.f66451I.setVisibility(8);
            VideoViewActivity.this.f66490l.setEnabled(true);
            VideoViewActivity.this.f66490l.setClickable(true);
            VideoViewActivity.this.f66490l.setActivated(true);
            VideoViewActivity.this.f66493o.setActivated(true);
            VideoViewActivity.this.f66493o.setEnabled(true);
            VideoViewActivity.this.f66493o.setClickable(true);
            if (id2.equals(VideoViewActivity.f66436j1)) {
                VideoViewActivity.this.f66475a = this.f66531a.getPath();
                VideoViewActivity.this.m72474D6();
            }
        }

        @Override // com.chaoxing.download.InterfaceC6842a
        /* renamed from: e */
        public void mo23740e(String id2) {
            if (id2.equals(VideoViewActivity.f66436j1)) {
                VideoViewActivity.this.f66450H.setVisibility(0);
                VideoViewActivity.this.f66451I.setVisibility(0);
                VideoViewActivity.this.f66490l.setEnabled(false);
                VideoViewActivity.this.f66490l.setClickable(false);
                VideoViewActivity.this.f66490l.setActivated(false);
                VideoViewActivity.this.f66493o.setActivated(false);
                VideoViewActivity.this.f66493o.setEnabled(false);
                VideoViewActivity.this.f66493o.setClickable(false);
            }
        }

        @Override // com.chaoxing.download.InterfaceC6842a
        /* renamed from: g */
        public void mo23742g(String id2, long existLength, long totalLength, long speed) {
            VideoViewActivity.this.f66450H.setVisibility(0);
            VideoViewActivity.this.f66451I.setVisibility(0);
            VideoViewActivity.this.f66451I.m93809b(existLength, totalLength);
        }

        @Override // com.chaoxing.download.InterfaceC6842a
        /* renamed from: j */
        public void mo23745j(String id2, Throwable error) {
            VideoViewActivity.this.f66450H.setVisibility(8);
            VideoViewActivity.this.f66451I.setVisibility(8);
            VideoViewActivity.this.f66490l.setEnabled(true);
            VideoViewActivity.this.f66490l.setActivated(true);
            VideoViewActivity.this.f66490l.setClickable(true);
            VideoViewActivity.this.f66493o.setActivated(true);
            VideoViewActivity.this.f66493o.setEnabled(true);
            VideoViewActivity.this.f66493o.setClickable(true);
            if (id2.equals(VideoViewActivity.f66436j1)) {
                if (this.f66531a.exists()) {
                    this.f66531a.delete();
                }
                C6518a.m23606k(VideoViewActivity.this, "下载视频失败").m23623s();
            }
        }

        @Override // com.chaoxing.download.InterfaceC6842a
        /* renamed from: f */
        public void mo23741f(String id2) {
        }

        @Override // com.chaoxing.download.InterfaceC6842a
        /* renamed from: h */
        public void mo23743h() {
        }
    }

    /* renamed from: B6 */
    public void m72472B6() {
        this.f66496r = 0;
        this.f66493o.setProgress(0);
        this.f66493o.setEnabled(false);
        this.f66490l.setImageResource(C25727R.drawable.video_view_pause);
        this.f66490l.setEnabled(true);
        this.f66491m.setText("00:00");
        m72429N6(false);
        this.f66479b0.sendEmptyMessage(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N6 */
    public void m72429N6(boolean show) {
        if (show) {
            this.f66489k.setVisibility(0);
        } else {
            this.f66489k.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d6 */
    public void m72450d6(IMediaPlayer mp2, InterfaceC23414a.b holder) {
        if (mp2 == null) {
            return;
        }
        if (holder == null) {
            mp2.setDisplay(null);
        } else {
            holder.mo93956b(mp2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e6 */
    public void m72452e6() {
        C10365p.m39541a(this, new C18463b());
    }

    /* renamed from: p6 */
    private boolean m72461p6() {
        int i11;
        return (this.f66484f == null || (i11 = this.f66453K) == -1 || i11 == 0 || i11 == 1) ? false : true;
    }

    /* renamed from: u5 */
    public static /* synthetic */ int m72465u5(VideoViewActivity videoViewActivity) {
        int i11 = videoViewActivity.f66449G;
        videoViewActivity.f66449G = i11 + 1;
        return i11;
    }

    /* renamed from: A6 */
    public void m72471A6() throws IllegalStateException {
        IjkMediaPlayer ijkMediaPlayer = this.f66484f;
        if (ijkMediaPlayer != null && ijkMediaPlayer.isPlaying()) {
            this.f66484f.seekTo(0L);
        } else {
            this.f66497s = false;
            m72499x6();
        }
    }

    /* renamed from: C6 */
    public final void m72473C6(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
        File file = new File(this.f66475a);
        if (file.exists()) {
            C10400s.m39658n(this).m39687z(this, Uri.fromFile(file), chooseFolder, rootFolder, new C18464c());
        }
    }

    /* renamed from: D6 */
    public final void m72474D6() throws IllegalStateException {
        File file = new File(this.f66475a);
        if (file.exists()) {
            C40496a.m164887c().mo31222a(new C18466e(file, getApplicationContext())).mo31204a(this, new C18465d());
        } else {
            m72498w6();
            m72487i6();
        }
    }

    /* renamed from: F6 */
    public void m72476F6(int secProgress) {
        this.f66493o.setMax((int) this.f66484f.getDuration());
        this.f66490l.setEnabled(true);
        this.f66493o.setEnabled(true);
        IjkMediaPlayer ijkMediaPlayer = this.f66484f;
        int currentPosition = ijkMediaPlayer == null ? 0 : (int) ijkMediaPlayer.getCurrentPosition();
        IjkMediaPlayer ijkMediaPlayer2 = this.f66484f;
        m72477G6(secProgress, m72460o6(currentPosition), m72460o6(ijkMediaPlayer2 != null ? (int) ijkMediaPlayer2.getDuration() : 0));
    }

    /* renamed from: G6 */
    public void m72477G6(int secProgress, String currentTime, String totalTime) {
        this.f66491m.setText(currentTime);
        this.f66492n.setText(totalTime);
        this.f66493o.setEnabled(true);
        this.f66493o.setProgress(secProgress);
    }

    /* renamed from: H6 */
    public void m72478H6() {
        int i11;
        int i12;
        IjkMediaPlayer ijkMediaPlayer;
        if (this.f66478b != null && (ijkMediaPlayer = this.f66484f) != null) {
            ijkMediaPlayer.setDisplay(null);
            this.f66478b.mo93950b(this.f66477a1);
            this.f66480c.removeView(this.f66478b);
        }
        TextureRenderView textureRenderView = this.f66478b;
        if (textureRenderView == null) {
            return;
        }
        textureRenderView.setAspectRatio(0);
        int i13 = this.f66456N;
        if (i13 > 0 && (i12 = this.f66457O) > 0) {
            this.f66478b.mo93949a(i13, i12);
        }
        int i14 = this.f66462S;
        if (i14 > 0 && (i11 = this.f66463T) > 0) {
            this.f66478b.mo93953e(i14, i11);
        }
        this.f66478b.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        this.f66480c.requestLayout();
        this.f66478b.mo93952d(this.f66477a1);
        this.f66478b.setVideoRotation(this.f66461R);
        this.f66482d.setOnLongClickListener(new ViewOnLongClickListenerC18478q());
    }

    /* renamed from: K6 */
    public void m72479K6() {
        if (this.f66481c0 == null) {
            m72490m6();
        }
        this.f66481c0.showAtLocation(this.f66478b, 17, 0, 0);
    }

    /* renamed from: L6 */
    public final void m72480L6() {
        AttVideo att_video;
        Attachment attachment = this.f66447E;
        if (attachment == null || (att_video = attachment.getAtt_video()) == null) {
            return;
        }
        String strM4697f = C3030c.m4697f(att_video.getCoverUrl());
        if (TextUtils.isEmpty(strM4697f)) {
            return;
        }
        File file = new File(strM4697f);
        if (TextUtils.isEmpty(strM4697f) || !file.isFile()) {
            return;
        }
        ComponentCallbacks2C5403c.m17357H(this).mo17582U(C5576h.m18358Y0(AbstractC5467h.f16004d).mo18336x0(C8207R.drawable.dynamic_place_holder).mo18337y(C8207R.drawable.ic_default_chat_image).mo18308f()).mo17592t().mo17506c(file).m17544j1(new C18476o());
    }

    /* renamed from: M6 */
    public final void m72481M6() {
        if (this.f66452J.getVisibility() == 0) {
            this.f66479b0.removeCallbacksAndMessages(null);
            this.f66479b0.sendEmptyMessage(1);
        } else {
            this.f66479b0.removeCallbacksAndMessages(null);
            this.f66479b0.sendEmptyMessage(2);
        }
    }

    /* renamed from: Q6 */
    public void m72483Q6() throws IllegalStateException {
        IjkMediaPlayer ijkMediaPlayer = this.f66484f;
        if (ijkMediaPlayer == null || !ijkMediaPlayer.isPlaying()) {
            return;
        }
        this.f66484f.stop();
        this.f66484f.release();
        this.f66484f = null;
        this.f66497s = false;
    }

    /* renamed from: R6 */
    public void m72484R6() {
        new C18477p().start();
    }

    /* renamed from: S6 */
    public final void m72485S6() {
        if (TextUtils.isEmpty(this.f66475a)) {
            C6518a.m23606k(this, "视频不存在!").m23623s();
            return;
        }
        ArrayList arrayList = new ArrayList();
        Attachment attachment = this.f66447E;
        if (attachment != null) {
            arrayList.add(attachment);
        }
        ArrayList arrayList2 = new ArrayList();
        ForwardVideoInfo forwardVideoInfo = new ForwardVideoInfo();
        forwardVideoInfo.setLocalPath(this.f66475a);
        forwardVideoInfo.setImgUrl(this.f66475a);
        forwardVideoInfo.setThumbnailUrl("");
        arrayList2.add(forwardVideoInfo);
        SourceData sourceData = new SourceData();
        sourceData.setVideoInfoList(arrayList2);
        C13449m.m51821K(this, 3, sourceData, arrayList, 0);
    }

    /* renamed from: g6 */
    public void m72486g6() {
        PopupWindow popupWindow = this.f66481c0;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.f66481c0.dismiss();
    }

    /* renamed from: i6 */
    public final void m72487i6() {
        if (TextUtils.isEmpty(this.f66475a)) {
            return;
        }
        String strM4703l = C3030c.m4703l(this.f66475a);
        File file = new File(strM4703l);
        C6857d c6857d = new C6857d(getApplicationContext());
        this.f66485g = c6857d;
        c6857d.m25103f(f66436j1, this.f66475a, strM4703l, new C18487z(file));
    }

    /* renamed from: n6 */
    public final void m72491n6(AttVideo attVideo) {
        this.f66448F.m67462B(new C18462a());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f66485g != null && C6857d.m25096p(f66436j1)) {
            C6857d.m25087g(f66436j1);
        }
        super.onBackPressed();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        IjkMediaPlayer ijkMediaPlayer = this.f66484f;
        if (ijkMediaPlayer != null) {
            if (progress > ijkMediaPlayer.getDuration()) {
                progress = (int) this.f66484f.getDuration();
                this.f66493o.setProgress(progress);
            }
            m72476F6(progress);
        }
    }

    /* renamed from: s6 */
    public final void m72494s6() {
        this.f66479b0.postDelayed(new RunnableC18469h(), 3000L);
    }

    /* renamed from: t6 */
    public void m72495t6() {
        if (TextUtils.isEmpty(this.f66475a) || this.f66483e == null) {
            return;
        }
        m72500y6(false);
        ((AudioManager) getApplicationContext().getSystemService("audio")).requestAudioFocus(null, 3, 1);
        try {
            IjkMediaPlayer ijkMediaPlayer = new IjkMediaPlayer();
            this.f66484f = ijkMediaPlayer;
            ijkMediaPlayer.setOnPreparedListener(this.f66459P0);
            this.f66484f.setOnVideoSizeChangedListener(this.f66445C0);
            this.f66484f.setOnCompletionListener(this.f66466V0);
            this.f66484f.setOnErrorListener(this.f66470X0);
            this.f66484f.setOnInfoListener(this.f66468W0);
            this.f66484f.setOnBufferingUpdateListener(this.f66472Y0);
            this.f66484f.setOnSeekCompleteListener(this.f66474Z0);
            this.f66455M = 0;
            String str = this.f66475a;
            HashMap map = new HashMap();
            map.put("User-Agent", C26107m.f100226a);
            map.put(HttpHeaders.ACCEPT_LANGUAGE, C32522f.m132397d());
            this.f66484f.setDataSource(str, map);
            m72450d6(this.f66484f, this.f66483e);
            this.f66484f.setAudioStreamType(3);
            this.f66484f.setScreenOnWhilePlaying(true);
            this.f66464U = System.currentTimeMillis();
            this.f66484f.prepareAsync();
            this.f66453K = 1;
        } catch (IOException unused) {
            this.f66453K = -1;
            this.f66454L = -1;
            this.f66470X0.onError(this.f66484f, 1, 0);
        } catch (IllegalArgumentException unused2) {
            this.f66453K = -1;
            this.f66454L = -1;
            this.f66470X0.onError(this.f66484f, 1, 0);
        }
    }

    /* renamed from: u6 */
    public final void m72496u6(Result result, String crcResult) throws JSONException {
        JSONObject jSONObject = new JSONObject(crcResult);
        if (!jSONObject.optBoolean("result")) {
            result.setMessage(jSONObject.optString("msg"));
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        String strOptString = jSONObjectOptJSONObject.optString("hd");
        if (!C26117w.m106865q(strOptString)) {
            result.setStatus(1);
            result.setData(strOptString);
            return;
        }
        String strOptString2 = jSONObjectOptJSONObject.optString("sd");
        if (C26117w.m106865q(strOptString2)) {
            result.setStatus(0);
        } else {
            result.setStatus(1);
            result.setData(strOptString2);
        }
    }

    /* renamed from: v6 */
    public final void m72497v6(Result result, AttVideo attVideo) {
        if (attVideo == null) {
            return;
        }
        try {
            String resid = attVideo.getResid();
            if (C26117w.m106865q(resid)) {
                result.setStatus(0);
                result.setMessage("暂时无法播放，请稍后再试….");
                return;
            }
            JSONObject jSONObject = new JSONObject(C33627c.m135959g(C21883s.m86945Y2()));
            if (jSONObject.optBoolean("result")) {
                m72496u6(result, C33627c.m135959g(C21883s.m86903V2(AccountManager.m97946E().m97969F().getPuid(), resid, attVideo.getObjectId2(), jSONObject.optString("_token"))));
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: w6 */
    public void m72498w6() throws IllegalStateException {
        IjkMediaPlayer ijkMediaPlayer = this.f66484f;
        if (ijkMediaPlayer != null && ijkMediaPlayer.isPlaying()) {
            this.f66484f.pause();
        }
        this.f66490l.setImageResource(C25727R.drawable.video_view_pause);
    }

    /* renamed from: y6 */
    public void m72500y6(boolean cleartargetstate) {
        IjkMediaPlayer ijkMediaPlayer = this.f66484f;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.reset();
            this.f66484f.release();
            this.f66484f = null;
            this.f66453K = 0;
            if (cleartargetstate) {
                this.f66454L = 0;
            }
            ((AudioManager) getApplicationContext().getSystemService("audio")).abandonAudioFocus(null);
        }
    }

    /* renamed from: z6 */
    public void m72501z6() {
        IjkMediaPlayer ijkMediaPlayer = this.f66484f;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.setDisplay(null);
        }
    }

    /* renamed from: o6 */
    private String m72460o6(int intLen) {
        return String.format("%02d:%02d", Integer.valueOf(intLen / 60000), Integer.valueOf((intLen % 60000) / 1000));
    }

    /* renamed from: E6 */
    public void m72475E6(int msec) throws IllegalStateException {
        if (m72461p6()) {
            this.f66467W = System.currentTimeMillis();
            this.f66484f.seekTo(msec);
            this.f66471Y = 0;
            return;
        }
        this.f66471Y = msec;
    }

    /* renamed from: P6 */
    public void m72482P6() throws IllegalStateException {
        if (m72461p6()) {
            this.f66484f.start();
            this.f66453K = 3;
        }
        this.f66454L = 3;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: j6 */
    public int m72488j6() {
        if (m72461p6()) {
            return (int) this.f66484f.getCurrentPosition();
        }
        return 0;
    }

    /* renamed from: k6 */
    public final void m72489k6(Result data) {
        if (data.getStatus() == 1) {
            ClassCastScreenManager.m101093h().m101115T(this, (String) data.getData(), "", "", "", "");
            finish();
        }
    }

    /* renamed from: m6 */
    public final void m72490m6() {
        View viewInflate = LayoutInflater.from(this).inflate(C8207R.layout.pw_play_video_options, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, true);
        this.f66481c0 = popupWindow;
        popupWindow.setBackgroundDrawable(new ColorDrawable(getResources().getColor(C8207R.color.transparent)));
        this.f66481c0.setOutsideTouchable(false);
        this.f66481c0.setAnimationStyle(C25727R.style.popup_window);
        C6778g.m24682d().m24684b(this.f66481c0);
        viewInflate.findViewById(C8207R.id.parent).setOnClickListener(new ViewOnClickListenerC18479r());
        TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tv_video_forward);
        if (this.f66473Z) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        textView.setOnClickListener(new ViewOnClickListenerC18480s());
        ((TextView) viewInflate.findViewById(C8207R.id.tv_video_save_cloud)).setOnClickListener(new ViewOnClickListenerC18481t());
        ((TextView) viewInflate.findViewById(C8207R.id.tv_video_savetogallery)).setOnClickListener(new ViewOnClickListenerC18482u());
        ((TextView) viewInflate.findViewById(C8207R.id.tvViewCancel)).setOnClickListener(new ViewOnClickListenerC18483v());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) throws IllegalStateException {
        NBSActionInstrumentation.onClickEventEnter(v11);
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.video_ib_play_pause) {
            IjkMediaPlayer ijkMediaPlayer = this.f66484f;
            if (ijkMediaPlayer != null && ijkMediaPlayer.isPlaying()) {
                this.f66490l.setImageResource(C25727R.drawable.video_view_pause);
                this.f66484f.pause();
                this.f66498t = true;
            } else {
                this.f66490l.setImageResource(C25727R.drawable.video_view_play);
                IjkMediaPlayer ijkMediaPlayer2 = this.f66484f;
                if (ijkMediaPlayer2 != null) {
                    this.f66497s = true;
                    ijkMediaPlayer2.start();
                    if (!this.f66498t) {
                        this.f66484f.seekTo(0L);
                        this.f66493o.setMax((int) this.f66484f.getDuration());
                        this.f66493o.setEnabled(true);
                        m72484R6();
                    }
                }
                this.f66498t = false;
                m72494s6();
            }
        } else if (id2 == C8207R.id.ivBack) {
            IjkMediaPlayer ijkMediaPlayer3 = this.f66484f;
            if (ijkMediaPlayer3 != null) {
                if (ijkMediaPlayer3.isPlaying()) {
                    this.f66484f.stop();
                }
                this.f66484f.release();
                this.f66484f = null;
                this.f66497s = false;
            }
            finish();
        } else if (id2 == C8207R.id.btn_close) {
            this.f66500v.setVisibility(8);
        } else if (id2 == C8207R.id.clickView) {
            m72481M6();
        }
        NBSActionInstrumentation.onClickEventExit();
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle icicle) {
        AttVideo att_video;
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(icicle);
        String stringExtra = getIntent().getStringExtra("attVideo_path");
        this.f66447E = (Attachment) getIntent().getParcelableExtra("videoAttachment");
        this.f66499u = getIntent().getIntExtra(C33688c.d.f128916i, 0);
        this.f66473Z = getIntent().getBooleanExtra("transfer", true);
        this.f66476a0 = getIntent().getBooleanExtra(f66439m1, true);
        this.f66499u = 1;
        this.f66448F = new C17363e(this);
        getWindow().addFlags(128);
        setContentView(C8207R.layout.view_attachment_video_play);
        this.f66478b = (TextureRenderView) findViewById(C8207R.id.f26742sv);
        this.f66480c = (FrameLayout) findViewById(C8207R.id.video_container);
        View viewFindViewById = findViewById(C8207R.id.clickView);
        this.f66482d = viewFindViewById;
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.note.ui.m2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws IllegalStateException {
                this.f66996a.onClick(view);
            }
        });
        this.f66452J = findViewById(C8207R.id.view_video_ctrl);
        this.f66446D = (ImageView) findViewById(C8207R.id.iv_cover);
        this.f66489k = findViewById(C8207R.id.pbLoading);
        this.f66490l = (ImageButton) findViewById(C8207R.id.video_ib_play_pause);
        this.f66491m = (TextView) findViewById(C8207R.id.video_tv_current_time);
        this.f66492n = (TextView) findViewById(C8207R.id.video_tv_total_time);
        this.f66493o = (SeekBar) findViewById(C8207R.id.video_sb_process_play);
        findViewById(C8207R.id.ivBack).setOnClickListener(this);
        this.f66493o.setOnSeekBarChangeListener(this);
        this.f66490l.setOnClickListener(this);
        this.f66490l.setEnabled(false);
        View viewFindViewById2 = findViewById(C8207R.id.upload_view);
        this.f66500v = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        this.f66501w = (ProgressBar) this.f66500v.findViewById(C8207R.id.progress_bar);
        TextView textView = (TextView) this.f66500v.findViewById(C8207R.id.btn_close);
        this.f66502x = textView;
        textView.setOnClickListener(this);
        this.f66503y = (TextView) this.f66500v.findViewById(C8207R.id.tv_progress);
        this.f66504z = this.f66500v.findViewById(C8207R.id.rl_upload);
        this.f66442A = this.f66500v.findViewById(C8207R.id.rl_upload_success);
        this.f66443B = this.f66500v.findViewById(C8207R.id.rl_upload_fail);
        TextView textView2 = (TextView) this.f66500v.findViewById(C8207R.id.tv_fail_reload);
        this.f66444C = textView2;
        textView2.setText("上传失败");
        View viewFindViewById3 = findViewById(C8207R.id.downloadView);
        this.f66450H = viewFindViewById3;
        viewFindViewById3.setVisibility(8);
        this.f66451I = (SectorProgressView) findViewById(C8207R.id.sector_progress);
        this.f66475a = stringExtra;
        if (TextUtils.isEmpty(stringExtra)) {
            Attachment attachment = this.f66447E;
            if (attachment != null && (att_video = attachment.getAtt_video()) != null) {
                if (!TextUtils.isEmpty(att_video.getFile_path())) {
                    this.f66475a = att_video.getFile_path();
                    m72499x6();
                } else {
                    m72491n6(att_video);
                    m72480L6();
                    this.f66448F.m67466o(att_video);
                }
            } else {
                C6518a.m23606k(this, "播放路径为空").m23617m(1).m23623s();
            }
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        m72499x6();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f66484f != null) {
            m72500y6(true);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() throws IllegalStateException {
        IjkMediaPlayer ijkMediaPlayer;
        super.onPause();
        IjkMediaPlayer ijkMediaPlayer2 = this.f66484f;
        if (ijkMediaPlayer2 != null && ijkMediaPlayer2.isPlaying() && (ijkMediaPlayer = this.f66484f) != null) {
            this.f66453K = 4;
            this.f66497s = false;
            ijkMediaPlayer.pause();
            this.f66490l.setImageResource(C25727R.drawable.video_view_play);
        }
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() throws IllegalStateException {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        if (this.f66453K == 4 && this.f66484f != null) {
            this.f66497s = true;
            m72484R6();
            m72482P6();
            this.f66490l.setImageResource(C25727R.drawable.video_view_pause);
        }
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

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) throws IllegalStateException {
        seekBar.getId();
        int progress = seekBar.getProgress();
        IjkMediaPlayer ijkMediaPlayer = this.f66484f;
        if (ijkMediaPlayer != null) {
            long j11 = progress;
            if (j11 < ijkMediaPlayer.getDuration()) {
                this.f66484f.seekTo(j11);
            } else {
                IjkMediaPlayer ijkMediaPlayer2 = this.f66484f;
                ijkMediaPlayer2.seekTo(ijkMediaPlayer2.getDuration());
            }
        }
    }

    /* renamed from: q6 */
    public boolean m72492q6() {
        if (m72461p6() && this.f66484f.isPlaying()) {
            return true;
        }
        return false;
    }

    /* renamed from: x6 */
    public void m72499x6() {
        ClassCastScreenManager classCastScreenManagerM101093h = ClassCastScreenManager.m101093h();
        if (classCastScreenManagerM101093h.m101129m() == 1) {
            if (!this.f66475a.startsWith("http") && !this.f66475a.startsWith("https")) {
                Attachment attachment = this.f66447E;
                if (attachment != null && attachment.getAtt_video() != null) {
                    AttVideo att_video = this.f66447E.getAtt_video();
                    if (!TextUtils.isEmpty(att_video.getObjectId2())) {
                        m72493r6(att_video);
                    }
                }
            } else {
                classCastScreenManagerM101093h.m101115T(this, this.f66475a, "", "", "", "");
                finish();
            }
        }
        m72478H6();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    /* renamed from: r6 */
    public final void m72493r6(AttVideo attVideo) {
    }
}
