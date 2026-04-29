package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class VoiceToTextCacheBean implements Parcelable {
    public static final Parcelable.Creator<VoiceToTextCacheBean> CREATOR = new C8610a();

    /* renamed from: id */
    private String f28172id;
    private int showStatus;
    private String text;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.VoiceToTextCacheBean$a */
    public class C8610a implements Parcelable.Creator<VoiceToTextCacheBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VoiceToTextCacheBean createFromParcel(Parcel source) {
            return new VoiceToTextCacheBean(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public VoiceToTextCacheBean[] newArray(int size) {
            return new VoiceToTextCacheBean[size];
        }
    }

    public VoiceToTextCacheBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VoiceToTextCacheBean(Parcel in2) {
        this.f28172id = in2.readString();
        this.text = in2.readString();
        this.showStatus = in2.readInt();
    }

    public String getId() {
        return this.f28172id;
    }

    public int getShowStatus() {
        return this.showStatus;
    }

    public String getText() {
        return this.text;
    }

    public void setId(String id2) {
        this.f28172id = id2;
    }

    public void setShowStatus(int showStatus) {
        this.showStatus = showStatus;
    }

    public void setText(String text) {
        this.text = text;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f28172id);
        dest.writeString(this.text);
        dest.writeInt(this.showStatus);
    }
}
