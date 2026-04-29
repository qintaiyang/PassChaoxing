package com.chaoxing.aicore.find.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class FavoriteAgentData implements Parcelable {
    public static final Parcelable.Creator<FavoriteAgentData> CREATOR = new C5753a();
    private List<FavoriteAgent> list;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.find.bean.FavoriteAgentData$a */
    public class C5753a implements Parcelable.Creator<FavoriteAgentData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FavoriteAgentData createFromParcel(Parcel in2) {
            return new FavoriteAgentData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FavoriteAgentData[] newArray(int size) {
            return new FavoriteAgentData[size];
        }
    }

    public FavoriteAgentData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FavoriteAgentData(Parcel in2) {
        this.list = in2.createTypedArrayList(FavoriteAgent.CREATOR);
    }

    public List<FavoriteAgent> getList() {
        return this.list;
    }

    public void setList(List<FavoriteAgent> list) {
        this.list = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeTypedList(this.list);
    }
}
