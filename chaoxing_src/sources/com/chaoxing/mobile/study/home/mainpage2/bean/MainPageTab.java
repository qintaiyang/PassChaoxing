package com.chaoxing.mobile.study.home.mainpage2.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPageTab implements Parcelable {
    public static final Parcelable.Creator<MainPageTab> CREATOR = new C22427a();
    private transient Object customParam;
    private int display;
    private transient boolean isDefaultSelected;
    private transient boolean isInitialize;
    private transient boolean isShowToTop;
    private String key;
    private String name;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.bean.MainPageTab$a */
    public class C22427a implements Parcelable.Creator<MainPageTab> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MainPageTab createFromParcel(Parcel in2) {
            return new MainPageTab(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MainPageTab[] newArray(int size) {
            return new MainPageTab[size];
        }
    }

    public MainPageTab(String key, String name, int display) {
        this.key = key;
        this.name = name;
        this.display = display;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o11) {
        if (o11 == null || getClass() != o11.getClass()) {
            return false;
        }
        return Objects.equals(this.key, ((MainPageTab) o11).key);
    }

    public Object getCustomParam() {
        return this.customParam;
    }

    public int getDisplay() {
        return this.display;
    }

    public String getKey() {
        return this.key;
    }

    public String getName() {
        return this.name;
    }

    public boolean isDefaultSelected() {
        return this.isDefaultSelected;
    }

    public boolean isInitialize() {
        return this.isInitialize;
    }

    public boolean isShowToTop() {
        return this.isShowToTop;
    }

    public void setCustomParam(Object customParam) {
        this.customParam = customParam;
    }

    public void setDefaultSelected(boolean defaultSelected) {
        this.isDefaultSelected = defaultSelected;
    }

    public void setDisplay(int display) {
        this.display = display;
    }

    public void setInitialize(boolean initialize) {
        this.isInitialize = initialize;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setShowToTop(boolean showToTop) {
        this.isShowToTop = showToTop;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.key);
        dest.writeString(this.name);
        dest.writeInt(this.display);
    }

    public MainPageTab(Parcel in2) {
        this.key = in2.readString();
        this.name = in2.readString();
        this.display = in2.readInt();
    }
}
