package com.chaoxing.facedetection.sensetime.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SenseSession implements Parcelable {
    public static final Parcelable.Creator<SenseSession> CREATOR = new C6905a();
    public String biz_token;
    public String request_id;
    public String session_id;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.facedetection.sensetime.bean.SenseSession$a */
    public class C6905a implements Parcelable.Creator<SenseSession> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SenseSession createFromParcel(Parcel parcel) {
            return new SenseSession(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SenseSession[] newArray(int i11) {
            return new SenseSession[i11];
        }
    }

    public SenseSession() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SenseSession(Parcel parcel) {
        this.biz_token = parcel.readString();
        this.request_id = parcel.readString();
        this.session_id = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeString(this.biz_token);
        parcel.writeString(this.request_id);
        parcel.writeString(this.session_id);
    }
}
