package com.chaoxing.mobile.player.course.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MarkData implements Parcelable {
    public static final Parcelable.Creator<MarkData> CREATOR = new C20565a();
    private String loginName;
    private String uname;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.model.MarkData$a */
    public class C20565a implements Parcelable.Creator<MarkData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MarkData createFromParcel(Parcel in2) {
            return new MarkData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MarkData[] newArray(int size) {
            return new MarkData[size];
        }
    }

    public MarkData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MarkData(Parcel in2) {
        this.uname = in2.readString();
        this.loginName = in2.readString();
    }

    public String getLoginName() {
        return this.loginName;
    }

    public String getUname() {
        return this.uname;
    }

    public void setLoginName(String loginName) {
        this.loginName = loginName;
    }

    public void setUname(String uname) {
        this.uname = uname;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.uname);
        dest.writeString(this.loginName);
    }
}
