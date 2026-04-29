package com.chaoxing.mobile.note.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CooperateNoteMember implements Parcelable {
    public static final Parcelable.Creator<CooperateNoteMember> CREATOR = new C17304a();
    private String name;
    private int permission;
    private String pic;
    private String puid;
    private int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.bean.CooperateNoteMember$a */
    public class C17304a implements Parcelable.Creator<CooperateNoteMember> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CooperateNoteMember createFromParcel(Parcel in2) {
            return new CooperateNoteMember(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CooperateNoteMember[] newArray(int size) {
            return new CooperateNoteMember[size];
        }
    }

    public CooperateNoteMember() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CooperateNoteMember(Parcel in2) {
        this.puid = in2.readString();
        this.name = in2.readString();
        this.permission = in2.readInt();
        this.pic = in2.readString();
        this.type = in2.readInt();
    }

    public String getName() {
        return this.name;
    }

    public int getPermission() {
        return this.permission;
    }

    public String getPic() {
        return this.pic;
    }

    public String getPuid() {
        return this.puid;
    }

    public int getType() {
        return this.type;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPermission(int permission) {
        this.permission = permission;
    }

    public void setPic(String pic) {
        this.pic = pic;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String toString() {
        return "CooperateNoteMember{puid='" + this.puid + "', name='" + this.name + "', permission=" + this.permission + ", pic='" + this.pic + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeString(this.puid);
        parcel.writeString(this.name);
        parcel.writeInt(this.permission);
        parcel.writeString(this.pic);
        parcel.writeInt(this.type);
    }
}
