package androidx.test.services.events.run;

import android.os.Parcel;
import androidx.annotation.NonNull;
import androidx.test.internal.util.Checks;
import androidx.test.services.events.FailureInfo;
import androidx.test.services.events.TestCaseInfo;
import androidx.test.services.events.run.TestRunEvent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class TestFailureEvent extends TestRunEventWithTestCase {

    @NonNull
    public final FailureInfo failure;

    public TestFailureEvent(@NonNull TestCaseInfo testCase, @NonNull FailureInfo failure) {
        super(testCase);
        Checks.checkNotNull(failure, "failure cannot be null");
        this.failure = failure;
    }

    @Override // androidx.test.services.events.run.TestRunEventWithTestCase, androidx.test.services.events.run.TestRunEvent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, 0);
        this.failure.writeToParcel(parcel, 0);
    }

    @Override // androidx.test.services.events.run.TestRunEvent
    public TestRunEvent.EventType instanceType() {
        return TestRunEvent.EventType.TEST_FAILURE;
    }

    public TestFailureEvent(Parcel source) {
        super(source);
        this.failure = new FailureInfo(source);
    }
}
