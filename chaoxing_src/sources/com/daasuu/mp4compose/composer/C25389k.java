package com.daasuu.mp4compose.composer;

import android.media.MediaCodecList;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.media.MediaMuxer;
import android.opengl.EGLContext;
import android.os.Build;
import android.util.Size;
import androidx.annotation.NonNull;
import com.daasuu.mp4compose.FillMode;
import com.daasuu.mp4compose.FillModeCustomItem;
import com.daasuu.mp4compose.Rotation;
import com.daasuu.mp4compose.VideoFormatMimeType;
import com.daasuu.mp4compose.filter.C25411i;
import com.ksyun.media.streamer.encoder.AudioEncodeFormat;
import java.io.FileDescriptor;
import p635hv.InterfaceC33698b;
import p663iv.InterfaceC34961a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.daasuu.mp4compose.composer.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25389k {

    /* renamed from: l */
    public static final String f96684l = "Mp4ComposerEngine";

    /* renamed from: m */
    public static final String f96685m = "audio/";

    /* renamed from: n */
    public static final String f96686n = "video/";

    /* renamed from: o */
    public static final double f96687o = -1.0d;

    /* renamed from: p */
    public static final long f96688p = 10;

    /* renamed from: q */
    public static final long f96689q = 10;

    /* renamed from: a */
    public C25393o f96690a;

    /* renamed from: b */
    public InterfaceC25385g f96691b;

    /* renamed from: c */
    public MediaExtractor f96692c;

    /* renamed from: d */
    public MediaMuxer f96693d;

    /* renamed from: e */
    public a f96694e;

    /* renamed from: f */
    public long f96695f;

    /* renamed from: g */
    public MediaMetadataRetriever f96696g;

    /* renamed from: h */
    public volatile boolean f96697h;

    /* renamed from: i */
    public final InterfaceC33698b f96698i;

    /* renamed from: j */
    public long f96699j;

    /* renamed from: k */
    public long f96700k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.daasuu.mp4compose.composer.k$a */
    public interface a {
        /* renamed from: a */
        void mo103814a(long j11);

        void onProgress(double d11);
    }

    /* renamed from: a */
    public void m103820a() {
        this.f96697h = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x022a A[Catch: RuntimeException -> 0x0230, TryCatch #3 {RuntimeException -> 0x0230, blocks: (B:109:0x0226, B:111:0x022a, B:114:0x0232, B:116:0x0236, B:117:0x023b, B:119:0x023f), top: B:141:0x0226 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0236 A[Catch: RuntimeException -> 0x0230, TryCatch #3 {RuntimeException -> 0x0230, blocks: (B:109:0x0226, B:111:0x022a, B:114:0x0232, B:116:0x0236, B:117:0x023b, B:119:0x023f), top: B:141:0x0226 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x023f A[Catch: RuntimeException -> 0x0230, TRY_LEAVE, TryCatch #3 {RuntimeException -> 0x0230, blocks: (B:109:0x0226, B:111:0x022a, B:114:0x0232, B:116:0x0236, B:117:0x023b, B:119:0x023f), top: B:141:0x0226 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x024e A[Catch: RuntimeException -> 0x0254, TRY_LEAVE, TryCatch #1 {RuntimeException -> 0x0254, blocks: (B:122:0x024a, B:124:0x024e), top: B:137:0x024a }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x025e A[Catch: RuntimeException -> 0x0264, TRY_LEAVE, TryCatch #10 {RuntimeException -> 0x0264, blocks: (B:128:0x025a, B:130:0x025e), top: B:155:0x025a }] */
    /* JADX WARN: Removed duplicated region for block: B:170:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:172:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01aa A[Catch: all -> 0x0207, TRY_ENTER, TryCatch #2 {all -> 0x0207, blocks: (B:47:0x00fc, B:65:0x01b4, B:64:0x01aa), top: B:139:0x00fc }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01e6 A[Catch: RuntimeException -> 0x01ec, TRY_LEAVE, TryCatch #4 {RuntimeException -> 0x01ec, blocks: (B:84:0x01e2, B:86:0x01e6), top: B:143:0x01e2 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01f8 A[Catch: RuntimeException -> 0x01fe, TRY_LEAVE, TryCatch #13 {RuntimeException -> 0x01fe, blocks: (B:90:0x01f4, B:92:0x01f8), top: B:161:0x01f4 }] */
    /* JADX WARN: Type inference failed for: r2v24, types: [android.media.MediaMetadataRetriever, android.media.MediaMuxer] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28, types: [android.media.MediaExtractor, com.daasuu.mp4compose.composer.g] */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.media.MediaExtractor, android.media.MediaMetadataRetriever, android.media.MediaMuxer, com.daasuu.mp4compose.composer.g, com.daasuu.mp4compose.composer.o] */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m103821b(InterfaceC34961a interfaceC34961a, String str, FileDescriptor fileDescriptor, Size size, C25411i c25411i, int i11, boolean z11, Rotation rotation, Size size2, FillMode fillMode, FillModeCustomItem fillModeCustomItem, float f11, boolean z12, boolean z13, boolean z14, long j11, long j12, VideoFormatMimeType videoFormatMimeType, EGLContext eGLContext) throws Throwable {
        String str2;
        String str3;
        String str4;
        boolean z15;
        Throwable th2;
        ?? r22;
        MediaMetadataRetriever mediaMetadataRetriever;
        MediaMuxer mediaMuxer;
        C25393o c25393o;
        InterfaceC25385g interfaceC25385g;
        MediaExtractor mediaExtractor;
        int i12;
        boolean z16;
        ?? r23;
        MediaMetadataRetriever mediaMetadataRetriever2;
        MediaMuxer mediaMuxer2;
        ?? r24;
        try {
            MediaExtractor mediaExtractor2 = new MediaExtractor();
            this.f96692c = mediaExtractor2;
            mediaExtractor2.setDataSource(interfaceC34961a.mo138866a());
            if (Build.VERSION.SDK_INT < 26 || str != null) {
                this.f96693d = new MediaMuxer(str, 0);
            } else {
                try {
                    C25388j.m103816a();
                    this.f96693d = C25387i.m103815a(fileDescriptor, 0);
                } catch (Throwable th3) {
                    th2 = th3;
                    str2 = "Failed to release mediaMetadataRetriever.";
                    str3 = "Failed to release mediaMuxer.";
                    str4 = f96684l;
                    r22 = 0;
                    try {
                        c25393o = this.f96690a;
                        if (c25393o != null) {
                        }
                        interfaceC25385g = this.f96691b;
                        if (interfaceC25385g != null) {
                        }
                        mediaExtractor = this.f96692c;
                        if (mediaExtractor != null) {
                        }
                    } catch (RuntimeException e11) {
                        this.f96698i.error(str4, "Could not shutdown mediaExtractor, codecs and mediaMuxer pipeline.", e11);
                    }
                    try {
                        mediaMuxer = this.f96693d;
                        if (mediaMuxer != null) {
                        }
                    } catch (RuntimeException e12) {
                        this.f96698i.error(str4, str3, e12);
                    }
                    try {
                        mediaMetadataRetriever = this.f96696g;
                        if (mediaMetadataRetriever != null) {
                        }
                    } catch (RuntimeException e13) {
                        this.f96698i.error(str4, str2, e13);
                        throw th2;
                    }
                }
            }
            MediaMetadataRetriever mediaMetadataRetriever3 = new MediaMetadataRetriever();
            this.f96696g = mediaMetadataRetriever3;
            mediaMetadataRetriever3.setDataSource(interfaceC34961a.mo138866a());
            this.f96699j = j11;
            this.f96700k = j12;
            if (j12 != -1) {
                this.f96695f = (j12 - j11) * 1000;
            } else {
                try {
                    this.f96695f = Long.parseLong(this.f96696g.extractMetadata(9)) * 1000;
                } catch (NumberFormatException unused) {
                    this.f96695f = -1L;
                }
            }
            this.f96698i.debug(f96684l, "Duration (us): " + this.f96695f);
            C25390l c25390l = new C25390l(this.f96693d, this.f96698i);
            int i13 = -1;
            int i14 = -1;
            for (int i15 = 0; i15 < this.f96692c.getTrackCount(); i15++) {
                String string = this.f96692c.getTrackFormat(i15).getString("mime");
                if (string != null) {
                    if (string.startsWith(f96686n)) {
                        i13 = i15;
                    } else if (string.startsWith(f96685m)) {
                        i14 = i15;
                    }
                }
            }
            MediaFormat mediaFormatM103819e = m103819e(videoFormatMimeType, i11, size);
            if (Build.VERSION.SDK_INT == 21) {
                mediaFormatM103819e.setInteger("frame-rate", 30);
            }
            try {
                try {
                    MediaExtractor mediaExtractor3 = this.f96692c;
                    try {
                        InterfaceC33698b interfaceC33698b = this.f96698i;
                        int i16 = i14;
                        str4 = f96684l;
                        try {
                            C25393o c25393o2 = new C25393o(mediaExtractor3, i13, mediaFormatM103819e, c25390l, f11, j11, j12, interfaceC33698b);
                            this.f96690a = c25393o2;
                            c25393o2.m103899g(c25411i, rotation, size, size2, fillMode, fillModeCustomItem, z13, z14, eGLContext);
                            this.f96692c.selectTrack(i13);
                            if (i16 >= 0) {
                                try {
                                    if (this.f96696g.extractMetadata(16) == null || z11) {
                                        this.f96692c.seekTo(j11 * 1000, 0);
                                        m103825i();
                                    } else {
                                        MediaFormat trackFormat = this.f96692c.getTrackFormat(i16);
                                        MediaFormat mediaFormatM103817c = m103817c(trackFormat);
                                        double d11 = f11;
                                        if (d11 < 0.99d || d11 > 1.01d || !mediaFormatM103817c.equals(trackFormat)) {
                                            C25391m c25391m = new C25391m(this.f96692c, i16, mediaFormatM103817c, c25390l, f11, z12, j11, j12);
                                            i12 = i16;
                                            this.f96691b = c25391m;
                                        } else {
                                            C25381c c25381c = new C25381c(this.f96692c, i16, c25390l, j11, j12, this.f96698i);
                                            i12 = i16;
                                            this.f96691b = c25381c;
                                        }
                                        this.f96691b.mo103734b();
                                        this.f96692c.selectTrack(i12);
                                        this.f96692c.seekTo(j11 * 1000, 0);
                                        m103824h();
                                    }
                                } catch (Throwable th4) {
                                    th2 = th4;
                                    str2 = "Failed to release mediaMetadataRetriever.";
                                    str3 = "Failed to release mediaMuxer.";
                                    r22 = 0;
                                    c25393o = this.f96690a;
                                    if (c25393o != null) {
                                    }
                                    interfaceC25385g = this.f96691b;
                                    if (interfaceC25385g != null) {
                                    }
                                    mediaExtractor = this.f96692c;
                                    if (mediaExtractor != null) {
                                    }
                                    mediaMuxer = this.f96693d;
                                    if (mediaMuxer != null) {
                                    }
                                    mediaMetadataRetriever = this.f96696g;
                                    if (mediaMetadataRetriever != null) {
                                    }
                                }
                            }
                            this.f96693d.stop();
                            try {
                                C25393o c25393o3 = this.f96690a;
                                if (c25393o3 != null) {
                                    c25393o3.m103898f();
                                    r24 = 0;
                                    r24 = 0;
                                    try {
                                        this.f96690a = null;
                                    } catch (RuntimeException e14) {
                                        e = e14;
                                        z16 = r24;
                                        this.f96698i.error(str4, "Could not shutdown mediaExtractor, codecs and mediaMuxer pipeline.", e);
                                        r23 = z16;
                                        mediaMuxer2 = this.f96693d;
                                        if (mediaMuxer2 != null) {
                                        }
                                        mediaMetadataRetriever2 = this.f96696g;
                                        if (mediaMetadataRetriever2 == null) {
                                        }
                                    }
                                } else {
                                    r24 = 0;
                                }
                                InterfaceC25385g interfaceC25385g2 = this.f96691b;
                                if (interfaceC25385g2 != null) {
                                    interfaceC25385g2.release();
                                    this.f96691b = r24;
                                }
                                MediaExtractor mediaExtractor4 = this.f96692c;
                                r23 = r24;
                                if (mediaExtractor4 != null) {
                                    mediaExtractor4.release();
                                    this.f96692c = r24;
                                    r23 = r24;
                                }
                            } catch (RuntimeException e15) {
                                e = e15;
                                z16 = false;
                            }
                            try {
                                mediaMuxer2 = this.f96693d;
                                if (mediaMuxer2 != null) {
                                    mediaMuxer2.release();
                                    this.f96693d = r23;
                                }
                            } catch (RuntimeException e16) {
                                this.f96698i.error(str4, "Failed to release mediaMuxer.", e16);
                            }
                            try {
                                mediaMetadataRetriever2 = this.f96696g;
                                if (mediaMetadataRetriever2 == null) {
                                    mediaMetadataRetriever2.release();
                                    this.f96696g = r23;
                                }
                            } catch (RuntimeException e17) {
                                this.f96698i.error(str4, "Failed to release mediaMetadataRetriever.", e17);
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            str2 = "Failed to release mediaMetadataRetriever.";
                            str3 = "Failed to release mediaMuxer.";
                            z15 = false;
                            th2 = th;
                            r22 = z15;
                            c25393o = this.f96690a;
                            if (c25393o != null) {
                                c25393o.m103898f();
                                this.f96690a = r22;
                            }
                            interfaceC25385g = this.f96691b;
                            if (interfaceC25385g != null) {
                                interfaceC25385g.release();
                                this.f96691b = r22;
                            }
                            mediaExtractor = this.f96692c;
                            if (mediaExtractor != null) {
                                mediaExtractor.release();
                                this.f96692c = r22;
                            }
                            mediaMuxer = this.f96693d;
                            if (mediaMuxer != null) {
                                mediaMuxer.release();
                                this.f96693d = r22;
                            }
                            mediaMetadataRetriever = this.f96696g;
                            if (mediaMetadataRetriever != null) {
                                throw th2;
                            }
                            mediaMetadataRetriever.release();
                            this.f96696g = r22;
                            throw th2;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        str2 = "Failed to release mediaMetadataRetriever.";
                        str3 = "Failed to release mediaMuxer.";
                        str4 = f96684l;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    str2 = "Failed to release mediaMetadataRetriever.";
                    str3 = "Failed to release mediaMuxer.";
                    z15 = false;
                    str4 = f96684l;
                    th2 = th;
                    r22 = z15;
                    c25393o = this.f96690a;
                    if (c25393o != null) {
                    }
                    interfaceC25385g = this.f96691b;
                    if (interfaceC25385g != null) {
                    }
                    mediaExtractor = this.f96692c;
                    if (mediaExtractor != null) {
                    }
                    mediaMuxer = this.f96693d;
                    if (mediaMuxer != null) {
                    }
                    mediaMetadataRetriever = this.f96696g;
                    if (mediaMetadataRetriever != null) {
                    }
                }
            } catch (Throwable th8) {
                th = th8;
                str4 = f96684l;
                str2 = "Failed to release mediaMetadataRetriever.";
                str3 = "Failed to release mediaMuxer.";
            }
        } catch (Throwable th9) {
            th = th9;
            str2 = "Failed to release mediaMetadataRetriever.";
            str3 = "Failed to release mediaMuxer.";
            str4 = f96684l;
        }
    }

    @NonNull
    /* renamed from: c */
    public static MediaFormat m103817c(@NonNull MediaFormat mediaFormat) {
        if (AudioEncodeFormat.MIME_AAC.equals(mediaFormat.getString("mime"))) {
            return mediaFormat;
        }
        MediaFormat mediaFormat2 = new MediaFormat();
        mediaFormat2.setString("mime", AudioEncodeFormat.MIME_AAC);
        mediaFormat2.setInteger("aac-profile", 39);
        mediaFormat2.setInteger("sample-rate", mediaFormat.getInteger("sample-rate"));
        mediaFormat2.setInteger("bitrate", 128000);
        mediaFormat2.setInteger("channel-count", mediaFormat.getInteger("channel-count"));
        return mediaFormat2;
    }

    @NonNull
    /* renamed from: e */
    public static MediaFormat m103819e(@NonNull VideoFormatMimeType videoFormatMimeType, int i11, @NonNull Size size) {
        MediaCodecList mediaCodecList = new MediaCodecList(0);
        if (videoFormatMimeType != VideoFormatMimeType.AUTO) {
            MediaFormat mediaFormatM103818d = m103818d(videoFormatMimeType.getFormat(), i11, size);
            if (mediaCodecList.findEncoderForFormat(mediaFormatM103818d) != null) {
                return mediaFormatM103818d;
            }
        }
        MediaFormat mediaFormatM103818d2 = m103818d(VideoFormatMimeType.HEVC.getFormat(), i11, size);
        if (mediaCodecList.findEncoderForFormat(mediaFormatM103818d2) != null) {
            return mediaFormatM103818d2;
        }
        MediaFormat mediaFormatM103818d3 = m103818d(VideoFormatMimeType.AVC.getFormat(), i11, size);
        if (mediaCodecList.findEncoderForFormat(mediaFormatM103818d3) != null) {
            return mediaFormatM103818d3;
        }
        MediaFormat mediaFormatM103818d4 = m103818d(VideoFormatMimeType.MPEG4.getFormat(), i11, size);
        return mediaCodecList.findEncoderForFormat(mediaFormatM103818d4) != null ? mediaFormatM103818d4 : m103818d(VideoFormatMimeType.H263.getFormat(), i11, size);
    }

    /* renamed from: f */
    public final long m103822f(long j11) {
        return Math.max(0L, j11 - (this.f96699j * 1000));
    }

    /* renamed from: g */
    public boolean m103823g() {
        return this.f96697h;
    }

    /* renamed from: h */
    public final void m103824h() throws InterruptedException {
        a aVar;
        long j11 = 0;
        if (this.f96695f <= 0 && (aVar = this.f96694e) != null) {
            aVar.onProgress(-1.0d);
        }
        long j12 = 0;
        while (!this.f96697h) {
            if (this.f96690a.m103897e() && this.f96691b.isFinished()) {
                return;
            }
            boolean z11 = this.f96690a.m103900h() || this.f96691b.mo103733a();
            j12++;
            if (this.f96695f > j11 && j12 % 10 == j11) {
                long jM103896d = this.f96690a.m103896d();
                a aVar2 = this.f96694e;
                if (aVar2 != null) {
                    aVar2.mo103814a(jM103896d);
                }
                double dMin = ((this.f96690a.m103897e() ? 1.0d : Math.min(1.0d, m103822f(jM103896d) / this.f96695f)) + (this.f96691b.isFinished() ? 1.0d : Math.min(1.0d, m103822f(this.f96691b.mo103735c()) / this.f96695f))) / 2.0d;
                a aVar3 = this.f96694e;
                if (aVar3 != null) {
                    aVar3.onProgress(dMin);
                }
            }
            if (!z11) {
                try {
                    Thread.sleep(10L);
                } catch (InterruptedException unused) {
                }
            }
            j11 = 0;
        }
    }

    /* renamed from: i */
    public final void m103825i() throws InterruptedException {
        a aVar;
        if (this.f96695f <= 0 && (aVar = this.f96694e) != null) {
            aVar.onProgress(-1.0d);
        }
        long j11 = 0;
        while (!this.f96697h && !this.f96690a.m103897e()) {
            boolean zM103900h = this.f96690a.m103900h();
            j11++;
            if (this.f96695f > 0 && j11 % 10 == 0) {
                long jM103896d = this.f96690a.m103896d();
                a aVar2 = this.f96694e;
                if (aVar2 != null) {
                    aVar2.mo103814a(jM103896d);
                }
                double dMin = this.f96690a.m103897e() ? 1.0d : Math.min(1.0d, m103822f(jM103896d) / this.f96695f);
                a aVar3 = this.f96694e;
                if (aVar3 != null) {
                    aVar3.onProgress(dMin);
                }
            }
            if (!zM103900h) {
                try {
                    Thread.sleep(10L);
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    /* renamed from: j */
    public void m103826j(a aVar) {
        this.f96694e = aVar;
    }

    public C25389k(@NonNull InterfaceC33698b interfaceC33698b) {
        this.f96698i = interfaceC33698b;
    }

    @NonNull
    /* renamed from: d */
    public static MediaFormat m103818d(@NonNull String str, int i11, @NonNull Size size) {
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(str, size.getWidth(), size.getHeight());
        mediaFormatCreateVideoFormat.setInteger("bitrate", i11);
        if (Build.VERSION.SDK_INT != 21) {
            mediaFormatCreateVideoFormat.setInteger("frame-rate", 30);
        }
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 1);
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        return mediaFormatCreateVideoFormat;
    }
}
