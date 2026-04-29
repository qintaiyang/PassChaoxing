package com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ClazzParams implements Parcelable {
    public static final Parcelable.Creator<ClazzParams> CREATOR = new C6951a();
    private String bbsId;
    private String chatid;
    private int clazzState;

    /* renamed from: id */
    private String f21926id;
    private int isFiled;
    private int isthirdaq;
    private String name;
    private String personId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.bean.ClazzParams$a */
    public class C6951a implements Parcelable.Creator<ClazzParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ClazzParams createFromParcel(Parcel in2) {
            return new ClazzParams(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ClazzParams[] newArray(int size) {
            return new ClazzParams[size];
        }
    }

    public ClazzParams() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ClazzParams(Parcel in2) {
        this.f21926id = in2.readString();
        this.isthirdaq = in2.readInt();
        this.chatid = in2.readString();
        this.bbsId = in2.readString();
        this.personId = in2.readString();
        this.isFiled = in2.readInt();
        this.name = in2.readString();
        this.clazzState = in2.readInt();
    }

    public String getBbsId() {
        return this.bbsId;
    }

    public String getChatid() {
        return this.chatid;
    }

    public int getClazzState() {
        return this.clazzState;
    }

    public String getId() {
        return this.f21926id;
    }

    public int getIsFiled() {
        return this.isFiled;
    }

    public int getIsthirdaq() {
        return this.isthirdaq;
    }

    public String getName() {
        return this.name;
    }

    public String getPersonId() {
        return this.personId;
    }

    public void setBbsId(String bbsId) {
        this.bbsId = bbsId;
    }

    public void setChatid(String chatid) {
        this.chatid = chatid;
    }

    public void setClazzState(int clazzState) {
        this.clazzState = clazzState;
    }

    public void setId(String id2) {
        this.f21926id = id2;
    }

    public void setIsFiled(int isFiled) {
        this.isFiled = isFiled;
    }

    public void setIsthirdaq(int isthirdaq) {
        this.isthirdaq = isthirdaq;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPersonId(String personId) {
        this.personId = personId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f21926id);
        dest.writeInt(this.isthirdaq);
        dest.writeString(this.chatid);
        dest.writeString(this.bbsId);
        dest.writeString(this.personId);
        dest.writeInt(this.isFiled);
        dest.writeString(this.name);
        dest.writeInt(this.clazzState);
    }
}
