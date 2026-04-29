package com.chaoxing.mobile.study.home.config.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.resource.Resource;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BannerBean implements Parcelable {
    public static final Parcelable.Creator<BannerBean> CREATOR = new C22121a();
    private int categoryId;
    private String categoryName;
    private Resource channel;

    /* renamed from: id */
    private String f81593id;
    private String imgUrl;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.config.bean.BannerBean$a */
    public class C22121a implements Parcelable.Creator<BannerBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BannerBean createFromParcel(Parcel in2) {
            return new BannerBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BannerBean[] newArray(int size) {
            return new BannerBean[size];
        }
    }

    public BannerBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BannerBean(Parcel in2) {
        this.f81593id = in2.readString();
        this.categoryId = in2.readInt();
        this.categoryName = in2.readString();
        this.title = in2.readString();
        this.imgUrl = in2.readString();
        this.channel = (Resource) in2.readParcelable(Resource.class.getClassLoader());
    }

    public int getCategoryId() {
        return this.categoryId;
    }

    public String getCategoryName() {
        return this.categoryName;
    }

    public Resource getChannel() {
        return this.channel;
    }

    public String getId() {
        return this.f81593id;
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public String getTitle() {
        return this.title;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public void setChannel(Resource channel) {
        this.channel = channel;
    }

    public void setId(String id2) {
        this.f81593id = id2;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f81593id);
        dest.writeInt(this.categoryId);
        dest.writeString(this.categoryName);
        dest.writeString(this.title);
        dest.writeString(this.imgUrl);
        dest.writeParcelable(this.channel, flags);
    }
}
