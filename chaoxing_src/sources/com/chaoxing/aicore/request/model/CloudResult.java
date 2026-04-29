package com.chaoxing.aicore.request.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CloudResult implements Parcelable {
    public static final Parcelable.Creator<CloudResult> CREATOR = new C5922a();
    private List<CloudData> list;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.model.CloudResult$a */
    public class C5922a implements Parcelable.Creator<CloudResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CloudResult createFromParcel(Parcel in2) {
            return new CloudResult(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CloudResult[] newArray(int size) {
            return new CloudResult[size];
        }
    }

    public CloudResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CloudResult(Parcel in2) {
        this.list = in2.createTypedArrayList(CloudData.CREATOR);
    }

    public List<CloudData> getList() {
        return this.list;
    }

    public void setList(List<CloudData> list) {
        this.list = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeTypedList(this.list);
    }
}
