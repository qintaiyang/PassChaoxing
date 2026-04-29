package com.chaoxing.mobile.p257vr.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AreaData implements Parcelable {
    public static final Parcelable.Creator<AreaData> CREATOR = new C22835a();
    private String action;
    private Config config;
    private String coord;
    private String icon;

    /* renamed from: id */
    private int f84340id;
    private String name;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.vr.model.AreaData$a */
    public class C22835a implements Parcelable.Creator<AreaData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AreaData createFromParcel(Parcel in2) {
            return new AreaData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AreaData[] newArray(int size) {
            return new AreaData[size];
        }
    }

    public AreaData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AreaData(Parcel in2) {
        this.f84340id = in2.readInt();
        this.coord = in2.readString();
        this.icon = in2.readString();
        this.action = in2.readString();
        this.name = in2.readString();
        this.config = (Config) in2.readParcelable(Config.class.getClassLoader());
    }

    public String getAction() {
        return this.action;
    }

    public Config getConfig() {
        return this.config;
    }

    public String getCoord() {
        return this.coord;
    }

    public String getIcon() {
        return this.icon;
    }

    public int getId() {
        return this.f84340id;
    }

    public String getName() {
        return this.name;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public void setConfig(Config config) {
        this.config = config;
    }

    public void setCoord(String coord) {
        this.coord = coord;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public void setId(int id2) {
        this.f84340id = id2;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f84340id);
        dest.writeString(this.coord);
        dest.writeString(this.icon);
        dest.writeString(this.action);
        dest.writeString(this.name);
        dest.writeParcelable(this.config, flags);
    }
}
