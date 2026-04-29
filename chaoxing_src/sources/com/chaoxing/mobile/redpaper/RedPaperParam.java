package com.chaoxing.mobile.redpaper;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.live.LiveParams;
import com.chaoxing.mobile.resource.flower.UserFlowerData;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RedPaperParam implements Parcelable {
    public static final Parcelable.Creator<RedPaperParam> CREATOR = new C20763a();
    public static final String STYPE_CHAT_GROUP = "1";
    public static final String STYPE_CHAT_ROOM = "10";
    public static final String STYPE_CHAT_SINGLE = "2";
    public static final String STYPE_GROUP = "3";
    public static final String STYPE_NOTE = "4";
    public static final String STYPE_NOTE_REPLY = "7";
    public static final String STYPE_NOTICE = "5";
    public static final String STYPE_NOTICE_REPLY = "8";
    public static final String STYPE_TOPIC_REPLY = "6";
    private String appid;
    private ArrayList<Attachment> attachment;
    private String discription;
    private LiveParams liveInfo;
    private String logo;
    private String name;
    private String name2;
    private String name3;
    private Permission permission;
    private String sid;
    private String sid2;
    private String sid3;
    private String stype;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Permission implements Parcelable {
        public static final Parcelable.Creator<Permission> CREATOR = new C20762a();
        private UserFlowerData flower;
        private int type;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.redpaper.RedPaperParam$Permission$a */
        public class C20762a implements Parcelable.Creator<Permission> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Permission createFromParcel(Parcel source) {
                return new Permission(source);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Permission[] newArray(int size) {
                return new Permission[size];
            }
        }

        public Permission() {
            this.type = 1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public UserFlowerData getFlower() {
            return this.flower;
        }

        public int getType() {
            return this.type;
        }

        public void setFlower(UserFlowerData flower) {
            this.flower = flower;
        }

        public void setType(int type) {
            this.type = type;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.type);
            dest.writeParcelable(this.flower, flags);
        }

        public Permission(Parcel in2) {
            this.type = 1;
            this.type = in2.readInt();
            this.flower = (UserFlowerData) in2.readParcelable(UserFlowerData.class.getClassLoader());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.redpaper.RedPaperParam$a */
    public class C20763a implements Parcelable.Creator<RedPaperParam> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RedPaperParam createFromParcel(Parcel source) {
            return new RedPaperParam(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RedPaperParam[] newArray(int size) {
            return new RedPaperParam[size];
        }
    }

    public RedPaperParam() {
        this.appid = "1";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void setAttachment(ArrayList<Attachment> attachment) {
        this.attachment = attachment;
    }

    public String getAppid() {
        return this.appid;
    }

    public ArrayList<Attachment> getAttachment() {
        return this.attachment;
    }

    public String getDiscription() {
        return this.discription;
    }

    public LiveParams getLiveInfo() {
        return this.liveInfo;
    }

    public String getLogo() {
        return this.logo;
    }

    public String getName() {
        return this.name;
    }

    public String getName2() {
        return this.name2;
    }

    public String getName3() {
        return this.name3;
    }

    public Permission getPermission() {
        return this.permission;
    }

    public String getSid() {
        return this.sid;
    }

    public String getSid2() {
        return this.sid2;
    }

    public String getSid3() {
        return this.sid3;
    }

    public String getStype() {
        return this.stype;
    }

    public void setAppid(String appid) {
        this.appid = appid;
    }

    public void setAttachment(Attachment attachment) {
        ArrayList<Attachment> arrayList = new ArrayList<>();
        this.attachment = arrayList;
        arrayList.add(attachment);
    }

    public void setDiscription(String discription) {
        this.discription = discription;
    }

    public void setLiveInfo(LiveParams liveInfo) {
        this.liveInfo = liveInfo;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setName2(String name2) {
        this.name2 = name2;
    }

    public void setName3(String name3) {
        this.name3 = name3;
    }

    public void setPermission(Permission permission) {
        this.permission = permission;
    }

    public void setSid(String sid) {
        this.sid = sid;
    }

    public void setSid2(String sid2) {
        this.sid2 = sid2;
    }

    public void setSid3(String sid3) {
        this.sid3 = sid3;
    }

    public void setStype(String stype) {
        this.stype = stype;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.appid);
        dest.writeString(this.name);
        dest.writeString(this.name2);
        dest.writeString(this.name3);
        dest.writeString(this.discription);
        dest.writeString(this.stype);
        dest.writeString(this.sid);
        dest.writeString(this.sid2);
        dest.writeString(this.sid3);
        dest.writeParcelable(this.liveInfo, flags);
        dest.writeTypedList(this.attachment);
        dest.writeString(this.logo);
        dest.writeParcelable(this.permission, flags);
    }

    public RedPaperParam(Parcel in2) {
        this.appid = "1";
        this.appid = in2.readString();
        this.name = in2.readString();
        this.name2 = in2.readString();
        this.name3 = in2.readString();
        this.discription = in2.readString();
        this.stype = in2.readString();
        this.sid = in2.readString();
        this.sid2 = in2.readString();
        this.sid3 = in2.readString();
        this.liveInfo = (LiveParams) in2.readParcelable(LiveParams.class.getClassLoader());
        this.attachment = in2.createTypedArrayList(Attachment.CREATOR);
        this.logo = in2.readString();
        this.permission = (Permission) in2.readParcelable(Permission.class.getClassLoader());
    }
}
