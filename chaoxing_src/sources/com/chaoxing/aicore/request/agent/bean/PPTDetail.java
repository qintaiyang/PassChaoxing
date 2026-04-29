package com.chaoxing.aicore.request.agent.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class PPTDetail implements Parcelable {
    public static final Parcelable.Creator<PPTDetail> CREATOR = new C5884a();
    private String cover_url;
    private String create_at;

    /* renamed from: id */
    private String f17250id;
    private String name;
    private String storage_time;
    private String task_id;
    private String version;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.agent.bean.PPTDetail$a */
    public class C5884a implements Parcelable.Creator<PPTDetail> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PPTDetail createFromParcel(Parcel in2) {
            return new PPTDetail(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PPTDetail[] newArray(int size) {
            return new PPTDetail[size];
        }
    }

    public PPTDetail() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PPTDetail(Parcel in2) {
        this.f17250id = in2.readString();
        this.name = in2.readString();
        this.cover_url = in2.readString();
        this.task_id = in2.readString();
        this.create_at = in2.readString();
        this.storage_time = in2.readString();
        this.version = in2.readString();
    }

    public String getCover_url() {
        return this.cover_url;
    }

    public String getCreate_at() {
        return this.create_at;
    }

    public String getId() {
        return this.f17250id;
    }

    public String getName() {
        return this.name;
    }

    public String getStorage_time() {
        return this.storage_time;
    }

    public String getTask_id() {
        return this.task_id;
    }

    public String getVersion() {
        return this.version;
    }

    public void setCover_url(String cover_url) {
        this.cover_url = cover_url;
    }

    public void setCreate_at(String create_at) {
        this.create_at = create_at;
    }

    public void setId(String id2) {
        this.f17250id = id2;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStorage_time(String storage_time) {
        this.storage_time = storage_time;
    }

    public void setTask_id(String task_id) {
        this.task_id = task_id;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.f17250id);
        dest.writeString(this.name);
        dest.writeString(this.cover_url);
        dest.writeString(this.task_id);
        dest.writeString(this.create_at);
        dest.writeString(this.storage_time);
        dest.writeString(this.version);
    }
}
