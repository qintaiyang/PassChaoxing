package com.ksyun.media.streamer.filter.audio;

import com.ksyun.media.streamer.framework.AudioBufFrame;
import com.ksyun.media.streamer.framework.PinAdapter;
import com.ksyun.media.streamer.framework.SinkPin;
import com.ksyun.media.streamer.framework.SrcPin;
import com.ksyun.media.streamer.logstats.StatsLogReport;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AudioFilterMgt {

    /* renamed from: a */
    private static final String f107529a = "AudioFilterMgt";

    /* renamed from: c */
    private PinAdapter<AudioBufFrame> f107531c;

    /* renamed from: d */
    private LinkedList<AudioFilterBase> f107532d;

    /* renamed from: e */
    private final Object f107533e = new Object();

    /* renamed from: b */
    private PinAdapter<AudioBufFrame> f107530b = new C28370a();

    public synchronized List<AudioFilterBase> getFilter() {
        return this.f107532d;
    }

    public void setFilter(AudioFilterBase audioFilterBase) {
        LinkedList linkedList;
        if (audioFilterBase != null) {
            linkedList = new LinkedList();
            linkedList.add(audioFilterBase);
        } else {
            linkedList = null;
        }
        setFilter(linkedList);
    }

    /* renamed from: a */
    private void m114190a(List<? extends AudioFilterBase> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (list.get(i11) != null) {
                if (list.get(i11) instanceof AudioReverbFilter) {
                    AudioReverbFilter audioReverbFilter = (AudioReverbFilter) list.get(i11);
                    audioReverbFilter.setTakeEffect(true);
                    StatsLogReport.getInstance().updateAudioFilterType(audioReverbFilter.getClass().getSimpleName(), String.valueOf(audioReverbFilter.getReverbType()));
                } else {
                    StatsLogReport.getInstance().updateAudioFilterType(list.get(i11).getClass().getSimpleName());
                }
            }
        }
    }

    public SinkPin<AudioBufFrame> getSinkPin() {
        return this.f107530b.mSinkPin;
    }

    public SrcPin<AudioBufFrame> getSrcPin() {
        return this.f107531c.mSrcPin;
    }

    public AudioFilterMgt() {
        C28370a c28370a = new C28370a();
        this.f107531c = c28370a;
        this.f107530b.mSrcPin.connect(c28370a.mSinkPin);
        this.f107532d = new LinkedList<>();
    }

    public void setFilter(AudioFilterBase[] audioFilterBaseArr) {
        LinkedList linkedList;
        if (audioFilterBaseArr == null || audioFilterBaseArr.length <= 0) {
            linkedList = null;
        } else {
            linkedList = new LinkedList();
            Collections.addAll(linkedList, audioFilterBaseArr);
        }
        setFilter(linkedList);
    }

    public synchronized void setFilter(List<? extends AudioFilterBase> list) {
        synchronized (this.f107533e) {
            try {
                if (!this.f107532d.isEmpty()) {
                    LinkedList<AudioFilterBase> linkedList = this.f107532d;
                    linkedList.get(linkedList.size() - 1).getSrcPin().disconnect(false);
                    this.f107530b.mSrcPin.disconnect(true);
                    this.f107532d.clear();
                } else if (list != null && !list.isEmpty()) {
                    this.f107530b.mSrcPin.disconnect(false);
                }
                if (list != null && !list.isEmpty()) {
                    this.f107530b.mSrcPin.connect(list.get(0).getSinkPin());
                    for (int i11 = 1; i11 < list.size(); i11++) {
                        list.get(i11 - 1).getSrcPin().connect(list.get(i11).getSinkPin());
                    }
                    list.get(list.size() - 1).getSrcPin().connect(this.f107531c.mSinkPin);
                    this.f107532d.addAll(list);
                } else {
                    this.f107530b.mSrcPin.connect(this.f107531c.mSinkPin);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        m114190a(list);
    }
}
