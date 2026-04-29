package com.chaoxing.mobile.conferencesw.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MeetAuth implements Parcelable {
    public static final Parcelable.Creator<MeetAuth> CREATOR = new C11255a();
    public int autoRecord;
    public int open;
    public int shareFrameSet;
    public int translate;
    public int videoFrameSet;
    public int violationCheck;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.bean.MeetAuth$a */
    public class C11255a implements Parcelable.Creator<MeetAuth> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MeetAuth createFromParcel(Parcel in2) {
            return new MeetAuth(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MeetAuth[] newArray(int size) {
            return new MeetAuth[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.autoRecord);
        dest.writeInt(this.shareFrameSet);
        dest.writeInt(this.videoFrameSet);
        dest.writeInt(this.open);
        dest.writeInt(this.translate);
        dest.writeInt(this.violationCheck);
    }

    public MeetAuth(Parcel in2) {
        this.autoRecord = in2.readInt();
        this.shareFrameSet = in2.readInt();
        this.videoFrameSet = in2.readInt();
        this.open = in2.readInt();
        this.translate = in2.readInt();
        this.violationCheck = in2.readInt();
    }
}
