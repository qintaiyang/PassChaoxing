package com.chaoxing.mobile.microvideo;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class TittleVideoInfo implements Parcelable {
    public static final Parcelable.Creator<TittleVideoInfo> CREATOR = new C17177a();
    private String adrcover;
    private String articleid;
    private String chnlid;
    private String chnlname;
    private int corpid;
    private String iphcover;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.microvideo.TittleVideoInfo$a */
    public class C17177a implements Parcelable.Creator<TittleVideoInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TittleVideoInfo createFromParcel(Parcel source) {
            return new TittleVideoInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TittleVideoInfo[] newArray(int size) {
            return new TittleVideoInfo[size];
        }
    }

    public TittleVideoInfo(Parcel source) {
        this.corpid = source.readInt();
        this.chnlid = source.readString();
        this.chnlname = source.readString();
        this.articleid = source.readString();
        this.title = source.readString();
        this.adrcover = source.readString();
        this.iphcover = source.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAdrcover() {
        return this.adrcover;
    }

    public String getArticleid() {
        return this.articleid;
    }

    public String getChnlid() {
        return this.chnlid;
    }

    public String getChnlname() {
        return this.chnlname;
    }

    public int getCorpid() {
        return this.corpid;
    }

    public String getIphcover() {
        return this.iphcover;
    }

    public String getTitle() {
        return this.title;
    }

    public void setAdrcover(String adrcover) {
        this.adrcover = adrcover;
    }

    public void setArticleid(String articleid) {
        this.articleid = articleid;
    }

    public void setChnlid(String chnid) {
        this.chnlid = chnid;
    }

    public void setChnlname(String chnlname) {
        this.chnlname = chnlname;
    }

    public void setCorpid(int corpid) {
        this.corpid = corpid;
    }

    public void setIphcover(String iphcover) {
        this.iphcover = iphcover;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String toString() {
        return "[corpid = " + this.corpid + ", chnlid = " + this.chnlid + ", chnlname = " + this.chnlname + ", articleid = " + this.articleid + ", title = " + this.title + "\nadrcover = " + this.adrcover + "\niphcover = " + this.iphcover + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.corpid);
        dest.writeString(this.chnlid);
        dest.writeString(this.chnlname);
        dest.writeString(this.articleid);
        dest.writeString(this.title);
        dest.writeString(this.adrcover);
        dest.writeString(this.iphcover);
    }

    public TittleVideoInfo() {
    }
}
