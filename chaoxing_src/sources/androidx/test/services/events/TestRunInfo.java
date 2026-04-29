package androidx.test.services.events;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.test.internal.util.Checks;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class TestRunInfo implements Parcelable {
    public static final Parcelable.Creator<TestRunInfo> CREATOR = new Parcelable.Creator<TestRunInfo>() { // from class: androidx.test.services.events.TestRunInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TestRunInfo createFromParcel(Parcel source) {
            return new TestRunInfo(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TestRunInfo[] newArray(int size) {
            return new TestRunInfo[size];
        }
    };

    @NonNull
    public final List<TestCaseInfo> testCases;

    @NonNull
    public final String testRunName;

    public TestRunInfo(@NonNull String testRunName, @NonNull List<TestCaseInfo> testCases) {
        this.testRunName = (String) Checks.checkNotNull(testRunName, "testRunName cannot be null");
        this.testCases = (List) Checks.checkNotNull(testCases, "testCases cannot be null");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.testRunName);
        parcel.writeTypedList(this.testCases);
    }

    public TestRunInfo(@NonNull Parcel source) {
        Checks.checkNotNull(source, "source cannot be null");
        this.testRunName = (String) Checks.checkNotNull(source.readString(), "className cannot be null");
        ArrayList arrayList = new ArrayList();
        this.testCases = arrayList;
        source.readTypedList(arrayList, TestCaseInfo.CREATOR);
    }
}
