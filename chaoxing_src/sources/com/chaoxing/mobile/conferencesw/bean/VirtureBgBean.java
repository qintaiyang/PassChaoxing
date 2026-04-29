package com.chaoxing.mobile.conferencesw.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.fanzhou.util.C26117w;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class VirtureBgBean implements Parcelable {
    public static final Parcelable.Creator<VirtureBgBean> CREATOR = new C11274a();
    private String name;
    private int option;
    private String path;
    private int process;
    private int uploadStatus;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.bean.VirtureBgBean$a */
    public class C11274a implements Parcelable.Creator<VirtureBgBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VirtureBgBean createFromParcel(Parcel in2) {
            return new VirtureBgBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public VirtureBgBean[] newArray(int size) {
            return new VirtureBgBean[size];
        }
    }

    public VirtureBgBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 != null && getClass() == o11.getClass()) {
            VirtureBgBean virtureBgBean = (VirtureBgBean) o11;
            if ((this.uploadStatus == virtureBgBean.uploadStatus && !C26117w.m106867s(this.url) && Objects.equals(this.url, virtureBgBean.url)) || (!C26117w.m106867s(this.path) && Objects.equals(this.path, virtureBgBean.path))) {
                return true;
            }
        }
        return false;
    }

    public VirtureBgBean(int option, String url, String name) {
        this.option = option;
        this.url = url;
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public int getOption() {
        return this.option;
    }

    public String getPath() {
        return this.path;
    }

    public int getProcess() {
        return this.process;
    }

    public int getUploadStatus() {
        return this.uploadStatus;
    }

    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Objects.hash(this.url, this.path, Integer.valueOf(this.uploadStatus));
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setOption(int option) {
        this.option = option;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public void setProcess(int process) {
        this.process = process;
    }

    public void setUploadStatus(int uploadStatus) {
        this.uploadStatus = uploadStatus;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.option);
        dest.writeString(this.url);
        dest.writeString(this.name);
        dest.writeString(this.path);
        dest.writeInt(this.process);
    }

    public VirtureBgBean(Parcel in2) {
        this.option = in2.readInt();
        this.url = in2.readString();
        this.name = in2.readString();
        this.path = in2.readString();
        this.process = in2.readInt();
    }
}
