package androidx.test.services.events;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.test.internal.util.Checks;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class TestCaseInfo implements Parcelable {
    public static final Parcelable.Creator<TestCaseInfo> CREATOR = new Parcelable.Creator<TestCaseInfo>() { // from class: androidx.test.services.events.TestCaseInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TestCaseInfo createFromParcel(Parcel source) {
            return new TestCaseInfo(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TestCaseInfo[] newArray(int size) {
            return new TestCaseInfo[size];
        }
    };

    @NonNull
    public final List<AnnotationInfo> classAnnotations;

    @NonNull
    public final String className;

    @NonNull
    public final List<AnnotationInfo> methodAnnotations;

    @NonNull
    public final String methodName;

    public TestCaseInfo(@NonNull Parcel source) {
        Checks.checkNotNull(source, "source cannot be null");
        this.className = (String) Checks.checkNotNull(source.readString(), "className cannot be null");
        this.methodName = (String) Checks.checkNotNull(source.readString(), "methodName cannot be null");
        ArrayList arrayList = new ArrayList();
        this.methodAnnotations = arrayList;
        Parcelable.Creator<AnnotationInfo> creator = AnnotationInfo.CREATOR;
        source.readTypedList(arrayList, creator);
        ArrayList arrayList2 = new ArrayList();
        this.classAnnotations = arrayList2;
        source.readTypedList(arrayList2, creator);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NonNull
    public String getClassAndMethodName() {
        return this.className + "#" + this.methodName;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.className);
        parcel.writeString(this.methodName);
        parcel.writeTypedList(this.methodAnnotations);
        parcel.writeTypedList(this.classAnnotations);
    }

    public TestCaseInfo(@NonNull String className, @NonNull String methodName, @NonNull List<AnnotationInfo> methodAnnotations, @NonNull List<AnnotationInfo> classAnnotations) {
        this.className = (String) Checks.checkNotNull(className, "className cannot be null");
        this.methodName = (String) Checks.checkNotNull(methodName, "methodName cannot be null");
        this.classAnnotations = (List) Checks.checkNotNull(classAnnotations, "classAnnotations cannot be null");
        this.methodAnnotations = (List) Checks.checkNotNull(methodAnnotations, "methodAnnotations cannot be null");
    }
}
