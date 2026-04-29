package com.baidu.mapapi.search.building;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.BuildingInfo;
import com.baidu.mapapi.search.core.SearchResult;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BuildingResult extends SearchResult implements Parcelable {
    public static final Parcelable.Creator<BuildingResult> CREATOR = new C4893a();

    /* renamed from: a */
    private List<BuildingInfo> f13405a;

    /* renamed from: b */
    private int f13406b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.building.BuildingResult$a */
    public static class C4893a implements Parcelable.Creator<BuildingResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BuildingResult createFromParcel(Parcel parcel) {
            return new BuildingResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BuildingResult[] newArray(int i11) {
            return new BuildingResult[i11];
        }
    }

    public BuildingResult() {
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BuildingResult(Parcel parcel) {
        this.f13405a = parcel.createTypedArrayList(BuildingInfo.CREATOR);
    }

    public List<BuildingInfo> getBuildingList() {
        return this.f13405a;
    }

    public int getRelation() {
        return this.f13406b;
    }

    public void setBuildingList(List<BuildingInfo> list) {
        this.f13405a = list;
    }

    public void setRelation(int i11) {
        this.f13406b = i11;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("BuidingResult: ");
        List<BuildingInfo> list = this.f13405a;
        if (list == null || list.isEmpty()) {
            stringBuffer.append("null");
        } else {
            for (int i11 = 0; i11 < this.f13405a.size(); i11++) {
                stringBuffer.append(" ");
                stringBuffer.append(i11);
                stringBuffer.append(" ");
                BuildingInfo buildingInfo = this.f13405a.get(i11);
                if (buildingInfo == null) {
                    stringBuffer.append("null");
                } else {
                    stringBuffer.append(buildingInfo.toString());
                }
            }
        }
        return stringBuffer.toString();
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeTypedList(this.f13405a);
    }
}
