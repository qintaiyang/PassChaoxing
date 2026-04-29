package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class Reply4AtMe implements Parcelable {
    public static final Parcelable.Creator<Reply4AtMe> CREATOR = new C13594a();
    private String content;
    private long create_time;
    private String createrFacility;
    private int creater_id;
    private String creater_name;

    /* renamed from: id */
    private int f46679id;
    private List<TopicImage> img_data;
    private String photo;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.Reply4AtMe$a */
    public class C13594a implements Parcelable.Creator<Reply4AtMe> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Reply4AtMe createFromParcel(Parcel in2) {
            return new Reply4AtMe(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Reply4AtMe[] newArray(int size) {
            return new Reply4AtMe[size];
        }
    }

    public Reply4AtMe() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Reply4AtMe(Parcel in2) {
        this.content = in2.readString();
        this.create_time = in2.readLong();
        this.createrFacility = in2.readString();
        this.creater_id = in2.readInt();
        this.creater_name = in2.readString();
        this.f46679id = in2.readInt();
        ArrayList arrayList = new ArrayList();
        this.img_data = arrayList;
        in2.readList(arrayList, TopicImage.class.getClassLoader());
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
        return this.f46679id;
    }

    public List<TopicImage> getImg_data() {
        return this.img_data;
    }

    public String getPhoto() {
        return this.photo;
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
        this.f46679id = id2;
    }

    public void setImg_data(List<TopicImage> img_data) {
        this.img_data = img_data;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.content);
        dest.writeLong(this.create_time);
        dest.writeString(this.createrFacility);
        dest.writeInt(this.creater_id);
        dest.writeString(this.creater_name);
        dest.writeInt(this.f46679id);
        dest.writeList(this.img_data);
        dest.writeString(this.photo);
    }
}
