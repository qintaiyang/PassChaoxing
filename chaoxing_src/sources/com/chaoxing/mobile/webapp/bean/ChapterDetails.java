package com.chaoxing.mobile.webapp.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ChapterDetails implements Parcelable {
    public static final Parcelable.Creator<ChapterDetails> CREATOR = new C22879a();
    private int activeIndex;
    private List<ChapterList> chapterList;
    private String fid;

    /* renamed from: id */
    private String f84473id;
    private int isMirror;
    private String logo;
    private String name;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ChapterList implements Parcelable {
        public static final Parcelable.Creator<ChapterList> CREATOR = new C22878a();

        /* renamed from: id */
        private String f84474id;
        private String label;
        private String name;
        private String url;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.webapp.bean.ChapterDetails$ChapterList$a */
        public class C22878a implements Parcelable.Creator<ChapterList> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ChapterList createFromParcel(Parcel source) {
                return new ChapterList(source);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public ChapterList[] newArray(int size) {
                return new ChapterList[size];
            }
        }

        public ChapterList() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public ChapterList(Parcel in2) {
            this.f84474id = in2.readString();
            this.name = in2.readString();
            this.label = in2.readString();
            this.url = in2.readString();
        }

        public String getId() {
            return this.f84474id;
        }

        public String getLabel() {
            return this.label;
        }

        public String getName() {
            return this.name;
        }

        public String getUrl() {
            return this.url;
        }

        public void setId(String id2) {
            this.f84474id = id2;
        }

        public void setLabel(String label) {
            this.label = label;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.f84474id);
            dest.writeString(this.name);
            dest.writeString(this.label);
            dest.writeString(this.url);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.bean.ChapterDetails$a */
    public class C22879a implements Parcelable.Creator<ChapterDetails> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChapterDetails createFromParcel(Parcel source) {
            return new ChapterDetails(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChapterDetails[] newArray(int size) {
            return new ChapterDetails[size];
        }
    }

    public ChapterDetails() {
        this.isMirror = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getActiveIndex() {
        return this.activeIndex;
    }

    public List<ChapterList> getChapterList() {
        return this.chapterList;
    }

    public String getFid() {
        return this.fid;
    }

    public String getId() {
        return this.f84473id;
    }

    public int getIsMirror() {
        return this.isMirror;
    }

    public String getLogo() {
        return this.logo;
    }

    public String getName() {
        return this.name;
    }

    public void setActiveIndex(int activeIndex) {
        this.activeIndex = activeIndex;
    }

    public void setChapterList(List<ChapterList> chapterList) {
        this.chapterList = chapterList;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }

    public void setId(String id2) {
        this.f84473id = id2;
    }

    public void setIsMirror(int isMirror) {
        this.isMirror = isMirror;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f84473id);
        dest.writeString(this.logo);
        dest.writeString(this.name);
        dest.writeInt(this.activeIndex);
        dest.writeList(this.chapterList);
        dest.writeString(this.fid);
        dest.writeInt(this.isMirror);
    }

    public ChapterDetails(Parcel in2) {
        this.isMirror = 0;
        this.f84473id = in2.readString();
        this.logo = in2.readString();
        this.name = in2.readString();
        this.activeIndex = in2.readInt();
        ArrayList arrayList = new ArrayList();
        this.chapterList = arrayList;
        in2.readList(arrayList, ChapterList.class.getClassLoader());
        this.fid = in2.readString();
        this.isMirror = in2.readInt();
    }
}
