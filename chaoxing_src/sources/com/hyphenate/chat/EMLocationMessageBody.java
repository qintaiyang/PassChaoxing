package com.hyphenate.chat;

import android.os.Parcel;
import android.os.Parcelable;
import com.hyphenate.chat.adapter.message.EMALocationMessageBody;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMLocationMessageBody extends EMMessageBody implements Parcelable {
    public static final Parcelable.Creator<EMLocationMessageBody> CREATOR = new Parcelable.Creator<EMLocationMessageBody>() { // from class: com.hyphenate.chat.EMLocationMessageBody.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EMLocationMessageBody createFromParcel(Parcel parcel) {
            return new EMLocationMessageBody(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EMLocationMessageBody[] newArray(int i11) {
            return new EMLocationMessageBody[i11];
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.hyphenate.chat.adapter.message.EMALocationMessageBody] */
    public EMLocationMessageBody(String str, double d11, double d12, String str2) {
        this.emaObject = new EMALocationMessageBody(d11, d12, str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String getAddress() {
        return ((EMALocationMessageBody) this.emaObject).address();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String getBuildingName() {
        return ((EMALocationMessageBody) this.emaObject).buildingName();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public double getLatitude() {
        return ((EMALocationMessageBody) this.emaObject).latitude();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public double getLongitude() {
        return ((EMALocationMessageBody) this.emaObject).longitude();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String toString() {
        return "location:" + ((EMALocationMessageBody) this.emaObject).address() + ",lat:" + ((EMALocationMessageBody) this.emaObject).latitude() + ",lng:" + ((EMALocationMessageBody) this.emaObject).longitude() + ",build:" + ((EMALocationMessageBody) this.emaObject).buildingName();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(((EMALocationMessageBody) this.emaObject).address());
        parcel.writeDouble(((EMALocationMessageBody) this.emaObject).latitude());
        parcel.writeDouble(((EMALocationMessageBody) this.emaObject).longitude());
        parcel.writeString(((EMALocationMessageBody) this.emaObject).buildingName());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.hyphenate.chat.adapter.message.EMALocationMessageBody] */
    public EMLocationMessageBody(String str, double d11, double d12) {
        this.emaObject = new EMALocationMessageBody(d11, d12, str, "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMLocationMessageBody(EMALocationMessageBody eMALocationMessageBody) {
        this.emaObject = eMALocationMessageBody;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.hyphenate.chat.adapter.message.EMALocationMessageBody] */
    private EMLocationMessageBody(Parcel parcel) {
        this.emaObject = new EMALocationMessageBody(0.0d, 0.0d, "", "");
        String string = parcel.readString();
        double d11 = parcel.readDouble();
        double d12 = parcel.readDouble();
        String string2 = parcel.readString();
        ((EMALocationMessageBody) this.emaObject).setAddress(string);
        ((EMALocationMessageBody) this.emaObject).setLatitude(d11);
        ((EMALocationMessageBody) this.emaObject).setLongitude(d12);
        ((EMALocationMessageBody) this.emaObject).setBuildingName(string2);
    }
}
