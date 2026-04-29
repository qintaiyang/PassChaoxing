package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupRaw implements Parcelable {
    public static final Parcelable.Creator<GroupRaw> CREATOR = new C13529a();
    private DyInfo dyinfo;
    private StaInfo stainfo;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.GroupRaw$a */
    public class C13529a implements Parcelable.Creator<GroupRaw> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GroupRaw createFromParcel(Parcel in2) {
            return new GroupRaw(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public GroupRaw[] newArray(int size) {
            return new GroupRaw[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DyInfo getDyinfo() {
        return this.dyinfo;
    }

    public StaInfo getStainfo() {
        return this.stainfo;
    }

    public void setDyinfo(DyInfo dyinfo) {
        this.dyinfo = dyinfo;
    }

    public void setStainfo(StaInfo stainfo) {
        this.stainfo = stainfo;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.stainfo, flags);
    }

    public GroupRaw(Parcel in2) {
        this.stainfo = (StaInfo) in2.readParcelable(StaInfo.class.getClassLoader());
    }
}
