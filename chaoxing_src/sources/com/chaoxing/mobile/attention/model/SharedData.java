package com.chaoxing.mobile.attention.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.resource.Resource;
import com.fanzhou.util.C26117w;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SharedData implements Parcelable {
    public static final Parcelable.Creator<SharedData> CREATOR = new C8479a();
    private String actionStr;
    private String bookuid;
    private String cover;
    private String extraInfo;
    private long insertTime;
    private String interfdetailurl;
    private int puid;
    private transient Resource resource;
    private String schoolname;
    private int source;
    private String timeStr;
    private String title;
    private int type;
    private int uid;
    private String uname;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attention.model.SharedData$a */
    public class C8479a implements Parcelable.Creator<SharedData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SharedData createFromParcel(Parcel in2) {
            return new SharedData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SharedData[] newArray(int size) {
            return new SharedData[size];
        }
    }

    public SharedData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SharedData(Parcel in2) {
        this.actionStr = in2.readString();
        this.cover = in2.readString();
        this.interfdetailurl = in2.readString();
        this.schoolname = in2.readString();
        this.timeStr = in2.readString();
        this.insertTime = in2.readLong();
        this.title = in2.readString();
        this.type = in2.readInt();
        this.uid = in2.readInt();
        this.puid = in2.readInt();
        this.uname = in2.readString();
        this.source = in2.readInt();
        this.bookuid = in2.readString();
        this.extraInfo = in2.readString();
    }

    public String getActionStr() {
        return this.actionStr;
    }

    public String getBookuid() {
        return this.bookuid;
    }

    public String getCover() {
        return this.cover;
    }

    public String getExtraInfo() {
        return this.extraInfo;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public String getInterfdetailurl() {
        return this.interfdetailurl;
    }

    public int getPuid() {
        return this.puid;
    }

    public Resource getResource() {
        if (!C26117w.m106852d(getType() + "", "100000004") && this.resource == null && !C26117w.m106865q(getExtraInfo())) {
            this.resource = (Resource) C41243d.m166798a().m107935r(getExtraInfo(), Resource.class);
        }
        return this.resource;
    }

    public String getSchoolname() {
        return this.schoolname;
    }

    public int getSource() {
        return this.source;
    }

    public String getTimeStr() {
        return this.timeStr;
    }

    public String getTitle() {
        return this.title;
    }

    public int getType() {
        return this.type;
    }

    public int getUid() {
        return this.uid;
    }

    public String getUname() {
        return this.uname;
    }

    public void setActionStr(String actionStr) {
        this.actionStr = actionStr;
    }

    public void setBookuid(String bookuid) {
        this.bookuid = bookuid;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public void setExtraInfo(String extraInfo) {
        this.extraInfo = extraInfo;
        setResource(null);
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
    }

    public void setInterfdetailurl(String interfdetailurl) {
        this.interfdetailurl = interfdetailurl;
    }

    public void setPuid(int puid) {
        this.puid = puid;
    }

    public void setResource(Resource resource) {
        this.resource = resource;
    }

    public void setSchoolname(String schoolname) {
        this.schoolname = schoolname;
    }

    public void setSource(int source) {
        this.source = source;
    }

    public void setTimeStr(String timeStr) {
        this.timeStr = timeStr;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public void setUname(String uname) {
        this.uname = uname;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.actionStr);
        dest.writeString(this.cover);
        dest.writeString(this.interfdetailurl);
        dest.writeString(this.schoolname);
        dest.writeString(this.timeStr);
        dest.writeLong(this.insertTime);
        dest.writeString(this.title);
        dest.writeInt(this.type);
        dest.writeInt(this.uid);
        dest.writeInt(this.puid);
        dest.writeString(this.uname);
        dest.writeInt(this.source);
        dest.writeString(this.bookuid);
        dest.writeString(this.extraInfo);
    }
}
