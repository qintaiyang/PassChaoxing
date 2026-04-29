package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupMessage implements Parcelable {
    public static final Parcelable.Creator<GroupMessage> CREATOR = new C13528a();
    private long applyTime;
    private String c_name;
    private int checkPersonId;
    private String checkPersonName;
    private String checkPersonPhoto;
    private long checkTime;
    private String check_schoolName;
    private int circleId;
    private int count;

    /* renamed from: id */
    private int f46505id;
    private int inviterPuid;
    private int isCheck;
    private String joinDesc;
    private TopicImage logo_img;
    private int personId;
    private List<String> photoList;
    private int reviewerPuid;
    private int type;
    private String u_name;
    private String u_photo;
    private String u_schoolName;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.GroupMessage$a */
    public class C13528a implements Parcelable.Creator<GroupMessage> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GroupMessage createFromParcel(Parcel in2) {
            return new GroupMessage(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public GroupMessage[] newArray(int size) {
            return new GroupMessage[size];
        }
    }

    public GroupMessage() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public GroupMessage(Parcel in2) {
        this.applyTime = in2.readLong();
        this.c_name = in2.readString();
        this.checkPersonId = in2.readInt();
        this.reviewerPuid = in2.readInt();
        this.checkPersonName = in2.readString();
        this.check_schoolName = in2.readString();
        this.checkPersonPhoto = in2.readString();
        this.checkTime = in2.readLong();
        this.circleId = in2.readInt();
        this.f46505id = in2.readInt();
        this.isCheck = in2.readInt();
        this.joinDesc = in2.readString();
        this.logo_img = (TopicImage) in2.readParcelable(TopicImage.class.getClassLoader());
        this.personId = in2.readInt();
        this.inviterPuid = in2.readInt();
        this.photoList = in2.createStringArrayList();
        this.type = in2.readInt();
        this.u_name = in2.readString();
        this.u_photo = in2.readString();
        this.u_schoolName = in2.readString();
        this.count = in2.readInt();
    }

    public long getApplyTime() {
        return this.applyTime;
    }

    public String getC_name() {
        return this.c_name;
    }

    public int getCheckPersonId() {
        return this.checkPersonId;
    }

    public String getCheckPersonName() {
        return this.checkPersonName;
    }

    public String getCheckPersonPhoto() {
        return this.checkPersonPhoto;
    }

    public long getCheckTime() {
        return this.checkTime;
    }

    public String getCheck_schoolName() {
        return this.check_schoolName;
    }

    public int getCircleId() {
        return this.circleId;
    }

    public int getCount() {
        return this.count;
    }

    public int getId() {
        return this.f46505id;
    }

    public int getInviterPuid() {
        return this.inviterPuid;
    }

    public int getIsCheck() {
        return this.isCheck;
    }

    public String getJoinDesc() {
        return this.joinDesc;
    }

    public TopicImage getLogo_img() {
        return this.logo_img;
    }

    public int getPersonId() {
        return this.personId;
    }

    public List<String> getPhotoList() {
        return this.photoList;
    }

    public int getReviewerPuid() {
        return this.reviewerPuid;
    }

    public int getType() {
        return this.type;
    }

    public String getU_name() {
        return this.u_name;
    }

    public String getU_photo() {
        return this.u_photo;
    }

    public String getU_schoolName() {
        return this.u_schoolName;
    }

    public void setApplyTime(long applyTime) {
        this.applyTime = applyTime;
    }

    public void setC_name(String c_name) {
        this.c_name = c_name;
    }

    public void setCheckPersonId(int checkPersonId) {
        this.checkPersonId = checkPersonId;
    }

    public void setCheckPersonName(String checkPersonName) {
        this.checkPersonName = checkPersonName;
    }

    public void setCheckPersonPhoto(String checkPersonPhoto) {
        this.checkPersonPhoto = checkPersonPhoto;
    }

    public void setCheckTime(long checkTime) {
        this.checkTime = checkTime;
    }

    public void setCheck_schoolName(String check_schoolName) {
        this.check_schoolName = check_schoolName;
    }

    public void setCircleId(int circleId) {
        this.circleId = circleId;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public void setId(int id2) {
        this.f46505id = id2;
    }

    public void setInviterPuid(int inviterPuid) {
        this.inviterPuid = inviterPuid;
    }

    public void setIsCheck(int isCheck) {
        this.isCheck = isCheck;
    }

    public void setJoinDesc(String joinDesc) {
        this.joinDesc = joinDesc;
    }

    public void setLogo_img(TopicImage logo_img) {
        this.logo_img = logo_img;
    }

    public void setPersonId(int personId) {
        this.personId = personId;
    }

    public void setPhotoList(List<String> photoList) {
        this.photoList = photoList;
    }

    public void setReviewerPuid(int reviewerPuid) {
        this.reviewerPuid = reviewerPuid;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setU_name(String u_name) {
        this.u_name = u_name;
    }

    public void setU_photo(String u_photo) {
        this.u_photo = u_photo;
    }

    public void setU_schoolName(String u_schoolName) {
        this.u_schoolName = u_schoolName;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.applyTime);
        dest.writeString(this.c_name);
        dest.writeInt(this.checkPersonId);
        dest.writeInt(this.reviewerPuid);
        dest.writeString(this.checkPersonName);
        dest.writeString(this.check_schoolName);
        dest.writeString(this.checkPersonPhoto);
        dest.writeLong(this.checkTime);
        dest.writeInt(this.circleId);
        dest.writeInt(this.f46505id);
        dest.writeInt(this.isCheck);
        dest.writeString(this.joinDesc);
        dest.writeParcelable(this.logo_img, flags);
        dest.writeInt(this.personId);
        dest.writeInt(this.inviterPuid);
        dest.writeStringList(this.photoList);
        dest.writeInt(this.type);
        dest.writeString(this.u_name);
        dest.writeString(this.u_photo);
        dest.writeString(this.u_schoolName);
        dest.writeInt(this.count);
    }
}
