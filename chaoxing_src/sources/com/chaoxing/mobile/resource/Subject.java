package com.chaoxing.mobile.resource;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class Subject implements Parcelable {
    public static final Parcelable.Creator<Subject> CREATOR = new C21029a();

    /* renamed from: id */
    private String f77168id;
    private String imageurl;
    private int jobcount;
    private ChapterData knowledge;
    private int mappingcourseid;
    private String name;
    private String state;
    private String teacherfactor;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.Subject$a */
    public class C21029a implements Parcelable.Creator<Subject> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Subject createFromParcel(Parcel in2) {
            return new Subject(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Subject[] newArray(int size) {
            return new Subject[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getId() {
        return this.f77168id;
    }

    public String getImageurl() {
        return this.imageurl;
    }

    public int getJobcount() {
        return this.jobcount;
    }

    public ChapterData getKnowledge() {
        return this.knowledge;
    }

    public int getMappingcourseid() {
        return this.mappingcourseid;
    }

    public String getName() {
        return this.name;
    }

    public String getState() {
        return this.state;
    }

    public String getTeacherfactor() {
        return this.teacherfactor;
    }

    public void setId(String id2) {
        this.f77168id = id2;
    }

    public void setImageurl(String imageurl) {
        this.imageurl = imageurl;
    }

    public void setJobcount(int jobcount) {
        this.jobcount = jobcount;
    }

    public void setKnowledge(ChapterData knowledge) {
        this.knowledge = knowledge;
    }

    public void setMappingcourseid(int mappingcourseid) {
        this.mappingcourseid = mappingcourseid;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setState(String state) {
        this.state = state;
    }

    public void setTeacherfactor(String teacherfactor) {
        this.teacherfactor = teacherfactor;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.teacherfactor);
        dest.writeInt(this.jobcount);
        dest.writeInt(this.mappingcourseid);
        dest.writeString(this.imageurl);
        dest.writeString(this.name);
        dest.writeString(this.f77168id);
        dest.writeString(this.state);
        dest.writeParcelable(this.knowledge, flags);
    }

    public Subject(Parcel in2) {
        this.teacherfactor = in2.readString();
        this.jobcount = in2.readInt();
        this.mappingcourseid = in2.readInt();
        this.imageurl = in2.readString();
        this.name = in2.readString();
        this.f77168id = in2.readString();
        this.state = in2.readString();
        this.knowledge = (ChapterData) in2.readParcelable(ChapterData.class.getClassLoader());
    }
}
