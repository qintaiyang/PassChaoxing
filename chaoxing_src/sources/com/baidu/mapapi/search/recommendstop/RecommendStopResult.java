package com.baidu.mapapi.search.recommendstop;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.RecommendStationStopInfo;
import com.baidu.mapapi.search.core.RecommendStopInfo;
import com.baidu.mapapi.search.core.SearchResult;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RecommendStopResult extends SearchResult implements Parcelable {
    public static final Parcelable.Creator<RecommendStopResult> CREATOR = new C4927a();

    /* renamed from: a */
    private List<RecommendStopInfo> f13568a;

    /* renamed from: b */
    private List<RecommendStationStopInfo> f13569b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.recommendstop.RecommendStopResult$a */
    public static class C4927a implements Parcelable.Creator<RecommendStopResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RecommendStopResult createFromParcel(Parcel parcel) {
            return new RecommendStopResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RecommendStopResult[] newArray(int i11) {
            return new RecommendStopResult[i11];
        }
    }

    public RecommendStopResult() {
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RecommendStopResult(Parcel parcel) {
        super(parcel);
        this.f13568a = parcel.createTypedArrayList(RecommendStopInfo.CREATOR);
    }

    public List<RecommendStopInfo> getRecommendStopInfoList() {
        return this.f13568a;
    }

    public List<RecommendStationStopInfo> getStationInfoList() {
        return this.f13569b;
    }

    public void setRecommendStopInfoList(List<RecommendStopInfo> list) {
        this.f13568a = list;
    }

    public void setStationInfoList(List<RecommendStationStopInfo> list) {
        this.f13569b = list;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("RecommendStopResult: ");
        List<RecommendStopInfo> list = this.f13568a;
        if (list == null || list.isEmpty()) {
            stringBuffer.append("null");
        } else {
            for (int i11 = 0; i11 < this.f13568a.size(); i11++) {
                stringBuffer.append(" ");
                stringBuffer.append(i11);
                stringBuffer.append(" ");
                RecommendStopInfo recommendStopInfo = this.f13568a.get(i11);
                if (recommendStopInfo == null) {
                    stringBuffer.append("null");
                } else {
                    stringBuffer.append(recommendStopInfo.toString());
                }
            }
        }
        return stringBuffer.toString();
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeTypedList(this.f13568a);
    }
}
