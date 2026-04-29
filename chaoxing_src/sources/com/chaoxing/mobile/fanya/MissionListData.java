package com.chaoxing.mobile.fanya;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.fanya.common.model.MissionGroup;
import com.chaoxing.mobile.attachment.Attachment;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MissionListData implements Parcelable {
    public static final Parcelable.Creator<MissionListData> CREATOR = new C12244a();
    private MissionGroup missionGroup;
    private List<Attachment> missionList;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.MissionListData$a */
    public class C12244a implements Parcelable.Creator<MissionListData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MissionListData createFromParcel(Parcel source) {
            return new MissionListData(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MissionListData[] newArray(int size) {
            return new MissionListData[size];
        }
    }

    public MissionListData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MissionListData(Parcel in2) {
        this.missionGroup = (MissionGroup) in2.readParcelable(MissionGroup.class.getClassLoader());
        ArrayList arrayList = new ArrayList();
        this.missionList = arrayList;
        in2.readList(arrayList, Attachment.class.getClassLoader());
    }

    public MissionGroup getMissionGroup() {
        return this.missionGroup;
    }

    public List<Attachment> getMissionList() {
        return this.missionList;
    }

    public void setMissionGroup(MissionGroup missionGroup) {
        this.missionGroup = missionGroup;
    }

    public void setMissionList(List<Attachment> missionList) {
        this.missionList = missionList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.missionGroup, flags);
        dest.writeList(this.missionList);
    }
}
