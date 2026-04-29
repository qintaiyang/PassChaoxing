package com.chaoxing.mobile.study.home.mainpage2.school.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.chaoxing.mobile.resource.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SchoolData implements Parcelable {
    public static final Parcelable.Creator<SchoolData> CREATOR = new C22484a();
    private List<SchoolColumn> lanmu;
    private List<Resource> list;
    private transient Map<String, List<Resource>> resMap = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.school.bean.SchoolData$a */
    public class C22484a implements Parcelable.Creator<SchoolData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SchoolData createFromParcel(Parcel in2) {
            return new SchoolData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SchoolData[] newArray(int size) {
            return new SchoolData[size];
        }
    }

    public SchoolData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<SchoolColumn> getLanmu() {
        return this.lanmu;
    }

    public List<Resource> getList() {
        return this.list;
    }

    public Map<String, List<Resource>> getResMap() {
        return this.resMap;
    }

    public void setLanmu(List<SchoolColumn> lanmu) {
        this.lanmu = lanmu;
    }

    public void setList(List<Resource> list) {
        this.list = list;
    }

    public void setResMap(Map<String, List<Resource>> resMap) {
        this.resMap = resMap;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeTypedList(this.list);
        dest.writeTypedList(this.lanmu);
    }

    public SchoolData(Parcel in2) {
        this.list = in2.createTypedArrayList(Resource.CREATOR);
        this.lanmu = in2.createTypedArrayList(SchoolColumn.CREATOR);
    }
}
