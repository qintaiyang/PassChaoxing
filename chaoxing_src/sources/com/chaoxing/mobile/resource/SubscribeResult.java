package com.chaoxing.mobile.resource;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
class SubscribeResult implements Parcelable {
    public static final Parcelable.Creator<SubscribeResult> CREATOR = new C21063a();
    Resource folder;
    Resource sourceVo;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SubscribeResult$a */
    public class C21063a implements Parcelable.Creator<SubscribeResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SubscribeResult createFromParcel(Parcel in2) {
            return new SubscribeResult(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SubscribeResult[] newArray(int size) {
            return new SubscribeResult[size];
        }
    }

    public SubscribeResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SubscribeResult(Parcel in2) {
        this.sourceVo = (Resource) in2.readParcelable(Resource.class.getClassLoader());
        this.folder = (Resource) in2.readParcelable(Resource.class.getClassLoader());
    }

    public Resource getFolder() {
        return this.folder;
    }

    public Resource getSourceVo() {
        return this.sourceVo;
    }

    public void setFolder(Resource folder) {
        this.folder = folder;
    }

    public void setSourceVo(Resource sourceVo) {
        this.sourceVo = sourceVo;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.sourceVo, flags);
        dest.writeParcelable(this.folder, flags);
    }
}
