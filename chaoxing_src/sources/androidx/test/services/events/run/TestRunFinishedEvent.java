package androidx.test.services.events.run;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.test.internal.util.Checks;
import androidx.test.services.events.FailureInfo;
import androidx.test.services.events.run.TestRunEvent;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class TestRunFinishedEvent extends TestRunEvent {
    public final int count;

    @NonNull
    public final List<FailureInfo> failures;
    public final int ignoreCount;
    public final long runTime;

    public TestRunFinishedEvent(int count, int ignoreCount, long runTime, @NonNull List<FailureInfo> failures) {
        Checks.checkNotNull(failures, "failures cannot be null");
        this.count = count;
        this.ignoreCount = ignoreCount;
        this.runTime = runTime;
        this.failures = failures;
    }

    @Override // androidx.test.services.events.run.TestRunEvent
    public TestRunEvent.EventType instanceType() {
        return TestRunEvent.EventType.FINISHED;
    }

    @Override // androidx.test.services.events.run.TestRunEvent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeInt(this.count);
        parcel.writeInt(this.ignoreCount);
        parcel.writeLong(this.runTime);
        parcel.writeParcelableArray((FailureInfo[]) this.failures.toArray(new FailureInfo[0]), i11);
    }

    public TestRunFinishedEvent(Parcel source) {
        this.count = source.readInt();
        this.ignoreCount = source.readInt();
        this.runTime = source.readLong();
        this.failures = new ArrayList();
        for (Parcelable parcelable : source.readParcelableArray(FailureInfo[].class.getClassLoader())) {
            this.failures.add((FailureInfo) parcelable);
        }
    }
}
