package com.chaoxing.mobile.activity;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.login.model.AboutOtherConfig;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class PromotionData implements Parcelable {
    public static final Parcelable.Creator<PromotionData> CREATOR = new C8238a();
    private AboutOtherConfig aboutOthersConfig;

    /* renamed from: ad */
    private List<C8214Ad> f26927ad;
    private AgreeConfig agreeConfig;
    private String aiAsrPercent;
    private String aiVoicePercent;
    private CurUserConfig curUserConfig;
    private String cxAsrPercent;
    private int forbidShare;
    private GrayConfig grayConfig;
    private int inviteCodeDuration;
    private NoteConfig noteConfig;
    private int realnameForAlbumAndCamera;
    private int realnameForGroup;
    private int realnameForYunpan;
    private Rights rights;
    private String version;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.activity.PromotionData$a */
    public class C8238a implements Parcelable.Creator<PromotionData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PromotionData createFromParcel(Parcel in2) {
            return new PromotionData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PromotionData[] newArray(int size) {
            return new PromotionData[size];
        }
    }

    public PromotionData() {
        this.inviteCodeDuration = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AboutOtherConfig getAboutOthersConfig() {
        return this.aboutOthersConfig;
    }

    public List<C8214Ad> getAd() {
        return this.f26927ad;
    }

    public AgreeConfig getAgreeConfig() {
        return this.agreeConfig;
    }

    public String getAiAsrPercent() {
        return this.aiAsrPercent;
    }

    public String getAiVoicePercent() {
        return this.aiVoicePercent;
    }

    public CurUserConfig getCurUserConfig() {
        return this.curUserConfig;
    }

    public String getCxAsrPercent() {
        return this.cxAsrPercent;
    }

    public int getForbidShare() {
        return this.forbidShare;
    }

    public GrayConfig getGrayConfig() {
        return this.grayConfig;
    }

    public int getInviteCodeDuration() {
        return this.inviteCodeDuration;
    }

    public NoteConfig getNoteConfig() {
        return this.noteConfig;
    }

    public int getRealnameForAlbumAndCamera() {
        return this.realnameForAlbumAndCamera;
    }

    public int getRealnameForGroup() {
        return this.realnameForGroup;
    }

    public int getRealnameForYunpan() {
        return this.realnameForYunpan;
    }

    public Rights getRights() {
        return this.rights;
    }

    public String getVersion() {
        return this.version;
    }

    public void setAboutOthersConfig(AboutOtherConfig aboutOthersConfig) {
        this.aboutOthersConfig = aboutOthersConfig;
    }

    public void setAd(List<C8214Ad> ad2) {
        this.f26927ad = ad2;
    }

    public void setAgreeConfig(AgreeConfig agreeConfig) {
        this.agreeConfig = agreeConfig;
    }

    public void setAiAsrPercent(String aiAsrPercent) {
        this.aiAsrPercent = aiAsrPercent;
    }

    public void setAiVoicePercent(String aiVoicePercent) {
        this.aiVoicePercent = aiVoicePercent;
    }

    public void setCurUserConfig(CurUserConfig curUserConfig) {
        this.curUserConfig = curUserConfig;
    }

    public void setCxAsrPercent(String cxAsrPercent) {
        this.cxAsrPercent = cxAsrPercent;
    }

    public void setForbidShare(int forbidShare) {
        this.forbidShare = forbidShare;
    }

    public void setGrayConfig(GrayConfig grayConfig) {
        this.grayConfig = grayConfig;
    }

    public void setInviteCodeDuration(int inviteCodeDuration) {
        this.inviteCodeDuration = inviteCodeDuration;
    }

    public void setNoteConfig(NoteConfig noteConfig) {
        this.noteConfig = noteConfig;
    }

    public void setRealnameForAlbumAndCamera(int realnameForAlbumAndCamera) {
        this.realnameForAlbumAndCamera = realnameForAlbumAndCamera;
    }

    public void setRealnameForGroup(int realnameForGroup) {
        this.realnameForGroup = realnameForGroup;
    }

    public void setRealnameForYunpan(int realnameForYunpan) {
        this.realnameForYunpan = realnameForYunpan;
    }

    public void setRights(Rights rights) {
        this.rights = rights;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.f26927ad);
        dest.writeParcelable(this.rights, flags);
        dest.writeParcelable(this.curUserConfig, flags);
        dest.writeString(this.version);
        dest.writeString(this.aiVoicePercent);
        dest.writeString(this.aiAsrPercent);
        dest.writeString(this.cxAsrPercent);
        dest.writeInt(this.forbidShare);
        dest.writeInt(this.inviteCodeDuration);
        dest.writeInt(this.realnameForYunpan);
        dest.writeInt(this.realnameForAlbumAndCamera);
        dest.writeInt(this.realnameForGroup);
        dest.writeParcelable(this.grayConfig, flags);
        dest.writeParcelable(this.agreeConfig, flags);
        dest.writeParcelable(this.aboutOthersConfig, flags);
        dest.writeParcelable(this.noteConfig, flags);
    }

    public PromotionData(Parcel in2) {
        this.inviteCodeDuration = -1;
        this.f26927ad = in2.createTypedArrayList(C8214Ad.CREATOR);
        this.rights = (Rights) in2.readParcelable(Rights.class.getClassLoader());
        this.curUserConfig = (CurUserConfig) in2.readParcelable(CurUserConfig.class.getClassLoader());
        this.version = in2.readString();
        this.aiVoicePercent = in2.readString();
        this.aiAsrPercent = in2.readString();
        this.cxAsrPercent = in2.readString();
        this.forbidShare = in2.readInt();
        this.inviteCodeDuration = in2.readInt();
        this.realnameForYunpan = in2.readInt();
        this.realnameForAlbumAndCamera = in2.readInt();
        this.realnameForGroup = in2.readInt();
        this.grayConfig = (GrayConfig) in2.readParcelable(GrayConfig.class.getClassLoader());
        this.agreeConfig = (AgreeConfig) in2.readParcelable(AgreeConfig.class.getClassLoader());
        this.aboutOthersConfig = (AboutOtherConfig) in2.readParcelable(AboutOtherConfig.class.getClassLoader());
        this.noteConfig = (NoteConfig) in2.readParcelable(NoteConfig.class.getClassLoader());
    }
}
