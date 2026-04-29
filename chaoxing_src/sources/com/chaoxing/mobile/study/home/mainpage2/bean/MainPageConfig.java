package com.chaoxing.mobile.study.home.mainpage2.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPageConfig implements Parcelable {
    public static final Parcelable.Creator<MainPageConfig> CREATOR = new C22426a();
    public List<MainPageTab> list;

    @Deprecated
    public int showHp_changyong;

    @Deprecated
    public int showHp_faxian;

    @Deprecated
    public int showHp_guanzhu;

    @Deprecated
    public int showHp_huodong;
    public int showHp_model;

    @Deprecated
    public int showHp_weidushu;

    @Deprecated
    public int showHp_zhishipin;
    public int showHp_zhizhen;
    public int showMicroServiceHp;

    @Deprecated
    public List<String> sort;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.bean.MainPageConfig$a */
    public class C22426a implements Parcelable.Creator<MainPageConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MainPageConfig createFromParcel(Parcel in2) {
            return new MainPageConfig(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MainPageConfig[] newArray(int size) {
            return new MainPageConfig[size];
        }
    }

    public MainPageConfig() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MainPageConfig(Parcel in2) {
        this.showHp_model = in2.readInt();
        this.showMicroServiceHp = in2.readInt();
        this.showHp_changyong = in2.readInt();
        this.showHp_faxian = in2.readInt();
        this.showHp_guanzhu = in2.readInt();
        this.showHp_huodong = in2.readInt();
        this.showHp_weidushu = in2.readInt();
        this.showHp_zhishipin = in2.readInt();
        this.showHp_zhizhen = in2.readInt();
        this.sort = in2.createStringArrayList();
        this.list = in2.createTypedArrayList(MainPageTab.CREATOR);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.showHp_model);
        dest.writeInt(this.showMicroServiceHp);
        dest.writeInt(this.showHp_changyong);
        dest.writeInt(this.showHp_faxian);
        dest.writeInt(this.showHp_guanzhu);
        dest.writeInt(this.showHp_huodong);
        dest.writeInt(this.showHp_weidushu);
        dest.writeInt(this.showHp_zhishipin);
        dest.writeInt(this.showHp_zhizhen);
        dest.writeStringList(this.sort);
        dest.writeTypedList(this.list);
    }
}
