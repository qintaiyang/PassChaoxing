package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class LearningCommunity implements Parcelable {
    public static final Parcelable.Creator<LearningCommunity> CREATOR = new C13547a();
    private List<LearningCommMenu> menu;
    private String name;
    private String searchUrl;
    private int type;
    private String url;
    private String user;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.LearningCommunity$a */
    public class C13547a implements Parcelable.Creator<LearningCommunity> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LearningCommunity createFromParcel(Parcel source) {
            return new LearningCommunity(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LearningCommunity[] newArray(int size) {
            return new LearningCommunity[size];
        }
    }

    public LearningCommunity() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LearningCommunity(Parcel in2) {
        this.type = in2.readInt();
        this.name = in2.readString();
        this.url = in2.readString();
        this.user = in2.readString();
        this.menu = in2.createTypedArrayList(LearningCommMenu.CREATOR);
        this.searchUrl = in2.readString();
    }

    public List<LearningCommMenu> getMenu() {
        return this.menu;
    }

    public String getName() {
        return this.name;
    }

    public String getSearchUrl() {
        return this.searchUrl;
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

    public void setMenu(List<LearningCommMenu> pMenu) {
        this.menu = pMenu;
    }

    public void setName(String pName) {
        this.name = pName;
    }

    public void setSearchUrl(String searchUrl) {
        this.searchUrl = searchUrl;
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
        dest.writeTypedList(this.menu);
        dest.writeString(this.searchUrl);
    }

    public void readFromParcel(Parcel source) {
        this.type = source.readInt();
        this.name = source.readString();
        this.url = source.readString();
        this.user = source.readString();
        this.menu = source.createTypedArrayList(LearningCommMenu.CREATOR);
        this.searchUrl = source.readString();
    }
}
