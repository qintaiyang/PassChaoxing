package androidx.test.services.events;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.test.internal.util.Checks;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class AnnotationValue implements Parcelable {
    public static final Parcelable.Creator<AnnotationValue> CREATOR = new Parcelable.Creator<AnnotationValue>() { // from class: androidx.test.services.events.AnnotationValue.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AnnotationValue createFromParcel(Parcel source) {
            return new AnnotationValue(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AnnotationValue[] newArray(int size) {
            return new AnnotationValue[size];
        }
    };

    @NonNull
    public final String fieldName;

    @NonNull
    public final List<String> fieldValues;

    @NonNull
    public final String valueType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AnnotationValue(@NonNull String fieldName, @NonNull List<String> fieldValues, @NonNull String valueType) {
        Checks.checkNotNull(fieldName, "fieldName cannot be null");
        Checks.checkNotNull(fieldValues, "fieldValues cannot be null");
        Checks.checkNotNull(valueType, "valueType cannot be null");
        this.fieldName = fieldName;
        this.fieldValues = fieldValues;
        this.valueType = valueType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.fieldName);
        parcel.writeStringList(this.fieldValues);
        parcel.writeString(this.valueType);
    }

    private AnnotationValue(Parcel source) {
        this.fieldName = source.readString();
        ArrayList arrayList = new ArrayList();
        this.fieldValues = arrayList;
        source.readStringList(arrayList);
        this.valueType = source.readString();
    }
}
