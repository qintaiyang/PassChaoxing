package com.chaoxing.mobile.forward;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SourceCircle implements Parcelable {
    public static final Parcelable.Creator<SourceCircle> CREATOR = new C13429a();
    private String circleId;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.SourceCircle$a */
    public class C13429a implements Parcelable.Creator<SourceCircle> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SourceCircle createFromParcel(Parcel in2) {
            return new SourceCircle(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SourceCircle[] newArray(int size) {
            return new SourceCircle[size];
        }
    }

    public SourceCircle() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SourceCircle(Parcel in2) {
        this.circleId = in2.readString();
        this.uuid = in2.readString();
    }

    public String getCircleId() {
        return this.circleId;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setCircleId(String circleId) {
        this.circleId = circleId;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.circleId);
        dest.writeString(this.uuid);
    }
}
