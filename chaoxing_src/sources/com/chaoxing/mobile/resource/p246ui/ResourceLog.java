package com.chaoxing.mobile.resource.p246ui;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.resource.Resource;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResourceLog implements Parcelable {
    public static final Parcelable.Creator<ResourceLog> CREATOR = new C21502a();
    private String cataid;
    private transient boolean isSelected;
    private transient boolean isSynced;
    private String key;
    private int orderNumber;
    private transient Object params;
    private int recordCount;
    private transient Resource resource;
    private String resourceJson;
    private int showInHp;
    private int speTop;
    private int topSign;
    private long updateTime;
    private String userId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.ResourceLog$a */
    public class C21502a implements Parcelable.Creator<ResourceLog> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResourceLog createFromParcel(Parcel in2) {
            return new ResourceLog(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResourceLog[] newArray(int size) {
            return new ResourceLog[size];
        }
    }

    public ResourceLog() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ResourceLog(Parcel in2) {
        this.userId = in2.readString();
        this.cataid = in2.readString();
        this.key = in2.readString();
        this.resourceJson = in2.readString();
        this.updateTime = in2.readLong();
        this.topSign = in2.readInt();
        this.orderNumber = in2.readInt();
        this.recordCount = in2.readInt();
        this.showInHp = in2.readInt();
        this.speTop = in2.readInt();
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

    public Object getParams() {
        return this.params;
    }

    public int getRecordCount() {
        return this.recordCount;
    }

    public Resource getResource() {
        if (this.resource == null && this.resourceJson != null) {
            this.resource = (Resource) C41243d.m166798a().m107935r(this.resourceJson, Resource.class);
        }
        return this.resource;
    }

    public String getResourceJson() {
        return this.resourceJson;
    }

    public int getShowInHp() {
        return this.showInHp;
    }

    public int getSpeTop() {
        return this.speTop;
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

    public boolean isSelected() {
        return this.isSelected;
    }

    public boolean isSynced() {
        return this.isSynced;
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

    public void setParams(Object params) {
        this.params = params;
    }

    public void setRecordCount(int recordCount) {
        this.recordCount = recordCount;
    }

    public void setResource(Resource resource) {
        this.resource = resource;
    }

    public void setResourceJson(String resourceJson) {
        this.resourceJson = resourceJson;
    }

    public void setSelected(boolean selected) {
        this.isSelected = selected;
    }

    public void setShowInHp(int showInHp) {
        this.showInHp = showInHp;
    }

    public void setSpeTop(int speTop) {
        this.speTop = speTop;
    }

    public void setSynced(boolean synced) {
        this.isSynced = synced;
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
        dest.writeInt(this.showInHp);
        dest.writeInt(this.speTop);
    }
}
