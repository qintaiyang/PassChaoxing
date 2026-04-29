package com.chaoxing.mobile.main.branch.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class WXNoticeResult implements Parcelable {
    public static final Parcelable.Creator<WXNoticeResult> CREATOR = new C16956a();
    private String puid;
    private int remindState;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.model.WXNoticeResult$a */
    public class C16956a implements Parcelable.Creator<WXNoticeResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WXNoticeResult createFromParcel(Parcel in2) {
            return new WXNoticeResult(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public WXNoticeResult[] newArray(int size) {
            return new WXNoticeResult[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getPuid() {
        return this.puid;
    }

    public int getRemindState() {
        return this.remindState;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setRemindState(int remindState) {
        this.remindState = remindState;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.puid);
        dest.writeInt(this.remindState);
    }

    public WXNoticeResult(Parcel in2) {
        this.puid = in2.readString();
        this.remindState = in2.readInt();
    }
}
