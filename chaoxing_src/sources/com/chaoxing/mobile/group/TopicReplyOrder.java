package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicReplyOrder implements Parcelable {
    public static final Parcelable.Creator<TopicReplyOrder> CREATOR = new C13642a();
    private int _id;

    /* renamed from: id */
    private long f46779id;
    private int orders;
    private int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.TopicReplyOrder$a */
    public class C13642a implements Parcelable.Creator<TopicReplyOrder> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TopicReplyOrder createFromParcel(Parcel source) {
            return new TopicReplyOrder(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TopicReplyOrder[] newArray(int size) {
            return new TopicReplyOrder[size];
        }
    }

    public TopicReplyOrder() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TopicReplyOrder(Parcel source) {
        this._id = source.readInt();
        this.f46779id = source.readLong();
        this.type = source.readInt();
        this.orders = source.readInt();
    }

    public long getId() {
        return this.f46779id;
    }

    public int getOrders() {
        return this.orders;
    }

    public int getType() {
        return this.type;
    }

    public int get_id() {
        return this._id;
    }

    public void setId(long id2) {
        this.f46779id = id2;
    }

    public void setOrders(int orders) {
        this.orders = orders;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void set_id(int _id) {
        this._id = _id;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flag) {
        dest.writeInt(this._id);
        dest.writeLong(this.f46779id);
        dest.writeInt(this.type);
        dest.writeInt(this.orders);
    }
}
