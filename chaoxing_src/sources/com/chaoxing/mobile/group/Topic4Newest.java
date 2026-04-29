package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.mobile.resource.flower.UserFlowerData;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class Topic4Newest extends Topic {
    public static final Parcelable.Creator<Topic4Newest> CREATOR = new C13619a();
    private int circleId;
    private String circleName;
    private int content_imgs_size;
    private int deleteTopic;
    private UserFlower flowerData;
    private int shareCount;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.Topic4Newest$a */
    public class C13619a implements Parcelable.Creator<Topic4Newest> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Topic4Newest createFromParcel(Parcel source) {
            return new Topic4Newest(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Topic4Newest[] newArray(int size) {
            return new Topic4Newest[size];
        }
    }

    public Topic4Newest() {
    }

    @Override // com.chaoxing.mobile.group.Topic, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Topic4Newest(Parcel in2) {
        super(in2);
        this.circleId = in2.readInt();
        this.circleName = in2.readString();
        this.flowerData = (UserFlower) in2.readParcelable(UserFlowerData.class.getClassLoader());
        this.shareCount = in2.readInt();
        this.deleteTopic = in2.readInt();
        this.content_imgs_size = in2.readInt();
    }

    public int getCircleId() {
        return this.circleId;
    }

    public String getCircleName() {
        return this.circleName;
    }

    public int getContent_imgs_size() {
        return this.content_imgs_size;
    }

    public int getDeleteTopic() {
        return this.deleteTopic;
    }

    public UserFlower getFlowerData() {
        return this.flowerData;
    }

    public int getShareCount() {
        return this.shareCount;
    }

    public void setCircleId(int circleId) {
        this.circleId = circleId;
    }

    public void setCircleName(String circleName) {
        this.circleName = circleName;
    }

    public void setContent_imgs_size(int content_imgs_size) {
        this.content_imgs_size = content_imgs_size;
    }

    public void setDeleteTopic(int deleteTopic) {
        this.deleteTopic = deleteTopic;
    }

    public void setFlowerData(UserFlower flowerData) {
        this.flowerData = flowerData;
    }

    public void setShareCount(int shareCount) {
        this.shareCount = shareCount;
    }

    @Override // com.chaoxing.mobile.group.Topic, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeInt(this.circleId);
        dest.writeString(this.circleName);
        dest.writeParcelable(this.flowerData, flags);
        dest.writeInt(this.shareCount);
        dest.writeInt(this.deleteTopic);
        dest.writeInt(this.content_imgs_size);
    }
}
