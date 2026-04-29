package com.chaoxing.mobile.main.Model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SplashAdvertisement implements Parcelable {
    public static final Parcelable.Creator<SplashAdvertisement> CREATOR = new C16885a();
    private int adType;
    private long duration;
    private long expire;
    private String groupId;
    private List<String> imgs;
    private String link;
    private String noteCid;
    private String noteUid;
    private String title;
    private String topicId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.Model.SplashAdvertisement$a */
    public class C16885a implements Parcelable.Creator<SplashAdvertisement> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SplashAdvertisement createFromParcel(Parcel source) {
            return new SplashAdvertisement(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SplashAdvertisement[] newArray(int size) {
            return new SplashAdvertisement[size];
        }
    }

    public SplashAdvertisement() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SplashAdvertisement(Parcel in2) {
        this.duration = in2.readLong();
        this.expire = in2.readLong();
        this.imgs = in2.createStringArrayList();
        this.link = in2.readString();
        this.title = in2.readString();
        this.groupId = in2.readString();
        this.topicId = in2.readString();
        this.noteUid = in2.readString();
        this.noteCid = in2.readString();
        this.adType = in2.readInt();
    }

    public int getAdType() {
        return this.adType;
    }

    public long getDuration() {
        return this.duration;
    }

    public long getExpire() {
        return this.expire;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public List<String> getImgs() {
        return this.imgs;
    }

    public String getLink() {
        return this.link;
    }

    public String getNoteCid() {
        return this.noteCid;
    }

    public String getNoteUid() {
        return this.noteUid;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTopicId() {
        return this.topicId;
    }

    public void setAdType(int adType) {
        this.adType = adType;
    }

    public void setDuration(long duration) {
        this.duration = duration;
    }

    public void setExpire(long expire) {
        this.expire = expire;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public void setImgs(List<String> imgs) {
        this.imgs = imgs;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public void setNoteCid(String noteCid) {
        this.noteCid = noteCid;
    }

    public void setNoteUid(String noteUid) {
        this.noteUid = noteUid;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setTopicId(String topicId) {
        this.topicId = topicId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.duration);
        dest.writeLong(this.expire);
        dest.writeStringList(this.imgs);
        dest.writeString(this.link);
        dest.writeString(this.title);
        dest.writeString(this.groupId);
        dest.writeString(this.topicId);
        dest.writeString(this.noteUid);
        dest.writeString(this.noteCid);
        dest.writeInt(this.adType);
    }
}
