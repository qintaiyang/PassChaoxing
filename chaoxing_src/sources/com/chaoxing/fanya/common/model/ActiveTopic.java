package com.chaoxing.fanya.common.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ActiveTopic implements Parcelable {
    public static final Parcelable.Creator<ActiveTopic> CREATOR = new C7401a();
    private String htid;
    private int sfbt;
    private int type;
    private String xzid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.common.model.ActiveTopic$a */
    public class C7401a implements Parcelable.Creator<ActiveTopic> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ActiveTopic createFromParcel(Parcel in2) {
            return new ActiveTopic(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ActiveTopic[] newArray(int size) {
            return new ActiveTopic[size];
        }
    }

    public ActiveTopic() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ActiveTopic(Parcel in2) {
        this.xzid = in2.readString();
        this.htid = in2.readString();
        this.type = in2.readInt();
        this.sfbt = in2.readInt();
    }

    public String getHtid() {
        return this.htid;
    }

    public int getSfbt() {
        return this.sfbt;
    }

    public int getType() {
        return this.type;
    }

    public String getXzid() {
        return this.xzid;
    }

    public void setHtid(String htid) {
        this.htid = htid;
    }

    public void setSfbt(int sfbt) {
        this.sfbt = sfbt;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setXzid(String xzid) {
        this.xzid = xzid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.xzid);
        dest.writeString(this.htid);
        dest.writeInt(this.type);
        dest.writeInt(this.sfbt);
    }
}
