package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ReplyAuth implements Parcelable {
    public static final Parcelable.Creator<ReplyAuth> CREATOR = new C13596a();
    private int add;
    private int choiceSet;
    private int delete;
    private int praise;
    private int topSet;
    private int update;
    private int updateOwn;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ReplyAuth$a */
    public class C13596a implements Parcelable.Creator<ReplyAuth> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ReplyAuth createFromParcel(Parcel source) {
            return new ReplyAuth(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ReplyAuth[] newArray(int size) {
            return new ReplyAuth[size];
        }
    }

    public ReplyAuth() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ReplyAuth(Parcel in2) {
        this.add = in2.readInt();
        this.delete = in2.readInt();
        this.topSet = in2.readInt();
        this.update = in2.readInt();
        this.updateOwn = in2.readInt();
        this.praise = in2.readInt();
        this.choiceSet = in2.readInt();
    }

    public int getAdd() {
        return this.add;
    }

    public int getChoiceSet() {
        return this.choiceSet;
    }

    public int getDelete() {
        return this.delete;
    }

    public int getPraise() {
        return this.praise;
    }

    public int getTopSet() {
        return this.topSet;
    }

    public int getUpdate() {
        return this.update;
    }

    public int getUpdateOwn() {
        return this.updateOwn;
    }

    public void setAdd(int add) {
        this.add = add;
    }

    public void setChoiceSet(int choiceSet) {
        this.choiceSet = choiceSet;
    }

    public void setDelete(int delete) {
        this.delete = delete;
    }

    public void setPraise(int praise) {
        this.praise = praise;
    }

    public void setTopSet(int topSet) {
        this.topSet = topSet;
    }

    public void setUpdate(int update) {
        this.update = update;
    }

    public void setUpdateOwn(int pUpdateOwn) {
        this.updateOwn = pUpdateOwn;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.add);
        dest.writeInt(this.delete);
        dest.writeInt(this.topSet);
        dest.writeInt(this.update);
        dest.writeInt(this.updateOwn);
        dest.writeInt(this.praise);
        dest.writeInt(this.choiceSet);
    }
}
