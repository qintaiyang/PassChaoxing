package com.chaoxing.mobile.study.home.mainpage.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ChannelTypes implements Parcelable {
    public static final Parcelable.Creator<ChannelTypes> CREATOR = new C22236a();
    private List<ChannelItem> channels;
    private List<ChannelSortType> sorts;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.bean.ChannelTypes$a */
    public class C22236a implements Parcelable.Creator<ChannelTypes> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChannelTypes createFromParcel(Parcel in2) {
            return new ChannelTypes(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChannelTypes[] newArray(int size) {
            return new ChannelTypes[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<ChannelItem> getChannels() {
        return this.channels;
    }

    public List<ChannelSortType> getSorts() {
        return this.sorts;
    }

    public void setChannels(List<ChannelItem> channels) {
        this.channels = channels;
    }

    public void setSorts(List<ChannelSortType> sorts) {
        this.sorts = sorts;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.channels);
        dest.writeTypedList(this.sorts);
    }

    public ChannelTypes(Parcel in2) {
        this.channels = in2.createTypedArrayList(ChannelItem.CREATOR);
        this.sorts = in2.createTypedArrayList(ChannelSortType.CREATOR);
    }
}
