package com.chaoxing.mobile.study.home.mainpage.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ColumnInfo implements Parcelable {
    public static final Parcelable.Creator<ColumnInfo> CREATOR = new C22239a();
    private String author;
    private String field1;
    private String field2;
    private String field3;
    private String field4;
    private String field5;
    private String intro;
    private String issue;
    private String player;
    private String thumb;
    private String title;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.bean.ColumnInfo$a */
    public class C22239a implements Parcelable.Creator<ColumnInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ColumnInfo createFromParcel(Parcel in2) {
            return new ColumnInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ColumnInfo[] newArray(int size) {
            return new ColumnInfo[size];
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

    public String getField3() {
        return this.field3;
    }

    public String getField4() {
        return this.field4;
    }

    public String getField5() {
        return this.field5;
    }

    public String getIntro() {
        return this.intro;
    }

    public String getIssue() {
        return this.issue;
    }

    public String getPlayer() {
        return this.player;
    }

    public String getThumb() {
        return this.thumb;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUrl() {
        return this.url;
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

    public void setField3(String field3) {
        this.field3 = field3;
    }

    public void setField4(String field4) {
        this.field4 = field4;
    }

    public void setField5(String field5) {
        this.field5 = field5;
    }

    public void setIntro(String intro) {
        this.intro = intro;
    }

    public void setIssue(String issue) {
        this.issue = issue;
    }

    public void setPlayer(String player) {
        this.player = player;
    }

    public void setThumb(String thumb) {
        this.thumb = thumb;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.thumb);
        dest.writeString(this.author);
        dest.writeString(this.player);
        dest.writeString(this.title);
        dest.writeString(this.intro);
        dest.writeString(this.url);
        dest.writeString(this.issue);
        dest.writeString(this.field1);
        dest.writeString(this.field2);
        dest.writeString(this.field3);
        dest.writeString(this.field4);
        dest.writeString(this.field5);
    }

    public ColumnInfo(Parcel in2) {
        this.thumb = in2.readString();
        this.author = in2.readString();
        this.player = in2.readString();
        this.title = in2.readString();
        this.intro = in2.readString();
        this.url = in2.readString();
        this.issue = in2.readString();
        this.field1 = in2.readString();
        this.field2 = in2.readString();
        this.field3 = in2.readString();
        this.field4 = in2.readString();
        this.field5 = in2.readString();
    }
}
