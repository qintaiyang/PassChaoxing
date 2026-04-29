package com.chaoxing.study.course.scanner;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import com.chaoxing.android.cxscan.Code;
import com.networkbench.agent.impl.NBSSpanMetricUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class Option implements Parcelable {
    public static final Parcelable.Creator<Option> CREATOR = new C24549a();
    public final Cardholder cardholder;
    public final Code code;
    public final boolean isCorrectOption;
    public final String name;
    public final String optionString;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.course.scanner.Option$a */
    public class C24549a implements Parcelable.Creator<Option> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Option createFromParcel(Parcel parcel) {
            return new Option(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Option[] newArray(int i11) {
            return new Option[i11];
        }
    }

    public Option(Cardholder cardholder, String str, Code code, boolean z11, String str2) {
        this.cardholder = cardholder;
        this.name = str;
        this.code = code;
        this.isCorrectOption = z11;
        this.optionString = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static String getOptionString(@NonNull Code code) {
        int i11 = code.orientation;
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? ExifInterface.GPS_MEASUREMENT_IN_PROGRESS : NBSSpanMetricUnit.Byte : "C" : "D" : ExifInterface.GPS_MEASUREMENT_IN_PROGRESS;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable(this.cardholder, i11);
        parcel.writeString(this.name);
        parcel.writeParcelable(this.code, i11);
        parcel.writeByte(this.isCorrectOption ? (byte) 1 : (byte) 0);
        parcel.writeString(this.optionString);
    }

    public Option(Parcel parcel) {
        this.cardholder = (Cardholder) parcel.readParcelable(Cardholder.class.getClassLoader());
        this.name = parcel.readString();
        this.code = (Code) parcel.readParcelable(Code.class.getClassLoader());
        this.isCorrectOption = parcel.readByte() != 0;
        this.optionString = parcel.readString();
    }
}
