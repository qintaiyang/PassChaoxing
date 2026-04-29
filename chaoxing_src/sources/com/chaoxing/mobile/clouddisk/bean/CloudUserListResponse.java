package com.chaoxing.mobile.clouddisk.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudUserListResponse extends CloudBaseResponse implements Parcelable {
    public static final Parcelable.Creator<CloudUserListResponse> CREATOR = new C10325a();
    private UnitPerson adminAuthFolder;
    private List<UnitPerson> data;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.CloudUserListResponse$a */
    public class C10325a implements Parcelable.Creator<CloudUserListResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CloudUserListResponse createFromParcel(Parcel in2) {
            return new CloudUserListResponse(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CloudUserListResponse[] newArray(int size) {
            return new CloudUserListResponse[size];
        }
    }

    public CloudUserListResponse() {
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CloudUserListResponse(Parcel in2) {
        this.data = in2.createTypedArrayList(UnitPerson.CREATOR);
        this.adminAuthFolder = (UnitPerson) in2.readParcelable(UnitPerson.class.getClassLoader());
    }

    public UnitPerson getAdminAuthFolder() {
        return this.adminAuthFolder;
    }

    public List<UnitPerson> getData() {
        return this.data;
    }

    public void setAdminAuthFolder(UnitPerson adminAuthFolder) {
        this.adminAuthFolder = adminAuthFolder;
    }

    public void setData(List<UnitPerson> data) {
        this.data = data;
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.data);
        dest.writeParcelable(this.adminAuthFolder, flags);
    }
}
