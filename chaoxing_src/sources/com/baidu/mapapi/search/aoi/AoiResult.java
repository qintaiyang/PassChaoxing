package com.baidu.mapapi.search.aoi;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.AoiInfo;
import com.baidu.mapapi.search.core.SearchResult;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AoiResult extends SearchResult implements Parcelable {
    public static final Parcelable.Creator<AoiResult> CREATOR = new C4892a();

    /* renamed from: a */
    private List<AoiInfo> f13402a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.aoi.AoiResult$a */
    public static class C4892a implements Parcelable.Creator<AoiResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AoiResult createFromParcel(Parcel parcel) {
            return new AoiResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AoiResult[] newArray(int i11) {
            return new AoiResult[i11];
        }
    }

    public AoiResult() {
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AoiResult(Parcel parcel) {
        this.f13402a = parcel.createTypedArrayList(AoiInfo.CREATOR);
    }

    public List<AoiInfo> getAoiList() {
        return this.f13402a;
    }

    public void setAoiList(List<AoiInfo> list) {
        this.f13402a = list;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("AoiResult: ");
        List<AoiInfo> list = this.f13402a;
        if (list == null || list.isEmpty()) {
            stringBuffer.append("null");
        } else {
            for (int i11 = 0; i11 < this.f13402a.size(); i11++) {
                stringBuffer.append(" ");
                stringBuffer.append(i11);
                stringBuffer.append(" ");
                AoiInfo aoiInfo = this.f13402a.get(i11);
                if (aoiInfo == null) {
                    stringBuffer.append("null");
                } else {
                    stringBuffer.append(aoiInfo.toString());
                }
            }
        }
        return stringBuffer.toString();
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeTypedList(this.f13402a);
    }
}
