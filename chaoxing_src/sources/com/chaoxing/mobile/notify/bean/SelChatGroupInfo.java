package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SelChatGroupInfo implements Parcelable {
    public static final Parcelable.Creator<SelChatGroupInfo> CREATOR = new C19055a();
    private ArrayList<String> avatar;

    /* renamed from: id */
    private String f69654id;
    private String name;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.SelChatGroupInfo$a */
    public class C19055a implements Parcelable.Creator<SelChatGroupInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SelChatGroupInfo createFromParcel(Parcel source) {
            return new SelChatGroupInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SelChatGroupInfo[] newArray(int size) {
            return new SelChatGroupInfo[size];
        }
    }

    public SelChatGroupInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SelChatGroupInfo(Parcel in2) {
        this.f69654id = in2.readString();
        this.name = in2.readString();
        this.avatar = in2.createStringArrayList();
    }

    public ArrayList<String> getAvatar() {
        return this.avatar;
    }

    public String getId() {
        return this.f69654id;
    }

    public String getName() {
        return this.name;
    }

    public void setAvatar(ArrayList<String> avatar) {
        this.avatar = avatar;
    }

    public void setId(String id2) {
        this.f69654id = id2;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f69654id);
        dest.writeString(this.name);
        dest.writeStringList(this.avatar);
    }

    public void readFromParcel(Parcel source) {
        this.f69654id = source.readString();
        this.name = source.readString();
        this.avatar = source.createStringArrayList();
    }
}
