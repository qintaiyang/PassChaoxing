package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class Reply implements Parcelable {
    public static final Parcelable.Creator<Reply> CREATOR = new C13593a();
    private long create_time;
    private int creater_id;
    private List<TopicImage> img_data;
    private String logo;
    private String name;
    private String rContent;
    private int rId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.Reply$a */
    public class C13593a implements Parcelable.Creator<Reply> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Reply createFromParcel(Parcel parcel) {
            return new Reply(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Reply[] newArray(int i11) {
            return new Reply[i11];
        }
    }

    public Reply() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Reply(Parcel source) {
        this.rId = source.readInt();
        this.rContent = source.readString();
        this.create_time = source.readLong();
        this.creater_id = source.readInt();
        this.logo = source.readString();
        this.name = source.readString();
        source.readList(this.img_data, TopicImage.class.getClassLoader());
    }

    public long getCreate_time() {
        return this.create_time;
    }

    public int getCreater_id() {
        return this.creater_id;
    }

    public List<TopicImage> getImg_data() {
        return this.img_data;
    }

    public String getLogo() {
        return this.logo;
    }

    public String getName() {
        return this.name;
    }

    public String getrContent() {
        return this.rContent;
    }

    public int getrId() {
        return this.rId;
    }

    public void setCreate_time(long create_time) {
        this.create_time = create_time;
    }

    public void setCreater_id(int creater_id) {
        this.creater_id = creater_id;
    }

    public void setImg_data(List<TopicImage> img_data) {
        this.img_data = img_data;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setrContent(String rContent) {
        this.rContent = rContent;
    }

    public void setrId(int rId) {
        this.rId = rId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i11) {
        dest.writeInt(this.rId);
        dest.writeString(this.rContent);
        dest.writeLong(this.create_time);
        dest.writeInt(this.creater_id);
        dest.writeString(this.logo);
        dest.writeString(this.name);
        dest.writeList(this.img_data);
    }
}
