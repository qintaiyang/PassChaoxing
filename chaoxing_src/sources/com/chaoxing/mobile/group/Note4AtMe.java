package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class Note4AtMe implements Parcelable {
    public static final Parcelable.Creator<Note4AtMe> CREATOR = new C13581a();
    private String cid;
    private String content;
    private long create_time;
    private String createrFacility;
    private int creater_id;
    private String creater_name;

    /* renamed from: id */
    private int f46671id;
    private String photo;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.Note4AtMe$a */
    public class C13581a implements Parcelable.Creator<Note4AtMe> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Note4AtMe createFromParcel(Parcel in2) {
            return new Note4AtMe(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Note4AtMe[] newArray(int size) {
            return new Note4AtMe[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCid() {
        return this.cid;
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
        return this.f46671id;
    }

    public String getPhoto() {
        return this.photo;
    }

    public String getTitle() {
        return this.title;
    }

    public void setCid(String cid) {
        this.cid = cid;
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
        this.f46671id = id2;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.cid);
        parcel.writeString(this.title);
        parcel.writeString(this.content);
        parcel.writeLong(this.create_time);
        parcel.writeString(this.createrFacility);
        parcel.writeInt(this.creater_id);
        parcel.writeString(this.creater_name);
        parcel.writeInt(this.f46671id);
        parcel.writeString(this.photo);
    }

    public Note4AtMe(Parcel in2) {
        this.cid = in2.readString();
        this.title = in2.readString();
        this.content = in2.readString();
        this.create_time = in2.readLong();
        this.createrFacility = in2.readString();
        this.creater_id = in2.readInt();
        this.creater_name = in2.readString();
        this.f46671id = in2.readInt();
        this.photo = in2.readString();
    }
}
