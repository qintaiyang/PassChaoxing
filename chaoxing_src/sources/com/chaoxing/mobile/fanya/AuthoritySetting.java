package com.chaoxing.mobile.fanya;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AuthoritySetting implements Parcelable {
    public static final Parcelable.Creator<AuthoritySetting> CREATOR = new C12224a();
    private int activity;
    private int allowChange;
    private String backName;
    private int groupid;
    private int localStatus;
    private int manageCourseActivity;
    private int openState;
    private List<AuthoritySetting> subSet;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.AuthoritySetting$a */
    public class C12224a implements Parcelable.Creator<AuthoritySetting> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AuthoritySetting createFromParcel(Parcel in2) {
            return new AuthoritySetting(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AuthoritySetting[] newArray(int size) {
            return new AuthoritySetting[size];
        }
    }

    public AuthoritySetting() {
        this.localStatus = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getActivity() {
        return this.activity;
    }

    public int getAllowChange() {
        return this.allowChange;
    }

    public String getBackName() {
        return this.backName;
    }

    public int getGroupid() {
        return this.groupid;
    }

    public int getLocalStatus() {
        return this.localStatus;
    }

    public int getManageCourseActivity() {
        return this.manageCourseActivity;
    }

    public int getOpenState() {
        return this.openState;
    }

    public List<AuthoritySetting> getSubSet() {
        return this.subSet;
    }

    public String getTitle() {
        return this.title;
    }

    public void setActivity(int activity) {
        this.activity = activity;
    }

    public void setAllowChange(int allowChange) {
        this.allowChange = allowChange;
    }

    public void setBackName(String backName) {
        this.backName = backName;
    }

    public void setGroupid(int groupid) {
        this.groupid = groupid;
    }

    public void setLocalStatus(int localStatus) {
        this.localStatus = localStatus;
    }

    public void setManageCourseActivity(int manageCourseActivity) {
        this.manageCourseActivity = manageCourseActivity;
    }

    public void setOpenState(int openState) {
        this.openState = openState;
    }

    public void setSubSet(List<AuthoritySetting> subSet) {
        this.subSet = subSet;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.activity);
        dest.writeInt(this.openState);
        dest.writeInt(this.groupid);
        dest.writeTypedList(this.subSet);
        dest.writeString(this.backName);
        dest.writeString(this.title);
        dest.writeInt(this.allowChange);
        dest.writeInt(this.manageCourseActivity);
        dest.writeInt(this.localStatus);
    }

    public AuthoritySetting(Parcel in2) {
        this.localStatus = -1;
        this.activity = in2.readInt();
        this.openState = in2.readInt();
        this.groupid = in2.readInt();
        this.subSet = in2.createTypedArrayList(CREATOR);
        this.backName = in2.readString();
        this.title = in2.readString();
        this.allowChange = in2.readInt();
        this.manageCourseActivity = in2.readInt();
        this.localStatus = in2.readInt();
    }
}
