package com.chaoxing.mobile.note.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DynamicCache implements Parcelable {
    public static final Parcelable.Creator<DynamicCache> CREATOR = new C17307a();
    private String cacheContent;
    private int dynamicType;
    private String groupId;
    private int page;
    private String puids;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.bean.DynamicCache$a */
    public class C17307a implements Parcelable.Creator<DynamicCache> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DynamicCache createFromParcel(Parcel source) {
            return new DynamicCache(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DynamicCache[] newArray(int size) {
            return new DynamicCache[size];
        }
    }

    public DynamicCache() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DynamicCache(Parcel in2) {
        this.dynamicType = in2.readInt();
        this.groupId = in2.readString();
        this.page = in2.readInt();
        this.puids = in2.readString();
        this.cacheContent = in2.readString();
    }

    public String getCacheContent() {
        return this.cacheContent;
    }

    public int getDynamicType() {
        return this.dynamicType;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public int getPage() {
        return this.page;
    }

    public String getPuids() {
        return this.puids;
    }

    public void setCacheContent(String cacheContent) {
        this.cacheContent = cacheContent;
    }

    public void setDynamicType(int dynamicType) {
        this.dynamicType = dynamicType;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public void setPuids(String puids) {
        this.puids = puids;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.dynamicType);
        dest.writeString(this.groupId);
        dest.writeInt(this.page);
        dest.writeString(this.puids);
        dest.writeString(this.cacheContent);
    }
}
