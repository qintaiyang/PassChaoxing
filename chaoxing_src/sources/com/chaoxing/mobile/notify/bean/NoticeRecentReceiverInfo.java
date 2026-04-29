package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeRecentReceiverInfo implements Parcelable {
    public static final Parcelable.Creator<NoticeRecentReceiverInfo> CREATOR = new C19041a();
    private String ext;
    private String fid;
    private String funDept;

    /* renamed from: id */
    private String f69653id;
    private String name;
    private List<String> pic;
    private String puid;
    private int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.NoticeRecentReceiverInfo$a */
    public class C19041a implements Parcelable.Creator<NoticeRecentReceiverInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoticeRecentReceiverInfo createFromParcel(Parcel source) {
            return new NoticeRecentReceiverInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoticeRecentReceiverInfo[] newArray(int size) {
            return new NoticeRecentReceiverInfo[size];
        }
    }

    public NoticeRecentReceiverInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NoticeRecentReceiverInfo(Parcel in2) {
        this.puid = in2.readString();
        this.f69653id = in2.readString();
        this.name = in2.readString();
        this.pic = in2.createStringArrayList();
        this.type = in2.readInt();
        this.ext = in2.readString();
        this.fid = in2.readString();
        this.funDept = in2.readString();
    }

    public String getExt() {
        return this.ext;
    }

    public String getFid() {
        return this.fid;
    }

    public String getFunDept() {
        return this.funDept;
    }

    public String getId() {
        return this.f69653id;
    }

    public String getName() {
        return this.name;
    }

    public List<String> getPic() {
        return this.pic;
    }

    public String getPuid() {
        return this.puid;
    }

    public int getType() {
        return this.type;
    }

    public void setExt(String ext) {
        this.ext = ext;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }

    public void setFunDept(String funDept) {
        this.funDept = funDept;
    }

    public void setId(String id2) {
        this.f69653id = id2;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPic(List<String> pic) {
        this.pic = pic;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.puid);
        dest.writeString(this.f69653id);
        dest.writeString(this.name);
        dest.writeStringList(this.pic);
        dest.writeInt(this.type);
        dest.writeString(this.ext);
        dest.writeString(this.fid);
        dest.writeString(this.funDept);
    }

    public void readFromParcel(Parcel source) {
        this.puid = source.readString();
        this.f69653id = source.readString();
        this.name = source.readString();
        this.pic = source.createStringArrayList();
        this.type = source.readInt();
        this.ext = source.readString();
        this.fid = source.readString();
        this.funDept = source.readString();
    }
}
