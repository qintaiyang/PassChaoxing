package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class Note4ReplyMe implements Parcelable {
    public static final Parcelable.Creator<Note4ReplyMe> CREATOR = new C13582a();
    private String cid;
    private String content;
    private long create_time;
    private String createrFacility;
    private int creater_id;
    private String creater_name;
    private String extension;

    /* renamed from: id */
    private int f46672id;
    private String photo;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.Note4ReplyMe$a */
    public class C13582a implements Parcelable.Creator<Note4ReplyMe> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Note4ReplyMe createFromParcel(Parcel in2) {
            return new Note4ReplyMe(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Note4ReplyMe[] newArray(int size) {
            return new Note4ReplyMe[size];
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

    public String getExtension() {
        return this.extension;
    }

    public int getId() {
        return this.f46672id;
    }

    public String getPhoto() {
        return this.photo;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isCooperateNote() {
        if (TextUtils.isEmpty(this.extension)) {
            return false;
        }
        try {
            return new JSONObject(this.extension).optInt("cooperateVersion") > 0;
        } catch (JSONException e11) {
            throw new RuntimeException(e11);
        }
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

    public void setExtension(String extension) {
        this.extension = extension;
    }

    public void setId(int id2) {
        this.f46672id = id2;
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
        parcel.writeString(this.content);
        parcel.writeLong(this.create_time);
        parcel.writeString(this.createrFacility);
        parcel.writeInt(this.creater_id);
        parcel.writeString(this.creater_name);
        parcel.writeInt(this.f46672id);
        parcel.writeString(this.photo);
        parcel.writeString(this.title);
        parcel.writeString(this.extension);
    }

    public Note4ReplyMe(Parcel in2) {
        this.cid = in2.readString();
        this.content = in2.readString();
        this.create_time = in2.readLong();
        this.createrFacility = in2.readString();
        this.creater_id = in2.readInt();
        this.creater_name = in2.readString();
        this.f46672id = in2.readInt();
        this.photo = in2.readString();
        this.title = in2.readString();
        this.extension = in2.readString();
    }
}
