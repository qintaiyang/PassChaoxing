package com.chaoxing.monitor.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UserEvent implements Parcelable {
    public static final Parcelable.Creator<UserEvent> CREATOR = new C23428a();
    public UserEventExt event_ext;
    public String event_id;
    public String event_name;
    public long event_time;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.monitor.bean.UserEvent$a */
    public class C23428a implements Parcelable.Creator<UserEvent> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UserEvent createFromParcel(Parcel source) {
            return new UserEvent(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UserEvent[] newArray(int size) {
            return new UserEvent[size];
        }
    }

    public UserEvent(String event_id, String event_name, long event_time) {
        this.event_id = event_id;
        this.event_name = event_name;
        this.event_time = event_time;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UserEventExt getEvent_ext() {
        return this.event_ext;
    }

    public String getEvent_id() {
        return this.event_id;
    }

    public String getEvent_name() {
        return this.event_name;
    }

    public long getEvent_time() {
        return this.event_time;
    }

    public void setEvent_ext(UserEventExt event_ext) {
        this.event_ext = event_ext;
    }

    public void setEvent_id(String event_id) {
        this.event_id = event_id;
    }

    public void setEvent_name(String event_name) {
        this.event_name = event_name;
    }

    public void setEvent_time(long event_time) {
        this.event_time = event_time;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.event_id);
        dest.writeString(this.event_name);
        dest.writeLong(this.event_time);
        dest.writeParcelable(this.event_ext, flags);
    }

    public void readFromParcel(Parcel source) {
        this.event_id = source.readString();
        this.event_name = source.readString();
        this.event_time = source.readLong();
        this.event_ext = (UserEventExt) source.readParcelable(UserEventExt.class.getClassLoader());
    }

    public UserEvent(String event_id, long event_time) {
        this.event_id = event_id;
        this.event_time = event_time;
    }

    public UserEvent(String event_id, long event_time, UserEventExt event_ext) {
        this.event_id = event_id;
        this.event_time = event_time;
        this.event_ext = event_ext;
    }

    public UserEvent(Parcel in2) {
        this.event_id = in2.readString();
        this.event_name = in2.readString();
        this.event_time = in2.readLong();
        this.event_ext = (UserEventExt) in2.readParcelable(UserEventExt.class.getClassLoader());
    }
}
