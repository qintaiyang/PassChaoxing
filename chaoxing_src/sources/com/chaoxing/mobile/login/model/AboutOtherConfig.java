package com.chaoxing.mobile.login.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AboutOtherConfig implements Parcelable {
    public static final Parcelable.Creator<AboutOtherConfig> CREATOR = new C16766a();
    private int showFollowers;
    private int showJoinCircles;
    private int showManageCircles;
    private int showNewestNote;
    private int showSpecialList;
    private int showsubscribe;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.model.AboutOtherConfig$a */
    public class C16766a implements Parcelable.Creator<AboutOtherConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AboutOtherConfig createFromParcel(Parcel in2) {
            return new AboutOtherConfig(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AboutOtherConfig[] newArray(int size) {
            return new AboutOtherConfig[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getShowFollowers() {
        return this.showFollowers;
    }

    public int getShowJoinCircles() {
        return this.showJoinCircles;
    }

    public int getShowManageCircles() {
        return this.showManageCircles;
    }

    public int getShowNewestNote() {
        return this.showNewestNote;
    }

    public int getShowSpecialList() {
        return this.showSpecialList;
    }

    public int getShowsubscribe() {
        return this.showsubscribe;
    }

    public void setShowFollowers(int showFollowers) {
        this.showFollowers = showFollowers;
    }

    public void setShowJoinCircles(int showJoinCircles) {
        this.showJoinCircles = showJoinCircles;
    }

    public void setShowManageCircles(int showManageCircles) {
        this.showManageCircles = showManageCircles;
    }

    public void setShowNewestNote(int showNewestNote) {
        this.showNewestNote = showNewestNote;
    }

    public void setShowSpecialList(int showSpecialList) {
        this.showSpecialList = showSpecialList;
    }

    public void setShowsubscribe(int showsubscribe) {
        this.showsubscribe = showsubscribe;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.showSpecialList);
        dest.writeInt(this.showNewestNote);
        dest.writeInt(this.showFollowers);
        dest.writeInt(this.showsubscribe);
        dest.writeInt(this.showManageCircles);
        dest.writeInt(this.showJoinCircles);
    }

    public AboutOtherConfig(Parcel in2) {
        this.showSpecialList = in2.readInt();
        this.showNewestNote = in2.readInt();
        this.showFollowers = in2.readInt();
        this.showsubscribe = in2.readInt();
        this.showManageCircles = in2.readInt();
        this.showJoinCircles = in2.readInt();
    }
}
