package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.bean.ForwardSetting;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttCourse implements Parcelable {
    public static final Parcelable.Creator<AttCourse> CREATOR = new C8307a();
    private String cardId;
    private int comeFrom;
    private String courseName;
    private ForwardSetting forwardCourse;
    private String knowledgeContent;
    private String knowledgeId;
    private String knowledgeLabel;
    private String knowledgeLogo;
    private String knowledgeUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.AttCourse$a */
    public class C8307a implements Parcelable.Creator<AttCourse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttCourse createFromParcel(Parcel parcel) {
            return new AttCourse(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttCourse[] newArray(int i11) {
            return new AttCourse[i11];
        }
    }

    public AttCourse() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AttCourse(Parcel parcel) {
        this.forwardCourse = (ForwardSetting) parcel.readParcelable(ForwardSetting.class.getClassLoader());
        this.knowledgeId = parcel.readString();
        this.knowledgeLogo = parcel.readString();
        this.knowledgeLabel = parcel.readString();
        this.knowledgeUrl = parcel.readString();
        this.knowledgeContent = parcel.readString();
        this.courseName = parcel.readString();
        this.comeFrom = parcel.readInt();
        this.cardId = parcel.readString();
    }

    public String getCardId() {
        return this.cardId;
    }

    public int getComeFrom() {
        return this.comeFrom;
    }

    public String getCourseName() {
        return this.courseName;
    }

    public String getKnowledgeContent() {
        return this.knowledgeContent;
    }

    public String getKnowledgeId() {
        return this.knowledgeId;
    }

    public String getKnowledgeLabel() {
        return this.knowledgeLabel;
    }

    public String getKnowledgeLogo() {
        return this.knowledgeLogo;
    }

    public String getKnowledgeUrl() {
        return this.knowledgeUrl;
    }

    public ForwardSetting getforwardCourse() {
        return this.forwardCourse;
    }

    public void setCardId(String str) {
        this.cardId = str;
    }

    public void setComeFrom(int i11) {
        this.comeFrom = i11;
    }

    public void setCourseName(String str) {
        this.courseName = str;
    }

    public void setKnowledgeContent(String str) {
        this.knowledgeContent = str;
    }

    public void setKnowledgeId(String str) {
        this.knowledgeId = str;
    }

    public void setKnowledgeLabel(String str) {
        this.knowledgeLabel = str;
    }

    public void setKnowledgeLogo(String str) {
        this.knowledgeLogo = str;
    }

    public void setKnowledgeUrl(String str) {
        this.knowledgeUrl = str;
    }

    public void setforwardCourse(ForwardSetting forwardSetting) {
        this.forwardCourse = forwardSetting;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable(this.forwardCourse, i11);
        parcel.writeString(this.knowledgeId);
        parcel.writeString(this.knowledgeLogo);
        parcel.writeString(this.knowledgeLabel);
        parcel.writeString(this.knowledgeUrl);
        parcel.writeString(this.knowledgeContent);
        parcel.writeString(this.courseName);
        parcel.writeInt(this.comeFrom);
        parcel.writeString(this.cardId);
    }
}
