package com.ksyun.media.streamer.publisher;

import androidx.annotation.NonNull;
import com.ksyun.media.streamer.framework.AudioPacket;
import com.ksyun.media.streamer.framework.ImgPacket;
import com.ksyun.media.streamer.framework.PinAdapter;
import com.ksyun.media.streamer.framework.SinkPin;
import com.ksyun.media.streamer.logstats.StatsConstant;
import com.ksyun.media.streamer.logstats.StatsLogReport;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class PublisherMgt {

    /* renamed from: a */
    private static final String f107983a = "PublisherMgt";

    /* renamed from: c */
    private PinAdapter<AudioPacket> f107985c = new PinAdapter<>();

    /* renamed from: d */
    private PinAdapter<ImgPacket> f107986d = new PinAdapter<>();

    /* renamed from: b */
    private List<Publisher> f107984b = new LinkedList();

    public void addPublisher(@NonNull Publisher publisher) {
        if (this.f107984b.contains(publisher)) {
            return;
        }
        this.f107984b.add(publisher);
        this.f107985c.mSrcPin.connect(publisher.getAudioSink());
        this.f107986d.mSrcPin.connect(publisher.getVideoSink());
    }

    public SinkPin<AudioPacket> getAudioSink() {
        return this.f107985c.mSinkPin;
    }

    public SinkPin<ImgPacket> getVideoSink() {
        return this.f107986d.mSinkPin;
    }

    public void removePublisher(Publisher publisher) {
        this.f107984b.remove(publisher);
        this.f107985c.mSrcPin.disconnect(publisher.getAudioSink(), false);
        this.f107986d.mSrcPin.disconnect(publisher.getVideoSink(), false);
    }

    public void setAudioOnly(boolean z11) {
        Iterator<Publisher> it = this.f107984b.iterator();
        while (it.hasNext()) {
            it.next().setAudioOnly(z11);
        }
        if (z11) {
            StatsLogReport.getInstance().updateFunctionPoint(StatsConstant.FUNCTION_AUDIOONLY);
        }
    }

    public void setVideoOnly(boolean z11) {
        Iterator<Publisher> it = this.f107984b.iterator();
        while (it.hasNext()) {
            it.next().setVideoOnly(z11);
        }
    }
}
