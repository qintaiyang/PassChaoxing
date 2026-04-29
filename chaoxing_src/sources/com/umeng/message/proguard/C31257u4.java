package com.umeng.message.proguard;

import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.u4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31257u4 {

    /* renamed from: a */
    public Uri f120259a;

    /* renamed from: b */
    public MediaPlayer f120260b;

    /* renamed from: c */
    public SurfaceHolder f120261c;

    /* renamed from: d */
    public int f120262d;

    /* renamed from: e */
    public boolean f120263e;

    /* renamed from: f */
    public boolean f120264f;

    /* renamed from: g */
    public boolean f120265g;

    /* renamed from: h */
    public int f120266h;

    /* renamed from: i */
    public boolean f120267i;

    /* renamed from: j */
    public long f120268j;

    /* renamed from: k */
    public int f120269k;

    /* renamed from: l */
    public int f120270l;

    /* renamed from: m */
    public C31111h1 f120271m;

    /* renamed from: n */
    public long f120272n;

    /* JADX WARN: Can't wrap try/catch for region: R(14:5|44|6|7|46|8|9|(4:(2:54|10)|52|36|59)|20|(2:50|23)|(2:42|27)|48|28|(2:30|(2:32|58)(1:56))) */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00aa, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ab, code lost:
    
        com.umeng.message.proguard.C31295x9.f120368d.mo2396e(com.umeng.message.proguard.AbstractC31242t0.m126821a("VideoPlayer"), com.umeng.message.proguard.AbstractC31242t0.m126822a("prepare mmr ready error:", r4.getMessage()));
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0086 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a2 A[Catch: all -> 0x00aa, TryCatch #3 {all -> 0x00aa, blocks: (B:28:0x009e, B:30:0x00a2, B:32:0x00a6), top: B:48:0x009e }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0098 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m126832a(Uri uri) throws IOException, IllegalArgumentException {
        String strExtractMetadata;
        Exception exc;
        String str;
        String strExtractMetadata2;
        MediaMetadataRetriever mediaMetadataRetriever;
        this.f120259a = uri;
        if (this.f120266h > 0) {
            return;
        }
        String strExtractMetadata3 = null;
        try {
            mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(uri.getPath());
            strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(18);
        } catch (Exception e11) {
            e = e11;
            strExtractMetadata = null;
        }
        try {
            strExtractMetadata = mediaMetadataRetriever.extractMetadata(19);
        } catch (Exception e12) {
            e = e12;
            strExtractMetadata = null;
            strExtractMetadata3 = strExtractMetadata2;
            exc = e;
            str = strExtractMetadata;
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("VideoPlayer"), AbstractC31242t0.m126822a("prepare mmr error:", exc.getMessage()));
            strExtractMetadata2 = strExtractMetadata3;
            strExtractMetadata3 = str;
            C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("VideoPlayer"), AbstractC31242t0.m126822a("prepare w:", strExtractMetadata2, " h:", strExtractMetadata, " duration:", strExtractMetadata3));
            if (strExtractMetadata2 != null) {
                try {
                    this.f120269k = Integer.parseInt(strExtractMetadata2);
                    this.f120270l = Integer.parseInt(strExtractMetadata);
                } catch (Exception unused) {
                }
            }
            if (strExtractMetadata3 != null) {
            }
            if (this.f120266h > 0) {
            }
            MediaPlayer mediaPlayer = new MediaPlayer();
            mediaPlayer.setDataSource(uri.getPath());
            mediaPlayer.setOnPreparedListener(new C31253u0(this));
            mediaPlayer.prepare();
            return;
        }
        try {
            try {
                strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(9);
                mediaMetadataRetriever.release();
            } catch (Exception e13) {
                str = strExtractMetadata3;
                strExtractMetadata3 = strExtractMetadata2;
                exc = e13;
                C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("VideoPlayer"), AbstractC31242t0.m126822a("prepare mmr error:", exc.getMessage()));
                strExtractMetadata2 = strExtractMetadata3;
                strExtractMetadata3 = str;
                C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("VideoPlayer"), AbstractC31242t0.m126822a("prepare w:", strExtractMetadata2, " h:", strExtractMetadata, " duration:", strExtractMetadata3));
                if (strExtractMetadata2 != null) {
                }
                if (strExtractMetadata3 != null) {
                }
                if (this.f120266h > 0) {
                }
                MediaPlayer mediaPlayer2 = new MediaPlayer();
                mediaPlayer2.setDataSource(uri.getPath());
                mediaPlayer2.setOnPreparedListener(new C31253u0(this));
                mediaPlayer2.prepare();
                return;
            }
            MediaPlayer mediaPlayer22 = new MediaPlayer();
            mediaPlayer22.setDataSource(uri.getPath());
            mediaPlayer22.setOnPreparedListener(new C31253u0(this));
            mediaPlayer22.prepare();
            return;
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("VideoPlayer"), AbstractC31242t0.m126822a("prepare player error:", th2.getMessage()));
            return;
        }
        C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("VideoPlayer"), AbstractC31242t0.m126822a("prepare w:", strExtractMetadata2, " h:", strExtractMetadata, " duration:", strExtractMetadata3));
        if (strExtractMetadata2 != null && strExtractMetadata != null) {
            this.f120269k = Integer.parseInt(strExtractMetadata2);
            this.f120270l = Integer.parseInt(strExtractMetadata);
        }
        if (strExtractMetadata3 != null) {
            try {
                this.f120266h = Integer.parseInt(strExtractMetadata3);
            } catch (Exception unused2) {
            }
        }
        if (this.f120266h > 0) {
            C31111h1 c31111h1 = this.f120271m;
            if (c31111h1 != null) {
                c31111h1.m126743a();
            }
        }
    }

    /* renamed from: b */
    public final synchronized void m126836b(boolean z11) {
        MediaPlayer mediaPlayer = this.f120260b;
        if (mediaPlayer != null) {
            try {
                this.f120262d = mediaPlayer.getCurrentPosition();
                mediaPlayer.stop();
                C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("VideoPlayer"), AbstractC31242t0.m126822a("stop position:" + this.f120262d));
                m126835b(this.f120262d);
            } catch (Throwable th2) {
                C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("VideoPlayer"), AbstractC31242t0.m126822a("stop error:", th2.getMessage()));
            }
        }
    }

    /* renamed from: c */
    public final void m126838c(int i11) {
        MediaPlayer mediaPlayer = this.f120260b;
        if (mediaPlayer != null) {
            try {
                if (Build.VERSION.SDK_INT >= 26) {
                    mediaPlayer.seekTo(i11, 3);
                } else {
                    mediaPlayer.seekTo(i11);
                }
            } catch (Throwable th2) {
                C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("VideoPlayer"), AbstractC31242t0.m126822a("seekTo error:", th2.getMessage()));
            }
        }
    }

    /* renamed from: c */
    public final synchronized void m126837c() {
        MediaPlayer mediaPlayer;
        try {
            mediaPlayer = this.f120260b;
        } finally {
        }
        if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
            m126830a();
            if (this.f120260b != null) {
                m126838c(this.f120262d);
                C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("VideoPlayer"), AbstractC31242t0.m126822a("start position:" + this.f120262d));
                this.f120260b.start();
                m126831a(this.f120262d);
            }
        }
    }

    /* renamed from: b */
    public final void m126834b() {
        MediaPlayer mediaPlayer = this.f120260b;
        if (mediaPlayer != null) {
            try {
                if (this.f120263e) {
                    mediaPlayer.setVolume(0.0f, 0.0f);
                } else {
                    mediaPlayer.setVolume(1.0f, 1.0f);
                }
            } catch (Throwable th2) {
                C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("VideoPlayer"), AbstractC31242t0.m126822a("setVolume error:", th2.getMessage()));
            }
        }
    }

    /* renamed from: b */
    public final synchronized void m126835b(int i11) {
        try {
            long j11 = this.f120272n;
            if (j11 >= 0) {
                this.f120268j = (i11 - j11) + this.f120268j;
            }
            this.f120272n = -1L;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public final synchronized void m126833a(boolean z11) {
        try {
            if (this.f120260b != null) {
                m126836b(z11);
                this.f120260b.release();
            }
            this.f120260b = null;
        } catch (Throwable th2) {
            try {
                C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("VideoPlayer"), AbstractC31242t0.m126822a("release error:", th2.getMessage()));
            } finally {
                this.f120260b = null;
            }
        }
    }

    /* renamed from: a */
    public final void m126830a() {
        if (this.f120259a == null) {
            C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("VideoPlayer"), AbstractC31242t0.m126822a("init uri null!"));
            return;
        }
        SurfaceHolder surfaceHolder = this.f120261c;
        if (surfaceHolder == null) {
            C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("VideoPlayer"), AbstractC31242t0.m126822a("init surfaceHolder null!"));
            this.f120265g = true;
            return;
        }
        try {
            Surface surface = surfaceHolder.getSurface();
            if (!surface.isValid()) {
                C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("VideoPlayer"), AbstractC31242t0.m126822a("init surface not valid!"));
                this.f120265g = true;
                return;
            }
            MediaPlayer mediaPlayer = this.f120260b;
            if (mediaPlayer == null) {
                this.f120260b = new MediaPlayer();
            } else {
                mediaPlayer.reset();
            }
            this.f120260b.setAudioStreamType(3);
            this.f120260b.setDataSource(this.f120259a.getPath());
            m126834b();
            this.f120260b.setOnInfoListener(new C31254u1());
            this.f120260b.setOnCompletionListener(new C31255u2(this));
            this.f120260b.setOnErrorListener(new C31256u3(this));
            this.f120260b.setVideoScalingMode(1);
            this.f120260b.setSurface(surface);
            this.f120260b.setScreenOnWhilePlaying(true);
            this.f120260b.setLooping(false);
            this.f120260b.setOnPreparedListener(null);
            this.f120260b.prepare();
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("VideoPlayer"), AbstractC31242t0.m126822a(Log.getStackTraceString(th2)));
        }
    }

    /* renamed from: a */
    public final synchronized void m126831a(int i11) {
        this.f120267i = true;
        this.f120272n = i11;
    }
}
