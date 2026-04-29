package com.chaoxing.mobile.fanya.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClassManageInfo implements Parcelable {
    public static final Parcelable.Creator<ClassManageInfo> CREATOR = new C12281a();
    private int addStudentBycouseSet;
    private int alertClazzDetail;
    private String clazzName;
    private String clsInviteCode;
    private String clsInviteCodeImg;
    private int clsaddverify;
    private int enableInvitecode;
    private List<ClassManageGroup> group;
    private int groupPower;
    private int hideRetire;
    private int isMoreStudet;
    private int isretire;
    private int review;
    private int studentCount;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.model.ClassManageInfo$a */
    public class C12281a implements Parcelable.Creator<ClassManageInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ClassManageInfo createFromParcel(Parcel in2) {
            return new ClassManageInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ClassManageInfo[] newArray(int size) {
            return new ClassManageInfo[size];
        }
    }

    public ClassManageInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ClassManageInfo(Parcel in2) {
        this.studentCount = in2.readInt();
        this.review = in2.readInt();
        this.clsInviteCodeImg = in2.readString();
        this.addStudentBycouseSet = in2.readInt();
        this.enableInvitecode = in2.readInt();
        this.isMoreStudet = in2.readInt();
        this.clsInviteCode = in2.readString();
        this.clazzName = in2.readString();
        this.clsaddverify = in2.readInt();
        this.groupPower = in2.readInt();
        this.alertClazzDetail = in2.readInt();
        this.group = in2.createTypedArrayList(ClassManageGroup.CREATOR);
        this.isretire = in2.readInt();
        this.hideRetire = in2.readInt();
    }

    public int getAddStudentBycouseSet() {
        return this.addStudentBycouseSet;
    }

    public int getAlertClazzDetail() {
        return this.alertClazzDetail;
    }

    public String getClazzName() {
        return this.clazzName;
    }

    public String getClsInviteCode() {
        return this.clsInviteCode;
    }

    public String getClsInviteCodeImg() {
        return this.clsInviteCodeImg;
    }

    public int getClsaddverify() {
        return this.clsaddverify;
    }

    public int getEnableInvitecode() {
        return this.enableInvitecode;
    }

    public List<ClassManageGroup> getGroup() {
        return this.group;
    }

    public int getGroupPower() {
        return this.groupPower;
    }

    public int getHideRetire() {
        return this.hideRetire;
    }

    public int getIsMoreStudet() {
        return this.isMoreStudet;
    }

    public int getIsretire() {
        return this.isretire;
    }

    public int getReview() {
        return this.review;
    }

    public int getStudentCount() {
        return this.studentCount;
    }

    public void setAddStudentBycouseSet(int addStudentBycouseSet) {
        this.addStudentBycouseSet = addStudentBycouseSet;
    }

    public void setAlertClazzDetail(int alertClazzDetail) {
        this.alertClazzDetail = alertClazzDetail;
    }

    public void setClazzName(String clazzName) {
        this.clazzName = clazzName;
    }

    public void setClsInviteCode(String clsInviteCode) {
        this.clsInviteCode = clsInviteCode;
    }

    public void setClsInviteCodeImg(String clsInviteCodeImg) {
        this.clsInviteCodeImg = clsInviteCodeImg;
    }

    public void setClsaddverify(int clsaddverify) {
        this.clsaddverify = clsaddverify;
    }

    public void setEnableInvitecode(int enableInvitecode) {
        this.enableInvitecode = enableInvitecode;
    }

    public void setGroup(List<ClassManageGroup> group) {
        this.group = group;
    }

    public void setGroupPower(int groupPower) {
        this.groupPower = groupPower;
    }

    public void setHideRetire(int hideRetire) {
        this.hideRetire = hideRetire;
    }

    public void setIsMoreStudet(int isMoreStudet) {
        this.isMoreStudet = isMoreStudet;
    }

    public void setIsretire(int isretire) {
        this.isretire = isretire;
    }

    public void setReview(int review) {
        this.review = review;
    }

    public void setStudentCount(int studentCount) {
        this.studentCount = studentCount;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.studentCount);
        dest.writeInt(this.review);
        dest.writeString(this.clsInviteCodeImg);
        dest.writeInt(this.addStudentBycouseSet);
        dest.writeInt(this.enableInvitecode);
        dest.writeInt(this.isMoreStudet);
        dest.writeString(this.clsInviteCode);
        dest.writeString(this.clazzName);
        dest.writeInt(this.clsaddverify);
        dest.writeInt(this.groupPower);
        dest.writeInt(this.alertClazzDetail);
        dest.writeTypedList(this.group);
        dest.writeInt(this.isretire);
        dest.writeInt(this.hideRetire);
    }
}
