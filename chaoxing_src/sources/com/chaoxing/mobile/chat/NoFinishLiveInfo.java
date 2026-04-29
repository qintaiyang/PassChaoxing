package com.chaoxing.mobile.chat;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.live.LiveParams;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class NoFinishLiveInfo extends LiveParams {
    public static final Parcelable.Creator<NoFinishLiveInfo> CREATOR = new C8554a();
    private String pageNum;
    private String thumb;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.NoFinishLiveInfo$a */
    public class C8554a implements Parcelable.Creator<NoFinishLiveInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoFinishLiveInfo createFromParcel(Parcel source) {
            return new NoFinishLiveInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoFinishLiveInfo[] newArray(int size) {
            return new NoFinishLiveInfo[size];
        }
    }

    public NoFinishLiveInfo() {
    }

    @Override // com.chaoxing.mobile.live.LiveParams, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NoFinishLiveInfo(Parcel in2) {
        super(in2);
        this.thumb = in2.readString();
        this.pageNum = in2.readString();
    }

    public String getPageNum() {
        return this.pageNum;
    }

    public String getThumb() {
        return this.thumb;
    }

    public void setPageNum(String pageNum) {
        this.pageNum = pageNum;
    }

    public void setThumb(String thumb) {
        this.thumb = thumb;
    }

    @Override // com.chaoxing.mobile.live.LiveParams, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeString(this.thumb);
        dest.writeString(this.pageNum);
    }
}
