package org.webrtc.audio;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class LegacyAudioDeviceModule implements AudioDeviceModule {
    @Override // org.webrtc.audio.AudioDeviceModule
    public long getNativeAudioDeviceModulePointer() {
        return 0L;
    }

    @Override // org.webrtc.audio.AudioDeviceModule
    public void setMicrophoneMute(boolean z11) {
        org.webrtc.voiceengine.WebRtcAudioRecord.setMicrophoneMute(z11);
    }

    @Override // org.webrtc.audio.AudioDeviceModule
    public void setSpeakerMute(boolean z11) {
        org.webrtc.voiceengine.WebRtcAudioTrack.setSpeakerMute(z11);
    }

    @Override // org.webrtc.audio.AudioDeviceModule
    public void release() {
    }
}
