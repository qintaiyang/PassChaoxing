package com.chaoxing.mobile.resource.home;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.resource.Resource;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class HomeResource implements Parcelable {
    public static final Parcelable.Creator<HomeResource> CREATOR = new C21154a();
    private String cataid;
    private String key;
    private int orderNumber;
    private int recordCount;
    private transient Resource resource;
    private String resourceJson;
    private int topSign;
    private long updateTime;
    private String userId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.HomeResource$a */
    public class C21154a implements Parcelable.Creator<HomeResource> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public HomeResource createFromParcel(Parcel in2) {
            return new HomeResource(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public HomeResource[] newArray(int size) {
            return new HomeResource[size];
        }
    }

    public HomeResource() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void setResourceJson(String resourceJson) {
        this.resource = null;
        this.resourceJson = resourceJson;
    }

    public HomeResource(Parcel in2) {
        this.userId = in2.readString();
        this.cataid = in2.readString();
        this.key = in2.readString();
        this.resourceJson = in2.readString();
        this.updateTime = in2.readLong();
        this.topSign = in2.readInt();
        this.orderNumber = in2.readInt();
        this.recordCount = in2.readInt();
    }

    public String getCataid() {
        return this.cataid;
    }

    public String getKey() {
        return this.key;
    }

    public int getOrderNumber() {
        return this.orderNumber;
    }

    public int getRecordCount() {
        return this.recordCount;
    }

    public Resource getResource() {
        if (this.resource == null) {
            this.resource = (Resource) C41243d.m166798a().m107935r(this.resourceJson, Resource.class);
        }
        return this.resource;
    }

    public String getResourceJson() {
        return this.resourceJson;
    }

    public int getTopSign() {
        return this.topSign;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setCataid(String cataid) {
        this.cataid = cataid;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public void setOrderNumber(int orderNumber) {
        this.orderNumber = orderNumber;
    }

    public void setRecordCount(int recordCount) {
        this.recordCount = recordCount;
    }

    public void setTopSign(int topSign) {
        this.topSign = topSign;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.userId);
        dest.writeString(this.cataid);
        dest.writeString(this.key);
        dest.writeString(this.resourceJson);
        dest.writeLong(this.updateTime);
        dest.writeInt(this.topSign);
        dest.writeInt(this.orderNumber);
        dest.writeInt(this.recordCount);
    }
}
