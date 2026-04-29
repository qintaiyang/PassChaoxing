package com.chaoxing.mobile.study.home.mainpage2.active.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainHotGroup extends Group {
    public static final Parcelable.Creator<MainHotGroup> CREATOR = new C22416a();
    private List<Topic> essenceList;
    private String lastUpdateTopic;
    private List<Topic> mostPraiseList;
    private transient Topic showHotTopic;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.active.bean.MainHotGroup$a */
    public class C22416a implements Parcelable.Creator<MainHotGroup> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MainHotGroup createFromParcel(Parcel in2) {
            return new MainHotGroup(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MainHotGroup[] newArray(int size) {
            return new MainHotGroup[size];
        }
    }

    public MainHotGroup() {
    }

    @Override // com.chaoxing.mobile.group.Group, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MainHotGroup(Parcel in2) {
        super(in2);
        Parcelable.Creator<Topic> creator = Topic.CREATOR;
        this.mostPraiseList = in2.createTypedArrayList(creator);
        this.essenceList = in2.createTypedArrayList(creator);
        this.lastUpdateTopic = in2.readString();
    }

    public List<Topic> getEssenceList() {
        return this.essenceList;
    }

    public String getLastUpdateTopic() {
        return this.lastUpdateTopic;
    }

    public List<Topic> getMostPraiseList() {
        return this.mostPraiseList;
    }

    public Topic getShowHotTopic() {
        return this.showHotTopic;
    }

    public void setEssenceList(List<Topic> essenceList) {
        this.essenceList = essenceList;
    }

    public void setLastUpdateTopic(String lastUpdateTopic) {
        this.lastUpdateTopic = lastUpdateTopic;
    }

    public void setMostPraiseList(List<Topic> mostPraiseList) {
        this.mostPraiseList = mostPraiseList;
    }

    public void setShowHotTopic(Topic showHotTopic) {
        this.showHotTopic = showHotTopic;
    }

    @Override // com.chaoxing.mobile.group.Group, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeTypedList(this.mostPraiseList);
        dest.writeTypedList(this.essenceList);
        dest.writeString(this.lastUpdateTopic);
    }
}
