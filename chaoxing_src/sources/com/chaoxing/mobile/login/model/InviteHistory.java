package com.chaoxing.mobile.login.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class InviteHistory implements Parcelable {
    public static final Parcelable.Creator<InviteHistory> CREATOR = new C16768a();
    private String code;
    private long time;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.model.InviteHistory$a */
    public class C16768a implements Parcelable.Creator<InviteHistory> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InviteHistory createFromParcel(Parcel in2) {
            return new InviteHistory(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public InviteHistory[] newArray(int size) {
            return new InviteHistory[size];
        }
    }

    public InviteHistory(String code) {
        this.code = code;
        this.time = System.currentTimeMillis();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 == null || getClass() != o11.getClass()) {
            return false;
        }
        return Objects.equals(this.code, ((InviteHistory) o11).code);
    }

    public String getCode() {
        return this.code;
    }

    public long getTime() {
        return this.time;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setTime(long time) {
        this.time = time;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.code);
        dest.writeLong(this.time);
    }

    public InviteHistory(Parcel in2) {
        this.code = in2.readString();
        this.time = in2.readLong();
    }
}
