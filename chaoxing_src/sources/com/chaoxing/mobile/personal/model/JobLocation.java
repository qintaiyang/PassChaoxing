package com.chaoxing.mobile.personal.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class JobLocation implements Parcelable {
    public static final Parcelable.Creator<JobLocation> CREATOR = new C20300a();

    /* renamed from: id */
    private long f74893id;
    private int level;
    private long parentId;
    private String text;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personal.model.JobLocation$a */
    public class C20300a implements Parcelable.Creator<JobLocation> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public JobLocation createFromParcel(Parcel in2) {
            return new JobLocation(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public JobLocation[] newArray(int size) {
            return new JobLocation[size];
        }
    }

    public JobLocation() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public JobLocation(Parcel in2) {
        this.f74893id = in2.readLong();
        this.parentId = in2.readLong();
        this.level = in2.readInt();
        this.text = in2.readString();
    }

    public long getId() {
        return this.f74893id;
    }

    public int getLevel() {
        return this.level;
    }

    public long getParentId() {
        return this.parentId;
    }

    public String getText() {
        return this.text;
    }

    public void setId(long id2) {
        this.f74893id = id2;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public void setParentId(long parentId) {
        this.parentId = parentId;
    }

    public void setText(String text) {
        this.text = text;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.f74893id);
        dest.writeLong(this.parentId);
        dest.writeInt(this.level);
        dest.writeString(this.text);
    }
}
