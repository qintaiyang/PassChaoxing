package com.chaoxing.mobile.chat;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class NoFinishActiveInfo implements Parcelable {
    public static final Parcelable.Creator<NoFinishActiveInfo> CREATOR = new C8553a();
    private int count;
    private NoFinishLiveInfo description;
    private String href;
    private String result;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.NoFinishActiveInfo$a */
    public class C8553a implements Parcelable.Creator<NoFinishActiveInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoFinishActiveInfo createFromParcel(Parcel source) {
            return new NoFinishActiveInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoFinishActiveInfo[] newArray(int size) {
            return new NoFinishActiveInfo[size];
        }
    }

    public NoFinishActiveInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NoFinishActiveInfo(Parcel in2) {
        this.result = in2.readString();
        this.count = in2.readInt();
        this.description = (NoFinishLiveInfo) in2.readParcelable(NoFinishLiveInfo.class.getClassLoader());
        this.href = in2.readString();
    }

    public int getCount() {
        return this.count;
    }

    public NoFinishLiveInfo getDescription() {
        return this.description;
    }

    public String getHref() {
        return this.href;
    }

    public String getResult() {
        return this.result;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public void setDescription(NoFinishLiveInfo description) {
        this.description = description;
    }

    public void setHref(String href) {
        this.href = href;
    }

    public void setResult(String result) {
        this.result = result;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.result);
        dest.writeInt(this.count);
        dest.writeParcelable(this.description, flags);
        dest.writeString(this.href);
    }
}
