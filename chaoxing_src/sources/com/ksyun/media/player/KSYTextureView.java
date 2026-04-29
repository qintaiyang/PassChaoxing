package com.ksyun.media.player;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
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
@TargetApi(16)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class KSYTextureView extends FrameLayout implements TextureView.SurfaceTextureListener, IMediaController.MediaPlayerControl {

    /* renamed from: I */
    private static final int f106374I = -1;

    /* renamed from: J */
    private static final int f106375J = 0;

    /* renamed from: K */
    private static final int f106376K = 1;

    /* renamed from: L */
    private static final int f106377L = 2;

    /* renamed from: M */
    private static final int f106378M = 3;

    /* renamed from: N */
    private static final int f106379N = 4;

    /* renamed from: O */
    private static final int f106380O = 5;

    /* renamed from: P */
    private static final int f106381P = 6;

    /* renamed from: Q */
    private static final int f106382Q = 7;

    /* renamed from: c */
    protected static final int f106383c = 8;

    /* renamed from: A */
    private boolean f106384A;

    /* renamed from: B */
    private boolean f106385B;

    /* renamed from: C */
    private boolean f106386C;

    /* renamed from: D */
    private int f106387D;

    /* renamed from: E */
    private KSYMediaPlayer.KSYDecodeMode f106388E;

    /* renamed from: F */
    private boolean f106389F;

    /* renamed from: G */
    private String f106390G;

    /* renamed from: H */
    private long f106391H;

    /* renamed from: R */
    private IMediaPlayer.OnCompletionListener f106392R;

    /* renamed from: S */
    private IMediaPlayer.OnPreparedListener f106393S;

    /* renamed from: T */
    private IMediaPlayer.OnErrorListener f106394T;

    /* renamed from: U */
    private IMediaPlayer.OnSeekCompleteListener f106395U;

    /* renamed from: V */
    private IMediaPlayer.OnInfoListener f106396V;

    /* renamed from: W */
    private IMediaPlayer.OnBufferingUpdateListener f106397W;

    /* renamed from: a */
    protected MediaInfo f106398a;

    /* renamed from: aa */
    private IMediaPlayer.OnVideoSizeChangedListener f106399aa;

    /* renamed from: ab */
    private IMediaPlayer.OnLogEventListener f106400ab;

    /* renamed from: ac */
    private IMediaPlayer.OnMessageListener f106401ac;

    /* renamed from: ad */
    private IMediaPlayer.OnTimedTextListener f106402ad;

    /* renamed from: b */
    protected int f106403b;

    /* renamed from: d */
    IMediaPlayer.OnVideoSizeChangedListener f106404d;

    /* renamed from: e */
    IMediaPlayer.OnPreparedListener f106405e;

    /* renamed from: f */
    protected final IMediaPlayer.OnCompletionListener f106406f;

    /* renamed from: g */
    protected final IMediaPlayer.OnErrorListener f106407g;

    /* renamed from: h */
    protected final IMediaPlayer.OnBufferingUpdateListener f106408h;

    /* renamed from: i */
    protected final IMediaPlayer.OnInfoListener f106409i;

    /* renamed from: j */
    protected final IMediaPlayer.OnSeekCompleteListener f106410j;

    /* renamed from: k */
    protected final IMediaPlayer.OnLogEventListener f106411k;

    /* renamed from: l */
    protected final IMediaPlayer.OnMessageListener f106412l;

    /* renamed from: m */
    protected IMediaPlayer.OnTimedTextListener f106413m;
    public int mCurrentState;

    /* renamed from: n */
    private TextureViewSurfaceTextureListenerC28241a f106414n;

    /* renamed from: o */
    private IMediaController f106415o;

    /* renamed from: p */
    private KSYMediaPlayer f106416p;

    /* renamed from: q */
    private SurfaceTexture f106417q;

    /* renamed from: r */
    private int f106418r;

    /* renamed from: s */
    private int f106419s;

    /* renamed from: t */
    private int f106420t;

    /* renamed from: u */
    private int f106421u;

    /* renamed from: v */
    private int f106422v;

    /* renamed from: w */
    private boolean f106423w;

    /* renamed from: x */
    private boolean f106424x;

    /* renamed from: y */
    private boolean f106425y;

    /* renamed from: z */
    private boolean f106426z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.player.KSYTextureView$a */
    public class TextureViewSurfaceTextureListenerC28241a extends TextureView implements TextureView.SurfaceTextureListener {

        /* renamed from: b */
        public static final int f106437b = 1;

        /* renamed from: c */
        public static final int f106438c = 2;

        /* renamed from: d */
        public static final int f106439d = 3;

        /* renamed from: A */
        private float f106440A;

        /* renamed from: B */
        private float f106441B;

        /* renamed from: C */
        private float f106442C;

        /* renamed from: D */
        private float f106443D;

        /* renamed from: E */
        private float f106444E;

        /* renamed from: F */
        private float f106445F;

        /* renamed from: G */
        private int f106446G;

        /* renamed from: a */
        boolean f106447a;

        /* renamed from: f */
        private TextureView.SurfaceTextureListener f106449f;

        /* renamed from: g */
        private int f106450g;

        /* renamed from: h */
        private int f106451h;

        /* renamed from: i */
        private int f106452i;

        /* renamed from: j */
        private int f106453j;

        /* renamed from: k */
        private int f106454k;

        /* renamed from: l */
        private int f106455l;

        /* renamed from: m */
        private int f106456m;

        /* renamed from: n */
        private int f106457n;

        /* renamed from: o */
        private boolean f106458o;

        /* renamed from: p */
        private boolean f106459p;

        /* renamed from: q */
        private float f106460q;

        /* renamed from: r */
        private float f106461r;

        /* renamed from: s */
        private Matrix f106462s;

        /* renamed from: t */
        private int f106463t;

        /* renamed from: u */
        private int f106464u;

        /* renamed from: v */
        private float f106465v;

        /* renamed from: w */
        private float f106466w;

        /* renamed from: x */
        private float f106467x;

        /* renamed from: y */
        private float f106468y;

        /* renamed from: z */
        private float f106469z;

        public TextureViewSurfaceTextureListenerC28241a(Context context) {
            super(context);
            this.f106456m = 1;
            this.f106458o = false;
            this.f106447a = false;
            this.f106460q = 0.0f;
            this.f106461r = 0.0f;
            this.f106462s = new Matrix();
            this.f106443D = 1.0f;
            this.f106446G = 1;
            super.setSurfaceTextureListener(this);
        }

        /* JADX WARN: Removed duplicated region for block: B:30:0x007e  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x008b  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00af  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00d9  */
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void m113554c(int i11, int i12) {
            float f11;
            float f12;
            int i13;
            float f13;
            float f14;
            float f15;
            float f16;
            int i14;
            int i15;
            int i16 = this.f106450g;
            int i17 = this.f106451h;
            int i18 = this.f106463t;
            int i19 = this.f106464u;
            Matrix matrix = this.f106462s;
            int i21 = this.f106452i;
            int i22 = (i21 <= 0 || (i15 = this.f106453j) <= 0) ? i16 : (i16 * i21) / i15;
            float f17 = i22 / i18;
            float f18 = i17 / i19;
            if ((this.f106457n / 90) % 2 == 0) {
                i16 = i17;
                i17 = i22;
            } else if (i21 > 0 && (i14 = this.f106453j) > 0) {
                i16 = (i16 * i21) / i14;
            }
            float f19 = i18;
            float f21 = f19 / i17;
            float f22 = i19;
            float f23 = f22 / i16;
            this.f106445F = Math.min(f21, f23);
            int i23 = this.f106456m;
            float fMin = 1.0f;
            float f24 = 0.0f;
            if (i23 == 0) {
                if ((this.f106457n / 90) % 2 != 0) {
                    f17 = f22 / f19;
                    f18 = f19 / f22;
                } else {
                    f17 = 1.0f;
                    f18 = 1.0f;
                }
                this.f106445F = 1.0f;
                this.f106443D = 1.0f;
            } else {
                if (i23 == 1) {
                    fMin = Math.min(f21, f23);
                    f12 = this.f106460q;
                    f11 = this.f106461r;
                    this.f106443D = fMin;
                    if ((this.f106457n / 90) % 2 == 0) {
                        this.f106469z = f22 * f18 * fMin;
                        this.f106440A = f19 * f17 * fMin;
                    } else {
                        this.f106469z = f19 * f17 * fMin;
                        this.f106440A = f22 * f18 * fMin;
                    }
                    matrix.reset();
                    matrix.postScale(fMin * f17, fMin * f18);
                    matrix.postRotate(this.f106457n);
                    i13 = this.f106457n;
                    if (i13 == -270) {
                        if (i13 == -180) {
                            f24 = (this.f106469z + f19) / 2.0f;
                            f16 = this.f106440A;
                        } else if (i13 == -90) {
                            f24 = (f19 - this.f106469z) / 2.0f;
                            f16 = this.f106440A;
                        } else {
                            if (i13 != 0) {
                                f15 = 0.0f;
                                float f25 = f24 + ((f12 * f19) / 2.0f);
                                this.f106441B = f25;
                                float f26 = f15 - ((f11 * f22) / 2.0f);
                                this.f106442C = f26;
                                matrix.postTranslate(f25, f26);
                                this.f106454k = (int) (f19 * fMin * f17);
                                this.f106455l = (int) (f22 * fMin * f18);
                            }
                            f24 = (f19 - this.f106469z) / 2.0f;
                            f13 = this.f106440A;
                        }
                        f14 = f16 + f22;
                        f15 = f14 / 2.0f;
                        float f252 = f24 + ((f12 * f19) / 2.0f);
                        this.f106441B = f252;
                        float f262 = f15 - ((f11 * f22) / 2.0f);
                        this.f106442C = f262;
                        matrix.postTranslate(f252, f262);
                        this.f106454k = (int) (f19 * fMin * f17);
                        this.f106455l = (int) (f22 * fMin * f18);
                    }
                    f24 = (this.f106469z + f19) / 2.0f;
                    f13 = this.f106440A;
                    f14 = f22 - f13;
                    f15 = f14 / 2.0f;
                    float f2522 = f24 + ((f12 * f19) / 2.0f);
                    this.f106441B = f2522;
                    float f2622 = f15 - ((f11 * f22) / 2.0f);
                    this.f106442C = f2622;
                    matrix.postTranslate(f2522, f2622);
                    this.f106454k = (int) (f19 * fMin * f17);
                    this.f106455l = (int) (f22 * fMin * f18);
                }
                if (i23 == 2) {
                    fMin = Math.max(f21, f23);
                    this.f106443D = fMin;
                }
            }
            f12 = 0.0f;
            f11 = 0.0f;
            if ((this.f106457n / 90) % 2 == 0) {
            }
            matrix.reset();
            matrix.postScale(fMin * f17, fMin * f18);
            matrix.postRotate(this.f106457n);
            i13 = this.f106457n;
            if (i13 == -270) {
            }
            f14 = f22 - f13;
            f15 = f14 / 2.0f;
            float f25222 = f24 + ((f12 * f19) / 2.0f);
            this.f106441B = f25222;
            float f26222 = f15 - ((f11 * f22) / 2.0f);
            this.f106442C = f26222;
            matrix.postTranslate(f25222, f26222);
            this.f106454k = (int) (f19 * fMin * f17);
            this.f106455l = (int) (f22 * fMin * f18);
        }

        /* JADX WARN: Removed duplicated region for block: B:42:0x00c5 A[PHI: r1
  0x00c5: PHI (r1v16 float) = (r1v10 float), (r1v38 float) binds: [B:95:0x0145, B:41:0x00c3] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00cf A[PHI: r1
  0x00cf: PHI (r1v15 float) = (r1v10 float), (r1v38 float) binds: [B:98:0x014e, B:44:0x00cd] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:60:0x00f8 A[PHI: r1
  0x00f8: PHI (r1v26 float) = (r1v21 float), (r1v31 float) binds: [B:77:0x011e, B:59:0x00f6] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:63:0x00ff A[PHI: r1
  0x00ff: PHI (r1v25 float) = (r1v21 float), (r1v31 float) binds: [B:80:0x0124, B:62:0x00fd] A[DONT_GENERATE, DONT_INLINE]] */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void m113555d() {
            float f11;
            int i11;
            Matrix matrix = this.f106462s;
            int i12 = this.f106450g;
            int i13 = this.f106451h;
            if (this.f106458o) {
                this.f106465v = this.f106463t - this.f106465v;
            }
            int i14 = this.f106452i;
            if (i14 > 0 && (i11 = this.f106453j) > 0) {
                i12 = (i12 * i14) / i11;
            }
            int i15 = this.f106463t;
            float f12 = i12 / i15;
            int i16 = this.f106464u;
            float f13 = i13 / i16;
            if (this.f106456m == 0) {
                if ((this.f106457n / 90) % 2 != 0) {
                    f12 = i16 / i15;
                    f13 = i15 / i16;
                } else {
                    f12 = 1.0f;
                    f13 = 1.0f;
                }
            }
            matrix.reset();
            float f14 = this.f106443D;
            matrix.postScale(f14 * f12, f14 * f13);
            matrix.postRotate(this.f106457n);
            int i17 = this.f106463t;
            float f15 = this.f106443D;
            float f16 = i17 * f15 * f12;
            int i18 = this.f106464u;
            float f17 = i18 * f15 * f13;
            int i19 = this.f106457n;
            if ((i19 / 90) % 2 != 0) {
                f16 = i18 * f15 * f13;
                f17 = i17 * f15 * f12;
            }
            float f18 = this.f106441B;
            float f19 = this.f106444E;
            float f21 = (f18 * f19) + (this.f106465v * (1.0f - f19));
            float f22 = (this.f106442C * f19) + (this.f106466w * (1.0f - f19));
            if (i19 == -270) {
                if (f16 < i17) {
                    f21 = (i17 + f16) / 2.0f;
                } else if (f21 > f16) {
                    f21 = f16;
                } else if (f21 < i17) {
                    f21 = i17;
                }
                if (f17 >= i18) {
                    if (f22 <= 0.0f) {
                        if (f17 + f22 < i18) {
                        }
                    }
                }
                f11 = i18 - f17;
                f22 = f11 / 2.0f;
            } else if (i19 == -180) {
                if (f16 < i17) {
                    f21 = (i17 + f16) / 2.0f;
                } else if (f21 > f16) {
                    f21 = f16;
                } else if (f21 < i17) {
                    f21 = i17;
                }
                if (f17 >= i18) {
                    if (f22 <= f17) {
                        if (f22 < i18) {
                        }
                    }
                }
                f11 = i18 + f17;
                f22 = f11 / 2.0f;
            } else if (i19 == -90) {
                if (f16 < i17) {
                    f21 = (i17 - f16) / 2.0f;
                } else if (f21 > 0.0f) {
                    f21 = 0.0f;
                } else if (f16 + f21 < i17) {
                    f21 = i17 - f16;
                }
                if (f17 >= i18) {
                    if (f22 > f17) {
                        f22 = f17;
                    } else if (f22 < i18) {
                        f22 = i18;
                    }
                }
                f11 = i18 + f17;
                f22 = f11 / 2.0f;
            } else if (i19 == 0) {
                if (f16 < i17) {
                    f21 = (i17 - f16) / 2.0f;
                } else if (f21 > 0.0f) {
                    f21 = 0.0f;
                } else if (f16 + f21 < i17) {
                    f21 = i17 - f16;
                }
                if (f17 >= i18) {
                    if (f22 > 0.0f) {
                        f22 = 0.0f;
                    } else if (f17 + f22 < i18) {
                        f22 = i18 - f17;
                    }
                }
                f11 = i18 - f17;
                f22 = f11 / 2.0f;
            }
            matrix.postTranslate(f21, f22);
            this.f106441B = f21;
            this.f106442C = f22;
            this.f106469z = f16;
            this.f106440A = f17;
        }

        /* renamed from: a */
        public void m113562a(int i11, int i12) {
            this.f106450g = i11;
            this.f106451h = i12;
        }

        /* renamed from: b */
        public void m113567b(int i11, int i12) {
            this.f106452i = i11;
            this.f106453j = i12;
        }

        /* JADX WARN: Removed duplicated region for block: B:33:0x00ad A[ADDED_TO_REGION, REMOVE] */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00b0  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00ce A[ADDED_TO_REGION, REMOVE] */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00d1  */
        /* renamed from: e */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void m113557e() {
            float f11;
            float f12;
            float f13;
            float f14;
            float f15;
            float f16;
            float f17;
            int i11;
            float f18;
            float f19;
            int i12;
            float f21;
            float f22;
            int i13;
            Matrix matrix = this.f106462s;
            int i14 = this.f106450g;
            int i15 = this.f106451h;
            if (this.f106458o) {
                this.f106467x = -this.f106467x;
            }
            int i16 = this.f106452i;
            if (i16 > 0 && (i13 = this.f106453j) > 0) {
                i14 = (i14 * i16) / i13;
            }
            int i17 = this.f106463t;
            float f23 = i14 / i17;
            int i18 = this.f106464u;
            float f24 = i15 / i18;
            if (this.f106456m == 0) {
                if ((this.f106457n / 90) % 2 != 0) {
                    f23 = i18 / i17;
                    f24 = i17 / i18;
                } else {
                    f23 = 1.0f;
                    f24 = 1.0f;
                }
            }
            matrix.reset();
            float f25 = this.f106443D;
            matrix.postScale(f23 * f25, f25 * f24);
            matrix.postRotate(this.f106457n);
            int i19 = this.f106457n;
            if (i19 != -270) {
                if (i19 == -180) {
                    f11 = (this.f106463t + this.f106469z) / 2.0f;
                    f21 = this.f106464u;
                    f22 = this.f106440A;
                } else if (i19 == -90) {
                    f11 = (this.f106463t - this.f106469z) / 2.0f;
                    f21 = this.f106464u;
                    f22 = this.f106440A;
                } else {
                    if (i19 != 0) {
                        f11 = 0.0f;
                        f15 = 0.0f;
                        float f26 = this.f106441B;
                        float f27 = this.f106467x;
                        f16 = f26 + f27;
                        f17 = this.f106469z;
                        i11 = this.f106463t;
                        if (f16 > ((f17 - i11) / 2.0f) + f11 || f27 + f26 < f11 - ((f17 - i11) / 2.0f)) {
                            this.f106467x = 0.0f;
                        }
                        float f28 = this.f106442C;
                        float f29 = this.f106468y;
                        f18 = f28 + f29;
                        f19 = this.f106440A;
                        i12 = this.f106464u;
                        if (f18 > ((f19 - i12) / 2.0f) + f15 || f29 + f28 < f15 - ((f19 - i12) / 2.0f)) {
                            this.f106468y = 0.0f;
                        }
                        float f31 = f26 + this.f106467x;
                        float f32 = f28 + this.f106468y;
                        matrix.postTranslate(f31, f32);
                        this.f106441B = f31;
                        this.f106442C = f32;
                    }
                    f11 = (this.f106463t - this.f106469z) / 2.0f;
                    f12 = this.f106464u;
                    f13 = this.f106440A;
                }
                f14 = f21 + f22;
                f15 = f14 / 2.0f;
                float f262 = this.f106441B;
                float f272 = this.f106467x;
                f16 = f262 + f272;
                f17 = this.f106469z;
                i11 = this.f106463t;
                if (f16 > ((f17 - i11) / 2.0f) + f11) {
                    this.f106467x = 0.0f;
                } else {
                    this.f106467x = 0.0f;
                }
                float f282 = this.f106442C;
                float f292 = this.f106468y;
                f18 = f282 + f292;
                f19 = this.f106440A;
                i12 = this.f106464u;
                if (f18 > ((f19 - i12) / 2.0f) + f15) {
                    this.f106468y = 0.0f;
                } else {
                    this.f106468y = 0.0f;
                }
                float f312 = f262 + this.f106467x;
                float f322 = f282 + this.f106468y;
                matrix.postTranslate(f312, f322);
                this.f106441B = f312;
                this.f106442C = f322;
            }
            f11 = (this.f106463t + this.f106469z) / 2.0f;
            f12 = this.f106464u;
            f13 = this.f106440A;
            f14 = f12 - f13;
            f15 = f14 / 2.0f;
            float f2622 = this.f106441B;
            float f2722 = this.f106467x;
            f16 = f2622 + f2722;
            f17 = this.f106469z;
            i11 = this.f106463t;
            if (f16 > ((f17 - i11) / 2.0f) + f11) {
            }
            float f2822 = this.f106442C;
            float f2922 = this.f106468y;
            f18 = f2822 + f2922;
            f19 = this.f106440A;
            i12 = this.f106464u;
            if (f18 > ((f19 - i12) / 2.0f) + f15) {
            }
            float f3122 = f2622 + this.f106467x;
            float f3222 = f2822 + this.f106468y;
            matrix.postTranslate(f3122, f3222);
            this.f106441B = f3122;
            this.f106442C = f3222;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i11, int i12) {
            TextureView.SurfaceTextureListener surfaceTextureListener = this.f106449f;
            if (surfaceTextureListener != null) {
                surfaceTextureListener.onSurfaceTextureAvailable(surfaceTexture, i11, i12);
            }
            requestLayout();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            TextureView.SurfaceTextureListener surfaceTextureListener = this.f106449f;
            if (surfaceTextureListener != null) {
                return surfaceTextureListener.onSurfaceTextureDestroyed(surfaceTexture);
            }
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i11, int i12) {
            TextureView.SurfaceTextureListener surfaceTextureListener = this.f106449f;
            if (surfaceTextureListener != null) {
                surfaceTextureListener.onSurfaceTextureSizeChanged(surfaceTexture, i11, i12);
            }
            requestLayout();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            TextureView.SurfaceTextureListener surfaceTextureListener = this.f106449f;
            if (surfaceTextureListener != null) {
                surfaceTextureListener.onSurfaceTextureUpdated(surfaceTexture);
            }
        }

        @Override // android.view.TextureView
        public void setSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
            this.f106449f = surfaceTextureListener;
        }

        /* renamed from: a */
        public void m113563a(boolean z11) {
            this.f106458o = z11;
            setScaleX(z11 ? -1.0f : 1.0f);
        }

        /* renamed from: b */
        public void m113566b(int i11) {
            this.f106456m = i11;
            this.f106447a = false;
            this.f106446G = 1;
            requestLayout();
        }

        @Override // android.view.View
        public void onMeasure(int i11, int i12) {
            m113556d(i11, i12);
            setMeasuredDimension(i11, i12);
        }

        /* renamed from: a */
        public void m113561a(int i11) {
            this.f106457n = i11;
            this.f106446G = 1;
            requestLayout();
        }

        /* renamed from: b */
        public void m113568b(boolean z11) {
            this.f106459p = z11;
            this.f106446G = 1;
            requestLayout();
        }

        /* renamed from: a */
        public void m113560a(float f11, float f12, float f13) {
            if (f11 < 0.25d || f11 > 100.0f) {
                return;
            }
            if (this.f106456m == 1) {
                float f14 = this.f106460q;
                if (f14 > 0.0f || f14 < 0.0f) {
                    return;
                }
                float f15 = this.f106461r;
                if (f15 > 0.0f || f15 < 0.0f) {
                    return;
                }
            }
            this.f106444E = f11 / this.f106443D;
            this.f106443D = f11;
            this.f106465v = f12;
            this.f106466w = f13;
            this.f106446G = 2;
            m113555d();
            requestLayout();
        }

        /* renamed from: b */
        public void m113565b(float f11, float f12) {
            if (this.f106456m == 1) {
                float f13 = this.f106460q;
                if (f13 > 0.0f || f13 < 0.0f) {
                    return;
                }
                float f14 = this.f106461r;
                if (f14 > 0.0f || f14 < 0.0f) {
                    return;
                }
            }
            this.f106467x = f11;
            this.f106468y = f12;
            this.f106446G = 3;
            m113557e();
            requestLayout();
        }

        public TextureViewSurfaceTextureListenerC28241a(KSYTextureView kSYTextureView, Context context, AttributeSet attributeSet) {
            this(context, attributeSet, 0);
        }

        public TextureViewSurfaceTextureListenerC28241a(Context context, AttributeSet attributeSet, int i11) {
            super(context, attributeSet, i11);
            this.f106456m = 1;
            this.f106458o = false;
            this.f106447a = false;
            this.f106460q = 0.0f;
            this.f106461r = 0.0f;
            this.f106462s = new Matrix();
            this.f106443D = 1.0f;
            this.f106446G = 1;
            super.setSurfaceTextureListener(this);
        }

        /* renamed from: a */
        public float m113558a() {
            return this.f106443D;
        }

        /* renamed from: b */
        public int m113564b() {
            return this.f106454k;
        }

        /* renamed from: a */
        public void m113559a(float f11, float f12) {
            this.f106460q = f11;
            this.f106461r = f12;
            this.f106446G = 1;
            requestLayout();
        }

        /* renamed from: d */
        private void m113556d(int i11, int i12) {
            if (this.f106450g == 0 || this.f106451h == 0) {
                return;
            }
            int mode = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            int mode2 = View.MeasureSpec.getMode(i12);
            int size2 = View.MeasureSpec.getSize(i12);
            this.f106463t = size;
            this.f106464u = size2;
            if (this.f106446G == 1) {
                m113554c(mode, mode2);
            }
            setTransform(this.f106462s);
        }

        /* renamed from: c */
        public int m113569c() {
            return this.f106455l;
        }
    }

    public KSYTextureView(Context context) {
        super(context);
        this.f106417q = null;
        this.f106422v = 0;
        this.f106423w = false;
        this.f106424x = true;
        this.f106425y = false;
        this.f106386C = true;
        this.f106387D = 1;
        this.f106388E = KSYMediaPlayer.KSYDecodeMode.KSY_DECODE_MODE_SOFTWARE;
        this.f106389F = false;
        this.f106390G = null;
        this.f106391H = 0L;
        this.mCurrentState = 0;
        this.f106404d = new IMediaPlayer.OnVideoSizeChangedListener() { // from class: com.ksyun.media.player.KSYTextureView.1
            @Override // com.ksyun.media.player.IMediaPlayer.OnVideoSizeChangedListener
            public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i11, int i12, int i13, int i14) {
                KSYTextureView.this.f106418r = iMediaPlayer.getVideoWidth();
                KSYTextureView.this.f106419s = iMediaPlayer.getVideoHeight();
                KSYTextureView.this.f106420t = i13;
                KSYTextureView.this.f106421u = i14;
                KSYTextureView kSYTextureView = KSYTextureView.this;
                int i15 = kSYTextureView.mCurrentState;
                boolean z11 = i15 == 3 || i15 == 4;
                if (kSYTextureView.f106414n != null && z11) {
                    KSYTextureView.this.f106414n.m113562a(KSYTextureView.this.f106418r, KSYTextureView.this.f106419s);
                    KSYTextureView.this.f106414n.m113567b(KSYTextureView.this.f106420t, KSYTextureView.this.f106421u);
                    KSYTextureView kSYTextureView2 = KSYTextureView.this;
                    kSYTextureView2.setVideoScalingMode(kSYTextureView2.f106387D);
                }
                if (KSYTextureView.this.f106399aa != null) {
                    KSYTextureView.this.f106399aa.onVideoSizeChanged(iMediaPlayer, i11, i12, i13, i14);
                }
            }
        };
        this.f106405e = new IMediaPlayer.OnPreparedListener() { // from class: com.ksyun.media.player.KSYTextureView.3
            @Override // com.ksyun.media.player.IMediaPlayer.OnPreparedListener
            public void onPrepared(IMediaPlayer iMediaPlayer) {
                KSYTextureView kSYTextureView = KSYTextureView.this;
                kSYTextureView.f106426z = kSYTextureView.f106384A = kSYTextureView.f106385B = true;
                if (KSYTextureView.this.f106393S != null) {
                    KSYTextureView.this.f106393S.onPrepared(iMediaPlayer);
                }
                if (KSYTextureView.this.f106424x) {
                    KSYTextureView.this.mCurrentState = 3;
                } else {
                    KSYTextureView.this.mCurrentState = 2;
                }
                if (KSYTextureView.this.f106415o != null) {
                    KSYTextureView.this.f106415o.setEnabled(true);
                    if (KSYTextureView.this.f106424x) {
                        KSYTextureView.this.f106415o.onStart();
                    } else {
                        KSYTextureView.this.f106415o.onPause();
                    }
                }
            }
        };
        this.f106406f = new IMediaPlayer.OnCompletionListener() { // from class: com.ksyun.media.player.KSYTextureView.4
            @Override // com.ksyun.media.player.IMediaPlayer.OnCompletionListener
            public void onCompletion(IMediaPlayer iMediaPlayer) {
                if (KSYTextureView.this.f106392R != null) {
                    KSYTextureView.this.f106392R.onCompletion(iMediaPlayer);
                }
                KSYTextureView kSYTextureView = KSYTextureView.this;
                kSYTextureView.mCurrentState = 8;
                if (kSYTextureView.f106415o != null) {
                    KSYTextureView.this.f106415o.hide();
                }
            }
        };
        this.f106407g = new IMediaPlayer.OnErrorListener() { // from class: com.ksyun.media.player.KSYTextureView.5
            @Override // com.ksyun.media.player.IMediaPlayer.OnErrorListener
            public boolean onError(IMediaPlayer iMediaPlayer, int i11, int i12) {
                if (KSYTextureView.this.f106394T != null && KSYTextureView.this.f106394T.onError(iMediaPlayer, i11, i12)) {
                    return true;
                }
                KSYTextureView kSYTextureView = KSYTextureView.this;
                kSYTextureView.mCurrentState = -1;
                if (kSYTextureView.f106415o != null) {
                    KSYTextureView.this.f106415o.hide();
                }
                return true;
            }
        };
        this.f106408h = new IMediaPlayer.OnBufferingUpdateListener() { // from class: com.ksyun.media.player.KSYTextureView.6
            @Override // com.ksyun.media.player.IMediaPlayer.OnBufferingUpdateListener
            public void onBufferingUpdate(IMediaPlayer iMediaPlayer, int i11) {
                KSYTextureView kSYTextureView = KSYTextureView.this;
                kSYTextureView.f106403b = i11;
                if (kSYTextureView.f106397W != null) {
                    KSYTextureView.this.f106397W.onBufferingUpdate(iMediaPlayer, i11);
                }
            }
        };
        this.f106409i = new IMediaPlayer.OnInfoListener() { // from class: com.ksyun.media.player.KSYTextureView.7
            @Override // com.ksyun.media.player.IMediaPlayer.OnInfoListener
            public boolean onInfo(IMediaPlayer iMediaPlayer, int i11, int i12) throws IllegalStateException {
                if (i11 == 3) {
                    if (KSYTextureView.this.f106414n != null) {
                        KSYTextureView.this.f106414n.m113562a(KSYTextureView.this.f106418r, KSYTextureView.this.f106419s);
                        KSYTextureView.this.f106414n.m113567b(KSYTextureView.this.f106420t, KSYTextureView.this.f106421u);
                    }
                    KSYTextureView kSYTextureView = KSYTextureView.this;
                    kSYTextureView.setVideoScalingMode(kSYTextureView.f106387D);
                    KSYTextureView.this.f106414n.setVisibility(0);
                } else if (i11 == 10001) {
                    if (KSYTextureView.this.f106416p != null && !KSYTextureView.this.f106386C) {
                        KSYTextureView.this.f106416p.setRotateDegree(0);
                    }
                    KSYTextureView kSYTextureView2 = KSYTextureView.this;
                    if (kSYTextureView2.mCurrentState == 5) {
                        kSYTextureView2.setRotateDegree(kSYTextureView2.f106422v);
                    } else {
                        kSYTextureView2.setRotateDegree(i12);
                    }
                } else if (i11 != 50001) {
                    switch (i11) {
                        case IMediaPlayer.MEDIA_INFO_HARDWARE_DECODE /* 41000 */:
                            KSYTextureView.this.f106386C = true;
                            break;
                        case IMediaPlayer.MEDIA_INFO_SOFTWARE_DECODE /* 41001 */:
                            KSYTextureView.this.f106386C = false;
                            if (!TextUtils.isEmpty(KSYTextureView.this.f106390G) && KSYTextureView.this.f106388E != KSYMediaPlayer.KSYDecodeMode.KSY_DECODE_MODE_SOFTWARE && !KSYTextureView.this.f106389F && KSYTextureView.this.f106416p != null) {
                                KSYTextureView.this.f106389F = true;
                                KSYTextureView kSYTextureView3 = KSYTextureView.this;
                                kSYTextureView3.f106391H = kSYTextureView3.f106416p.getCurrentPosition();
                                KSYTextureView.this.f106416p.setDecodeMode(KSYMediaPlayer.KSYDecodeMode.KSY_DECODE_MODE_AUTO);
                                KSYTextureView.this.f106416p.reload(KSYTextureView.this.f106390G, true);
                                break;
                            }
                            break;
                    }
                } else {
                    KSYTextureView.this.f106414n.setVisibility(4);
                    KSYTextureView kSYTextureView4 = KSYTextureView.this;
                    kSYTextureView4.f106426z = kSYTextureView4.f106384A = kSYTextureView4.f106385B = true;
                    KSYTextureView kSYTextureView5 = KSYTextureView.this;
                    kSYTextureView5.f106403b = 0;
                    if (kSYTextureView5.f106424x) {
                        KSYTextureView.this.mCurrentState = 3;
                    } else {
                        KSYTextureView.this.mCurrentState = 6;
                    }
                    if (KSYTextureView.this.f106415o != null) {
                        KSYTextureView.this.f106415o.setEnabled(true);
                        if (KSYTextureView.this.f106424x) {
                            KSYTextureView.this.f106415o.onStart();
                        } else {
                            KSYTextureView.this.f106415o.onPause();
                        }
                    }
                    if (KSYTextureView.this.f106389F && KSYTextureView.this.f106416p != null && KSYTextureView.this.f106391H > 0) {
                        KSYTextureView.this.f106416p.seekTo(KSYTextureView.this.f106391H, true);
                    }
                }
                if (KSYTextureView.this.f106396V != null) {
                    KSYTextureView.this.f106396V.onInfo(iMediaPlayer, i11, i12);
                }
                return true;
            }
        };
        this.f106410j = new IMediaPlayer.OnSeekCompleteListener() { // from class: com.ksyun.media.player.KSYTextureView.8
            @Override // com.ksyun.media.player.IMediaPlayer.OnSeekCompleteListener
            public void onSeekComplete(IMediaPlayer iMediaPlayer) {
                if (KSYTextureView.this.f106395U != null) {
                    KSYTextureView.this.f106395U.onSeekComplete(iMediaPlayer);
                }
            }
        };
        this.f106411k = new IMediaPlayer.OnLogEventListener() { // from class: com.ksyun.media.player.KSYTextureView.9
            @Override // com.ksyun.media.player.IMediaPlayer.OnLogEventListener
            public void onLogEvent(IMediaPlayer iMediaPlayer, String str) {
                if (KSYTextureView.this.f106400ab != null) {
                    KSYTextureView.this.f106400ab.onLogEvent(iMediaPlayer, str);
                }
            }
        };
        this.f106412l = new IMediaPlayer.OnMessageListener() { // from class: com.ksyun.media.player.KSYTextureView.10
            @Override // com.ksyun.media.player.IMediaPlayer.OnMessageListener
            public void onMessage(IMediaPlayer iMediaPlayer, Bundle bundle) {
                if (KSYTextureView.this.f106401ac != null) {
                    KSYTextureView.this.f106401ac.onMessage(iMediaPlayer, bundle);
                }
            }
        };
        this.f106413m = new IMediaPlayer.OnTimedTextListener() { // from class: com.ksyun.media.player.KSYTextureView.2
            @Override // com.ksyun.media.player.IMediaPlayer.OnTimedTextListener
            public void onTimedText(IMediaPlayer iMediaPlayer, String str) {
                if (KSYTextureView.this.f106402ad != null) {
                    KSYTextureView.this.f106402ad.onTimedText(iMediaPlayer, str);
                }
            }
        };
        m113517a(context);
        m113521b(context);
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
        if (m113522b() && z11 && this.f106415o != null) {
            if (i11 == 79 || i11 == 85) {
                if (this.f106416p.isPlaying()) {
                    pause();
                    this.f106415o.show();
                } else {
                    start();
                    this.f106415o.hide();
                }
                return true;
            }
            if (i11 == 126) {
                if (!this.f106416p.isPlaying()) {
                    start();
                    this.f106415o.hide();
                }
                return true;
            }
            if (i11 == 86 || i11 == 127) {
                if (this.f106416p.isPlaying()) {
                    pause();
                    this.f106415o.show();
                }
                return true;
            }
            m113526c();
        }
        return super.onKeyDown(i11, keyEvent);
    }

    public void reload(String str, boolean z11) throws IllegalStateException {
        this.f106425y = false;
        this.f106385B = false;
        this.f106384A = false;
        this.f106426z = false;
        this.f106423w = false;
        this.f106403b = 0;
        this.mCurrentState = 5;
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.reload(str, z11);
        }
        IMediaController iMediaController = this.f106415o;
        if (iMediaController != null) {
            iMediaController.setEnabled(false);
        }
    }

    @Override // com.ksyun.media.player.IMediaController.MediaPlayerControl
    public void seekTo(long j11) throws IllegalStateException {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.seekTo(j11);
        }
    }

    public void setDataSource(Context context, Uri uri) throws Throwable {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setDataSource(context, uri);
        }
    }

    public void setOption(int i11, String str, String str2) {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setOption(i11, str, str2);
        }
    }

    @Override // android.view.View
    public void setRotation(float f11) {
        setRotateDegree((int) f11);
    }

    public void addTimedTextSource(String str) {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.addTimedTextSource(str);
        }
    }

    public void addVideoRawBuffer(byte[] bArr) {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.addVideoRawBuffer(bArr);
        }
    }

    public int bufferEmptyCount() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.bufferEmptyCount();
        }
        return 0;
    }

    public float bufferEmptyDuration() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.bufferEmptyDuration();
        }
        return 0.0f;
    }

    public void deselectTrack(int i11) {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.deselectTrack(i11);
        }
    }

    public long getAudioCachedBytes() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getAudioCachedBytes();
        }
        return 0L;
    }

    public long getAudioCachedDuration() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getAudioCachedDuration();
        }
        return 0L;
    }

    public long getAudioCachedPackets() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getAudioCachedPackets();
        }
        return 0L;
    }

    public int getAudioSessionId() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getAudioSessionId();
        }
        return -1;
    }

    @Override // com.ksyun.media.player.IMediaController.MediaPlayerControl
    public int getBufferPercentage() {
        if (this.f106416p != null) {
            return this.f106403b;
        }
        return 0;
    }

    public float getBufferTimeMax() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getBufferTimeMax();
        }
        return 0.0f;
    }

    public String getClientIP() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer == null) {
            return "N/A";
        }
        kSYMediaPlayer.getClientIP();
        return "N/A";
    }

    @Override // com.ksyun.media.player.IMediaController.MediaPlayerControl
    public long getCurrentPosition() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getCurrentPosition();
        }
        return 0L;
    }

    public long getCurrentPts() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getCurrentPts();
        }
        return 0L;
    }

    public String getDataSource() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getDataSource();
        }
        return null;
    }

    public long getDecodedDataSize() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getDecodedDataSize();
        }
        return 0L;
    }

    public long getDownloadDataSize() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getDownloadDataSize();
        }
        return 0L;
    }

    @Override // com.ksyun.media.player.IMediaController.MediaPlayerControl
    public long getDuration() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getDuration();
        }
        return 0L;
    }

    public String getLocalDnsIP() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer == null) {
            return "N/A";
        }
        kSYMediaPlayer.getLocalDnsIP();
        return "N/A";
    }

    public MediaInfo getMediaInfo() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer == null) {
            this.f106398a = null;
            return null;
        }
        if (this.f106398a == null) {
            this.f106398a = kSYMediaPlayer.getMediaInfo();
        }
        return this.f106398a;
    }

    public Bundle getMediaMeta() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getMediaMeta();
        }
        return null;
    }

    public KSYMediaPlayer getMediaPlayer() {
        return this.f106416p;
    }

    public Bitmap getScreenShot() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            return m113514a(kSYMediaPlayer);
        }
        return null;
    }

    public int getSelectedTrack(int i11) {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getSelectedTrack(i11);
        }
        return 0;
    }

    public String getServerAddress() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        return kSYMediaPlayer != null ? kSYMediaPlayer.getServerAddress() : "N/A";
    }

    public float getSpeed() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getSpeed();
        }
        return 1.0f;
    }

    public KSYQosInfo getStreamQosInfo() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getStreamQosInfo();
        }
        return null;
    }

    public long getStreamStartTime() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getStreamStartTime();
        }
        return 0L;
    }

    public KSYTrackInfo[] getTrackInfo() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getTrackInfo();
        }
        return null;
    }

    public String getVersion() {
        return this.f106416p != null ? KSYMediaPlayer.getVersion() : "N/A";
    }

    public long getVideoCachedBytes() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getVideoCachedBytes();
        }
        return 0L;
    }

    public long getVideoCachedDuration() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getVideoCachedDuration();
        }
        return 0L;
    }

    public long getVideoCachedPackets() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getVideoCachedPackets();
        }
        return 0L;
    }

    public float getVideoDecodeFramesPerSecond() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getVideoDecodeFramesPerSecond();
        }
        return 0.0f;
    }

    public int getVideoDecoder() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getVideoDecoder();
        }
        return 0;
    }

    public int getVideoHeight() {
        return this.f106419s;
    }

    public float getVideoOutputFramesPerSecond() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getVideoOutputFramesPerSecond();
        }
        return 0.0f;
    }

    public int getVideoSarDen() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getVideoSarDen();
        }
        return 0;
    }

    public int getVideoSarNum() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.getVideoSarNum();
        }
        return 0;
    }

    public float getVideoScaleRatio() {
        TextureViewSurfaceTextureListenerC28241a textureViewSurfaceTextureListenerC28241a = this.f106414n;
        if (textureViewSurfaceTextureListenerC28241a != null) {
            return textureViewSurfaceTextureListenerC28241a.m113558a();
        }
        return 1.0f;
    }

    public int getVideoWidth() {
        return this.f106418r;
    }

    public boolean isComeBackFromShare() {
        return this.f106425y;
    }

    public boolean isLooping() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.isLooping();
        }
        return false;
    }

    public boolean isPlayable() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.isPlayable();
        }
        return false;
    }

    @Override // com.ksyun.media.player.IMediaController.MediaPlayerControl
    public boolean isPlaying() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            return kSYMediaPlayer.isPlaying();
        }
        return false;
    }

    public void moveVideo(float f11, float f12) {
        TextureViewSurfaceTextureListenerC28241a textureViewSurfaceTextureListenerC28241a = this.f106414n;
        if (textureViewSurfaceTextureListenerC28241a != null) {
            textureViewSurfaceTextureListenerC28241a.m113565b(f11, f12);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        if (this.f106418r == 0 || this.f106419s == 0) {
            super.onMeasure(i11, i12);
            return;
        }
        if (this.f106414n == null) {
            super.onMeasure(i11, i12);
            return;
        }
        measureChildren(i11, i12);
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (mode == 1073741824) {
                int iM113569c = this.f106414n.m113569c();
                if ((this.f106422v / 90) % 2 != 0) {
                    iM113569c = this.f106414n.m113564b();
                }
                if (iM113569c <= size2) {
                    size2 = iM113569c;
                }
            } else if (mode2 == 1073741824) {
                int iM113564b = this.f106414n.m113564b();
                if ((this.f106422v / 90) % 2 != 0) {
                    iM113564b = this.f106414n.m113569c();
                }
                if (iM113564b <= size) {
                    size = iM113564b;
                }
            } else {
                int iM113564b2 = this.f106414n.m113564b();
                int iM113569c2 = this.f106414n.m113569c();
                if ((this.f106422v / 90) % 2 != 0) {
                    iM113569c2 = this.f106414n.m113564b();
                    iM113564b2 = this.f106414n.m113569c();
                }
                if (iM113564b2 <= size) {
                    size = iM113564b2;
                }
                if (iM113569c2 <= size2) {
                    size2 = iM113569c2;
                }
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i11, int i12) {
        if (this.f106417q != null && isComeBackFromShare()) {
            this.f106417q.release();
            this.f106417q = surfaceTexture;
        }
        if (this.f106417q == null) {
            this.f106417q = surfaceTexture;
        }
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setSurface(new Surface(this.f106417q));
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        IMediaController iMediaController = this.f106415o;
        if (iMediaController != null) {
            iMediaController.hide();
        }
        return this.f106417q == null;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i11, int i12) {
        TextureViewSurfaceTextureListenerC28241a textureViewSurfaceTextureListenerC28241a = this.f106414n;
        if (textureViewSurfaceTextureListenerC28241a != null) {
            textureViewSurfaceTextureListenerC28241a.m113566b(this.f106387D);
        }
    }

    @Override // com.ksyun.media.player.IMediaController.MediaPlayerControl
    public void pause() throws IllegalStateException {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.pause();
        }
        this.f106423w = true;
        this.mCurrentState = 4;
        IMediaController iMediaController = this.f106415o;
        if (iMediaController != null) {
            iMediaController.onPause();
        }
    }

    public void prepareAsync() throws IllegalStateException {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.prepareAsync();
            this.mCurrentState = 1;
        }
    }

    public void release() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.release();
            this.f106416p = null;
        }
        this.mCurrentState = 0;
        this.f106417q = null;
    }

    public void reset() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.reset();
            m113530d();
        }
    }

    public void runInBackground(boolean z11) throws IllegalStateException {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null && !this.f106423w && !z11) {
            kSYMediaPlayer.pause();
        }
        TextureViewSurfaceTextureListenerC28241a textureViewSurfaceTextureListenerC28241a = this.f106414n;
        if (textureViewSurfaceTextureListenerC28241a != null) {
            textureViewSurfaceTextureListenerC28241a.setVisibility(4);
        }
    }

    public void runInForeground() {
        SurfaceTexture surfaceTexture;
        TextureViewSurfaceTextureListenerC28241a textureViewSurfaceTextureListenerC28241a = this.f106414n;
        if (textureViewSurfaceTextureListenerC28241a != null && !textureViewSurfaceTextureListenerC28241a.isAvailable() && (surfaceTexture = this.f106417q) != null) {
            this.f106414n.setSurfaceTexture(surfaceTexture);
        }
        setComeBackFromShare(false);
        TextureViewSurfaceTextureListenerC28241a textureViewSurfaceTextureListenerC28241a2 = this.f106414n;
        if (textureViewSurfaceTextureListenerC28241a2 != null) {
            textureViewSurfaceTextureListenerC28241a2.setVisibility(0);
        }
    }

    public void selectTrack(int i11) {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.selectTrack(i11);
        }
    }

    public void setBufferSize(int i11) {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setBufferSize(i11);
        }
    }

    public void setBufferTimeMax(float f11) {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setBufferTimeMax(f11);
        }
    }

    public void setComeBackFromShare(boolean z11) {
        this.f106425y = z11;
    }

    public void setDecodeMode(KSYMediaPlayer.KSYDecodeMode kSYDecodeMode) {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setDecodeMode(kSYDecodeMode);
            this.f106388E = kSYDecodeMode;
        }
    }

    public void setDeinterlaceMode(KSYMediaPlayer.KSYDeinterlaceMode kSYDeinterlaceMode) {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setDeinterlaceMode(kSYDeinterlaceMode);
        }
    }

    public void setLooping(boolean z11) {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setLooping(z11);
        }
    }

    public void setMediaController(IMediaController iMediaController) {
        IMediaController iMediaController2 = this.f106415o;
        if (iMediaController2 != null) {
            iMediaController2.hide();
        }
        this.f106415o = iMediaController;
        m113516a();
    }

    public void setMirror(boolean z11) {
        TextureViewSurfaceTextureListenerC28241a textureViewSurfaceTextureListenerC28241a = this.f106414n;
        if (textureViewSurfaceTextureListenerC28241a != null) {
            textureViewSurfaceTextureListenerC28241a.m113563a(z11);
        }
    }

    public void setOnAudioPCMAvailableListener(KSYMediaPlayer.OnAudioPCMListener onAudioPCMListener) {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setOnAudioPCMAvailableListener(onAudioPCMListener);
        }
    }

    public void setOnBufferingUpdateListener(IMediaPlayer.OnBufferingUpdateListener onBufferingUpdateListener) {
        this.f106397W = onBufferingUpdateListener;
    }

    public void setOnCompletionListener(IMediaPlayer.OnCompletionListener onCompletionListener) {
        this.f106392R = onCompletionListener;
    }

    public void setOnErrorListener(IMediaPlayer.OnErrorListener onErrorListener) {
        this.f106394T = onErrorListener;
    }

    public void setOnInfoListener(IMediaPlayer.OnInfoListener onInfoListener) {
        this.f106396V = onInfoListener;
    }

    public void setOnLogEventListener(IMediaPlayer.OnLogEventListener onLogEventListener) {
        this.f106400ab = onLogEventListener;
    }

    public void setOnMessageListener(IMediaPlayer.OnMessageListener onMessageListener) {
        this.f106401ac = onMessageListener;
    }

    public void setOnPreparedListener(IMediaPlayer.OnPreparedListener onPreparedListener) {
        this.f106393S = onPreparedListener;
    }

    public void setOnSeekCompleteListener(IMediaPlayer.OnSeekCompleteListener onSeekCompleteListener) {
        this.f106395U = onSeekCompleteListener;
    }

    public void setOnTimedTextListener(IMediaPlayer.OnTimedTextListener onTimedTextListener) {
        this.f106402ad = onTimedTextListener;
    }

    public void setOnVideoSizeChangedListener(IMediaPlayer.OnVideoSizeChangedListener onVideoSizeChangedListener) {
        this.f106399aa = onVideoSizeChangedListener;
    }

    public void setPlayableRanges(long j11, long j12) {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setPlayableRanges(j11, j12);
        }
    }

    public void setPlayerMute(int i11) {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setPlayerMute(i11);
        }
    }

    public boolean setRotateDegree(int i11) {
        if (i11 % 90 != 0) {
            return false;
        }
        this.f106422v = i11;
        TextureViewSurfaceTextureListenerC28241a textureViewSurfaceTextureListenerC28241a = this.f106414n;
        if (textureViewSurfaceTextureListenerC28241a == null) {
            return true;
        }
        textureViewSurfaceTextureListenerC28241a.m113561a(-i11);
        return true;
    }

    public void setScreenOnWhilePlaying(boolean z11) {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setScreenOnWhilePlaying(z11);
        }
    }

    public void setSpeed(float f11) {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setSpeed(f11);
        }
    }

    public void setTimeout(int i11, int i12) {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setTimeout(i11, i12);
        }
    }

    public void setVideoOffset(float f11, float f12) {
        TextureViewSurfaceTextureListenerC28241a textureViewSurfaceTextureListenerC28241a = this.f106414n;
        if (textureViewSurfaceTextureListenerC28241a != null) {
            textureViewSurfaceTextureListenerC28241a.m113559a(f11, f12);
        }
    }

    public void setVideoRawDataListener(KSYMediaPlayer.OnVideoRawDataListener onVideoRawDataListener) {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setVideoRawDataListener(onVideoRawDataListener);
        }
    }

    public void setVideoRenderingState(int i11) {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setVideoRenderingState(i11);
        }
    }

    public void setVideoScaleRatio(float f11, float f12, float f13) {
        TextureViewSurfaceTextureListenerC28241a textureViewSurfaceTextureListenerC28241a = this.f106414n;
        if (textureViewSurfaceTextureListenerC28241a == null || f11 < 0.25f || f11 > 100.0f) {
            return;
        }
        textureViewSurfaceTextureListenerC28241a.m113560a(f11, f12, f13);
    }

    public void setVideoScalingMode(int i11) {
        TextureViewSurfaceTextureListenerC28241a textureViewSurfaceTextureListenerC28241a = this.f106414n;
        if (textureViewSurfaceTextureListenerC28241a != null) {
            this.f106387D = i11;
            textureViewSurfaceTextureListenerC28241a.m113566b(i11);
        }
    }

    public void setVolume(float f11, float f12) {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setVolume(f11, f12);
        }
    }

    public void setWakeMode(Context context, int i11) {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setWakeMode(context, i11);
        }
    }

    public void shouldAutoPlay(boolean z11) {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.shouldAutoPlay(z11);
            this.f106424x = z11;
        }
    }

    public void softReset() {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.softReset();
            m113530d();
        }
    }

    @Override // com.ksyun.media.player.IMediaController.MediaPlayerControl
    public void start() throws IllegalStateException {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.start();
        }
        this.f106423w = false;
        this.mCurrentState = 3;
        IMediaController iMediaController = this.f106415o;
        if (iMediaController != null) {
            iMediaController.onStart();
        }
    }

    public void stop() throws IllegalStateException {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.stop();
        }
        this.mCurrentState = 7;
        this.f106423w = false;
        this.f106426z = false;
        this.f106385B = false;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        TextureViewSurfaceTextureListenerC28241a textureViewSurfaceTextureListenerC28241a;
        super.onConfigurationChanged(configuration);
        if (getResources().getConfiguration().orientation == 2) {
            TextureViewSurfaceTextureListenerC28241a textureViewSurfaceTextureListenerC28241a2 = this.f106414n;
            if (textureViewSurfaceTextureListenerC28241a2 != null) {
                textureViewSurfaceTextureListenerC28241a2.m113568b(false);
                return;
            }
            return;
        }
        if (getResources().getConfiguration().orientation == 1 && (textureViewSurfaceTextureListenerC28241a = this.f106414n) != null) {
            textureViewSurfaceTextureListenerC28241a.m113568b(true);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (m113522b() && this.f106415o != null) {
            m113526c();
            return false;
        }
        return false;
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (m113522b() && this.f106415o != null) {
            m113526c();
            return false;
        }
        return false;
    }

    public void seekTo(long j11, boolean z11) throws IllegalStateException {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.seekTo(j11, z11);
        }
    }

    @TargetApi(14)
    public void setDataSource(Context context, Uri uri, Map<String, String> map) throws Throwable {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setDataSource(context, uri, map);
        }
    }

    public void setOption(int i11, String str, long j11) {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setOption(i11, str, j11);
        }
    }

    /* renamed from: b */
    private void m113521b(Context context) {
        KSYMediaPlayer kSYMediaPlayerBuild = new KSYMediaPlayer.Builder(context).build();
        this.f106416p = kSYMediaPlayerBuild;
        kSYMediaPlayerBuild.setOnPreparedListener(this.f106405e);
        this.f106416p.setOnVideoSizeChangedListener(this.f106404d);
        this.f106416p.setOnCompletionListener(this.f106406f);
        this.f106416p.setOnErrorListener(this.f106407g);
        this.f106416p.setOnBufferingUpdateListener(this.f106408h);
        this.f106416p.setOnInfoListener(this.f106409i);
        this.f106416p.setOnSeekCompleteListener(this.f106410j);
        this.f106416p.setOnLogEventListener(this.f106411k);
        this.f106416p.setOnMessageListener(this.f106412l);
        this.f106416p.setOnTimedTextListener(this.f106413m);
    }

    /* renamed from: c */
    private void m113526c() {
        if (this.f106415o.isShowing()) {
            this.f106415o.hide();
        } else {
            this.f106415o.show();
        }
    }

    /* renamed from: d */
    private void m113530d() {
        KSYMediaPlayer kSYMediaPlayer;
        this.f106422v = 0;
        this.f106398a = null;
        this.f106423w = false;
        this.f106425y = false;
        this.f106387D = 1;
        this.f106421u = 0;
        this.f106420t = 0;
        this.f106419s = 0;
        this.f106418r = 0;
        this.f106385B = false;
        this.f106384A = false;
        this.f106426z = false;
        this.f106424x = true;
        this.mCurrentState = 0;
        TextureViewSurfaceTextureListenerC28241a textureViewSurfaceTextureListenerC28241a = this.f106414n;
        if (textureViewSurfaceTextureListenerC28241a != null) {
            textureViewSurfaceTextureListenerC28241a.m113559a(0.0f, 0.0f);
            this.f106414n.m113562a(0, 0);
            this.f106414n.m113567b(0, 0);
        }
        if (this.f106417q != null && (kSYMediaPlayer = this.f106416p) != null) {
            kSYMediaPlayer.setSurface(new Surface(this.f106417q));
        }
        IMediaController iMediaController = this.f106415o;
        if (iMediaController != null) {
            iMediaController.setEnabled(false);
        }
    }

    /* renamed from: a */
    private void m113517a(Context context) {
        TextureViewSurfaceTextureListenerC28241a textureViewSurfaceTextureListenerC28241a;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        TextureViewSurfaceTextureListenerC28241a textureViewSurfaceTextureListenerC28241a2 = new TextureViewSurfaceTextureListenerC28241a(context);
        this.f106414n = textureViewSurfaceTextureListenerC28241a2;
        textureViewSurfaceTextureListenerC28241a2.setLayoutParams(layoutParams);
        this.f106414n.setSurfaceTextureListener(this);
        addView(this.f106414n);
        if (getResources().getConfiguration().orientation == 2) {
            TextureViewSurfaceTextureListenerC28241a textureViewSurfaceTextureListenerC28241a3 = this.f106414n;
            if (textureViewSurfaceTextureListenerC28241a3 != null) {
                textureViewSurfaceTextureListenerC28241a3.m113568b(false);
            }
        } else if (getResources().getConfiguration().orientation == 1 && (textureViewSurfaceTextureListenerC28241a = this.f106414n) != null) {
            textureViewSurfaceTextureListenerC28241a.m113568b(true);
        }
        this.f106421u = 0;
        this.f106420t = 0;
        this.f106419s = 0;
        this.f106418r = 0;
        this.f106385B = false;
        this.f106384A = false;
        this.f106426z = false;
        this.f106424x = true;
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
    }

    public void setDataSource(String str) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setDataSource(str);
        }
    }

    public void setDataSource(String str, String str2) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setDataSource(str);
            this.f106390G = str2;
            this.f106389F = false;
        }
    }

    public void reload(String str, boolean z11, KSYMediaPlayer.KSYReloadMode kSYReloadMode) throws IllegalStateException {
        this.f106425y = false;
        this.f106385B = false;
        this.f106384A = false;
        this.f106426z = false;
        this.f106423w = false;
        this.f106403b = 0;
        this.mCurrentState = 5;
        IMediaController iMediaController = this.f106415o;
        if (iMediaController != null) {
            iMediaController.setEnabled(false);
        }
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.reload(str, z11, kSYReloadMode);
        }
    }

    public void setDataSource(String str, Map<String, String> map) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setDataSource(str, map);
        }
    }

    @TargetApi(13)
    public void setDataSource(FileDescriptor fileDescriptor) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setDataSource(fileDescriptor);
        }
    }

    /* renamed from: b */
    private boolean m113522b() {
        return this.f106416p != null;
    }

    public void setDataSource(FileDescriptor fileDescriptor, long j11, long j12) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setDataSource(fileDescriptor, j11, j12);
        }
    }

    public void setDataSource(List<String> list, Map<String, String> map) throws IllegalStateException, IOException, IllegalArgumentException {
        KSYMediaPlayer kSYMediaPlayer = this.f106416p;
        if (kSYMediaPlayer != null) {
            kSYMediaPlayer.setDataSource(list, map);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    /* renamed from: a */
    private void m113516a() {
        IMediaController iMediaController;
        if (this.f106416p == null || (iMediaController = this.f106415o) == null) {
            return;
        }
        iMediaController.setMediaPlayer(this);
        this.f106415o.setAnchorView(getParent() instanceof View ? (View) getParent() : this);
        this.f106415o.setEnabled(false);
        this.f106415o.hide();
    }

    public KSYTextureView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public KSYTextureView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f106417q = null;
        this.f106422v = 0;
        this.f106423w = false;
        this.f106424x = true;
        this.f106425y = false;
        this.f106386C = true;
        this.f106387D = 1;
        this.f106388E = KSYMediaPlayer.KSYDecodeMode.KSY_DECODE_MODE_SOFTWARE;
        this.f106389F = false;
        this.f106390G = null;
        this.f106391H = 0L;
        this.mCurrentState = 0;
        this.f106404d = new IMediaPlayer.OnVideoSizeChangedListener() { // from class: com.ksyun.media.player.KSYTextureView.1
            @Override // com.ksyun.media.player.IMediaPlayer.OnVideoSizeChangedListener
            public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i112, int i12, int i13, int i14) {
                KSYTextureView.this.f106418r = iMediaPlayer.getVideoWidth();
                KSYTextureView.this.f106419s = iMediaPlayer.getVideoHeight();
                KSYTextureView.this.f106420t = i13;
                KSYTextureView.this.f106421u = i14;
                KSYTextureView kSYTextureView = KSYTextureView.this;
                int i15 = kSYTextureView.mCurrentState;
                boolean z11 = i15 == 3 || i15 == 4;
                if (kSYTextureView.f106414n != null && z11) {
                    KSYTextureView.this.f106414n.m113562a(KSYTextureView.this.f106418r, KSYTextureView.this.f106419s);
                    KSYTextureView.this.f106414n.m113567b(KSYTextureView.this.f106420t, KSYTextureView.this.f106421u);
                    KSYTextureView kSYTextureView2 = KSYTextureView.this;
                    kSYTextureView2.setVideoScalingMode(kSYTextureView2.f106387D);
                }
                if (KSYTextureView.this.f106399aa != null) {
                    KSYTextureView.this.f106399aa.onVideoSizeChanged(iMediaPlayer, i112, i12, i13, i14);
                }
            }
        };
        this.f106405e = new IMediaPlayer.OnPreparedListener() { // from class: com.ksyun.media.player.KSYTextureView.3
            @Override // com.ksyun.media.player.IMediaPlayer.OnPreparedListener
            public void onPrepared(IMediaPlayer iMediaPlayer) {
                KSYTextureView kSYTextureView = KSYTextureView.this;
                kSYTextureView.f106426z = kSYTextureView.f106384A = kSYTextureView.f106385B = true;
                if (KSYTextureView.this.f106393S != null) {
                    KSYTextureView.this.f106393S.onPrepared(iMediaPlayer);
                }
                if (KSYTextureView.this.f106424x) {
                    KSYTextureView.this.mCurrentState = 3;
                } else {
                    KSYTextureView.this.mCurrentState = 2;
                }
                if (KSYTextureView.this.f106415o != null) {
                    KSYTextureView.this.f106415o.setEnabled(true);
                    if (KSYTextureView.this.f106424x) {
                        KSYTextureView.this.f106415o.onStart();
                    } else {
                        KSYTextureView.this.f106415o.onPause();
                    }
                }
            }
        };
        this.f106406f = new IMediaPlayer.OnCompletionListener() { // from class: com.ksyun.media.player.KSYTextureView.4
            @Override // com.ksyun.media.player.IMediaPlayer.OnCompletionListener
            public void onCompletion(IMediaPlayer iMediaPlayer) {
                if (KSYTextureView.this.f106392R != null) {
                    KSYTextureView.this.f106392R.onCompletion(iMediaPlayer);
                }
                KSYTextureView kSYTextureView = KSYTextureView.this;
                kSYTextureView.mCurrentState = 8;
                if (kSYTextureView.f106415o != null) {
                    KSYTextureView.this.f106415o.hide();
                }
            }
        };
        this.f106407g = new IMediaPlayer.OnErrorListener() { // from class: com.ksyun.media.player.KSYTextureView.5
            @Override // com.ksyun.media.player.IMediaPlayer.OnErrorListener
            public boolean onError(IMediaPlayer iMediaPlayer, int i112, int i12) {
                if (KSYTextureView.this.f106394T != null && KSYTextureView.this.f106394T.onError(iMediaPlayer, i112, i12)) {
                    return true;
                }
                KSYTextureView kSYTextureView = KSYTextureView.this;
                kSYTextureView.mCurrentState = -1;
                if (kSYTextureView.f106415o != null) {
                    KSYTextureView.this.f106415o.hide();
                }
                return true;
            }
        };
        this.f106408h = new IMediaPlayer.OnBufferingUpdateListener() { // from class: com.ksyun.media.player.KSYTextureView.6
            @Override // com.ksyun.media.player.IMediaPlayer.OnBufferingUpdateListener
            public void onBufferingUpdate(IMediaPlayer iMediaPlayer, int i112) {
                KSYTextureView kSYTextureView = KSYTextureView.this;
                kSYTextureView.f106403b = i112;
                if (kSYTextureView.f106397W != null) {
                    KSYTextureView.this.f106397W.onBufferingUpdate(iMediaPlayer, i112);
                }
            }
        };
        this.f106409i = new IMediaPlayer.OnInfoListener() { // from class: com.ksyun.media.player.KSYTextureView.7
            @Override // com.ksyun.media.player.IMediaPlayer.OnInfoListener
            public boolean onInfo(IMediaPlayer iMediaPlayer, int i112, int i12) throws IllegalStateException {
                if (i112 == 3) {
                    if (KSYTextureView.this.f106414n != null) {
                        KSYTextureView.this.f106414n.m113562a(KSYTextureView.this.f106418r, KSYTextureView.this.f106419s);
                        KSYTextureView.this.f106414n.m113567b(KSYTextureView.this.f106420t, KSYTextureView.this.f106421u);
                    }
                    KSYTextureView kSYTextureView = KSYTextureView.this;
                    kSYTextureView.setVideoScalingMode(kSYTextureView.f106387D);
                    KSYTextureView.this.f106414n.setVisibility(0);
                } else if (i112 == 10001) {
                    if (KSYTextureView.this.f106416p != null && !KSYTextureView.this.f106386C) {
                        KSYTextureView.this.f106416p.setRotateDegree(0);
                    }
                    KSYTextureView kSYTextureView2 = KSYTextureView.this;
                    if (kSYTextureView2.mCurrentState == 5) {
                        kSYTextureView2.setRotateDegree(kSYTextureView2.f106422v);
                    } else {
                        kSYTextureView2.setRotateDegree(i12);
                    }
                } else if (i112 != 50001) {
                    switch (i112) {
                        case IMediaPlayer.MEDIA_INFO_HARDWARE_DECODE /* 41000 */:
                            KSYTextureView.this.f106386C = true;
                            break;
                        case IMediaPlayer.MEDIA_INFO_SOFTWARE_DECODE /* 41001 */:
                            KSYTextureView.this.f106386C = false;
                            if (!TextUtils.isEmpty(KSYTextureView.this.f106390G) && KSYTextureView.this.f106388E != KSYMediaPlayer.KSYDecodeMode.KSY_DECODE_MODE_SOFTWARE && !KSYTextureView.this.f106389F && KSYTextureView.this.f106416p != null) {
                                KSYTextureView.this.f106389F = true;
                                KSYTextureView kSYTextureView3 = KSYTextureView.this;
                                kSYTextureView3.f106391H = kSYTextureView3.f106416p.getCurrentPosition();
                                KSYTextureView.this.f106416p.setDecodeMode(KSYMediaPlayer.KSYDecodeMode.KSY_DECODE_MODE_AUTO);
                                KSYTextureView.this.f106416p.reload(KSYTextureView.this.f106390G, true);
                                break;
                            }
                            break;
                    }
                } else {
                    KSYTextureView.this.f106414n.setVisibility(4);
                    KSYTextureView kSYTextureView4 = KSYTextureView.this;
                    kSYTextureView4.f106426z = kSYTextureView4.f106384A = kSYTextureView4.f106385B = true;
                    KSYTextureView kSYTextureView5 = KSYTextureView.this;
                    kSYTextureView5.f106403b = 0;
                    if (kSYTextureView5.f106424x) {
                        KSYTextureView.this.mCurrentState = 3;
                    } else {
                        KSYTextureView.this.mCurrentState = 6;
                    }
                    if (KSYTextureView.this.f106415o != null) {
                        KSYTextureView.this.f106415o.setEnabled(true);
                        if (KSYTextureView.this.f106424x) {
                            KSYTextureView.this.f106415o.onStart();
                        } else {
                            KSYTextureView.this.f106415o.onPause();
                        }
                    }
                    if (KSYTextureView.this.f106389F && KSYTextureView.this.f106416p != null && KSYTextureView.this.f106391H > 0) {
                        KSYTextureView.this.f106416p.seekTo(KSYTextureView.this.f106391H, true);
                    }
                }
                if (KSYTextureView.this.f106396V != null) {
                    KSYTextureView.this.f106396V.onInfo(iMediaPlayer, i112, i12);
                }
                return true;
            }
        };
        this.f106410j = new IMediaPlayer.OnSeekCompleteListener() { // from class: com.ksyun.media.player.KSYTextureView.8
            @Override // com.ksyun.media.player.IMediaPlayer.OnSeekCompleteListener
            public void onSeekComplete(IMediaPlayer iMediaPlayer) {
                if (KSYTextureView.this.f106395U != null) {
                    KSYTextureView.this.f106395U.onSeekComplete(iMediaPlayer);
                }
            }
        };
        this.f106411k = new IMediaPlayer.OnLogEventListener() { // from class: com.ksyun.media.player.KSYTextureView.9
            @Override // com.ksyun.media.player.IMediaPlayer.OnLogEventListener
            public void onLogEvent(IMediaPlayer iMediaPlayer, String str) {
                if (KSYTextureView.this.f106400ab != null) {
                    KSYTextureView.this.f106400ab.onLogEvent(iMediaPlayer, str);
                }
            }
        };
        this.f106412l = new IMediaPlayer.OnMessageListener() { // from class: com.ksyun.media.player.KSYTextureView.10
            @Override // com.ksyun.media.player.IMediaPlayer.OnMessageListener
            public void onMessage(IMediaPlayer iMediaPlayer, Bundle bundle) {
                if (KSYTextureView.this.f106401ac != null) {
                    KSYTextureView.this.f106401ac.onMessage(iMediaPlayer, bundle);
                }
            }
        };
        this.f106413m = new IMediaPlayer.OnTimedTextListener() { // from class: com.ksyun.media.player.KSYTextureView.2
            @Override // com.ksyun.media.player.IMediaPlayer.OnTimedTextListener
            public void onTimedText(IMediaPlayer iMediaPlayer, String str) {
                if (KSYTextureView.this.f106402ad != null) {
                    KSYTextureView.this.f106402ad.onTimedText(iMediaPlayer, str);
                }
            }
        };
        m113517a(context);
        m113521b(context);
    }

    /* renamed from: a */
    private Bitmap m113514a(IMediaPlayer iMediaPlayer) {
        int videoWidth;
        int videoHeight;
        Bitmap bitmap;
        if (this.f106414n == null) {
            return null;
        }
        if (iMediaPlayer != null) {
            videoWidth = iMediaPlayer.getVideoWidth();
            videoHeight = iMediaPlayer.getVideoHeight();
        } else {
            videoWidth = 0;
            videoHeight = 0;
        }
        if (videoHeight == 0 || videoWidth == 0 || (bitmap = this.f106414n.getBitmap()) == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(videoWidth / width, videoHeight / height, videoWidth / 2, videoHeight / 2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, false);
        if (bitmapCreateBitmap.equals(bitmap)) {
            return bitmapCreateBitmap;
        }
        bitmap.recycle();
        return bitmapCreateBitmap;
    }
}
