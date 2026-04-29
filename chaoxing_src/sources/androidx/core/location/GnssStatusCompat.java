package androidx.core.location;

import android.annotation.SuppressLint;
import android.location.GnssStatus;
import android.location.GpsStatus;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import com.chaoxing.study.screencast.view.RockerView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class GnssStatusCompat {

    @SuppressLint({"InlinedApi"})
    public static final int CONSTELLATION_BEIDOU = 5;

    @SuppressLint({"InlinedApi"})
    public static final int CONSTELLATION_GALILEO = 6;

    @SuppressLint({"InlinedApi"})
    public static final int CONSTELLATION_GLONASS = 3;

    @SuppressLint({"InlinedApi"})
    public static final int CONSTELLATION_GPS = 1;

    @SuppressLint({"InlinedApi"})
    public static final int CONSTELLATION_IRNSS = 7;

    @SuppressLint({"InlinedApi"})
    public static final int CONSTELLATION_QZSS = 4;

    @SuppressLint({"InlinedApi"})
    public static final int CONSTELLATION_SBAS = 2;

    @SuppressLint({"InlinedApi"})
    public static final int CONSTELLATION_UNKNOWN = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface ConstellationType {
    }

    @NonNull
    @RequiresApi(24)
    public static GnssStatusCompat wrap(@NonNull GnssStatus gnssStatus) {
        return new GnssStatusWrapper(gnssStatus);
    }

    @FloatRange(from = 0.0d, m969to = RockerView.f94182F)
    public abstract float getAzimuthDegrees(@IntRange(from = 0) int i11);

    @FloatRange(from = 0.0d, m969to = 63.0d)
    public abstract float getBasebandCn0DbHz(@IntRange(from = 0) int i11);

    @FloatRange(from = 0.0d)
    public abstract float getCarrierFrequencyHz(@IntRange(from = 0) int i11);

    @FloatRange(from = 0.0d, m969to = 63.0d)
    public abstract float getCn0DbHz(@IntRange(from = 0) int i11);

    public abstract int getConstellationType(@IntRange(from = 0) int i11);

    @FloatRange(from = -90.0d, m969to = 90.0d)
    public abstract float getElevationDegrees(@IntRange(from = 0) int i11);

    @IntRange(from = 0)
    public abstract int getSatelliteCount();

    @IntRange(from = 1, m970to = 200)
    public abstract int getSvid(@IntRange(from = 0) int i11);

    public abstract boolean hasAlmanacData(@IntRange(from = 0) int i11);

    public abstract boolean hasBasebandCn0DbHz(@IntRange(from = 0) int i11);

    public abstract boolean hasCarrierFrequencyHz(@IntRange(from = 0) int i11);

    public abstract boolean hasEphemerisData(@IntRange(from = 0) int i11);

    public abstract boolean usedInFix(@IntRange(from = 0) int i11);

    @NonNull
    @SuppressLint({"ReferencesDeprecated"})
    public static GnssStatusCompat wrap(@NonNull GpsStatus gpsStatus) {
        return new GpsStatusWrapper(gpsStatus);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class Callback {
        public void onStarted() {
        }

        public void onStopped() {
        }

        public void onFirstFix(@IntRange(from = 0) int i11) {
        }

        public void onSatelliteStatusChanged(@NonNull GnssStatusCompat gnssStatusCompat) {
        }
    }
}
