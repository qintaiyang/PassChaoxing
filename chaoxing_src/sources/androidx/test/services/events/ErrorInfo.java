package androidx.test.services.events;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.test.internal.util.Checks;
import androidx.test.services.events.internal.StackTrimmer;
import org.junit.runner.notification.Failure;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ErrorInfo implements Parcelable {
    public static final Parcelable.Creator<ErrorInfo> CREATOR = new Parcelable.Creator<ErrorInfo>() { // from class: androidx.test.services.events.ErrorInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ErrorInfo createFromParcel(Parcel source) {
            return new ErrorInfo(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ErrorInfo[] newArray(int size) {
            return new ErrorInfo[size];
        }
    };

    @Nullable
    public final String errorMessage;

    @Nullable
    public final String errorType;

    @NonNull
    public final String stackTrace;

    public ErrorInfo(@Nullable String errorMessage, @Nullable String errorType, @NonNull String stackTrace) {
        this.errorMessage = errorMessage;
        this.errorType = errorType;
        this.stackTrace = (String) Checks.checkNotNull(stackTrace, "stackTrace cannot be null");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static ErrorInfo createFromFailure(Failure failure) {
        return new ErrorInfo(StackTrimmer.getTrimmedMessage(failure), failure.getException().getClass().getName(), StackTrimmer.getTrimmedStackTrace(failure));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.errorMessage);
        parcel.writeString(this.errorType);
        parcel.writeString(this.stackTrace);
    }

    public ErrorInfo(@NonNull Parcel source) {
        Checks.checkNotNull(source, "source cannot be null");
        this.errorMessage = source.readString();
        this.errorType = source.readString();
        this.stackTrace = (String) Checks.checkNotNull(source.readString(), "stackTrace cannot be null");
    }
}
