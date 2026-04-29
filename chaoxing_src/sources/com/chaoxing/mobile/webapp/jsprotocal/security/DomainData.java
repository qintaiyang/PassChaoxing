package com.chaoxing.mobile.webapp.jsprotocal.security;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DomainData implements Parcelable {
    public static final Parcelable.Creator<DomainData> CREATOR = new C23202a();
    private List<SecurityData> list;
    private String version;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class SecurityData implements Parcelable {
        public static final Parcelable.Creator<SecurityData> CREATOR = new C23201a();
        private String firstLevelDomain;
        private String publicKey;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.security.DomainData$SecurityData$a */
        public class C23201a implements Parcelable.Creator<SecurityData> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SecurityData createFromParcel(Parcel in2) {
                return new SecurityData(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SecurityData[] newArray(int size) {
                return new SecurityData[size];
            }
        }

        public SecurityData() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public SecurityData(Parcel in2) {
            this.publicKey = in2.readString();
            this.firstLevelDomain = in2.readString();
        }

        public String getFirstLevelDomain() {
            return this.firstLevelDomain;
        }

        public String getPublicKey() {
            return this.publicKey;
        }

        public void setFirstLevelDomain(String firstLevelDomain) {
            this.firstLevelDomain = firstLevelDomain;
        }

        public void setPublicKey(String publicKey) {
            this.publicKey = publicKey;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.publicKey);
            dest.writeString(this.firstLevelDomain);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.security.DomainData$a */
    public class C23202a implements Parcelable.Creator<DomainData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DomainData createFromParcel(Parcel in2) {
            return new DomainData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DomainData[] newArray(int size) {
            return new DomainData[size];
        }
    }

    public DomainData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DomainData(Parcel in2) {
        this.list = in2.createTypedArrayList(SecurityData.CREATOR);
        this.version = in2.readString();
    }

    public List<SecurityData> getList() {
        return this.list;
    }

    public String getVersion() {
        return this.version;
    }

    public void setList(List<SecurityData> list) {
        this.list = list;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.list);
        dest.writeString(this.version);
    }
}
