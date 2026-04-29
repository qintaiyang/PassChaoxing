package com.chaoxing.mobile.resource;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResTopic implements Parcelable {
    public static final Parcelable.Creator<ResTopic> CREATOR = new C20915a();
    private String bbsid;
    private String circleId;
    private String circleName;
    private String createrId;
    private String createrName;

    /* renamed from: id */
    private String f76778id;
    private List<String> imgs;
    private String shareUrl;
    private String summary;
    private String title;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResTopic$a */
    public class C20915a implements Parcelable.Creator<ResTopic> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResTopic createFromParcel(Parcel source) {
            return new ResTopic(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResTopic[] newArray(int size) {
            return new ResTopic[size];
        }
    }

    public ResTopic() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ResTopic(Parcel in2) {
        this.circleId = in2.readString();
        this.bbsid = in2.readString();
        this.circleName = in2.readString();
        this.f76778id = in2.readString();
        this.uuid = in2.readString();
        this.createrId = in2.readString();
        this.createrName = in2.readString();
        this.title = in2.readString();
        this.shareUrl = in2.readString();
        this.summary = in2.readString();
        this.imgs = in2.createStringArrayList();
    }

    public String getBbsid() {
        return this.bbsid;
    }

    public String getCircleId() {
        return this.circleId;
    }

    public String getCircleName() {
        return this.circleName;
    }

    public String getCreaterId() {
        return this.createrId;
    }

    public String getCreaterName() {
        return this.createrName;
    }

    public String getId() {
        return this.f76778id;
    }

    public List<String> getImgs() {
        return this.imgs;
    }

    public String getShareUrl() {
        return this.shareUrl;
    }

    public String getSummary() {
        return this.summary;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setBbsid(String bbsid) {
        this.bbsid = bbsid;
    }

    public void setCircleId(String circleId) {
        this.circleId = circleId;
    }

    public void setCircleName(String circleName) {
        this.circleName = circleName;
    }

    public void setCreaterId(String createrId) {
        this.createrId = createrId;
    }

    public void setCreaterName(String createrName) {
        this.createrName = createrName;
    }

    public void setId(String id2) {
        this.f76778id = id2;
    }

    public void setImgs(List<String> imgs) {
        this.imgs = imgs;
    }

    public void setShareUrl(String shareUrl) {
        this.shareUrl = shareUrl;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.circleId);
        dest.writeString(this.bbsid);
        dest.writeString(this.circleName);
        dest.writeString(this.f76778id);
        dest.writeString(this.uuid);
        dest.writeString(this.createrId);
        dest.writeString(this.createrName);
        dest.writeString(this.title);
        dest.writeString(this.shareUrl);
        dest.writeString(this.summary);
        dest.writeStringList(this.imgs);
    }
}
