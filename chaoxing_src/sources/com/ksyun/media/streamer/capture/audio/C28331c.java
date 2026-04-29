package com.ksyun.media.streamer.capture.audio;

import android.media.AudioRecord;
import android.util.Log;
import androidx.core.internal.view.SupportMenu;
import java.nio.ByteBuffer;
import java.nio.ShortBuffer;
import kotlin.jvm.internal.C35669r0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.streamer.capture.audio.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28331c implements InterfaceC28329a {

    /* renamed from: a */
    private static final String f107020a = "KSYAudioRecord";

    /* renamed from: b */
    private AudioRecord f107021b;

    /* renamed from: c */
    private float f107022c = 1.0f;

    /* renamed from: d */
    private boolean f107023d;

    /* renamed from: e */
    private long f107024e;

    /* renamed from: a */
    private short m113897a(int i11) {
        return ((32768 + i11) & SupportMenu.CATEGORY_MASK) != 0 ? (short) ((i11 >> 31) ^ 32767) : (short) i11;
    }

    @Override // com.ksyun.media.streamer.capture.audio.InterfaceC28329a
    /* renamed from: a */
    public void mo113891a(float f11) {
        this.f107022c = f11;
    }

    @Override // com.ksyun.media.streamer.capture.audio.InterfaceC28329a
    /* renamed from: b */
    public int mo113893b() throws IllegalStateException {
        try {
            this.f107021b.stop();
            return 0;
        } catch (Exception e11) {
            e11.printStackTrace();
            return -1;
        }
    }

    @Override // com.ksyun.media.streamer.capture.audio.InterfaceC28329a
    /* renamed from: c */
    public void mo113894c() {
        this.f107021b.release();
    }

    @Override // com.ksyun.media.streamer.capture.audio.InterfaceC28329a
    /* renamed from: d */
    public long mo113895d() {
        return 0L;
    }

    public C28331c(int i11, int i12, int i13) {
        int i14;
        if (i12 == 1) {
            i14 = 16;
        } else {
            i14 = 12;
        }
        this.f107021b = new AudioRecord(1, i11, i14, 2, i13 * i12 * 2);
    }

    @Override // com.ksyun.media.streamer.capture.audio.InterfaceC28329a
    /* renamed from: a */
    public int mo113889a() throws IllegalStateException {
        try {
            this.f107021b.startRecording();
            return 0;
        } catch (Exception e11) {
            e11.printStackTrace();
            return -1;
        }
    }

    @Override // com.ksyun.media.streamer.capture.audio.InterfaceC28329a
    /* renamed from: a */
    public int mo113890a(ByteBuffer byteBuffer, int i11) {
        int i12 = this.f107021b.read(byteBuffer, i11);
        if (i12 > 0) {
            byteBuffer.limit(i12);
            byteBuffer.rewind();
            if (this.f107023d) {
                long jNanoTime = System.nanoTime() / 1000;
                ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
                int i13 = 0;
                while (true) {
                    if (i13 >= shortBufferAsShortBuffer.limit()) {
                        break;
                    }
                    if (shortBufferAsShortBuffer.get(i13) >= 8191) {
                        Log.i(f107020a, "Latency measured : " + ((int) ((jNanoTime - this.f107024e) / 1000)) + " ms");
                        break;
                    }
                    i13++;
                }
                for (int i14 = 0; i14 < shortBufferAsShortBuffer.limit(); i14++) {
                    shortBufferAsShortBuffer.put(i14, (short) 0);
                }
                if (jNanoTime - this.f107024e >= 5000000) {
                    this.f107024e = jNanoTime;
                    shortBufferAsShortBuffer.put(0, C35669r0.f133702c);
                }
                shortBufferAsShortBuffer.rewind();
                return i12;
            }
            if (this.f107022c != 1.0f) {
                ShortBuffer shortBufferAsShortBuffer2 = byteBuffer.asShortBuffer();
                for (int i15 = 0; i15 < shortBufferAsShortBuffer2.limit(); i15++) {
                    shortBufferAsShortBuffer2.put(i15, m113897a((int) (shortBufferAsShortBuffer2.get(i15) * this.f107022c)));
                }
                shortBufferAsShortBuffer2.rewind();
            }
        }
        return i12;
    }

    @Override // com.ksyun.media.streamer.capture.audio.InterfaceC28329a
    /* renamed from: a */
    public void mo113892a(boolean z11) {
        this.f107023d = z11;
    }
}
