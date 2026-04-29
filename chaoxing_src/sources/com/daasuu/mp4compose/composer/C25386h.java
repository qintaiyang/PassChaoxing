package com.daasuu.mp4compose.composer;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.os.Build;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.daasuu.mp4compose.FillMode;
import com.daasuu.mp4compose.FillModeCustomItem;
import com.daasuu.mp4compose.Rotation;
import com.daasuu.mp4compose.VideoFormatMimeType;
import com.daasuu.mp4compose.composer.C25389k;
import com.daasuu.mp4compose.filter.C25411i;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p635hv.C33697a;
import p635hv.InterfaceC33698b;
import p663iv.C34962b;
import p663iv.C34963c;
import p663iv.C34964d;
import p663iv.InterfaceC34961a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.daasuu.mp4compose.composer.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25386h {

    /* renamed from: x */
    public static final String f96658x = "h";

    /* renamed from: a */
    public final InterfaceC34961a f96659a;

    /* renamed from: b */
    public final String f96660b;

    /* renamed from: c */
    public FileDescriptor f96661c;

    /* renamed from: d */
    public C25411i f96662d;

    /* renamed from: e */
    public Size f96663e;

    /* renamed from: f */
    public int f96664f;

    /* renamed from: g */
    public boolean f96665g;

    /* renamed from: h */
    public Rotation f96666h;

    /* renamed from: i */
    public c f96667i;

    /* renamed from: j */
    public FillMode f96668j;

    /* renamed from: k */
    public FillModeCustomItem f96669k;

    /* renamed from: l */
    public float f96670l;

    /* renamed from: m */
    public boolean f96671m;

    /* renamed from: n */
    public boolean f96672n;

    /* renamed from: o */
    public boolean f96673o;

    /* renamed from: p */
    public long f96674p;

    /* renamed from: q */
    public long f96675q;

    /* renamed from: r */
    public VideoFormatMimeType f96676r;

    /* renamed from: s */
    public EGLContext f96677s;

    /* renamed from: t */
    public ExecutorService f96678t;

    /* renamed from: u */
    public C25389k f96679u;

    /* renamed from: v */
    public InterfaceC33698b f96680v;

    /* renamed from: w */
    public InterfaceC34961a.a f96681w;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.daasuu.mp4compose.composer.h$a */
    public class a implements InterfaceC34961a.a {
        public a() {
        }

        @Override // p663iv.InterfaceC34961a.a
        /* renamed from: a */
        public void mo103813a(Exception exc) {
            C25386h.this.m103804X(exc);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.daasuu.mp4compose.composer.h$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.daasuu.mp4compose.composer.h$b$a */
        public class a implements C25389k.a {
            public a() {
            }

            @Override // com.daasuu.mp4compose.composer.C25389k.a
            /* renamed from: a */
            public void mo103814a(long j11) {
                if (C25386h.this.f96667i != null) {
                    C25386h.this.f96667i.mo23400a(j11);
                }
            }

            @Override // com.daasuu.mp4compose.composer.C25389k.a
            public void onProgress(double d11) {
                if (C25386h.this.f96667i != null) {
                    C25386h.this.f96667i.onProgress(d11);
                }
            }
        }

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C25386h.this.f96680v == null) {
                C25386h.this.f96680v = new C33697a();
            }
            C25386h c25386h = C25386h.this;
            c25386h.f96679u = new C25389k(c25386h.f96680v);
            C25386h.this.f96679u.m103826j(new a());
            C25386h c25386h2 = C25386h.this;
            Integer numM103800T = c25386h2.m103800T(c25386h2.f96659a);
            C25386h c25386h3 = C25386h.this;
            Size sizeM103799S = c25386h3.m103799S(c25386h3.f96659a);
            if (sizeM103799S == null || numM103800T == null) {
                C25386h.this.m103804X(new UnsupportedOperationException("File type unsupported, path: " + C25386h.this.f96659a));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (C25386h.this.f96662d == null) {
                C25386h.this.f96662d = new C25411i();
            }
            if (C25386h.this.f96668j == null) {
                C25386h.this.f96668j = FillMode.PRESERVE_ASPECT_FIT;
            }
            FillMode fillMode = C25386h.this.f96668j;
            FillMode fillMode2 = FillMode.CUSTOM;
            if (fillMode == fillMode2 && C25386h.this.f96669k == null) {
                C25386h.this.m103804X(new IllegalAccessException("FillMode.CUSTOM must need fillModeCustomItem."));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (C25386h.this.f96669k != null) {
                C25386h.this.f96668j = fillMode2;
            }
            if (C25386h.this.f96663e == null) {
                if (C25386h.this.f96668j == fillMode2) {
                    C25386h.this.f96663e = sizeM103799S;
                } else {
                    Rotation rotationFromInt = Rotation.fromInt(C25386h.this.f96666h.getRotation() + numM103800T.intValue());
                    if (rotationFromInt == Rotation.ROTATION_90 || rotationFromInt == Rotation.ROTATION_270) {
                        C25386h.this.f96663e = new Size(sizeM103799S.getHeight(), sizeM103799S.getWidth());
                    } else {
                        C25386h.this.f96663e = sizeM103799S;
                    }
                }
            }
            if (C25386h.this.f96670l < 0.125f) {
                C25386h.this.f96670l = 0.125f;
            } else if (C25386h.this.f96670l > 8.0f) {
                C25386h.this.f96670l = 8.0f;
            }
            if (C25386h.this.f96677s == null) {
                C25386h.this.f96677s = EGL14.EGL_NO_CONTEXT;
            }
            C25386h.this.f96680v.debug(C25386h.f96658x, "rotation = " + (C25386h.this.f96666h.getRotation() + numM103800T.intValue()));
            C25386h.this.f96680v.debug(C25386h.f96658x, "rotation = " + Rotation.fromInt(C25386h.this.f96666h.getRotation() + numM103800T.intValue()));
            C25386h.this.f96680v.debug(C25386h.f96658x, "inputResolution width = " + sizeM103799S.getWidth() + " height = " + sizeM103799S.getHeight());
            C25386h.this.f96680v.debug(C25386h.f96658x, "outputResolution width = " + C25386h.this.f96663e.getWidth() + " height = " + C25386h.this.f96663e.getHeight());
            C25386h.this.f96680v.debug(C25386h.f96658x, "fillMode = " + C25386h.this.f96668j);
            try {
                if (C25386h.this.f96664f < 0) {
                    C25386h c25386h4 = C25386h.this;
                    c25386h4.f96664f = c25386h4.m103790J(c25386h4.f96663e.getWidth(), C25386h.this.f96663e.getHeight());
                }
                C25386h.this.f96679u.m103821b(C25386h.this.f96659a, C25386h.this.f96660b, C25386h.this.f96661c, C25386h.this.f96663e, C25386h.this.f96662d, C25386h.this.f96664f, C25386h.this.f96665g, Rotation.fromInt(C25386h.this.f96666h.getRotation() + numM103800T.intValue()), sizeM103799S, C25386h.this.f96668j, C25386h.this.f96669k, C25386h.this.f96670l, C25386h.this.f96671m, C25386h.this.f96672n, C25386h.this.f96673o, C25386h.this.f96674p, C25386h.this.f96675q, C25386h.this.f96676r, C25386h.this.f96677s);
                if (C25386h.this.f96667i != null) {
                    if (C25386h.this.f96679u.m103823g()) {
                        C25386h.this.f96667i.onCanceled();
                    } else {
                        C25386h.this.f96667i.onCompleted();
                    }
                }
                C25386h.this.f96678t.shutdown();
                C25386h.this.f96679u = null;
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Exception e11) {
                if (e11 instanceof MediaCodec.CodecException) {
                    C25386h.this.f96680v.error(C25386h.f96658x, "This devicel cannot codec with that setting. Check width, height, bitrate and video format.", e11);
                    C25386h.this.m103804X(e11);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } else {
                    C25386h.this.f96680v.error(C25386h.f96658x, "Unable to compose the engine", e11);
                    C25386h.this.m103804X(e11);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.daasuu.mp4compose.composer.h$c */
    public interface c {
        /* renamed from: a */
        void mo23400a(long j11);

        /* renamed from: c */
        void mo23401c(Exception exc);

        void onCanceled();

        void onCompleted();

        void onProgress(double d11);
    }

    public C25386h(@NonNull String str, @NonNull String str2) {
        this(str, str2, new C33697a());
    }

    @Nullable
    /* renamed from: T */
    public final Integer m103800T(InterfaceC34961a interfaceC34961a) throws Throwable {
        MediaMetadataRetriever mediaMetadataRetriever;
        MediaMetadataRetriever mediaMetadataRetriever2 = null;
        try {
            try {
                mediaMetadataRetriever = new MediaMetadataRetriever();
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IllegalArgumentException e11) {
            e = e11;
        } catch (RuntimeException e12) {
            e = e12;
        } catch (Exception e13) {
            e = e13;
        }
        try {
            mediaMetadataRetriever.setDataSource(interfaceC34961a.mo138866a());
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(24);
            if (strExtractMetadata == null) {
                try {
                    mediaMetadataRetriever.release();
                    return null;
                } catch (IOException | RuntimeException e14) {
                    this.f96680v.error(f96658x, "Failed to release mediaMetadataRetriever.", e14);
                    return null;
                }
            }
            Integer numValueOf = Integer.valueOf(strExtractMetadata);
            try {
                mediaMetadataRetriever.release();
                return numValueOf;
            } catch (IOException | RuntimeException e15) {
                this.f96680v.error(f96658x, "Failed to release mediaMetadataRetriever.", e15);
                return numValueOf;
            }
        } catch (IllegalArgumentException e16) {
            e = e16;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            this.f96680v.error("MediaMetadataRetriever", "getVideoRotation IllegalArgumentException", e);
            if (mediaMetadataRetriever2 != null) {
                try {
                    mediaMetadataRetriever2.release();
                } catch (IOException | RuntimeException e17) {
                    this.f96680v.error(f96658x, "Failed to release mediaMetadataRetriever.", e17);
                }
            }
            return 0;
        } catch (RuntimeException e18) {
            e = e18;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            this.f96680v.error("MediaMetadataRetriever", "getVideoRotation RuntimeException", e);
            if (mediaMetadataRetriever2 != null) {
                try {
                    mediaMetadataRetriever2.release();
                } catch (IOException | RuntimeException e19) {
                    this.f96680v.error(f96658x, "Failed to release mediaMetadataRetriever.", e19);
                }
            }
            return 0;
        } catch (Exception e21) {
            e = e21;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            this.f96680v.error("MediaMetadataRetriever", "getVideoRotation Exception", e);
            if (mediaMetadataRetriever2 != null) {
                try {
                    mediaMetadataRetriever2.release();
                } catch (IOException | RuntimeException e22) {
                    this.f96680v.error(f96658x, "Failed to release mediaMetadataRetriever.", e22);
                }
            }
            return 0;
        } catch (Throwable th3) {
            th = th3;
            mediaMetadataRetriever2 = mediaMetadataRetriever;
            if (mediaMetadataRetriever2 != null) {
                try {
                    mediaMetadataRetriever2.release();
                } catch (IOException | RuntimeException e23) {
                    this.f96680v.error(f96658x, "Failed to release mediaMetadataRetriever.", e23);
                }
            }
            throw th;
        }
    }

    public C25386h(@NonNull String str, @NonNull String str2, @NonNull InterfaceC33698b interfaceC33698b) {
        this.f96664f = -1;
        this.f96665g = false;
        this.f96666h = Rotation.NORMAL;
        this.f96668j = FillMode.PRESERVE_ASPECT_FIT;
        this.f96670l = 1.0f;
        this.f96671m = false;
        this.f96672n = false;
        this.f96673o = false;
        this.f96674p = 0L;
        this.f96675q = -1L;
        this.f96676r = VideoFormatMimeType.AUTO;
        this.f96681w = new a();
        this.f96680v = interfaceC33698b;
        this.f96659a = new C34963c(str, interfaceC33698b, this.f96681w);
        this.f96660b = str2;
    }

    /* renamed from: J */
    public final int m103790J(int i11, int i12) {
        int i13 = (int) (i11 * 7.5d * i12);
        this.f96680v.debug(f96658x, "bitrate=" + i13);
        return i13;
    }

    /* renamed from: K */
    public void m103791K() {
        C25389k c25389k = this.f96679u;
        if (c25389k != null) {
            c25389k.m103820a();
        }
    }

    /* renamed from: L */
    public C25386h m103792L(boolean z11) {
        this.f96671m = z11;
        return this;
    }

    /* renamed from: M */
    public C25386h m103793M(@NonNull FillModeCustomItem fillModeCustomItem) {
        this.f96669k = fillModeCustomItem;
        this.f96668j = FillMode.CUSTOM;
        return this;
    }

    /* renamed from: N */
    public C25386h m103794N(@NonNull FillMode fillMode) {
        this.f96668j = fillMode;
        return this;
    }

    /* renamed from: O */
    public C25386h m103795O(@NonNull C25411i c25411i) {
        this.f96662d = c25411i;
        return this;
    }

    /* renamed from: P */
    public C25386h m103796P(boolean z11) {
        this.f96673o = z11;
        return this;
    }

    /* renamed from: Q */
    public C25386h m103797Q(boolean z11) {
        this.f96672n = z11;
        return this;
    }

    /* renamed from: R */
    public final ExecutorService m103798R() {
        if (this.f96678t == null) {
            this.f96678t = Executors.newSingleThreadExecutor();
        }
        return this.f96678t;
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0048: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:71), block:B:17:0x0048 */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Nullable
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Size m103799S(InterfaceC34961a interfaceC34961a) throws Throwable {
        MediaMetadataRetriever mediaMetadataRetriever;
        MediaMetadataRetriever mediaMetadataRetriever2;
        MediaMetadataRetriever mediaMetadataRetriever3 = null;
        try {
            try {
                mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    mediaMetadataRetriever.setDataSource(interfaceC34961a.mo138866a());
                    String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    if (strExtractMetadata != null && strExtractMetadata2 != null) {
                        Size size = new Size(Integer.parseInt(strExtractMetadata), Integer.parseInt(strExtractMetadata2));
                        try {
                            mediaMetadataRetriever.release();
                            return size;
                        } catch (IOException e11) {
                            this.f96680v.error(f96658x, "Failed to release mediaMetadataRetriever.", e11);
                            return size;
                        } catch (RuntimeException e12) {
                            this.f96680v.error(f96658x, "Failed to release mediaMetadataRetriever.", e12);
                            return size;
                        }
                    }
                    try {
                        mediaMetadataRetriever.release();
                        return null;
                    } catch (IOException e13) {
                        this.f96680v.error(f96658x, "Failed to release mediaMetadataRetriever.", e13);
                        return null;
                    } catch (RuntimeException e14) {
                        this.f96680v.error(f96658x, "Failed to release mediaMetadataRetriever.", e14);
                        return null;
                    }
                } catch (IllegalArgumentException e15) {
                    e = e15;
                    this.f96680v.error("MediaMetadataRetriever", "getVideoResolution IllegalArgumentException", e);
                    if (mediaMetadataRetriever != null) {
                        try {
                            mediaMetadataRetriever.release();
                        } catch (IOException e16) {
                            this.f96680v.error(f96658x, "Failed to release mediaMetadataRetriever.", e16);
                        } catch (RuntimeException e17) {
                            this.f96680v.error(f96658x, "Failed to release mediaMetadataRetriever.", e17);
                        }
                    }
                    return null;
                } catch (RuntimeException e18) {
                    e = e18;
                    this.f96680v.error("MediaMetadataRetriever", "getVideoResolution RuntimeException", e);
                    if (mediaMetadataRetriever != null) {
                        try {
                            mediaMetadataRetriever.release();
                        } catch (IOException e19) {
                            this.f96680v.error(f96658x, "Failed to release mediaMetadataRetriever.", e19);
                        } catch (RuntimeException e21) {
                            this.f96680v.error(f96658x, "Failed to release mediaMetadataRetriever.", e21);
                        }
                    }
                    return null;
                } catch (Exception e22) {
                    e = e22;
                    this.f96680v.error("MediaMetadataRetriever", "getVideoResolution Exception", e);
                    if (mediaMetadataRetriever != null) {
                        try {
                            mediaMetadataRetriever.release();
                        } catch (IOException e23) {
                            this.f96680v.error(f96658x, "Failed to release mediaMetadataRetriever.", e23);
                        } catch (RuntimeException e24) {
                            this.f96680v.error(f96658x, "Failed to release mediaMetadataRetriever.", e24);
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                mediaMetadataRetriever3 = mediaMetadataRetriever2;
                if (mediaMetadataRetriever3 != null) {
                    try {
                        mediaMetadataRetriever3.release();
                    } catch (IOException e25) {
                        this.f96680v.error(f96658x, "Failed to release mediaMetadataRetriever.", e25);
                    } catch (RuntimeException e26) {
                        this.f96680v.error(f96658x, "Failed to release mediaMetadataRetriever.", e26);
                    }
                }
                throw th;
            }
        } catch (IllegalArgumentException e27) {
            e = e27;
            mediaMetadataRetriever = null;
        } catch (RuntimeException e28) {
            e = e28;
            mediaMetadataRetriever = null;
        } catch (Exception e29) {
            e = e29;
            mediaMetadataRetriever = null;
        } catch (Throwable th3) {
            th = th3;
            if (mediaMetadataRetriever3 != null) {
            }
            throw th;
        }
    }

    /* renamed from: U */
    public C25386h m103801U(@NonNull c cVar) {
        this.f96667i = cVar;
        return this;
    }

    /* renamed from: V */
    public C25386h m103802V(@NonNull InterfaceC33698b interfaceC33698b) {
        this.f96680v = interfaceC33698b;
        return this;
    }

    /* renamed from: W */
    public C25386h m103803W(boolean z11) {
        this.f96665g = z11;
        return this;
    }

    /* renamed from: X */
    public final void m103804X(Exception exc) {
        c cVar = this.f96667i;
        if (cVar != null) {
            cVar.mo23401c(exc);
        }
        ExecutorService executorService = this.f96678t;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    /* renamed from: Y */
    public C25386h m103805Y(@NonNull Rotation rotation) {
        this.f96666h = rotation;
        return this;
    }

    /* renamed from: Z */
    public C25386h m103806Z(@NonNull EGLContext eGLContext) {
        this.f96677s = eGLContext;
        return this;
    }

    /* renamed from: a0 */
    public C25386h m103807a0(int i11, int i12) {
        this.f96663e = new Size(i11, i12);
        return this;
    }

    /* renamed from: b0 */
    public C25386h m103808b0() {
        if (this.f96679u != null) {
            return this;
        }
        m103798R().execute(new b());
        return this;
    }

    /* renamed from: c0 */
    public C25386h m103809c0(float f11) {
        this.f96670l = f11;
        return this;
    }

    /* renamed from: d0 */
    public C25386h m103810d0(long j11, long j12) {
        this.f96674p = j11;
        this.f96675q = j12;
        return this;
    }

    /* renamed from: e0 */
    public C25386h m103811e0(int i11) {
        this.f96664f = i11;
        return this;
    }

    /* renamed from: f0 */
    public C25386h m103812f0(@NonNull VideoFormatMimeType videoFormatMimeType) {
        this.f96676r = videoFormatMimeType;
        return this;
    }

    public C25386h(@NonNull FileDescriptor fileDescriptor, @NonNull String str) {
        this.f96664f = -1;
        this.f96665g = false;
        this.f96666h = Rotation.NORMAL;
        this.f96668j = FillMode.PRESERVE_ASPECT_FIT;
        this.f96670l = 1.0f;
        this.f96671m = false;
        this.f96672n = false;
        this.f96673o = false;
        this.f96674p = 0L;
        this.f96675q = -1L;
        this.f96676r = VideoFormatMimeType.AUTO;
        this.f96681w = new a();
        this.f96659a = new C34962b(fileDescriptor);
        this.f96660b = str;
    }

    public C25386h(@NonNull Uri uri, @NonNull String str, @NonNull Context context) {
        this(uri, str, context, new C33697a());
    }

    public C25386h(@NonNull Uri uri, @NonNull String str, @NonNull Context context, @NonNull InterfaceC33698b interfaceC33698b) {
        this.f96664f = -1;
        this.f96665g = false;
        this.f96666h = Rotation.NORMAL;
        this.f96668j = FillMode.PRESERVE_ASPECT_FIT;
        this.f96670l = 1.0f;
        this.f96671m = false;
        this.f96672n = false;
        this.f96673o = false;
        this.f96674p = 0L;
        this.f96675q = -1L;
        this.f96676r = VideoFormatMimeType.AUTO;
        this.f96681w = new a();
        this.f96680v = interfaceC33698b;
        this.f96659a = new C34964d(uri, context, interfaceC33698b, this.f96681w);
        this.f96660b = str;
    }

    @TargetApi(26)
    public C25386h(@NonNull FileDescriptor fileDescriptor, @NonNull FileDescriptor fileDescriptor2) {
        this.f96664f = -1;
        this.f96665g = false;
        this.f96666h = Rotation.NORMAL;
        this.f96668j = FillMode.PRESERVE_ASPECT_FIT;
        this.f96670l = 1.0f;
        this.f96671m = false;
        this.f96672n = false;
        this.f96673o = false;
        this.f96674p = 0L;
        this.f96675q = -1L;
        this.f96676r = VideoFormatMimeType.AUTO;
        this.f96681w = new a();
        if (Build.VERSION.SDK_INT >= 26) {
            this.f96659a = new C34962b(fileDescriptor);
            this.f96660b = null;
            this.f96661c = fileDescriptor2;
            return;
        }
        throw new IllegalArgumentException("destFileDescriptor can not use");
    }

    @TargetApi(26)
    public C25386h(@NonNull Uri uri, @NonNull FileDescriptor fileDescriptor, @NonNull Context context) {
        this(uri, fileDescriptor, context, new C33697a());
    }

    @TargetApi(26)
    public C25386h(@NonNull Uri uri, @NonNull FileDescriptor fileDescriptor, @NonNull Context context, @NonNull InterfaceC33698b interfaceC33698b) {
        this.f96664f = -1;
        this.f96665g = false;
        this.f96666h = Rotation.NORMAL;
        this.f96668j = FillMode.PRESERVE_ASPECT_FIT;
        this.f96670l = 1.0f;
        this.f96671m = false;
        this.f96672n = false;
        this.f96673o = false;
        this.f96674p = 0L;
        this.f96675q = -1L;
        this.f96676r = VideoFormatMimeType.AUTO;
        this.f96681w = new a();
        if (Build.VERSION.SDK_INT >= 26) {
            this.f96680v = interfaceC33698b;
            this.f96659a = new C34964d(uri, context, interfaceC33698b, this.f96681w);
            this.f96660b = null;
            this.f96661c = fileDescriptor;
            return;
        }
        throw new IllegalArgumentException("destFileDescriptor can not use");
    }
}
