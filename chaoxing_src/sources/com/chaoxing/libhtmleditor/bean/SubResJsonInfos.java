package com.chaoxing.libhtmleditor.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SubResJsonInfos implements Parcelable {
    public static final Parcelable.Creator<SubResJsonInfos> CREATOR = new C7676a();
    private List<ChapterItems> chapterList;
    private String chaptertype;
    private String downUrl;
    private String resuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ChapterItems implements Parcelable {
        public static final Parcelable.Creator<ChapterItems> CREATOR = new C7675a();
        private String chapterid;
        private String name;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.libhtmleditor.bean.SubResJsonInfos$ChapterItems$a */
        public class C7675a implements Parcelable.Creator<ChapterItems> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ChapterItems createFromParcel(Parcel parcel) {
                return new ChapterItems(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public ChapterItems[] newArray(int i11) {
                return new ChapterItems[i11];
            }
        }

        public ChapterItems() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public ChapterItems(Parcel parcel) {
            this.chapterid = parcel.readString();
            this.name = parcel.readString();
        }

        public String getChapterid() {
            return this.chapterid;
        }

        public String getName() {
            return this.name;
        }

        public void setChapterid(String str) {
            this.chapterid = str;
        }

        public void setName(String str) {
            this.name = str;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeString(this.chapterid);
            parcel.writeString(this.name);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.bean.SubResJsonInfos$a */
    public class C7676a implements Parcelable.Creator<SubResJsonInfos> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SubResJsonInfos createFromParcel(Parcel parcel) {
            return new SubResJsonInfos(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SubResJsonInfos[] newArray(int i11) {
            return new SubResJsonInfos[i11];
        }
    }

    public SubResJsonInfos() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SubResJsonInfos(Parcel parcel) {
        this.chapterList = parcel.createTypedArrayList(ChapterItems.CREATOR);
        this.chaptertype = parcel.readString();
        this.downUrl = parcel.readString();
        this.resuid = parcel.readString();
    }

    public List<ChapterItems> getChapterList() {
        return this.chapterList;
    }

    public String getChaptertype() {
        return this.chaptertype;
    }

    public String getDownUrl() {
        return this.downUrl;
    }

    public String getResuid() {
        return this.resuid;
    }

    public void setChapterList(List<ChapterItems> list) {
        this.chapterList = list;
    }

    public void setChaptertype(String str) {
        this.chaptertype = str;
    }

    public void setDownUrl(String str) {
        this.downUrl = str;
    }

    public void setResuid(String str) {
        this.resuid = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeTypedList(this.chapterList);
        parcel.writeString(this.chaptertype);
        parcel.writeString(this.downUrl);
        parcel.writeString(this.resuid);
    }
}
