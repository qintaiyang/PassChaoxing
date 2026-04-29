package com.chaoxing.mobile.conferencesw.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class LessonGroupData implements Parcelable {
    public static final Parcelable.Creator<LessonGroupData> CREATOR = new C11252a();
    private ArrayList<LessonGroupMember> groupMembers;
    private ArrayList<LessonGroup> groups;
    private ArrayList<TokenInfo> tokenInfos;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.bean.LessonGroupData$a */
    public class C11252a implements Parcelable.Creator<LessonGroupData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LessonGroupData createFromParcel(Parcel in2) {
            return new LessonGroupData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LessonGroupData[] newArray(int size) {
            return new LessonGroupData[size];
        }
    }

    public LessonGroupData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LessonGroupData(Parcel in2) {
        this.groupMembers = in2.createTypedArrayList(LessonGroupMember.CREATOR);
        this.groups = in2.createTypedArrayList(LessonGroup.CREATOR);
        this.tokenInfos = in2.createTypedArrayList(TokenInfo.CREATOR);
    }

    public ArrayList<LessonGroupMember> getGroupMembers() {
        return this.groupMembers;
    }

    public ArrayList<LessonGroup> getGroups() {
        return this.groups;
    }

    public ArrayList<TokenInfo> getTokenInfos() {
        return this.tokenInfos;
    }

    public void setGroupMembers(ArrayList<LessonGroupMember> groupMembers) {
        this.groupMembers = groupMembers;
    }

    public void setGroups(ArrayList<LessonGroup> groups) {
        this.groups = groups;
    }

    public void setTokenInfos(ArrayList<TokenInfo> tokenInfos) {
        this.tokenInfos = tokenInfos;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.groupMembers);
        dest.writeTypedList(this.groups);
        dest.writeTypedList(this.tokenInfos);
    }
}
