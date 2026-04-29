package com.daasuu.mp4compose.composer;

import android.annotation.SuppressLint;
import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import androidx.annotation.NonNull;
import com.daasuu.mp4compose.SampleType;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.TimeUnit;
import p635hv.InterfaceC33698b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.daasuu.mp4compose.composer.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25381c implements InterfaceC25385g {

    /* renamed from: m */
    public static final String f96592m = "AudioComposer";

    /* renamed from: a */
    public final MediaExtractor f96593a;

    /* renamed from: b */
    public final int f96594b;

    /* renamed from: c */
    public final C25390l f96595c;

    /* renamed from: d */
    public final SampleType f96596d;

    /* renamed from: e */
    public final MediaCodec.BufferInfo f96597e;

    /* renamed from: f */
    public int f96598f;

    /* renamed from: g */
    public ByteBuffer f96599g;

    /* renamed from: h */
    public boolean f96600h;

    /* renamed from: i */
    public long f96601i;

    /* renamed from: j */
    public final long f96602j;

    /* renamed from: k */
    public final long f96603k;

    /* renamed from: l */
    public final InterfaceC33698b f96604l;

    @Override // com.daasuu.mp4compose.composer.InterfaceC25385g
    @SuppressLint({"Assert"})
    /* renamed from: a */
    public boolean mo103733a() {
        if (this.f96600h) {
            return false;
        }
        int sampleTrackIndex = this.f96593a.getSampleTrackIndex();
        this.f96604l.debug(f96592m, "stepPipeline trackIndex:" + sampleTrackIndex);
        if (sampleTrackIndex >= 0) {
            long j11 = this.f96601i;
            long j12 = this.f96603k;
            if (j11 < j12 || j12 == -1) {
                if (sampleTrackIndex != this.f96594b) {
                    return false;
                }
                this.f96599g.clear();
                int sampleData = this.f96593a.readSampleData(this.f96599g, 0);
                if (sampleData > this.f96598f) {
                    this.f96604l.warning(f96592m, "Sample size smaller than buffer size, resizing buffer: " + sampleData);
                    int i11 = sampleData * 2;
                    this.f96598f = i11;
                    this.f96599g = ByteBuffer.allocateDirect(i11).order(ByteOrder.nativeOrder());
                }
                int i12 = (this.f96593a.getSampleFlags() & 1) != 0 ? 1 : 0;
                if (this.f96593a.getSampleTime() >= this.f96602j) {
                    long sampleTime = this.f96593a.getSampleTime();
                    long j13 = this.f96603k;
                    if (sampleTime <= j13 || j13 == -1) {
                        this.f96597e.set(0, sampleData, this.f96593a.getSampleTime(), i12);
                        this.f96595c.m103830d(this.f96596d, this.f96599g, this.f96597e);
                    }
                }
                this.f96601i = this.f96593a.getSampleTime();
                this.f96593a.advance();
                return true;
            }
        }
        this.f96599g.clear();
        this.f96597e.set(0, 0, 0L, 4);
        this.f96595c.m103830d(this.f96596d, this.f96599g, this.f96597e);
        this.f96600h = true;
        this.f96593a.unselectTrack(this.f96594b);
        return true;
    }

    @Override // com.daasuu.mp4compose.composer.InterfaceC25385g
    /* renamed from: c */
    public long mo103735c() {
        return this.f96601i;
    }

    @Override // com.daasuu.mp4compose.composer.InterfaceC25385g
    public boolean isFinished() {
        return this.f96600h;
    }

    public C25381c(@NonNull MediaExtractor mediaExtractor, int i11, @NonNull C25390l c25390l, long j11, long j12, @NonNull InterfaceC33698b interfaceC33698b) {
        int integer;
        SampleType sampleType = SampleType.AUDIO;
        this.f96596d = sampleType;
        this.f96597e = new MediaCodec.BufferInfo();
        this.f96593a = mediaExtractor;
        this.f96594b = i11;
        this.f96595c = c25390l;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long micros = timeUnit.toMicros(j11);
        this.f96602j = micros;
        this.f96603k = j12 != -1 ? timeUnit.toMicros(j12) : j12;
        this.f96604l = interfaceC33698b;
        MediaFormat trackFormat = mediaExtractor.getTrackFormat(i11);
        c25390l.m103829c(sampleType, trackFormat);
        if (trackFormat.containsKey("max-input-size")) {
            integer = trackFormat.getInteger("max-input-size");
        } else {
            integer = 65536;
        }
        this.f96598f = integer;
        this.f96599g = ByteBuffer.allocateDirect(integer).order(ByteOrder.nativeOrder());
        mediaExtractor.seekTo(micros, 0);
    }

    @Override // com.daasuu.mp4compose.composer.InterfaceC25385g
    /* renamed from: b */
    public void mo103734b() {
    }

    @Override // com.daasuu.mp4compose.composer.InterfaceC25385g
    public void release() {
    }
}
