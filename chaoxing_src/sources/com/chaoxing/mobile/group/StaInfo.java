package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class StaInfo implements Parcelable {
    public static final Parcelable.Creator<StaInfo> CREATOR = new C13614a();
    private List<Group> circleList;
    private List<Group> folderList;
    private String sign;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.StaInfo$a */
    public class C13614a implements Parcelable.Creator<StaInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public StaInfo createFromParcel(Parcel in2) {
            return new StaInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public StaInfo[] newArray(int size) {
            return new StaInfo[size];
        }
    }

    public StaInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public StaInfo(Parcel in2) {
        this.sign = in2.readString();
        Parcelable.Creator<Group> creator = Group.CREATOR;
        this.circleList = in2.createTypedArrayList(creator);
        this.folderList = in2.createTypedArrayList(creator);
    }

    public List<Group> getCircleList() {
        return this.circleList;
    }

    public List<Group> getFolderList() {
        return this.folderList;
    }

    public String getSign() {
        return this.sign;
    }

    public void setCircleList(List<Group> circleList) {
        this.circleList = circleList;
    }

    public void setFolderList(List<Group> folderList) {
        this.folderList = folderList;
    }

    public void setSign(String sign) {
        this.sign = sign;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.sign);
        dest.writeTypedList(this.circleList);
        dest.writeTypedList(this.folderList);
    }
}
