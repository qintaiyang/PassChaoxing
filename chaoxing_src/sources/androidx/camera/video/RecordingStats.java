package androidx.camera.video;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.util.Preconditions;
import p950sw.InterfaceC40103c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC40103c
@RequiresApi(21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class RecordingStats {
    @NonNull
    /* renamed from: of */
    public static RecordingStats m1442of(long j11, long j12, @NonNull AudioStats audioStats) {
        Preconditions.checkArgument(j11 >= 0, "duration must be positive value.");
        Preconditions.checkArgument(j12 >= 0, "bytes must be positive value.");
        return new AutoValue_RecordingStats(j11, j12, audioStats);
    }

    @NonNull
    public abstract AudioStats getAudioStats();

    public abstract long getNumBytesRecorded();

    public abstract long getRecordedDurationNanos();
}
