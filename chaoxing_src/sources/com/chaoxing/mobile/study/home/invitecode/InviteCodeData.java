package com.chaoxing.mobile.study.home.invitecode;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class InviteCodeData implements Parcelable {
    public static final Parcelable.Creator<InviteCodeData> CREATOR = new C22139a();
    private String encKey;
    private int hasDelete;
    private int hasUnithp;
    private int hasWfw;
    private List<InviteCode> list;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.InviteCodeData$a */
    public class C22139a implements Parcelable.Creator<InviteCodeData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InviteCodeData createFromParcel(Parcel in2) {
            return new InviteCodeData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public InviteCodeData[] newArray(int size) {
            return new InviteCodeData[size];
        }
    }

    public InviteCodeData() {
        this.hasWfw = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getEncKey() {
        return this.encKey;
    }

    public int getHasDelete() {
        return this.hasDelete;
    }

    public int getHasUnithp() {
        return this.hasUnithp;
    }

    public int getHasWfw() {
        return this.hasWfw;
    }

    public List<InviteCode> getList() {
        return this.list;
    }

    public void setEncKey(String encKey) {
        this.encKey = encKey;
    }

    public void setHasDelete(int hasDelete) {
        this.hasDelete = hasDelete;
    }

    public void setHasUnithp(int hasUnithp) {
        this.hasUnithp = hasUnithp;
    }

    public void setHasWfw(int hasWfw) {
        this.hasWfw = hasWfw;
    }

    public void setList(List<InviteCode> list) {
        this.list = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.encKey);
        dest.writeInt(this.hasUnithp);
        dest.writeInt(this.hasDelete);
        dest.writeInt(this.hasWfw);
        dest.writeTypedList(this.list);
    }

    public InviteCodeData(Parcel in2) {
        this.hasWfw = -1;
        this.encKey = in2.readString();
        this.hasUnithp = in2.readInt();
        this.hasDelete = in2.readInt();
        this.hasWfw = in2.readInt();
        this.list = in2.createTypedArrayList(InviteCode.CREATOR);
    }
}
