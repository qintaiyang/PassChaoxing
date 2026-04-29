package androidx.camera.video.internal.workaround;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.Logger;
import androidx.camera.core.impl.Timebase;
import androidx.camera.video.internal.encoder.TimeProvider;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class VideoTimebaseConverter {
    private static final String TAG = "VideoTimebaseConverter";
    private Timebase mInputTimebase;
    private final TimeProvider mTimeProvider;
    private long mUptimeToRealtimeOffsetUs = -1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: androidx.camera.video.internal.workaround.VideoTimebaseConverter$1 */
    public static /* synthetic */ class C09151 {
        static final /* synthetic */ int[] $SwitchMap$androidx$camera$core$impl$Timebase;

        static {
            int[] iArr = new int[Timebase.values().length];
            $SwitchMap$androidx$camera$core$impl$Timebase = iArr;
            try {
                iArr[Timebase.REALTIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$androidx$camera$core$impl$Timebase[Timebase.UPTIME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private long calculateUptimeToRealtimeOffsetUs() {
        long j11 = Long.MAX_VALUE;
        long j12 = 0;
        for (int i11 = 0; i11 < 3; i11++) {
            long jUptimeUs = this.mTimeProvider.uptimeUs();
            long jRealtimeUs = this.mTimeProvider.realtimeUs();
            long jUptimeUs2 = this.mTimeProvider.uptimeUs();
            long j13 = jUptimeUs2 - jUptimeUs;
            if (i11 == 0 || j13 < j11) {
                j12 = jRealtimeUs - ((jUptimeUs + jUptimeUs2) >> 1);
                j11 = j13;
            }
        }
        return Math.max(0L, j12);
    }

    private boolean isCloseToRealtime(long j11) {
        return Math.abs(j11 - this.mTimeProvider.realtimeUs()) < Math.abs(j11 - this.mTimeProvider.uptimeUs());
    }

    public long convertToUptimeUs(long j11) {
        if (this.mInputTimebase == null) {
            if (isCloseToRealtime(j11)) {
                Logger.m1216w(TAG, "Detected video buffer timestamp is close to realtime.");
                this.mInputTimebase = Timebase.REALTIME;
            } else {
                this.mInputTimebase = Timebase.UPTIME;
            }
        }
        int i11 = C09151.$SwitchMap$androidx$camera$core$impl$Timebase[this.mInputTimebase.ordinal()];
        if (i11 == 1) {
            if (this.mUptimeToRealtimeOffsetUs == -1) {
                this.mUptimeToRealtimeOffsetUs = calculateUptimeToRealtimeOffsetUs();
            }
            return j11 - this.mUptimeToRealtimeOffsetUs;
        }
        if (i11 == 2) {
            return j11;
        }
        throw new AssertionError("Unknown timebase: " + this.mInputTimebase);
    }

    public VideoTimebaseConverter(@NonNull TimeProvider timeProvider, @Nullable Timebase timebase) {
        this.mTimeProvider = timeProvider;
        this.mInputTimebase = timebase;
    }
}
