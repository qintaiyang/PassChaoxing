package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class IaskInfo implements Parcelable {
    public static final Parcelable.Creator<IaskInfo> CREATOR = new C13693a();
    private String headTitle;
    private String replyPlaceholder;
    private String tipMsg;
    private String titleName;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.IaskInfo$a */
    public class C13693a implements Parcelable.Creator<IaskInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public IaskInfo createFromParcel(Parcel source) {
            return new IaskInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public IaskInfo[] newArray(int size) {
            return new IaskInfo[size];
        }
    }

    public IaskInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public IaskInfo(Parcel in2) {
        this.titleName = in2.readString();
        this.tipMsg = in2.readString();
        this.replyPlaceholder = in2.readString();
        this.headTitle = in2.readString();
    }

    public String getHeadTitle() {
        return this.headTitle;
    }

    public String getReplyPlaceholder() {
        return this.replyPlaceholder;
    }

    public String getTipMsg() {
        return this.tipMsg;
    }

    public String getTitleName() {
        return this.titleName;
    }

    public void setHeadTitle(String pHeadTitle) {
        this.headTitle = pHeadTitle;
    }

    public void setReplyPlaceholder(String pReplyPlaceholder) {
        this.replyPlaceholder = pReplyPlaceholder;
    }

    public void setTipMsg(String pTipMsg) {
        this.tipMsg = pTipMsg;
    }

    public void setTitleName(String pTitleName) {
        this.titleName = pTitleName;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.titleName);
        dest.writeString(this.tipMsg);
        dest.writeString(this.replyPlaceholder);
        dest.writeString(this.headTitle);
    }

    public void readFromParcel(Parcel source) {
        this.titleName = source.readString();
        this.tipMsg = source.readString();
        this.replyPlaceholder = source.readString();
        this.headTitle = source.readString();
    }
}
