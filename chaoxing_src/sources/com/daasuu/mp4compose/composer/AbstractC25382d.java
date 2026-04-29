package com.daasuu.mp4compose.composer;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.nio.ShortBuffer;
import java.util.ArrayDeque;
import java.util.Queue;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.daasuu.mp4compose.composer.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractC25382d {

    /* renamed from: k */
    public static final int f96605k = -1;

    /* renamed from: l */
    public static final int f96606l = 2;

    /* renamed from: m */
    public static final int f96607m = 2;

    /* renamed from: n */
    public static final long f96608n = 1000000;

    /* renamed from: c */
    public final MediaCodec f96611c;

    /* renamed from: d */
    public final MediaCodec f96612d;

    /* renamed from: e */
    public final MediaFormat f96613e;

    /* renamed from: f */
    public int f96614f;

    /* renamed from: g */
    public int f96615g;

    /* renamed from: h */
    public int f96616h;

    /* renamed from: j */
    public MediaFormat f96618j;

    /* renamed from: a */
    public final Queue<a> f96609a = new ArrayDeque();

    /* renamed from: b */
    public final Queue<a> f96610b = new ArrayDeque();

    /* renamed from: i */
    public final a f96617i = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.daasuu.mp4compose.composer.d$a */
    public static class a {

        /* renamed from: a */
        public int f96619a;

        /* renamed from: b */
        public long f96620b;

        /* renamed from: c */
        public ShortBuffer f96621c;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.daasuu.mp4compose.composer.d$b */
    public static class b {

        /* renamed from: a */
        public long f96622a;

        /* renamed from: b */
        public long f96623b;
    }

    /* renamed from: a */
    public abstract void mo103719a(int i11, long j11);

    /* renamed from: b */
    public abstract boolean mo103720b(long j11);

    /* renamed from: c */
    public abstract long mo103721c(long j11, int i11, int i12);

    /* renamed from: d */
    public void mo103722d(MediaFormat mediaFormat) {
        this.f96618j = mediaFormat;
        int integer = mediaFormat.getInteger("sample-rate");
        this.f96614f = integer;
        if (integer != this.f96613e.getInteger("sample-rate")) {
            throw new UnsupportedOperationException("Audio sample rate conversion not supported yet.");
        }
        this.f96615g = this.f96618j.getInteger("channel-count");
        int integer2 = this.f96613e.getInteger("channel-count");
        this.f96616h = integer2;
        if (integer2 == 1 || integer2 == 2) {
            this.f96617i.f96620b = 0L;
            return;
        }
        throw new UnsupportedOperationException("Output channel count (" + this.f96616h + ") not supported.");
    }

    public AbstractC25382d(MediaCodec mediaCodec, MediaCodec mediaCodec2, MediaFormat mediaFormat) {
        this.f96611c = mediaCodec;
        this.f96612d = mediaCodec2;
        this.f96613e = mediaFormat;
    }
}
