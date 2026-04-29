package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class VideoCollectionList implements Parcelable {
    public static final Parcelable.Creator<VideoCollectionList> CREATOR = new C13730a();
    private int lastPage;
    private String lastValue;
    private List<VideoCollectionData> list;
    private String puid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.VideoCollectionList$a */
    public class C13730a implements Parcelable.Creator<VideoCollectionList> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VideoCollectionList createFromParcel(Parcel source) {
            return new VideoCollectionList(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public VideoCollectionList[] newArray(int size) {
            return new VideoCollectionList[size];
        }
    }

    public VideoCollectionList() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VideoCollectionList(Parcel in2) {
        this.puid = in2.readString();
        this.lastPage = in2.readInt();
        this.lastValue = in2.readString();
        this.list = in2.createTypedArrayList(VideoCollectionData.CREATOR);
    }

    public int getLastPage() {
        return this.lastPage;
    }

    public String getLastValue() {
        return this.lastValue;
    }

    public List<VideoCollectionData> getList() {
        return this.list;
    }

    public String getPuid() {
        return this.puid;
    }

    public void setLastPage(int lastPage) {
        this.lastPage = lastPage;
    }

    public void setLastValue(String lastValue) {
        this.lastValue = lastValue;
    }

    public void setList(List<VideoCollectionData> list) {
        this.list = list;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.puid);
        dest.writeInt(this.lastPage);
        dest.writeString(this.lastValue);
        dest.writeTypedList(this.list);
    }
}
