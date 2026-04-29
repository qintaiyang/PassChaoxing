package com.chaoxing.libhtmleditor.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudInfo implements Parcelable {
    public static final Parcelable.Creator<CloudInfo> CREATOR = new C7664a();
    public String fid;
    public String filePath;
    public String filetype;
    public int isMirror;
    public String mirrorConfig;
    public String name;
    public String objectid;
    public String restypevalue;
    public String size;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.bean.CloudInfo$a */
    public class C7664a implements Parcelable.Creator<CloudInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CloudInfo createFromParcel(Parcel parcel) {
            return new CloudInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CloudInfo[] newArray(int i11) {
            return new CloudInfo[i11];
        }
    }

    public CloudInfo() {
        this.name = "";
        this.size = "";
        this.objectid = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.name);
        parcel.writeString(this.size);
        parcel.writeString(this.objectid);
        parcel.writeString(this.filetype);
        parcel.writeString(this.restypevalue);
        parcel.writeString(this.filePath);
        parcel.writeString(this.fid);
        parcel.writeInt(this.isMirror);
        parcel.writeString(this.mirrorConfig);
    }

    public CloudInfo(Parcel parcel) {
        this.name = "";
        this.size = "";
        this.objectid = "";
        this.name = parcel.readString();
        this.size = parcel.readString();
        this.objectid = parcel.readString();
        this.filetype = parcel.readString();
        this.restypevalue = parcel.readString();
        this.filePath = parcel.readString();
        this.fid = parcel.readString();
        this.isMirror = parcel.readInt();
        this.mirrorConfig = parcel.readString();
    }
}
