package androidx.test.orchestrator.junit;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ParcelableResult implements Parcelable {
    public static final Parcelable.Creator<ParcelableResult> CREATOR = new Parcelable.Creator<ParcelableResult>() { // from class: androidx.test.orchestrator.junit.ParcelableResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ParcelableResult createFromParcel(Parcel in2) {
            return new ParcelableResult(in2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ParcelableResult[] newArray(int size) {
            return new ParcelableResult[size];
        }
    };
    private final List<ParcelableFailure> failures;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ParcelableResult(List<ParcelableFailure> failures) {
        this.failures = failures;
    }

    public int getFailureCount() {
        return this.failures.size();
    }

    public List<ParcelableFailure> getFailures() {
        return this.failures;
    }

    public boolean wasSuccessful() {
        return this.failures.isEmpty();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeArray(this.failures.toArray());
    }

    public ParcelableResult(Result result) {
        this.failures = new ArrayList();
        Iterator<Failure> it = result.getFailures().iterator();
        while (it.hasNext()) {
            this.failures.add(new ParcelableFailure(it.next()));
        }
    }

    private ParcelableResult(Parcel in2) {
        this.failures = new ArrayList();
        for (Object obj : in2.readArray(ParcelableFailure[].class.getClassLoader())) {
            this.failures.add((ParcelableFailure) obj);
        }
    }
}
