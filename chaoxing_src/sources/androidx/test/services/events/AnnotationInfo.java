package androidx.test.services.events;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.test.internal.util.Checks;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class AnnotationInfo implements Parcelable {
    public static final Parcelable.Creator<AnnotationInfo> CREATOR = new Parcelable.Creator<AnnotationInfo>() { // from class: androidx.test.services.events.AnnotationInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AnnotationInfo createFromParcel(Parcel source) {
            return new AnnotationInfo(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AnnotationInfo[] newArray(int size) {
            return new AnnotationInfo[size];
        }
    };

    @NonNull
    public final String name;

    @NonNull
    public final List<AnnotationValue> values;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AnnotationInfo(@NonNull String annotationName, @NonNull List<AnnotationValue> annotationValues) {
        Checks.checkNotNull(annotationName, "annotationName cannot be null");
        Checks.checkNotNull(annotationName, "annotationValues cannot be null");
        this.name = annotationName;
        this.values = annotationValues;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.name);
        parcel.writeTypedList(this.values);
    }

    private AnnotationInfo(@NonNull Parcel source) {
        this.name = source.readString();
        ArrayList arrayList = new ArrayList();
        this.values = arrayList;
        source.readTypedList(arrayList, AnnotationValue.CREATOR);
    }
}
