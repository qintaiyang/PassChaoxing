package androidx.test.services.events.run;

import android.os.Parcel;
import androidx.annotation.NonNull;
import androidx.test.internal.util.Checks;
import androidx.test.services.events.TestCaseInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class TestRunEventWithTestCase extends TestRunEvent {

    @NonNull
    public final TestCaseInfo testCase;

    public TestRunEventWithTestCase(Parcel source) {
        this.testCase = new TestCaseInfo(source);
    }

    public TestRunEventWithTestCase(@NonNull TestCaseInfo testCase) {
        Checks.checkNotNull(testCase, "testCase cannot be null");
        this.testCase = testCase;
    }

    @Override // androidx.test.services.events.run.TestRunEvent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        this.testCase.writeToParcel(parcel, i11);
    }
}
