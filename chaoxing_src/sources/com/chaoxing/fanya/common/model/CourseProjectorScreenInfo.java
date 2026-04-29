package com.chaoxing.fanya.common.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CourseProjectorScreenInfo implements Parcelable {
    public static final Parcelable.Creator<CourseProjectorScreenInfo> CREATOR = new C7407a();
    private String filepath;
    private String filetype;
    private int sfdp;
    private int sffxs;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.common.model.CourseProjectorScreenInfo$a */
    public class C7407a implements Parcelable.Creator<CourseProjectorScreenInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CourseProjectorScreenInfo createFromParcel(Parcel in2) {
            return new CourseProjectorScreenInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CourseProjectorScreenInfo[] newArray(int size) {
            return new CourseProjectorScreenInfo[size];
        }
    }

    public CourseProjectorScreenInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CourseProjectorScreenInfo(Parcel in2) {
        this.filepath = in2.readString();
        this.sfdp = in2.readInt();
        this.filetype = in2.readString();
        this.sffxs = in2.readInt();
    }

    public String getFilepath() {
        return this.filepath;
    }

    public String getFiletype() {
        return this.filetype;
    }

    public int getSfdp() {
        return this.sfdp;
    }

    public int getSffxs() {
        return this.sffxs;
    }

    public void setFilepath(String filepath) {
        this.filepath = filepath;
    }

    public void setFiletype(String filetype) {
        this.filetype = filetype;
    }

    public void setSfdp(int sfdp) {
        this.sfdp = sfdp;
    }

    public void setSffxs(int sffxs) {
        this.sffxs = sffxs;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.filepath);
        dest.writeInt(this.sfdp);
        dest.writeString(this.filetype);
        dest.writeInt(this.sffxs);
    }
}
