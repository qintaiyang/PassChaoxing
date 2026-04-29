package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class Notice4AtMe implements Parcelable {
    public static final Parcelable.Creator<Notice4AtMe> CREATOR = new C13585a();
    private String content;
    private long create_time;
    private String createrFacility;
    private int creater_id;
    private String creater_name;

    /* renamed from: id */
    private int f46675id;
    private String photo;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.Notice4AtMe$a */
    public class C13585a implements Parcelable.Creator<Notice4AtMe> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Notice4AtMe createFromParcel(Parcel in2) {
            return new Notice4AtMe(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Notice4AtMe[] newArray(int size) {
            return new Notice4AtMe[size];
        }
    }

    public Notice4AtMe() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Notice4AtMe(Parcel in2) {
        this.title = in2.readString();
        this.content = in2.readString();
        this.create_time = in2.readLong();
        this.createrFacility = in2.readString();
        this.creater_id = in2.readInt();
        this.creater_name = in2.readString();
        this.f46675id = in2.readInt();
        this.photo = in2.readString();
    }

    public String getContent() {
        return this.content;
    }

    public long getCreate_time() {
        return this.create_time;
    }

    public String getCreaterFacility() {
        return this.createrFacility;
    }

    public int getCreater_id() {
        return this.creater_id;
    }

    public String getCreater_name() {
        return this.creater_name;
    }

    public int getId() {
        return this.f46675id;
    }

    public String getPhoto() {
        return this.photo;
    }

    public String getTitle() {
        return this.title;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCreate_time(long create_time) {
        this.create_time = create_time;
    }

    public void setCreaterFacility(String createrFacility) {
        this.createrFacility = createrFacility;
    }

    public void setCreater_id(int creater_id) {
        this.creater_id = creater_id;
    }

    public void setCreater_name(String creater_name) {
        this.creater_name = creater_name;
    }

    public void setId(int id2) {
        this.f46675id = id2;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.title);
        dest.writeString(this.content);
        dest.writeLong(this.create_time);
        dest.writeString(this.createrFacility);
        dest.writeInt(this.creater_id);
        dest.writeString(this.creater_name);
        dest.writeInt(this.f46675id);
        dest.writeString(this.photo);
    }
}
