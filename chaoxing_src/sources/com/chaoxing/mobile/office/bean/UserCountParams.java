package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class UserCountParams extends BaseStatisticsDataParams {
    public static final Parcelable.Creator<UserCountParams> CREATOR = new C19977a();
    private List<UserCountBean> userList;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.UserCountParams$a */
    public class C19977a implements Parcelable.Creator<UserCountParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UserCountParams createFromParcel(Parcel source) {
            return new UserCountParams(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UserCountParams[] newArray(int size) {
            return new UserCountParams[size];
        }
    }

    public UserCountParams() {
    }

    public UserCountParams(Parcel in2) {
        super(in2);
        in2.readList(this.userList, Thread.currentThread().getContextClassLoader());
    }

    public List<UserCountBean> getUserList() {
        return this.userList;
    }

    @Override // com.chaoxing.mobile.office.bean.BaseStatisticsDataParams, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeList(this.userList);
    }
}
