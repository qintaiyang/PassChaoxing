package io.agora.rtc2.live;

import com.ksyun.media.streamer.kit.StreamerConstants;
import com.p457uc.crashsdk.export.LogType;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class LiveInjectStreamConfig {
    public int width = 0;
    public int height = 0;
    public int videoGop = 30;
    public int videoFramerate = 15;
    public int videoBitrate = 400;
    public AudioSampleRateType audioSampleRate = AudioSampleRateType.TYPE_44100;
    public int audioBitrate = 48;
    public int audioChannels = 1;

    public enum AudioSampleRateType {
        TYPE_32000(LogType.UNEXP_KNOWN_REASON),
        TYPE_44100(StreamerConstants.DEFAULT_AUDIO_SAMPLE_RATE),
        TYPE_48000(48000);

        private int value;

        public static int getValue(AudioSampleRateType type) {
            return type.value;
        }

        AudioSampleRateType(int v11) {
            this.value = v11;
        }
    }
}
