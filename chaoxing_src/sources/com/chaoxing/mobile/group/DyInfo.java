package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DyInfo implements Parcelable {
    public static final Parcelable.Creator<DyInfo> CREATOR = new C13500a();
    private List<GroupCounts> circle;
    private List<FolderCounts> folder;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.DyInfo$a */
    public class C13500a implements Parcelable.Creator<DyInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DyInfo createFromParcel(Parcel in2) {
            return new DyInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DyInfo[] newArray(int size) {
            return new DyInfo[size];
        }
    }

    public DyInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DyInfo(Parcel in2) {
        this.folder = in2.createTypedArrayList(FolderCounts.CREATOR);
        this.circle = in2.createTypedArrayList(GroupCounts.CREATOR);
    }

    public List<GroupCounts> getCircle() {
        return this.circle;
    }

    public List<FolderCounts> getFolder() {
        return this.folder;
    }

    public void setCircle(List<GroupCounts> circle) {
        this.circle = circle;
    }

    public void setFolder(List<FolderCounts> folder) {
        this.folder = folder;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.folder);
        dest.writeTypedList(this.circle);
    }
}
