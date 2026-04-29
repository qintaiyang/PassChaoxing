package com.chaoxing.aicore.coze.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CozeConversationInfo implements Parcelable {
    public static final Parcelable.Creator<CozeConversationInfo> CREATOR = new C5694a();
    private long created_at;

    /* renamed from: id */
    private String f16951id;
    private String last_section_id;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.coze.bean.CozeConversationInfo$a */
    public class C5694a implements Parcelable.Creator<CozeConversationInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CozeConversationInfo createFromParcel(Parcel in2) {
            return new CozeConversationInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CozeConversationInfo[] newArray(int size) {
            return new CozeConversationInfo[size];
        }
    }

    public CozeConversationInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CozeConversationInfo(Parcel in2) {
        this.f16951id = in2.readString();
        this.last_section_id = in2.readString();
        this.created_at = in2.readLong();
    }

    public long getCreated_at() {
        return this.created_at;
    }

    public String getId() {
        return this.f16951id;
    }

    public String getLast_section_id() {
        return this.last_section_id;
    }

    public void setCreated_at(long created_at) {
        this.created_at = created_at;
    }

    public void setId(String id2) {
        this.f16951id = id2;
    }

    public void setLast_section_id(String last_section_id) {
        this.last_section_id = last_section_id;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f16951id);
        dest.writeString(this.last_section_id);
        dest.writeLong(this.created_at);
    }
}
