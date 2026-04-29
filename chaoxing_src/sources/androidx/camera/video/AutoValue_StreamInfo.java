package androidx.camera.video;

import androidx.annotation.NonNull;
import androidx.camera.video.StreamInfo;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class AutoValue_StreamInfo extends StreamInfo {

    /* renamed from: id */
    private final int f1257id;
    private final StreamInfo.StreamState streamState;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof StreamInfo) {
            StreamInfo streamInfo = (StreamInfo) obj;
            if (this.f1257id == streamInfo.getId() && this.streamState.equals(streamInfo.getStreamState())) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.video.StreamInfo
    public int getId() {
        return this.f1257id;
    }

    @Override // androidx.camera.video.StreamInfo
    @NonNull
    public StreamInfo.StreamState getStreamState() {
        return this.streamState;
    }

    public int hashCode() {
        return ((this.f1257id ^ 1000003) * 1000003) ^ this.streamState.hashCode();
    }

    public String toString() {
        return "StreamInfo{id=" + this.f1257id + ", streamState=" + this.streamState + C37850f.f139769d;
    }

    public AutoValue_StreamInfo(int i11, StreamInfo.StreamState streamState) {
        this.f1257id = i11;
        if (streamState != null) {
            this.streamState = streamState;
            return;
        }
        throw new NullPointerException("Null streamState");
    }
}
