package io.agora.rtc2.audio;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AdvancedAudioOptions {
    public AudioProcessingChannelsEnum audioProcessingChannels;

    public enum AudioProcessingChannelsEnum {
        AGORA_AUDIO_MONO_PROCESSING(1),
        AGORA_AUDIO_STEREO_PROCESSING(2);

        private int value;

        public int getValue() {
            return this.value;
        }

        AudioProcessingChannelsEnum(int v11) {
            this.value = v11;
        }
    }

    public AdvancedAudioOptions() {
        this.audioProcessingChannels = AudioProcessingChannelsEnum.AGORA_AUDIO_MONO_PROCESSING;
    }

    public AdvancedAudioOptions(AudioProcessingChannelsEnum channels) {
        this.audioProcessingChannels = channels;
    }
}
