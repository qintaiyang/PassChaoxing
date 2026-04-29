package com.chaoxing.mobile.study.home.mainpage.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ResourceInfo implements Parcelable {
    public static final Parcelable.Creator<ResourceInfo> CREATOR = new C22251a();
    private String author;
    private String field1;
    private String field2;
    private String group;
    private String journal;
    private String liveTime;
    private String special;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.bean.ResourceInfo$a */
    public class C22251a implements Parcelable.Creator<ResourceInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResourceInfo createFromParcel(Parcel in2) {
            return new ResourceInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResourceInfo[] newArray(int size) {
            return new ResourceInfo[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAuthor() {
        return this.author;
    }

    public String getField1() {
        return this.field1;
    }

    public String getField2() {
        return this.field2;
    }

    public String getGroup() {
        return this.group;
    }

    public String getJournal() {
        return this.journal;
    }

    public String getLiveTime() {
        return this.liveTime;
    }

    public String getSpecial() {
        return this.special;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setField1(String field1) {
        this.field1 = field1;
    }

    public void setField2(String field2) {
        this.field2 = field2;
    }

    public void setGroup(String group) {
        this.group = group;
    }

    public void setJournal(String journal) {
        this.journal = journal;
    }

    public void setLiveTime(String liveTime) {
        this.liveTime = liveTime;
    }

    public void setSpecial(String special) {
        this.special = special;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.author);
        dest.writeString(this.special);
        dest.writeString(this.liveTime);
        dest.writeString(this.journal);
        dest.writeString(this.field1);
        dest.writeString(this.field2);
        dest.writeString(this.group);
    }

    public ResourceInfo(Parcel in2) {
        this.author = in2.readString();
        this.special = in2.readString();
        this.liveTime = in2.readString();
        this.journal = in2.readString();
        this.field1 = in2.readString();
        this.field2 = in2.readString();
        this.group = in2.readString();
    }
}
