package com.chaoxing.mobile.p257vr.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class VrPicData implements Parcelable {
    public static final Parcelable.Creator<VrPicData> CREATOR = new C22837a();
    private List<AreaData> areas;
    private int cataid;

    /* renamed from: id */
    private int f84342id;
    private String imgUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.vr.model.VrPicData$a */
    public class C22837a implements Parcelable.Creator<VrPicData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VrPicData createFromParcel(Parcel in2) {
            return new VrPicData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public VrPicData[] newArray(int size) {
            return new VrPicData[size];
        }
    }

    public VrPicData() {
        this.areas = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<AreaData> getAreas() {
        return this.areas;
    }

    public int getCataid() {
        return this.cataid;
    }

    public int getId() {
        return this.f84342id;
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public void setAreas(List<AreaData> areas) {
        this.areas = areas;
    }

    public void setCataid(int cataid) {
        this.cataid = cataid;
    }

    public void setId(int id2) {
        this.f84342id = id2;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f84342id);
        dest.writeInt(this.cataid);
        dest.writeString(this.imgUrl);
        dest.writeTypedList(this.areas);
    }

    public VrPicData(Parcel in2) {
        this.areas = new ArrayList();
        this.f84342id = in2.readInt();
        this.cataid = in2.readInt();
        this.imgUrl = in2.readString();
        this.areas = in2.createTypedArrayList(AreaData.CREATOR);
    }
}
