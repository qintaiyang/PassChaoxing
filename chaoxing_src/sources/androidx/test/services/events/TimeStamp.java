package androidx.test.services.events;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.test.internal.util.Checks;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class TimeStamp implements Parcelable {
    public static final Parcelable.Creator<TimeStamp> CREATOR = new Parcelable.Creator<TimeStamp>() { // from class: androidx.test.services.events.TimeStamp.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TimeStamp createFromParcel(Parcel source) {
            return new TimeStamp(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TimeStamp[] newArray(int size) {
            return new TimeStamp[size];
        }
    };

    @NonNull
    public final Integer nanos;

    @NonNull
    public final Long seconds;

    public TimeStamp(@NonNull Long seconds, @NonNull Integer nanos) {
        this.seconds = (Long) Checks.checkNotNull(seconds, "seconds cannot be null");
        this.nanos = (Integer) Checks.checkNotNull(nanos, "nanos cannot be null");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeLong(this.seconds.longValue());
        parcel.writeInt(this.nanos.intValue());
    }

    public static TimeStamp now() {
        long jNanoTime = System.nanoTime();
        long seconds = TimeUnit.NANOSECONDS.toSeconds(jNanoTime);
        return new TimeStamp(Long.valueOf(seconds), Integer.valueOf((int) (jNanoTime - TimeUnit.SECONDS.toNanos(seconds))));
    }

    public TimeStamp(@NonNull Parcel source) {
        Checks.checkNotNull(source, "source cannot be null");
        this.seconds = (Long) Checks.checkNotNull(Long.valueOf(source.readLong()), "seconds cannot be null");
        this.nanos = (Integer) Checks.checkNotNull(Integer.valueOf(source.readInt()), "nanos cannot be null");
    }
}
