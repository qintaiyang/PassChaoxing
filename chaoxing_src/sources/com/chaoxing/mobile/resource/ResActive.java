package com.chaoxing.mobile.resource;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResActive implements Parcelable {
    public static final Parcelable.Creator<ResActive> CREATOR = new C20833a();
    private String host;

    /* renamed from: id */
    private String f76501id;
    private String resContent;
    private String resLogo;
    private String resUrl;
    private String summary;
    private String time;
    private String title;
    private int toolbarType;
    private String type;
    private int useClientTool;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResActive$a */
    public class C20833a implements Parcelable.Creator<ResActive> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResActive createFromParcel(Parcel in2) {
            return new ResActive(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResActive[] newArray(int size) {
            return new ResActive[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getHost() {
        return this.host;
    }

    public String getId() {
        return this.f76501id;
    }

    public String getResContent() {
        return this.resContent;
    }

    public String getResLogo() {
        return this.resLogo;
    }

    public String getResUrl() {
        return this.resUrl;
    }

    public String getSummary() {
        return this.summary;
    }

    public String getTime() {
        return this.time;
    }

    public String getTitle() {
        return this.title;
    }

    public int getToolbarType() {
        return this.toolbarType;
    }

    public String getType() {
        return this.type;
    }

    public int getUseClientTool() {
        return this.useClientTool;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public void setId(String id2) {
        this.f76501id = id2;
    }

    public void setResContent(String resContent) {
        this.resContent = resContent;
    }

    public void setResLogo(String resLogo) {
        this.resLogo = resLogo;
    }

    public void setResUrl(String resUrl) {
        this.resUrl = resUrl;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setToolbarType(int toolbarType) {
        this.toolbarType = toolbarType;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setUseClientTool(int useClientTool) {
        this.useClientTool = useClientTool;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f76501id);
        dest.writeString(this.summary);
        dest.writeString(this.resUrl);
        dest.writeString(this.resContent);
        dest.writeString(this.resLogo);
        dest.writeString(this.host);
        dest.writeString(this.time);
        dest.writeInt(this.useClientTool);
        dest.writeString(this.title);
        dest.writeString(this.type);
        dest.writeInt(this.toolbarType);
    }

    public ResActive(Parcel in2) {
        this.f76501id = in2.readString();
        this.summary = in2.readString();
        this.resUrl = in2.readString();
        this.resContent = in2.readString();
        this.resLogo = in2.readString();
        this.host = in2.readString();
        this.time = in2.readString();
        this.useClientTool = in2.readInt();
        this.title = in2.readString();
        this.type = in2.readString();
        this.toolbarType = in2.readInt();
    }
}
