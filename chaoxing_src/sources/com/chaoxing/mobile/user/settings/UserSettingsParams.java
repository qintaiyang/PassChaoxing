package com.chaoxing.mobile.user.settings;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UserSettingsParams implements Parcelable {
    public static final Parcelable.Creator<UserSettingsParams> CREATOR = new C22751a();
    public final String puid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.user.settings.UserSettingsParams$a */
    public class C22751a implements Parcelable.Creator<UserSettingsParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UserSettingsParams createFromParcel(Parcel parcel) {
            return new UserSettingsParams(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UserSettingsParams[] newArray(int i11) {
            return new UserSettingsParams[i11];
        }
    }

    public UserSettingsParams(String str) {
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

    public UserSettingsParams(Parcel parcel) {
        this.puid = parcel.readString();
    }
}
