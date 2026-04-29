package androidx.test.services.events.platform;

import android.os.Parcel;
import androidx.annotation.NonNull;
import androidx.test.internal.util.Checks;
import androidx.test.services.events.TestCaseInfo;
import androidx.test.services.events.TestStatus;
import androidx.test.services.events.TimeStamp;
import androidx.test.services.events.platform.TestPlatformEvent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class TestCaseFinishedEvent extends TestPlatformEvent {

    @NonNull
    public final TestCaseInfo testCase;

    @NonNull
    public final TestStatus testStatus;

    @NonNull
    public final TimeStamp timeStamp;

    public TestCaseFinishedEvent(@NonNull TestCaseInfo testCase, @NonNull TestStatus testStatus, @NonNull TimeStamp timeStamp) {
        this.testCase = (TestCaseInfo) Checks.checkNotNull(testCase, "testCase cannot be null");
        this.testStatus = (TestStatus) Checks.checkNotNull(testStatus, "testStatus cannot be null");
        this.timeStamp = (TimeStamp) Checks.checkNotNull(timeStamp, "timeStamp cannot be null");
    }

    @Override // androidx.test.services.events.platform.TestPlatformEvent
    public TestPlatformEvent.EventType instanceType() {
        return TestPlatformEvent.EventType.TEST_CASE_FINISHED;
    }

    @Override // androidx.test.services.events.platform.TestPlatformEvent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        this.testCase.writeToParcel(parcel, i11);
        this.testStatus.writeToParcel(parcel, i11);
        this.timeStamp.writeToParcel(parcel, i11);
    }

    public TestCaseFinishedEvent(Parcel source) {
        this.testCase = new TestCaseInfo(source);
        this.testStatus = new TestStatus(source);
        this.timeStamp = new TimeStamp(source);
    }
}
