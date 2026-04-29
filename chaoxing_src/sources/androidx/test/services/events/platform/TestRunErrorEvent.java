package androidx.test.services.events.platform;

import android.os.Parcel;
import androidx.annotation.NonNull;
import androidx.test.internal.util.Checks;
import androidx.test.services.events.ErrorInfo;
import androidx.test.services.events.TestRunInfo;
import androidx.test.services.events.TimeStamp;
import androidx.test.services.events.platform.TestPlatformEvent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class TestRunErrorEvent extends TestPlatformEvent {

    @NonNull
    public final ErrorInfo error;

    @NonNull
    public final TestRunInfo testRun;

    @NonNull
    public final TimeStamp timeStamp;

    public TestRunErrorEvent(@NonNull TestRunInfo testRun, @NonNull ErrorInfo error, @NonNull TimeStamp timeStamp) {
        this.testRun = (TestRunInfo) Checks.checkNotNull(testRun, "testRun cannot be null");
        this.error = (ErrorInfo) Checks.checkNotNull(error, "error cannot be null");
        this.timeStamp = (TimeStamp) Checks.checkNotNull(timeStamp, "timeStamp cannot be null");
    }

    @Override // androidx.test.services.events.platform.TestPlatformEvent
    public TestPlatformEvent.EventType instanceType() {
        return TestPlatformEvent.EventType.TEST_RUN_ERROR;
    }

    @Override // androidx.test.services.events.platform.TestPlatformEvent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        this.testRun.writeToParcel(parcel, i11);
        this.error.writeToParcel(parcel, i11);
        this.timeStamp.writeToParcel(parcel, i11);
    }

    public TestRunErrorEvent(Parcel source) {
        this.testRun = new TestRunInfo(source);
        this.error = new ErrorInfo(source);
        this.timeStamp = new TimeStamp(source);
    }
}
