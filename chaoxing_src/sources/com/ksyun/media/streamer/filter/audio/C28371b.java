package com.ksyun.media.streamer.filter.audio;

import androidx.annotation.Nullable;
import com.ksyun.media.streamer.framework.AudioBufFormat;
import com.ksyun.media.streamer.framework.AudioBufFrame;
import com.ksyun.media.streamer.framework.SinkPin;
import com.ksyun.media.streamer.framework.SrcPin;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.streamer.filter.audio.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28371b extends SrcPin<AudioBufFrame> {
    @Override // com.ksyun.media.streamer.framework.SrcPin
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public synchronized void onFrameAvailable(AudioBufFrame audioBufFrame) {
        super.onFrameAvailable(audioBufFrame);
        if ((audioBufFrame.flags & 65536) != 0) {
            this.f107841d = null;
        }
    }

    @Override // com.ksyun.media.streamer.framework.SrcPin
    public synchronized void disconnect(@Nullable SinkPin<AudioBufFrame> sinkPin, boolean z11) {
        try {
            Object obj = this.f107841d;
            if (obj != null) {
                AudioBufFrame audioBufFrame = new AudioBufFrame((AudioBufFormat) obj, null, 0L);
                audioBufFrame.flags |= 65536;
                if (sinkPin != null) {
                    sinkPin.onFrameAvailable(audioBufFrame);
                } else {
                    Iterator it = this.f107839b.iterator();
                    while (it.hasNext()) {
                        ((SinkPin) it.next()).onFrameAvailable(audioBufFrame);
                    }
                }
            }
            super.disconnect(sinkPin, z11);
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
