package com.chaoxing.mobile.study.home.mainpage.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ChannelData implements Parcelable {
    public static final Parcelable.Creator<ChannelData> CREATOR = new C22233a();
    private List<ChannelItem> subscribed;
    private List<ChannelItem> unsubscribed;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.bean.ChannelData$a */
    public class C22233a implements Parcelable.Creator<ChannelData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChannelData createFromParcel(Parcel in2) {
            return new ChannelData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChannelData[] newArray(int size) {
            return new ChannelData[size];
        }
    }

    public ChannelData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ChannelData(Parcel in2) {
        Parcelable.Creator<ChannelItem> creator = ChannelItem.CREATOR;
        this.subscribed = in2.createTypedArrayList(creator);
        this.unsubscribed = in2.createTypedArrayList(creator);
    }

    public List<ChannelItem> getSubscribed() {
        return this.subscribed;
    }

    public List<ChannelItem> getUnsubscribed() {
        return this.unsubscribed;
    }

    public void setSubscribed(List<ChannelItem> subscribed) {
        this.subscribed = subscribed;
    }

    public void setUnsubscribed(List<ChannelItem> unsubscribed) {
        this.unsubscribed = unsubscribed;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.subscribed);
        dest.writeTypedList(this.unsubscribed);
    }
}
