package com.chaoxing.mobile.study.home.mainpage.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecommendData4Note implements Parcelable {
    public static final Parcelable.Creator<RecommendData4Note> CREATOR = new C22245a();
    private Banner banner;
    private List<RecommendNote> data;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.bean.RecommendData4Note$a */
    public class C22245a implements Parcelable.Creator<RecommendData4Note> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RecommendData4Note createFromParcel(Parcel in2) {
            return new RecommendData4Note(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RecommendData4Note[] newArray(int size) {
            return new RecommendData4Note[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Banner getBanner() {
        return this.banner;
    }

    public List<RecommendNote> getData() {
        return this.data;
    }

    public void setBanner(Banner banner) {
        this.banner = banner;
    }

    public void setData(List<RecommendNote> data) {
        this.data = data;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.data);
        dest.writeParcelable(this.banner, flags);
    }

    public RecommendData4Note(Parcel in2) {
        this.data = in2.createTypedArrayList(RecommendNote.CREATOR);
        this.banner = (Banner) in2.readParcelable(Banner.class.getClassLoader());
    }
}
