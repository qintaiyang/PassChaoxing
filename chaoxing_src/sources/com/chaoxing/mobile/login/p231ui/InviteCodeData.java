package com.chaoxing.mobile.login.p231ui;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.resource.InviteUnit;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class InviteCodeData implements Parcelable {
    public static final Parcelable.Creator<InviteCodeData> CREATOR = new C16840a();
    private String encKey;
    private int hasUnithp;
    private List<InviteUnit> list;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.ui.InviteCodeData$a */
    public class C16840a implements Parcelable.Creator<InviteCodeData> {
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
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public InviteCodeData(Parcel in2) {
        this.encKey = in2.readString();
        this.hasUnithp = in2.readInt();
        this.list = in2.createTypedArrayList(InviteUnit.CREATOR);
    }

    public String getEncKey() {
        return this.encKey;
    }

    public int getHasUnithp() {
        return this.hasUnithp;
    }

    public List<InviteUnit> getList() {
        return this.list;
    }

    public void setEncKey(String encKey) {
        this.encKey = encKey;
    }

    public void setHasUnithp(int hasUnithp) {
        this.hasUnithp = hasUnithp;
    }

    public void setList(List<InviteUnit> list) {
        this.list = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.encKey);
        dest.writeInt(this.hasUnithp);
        dest.writeTypedList(this.list);
    }
}
