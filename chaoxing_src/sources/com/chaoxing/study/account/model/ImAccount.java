package com.chaoxing.study.account.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ImAccount implements Parcelable {
    public static final Parcelable.Creator<ImAccount> CREATOR = new C24087a();
    private int activated;
    private long created;
    private long modified;
    private String password;
    private String type;
    private int uid;
    private String username;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.model.ImAccount$a */
    public class C24087a implements Parcelable.Creator<ImAccount> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ImAccount createFromParcel(Parcel parcel) {
            return new ImAccount(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ImAccount[] newArray(int i11) {
            return new ImAccount[i11];
        }
    }

    public ImAccount() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ImAccount(Parcel parcel) {
        this.uid = parcel.readInt();
        this.password = parcel.readString();
        this.created = parcel.readLong();
        this.modified = parcel.readLong();
        this.type = parcel.readString();
        this.uuid = parcel.readString();
        this.activated = parcel.readInt();
        this.username = parcel.readString();
    }

    public int getActivated() {
        return this.activated;
    }

    public long getCreated() {
        return this.created;
    }

    public long getModified() {
        return this.modified;
    }

    public String getPassword() {
        return this.password;
    }

    public String getType() {
        return this.type;
    }

    public int getUid() {
        return this.uid;
    }

    public String getUsername() {
        return this.username;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setActivated(int i11) {
        this.activated = i11;
    }

    public void setCreated(long j11) {
        this.created = j11;
    }

    public void setModified(long j11) {
        this.modified = j11;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setUid(int i11) {
        this.uid = i11;
    }

    public void setUsername(String str) {
        this.username = str;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.uid);
        parcel.writeString(this.password);
        parcel.writeLong(this.created);
        parcel.writeLong(this.modified);
        parcel.writeString(this.type);
        parcel.writeString(this.uuid);
        parcel.writeInt(this.activated);
        parcel.writeString(this.username);
    }
}
