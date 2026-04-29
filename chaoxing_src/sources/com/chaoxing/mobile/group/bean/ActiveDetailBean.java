package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ActiveDetailBean implements Parcelable {
    public static final Parcelable.Creator<ActiveDetailBean> CREATOR = new C13675a();
    private int activeId;
    private String groupId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.ActiveDetailBean$a */
    public class C13675a implements Parcelable.Creator<ActiveDetailBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ActiveDetailBean createFromParcel(Parcel in2) {
            return new ActiveDetailBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ActiveDetailBean[] newArray(int size) {
            return new ActiveDetailBean[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getActiveId() {
        return this.activeId;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public void setActiveId(int activeId) {
        this.activeId = activeId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.activeId);
        dest.writeString(this.groupId);
    }

    public ActiveDetailBean(Parcel in2) {
        this.activeId = in2.readInt();
        this.groupId = in2.readString();
    }
}
