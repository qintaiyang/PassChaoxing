package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SortTopicFolderBean implements Parcelable {
    public static final Parcelable.Creator<SortTopicFolderBean> CREATOR = new C13722a();
    private String folder_uuid;

    /* renamed from: id */
    private int f46952id;
    private int sort;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.SortTopicFolderBean$a */
    public class C13722a implements Parcelable.Creator<SortTopicFolderBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SortTopicFolderBean createFromParcel(Parcel source) {
            return new SortTopicFolderBean(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SortTopicFolderBean[] newArray(int size) {
            return new SortTopicFolderBean[size];
        }
    }

    public SortTopicFolderBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SortTopicFolderBean(Parcel in2) {
        this.f46952id = in2.readInt();
        this.sort = in2.readInt();
        this.folder_uuid = in2.readString();
    }

    public String getFolder_uuid() {
        return this.folder_uuid;
    }

    public int getId() {
        return this.f46952id;
    }

    public int getSort() {
        return this.sort;
    }

    public void setFolder_uuid(String folder_uuid) {
        this.folder_uuid = folder_uuid;
    }

    public void setId(int id2) {
        this.f46952id = id2;
    }

    public void setSort(int sort) {
        this.sort = sort;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f46952id);
        dest.writeInt(this.sort);
        dest.writeString(this.folder_uuid);
    }
}
