package com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChapterDiscuss implements Parcelable {
    public static final Parcelable.Creator<ChapterDiscuss> CREATOR = new C6949a();
    private String bbsid;
    private String chapterId;
    private String jsonExtra;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.bean.ChapterDiscuss$a */
    public class C6949a implements Parcelable.Creator<ChapterDiscuss> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChapterDiscuss createFromParcel(Parcel source) {
            return new ChapterDiscuss(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChapterDiscuss[] newArray(int size) {
            return new ChapterDiscuss[size];
        }
    }

    public ChapterDiscuss(String jsonExtra) {
        this.jsonExtra = jsonExtra;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getBbsid() {
        return this.bbsid;
    }

    public String getChapterId() {
        return this.chapterId;
    }

    public String getJsonExtra() {
        return this.jsonExtra;
    }

    public void setBbsid(String bbsid) {
        this.bbsid = bbsid;
    }

    public void setChapterId(String chapterId) {
        this.chapterId = chapterId;
    }

    public void setJsonExtra(String jsonExtra) {
        this.jsonExtra = jsonExtra;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.bbsid);
        dest.writeString(this.chapterId);
        dest.writeString(this.jsonExtra);
    }

    public ChapterDiscuss() {
    }

    public ChapterDiscuss(Parcel in2) {
        this.bbsid = in2.readString();
        this.chapterId = in2.readString();
        this.jsonExtra = in2.readString();
    }
}
