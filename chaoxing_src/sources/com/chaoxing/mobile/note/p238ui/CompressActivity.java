package com.chaoxing.mobile.note.p238ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.media.composer.C6431e;
import com.chaoxing.android.media.composer.C6438l;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CircleProgressBar;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.note.C17354i;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.mobile.util.C22802x;
import com.chaoxing.mobile.widget.media.InterfaceC23414a;
import com.chaoxing.mobile.widget.media.TextureRenderView;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.connect.share.QzonePublish;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Executor;
import p510da.C32512d;
import p878q9.C39261d;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CompressActivity extends BaseActivity implements View.OnClickListener, SeekBar.OnSeekBarChangeListener {

    /* renamed from: P */
    public static final int f62772P = -1;

    /* renamed from: Q */
    public static final int f62773Q = 0;

    /* renamed from: R */
    public static final int f62774R = 1;

    /* renamed from: S */
    public static final int f62775S = 2;

    /* renamed from: T */
    public static final int f62776T = 3;

    /* renamed from: U */
    public static final int f62777U = 4;

    /* renamed from: V */
    public static final int f62778V = 5;

    /* renamed from: W */
    public static Executor f62779W = C10881c.m41487g();

    /* renamed from: C */
    public CircleProgressBar f62782C;

    /* renamed from: E */
    public ImageView f62784E;

    /* renamed from: F */
    public String f62785F;

    /* renamed from: a */
    public int f62795a;

    /* renamed from: b */
    public int f62796b;

    /* renamed from: c */
    public int f62797c;

    /* renamed from: d */
    public int f62798d;

    /* renamed from: e */
    public int f62799e;

    /* renamed from: f */
    public int f62800f;

    /* renamed from: g */
    public int f62801g;

    /* renamed from: h */
    public int f62802h;

    /* renamed from: i */
    public TextureRenderView f62803i;

    /* renamed from: j */
    public RelativeLayout f62804j;

    /* renamed from: k */
    public SeekBar f62805k;

    /* renamed from: l */
    public TextView f62806l;

    /* renamed from: m */
    public TextView f62807m;

    /* renamed from: n */
    public ImageButton f62808n;

    /* renamed from: o */
    public IjkMediaPlayer f62809o;

    /* renamed from: p */
    public FrameLayout f62810p;

    /* renamed from: q */
    public boolean f62811q;

    /* renamed from: s */
    public InterfaceC23414a.b f62813s;

    /* renamed from: y */
    public int f62819y;

    /* renamed from: r */
    public boolean f62812r = false;

    /* renamed from: t */
    public long f62814t = 0;

    /* renamed from: u */
    public long f62815u = 0;

    /* renamed from: v */
    public long f62816v = 0;

    /* renamed from: w */
    public long f62817w = 0;

    /* renamed from: x */
    public int f62818x = 0;

    /* renamed from: z */
    public int f62820z = 0;

    /* renamed from: A */
    public int f62780A = 0;

    /* renamed from: B */
    public String f62781B = "";

    /* renamed from: D */
    public Handler f62783D = new Handler();

    /* renamed from: G */
    public boolean f62786G = true;

    /* renamed from: H */
    public IMediaPlayer.OnVideoSizeChangedListener f62787H = new C17483h();

    /* renamed from: I */
    public IMediaPlayer.OnPreparedListener f62788I = new C17484i();

    /* renamed from: J */
    public IMediaPlayer.OnCompletionListener f62789J = new C17486k();

    /* renamed from: K */
    public IMediaPlayer.OnInfoListener f62790K = new C17487l();

    /* renamed from: L */
    public IMediaPlayer.OnErrorListener f62791L = new C17488m();

    /* renamed from: M */
    public IMediaPlayer.OnBufferingUpdateListener f62792M = new C17476a();

    /* renamed from: N */
    public IMediaPlayer.OnSeekCompleteListener f62793N = new C17477b();

    /* renamed from: O */
    public InterfaceC23414a.a f62794O = new C17478c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CompressActivity$a */
    public class C17476a implements IMediaPlayer.OnBufferingUpdateListener {
        public C17476a() {
        }

        @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(IMediaPlayer mp2, int percent) {
            CompressActivity.this.f62795a = percent;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CompressActivity$b */
    public class C17477b implements IMediaPlayer.OnSeekCompleteListener {
        public C17477b() {
        }

        @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(IMediaPlayer mp2) {
            CompressActivity.this.f62817w = System.currentTimeMillis();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CompressActivity$c */
    public class C17478c implements InterfaceC23414a.a {
        public C17478c() {
        }

        @Override // com.chaoxing.mobile.widget.media.InterfaceC23414a.a
        /* renamed from: a */
        public void mo68183a(@NonNull InterfaceC23414a.b holder, int format, int w11, int h11) throws IllegalStateException {
            boolean z11;
            if (holder.getRenderView() == CompressActivity.this.f62803i) {
                CompressActivity.this.f62798d = w11;
                CompressActivity.this.f62799e = h11;
                boolean z12 = false;
                if (CompressActivity.this.f62780A == 3) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (!CompressActivity.this.f62803i.mo93951c() || (CompressActivity.this.f62796b == w11 && CompressActivity.this.f62797c == h11)) {
                    z12 = true;
                }
                if (CompressActivity.this.f62809o != null && z11 && z12) {
                    if (CompressActivity.this.f62819y != 0) {
                        CompressActivity compressActivity = CompressActivity.this;
                        compressActivity.m68176j6(compressActivity.f62819y);
                    }
                    CompressActivity.this.m68180p6();
                }
            }
        }

        @Override // com.chaoxing.mobile.widget.media.InterfaceC23414a.a
        /* renamed from: b */
        public void mo68184b(@NonNull InterfaceC23414a.b holder, int width, int height) {
            if (holder.getRenderView() == CompressActivity.this.f62803i) {
                CompressActivity.this.f62813s = holder;
                if (CompressActivity.this.f62809o != null) {
                    CompressActivity compressActivity = CompressActivity.this;
                    compressActivity.m68162R5(compressActivity.f62809o, holder);
                } else {
                    CompressActivity.this.m68169a6();
                }
            }
        }

        @Override // com.chaoxing.mobile.widget.media.InterfaceC23414a.a
        /* renamed from: c */
        public void mo68185c(@NonNull InterfaceC23414a.b holder) {
            if (holder.getRenderView() == CompressActivity.this.f62803i) {
                CompressActivity.this.f62813s = null;
                CompressActivity.this.m68173e6();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CompressActivity$d */
    public class C17479d implements C6438l.c {
        public C17479d() {
        }

        @Override // com.chaoxing.android.media.composer.C6438l.c
        /* renamed from: b */
        public void mo23414b(@NonNull File outputFile) {
            CompressActivity.this.f62804j.setVisibility(8);
            CompressActivity.this.f62781B = outputFile.getPath();
            CompressActivity.this.m68164U5();
        }

        @Override // com.chaoxing.android.media.composer.C6438l.c
        /* renamed from: c */
        public void mo23415c(@Nullable Exception exception) {
            CompressActivity.this.f62808n.setEnabled(true);
            CompressActivity.this.f62807m.setEnabled(true);
            CompressActivity.this.f62805k.setEnabled(true);
            CompressActivity.this.f62804j.setVisibility(8);
            CompressActivity.this.m68164U5();
        }

        @Override // com.chaoxing.android.media.composer.C6438l.c
        public void onCanceled() {
            CompressActivity.this.f62808n.setEnabled(true);
            CompressActivity.this.f62807m.setEnabled(true);
            CompressActivity.this.f62805k.setEnabled(true);
            CompressActivity.this.f62804j.setVisibility(8);
        }

        @Override // com.chaoxing.android.media.composer.C6438l.c
        public void onProgress(double progress) throws IllegalStateException {
            CompressActivity compressActivity = CompressActivity.this;
            if (compressActivity.f62786G) {
                compressActivity.m68170b6();
                CompressActivity.this.f62808n.setEnabled(false);
                CompressActivity.this.f62807m.setEnabled(false);
                CompressActivity.this.f62805k.setEnabled(false);
                CompressActivity.this.f62804j.setVisibility(0);
                CompressActivity.this.f62786G = false;
            }
        }

        @Override // com.chaoxing.android.media.composer.C6438l.c
        /* renamed from: a */
        public void mo23413a(long timeUs) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CompressActivity$e */
    public class C17480e implements InterfaceC40499d<Bitmap> {
        public C17480e() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Bitmap bitmap) {
            if (bitmap != null) {
                CompressActivity.this.f62784E.setVisibility(0);
                CompressActivity.this.f62784E.setImageBitmap(bitmap);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CompressActivity$f */
    public class C17481f implements InterfaceC40498c<Bitmap> {
        public C17481f() {
        }

        /* renamed from: a */
        public Bitmap m68187a() throws IOException {
            NBSRunnableInstrumentation.preRunMethod(this);
            Bitmap bitmapM91414n = C22784o.m91414n(CompressActivity.this.f62781B);
            if (bitmapM91414n != null) {
                Bitmap bitmapM91554s = C22802x.m91554s(bitmapM91414n, (int) C6514d.m23592a(CompressActivity.this, 80.0f), 0);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bitmapM91554s;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Bitmap doInBackground() throws IOException {
            NBSRunnableInstrumentation.preRunMethod(this);
            Bitmap bitmapM68187a = m68187a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bitmapM68187a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CompressActivity$g */
    public class ViewOnLongClickListenerC17482g implements View.OnLongClickListener {
        public ViewOnLongClickListenerC17482g() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View pView) {
            NBSActionInstrumentation.onLongClickEventEnter(pView);
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CompressActivity$h */
    public class C17483h implements IMediaPlayer.OnVideoSizeChangedListener {
        public C17483h() {
        }

        @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(IMediaPlayer mp2, int width, int height, int sarNum, int sarDen) {
            CompressActivity.this.f62796b = mp2.getVideoWidth();
            CompressActivity.this.f62797c = mp2.getVideoHeight();
            CompressActivity.this.f62801g = mp2.getVideoSarNum();
            CompressActivity.this.f62802h = mp2.getVideoSarDen();
            if (CompressActivity.this.f62796b == 0 || CompressActivity.this.f62797c == 0) {
                return;
            }
            if (CompressActivity.this.f62803i != null) {
                CompressActivity.this.f62803i.mo93949a(CompressActivity.this.f62796b, CompressActivity.this.f62797c);
                CompressActivity.this.f62803i.mo93953e(CompressActivity.this.f62801g, CompressActivity.this.f62802h);
            }
            CompressActivity.this.f62803i.requestLayout();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CompressActivity$i */
    public class C17484i implements IMediaPlayer.OnPreparedListener {
        public C17484i() {
        }

        @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnPreparedListener
        public void onPrepared(IMediaPlayer mp2) throws IllegalStateException {
            CompressActivity.this.f62815u = System.currentTimeMillis();
            CompressActivity.this.f62820z = 2;
            CompressActivity.this.m68177k6(0);
            CompressActivity.this.m68182r6();
            CompressActivity.this.f62808n.setImageResource(C25727R.drawable.video_view_play);
            CompressActivity.this.m68152o6(false);
            CompressActivity.this.f62796b = mp2.getVideoWidth();
            CompressActivity.this.f62797c = mp2.getVideoHeight();
            int i11 = CompressActivity.this.f62819y;
            if (i11 != 0) {
                CompressActivity.this.m68176j6(i11);
            }
            if (CompressActivity.this.f62796b == 0 || CompressActivity.this.f62797c == 0) {
                if (CompressActivity.this.f62780A == 3) {
                    CompressActivity.this.m68180p6();
                    return;
                }
                return;
            }
            if (CompressActivity.this.f62803i != null) {
                CompressActivity.this.f62803i.mo93949a(CompressActivity.this.f62796b, CompressActivity.this.f62797c);
                CompressActivity.this.f62803i.mo93953e(CompressActivity.this.f62801g, CompressActivity.this.f62802h);
                if (!CompressActivity.this.f62803i.mo93951c() || (CompressActivity.this.f62798d == CompressActivity.this.f62796b && CompressActivity.this.f62799e == CompressActivity.this.f62797c)) {
                    if (CompressActivity.this.f62780A == 3) {
                        CompressActivity.this.m68180p6();
                    } else {
                        if (CompressActivity.this.m68167Y5() || i11 != 0) {
                            return;
                        }
                        CompressActivity.this.m68165V5();
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CompressActivity$j */
    public class C17485j implements InterfaceC40498c<Void> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.CompressActivity$j$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CompressActivity.this.f62784E.setVisibility(8);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C17485j() {
        }

        /* renamed from: a */
        public Void m68188a() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                CompressActivity.this.f62811q = true;
                while (CompressActivity.this.f62811q) {
                    int currentPosition = (int) CompressActivity.this.f62809o.getCurrentPosition();
                    if (currentPosition > 0) {
                        CompressActivity.this.f62783D.post(new a());
                    }
                    CompressActivity.this.f62805k.setProgress(currentPosition);
                    Thread.sleep(500L);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM68188a = m68188a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM68188a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CompressActivity$k */
    public class C17486k implements IMediaPlayer.OnCompletionListener {
        public C17486k() {
        }

        @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnCompletionListener
        public void onCompletion(IMediaPlayer mp2) {
            CompressActivity.this.f62820z = 5;
            CompressActivity.this.f62780A = 5;
            CompressActivity.this.f62811q = false;
            CompressActivity.this.m68175i6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CompressActivity$l */
    public class C17487l implements IMediaPlayer.OnInfoListener {
        public C17487l() {
        }

        @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnInfoListener
        public boolean onInfo(IMediaPlayer mp2, int arg1, int arg2) {
            if (arg1 != 10001) {
                return true;
            }
            CompressActivity.this.f62800f = arg2;
            if (CompressActivity.this.f62803i == null) {
                return true;
            }
            CompressActivity.this.f62803i.setVideoRotation(arg2);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CompressActivity$m */
    public class C17488m implements IMediaPlayer.OnErrorListener {
        public C17488m() {
        }

        @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnErrorListener
        public boolean onError(IMediaPlayer mp2, int framework_err, int impl_err) {
            CompressActivity.this.f62820z = -1;
            CompressActivity.this.f62780A = -1;
            return true;
        }
    }

    /* renamed from: i6 */
    public void m68175i6() {
        this.f62818x = 0;
        this.f62805k.setProgress(0);
        this.f62805k.setEnabled(false);
        this.f62808n.setImageResource(C25727R.drawable.video_view_pause);
        this.f62808n.setEnabled(true);
        m68152o6(false);
    }

    private void initView() {
        this.f62803i = (TextureRenderView) findViewById(C8207R.id.trv_compress);
        this.f62784E = (ImageView) findViewById(C8207R.id.iv_compress_cover);
        this.f62810p = (FrameLayout) findViewById(C8207R.id.video_compress_container);
        this.f62804j = (RelativeLayout) findViewById(C8207R.id.rl_loading);
        this.f62782C = (CircleProgressBar) findViewById(C8207R.id.pb_compress_loading);
        SeekBar seekBar = (SeekBar) findViewById(C8207R.id.video_sb_process_play);
        this.f62805k = seekBar;
        seekBar.setOnSeekBarChangeListener(this);
        TextView textView = (TextView) findViewById(C8207R.id.tv_compress_cancel);
        this.f62806l = textView;
        textView.setOnClickListener(this);
        TextView textView2 = (TextView) findViewById(C8207R.id.tv_compress_sure);
        this.f62807m = textView2;
        textView2.setOnClickListener(this);
        ImageButton imageButton = (ImageButton) findViewById(C8207R.id.video_ib_play_pause);
        this.f62808n = imageButton;
        imageButton.setOnClickListener(this);
    }

    /* renamed from: R5 */
    public final void m68162R5(IMediaPlayer mp2, InterfaceC23414a.b holder) {
        if (mp2 == null) {
            return;
        }
        if (holder == null) {
            mp2.setDisplay(null);
        } else {
            holder.mo93956b(mp2);
        }
    }

    /* renamed from: T5 */
    public final void m68163T5(String oldPath) {
        Uri uriFromFile = Uri.fromFile(new File(oldPath));
        C6431e.m23384c(this).m23370d(uriFromFile).m23407f(new File(((C17354i) C32512d.m132358b(C17354i.class)).m132348b().m132352b("video_transcoding"), C39261d.m159734k("mp4"))).m23405d(new C17479d()).m23410i();
        this.f62786G = true;
    }

    /* renamed from: U5 */
    public final void m68164U5() {
        Intent intent = new Intent();
        intent.putExtra(QzonePublish.PUBLISH_TO_QZONE_VIDEO_PATH, this.f62781B);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: X5 */
    public final boolean m68166X5() {
        int i11;
        return (this.f62809o == null || (i11 = this.f62820z) == -1 || i11 == 0 || i11 == 1) ? false : true;
    }

    /* renamed from: a6 */
    public void m68169a6() {
        if (TextUtils.isEmpty(this.f62781B) || this.f62813s == null) {
            return;
        }
        m68172d6(false);
        ((AudioManager) getApplicationContext().getSystemService("audio")).requestAudioFocus(null, 3, 1);
        try {
            IjkMediaPlayer ijkMediaPlayer = new IjkMediaPlayer();
            this.f62809o = ijkMediaPlayer;
            ijkMediaPlayer.setOnPreparedListener(this.f62788I);
            this.f62809o.setOnVideoSizeChangedListener(this.f62787H);
            this.f62809o.setOnCompletionListener(this.f62789J);
            this.f62809o.setOnErrorListener(this.f62791L);
            this.f62809o.setOnInfoListener(this.f62790K);
            this.f62809o.setOnBufferingUpdateListener(this.f62792M);
            this.f62809o.setOnSeekCompleteListener(this.f62793N);
            this.f62795a = 0;
            this.f62809o.setDataSource(this.f62781B);
            m68162R5(this.f62809o, this.f62813s);
            this.f62809o.setAudioStreamType(3);
            this.f62809o.setScreenOnWhilePlaying(true);
            this.f62814t = System.currentTimeMillis();
            this.f62809o.prepareAsync();
            this.f62820z = 4;
        } catch (Exception unused) {
            this.f62820z = -1;
            this.f62780A = -1;
            this.f62791L.onError(this.f62809o, 1, 0);
        }
    }

    /* renamed from: b6 */
    public void m68170b6() throws IllegalStateException {
        IjkMediaPlayer ijkMediaPlayer = this.f62809o;
        if (ijkMediaPlayer == null || !ijkMediaPlayer.isPlaying()) {
            return;
        }
        this.f62809o.pause();
        this.f62808n.setImageResource(C25727R.drawable.video_view_pause);
        this.f62812r = true;
    }

    /* renamed from: d6 */
    public void m68172d6(boolean cleartargetstate) {
        IjkMediaPlayer ijkMediaPlayer = this.f62809o;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.reset();
            this.f62809o.release();
            this.f62809o = null;
            this.f62820z = 0;
            if (cleartargetstate) {
                this.f62780A = 0;
            }
            ((AudioManager) getApplicationContext().getSystemService("audio")).abandonAudioFocus(null);
        }
    }

    /* renamed from: e6 */
    public void m68173e6() {
        IjkMediaPlayer ijkMediaPlayer = this.f62809o;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.setDisplay(null);
        }
    }

    /* renamed from: g6 */
    public void m68174g6() throws IllegalStateException {
        IjkMediaPlayer ijkMediaPlayer = this.f62809o;
        if (ijkMediaPlayer != null && ijkMediaPlayer.isPlaying()) {
            this.f62809o.seekTo(0L);
        } else {
            this.f62811q = false;
            m68171c6();
        }
    }

    /* renamed from: k6 */
    public void m68177k6(int secProgress) {
        this.f62805k.setMax((int) this.f62809o.getDuration());
        this.f62808n.setEnabled(true);
        this.f62805k.setEnabled(true);
        IjkMediaPlayer ijkMediaPlayer = this.f62809o;
        int currentPosition = ijkMediaPlayer == null ? 0 : (int) ijkMediaPlayer.getCurrentPosition();
        IjkMediaPlayer ijkMediaPlayer2 = this.f62809o;
        m68178m6(secProgress, m68139W5(currentPosition), m68139W5(ijkMediaPlayer2 != null ? (int) ijkMediaPlayer2.getDuration() : 0));
    }

    /* renamed from: n6 */
    public void m68179n6() {
        int i11;
        int i12;
        IjkMediaPlayer ijkMediaPlayer;
        if (this.f62803i != null && (ijkMediaPlayer = this.f62809o) != null) {
            ijkMediaPlayer.setDisplay(null);
            this.f62803i.mo93950b(this.f62794O);
            this.f62810p.removeView(this.f62803i);
        }
        TextureRenderView textureRenderView = this.f62803i;
        if (textureRenderView == null) {
            return;
        }
        textureRenderView.setAspectRatio(0);
        int i13 = this.f62796b;
        if (i13 > 0 && (i12 = this.f62797c) > 0) {
            this.f62803i.mo93949a(i13, i12);
        }
        int i14 = this.f62801g;
        if (i14 > 0 && (i11 = this.f62802h) > 0) {
            this.f62803i.mo93953e(i14, i11);
        }
        this.f62803i.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        this.f62810p.requestLayout();
        this.f62803i.mo93952d(this.f62794O);
        this.f62803i.setVideoRotation(this.f62800f);
        this.f62803i.setOnLongClickListener(new ViewOnLongClickListenerC17482g());
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        IjkMediaPlayer ijkMediaPlayer = this.f62809o;
        if (ijkMediaPlayer != null) {
            if (progress > ijkMediaPlayer.getDuration()) {
                progress = (int) this.f62809o.getDuration();
                seekBar.setProgress(progress);
            }
            m68177k6(progress);
        }
    }

    /* renamed from: q6 */
    public void m68181q6() throws IllegalStateException {
        IjkMediaPlayer ijkMediaPlayer = this.f62809o;
        if (ijkMediaPlayer == null || !ijkMediaPlayer.isPlaying()) {
            return;
        }
        this.f62809o.stop();
        this.f62809o.release();
        this.f62809o = null;
        this.f62811q = false;
    }

    /* renamed from: W5 */
    private String m68139W5(int intLen) {
        return String.format("%02d:%02d", Integer.valueOf(intLen / 60000), Integer.valueOf((intLen % 60000) / 1000));
    }

    /* renamed from: V5 */
    public int m68165V5() {
        if (m68166X5()) {
            return (int) this.f62809o.getCurrentPosition();
        }
        return 0;
    }

    /* renamed from: Y5 */
    public boolean m68167Y5() {
        if (m68166X5() && this.f62809o.isPlaying()) {
            return true;
        }
        return false;
    }

    /* renamed from: Z5 */
    public final void m68168Z5() {
        C40496a.m164887c().mo31222a(new C17481f()).mo31204a(this, new C17480e());
    }

    /* renamed from: c6 */
    public void m68171c6() {
        m68179n6();
        m68169a6();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: j6 */
    public void m68176j6(int msec) throws IllegalStateException {
        if (m68166X5()) {
            this.f62816v = System.currentTimeMillis();
            this.f62809o.seekTo(msec);
            this.f62819y = 0;
            return;
        }
        this.f62819y = msec;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) throws IllegalStateException {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.tv_compress_cancel) {
            finish();
        } else if (id2 == C8207R.id.tv_compress_sure) {
            if (!TextUtils.isEmpty(this.f62781B)) {
                m68163T5(this.f62781B);
            } else {
                C6518a.m23606k(this, "路径为空...").m23623s();
            }
        } else if (id2 == C8207R.id.video_ib_play_pause) {
            IjkMediaPlayer ijkMediaPlayer = this.f62809o;
            if (ijkMediaPlayer != null) {
                if (ijkMediaPlayer.isPlaying()) {
                    m68170b6();
                } else {
                    this.f62808n.setImageResource(C25727R.drawable.video_view_play);
                    IjkMediaPlayer ijkMediaPlayer2 = this.f62809o;
                    if (ijkMediaPlayer2 != null) {
                        this.f62811q = true;
                        ijkMediaPlayer2.start();
                        if (!this.f62812r) {
                            this.f62809o.seekTo(0L);
                            this.f62805k.setMax((int) this.f62809o.getDuration());
                            this.f62805k.setEnabled(true);
                            m68182r6();
                        }
                    }
                    this.f62812r = false;
                }
            } else {
                m68171c6();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_compress);
        this.f62785F = getIntent().getStringExtra("video_path");
        C6335d.m22919d().mo22907e("压缩传来的路径", this.f62785F);
        String str = this.f62785F;
        if (str != null && !TextUtils.isEmpty(str)) {
            this.f62781B = this.f62785F;
        }
        initView();
        m68168Z5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f62811q && this.f62809o != null) {
            m68172d6(true);
        }
        this.f62808n.setEnabled(true);
        this.f62807m.setEnabled(true);
        this.f62805k.setEnabled(true);
        this.f62804j.setVisibility(8);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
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
        IjkMediaPlayer ijkMediaPlayer = this.f62809o;
        if (ijkMediaPlayer != null) {
            long j11 = progress;
            if (j11 < ijkMediaPlayer.getDuration()) {
                this.f62809o.seekTo(j11);
            } else {
                IjkMediaPlayer ijkMediaPlayer2 = this.f62809o;
                ijkMediaPlayer2.seekTo(ijkMediaPlayer2.getDuration());
            }
        }
    }

    /* renamed from: p6 */
    public void m68180p6() throws IllegalStateException {
        if (m68166X5()) {
            this.f62809o.start();
            this.f62820z = 3;
        }
        this.f62780A = 3;
    }

    /* renamed from: r6 */
    public void m68182r6() {
        C40496a.m164886b().mo31222a(new C17485j()).execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o6 */
    public void m68152o6(boolean show) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    /* renamed from: m6 */
    public void m68178m6(int secProgress, String currentTime, String totalTime) {
    }
}
