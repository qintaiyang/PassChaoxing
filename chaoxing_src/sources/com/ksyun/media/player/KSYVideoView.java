package com.ksyun.media.player;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import com.ksyun.media.player.IMediaController;
import com.ksyun.media.player.IMediaPlayer;
import com.ksyun.media.player.KSYMediaPlayer;
import com.ksyun.media.player.misc.KSYQosInfo;
import com.ksyun.media.player.misc.KSYTrackInfo;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class KSYVideoView extends FrameLayout implements SurfaceHolder.Callback, IMediaController.MediaPlayerControl {

    /* renamed from: C */
    private static final int f106470C = -1;

    /* renamed from: D */
    private static final int f106471D = 0;

    /* renamed from: E */
    private static final int f106472E = 1;

    /* renamed from: F */
    private static final int f106473F = 2;

    /* renamed from: G */
    private static final int f106474G = 3;

    /* renamed from: H */
    private static final int f106475H = 4;

    /* renamed from: I */
    private static final int f106476I = 5;

    /* renamed from: J */
    private static final int f106477J = 6;

    /* renamed from: K */
    private static final int f106478K = 7;

    /* renamed from: c */
    protected static final int f106479c = 8;

    /* renamed from: A */
    private C28251a f106480A;

    /* renamed from: B */
    private SurfaceHolder f106481B;

    /* renamed from: L */
    private IMediaPlayer.OnCompletionListener f106482L;

    /* renamed from: M */
    private IMediaPlayer.OnPreparedListener f106483M;

    /* renamed from: N */
    private IMediaPlayer.OnErrorListener f106484N;

    /* renamed from: O */
    private IMediaPlayer.OnSeekCompleteListener f106485O;

    /* renamed from: P */
    private IMediaPlayer.OnInfoListener f106486P;

    /* renamed from: Q */
    private IMediaPlayer.OnBufferingUpdateListener f106487Q;

    /* renamed from: R */
    private IMediaPlayer.OnVideoSizeChangedListener f106488R;

    /* renamed from: S */
    private IMediaPlayer.OnLogEventListener f106489S;

    /* renamed from: T */
    private IMediaPlayer.OnMessageListener f106490T;

    /* renamed from: a */
    protected MediaInfo f106491a;

    /* renamed from: b */
    protected int f106492b;

    /* renamed from: d */
    IMediaPlayer.OnVideoSizeChangedListener f106493d;

    /* renamed from: e */
    IMediaPlayer.OnPreparedListener f106494e;

    /* renamed from: f */
    protected final IMediaPlayer.OnCompletionListener f106495f;

    /* renamed from: g */
    protected final IMediaPlayer.OnErrorListener f106496g;

    /* renamed from: h */
    protected final IMediaPlayer.OnBufferingUpdateListener f106497h;

    /* renamed from: i */
    protected final IMediaPlayer.OnInfoListener f106498i;

    /* renamed from: j */
    protected final IMediaPlayer.OnSeekCompleteListener f106499j;

    /* renamed from: k */
    protected final IMediaPlayer.OnLogEventListener f106500k;

    /* renamed from: l */
    protected final IMediaPlayer.OnMessageListener f106501l;

    /* renamed from: m */
    private String f106502m;
    public int mCurrentState;

    /* renamed from: n */
    private IMediaController f106503n;

    /* renamed from: o */
    private KSYMediaPlayer f106504o;

    /* renamed from: p */
    private int f106505p;

    /* renamed from: q */
    private int f106506q;

    /* renamed from: r */
    private int f106507r;

    /* renamed from: s */
    private int f106508s;

    /* renamed from: t */
    private boolean f106509t;

    /* renamed from: u */
    private boolean f106510u;

    /* renamed from: v */
    private boolean f106511v;

    /* renamed from: w */
    private boolean f106512w;

    /* renamed from: x */
    private boolean f106513x;

    /* renamed from: y */
    private int f106514y;

    /* renamed from: z */
    private int f106515z;

    public KSYVideoView(Context context) {
        super(context);
        this.f106502m = "KSYVideoView";
        this.f106509t = true;
        this.f106513x = false;
        this.f106514y = -1;
        this.f106515z = 0;
        this.mCurrentState = 0;
        this.f106493d = new IMediaPlayer.OnVideoSizeChangedListener() { // from class: com.ksyun.media.player.KSYVideoView.1
            @Override // com.ksyun.media.player.IMediaPlayer.OnVideoSizeChangedListener
            public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i11, int i12, int i13, int i14) {
                KSYVideoView.this.f106505p = iMediaPlayer.getVideoWidth();
                KSYVideoView.this.f106506q = iMediaPlayer.getVideoHeight();
                KSYVideoView.this.f106507r = i13;
                KSYVideoView.this.f106508s = i14;
                KSYVideoView kSYVideoView = KSYVideoView.this;
                if (kSYVideoView.mCurrentState == 3) {
                    kSYVideoView.f106480A.m113605a(KSYVideoView.this.f106505p, KSYVideoView.this.f106506q);
                    KSYVideoView.this.f106480A.m113607b(KSYVideoView.this.f106507r, KSYVideoView.this.f106508s);
                    KSYVideoView.this.requestLayout();
                }
                if (KSYVideoView.this.f106488R != null) {
                    KSYVideoView.this.f106488R.onVideoSizeChanged(iMediaPlayer, i11, i12, i13, i14);
                }
            }
        };
        this.f106494e = new IMediaPlayer.OnPreparedListener() { // from class: com.ksyun.media.player.KSYVideoView.2
            @Override // com.ksyun.media.player.IMediaPlayer.OnPreparedListener
            public void onPrepared(IMediaPlayer iMediaPlayer) {
                KSYVideoView.this.f106505p = iMediaPlayer.getVideoWidth();
                KSYVideoView.this.f106506q = iMediaPlayer.getVideoHeight();
                if (KSYVideoView.this.f106505p > 0 && KSYVideoView.this.f106506q > 0) {
                    KSYVideoView.this.f106480A.m113605a(KSYVideoView.this.f106505p, KSYVideoView.this.f106506q);
                }
                if (KSYVideoView.this.f106513x) {
                    KSYVideoView.this.f106515z = 0;
                    KSYVideoView.this.f106480A.m113608b(KSYVideoView.this.f106515z);
                } else if (KSYVideoView.this.f106480A != null) {
                    KSYVideoView.this.f106480A.m113608b(KSYVideoView.this.f106515z);
                }
                if (KSYVideoView.this.f106483M != null) {
                    KSYVideoView.this.f106483M.onPrepared(iMediaPlayer);
                }
                KSYVideoView kSYVideoView = KSYVideoView.this;
                kSYVideoView.mCurrentState = 2;
                if (kSYVideoView.f106480A != null && !KSYVideoView.this.f106480A.isShown()) {
                    KSYVideoView.this.f106480A.setVisibility(0);
                }
                KSYVideoView.this.f106480A.requestLayout();
                if (KSYVideoView.this.f106503n != null) {
                    KSYVideoView.this.f106503n.setEnabled(true);
                    if (KSYVideoView.this.f106509t) {
                        KSYVideoView.this.f106503n.onStart();
                    } else {
                        KSYVideoView.this.f106503n.onPause();
                    }
                }
            }
        };
        this.f106495f = new IMediaPlayer.OnCompletionListener() { // from class: com.ksyun.media.player.KSYVideoView.3
            @Override // com.ksyun.media.player.IMediaPlayer.OnCompletionListener
            public void onCompletion(IMediaPlayer iMediaPlayer) {
                KSYVideoView kSYVideoView = KSYVideoView.this;
                kSYVideoView.mCurrentState = 8;
                if (kSYVideoView.f106482L != null) {
                    KSYVideoView.this.f106482L.onCompletion(iMediaPlayer);
                }
                if (KSYVideoView.this.f106503n != null) {
                    KSYVideoView.this.f106503n.hide();
                }
            }
        };
        this.f106496g = new IMediaPlayer.OnErrorListener() { // from class: com.ksyun.media.player.KSYVideoView.4
            @Override // com.ksyun.media.player.IMediaPlayer.OnErrorListener
            public boolean onError(IMediaPlayer iMediaPlayer, int i11, int i12) {
                if (KSYVideoView.this.f106503n != null) {
                    KSYVideoView.this.f106503n.hide();
                }
                if (KSYVideoView.this.f106484N != null) {
                    KSYVideoView kSYVideoView = KSYVideoView.this;
                    kSYVideoView.mCurrentState = -1;
                    kSYVideoView.f106484N.onError(iMediaPlayer, i11, i12);
                }
                return true;
            }
        };
        this.f106497h = new IMediaPlayer.OnBufferingUpdateListener() { // from class: com.ksyun.media.player.KSYVideoView.5
            @Override // com.ksyun.media.player.IMediaPlayer.OnBufferingUpdateListener
            public void onBufferingUpdate(IMediaPlayer iMediaPlayer, int i11) {
                KSYVideoView kSYVideoView = KSYVideoView.this;
                kSYVideoView.f106492b = i11;
                if (kSYVideoView.f106487Q != null) {
                    KSYVideoView.this.f106487Q.onBufferingUpdate(iMediaPlayer, i11);
                }
            }
        };
        this.f106498i = new IMediaPlayer.OnInfoListener() { // from class: com.ksyun.media.player.KSYVideoView.6
            @Override // com.ksyun.media.player.IMediaPlayer.OnInfoListener
            public boolean onInfo(IMediaPlayer iMediaPlayer, int i11, int i12) throws IllegalStateException {
                switch (i11) {
                    case 10001:
                        KSYVideoView.this.setRotateDegree(i12);
                        break;
                    case IMediaPlayer.MEDIA_INFO_HARDWARE_DECODE /* 41000 */:
                        KSYVideoView.this.f106513x = true;
                        break;
                    case IMediaPlayer.MEDIA_INFO_SOFTWARE_DECODE /* 41001 */:
                        KSYVideoView.this.f106513x = false;
                        break;
                    case IMediaPlayer.MEDIA_INFO_RELOADED /* 50001 */:
                        KSYVideoView kSYVideoView = KSYVideoView.this;
                        kSYVideoView.f106492b = 0;
                        if (kSYVideoView.f106509t && KSYVideoView.this.f106504o != null) {
                            KSYVideoView.this.f106504o.start();
                        }
                        if (KSYVideoView.this.f106480A != null) {
                            KSYVideoView.this.f106480A.setVisibility(0);
                        }
                        if (KSYVideoView.this.f106503n != null) {
                            KSYVideoView.this.f106503n.setEnabled(true);
                            if (KSYVideoView.this.f106509t) {
                                KSYVideoView.this.f106503n.onStart();
                            } else {
                                KSYVideoView.this.f106503n.onPause();
                            }
                        }
                        if (KSYVideoView.this.f106509t) {
                            KSYVideoView.this.mCurrentState = 3;
                        } else {
                            KSYVideoView.this.mCurrentState = 6;
                        }
                        KSYVideoView kSYVideoView2 = KSYVideoView.this;
                        kSYVideoView2.setVideoScalingMode(kSYVideoView2.f106514y);
                        break;
                }
                if (KSYVideoView.this.f106486P != null) {
                    KSYVideoView.this.f106486P.onInfo(iMediaPlayer, i11, i12);
                }
                return true;
            }
        };
        this.f106499j = new IMediaPlayer.OnSeekCompleteListener() { // from class: com.ksyun.media.player.KSYVideoView.7
            @Override // com.ksyun.media.player.IMediaPlayer.OnSeekCompleteListener
            public void onSeekComplete(IMediaPlayer iMediaPlayer) {
                if (KSYVideoView.this.f106485O != null) {
                    KSYVideoView.this.f106485O.onSeekComplete(iMediaPlayer);
                }
            }
        };
        this.f106500k = new IMediaPlayer.OnLogEventListener() { // from class: com.ksyun.media.player.KSYVideoView.8
            @Override // com.ksyun.media.player.IMediaPlayer.OnLogEventListener
            public void onLogEvent(IMediaPlayer iMediaPlayer, String str) {
                if (KSYVideoView.this.f106489S != null) {
                    KSYVideoView.this.f106489S.onLogEvent(iMediaPlayer, str);
                }
            }
        };
        this.f106501l = new IMediaPlayer.OnMessageListener() { // from class: com.ksyun.media.player.KSYVideoView.9
            @Override // com.ksyun.media.player.IMediaPlayer.OnMessageListener
            public void onMessage(IMediaPlayer iMediaPlayer, Bundle bundle) {
                if (KSYVideoView.this.f106490T != null) {
                    KSYVideoView.this.f106490T.onMessage(iMediaPlayer, bundle);
                }
            }
        };
        m113573a(context);
        m113577b(context);
    }

    @Override // com.ksyun.media.player.IMediaController.MediaPlayerControl
    public boolean canPause() {
        return true;
    }

    @Override // com.ksyun.media.player.IMediaController.MediaPlayerControl
    public boolean canSeekBackward() {
        return true;
    }

    @Override // com.ksyun.media.player.IMediaController.MediaPlayerControl
    public boolean canSeekForward() {
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) throws IllegalStateException {
        boolean z11 = (i11 == 4 || i11 == 24 || i11 == 25 || i11 == 164 || i11 == 82 || i11 == 5 || i11 == 6) ? false : true;
        if (m113578b() && z11 && this.f106503n != null) {
            if (i11 == 79 || i11 == 85) {
                if (this.f106504o.isPlaying()) {
                    pause();
                    this.f106503n.show();
                } else {
                    start();
                    this.f106503n.hide();
                }
                return true;
            }
            if (i11 == 126) {
                if (!this.f106504o.isPlaying()) {
                    start();
                    this.f106503n.hide();
                }
                return true;
            }
            if (i11 == 86 || i11 == 127) {
                if (this.f106504o.isPlaying()) {
                    pause();
                    this.f106503n.show();
                }
                return true;
            }
            m113581c();
        }
        return super.onKeyDown(i11, keyEvent);
    }

    public void reload(String str, boolean z11) throws IllegalStateException {
        C28251a c28251a;
        this.f106512w = false;
        this.f106511v = false;
        this.f106510u = false;
        this.f106492b = 0;
        this.mCurrentState = 5;
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.reload(str, z11);
        }
        if (z11 && (c28251a = this.f106480A) != null) {
            c28251a.setVisibility(4);
        }
        IMediaController iMediaController = this.f106503n;
        if (iMediaController != null) {
            iMediaController.setEnabled(false);
        }
    }

    @Override // com.ksyun.media.player.IMediaController.MediaPlayerControl
    public void seekTo(long j11) throws IllegalStateException {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.seekTo(j11);
        }
    }

    public void setDataSource(Context context, Uri uri) throws Throwable {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setDataSource(context, uri);
        }
    }

    public void setOption(int i11, String str, String str2) {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setOption(i11, str, str2);
        }
    }

    @Override // android.view.View
    public void setRotation(float f11) {
        setRotateDegree((int) f11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.player.KSYVideoView$a */
    public class C28251a extends SurfaceView {

        /* renamed from: b */
        private int f106526b;

        /* renamed from: c */
        private int f106527c;

        /* renamed from: d */
        private int f106528d;

        /* renamed from: e */
        private int f106529e;

        /* renamed from: f */
        private int f106530f;

        /* renamed from: g */
        private int f106531g;

        /* renamed from: h */
        private int f106532h;

        /* renamed from: i */
        private int f106533i;

        public C28251a(Context context) {
            super(context);
            this.f106532h = 0;
            this.f106533i = -1;
        }

        /* renamed from: c */
        private void m113602c(int i11, int i12) {
            int i13;
            int i14;
            int i15;
            int i16 = this.f106526b;
            if (i16 == 0 || (i13 = this.f106527c) == 0) {
                this.f106530f = View.MeasureSpec.getSize(i11);
                this.f106531g = View.MeasureSpec.getSize(i12);
                return;
            }
            int size = View.MeasureSpec.getSize(i11);
            int size2 = View.MeasureSpec.getSize(i12);
            int i17 = this.f106528d;
            if (i17 > 0 && (i15 = this.f106529e) > 0) {
                i16 = (i16 * i17) / i15;
            }
            float f11 = size;
            float f12 = i16 / f11;
            float f13 = size2;
            float f14 = i13 / f13;
            int i18 = this.f106532h;
            if ((i18 / 90) % 2 != 0) {
                i13 = this.f106526b;
                i16 = this.f106527c;
                if (i17 > 0 && (i14 = this.f106529e) > 0) {
                    i13 = (i13 * i17) / i14;
                }
            }
            int i19 = this.f106533i;
            float fMin = 1.0f;
            if (i19 != 0) {
                if (i19 == 1) {
                    fMin = Math.min(f11 / i16, f13 / i13);
                } else if (i19 == 2) {
                    fMin = Math.max(f11 / i16, f13 / i13);
                }
            } else if ((i18 / 90) % 2 != 0) {
                f12 = f13 / f11;
                f14 = f11 / f13;
            } else {
                f12 = 1.0f;
                f14 = 1.0f;
            }
            if ((this.f106532h / 90) % 2 != 0) {
                this.f106531g = (int) (f11 * fMin * f12);
                this.f106530f = (int) (f13 * fMin * f14);
            } else {
                this.f106530f = (int) (f11 * fMin * f12);
                this.f106531g = (int) (f13 * fMin * f14);
            }
        }

        /* renamed from: a */
        public void m113605a(int i11, int i12) {
            if (this.f106526b != i11 || this.f106527c != i12) {
                this.f106526b = i11;
                this.f106527c = i12;
            }
            getHolder().setFixedSize(0, 0);
        }

        /* renamed from: b */
        public void m113607b(int i11, int i12) {
            this.f106528d = i11;
            this.f106529e = i12;
        }

        /* renamed from: b */
        public int m113606b() {
            return this.f106531g;
        }

        @Override // android.view.SurfaceView, android.view.View
        public void onMeasure(int i11, int i12) {
            int i13;
            m113602c(i11, i12);
            int i14 = this.f106530f;
            if (i14 > 0 && (i13 = this.f106531g) > 0) {
                setMeasuredDimension(i14, i13);
            } else {
                super.onMeasure(i11, i12);
            }
        }

        /* renamed from: b */
        public boolean m113608b(int i11) {
            this.f106532h = i11;
            requestLayout();
            return true;
        }

        public C28251a(KSYVideoView kSYVideoView, Context context, AttributeSet attributeSet) {
            this(context, attributeSet, 0);
        }

        /* renamed from: a */
        public int m113603a() {
            return this.f106530f;
        }

        public C28251a(Context context, AttributeSet attributeSet, int i11) {
            super(context, attributeSet, i11);
            this.f106532h = 0;
            this.f106533i = -1;
        }

        /* renamed from: a */
        public void m113604a(int i11) {
            this.f106533i = i11;
            requestLayout();
        }

        /* renamed from: c */
        public void m113609c() {
            this.f106526b = 0;
            this.f106527c = 0;
            this.f106528d = 0;
            this.f106529e = 0;
            this.f106530f = 0;
            this.f106531g = 0;
            this.f106532h = 0;
            this.f106533i = -1;
        }
    }

    public void addVideoRawBuffer(byte[] bArr) {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.addVideoRawBuffer(bArr);
        }
    }

    public int bufferEmptyCount() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.bufferEmptyCount();
        }
        return 0;
    }

    public float bufferEmptyDuration() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.bufferEmptyDuration();
        }
        return 0.0f;
    }

    public void deselectTrack(int i11) {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.deselectTrack(i11);
        }
    }

    public long getAudioCachedBytes() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getAudioCachedBytes();
        }
        return 0L;
    }

    public long getAudioCachedDuration() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getAudioCachedDuration();
        }
        return 0L;
    }

    public long getAudioCachedPackets() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getAudioCachedPackets();
        }
        return 0L;
    }

    public int getAudioSessionId() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getAudioSessionId();
        }
        return -1;
    }

    @Override // com.ksyun.media.player.IMediaController.MediaPlayerControl
    public int getBufferPercentage() {
        if (this.f106504o != null) {
            return this.f106492b;
        }
        return 0;
    }

    public float getBufferTimeMax() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getBufferTimeMax();
        }
        return 0.0f;
    }

    public String getClientIP() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer == null) {
            return "N/A";
        }
        kSYMediaPlayer.getClientIP();
        return "N/A";
    }

    @Override // com.ksyun.media.player.IMediaController.MediaPlayerControl
    public long getCurrentPosition() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getCurrentPosition();
        }
        return 0L;
    }

    public long getCurrentPts() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getCurrentPts();
        }
        return 0L;
    }

    public String getDataSource() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getDataSource();
        }
        return null;
    }

    public long getDecodedDataSize() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getDecodedDataSize();
        }
        return 0L;
    }

    public long getDownloadDataSize() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getDownloadDataSize();
        }
        return 0L;
    }

    @Override // com.ksyun.media.player.IMediaController.MediaPlayerControl
    public long getDuration() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getDuration();
        }
        return 0L;
    }

    public String getLocalDnsIP() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer == null) {
            return "N/A";
        }
        kSYMediaPlayer.getLocalDnsIP();
        return "N/A";
    }

    public MediaInfo getMediaInfo() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer == null) {
            this.f106491a = null;
            return null;
        }
        if (this.f106491a == null) {
            this.f106491a = kSYMediaPlayer.getMediaInfo();
        }
        return this.f106491a;
    }

    public Bundle getMediaMeta() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getMediaMeta();
        }
        return null;
    }

    public Bitmap getScreenShot() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer == null || this.f106513x) {
            return null;
        }
        return kSYMediaPlayer.getScreenShot();
    }

    public int getSelectedTrack(int i11) {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getSelectedTrack(i11);
        }
        return 0;
    }

    public String getServerAddress() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        return kSYMediaPlayer != null ? kSYMediaPlayer.getServerAddress() : "N/A";
    }

    public float getSpeed() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getSpeed();
        }
        return 1.0f;
    }

    public KSYQosInfo getStreamQosInfo() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getStreamQosInfo();
        }
        return null;
    }

    public long getStreamStartTime() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getStreamStartTime();
        }
        return 0L;
    }

    public KSYTrackInfo[] getTrackInfo() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getTrackInfo();
        }
        return null;
    }

    public String getVersion() {
        return this.f106504o != null ? KSYMediaPlayer.getVersion() : "N/A";
    }

    public long getVideoCachedBytes() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getVideoCachedBytes();
        }
        return 0L;
    }

    public long getVideoCachedDuration() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getVideoCachedDuration();
        }
        return 0L;
    }

    public long getVideoCachedPackets() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getVideoCachedPackets();
        }
        return 0L;
    }

    public float getVideoDecodeFramesPerSecond() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getVideoDecodeFramesPerSecond();
        }
        return 0.0f;
    }

    public int getVideoDecoder() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getVideoDecoder();
        }
        return 0;
    }

    public int getVideoHeight() {
        return this.f106506q;
    }

    public float getVideoOutputFramesPerSecond() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getVideoOutputFramesPerSecond();
        }
        return 0.0f;
    }

    public int getVideoSarDen() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getVideoSarDen();
        }
        return 0;
    }

    public int getVideoSarNum() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getVideoSarNum();
        }
        return 0;
    }

    public int getVideoWidth() {
        return this.f106505p;
    }

    public boolean isLooping() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.isLooping();
        }
        return false;
    }

    public boolean isPlayable() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.isPlayable();
        }
        return false;
    }

    @Override // com.ksyun.media.player.IMediaController.MediaPlayerControl
    public boolean isPlaying() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.isPlaying();
        }
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i11, int i12) throws IllegalStateException {
        if (this.mCurrentState < 2) {
            super.onMeasure(i11, i12);
            return;
        }
        if (this.f106505p == 0 || this.f106506q == 0) {
            super.onMeasure(i11, i12);
            if (this.mCurrentState == 2 && this.f106509t) {
                start();
                return;
            }
            return;
        }
        C28251a c28251a = this.f106480A;
        if (c28251a == null) {
            super.onMeasure(i11, i12);
            return;
        }
        measureChild(c28251a, i11, i12);
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (mode == 1073741824) {
                int iM113606b = this.f106480A.m113606b();
                if (iM113606b <= size2) {
                    size2 = iM113606b;
                }
            } else if (mode2 == 1073741824) {
                int iM113603a = this.f106480A.m113603a();
                if (iM113603a <= size) {
                    size = iM113603a;
                }
            } else {
                int iM113603a2 = this.f106480A.m113603a();
                int iM113606b2 = this.f106480A.m113606b();
                if (iM113603a2 <= size) {
                    size = iM113603a2;
                }
                if (iM113606b2 <= size2) {
                    size2 = iM113606b2;
                }
            }
        }
        setMeasuredDimension(size, size2);
        if (this.mCurrentState == 2 && this.f106509t) {
            start();
        }
    }

    @Override // com.ksyun.media.player.IMediaController.MediaPlayerControl
    public void pause() throws IllegalStateException {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.pause();
            this.mCurrentState = 4;
            IMediaController iMediaController = this.f106503n;
            if (iMediaController != null) {
                iMediaController.onPause();
            }
        }
    }

    public void prepareAsync() throws IllegalStateException {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.prepareAsync();
            this.mCurrentState = 1;
        }
    }

    public void release() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.release();
            this.f106504o = null;
            this.mCurrentState = 0;
        }
    }

    public void reset() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.reset();
            m113584d();
        }
    }

    public void selectTrack(int i11) {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.selectTrack(i11);
        }
    }

    public void setBufferSize(int i11) {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setBufferSize(i11);
        }
    }

    public void setBufferTimeMax(float f11) {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setBufferTimeMax(f11);
        }
    }

    public void setDecodeMode(KSYMediaPlayer.KSYDecodeMode kSYDecodeMode) {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setDecodeMode(kSYDecodeMode);
        }
    }

    public void setDeinterlaceMode(KSYMediaPlayer.KSYDeinterlaceMode kSYDeinterlaceMode) {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setDeinterlaceMode(kSYDeinterlaceMode);
        }
    }

    public void setLooping(boolean z11) {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setLooping(z11);
        }
    }

    public void setMediaController(IMediaController iMediaController) {
        IMediaController iMediaController2 = this.f106503n;
        if (iMediaController2 != null) {
            iMediaController2.hide();
        }
        this.f106503n = iMediaController;
        m113572a();
    }

    public void setMirror(boolean z11) {
        KSYMediaPlayer kSYMediaPlayer;
        if (this.f106513x || (kSYMediaPlayer = this.f106504o) == null) {
            return;
        }
        kSYMediaPlayer.setMirror(z11);
    }

    public void setOnAudioPCMAvailableListener(KSYMediaPlayer.OnAudioPCMListener onAudioPCMListener) {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setOnAudioPCMAvailableListener(onAudioPCMListener);
        }
    }

    public void setOnBufferingUpdateListener(IMediaPlayer.OnBufferingUpdateListener onBufferingUpdateListener) {
        this.f106487Q = onBufferingUpdateListener;
    }

    public void setOnCompletionListener(IMediaPlayer.OnCompletionListener onCompletionListener) {
        this.f106482L = onCompletionListener;
    }

    public void setOnErrorListener(IMediaPlayer.OnErrorListener onErrorListener) {
        this.f106484N = onErrorListener;
    }

    public void setOnInfoListener(IMediaPlayer.OnInfoListener onInfoListener) {
        this.f106486P = onInfoListener;
    }

    public void setOnLogEventListener(IMediaPlayer.OnLogEventListener onLogEventListener) {
        this.f106489S = onLogEventListener;
    }

    public void setOnMessageListener(IMediaPlayer.OnMessageListener onMessageListener) {
        this.f106490T = onMessageListener;
    }

    public void setOnPreparedListener(IMediaPlayer.OnPreparedListener onPreparedListener) {
        this.f106483M = onPreparedListener;
    }

    public void setOnSeekCompleteListener(IMediaPlayer.OnSeekCompleteListener onSeekCompleteListener) {
        this.f106485O = onSeekCompleteListener;
    }

    public void setOnVideoSizeChangedListener(IMediaPlayer.OnVideoSizeChangedListener onVideoSizeChangedListener) {
        this.f106488R = onVideoSizeChangedListener;
    }

    public void setPlayableRanges(long j11, long j12) {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setPlayableRanges(j11, j12);
        }
    }

    public void setPlayerMute(int i11) {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setPlayerMute(i11);
        }
    }

    public boolean setRotateDegree(int i11) {
        if (this.f106513x) {
            return false;
        }
        this.f106515z = i11;
        if (this.mCurrentState > 2) {
            this.f106480A.m113608b(i11);
        }
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer == null) {
            return true;
        }
        kSYMediaPlayer.setRotateDegree(i11);
        return true;
    }

    public void setScreenOnWhilePlaying(boolean z11) {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setScreenOnWhilePlaying(z11);
        }
    }

    public void setSpeed(float f11) {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setSpeed(f11);
        }
    }

    public void setTimeout(int i11, int i12) {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setTimeout(i11, i12);
        }
    }

    public void setVideoOffset(float f11, float f12) {
        KSYMediaPlayer kSYMediaPlayer;
        if (this.f106513x || (kSYMediaPlayer = this.f106504o) == null) {
            return;
        }
        kSYMediaPlayer.setVideoOffset(f11, f12);
    }

    public void setVideoRawDataListener(KSYMediaPlayer.OnVideoRawDataListener onVideoRawDataListener) {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setVideoRawDataListener(onVideoRawDataListener);
        }
    }

    public void setVideoRenderingState(int i11) {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setVideoRenderingState(i11);
        }
    }

    public void setVideoScalingMode(int i11) {
        this.f106514y = i11;
        C28251a c28251a = this.f106480A;
        if (c28251a != null) {
            c28251a.m113604a(i11);
        }
    }

    public void setVolume(float f11, float f12) {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setVolume(f11, f12);
        }
    }

    public void setWakeMode(Context context, int i11) {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setWakeMode(context, i11);
        }
    }

    public void shouldAutoPlay(boolean z11) {
        this.f106509t = z11;
    }

    public void softReset() {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.softReset();
            m113584d();
        }
    }

    @Override // com.ksyun.media.player.IMediaController.MediaPlayerControl
    public void start() throws IllegalStateException {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer == null || this.mCurrentState < 2) {
            return;
        }
        kSYMediaPlayer.start();
        this.mCurrentState = 3;
        IMediaController iMediaController = this.f106503n;
        if (iMediaController != null) {
            iMediaController.onStart();
        }
    }

    public void stop() throws IllegalStateException {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.stop();
        }
        this.mCurrentState = 7;
        this.f106510u = false;
        this.f106512w = false;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i11, int i12, int i13) {
        C28251a c28251a = this.f106480A;
        if (c28251a != null) {
            c28251a.getHolder().setFixedSize(i12, i13);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setDisplay(surfaceHolder);
            this.f106481B = surfaceHolder;
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setDisplay(null);
            this.f106481B = null;
        }
        IMediaController iMediaController = this.f106503n;
        if (iMediaController != null) {
            iMediaController.hide();
        }
    }

    /* renamed from: b */
    private void m113577b(Context context) {
        KSYMediaPlayer kSYMediaPlayerBuild = new KSYMediaPlayer.Builder(context).build();
        this.f106504o = kSYMediaPlayerBuild;
        kSYMediaPlayerBuild.setOnPreparedListener(this.f106494e);
        this.f106504o.setOnVideoSizeChangedListener(this.f106493d);
        this.f106504o.setOnCompletionListener(this.f106495f);
        this.f106504o.setOnErrorListener(this.f106496g);
        this.f106504o.setOnBufferingUpdateListener(this.f106497h);
        this.f106504o.setOnInfoListener(this.f106498i);
        this.f106504o.setOnSeekCompleteListener(this.f106499j);
        this.f106504o.setOnLogEventListener(this.f106500k);
        this.f106504o.setOnMessageListener(this.f106501l);
        this.f106504o.shouldAutoPlay(false);
    }

    /* renamed from: c */
    private void m113581c() {
        if (this.f106503n.isShowing()) {
            this.f106503n.hide();
        } else {
            this.f106503n.show();
        }
    }

    /* renamed from: d */
    private void m113584d() {
        this.f106491a = null;
        this.f106513x = false;
        this.f106514y = -1;
        this.f106515z = 0;
        this.f106492b = 0;
        this.f106508s = 0;
        this.f106507r = 0;
        this.f106506q = 0;
        this.f106505p = 0;
        this.f106512w = false;
        this.f106511v = false;
        this.f106510u = false;
        this.mCurrentState = 0;
        this.f106509t = true;
        C28251a c28251a = this.f106480A;
        if (c28251a != null) {
            c28251a.m113609c();
            this.f106480A.setVisibility(4);
        }
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.shouldAutoPlay(false);
            this.f106504o.setDisplay(this.f106481B);
        }
        IMediaController iMediaController = this.f106503n;
        if (iMediaController != null) {
            iMediaController.setEnabled(false);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (m113578b() && this.f106503n != null) {
            m113581c();
            return false;
        }
        return false;
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (m113578b() && this.f106503n != null) {
            m113581c();
            return false;
        }
        return false;
    }

    public void seekTo(long j11, boolean z11) throws IllegalStateException {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.seekTo(j11, z11);
        }
    }

    @TargetApi(14)
    public void setDataSource(Context context, Uri uri, Map<String, String> map) throws Throwable {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setDataSource(context, uri, map);
        }
    }

    public void setOption(int i11, String str, long j11) {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setOption(i11, str, j11);
        }
    }

    /* renamed from: a */
    private void m113573a(Context context) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        C28251a c28251a = new C28251a(context);
        this.f106480A = c28251a;
        c28251a.getHolder().addCallback(this);
        addView(this.f106480A, layoutParams);
        this.f106508s = 0;
        this.f106507r = 0;
        this.f106506q = 0;
        this.f106505p = 0;
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
    }

    public void setDataSource(String str) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setDataSource(str);
        }
    }

    public void setDataSource(String str, Map<String, String> map) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setDataSource(str, map);
        }
    }

    @TargetApi(13)
    public void setDataSource(FileDescriptor fileDescriptor) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setDataSource(fileDescriptor);
        }
    }

    public void reload(String str, boolean z11, KSYMediaPlayer.KSYReloadMode kSYReloadMode) throws IllegalStateException {
        C28251a c28251a;
        this.f106512w = false;
        this.f106511v = false;
        this.f106510u = false;
        this.f106492b = 0;
        this.mCurrentState = 5;
        if (z11 && (c28251a = this.f106480A) != null) {
            c28251a.setVisibility(4);
        }
        IMediaController iMediaController = this.f106503n;
        if (iMediaController != null) {
            iMediaController.setEnabled(false);
        }
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.reload(str, z11, kSYReloadMode);
        }
    }

    public void setDataSource(FileDescriptor fileDescriptor, long j11, long j12) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setDataSource(fileDescriptor, j11, j12);
        }
    }

    /* renamed from: a */
    private void m113572a() {
        IMediaController iMediaController;
        if (this.f106504o == null || (iMediaController = this.f106503n) == null) {
            return;
        }
        iMediaController.setMediaPlayer(this);
        this.f106503n.setAnchorView(getParent() instanceof View ? (View) getParent() : this);
        this.f106503n.setEnabled(false);
        this.f106503n.hide();
    }

    public void setDataSource(List<String> list, Map<String, String> map) throws IllegalStateException, IOException, IllegalArgumentException {
        KSYMediaPlayer kSYMediaPlayer = this.f106504o;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setDataSource(list, map);
        }
    }

    /* renamed from: b */
    private boolean m113578b() {
        return this.f106504o != null;
    }

    public KSYVideoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public KSYVideoView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f106502m = "KSYVideoView";
        this.f106509t = true;
        this.f106513x = false;
        this.f106514y = -1;
        this.f106515z = 0;
        this.mCurrentState = 0;
        this.f106493d = new IMediaPlayer.OnVideoSizeChangedListener() { // from class: com.ksyun.media.player.KSYVideoView.1
            @Override // com.ksyun.media.player.IMediaPlayer.OnVideoSizeChangedListener
            public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i112, int i12, int i13, int i14) {
                KSYVideoView.this.f106505p = iMediaPlayer.getVideoWidth();
                KSYVideoView.this.f106506q = iMediaPlayer.getVideoHeight();
                KSYVideoView.this.f106507r = i13;
                KSYVideoView.this.f106508s = i14;
                KSYVideoView kSYVideoView = KSYVideoView.this;
                if (kSYVideoView.mCurrentState == 3) {
                    kSYVideoView.f106480A.m113605a(KSYVideoView.this.f106505p, KSYVideoView.this.f106506q);
                    KSYVideoView.this.f106480A.m113607b(KSYVideoView.this.f106507r, KSYVideoView.this.f106508s);
                    KSYVideoView.this.requestLayout();
                }
                if (KSYVideoView.this.f106488R != null) {
                    KSYVideoView.this.f106488R.onVideoSizeChanged(iMediaPlayer, i112, i12, i13, i14);
                }
            }
        };
        this.f106494e = new IMediaPlayer.OnPreparedListener() { // from class: com.ksyun.media.player.KSYVideoView.2
            @Override // com.ksyun.media.player.IMediaPlayer.OnPreparedListener
            public void onPrepared(IMediaPlayer iMediaPlayer) {
                KSYVideoView.this.f106505p = iMediaPlayer.getVideoWidth();
                KSYVideoView.this.f106506q = iMediaPlayer.getVideoHeight();
                if (KSYVideoView.this.f106505p > 0 && KSYVideoView.this.f106506q > 0) {
                    KSYVideoView.this.f106480A.m113605a(KSYVideoView.this.f106505p, KSYVideoView.this.f106506q);
                }
                if (KSYVideoView.this.f106513x) {
                    KSYVideoView.this.f106515z = 0;
                    KSYVideoView.this.f106480A.m113608b(KSYVideoView.this.f106515z);
                } else if (KSYVideoView.this.f106480A != null) {
                    KSYVideoView.this.f106480A.m113608b(KSYVideoView.this.f106515z);
                }
                if (KSYVideoView.this.f106483M != null) {
                    KSYVideoView.this.f106483M.onPrepared(iMediaPlayer);
                }
                KSYVideoView kSYVideoView = KSYVideoView.this;
                kSYVideoView.mCurrentState = 2;
                if (kSYVideoView.f106480A != null && !KSYVideoView.this.f106480A.isShown()) {
                    KSYVideoView.this.f106480A.setVisibility(0);
                }
                KSYVideoView.this.f106480A.requestLayout();
                if (KSYVideoView.this.f106503n != null) {
                    KSYVideoView.this.f106503n.setEnabled(true);
                    if (KSYVideoView.this.f106509t) {
                        KSYVideoView.this.f106503n.onStart();
                    } else {
                        KSYVideoView.this.f106503n.onPause();
                    }
                }
            }
        };
        this.f106495f = new IMediaPlayer.OnCompletionListener() { // from class: com.ksyun.media.player.KSYVideoView.3
            @Override // com.ksyun.media.player.IMediaPlayer.OnCompletionListener
            public void onCompletion(IMediaPlayer iMediaPlayer) {
                KSYVideoView kSYVideoView = KSYVideoView.this;
                kSYVideoView.mCurrentState = 8;
                if (kSYVideoView.f106482L != null) {
                    KSYVideoView.this.f106482L.onCompletion(iMediaPlayer);
                }
                if (KSYVideoView.this.f106503n != null) {
                    KSYVideoView.this.f106503n.hide();
                }
            }
        };
        this.f106496g = new IMediaPlayer.OnErrorListener() { // from class: com.ksyun.media.player.KSYVideoView.4
            @Override // com.ksyun.media.player.IMediaPlayer.OnErrorListener
            public boolean onError(IMediaPlayer iMediaPlayer, int i112, int i12) {
                if (KSYVideoView.this.f106503n != null) {
                    KSYVideoView.this.f106503n.hide();
                }
                if (KSYVideoView.this.f106484N != null) {
                    KSYVideoView kSYVideoView = KSYVideoView.this;
                    kSYVideoView.mCurrentState = -1;
                    kSYVideoView.f106484N.onError(iMediaPlayer, i112, i12);
                }
                return true;
            }
        };
        this.f106497h = new IMediaPlayer.OnBufferingUpdateListener() { // from class: com.ksyun.media.player.KSYVideoView.5
            @Override // com.ksyun.media.player.IMediaPlayer.OnBufferingUpdateListener
            public void onBufferingUpdate(IMediaPlayer iMediaPlayer, int i112) {
                KSYVideoView kSYVideoView = KSYVideoView.this;
                kSYVideoView.f106492b = i112;
                if (kSYVideoView.f106487Q != null) {
                    KSYVideoView.this.f106487Q.onBufferingUpdate(iMediaPlayer, i112);
                }
            }
        };
        this.f106498i = new IMediaPlayer.OnInfoListener() { // from class: com.ksyun.media.player.KSYVideoView.6
            @Override // com.ksyun.media.player.IMediaPlayer.OnInfoListener
            public boolean onInfo(IMediaPlayer iMediaPlayer, int i112, int i12) throws IllegalStateException {
                switch (i112) {
                    case 10001:
                        KSYVideoView.this.setRotateDegree(i12);
                        break;
                    case IMediaPlayer.MEDIA_INFO_HARDWARE_DECODE /* 41000 */:
                        KSYVideoView.this.f106513x = true;
                        break;
                    case IMediaPlayer.MEDIA_INFO_SOFTWARE_DECODE /* 41001 */:
                        KSYVideoView.this.f106513x = false;
                        break;
                    case IMediaPlayer.MEDIA_INFO_RELOADED /* 50001 */:
                        KSYVideoView kSYVideoView = KSYVideoView.this;
                        kSYVideoView.f106492b = 0;
                        if (kSYVideoView.f106509t && KSYVideoView.this.f106504o != null) {
                            KSYVideoView.this.f106504o.start();
                        }
                        if (KSYVideoView.this.f106480A != null) {
                            KSYVideoView.this.f106480A.setVisibility(0);
                        }
                        if (KSYVideoView.this.f106503n != null) {
                            KSYVideoView.this.f106503n.setEnabled(true);
                            if (KSYVideoView.this.f106509t) {
                                KSYVideoView.this.f106503n.onStart();
                            } else {
                                KSYVideoView.this.f106503n.onPause();
                            }
                        }
                        if (KSYVideoView.this.f106509t) {
                            KSYVideoView.this.mCurrentState = 3;
                        } else {
                            KSYVideoView.this.mCurrentState = 6;
                        }
                        KSYVideoView kSYVideoView2 = KSYVideoView.this;
                        kSYVideoView2.setVideoScalingMode(kSYVideoView2.f106514y);
                        break;
                }
                if (KSYVideoView.this.f106486P != null) {
                    KSYVideoView.this.f106486P.onInfo(iMediaPlayer, i112, i12);
                }
                return true;
            }
        };
        this.f106499j = new IMediaPlayer.OnSeekCompleteListener() { // from class: com.ksyun.media.player.KSYVideoView.7
            @Override // com.ksyun.media.player.IMediaPlayer.OnSeekCompleteListener
            public void onSeekComplete(IMediaPlayer iMediaPlayer) {
                if (KSYVideoView.this.f106485O != null) {
                    KSYVideoView.this.f106485O.onSeekComplete(iMediaPlayer);
                }
            }
        };
        this.f106500k = new IMediaPlayer.OnLogEventListener() { // from class: com.ksyun.media.player.KSYVideoView.8
            @Override // com.ksyun.media.player.IMediaPlayer.OnLogEventListener
            public void onLogEvent(IMediaPlayer iMediaPlayer, String str) {
                if (KSYVideoView.this.f106489S != null) {
                    KSYVideoView.this.f106489S.onLogEvent(iMediaPlayer, str);
                }
            }
        };
        this.f106501l = new IMediaPlayer.OnMessageListener() { // from class: com.ksyun.media.player.KSYVideoView.9
            @Override // com.ksyun.media.player.IMediaPlayer.OnMessageListener
            public void onMessage(IMediaPlayer iMediaPlayer, Bundle bundle) {
                if (KSYVideoView.this.f106490T != null) {
                    KSYVideoView.this.f106490T.onMessage(iMediaPlayer, bundle);
                }
            }
        };
        m113573a(context);
        m113577b(context);
    }
}
