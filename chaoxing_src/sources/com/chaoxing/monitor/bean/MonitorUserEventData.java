package com.chaoxing.monitor.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MonitorUserEventData implements Parcelable {
    public static final Parcelable.Creator<MonitorUserEventData> CREATOR = new C23427a();
    public APPInfo appInfo;
    public DeviceInfo deviceInfo;
    public List<UserEvent> userEvents;
    public UserInfo userInfo;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.monitor.bean.MonitorUserEventData$a */
    public class C23427a implements Parcelable.Creator<MonitorUserEventData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MonitorUserEventData createFromParcel(Parcel source) {
            return new MonitorUserEventData(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MonitorUserEventData[] newArray(int size) {
            return new MonitorUserEventData[size];
        }
    }

    public MonitorUserEventData() {
        this.userEvents = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public APPInfo getAppInfo() {
        return this.appInfo;
    }

    public DeviceInfo getDeviceInfo() {
        return this.deviceInfo;
    }

    public List<UserEvent> getUserEvents() {
        return this.userEvents;
    }

    public UserInfo getUserInfo() {
        return this.userInfo;
    }

    public void readFromParcel(Parcel source) {
        this.userInfo = (UserInfo) source.readParcelable(UserInfo.class.getClassLoader());
        this.appInfo = (APPInfo) source.readParcelable(APPInfo.class.getClassLoader());
        this.userEvents = source.createTypedArrayList(UserEvent.CREATOR);
        this.deviceInfo = (DeviceInfo) source.readParcelable(DeviceInfo.class.getClassLoader());
    }

    public void setAppInfo(APPInfo appInfo) {
        this.appInfo = appInfo;
    }

    public void setDeviceInfo(DeviceInfo deviceInfo) {
        this.deviceInfo = deviceInfo;
    }

    public void setUserEvents(List<UserEvent> userEvents) {
        this.userEvents = userEvents;
    }

    public void setUserInfo(UserInfo userInfo) {
        this.userInfo = userInfo;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.userInfo, flags);
        dest.writeParcelable(this.appInfo, flags);
        dest.writeTypedList(this.userEvents);
        dest.writeParcelable(this.deviceInfo, flags);
    }

    public MonitorUserEventData(UserInfo userInfo, APPInfo appInfo, DeviceInfo deviceInfo) {
        this.userEvents = new ArrayList();
        this.userInfo = userInfo;
        this.appInfo = appInfo;
        this.deviceInfo = deviceInfo;
    }

    public MonitorUserEventData(Parcel in2) {
        this.userEvents = new ArrayList();
        this.userInfo = (UserInfo) in2.readParcelable(UserInfo.class.getClassLoader());
        this.appInfo = (APPInfo) in2.readParcelable(APPInfo.class.getClassLoader());
        this.userEvents = in2.createTypedArrayList(UserEvent.CREATOR);
        this.deviceInfo = (DeviceInfo) in2.readParcelable(DeviceInfo.class.getClassLoader());
    }
}
