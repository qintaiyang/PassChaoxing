package com.chaoxing.mobile.intelligentclassroomfeitu.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ScanInfo implements Parcelable {
    public static final Parcelable.Creator<ScanInfo> CREATOR = new C16229a();
    private List<NetInfo> data;
    private String devicename;
    private String devicetype;
    private String name;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.bean.ScanInfo$a */
    public class C16229a implements Parcelable.Creator<ScanInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ScanInfo createFromParcel(Parcel source) {
            return new ScanInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ScanInfo[] newArray(int size) {
            return new ScanInfo[size];
        }
    }

    public ScanInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ScanInfo(Parcel in2) {
        this.name = in2.readString();
        this.devicename = in2.readString();
        this.devicetype = in2.readString();
        this.data = in2.createTypedArrayList(NetInfo.CREATOR);
    }

    public List<NetInfo> getData() {
        return this.data;
    }

    public String getDevicename() {
        return this.devicename;
    }

    public String getDevicetype() {
        return this.devicetype;
    }

    public String getName() {
        return this.name;
    }

    public boolean isEmpty() {
        List<NetInfo> list = this.data;
        return list == null || list.isEmpty();
    }

    public boolean isStrictEmpty() {
        return TextUtils.isEmpty(this.devicename) && TextUtils.isEmpty(this.devicetype) && TextUtils.isEmpty(this.name) && isEmpty();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.name);
        dest.writeString(this.devicename);
        dest.writeString(this.devicetype);
        dest.writeTypedList(this.data);
    }
}
