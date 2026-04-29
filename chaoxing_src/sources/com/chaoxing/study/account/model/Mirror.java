package com.chaoxing.study.account.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class Mirror implements Parcelable {
    public static final Parcelable.Creator<Mirror> CREATOR = new C24088a();
    private String CourseDomain;
    private String FanyaAppDomain;
    private String MirrorDomain;
    private String MobilelearnDomain;
    private String MoocDomain;
    private String Passport2Domain;
    private String StatisticalWebDomain;
    private String StudyApiDomain;
    private String StudyStatisticalDomain;
    private String XxtClassDomain;
    private String YunPanDomain;
    private String csDomain;
    private String groupyd2Domain;
    private String groupydDomain;
    private int isnewmooc;
    private int mirroredDomain_mooc;
    private int mirroredDomain_yunpan;
    private String noteydDomain;
    private String noticeDomain;
    private int openPublicCourse;
    private String statisticydDomain;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.model.Mirror$a */
    public class C24088a implements Parcelable.Creator<Mirror> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Mirror createFromParcel(Parcel parcel) {
            return new Mirror(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Mirror[] newArray(int i11) {
            return new Mirror[i11];
        }
    }

    public Mirror() {
        this.mirroredDomain_mooc = -1;
        this.mirroredDomain_yunpan = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCourseDomain() {
        return this.CourseDomain;
    }

    public String getCsDomain() {
        return this.csDomain;
    }

    public String getDynamicDomain() {
        return this.groupyd2Domain;
    }

    public String getFanyaAppDomain() {
        return this.FanyaAppDomain;
    }

    public String getGroupDomain() {
        return this.groupydDomain;
    }

    public int getIsnewmooc() {
        return this.isnewmooc;
    }

    public String getMirrorDomain() {
        return this.MirrorDomain;
    }

    public int getMirroredDomain_mooc() {
        return this.mirroredDomain_mooc;
    }

    public int getMirroredDomain_yunpan() {
        return this.mirroredDomain_yunpan;
    }

    public String getMobilelearnDomain() {
        return this.MobilelearnDomain;
    }

    public String getMoocDomain() {
        return this.MoocDomain;
    }

    public String getNoteDomain() {
        return this.noteydDomain;
    }

    public String getNoticeDomain() {
        return this.noticeDomain;
    }

    public int getOpenPublicCourse() {
        return this.openPublicCourse;
    }

    public String getPassport2Domain() {
        return this.Passport2Domain;
    }

    public String getStatisticYdDomain() {
        return this.statisticydDomain;
    }

    public String getStatisticalWebDomain() {
        return this.StatisticalWebDomain;
    }

    public String getStudyApiDomain() {
        return this.StudyApiDomain;
    }

    public String getStudyStatisticalDomain() {
        return this.StudyStatisticalDomain;
    }

    public String getXxtClassDomain() {
        return this.XxtClassDomain;
    }

    public String getYunPanDomain() {
        return this.YunPanDomain;
    }

    public void setCourseDomain(String str) {
        this.CourseDomain = str;
    }

    public void setCsDomain(String str) {
        this.csDomain = str;
    }

    public void setDynamicDomain(String str) {
        this.groupyd2Domain = str;
    }

    public void setFanyaAppDomain(String str) {
        this.FanyaAppDomain = str;
    }

    public void setGroupDomain(String str) {
        this.groupydDomain = str;
    }

    public void setIsnewmooc(int i11) {
        this.isnewmooc = i11;
    }

    public void setMirrorDomain(String str) {
        this.MirrorDomain = str;
    }

    public void setMirroredDomain_mooc(int i11) {
        this.mirroredDomain_mooc = i11;
    }

    public void setMirroredDomain_yunpan(int i11) {
        this.mirroredDomain_yunpan = i11;
    }

    public void setMobilelearnDomain(String str) {
        this.MobilelearnDomain = str;
    }

    public void setMoocDomain(String str) {
        this.MoocDomain = str;
    }

    public void setNoteDomain(String str) {
        this.noteydDomain = str;
    }

    public void setNoticeDomain(String str) {
        this.noticeDomain = str;
    }

    public void setOpenPublicCourse(int i11) {
        this.openPublicCourse = i11;
    }

    public void setPassport2Domain(String str) {
        this.Passport2Domain = str;
    }

    public void setStatisticYdDomain(String str) {
        this.statisticydDomain = str;
    }

    public void setStatisticalWebDomain(String str) {
        this.StatisticalWebDomain = str;
    }

    public void setStudyApiDomain(String str) {
        this.StudyApiDomain = str;
    }

    public void setStudyStatisticalDomain(String str) {
        this.StudyStatisticalDomain = str;
    }

    public void setXxtClassDomain(String str) {
        this.XxtClassDomain = str;
    }

    public void setYunPanDomain(String str) {
        this.YunPanDomain = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.XxtClassDomain);
        parcel.writeString(this.StatisticalWebDomain);
        parcel.writeString(this.Passport2Domain);
        parcel.writeString(this.CourseDomain);
        parcel.writeString(this.FanyaAppDomain);
        parcel.writeString(this.MirrorDomain);
        parcel.writeString(this.StudyStatisticalDomain);
        parcel.writeString(this.StudyApiDomain);
        parcel.writeString(this.MoocDomain);
        parcel.writeString(this.csDomain);
        parcel.writeString(this.YunPanDomain);
        parcel.writeString(this.MobilelearnDomain);
        parcel.writeString(this.noteydDomain);
        parcel.writeString(this.noticeDomain);
        parcel.writeString(this.groupydDomain);
        parcel.writeString(this.groupyd2Domain);
        parcel.writeString(this.statisticydDomain);
        parcel.writeInt(this.isnewmooc);
        parcel.writeInt(this.openPublicCourse);
        parcel.writeInt(this.mirroredDomain_mooc);
        parcel.writeInt(this.mirroredDomain_yunpan);
    }

    public Mirror(Parcel parcel) {
        this.mirroredDomain_mooc = -1;
        this.mirroredDomain_yunpan = -1;
        this.XxtClassDomain = parcel.readString();
        this.StatisticalWebDomain = parcel.readString();
        this.Passport2Domain = parcel.readString();
        this.CourseDomain = parcel.readString();
        this.FanyaAppDomain = parcel.readString();
        this.MirrorDomain = parcel.readString();
        this.StudyStatisticalDomain = parcel.readString();
        this.StudyApiDomain = parcel.readString();
        this.MoocDomain = parcel.readString();
        this.csDomain = parcel.readString();
        this.YunPanDomain = parcel.readString();
        this.MobilelearnDomain = parcel.readString();
        this.noteydDomain = parcel.readString();
        this.noticeDomain = parcel.readString();
        this.groupydDomain = parcel.readString();
        this.groupyd2Domain = parcel.readString();
        this.statisticydDomain = parcel.readString();
        this.isnewmooc = parcel.readInt();
        this.openPublicCourse = parcel.readInt();
        this.mirroredDomain_mooc = parcel.readInt();
        this.mirroredDomain_yunpan = parcel.readInt();
    }
}
