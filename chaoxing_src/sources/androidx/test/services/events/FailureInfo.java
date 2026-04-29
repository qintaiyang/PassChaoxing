package androidx.test.services.events;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.test.internal.util.Checks;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class FailureInfo implements Parcelable {
    public static final Parcelable.Creator<FailureInfo> CREATOR = new Parcelable.Creator<FailureInfo>() { // from class: androidx.test.services.events.FailureInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FailureInfo createFromParcel(Parcel source) {
            return new FailureInfo(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FailureInfo[] newArray(int size) {
            return new FailureInfo[size];
        }
    };

    @Nullable
    public final String failureMessage;

    @Nullable
    public final String failureType;

    @NonNull
    public final String stackTrace;

    @NonNull
    public final TestCaseInfo testCase;

    public FailureInfo(@Nullable String failureMessage, @Nullable String failureType, @NonNull String stackTrace, @NonNull TestCaseInfo testCase) {
        Checks.checkNotNull(stackTrace, "stackTrace cannot be null");
        Checks.checkNotNull(testCase, "testCase cannot be null");
        this.failureMessage = failureMessage;
        this.failureType = failureType;
        this.stackTrace = stackTrace;
        this.testCase = testCase;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.failureMessage);
        parcel.writeString(this.failureType);
        parcel.writeString(this.stackTrace);
        parcel.writeParcelable(this.testCase, i11);
    }

    public FailureInfo(@NonNull Parcel source) {
        Checks.checkNotNull(source, "source cannot be null");
        this.failureMessage = source.readString();
        this.failureType = source.readString();
        this.stackTrace = source.readString();
        this.testCase = (TestCaseInfo) source.readParcelable(TestCaseInfo.class.getClassLoader());
    }
}
