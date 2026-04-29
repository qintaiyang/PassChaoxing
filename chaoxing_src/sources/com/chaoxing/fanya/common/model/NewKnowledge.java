package com.chaoxing.fanya.common.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class NewKnowledge implements Parcelable {
    public static final Parcelable.Creator<NewKnowledge> CREATOR = new C7415a();
    private List<Object> childList;
    private Knowledge group;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.common.model.NewKnowledge$a */
    public class C7415a implements Parcelable.Creator<NewKnowledge> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NewKnowledge createFromParcel(Parcel source) {
            return new NewKnowledge(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NewKnowledge[] newArray(int size) {
            return new NewKnowledge[size];
        }
    }

    public NewKnowledge() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NewKnowledge(Parcel in2) {
        this.group = (Knowledge) in2.readSerializable();
        ArrayList arrayList = new ArrayList();
        this.childList = arrayList;
        in2.readList(arrayList, Object.class.getClassLoader());
    }

    public List<Object> getChildList() {
        return this.childList;
    }

    public Knowledge getGroup() {
        return this.group;
    }

    public void setChildList(List<Object> childList) {
        this.childList = childList;
    }

    public void setGroup(Knowledge group) {
        this.group = group;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeSerializable(this.group);
        dest.writeList(this.childList);
    }
}
