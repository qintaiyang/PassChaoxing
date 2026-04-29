package com.ksyun.media.streamer.encoder;

import com.ksyun.media.streamer.encoder.Encoder;
import com.ksyun.media.streamer.framework.AudioBufFrame;
import com.ksyun.media.streamer.framework.AudioCodecFormat;
import com.ksyun.media.streamer.framework.AudioPacket;
import com.ksyun.media.streamer.framework.PinAdapter;
import com.ksyun.media.streamer.framework.SinkPin;
import com.ksyun.media.streamer.framework.SrcPin;
import com.ksyun.media.streamer.logstats.StatsLogReport;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AudioEncoderMgt {
    public static final int METHOD_HARDWARE = 2;
    public static final int METHOD_SOFTWARE = 3;

    /* renamed from: a */
    private static final String f107332a = "AudioEncoderMgt";

    /* renamed from: d */
    private Encoder<AudioBufFrame, AudioPacket> f107335d;

    /* renamed from: f */
    private AudioCodecFormat f107337f;

    /* renamed from: g */
    private Encoder.EncoderListener f107338g;

    /* renamed from: b */
    private PinAdapter<AudioBufFrame> f107333b = new PinAdapter<>();

    /* renamed from: c */
    private PinAdapter<AudioPacket> f107334c = new PinAdapter<>();

    /* renamed from: e */
    private int f107336e = 3;

    /* renamed from: a */
    private int m114090a(int i11) {
        return i11 == 2 ? 2 : 3;
    }

    public synchronized int getEncodeMethod() {
        return this.f107336e;
    }

    public synchronized Encoder getEncoder() {
        return this.f107335d;
    }

    @Deprecated
    public synchronized void setEncodeFormat(AudioEncodeFormat audioEncodeFormat) {
        if (audioEncodeFormat != null) {
            setEncodeFormat(new AudioCodecFormat(audioEncodeFormat));
        }
    }

    public synchronized void setEncodeMethod(int i11) {
        try {
            int iM114090a = m114090a(i11);
            if (iM114090a == this.f107336e) {
                return;
            }
            this.f107335d.mSrcPin.disconnect(false);
            this.f107333b.mSrcPin.disconnect(false);
            this.f107335d.release();
            this.f107336e = iM114090a;
            if (iM114090a == 2) {
                this.f107335d = new MediaCodecAudioEncoder();
            } else {
                this.f107335d = new AVCodecAudioEncoder();
            }
            AudioCodecFormat audioCodecFormat = this.f107337f;
            if (audioCodecFormat != null) {
                this.f107335d.configure(audioCodecFormat);
            }
            Encoder.EncoderListener encoderListener = this.f107338g;
            if (encoderListener != null) {
                this.f107335d.setEncoderListener(encoderListener);
            }
            this.f107333b.mSrcPin.connect(this.f107335d.mSinkPin);
            this.f107335d.mSrcPin.connect(this.f107334c.mSinkPin);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void setEncoderListener(Encoder.EncoderListener encoderListener) {
        this.f107338g = encoderListener;
        this.f107335d.setEncoderListener(encoderListener);
    }

    public SinkPin<AudioBufFrame> getSinkPin() {
        return this.f107333b.mSinkPin;
    }

    public SrcPin<AudioPacket> getSrcPin() {
        return this.f107334c.mSrcPin;
    }

    public AudioEncoderMgt() {
        AVCodecAudioEncoder aVCodecAudioEncoder = new AVCodecAudioEncoder();
        this.f107335d = aVCodecAudioEncoder;
        this.f107333b.mSrcPin.connect(aVCodecAudioEncoder.mSinkPin);
        this.f107335d.mSrcPin.connect(this.f107334c.mSinkPin);
    }

    public synchronized void setEncodeFormat(AudioCodecFormat audioCodecFormat) {
        this.f107337f = audioCodecFormat;
        this.f107335d.configure(audioCodecFormat);
        StatsLogReport.getInstance().setAudioSampleRateInHz(this.f107337f.sampleRate);
        StatsLogReport.getInstance().setAudioEncodeProfile(this.f107337f.profile);
        StatsLogReport.getInstance().setAudioChannels(this.f107337f.channels);
    }
}
