package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class LearningCommMenu implements Parcelable {
    public static final Parcelable.Creator<LearningCommMenu> CREATOR = new C13546a();
    private String name;
    private int toolbarType;
    private int type;
    private String url;
    private String user;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.LearningCommMenu$a */
    public class C13546a implements Parcelable.Creator<LearningCommMenu> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LearningCommMenu createFromParcel(Parcel source) {
            return new LearningCommMenu(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LearningCommMenu[] newArray(int size) {
            return new LearningCommMenu[size];
        }
    }

    public LearningCommMenu() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LearningCommMenu(Parcel in2) {
        this.type = in2.readInt();
        this.name = in2.readString();
        this.url = in2.readString();
        this.user = in2.readString();
        this.toolbarType = in2.readInt();
    }

    public String getName() {
        return this.name;
    }

    public int getToolbarType() {
        return this.toolbarType;
    }

    public int getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }

    public String getUser() {
        return this.user;
    }

    public void setName(String pName) {
        this.name = pName;
    }

    public void setToolbarType(int pToolbarType) {
        this.toolbarType = pToolbarType;
    }

    public void setType(int pType) {
        this.type = pType;
    }

    public void setUrl(String pUrl) {
        this.url = pUrl;
    }

    public void setUser(String pUser) {
        this.user = pUser;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.type);
        dest.writeString(this.name);
        dest.writeString(this.url);
        dest.writeString(this.user);
        dest.writeInt(this.toolbarType);
    }
}
