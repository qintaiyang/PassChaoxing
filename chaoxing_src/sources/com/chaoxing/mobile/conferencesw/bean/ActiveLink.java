package com.chaoxing.mobile.conferencesw.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ActiveLink implements Parcelable {
    public static final Parcelable.Creator<ActiveLink> CREATOR = new C11242a();
    private ActiveLinkItem curMeetActivity;
    private ActiveLinkItem practice;
    private ActiveLinkItem selectPerson;
    private ActiveLinkItem signIn;
    private ActiveLinkItem survey;
    private ActiveLinkItem teaClassActivity;
    private ActiveLinkItem vote;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.bean.ActiveLink$a */
    public class C11242a implements Parcelable.Creator<ActiveLink> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ActiveLink createFromParcel(Parcel in2) {
            return new ActiveLink(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ActiveLink[] newArray(int size) {
            return new ActiveLink[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ActiveLinkItem getCurMeetActivity() {
        return this.curMeetActivity;
    }

    public ActiveLinkItem getPractice() {
        return this.practice;
    }

    public ActiveLinkItem getSelectPerson() {
        return this.selectPerson;
    }

    public ActiveLinkItem getSignIn() {
        return this.signIn;
    }

    public ActiveLinkItem getSurvey() {
        return this.survey;
    }

    public ActiveLinkItem getTeaClassActivity() {
        return this.teaClassActivity;
    }

    public ActiveLinkItem getVote() {
        return this.vote;
    }

    public void setCurMeetActivity(ActiveLinkItem curMeetActivity) {
        this.curMeetActivity = curMeetActivity;
    }

    public void setPractice(ActiveLinkItem practice) {
        this.practice = practice;
    }

    public void setSelectPerson(ActiveLinkItem selectPerson) {
        this.selectPerson = selectPerson;
    }

    public void setSignIn(ActiveLinkItem signIn) {
        this.signIn = signIn;
    }

    public void setSurvey(ActiveLinkItem survey) {
        this.survey = survey;
    }

    public void setTeaClassActivity(ActiveLinkItem teaClassActivity) {
        this.teaClassActivity = teaClassActivity;
    }

    public void setVote(ActiveLinkItem vote) {
        this.vote = vote;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeParcelable(this.selectPerson, flags);
        dest.writeParcelable(this.practice, flags);
        dest.writeParcelable(this.signIn, flags);
        dest.writeParcelable(this.survey, flags);
        dest.writeParcelable(this.vote, flags);
        dest.writeParcelable(this.teaClassActivity, flags);
        dest.writeParcelable(this.curMeetActivity, flags);
    }

    public ActiveLink(Parcel in2) {
        this.selectPerson = (ActiveLinkItem) in2.readParcelable(ActiveLinkItem.class.getClassLoader());
        this.practice = (ActiveLinkItem) in2.readParcelable(ActiveLinkItem.class.getClassLoader());
        this.signIn = (ActiveLinkItem) in2.readParcelable(ActiveLinkItem.class.getClassLoader());
        this.survey = (ActiveLinkItem) in2.readParcelable(ActiveLinkItem.class.getClassLoader());
        this.vote = (ActiveLinkItem) in2.readParcelable(ActiveLinkItem.class.getClassLoader());
        this.teaClassActivity = (ActiveLinkItem) in2.readParcelable(ActiveLinkItem.class.getClassLoader());
        this.curMeetActivity = (ActiveLinkItem) in2.readParcelable(ActiveLinkItem.class.getClassLoader());
    }
}
