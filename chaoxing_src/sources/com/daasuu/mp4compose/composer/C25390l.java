package com.daasuu.mp4compose.composer;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import androidx.annotation.NonNull;
import com.daasuu.mp4compose.SampleType;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import p635hv.InterfaceC33698b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.daasuu.mp4compose.composer.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25390l {

    /* renamed from: j */
    public static final String f96701j = "MuxRender";

    /* renamed from: k */
    public static final int f96702k = 65536;

    /* renamed from: a */
    public final MediaMuxer f96703a;

    /* renamed from: b */
    public MediaFormat f96704b;

    /* renamed from: c */
    public MediaFormat f96705c;

    /* renamed from: d */
    public int f96706d;

    /* renamed from: e */
    public int f96707e;

    /* renamed from: f */
    public ByteBuffer f96708f;

    /* renamed from: g */
    public final List<b> f96709g = new ArrayList();

    /* renamed from: h */
    public boolean f96710h;

    /* renamed from: i */
    public final InterfaceC33698b f96711i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.daasuu.mp4compose.composer.l$b */
    public static class b {

        /* renamed from: a */
        public final SampleType f96713a;

        /* renamed from: b */
        public final int f96714b;

        /* renamed from: c */
        public final long f96715c;

        /* renamed from: d */
        public final int f96716d;

        public /* synthetic */ b(SampleType sampleType, int i11, MediaCodec.BufferInfo bufferInfo, a aVar) {
            this(sampleType, i11, bufferInfo);
        }

        public b(SampleType sampleType, int i11, MediaCodec.BufferInfo bufferInfo) {
            this.f96713a = sampleType;
            this.f96714b = i11;
            this.f96715c = bufferInfo.presentationTimeUs;
            this.f96716d = bufferInfo.flags;
        }

        /* renamed from: d */
        public final void m103834d(MediaCodec.BufferInfo bufferInfo, int i11) {
            bufferInfo.set(i11, this.f96714b, this.f96715c, this.f96716d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.daasuu.mp4compose.composer.l$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f96712a;

        static {
            int[] iArr = new int[SampleType.values().length];
            f96712a = iArr;
            try {
                iArr[SampleType.VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f96712a[SampleType.AUDIO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: a */
    public final int m103827a(SampleType sampleType) {
        int i11 = a.f96712a[sampleType.ordinal()];
        if (i11 == 1) {
            return this.f96706d;
        }
        if (i11 == 2) {
            return this.f96707e;
        }
        throw new AssertionError();
    }

    /* renamed from: b */
    public void m103828b() {
        MediaFormat mediaFormat = this.f96704b;
        if (mediaFormat != null && this.f96705c != null) {
            this.f96706d = this.f96703a.addTrack(mediaFormat);
            this.f96711i.debug(f96701j, "Added track #" + this.f96706d + " with " + this.f96704b.getString("mime") + " to muxer");
            this.f96707e = this.f96703a.addTrack(this.f96705c);
            this.f96711i.debug(f96701j, "Added track #" + this.f96707e + " with " + this.f96705c.getString("mime") + " to muxer");
        } else if (mediaFormat != null) {
            this.f96706d = this.f96703a.addTrack(mediaFormat);
            this.f96711i.debug(f96701j, "Added track #" + this.f96706d + " with " + this.f96704b.getString("mime") + " to muxer");
        }
        this.f96703a.start();
        this.f96710h = true;
        int i11 = 0;
        if (this.f96708f == null) {
            this.f96708f = ByteBuffer.allocate(0);
        }
        this.f96708f.flip();
        this.f96711i.debug(f96701j, "Output format determined, writing " + this.f96709g.size() + " samples / " + this.f96708f.limit() + " bytes to muxer.");
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        for (b bVar : this.f96709g) {
            bVar.m103834d(bufferInfo, i11);
            this.f96703a.writeSampleData(m103827a(bVar.f96713a), this.f96708f, bufferInfo);
            i11 += bVar.f96714b;
        }
        this.f96709g.clear();
        this.f96708f = null;
    }

    /* renamed from: c */
    public void m103829c(SampleType sampleType, MediaFormat mediaFormat) {
        int i11 = a.f96712a[sampleType.ordinal()];
        if (i11 == 1) {
            this.f96704b = mediaFormat;
        } else {
            if (i11 != 2) {
                throw new AssertionError();
            }
            this.f96705c = mediaFormat;
        }
    }

    /* renamed from: d */
    public void m103830d(SampleType sampleType, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        if (this.f96710h) {
            this.f96703a.writeSampleData(m103827a(sampleType), byteBuffer, bufferInfo);
            return;
        }
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        byteBuffer.position(bufferInfo.offset);
        if (this.f96708f == null) {
            this.f96708f = ByteBuffer.allocateDirect(65536).order(ByteOrder.nativeOrder());
        }
        this.f96708f.put(byteBuffer);
        this.f96709g.add(new b(sampleType, bufferInfo.size, bufferInfo, null));
    }

    public C25390l(@NonNull MediaMuxer mediaMuxer, @NonNull InterfaceC33698b interfaceC33698b) {
        this.f96703a = mediaMuxer;
        this.f96711i = interfaceC33698b;
    }
}
