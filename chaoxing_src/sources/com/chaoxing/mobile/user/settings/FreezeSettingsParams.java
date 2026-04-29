package com.chaoxing.mobile.user.settings;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class FreezeSettingsParams implements Parcelable {
    public static final Parcelable.Creator<FreezeSettingsParams> CREATOR = new C22737a();
    public final String puid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.user.settings.FreezeSettingsParams$a */
    public class C22737a implements Parcelable.Creator<FreezeSettingsParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FreezeSettingsParams createFromParcel(Parcel parcel) {
            return new FreezeSettingsParams(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FreezeSettingsParams[] newArray(int i11) {
            return new FreezeSettingsParams[i11];
        }
    }

    public FreezeSettingsParams(String str) {
        this.puid = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeString(this.puid);
    }

    public FreezeSettingsParams(Parcel parcel) {
        this.puid = parcel.readString();
    }
}
