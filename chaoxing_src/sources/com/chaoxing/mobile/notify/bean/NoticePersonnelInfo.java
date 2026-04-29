package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticePersonnelInfo implements Parcelable {
    public static final Parcelable.Creator<NoticePersonnelInfo> CREATOR = new C19036a();
    String chatId;
    String circleId;
    String clazzId;
    String deptId;
    String ext;
    String funDept;

    /* renamed from: id */
    String f69651id;
    String name;
    int opt;
    String pic;
    String puid;
    String recentReceiverPic;
    int type;
    String userId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.NoticePersonnelInfo$a */
    public class C19036a implements Parcelable.Creator<NoticePersonnelInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoticePersonnelInfo createFromParcel(Parcel source) {
            return new NoticePersonnelInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoticePersonnelInfo[] newArray(int size) {
            return new NoticePersonnelInfo[size];
        }
    }

    public NoticePersonnelInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NoticePersonnelInfo(Parcel in2) {
        this.name = in2.readString();
        this.puid = in2.readString();
        this.circleId = in2.readString();
        this.deptId = in2.readString();
        this.clazzId = in2.readString();
        this.type = in2.readInt();
        this.opt = in2.readInt();
        this.pic = in2.readString();
        this.chatId = in2.readString();
        this.f69651id = in2.readString();
        this.ext = in2.readString();
        this.recentReceiverPic = in2.readString();
        this.funDept = in2.readString();
        this.userId = in2.readString();
    }

    public String getChatId() {
        return this.chatId;
    }

    public String getCircleId() {
        return this.circleId;
    }

    public String getClazzId() {
        return this.clazzId;
    }

    public String getDeptId() {
        return this.deptId;
    }

    public String getExt() {
        return this.ext;
    }

    public String getFunDept() {
        return this.funDept;
    }

    public String getId() {
        return this.f69651id;
    }

    public String getName() {
        return this.name;
    }

    public int getOpt() {
        return this.opt;
    }

    public String getPic() {
        return this.pic;
    }

    public String getPuid() {
        return this.puid;
    }

    public String getRecentReceiverPic() {
        return this.recentReceiverPic;
    }

    public int getType() {
        return this.type;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setChatId(String chatId) {
        this.chatId = chatId;
    }

    public void setCircleId(String circleId) {
        this.circleId = circleId;
    }

    public void setClazzId(String clazzId) {
        this.clazzId = clazzId;
    }

    public void setDeptId(String deptId) {
        this.deptId = deptId;
    }

    public void setExt(String ext) {
        this.ext = ext;
    }

    public void setFunDept(String funDept) {
        this.funDept = funDept;
    }

    public void setId(String id2) {
        this.f69651id = id2;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setOpt(int opt) {
        this.opt = opt;
    }

    public void setPic(String pic) {
        this.pic = pic;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setRecentReceiverPic(String recentReceiverPic) {
        this.recentReceiverPic = recentReceiverPic;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.name);
        dest.writeString(this.puid);
        dest.writeString(this.circleId);
        dest.writeString(this.deptId);
        dest.writeString(this.clazzId);
        dest.writeInt(this.type);
        dest.writeInt(this.opt);
        dest.writeString(this.pic);
        dest.writeString(this.chatId);
        dest.writeString(this.f69651id);
        dest.writeString(this.ext);
        dest.writeString(this.recentReceiverPic);
        dest.writeString(this.funDept);
        dest.writeString(this.userId);
    }

    public void readFromParcel(Parcel source) {
        this.name = source.readString();
        this.puid = source.readString();
        this.circleId = source.readString();
        this.deptId = source.readString();
        this.clazzId = source.readString();
        this.type = source.readInt();
        this.opt = source.readInt();
        this.pic = source.readString();
        this.chatId = source.readString();
        this.f69651id = source.readString();
        this.ext = source.readString();
        this.recentReceiverPic = source.readString();
        this.funDept = source.readString();
        this.userId = source.readString();
    }
}
