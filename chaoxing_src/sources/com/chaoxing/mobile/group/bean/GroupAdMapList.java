package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.fanzhou.p294to.PagesOffset;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupAdMapList implements Parcelable {
    public static final Parcelable.Creator<GroupAdMapList> CREATOR = new C13688a();
    private List<GroupAdMapBean> listOFF;
    private List<GroupAdMapBean> listON;
    private PagesOffset poff;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.GroupAdMapList$a */
    public class C13688a implements Parcelable.Creator<GroupAdMapList> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GroupAdMapList createFromParcel(Parcel in2) {
            return new GroupAdMapList(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public GroupAdMapList[] newArray(int size) {
            return new GroupAdMapList[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<GroupAdMapBean> getListOFF() {
        return this.listOFF;
    }

    public List<GroupAdMapBean> getListON() {
        return this.listON;
    }

    public PagesOffset getPoff() {
        return this.poff;
    }

    public void setListOFF(List<GroupAdMapBean> listOFF) {
        this.listOFF = listOFF;
    }

    public void setListON(List<GroupAdMapBean> listON) {
        this.listON = listON;
    }

    public void setPoff(PagesOffset poff) {
        this.poff = poff;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.listON);
        dest.writeTypedList(this.listOFF);
        dest.writeParcelable(this.poff, flags);
    }

    public GroupAdMapList(Parcel in2) {
        Parcelable.Creator<GroupAdMapBean> creator = GroupAdMapBean.CREATOR;
        this.listON = in2.createTypedArrayList(creator);
        this.listOFF = in2.createTypedArrayList(creator);
        this.poff = (PagesOffset) in2.readParcelable(PagesOffset.class.getClassLoader());
    }
}
