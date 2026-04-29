package androidx.test.orchestrator.junit;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.test.services.events.internal.StackTrimmer;
import org.junit.runner.notification.Failure;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ParcelableFailure implements Parcelable {
    public static final Parcelable.Creator<ParcelableFailure> CREATOR = new Parcelable.Creator<ParcelableFailure>() { // from class: androidx.test.orchestrator.junit.ParcelableFailure.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ParcelableFailure createFromParcel(Parcel in2) {
            return new ParcelableFailure(in2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ParcelableFailure[] newArray(int size) {
            return new ParcelableFailure[size];
        }
    };
    private static final int MAX_STREAM_LENGTH = 16384;
    private static final String TAG = "ParcelableFailure";
    private final ParcelableDescription description;
    private final String trace;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ParcelableFailure(Failure failure) {
        this.description = new ParcelableDescription(failure.getDescription());
        this.trace = StackTrimmer.getTrimmedStackTrace(failure);
    }

    private static String trimToLength(String trace) {
        if (!trace.endsWith("\n")) {
            trace = trace + "\n";
        }
        if (trace.length() <= 16384) {
            return trace;
        }
        Log.i(TAG, String.format("Stack trace too long, trimmed to first %s characters.", 16383));
        return trace.substring(0, 16383) + "\n";
    }

    public ParcelableDescription getDescription() {
        return this.description;
    }

    public String getTrace() {
        return this.trace;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeParcelable(this.description, 0);
        out.writeString(this.trace);
    }

    private ParcelableFailure(Parcel in2) {
        this.description = (ParcelableDescription) in2.readParcelable(ParcelableDescription.class.getClassLoader());
        this.trace = in2.readString();
    }

    public ParcelableFailure(ParcelableDescription description, Throwable t11) {
        this(description, t11.getMessage());
    }

    public ParcelableFailure(ParcelableDescription description, String message) {
        this.description = description;
        this.trace = trimToLength(message);
    }
}
