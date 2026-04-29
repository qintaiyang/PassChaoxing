package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttMapLocation implements Parcelable {
    public static final Parcelable.Creator<AttMapLocation> CREATOR = new C8314a();
    private String address;
    private GdLocation gdLocation;
    private String iconUrl;

    /* renamed from: id */
    private String f27090id;
    private double latitude;
    private double longitude;
    private String name;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class GdLocation implements Parcelable {
        public static final Parcelable.Creator<GdLocation> CREATOR = new C8313a();
        private double latitude;
        private double longitude;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.attachment.model.AttMapLocation$GdLocation$a */
        public class C8313a implements Parcelable.Creator<GdLocation> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public GdLocation createFromParcel(Parcel parcel) {
                return new GdLocation(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public GdLocation[] newArray(int i11) {
                return new GdLocation[i11];
            }
        }

        public GdLocation() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public GdLocation(Parcel parcel) {
            this.latitude = parcel.readDouble();
            this.longitude = parcel.readDouble();
        }

        public double getLatitude() {
            return this.latitude;
        }

        public double getLongitude() {
            return this.longitude;
        }

        public void setLatitude(double d11) {
            this.latitude = d11;
        }

        public void setLongitude(double d11) {
            this.longitude = d11;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeDouble(this.latitude);
            parcel.writeDouble(this.longitude);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.AttMapLocation$a */
    public class C8314a implements Parcelable.Creator<AttMapLocation> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttMapLocation createFromParcel(Parcel parcel) {
            return new AttMapLocation(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttMapLocation[] newArray(int i11) {
            return new AttMapLocation[i11];
        }
    }

    public AttMapLocation() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AttMapLocation(Parcel parcel) {
        this.f27090id = parcel.readString();
        this.iconUrl = parcel.readString();
        this.latitude = parcel.readDouble();
        this.longitude = parcel.readDouble();
        this.name = parcel.readString();
        this.address = parcel.readString();
        this.gdLocation = (GdLocation) parcel.readParcelable(GdLocation.class.getClassLoader());
    }

    public String getAddress() {
        return this.address;
    }

    public GdLocation getGdLocation() {
        return this.gdLocation;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public String getId() {
        return this.f27090id;
    }

    public double getLatitude() {
        return this.latitude;
    }

    public double getLongitude() {
        return this.longitude;
    }

    public String getName() {
        return this.name;
    }

    public void setAddress(String str) {
        this.address = str;
    }

    public void setGdLocation(GdLocation gdLocation) {
        this.gdLocation = gdLocation;
    }

    public void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public void setId(String str) {
        this.f27090id = str;
    }

    public void setLatitude(double d11) {
        this.latitude = d11;
    }

    public void setLongitude(double d11) {
        this.longitude = d11;
    }

    public void setName(String str) {
        this.name = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f27090id);
        parcel.writeString(this.iconUrl);
        parcel.writeDouble(this.latitude);
        parcel.writeDouble(this.longitude);
        parcel.writeString(this.name);
        parcel.writeString(this.address);
        parcel.writeParcelable(this.gdLocation, i11);
    }
}
