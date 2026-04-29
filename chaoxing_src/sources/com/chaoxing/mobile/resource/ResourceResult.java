package com.chaoxing.mobile.resource;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResourceResult implements Parcelable {
    public static final Parcelable.Creator<ResourceResult> CREATOR = new C21006a();
    private List<ResControl> cataChannelList;
    private List<Resource> channelList;
    private List<Resource> customFolderList;
    private List<Resource> fixChannelList;
    private String mcode;
    private int result;
    private List<Resource> topsignChannelList;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResourceResult$a */
    public class C21006a implements Parcelable.Creator<ResourceResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResourceResult createFromParcel(Parcel in2) {
            return new ResourceResult(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResourceResult[] newArray(int size) {
            return new ResourceResult[size];
        }
    }

    public ResourceResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ResourceResult(Parcel in2) {
        this.result = in2.readInt();
        Parcelable.Creator<Resource> creator = Resource.CREATOR;
        this.customFolderList = in2.createTypedArrayList(creator);
        this.topsignChannelList = in2.createTypedArrayList(creator);
        this.fixChannelList = in2.createTypedArrayList(creator);
        this.channelList = in2.createTypedArrayList(creator);
        this.cataChannelList = in2.createTypedArrayList(ResControl.CREATOR);
        this.mcode = in2.readString();
    }

    public List<ResControl> getCataChannelList() {
        return this.cataChannelList;
    }

    public List<Resource> getChannelList() {
        return this.channelList;
    }

    public List<Resource> getCustomFolderList() {
        return this.customFolderList;
    }

    public List<Resource> getFixChannelList() {
        return this.fixChannelList;
    }

    public String getMcode() {
        return this.mcode;
    }

    public int getResult() {
        return this.result;
    }

    public List<Resource> getTopsignChannelList() {
        return this.topsignChannelList;
    }

    public void setCataChannelList(List<ResControl> cataChannelList) {
        this.cataChannelList = cataChannelList;
    }

    public void setChannelList(List<Resource> channelList) {
        this.channelList = channelList;
    }

    public void setCustomFolderList(List<Resource> customFolderList) {
        this.customFolderList = customFolderList;
    }

    public void setFixChannelList(List<Resource> fixChannelList) {
        this.fixChannelList = fixChannelList;
    }

    public void setMcode(String mcode) {
        this.mcode = mcode;
    }

    public void setResult(int result) {
        this.result = result;
    }

    public void setTopsignChannelList(List<Resource> topsignChannelList) {
        this.topsignChannelList = topsignChannelList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.result);
        dest.writeTypedList(this.customFolderList);
        dest.writeTypedList(this.topsignChannelList);
        dest.writeTypedList(this.fixChannelList);
        dest.writeTypedList(this.channelList);
        dest.writeTypedList(this.cataChannelList);
        dest.writeString(this.mcode);
    }
}
