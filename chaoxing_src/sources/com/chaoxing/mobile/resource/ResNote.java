package com.chaoxing.mobile.resource;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResNote implements Parcelable {
    public static final Parcelable.Creator<ResNote> CREATOR = new C20883a();
    private String cid;
    private String createrId;
    private String createrName;
    private String createrPuid;
    private String extension;
    private List<String> imgs;
    private int isRtf;
    private String shareUrl;
    private String summary;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResNote$a */
    public class C20883a implements Parcelable.Creator<ResNote> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResNote createFromParcel(Parcel in2) {
            return new ResNote(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResNote[] newArray(int size) {
            return new ResNote[size];
        }
    }

    public ResNote() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ResNote(Parcel in2) {
        this.cid = in2.readString();
        this.createrId = in2.readString();
        this.createrPuid = in2.readString();
        this.createrName = in2.readString();
        this.title = in2.readString();
        this.shareUrl = in2.readString();
        this.summary = in2.readString();
        this.imgs = in2.createStringArrayList();
        this.isRtf = in2.readInt();
        this.extension = in2.readString();
    }

    public String getCid() {
        return this.cid;
    }

    public String getCreaterId() {
        return this.createrId;
    }

    public String getCreaterName() {
        return this.createrName;
    }

    public String getCreaterPuid() {
        return this.createrPuid;
    }

    public String getExtension() {
        return this.extension;
    }

    public List<String> getImgs() {
        return this.imgs;
    }

    public int getIsRtf() {
        return this.isRtf;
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

    public boolean isCooperateNote() {
        if (TextUtils.isEmpty(this.extension)) {
            return false;
        }
        try {
            return new JSONObject(this.extension).optInt("cooperateVersion") > 0;
        } catch (JSONException e11) {
            throw new RuntimeException(e11);
        }
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    public void setCreaterId(String createrId) {
        this.createrId = createrId;
    }

    public void setCreaterName(String createrName) {
        this.createrName = createrName;
    }

    public void setCreaterPuid(String createrPuid) {
        this.createrPuid = createrPuid;
    }

    public void setExtension(String extension) {
        this.extension = extension;
    }

    public void setImgs(List<String> imgs) {
        this.imgs = imgs;
    }

    public void setIsRtf(int isRtf) {
        this.isRtf = isRtf;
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

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.cid);
        dest.writeString(this.createrId);
        dest.writeString(this.createrPuid);
        dest.writeString(this.createrName);
        dest.writeString(this.title);
        dest.writeString(this.shareUrl);
        dest.writeString(this.summary);
        dest.writeStringList(this.imgs);
        dest.writeInt(this.isRtf);
        dest.writeString(this.extension);
    }
}
