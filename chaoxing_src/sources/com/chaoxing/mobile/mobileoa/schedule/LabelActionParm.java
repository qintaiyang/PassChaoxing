package com.chaoxing.mobile.mobileoa.schedule;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LabelActionParm implements Parcelable {
    public static final Parcelable.Creator<LabelActionParm> CREATOR = new C17207a();
    public String account;
    public int clientSource;

    /* renamed from: id */
    public int f61502id;
    public String puid;
    public List<ServerScheduleData> todos;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.LabelActionParm$a */
    public class C17207a implements Parcelable.Creator<LabelActionParm> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LabelActionParm createFromParcel(Parcel source) {
            return new LabelActionParm(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LabelActionParm[] newArray(int size) {
            return new LabelActionParm[size];
        }
    }

    public LabelActionParm() {
        this.clientSource = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAccount() {
        return this.account;
    }

    public int getClientSource() {
        return this.clientSource;
    }

    public int getId() {
        return this.f61502id;
    }

    public String getPuid() {
        return this.puid;
    }

    public List<ServerScheduleData> getTodos() {
        return this.todos;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public void setClientSource(int clientSource) {
        this.clientSource = clientSource;
    }

    public void setId(int id2) {
        this.f61502id = id2;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setTodos(List<ServerScheduleData> todos) {
        this.todos = todos;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f61502id);
        dest.writeString(this.account);
        dest.writeString(this.puid);
        dest.writeInt(this.clientSource);
        dest.writeTypedList(this.todos);
    }

    public LabelActionParm(Parcel in2) {
        this.clientSource = 0;
        this.f61502id = in2.readInt();
        this.account = in2.readString();
        this.puid = in2.readString();
        this.clientSource = in2.readInt();
        this.todos = in2.createTypedArrayList(ServerScheduleData.CREATOR);
    }

    public void readFromParcel(Parcel source) {
        this.f61502id = source.readInt();
        this.account = source.readString();
        this.puid = source.readString();
        this.clientSource = source.readInt();
        this.todos = source.createTypedArrayList(ServerScheduleData.CREATOR);
    }
}
