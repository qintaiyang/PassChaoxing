package com.chaoxing.mobile.chat;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatLiveList implements Parcelable {
    public static final Parcelable.Creator<ChatLiveList> CREATOR = new C8532a();
    private ArrayList<ChatLiveInfo2> liveList;
    private int size;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ChatLiveList$a */
    public class C8532a implements Parcelable.Creator<ChatLiveList> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChatLiveList createFromParcel(Parcel source) {
            return new ChatLiveList(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChatLiveList[] newArray(int size) {
            return new ChatLiveList[size];
        }
    }

    public ChatLiveList() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ChatLiveList(Parcel in2) {
        this.liveList = in2.createTypedArrayList(ChatLiveInfo2.CREATOR);
        this.size = in2.readInt();
    }

    public ArrayList<ChatLiveInfo2> getLiveList() {
        return this.liveList;
    }

    public int getSize() {
        return this.size;
    }

    public void setLiveList(ArrayList<ChatLiveInfo2> liveList) {
        this.liveList = liveList;
    }

    public void setSize(int size) {
        this.size = size;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.liveList);
        dest.writeInt(this.size);
    }
}
