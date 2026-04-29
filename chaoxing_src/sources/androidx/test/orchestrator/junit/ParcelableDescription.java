package androidx.test.orchestrator.junit;

import android.os.Parcel;
import android.os.Parcelable;
import org.junit.runner.Description;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ParcelableDescription implements Parcelable {
    public static final Parcelable.Creator<ParcelableDescription> CREATOR = new Parcelable.Creator<ParcelableDescription>() { // from class: androidx.test.orchestrator.junit.ParcelableDescription.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ParcelableDescription createFromParcel(Parcel in2) {
            return new ParcelableDescription(in2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ParcelableDescription[] newArray(int size) {
            return new ParcelableDescription[size];
        }
    };
    private final String className;
    private final String displayName;
    private final String methodName;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ParcelableDescription(Description description) {
        this.className = description.getClassName();
        this.methodName = description.getMethodName();
        this.displayName = description.getDisplayName();
    }

    public String getClassName() {
        return this.className;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getMethodName() {
        return this.methodName;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeString(this.className);
        out.writeString(this.methodName);
        out.writeString(this.displayName);
    }

    private String getNonNullString(Parcel in2) {
        String string = in2.readString();
        if (string == null) {
            return "";
        }
        return string;
    }

    public ParcelableDescription(String classAndMethodName) {
        String[] strArrSplit = classAndMethodName.split("#");
        if (strArrSplit.length > 0) {
            this.className = strArrSplit[0];
            this.methodName = strArrSplit.length > 1 ? strArrSplit[1] : "";
        } else {
            this.className = "";
            this.methodName = "";
        }
        this.displayName = String.format("%s(%s)", this.methodName, this.className);
    }

    private ParcelableDescription(Parcel in2) {
        this.className = getNonNullString(in2);
        this.methodName = getNonNullString(in2);
        this.displayName = getNonNullString(in2);
    }
}
