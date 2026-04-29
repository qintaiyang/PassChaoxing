package com.chaoxing.mobile.resource;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.android.log.C6335d;
import com.fanzhou.util.C26117w;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class Resource implements Parcelable {
    public static final Parcelable.Creator<Resource> CREATOR = new C20919a();
    private transient int _flag;
    private transient Map<String, String> analysisMap;
    private String cataName;
    private String cataid;
    private long cfid;
    private String content;
    private transient Object contents;
    private String courseId;
    private String coverImg;
    private String dataId;
    private String dataName;
    private String extInfo;
    private boolean favoriteStatus;
    private int forbidDownload;

    /* renamed from: id */
    private String f76780id;
    private String img;
    private String key;
    private int order;
    private double orderId;
    private String owner;
    private transient Resource parent;
    private String personId;
    private String pid;
    private int praiseCnt;
    private transient String referer;
    private String rid;
    private int showInHp;
    private transient int sourceFrom;
    private String sourceLogo;
    private int sourceType;
    private int speTop;
    private int status;
    private transient List<Resource> subResource;
    private int subscriberCnt;
    private String subtitle;
    private transient int tag;
    private String title;

    /* renamed from: top, reason: collision with root package name */
    private int f152693top;
    private int topsign;
    private String unitId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.Resource$a */
    public class C20919a implements Parcelable.Creator<Resource> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Resource createFromParcel(Parcel source) {
            return new Resource(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Resource[] newArray(int size) {
            return new Resource[size];
        }
    }

    public Resource() {
        this.analysisMap = new HashMap();
        this.cfid = -1L;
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
            Resource resource = (Resource) o11;
            if (this.topsign != resource.topsign || this.cfid != resource.cfid) {
                return false;
            }
            String str = this.cataid;
            if (str == null ? resource.cataid != null : !str.equals(resource.cataid)) {
                return false;
            }
            String str2 = this.cataName;
            if (str2 == null ? resource.cataName != null : !str2.equals(resource.cataName)) {
                return false;
            }
            String str3 = this.key;
            if (str3 == null ? resource.key != null : !str3.equals(resource.key)) {
                return false;
            }
            String str4 = this.content;
            String str5 = resource.content;
            if (str4 == null ? str5 == null : str4.equals(str5)) {
                return true;
            }
        }
        return false;
    }

    public void setContent(String content) {
        this.contents = null;
        this.content = content;
    }

    public Map<String, String> getAnalysisMap() {
        return this.analysisMap;
    }

    public String getCataName() {
        return this.cataName;
    }

    public String getCataid() {
        return this.cataid;
    }

    public long getCfid() {
        return this.cfid;
    }

    public String getContent() {
        return this.content;
    }

    public Object getContents() {
        if (this.contents == null) {
            this.contents = C40307a.m163726t().mo63341a(this);
        }
        return this.contents;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public String getCoverImg() {
        return this.coverImg;
    }

    public String getDataId() {
        return this.dataId;
    }

    public String getDataName() {
        return this.dataName;
    }

    public String getExtInfo() {
        return this.extInfo;
    }

    public int getForbidDownload() {
        return this.forbidDownload;
    }

    public String getId() {
        return this.f76780id;
    }

    public String getImg() {
        return this.img;
    }

    public String getKey() {
        return this.key;
    }

    public int getOrder() {
        return this.order;
    }

    public double getOrderId() {
        return this.orderId;
    }

    public String getOwner() {
        return this.owner;
    }

    public Resource getParent() {
        return this.parent;
    }

    public String getPersonId() {
        return this.personId;
    }

    public String getPid() {
        return this.pid;
    }

    public int getPraiseCnt() {
        return this.praiseCnt;
    }

    public String getReferer() {
        return this.referer;
    }

    public String getRid() {
        return this.rid;
    }

    public int getShowInHp() {
        return this.showInHp;
    }

    public int getSourceFrom() {
        return this.sourceFrom;
    }

    public String getSourceLogo() {
        return this.sourceLogo;
    }

    public int getSourceType() {
        return this.sourceType;
    }

    public int getSpeTop() {
        return this.speTop;
    }

    public int getStatus() {
        return this.status;
    }

    public List<Resource> getSubResource() {
        return this.subResource;
    }

    public int getSubscriberCnt() {
        return this.subscriberCnt;
    }

    public String getSubtitle() {
        return this.subtitle;
    }

    public int getTag() {
        return this.tag;
    }

    public String getTitle() {
        return this.title;
    }

    public int getTop() {
        return this.f152693top;
    }

    public int getTopsign() {
        return this.topsign;
    }

    public String getUnitId() {
        return this.unitId;
    }

    public int get_flag() {
        return this._flag;
    }

    public int hashCode() {
        String str = this.cataid;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.cataName;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.key;
        int iHashCode3 = (((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.topsign) * 31;
        String str4 = this.content;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        long j11 = this.cfid;
        return iHashCode4 + ((int) (j11 ^ (j11 >>> 32)));
    }

    public boolean isFavoriteStatus() {
        return this.favoriteStatus;
    }

    public void setAnalysisMap(Map<String, String> analysisMap) {
        this.analysisMap = analysisMap;
    }

    public void setCataName(String cataName) {
        this.cataName = cataName;
    }

    public void setCataid(String cataid) {
        this.cataid = cataid;
    }

    public void setCfid(long cfid) {
        this.cfid = cfid;
    }

    public void setContents(Object contents) {
        this.contents = contents;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public void setCoverImg(String coverImg) {
        this.coverImg = coverImg;
    }

    public void setDataId(String dataId) {
        this.dataId = dataId;
    }

    public void setDataName(String dataName) {
        this.dataName = dataName;
    }

    public void setExtInfo(String extInfo) {
        this.extInfo = extInfo;
    }

    public void setFavoriteStatus(boolean favoriteStatus) {
        this.favoriteStatus = favoriteStatus;
    }

    public void setForbidDownload(int forbidDownload) {
        this.forbidDownload = forbidDownload;
    }

    public void setId(String id2) {
        this.f76780id = id2;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public void setOrder(int order) {
        this.order = order;
    }

    public void setOrderId(double orderId) {
        this.orderId = orderId;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public void setParent(Resource parent) {
        this.parent = parent;
    }

    public void setPersonId(String personId) {
        this.personId = personId;
    }

    public void setPid(String pid) {
        this.pid = pid;
    }

    public void setPraiseCnt(int praiseCnt) {
        this.praiseCnt = praiseCnt;
    }

    public void setReferer(String referer) {
        this.referer = referer;
    }

    public void setRid(String rid) {
        this.rid = rid;
    }

    public void setShowInHp(int showInHp) {
        this.showInHp = showInHp;
    }

    public void setSourceFrom(int sourceFrom) {
        this.sourceFrom = sourceFrom;
    }

    public void setSourceLogo(String sourceLogo) {
        this.sourceLogo = sourceLogo;
    }

    public void setSourceType(int sourceType) {
        this.sourceType = sourceType;
    }

    public void setSpeTop(int speTop) {
        this.speTop = speTop;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setSubResource(List<Resource> subResource) {
        this.subResource = subResource;
    }

    public void setSubscriberCnt(int subscriberCnt) {
        this.subscriberCnt = subscriberCnt;
    }

    public void setSubtitle(String subtitle) {
        this.subtitle = subtitle;
    }

    public void setTag(int tag) {
        this.tag = tag;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setTop(int top2) {
        this.f152693top = top2;
    }

    public void setTopsign(int topsign) {
        this.topsign = topsign;
    }

    public void setUnitId(String unitId) {
        this.unitId = unitId;
    }

    public void set_flag(int _flag) {
        this._flag = _flag;
    }

    public String toString() {
        if (!C26117w.m106867s(this.content) && !C26117w.m106867s(this.cataid)) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("cataid", this.cataid);
                return jSONObject.toString();
            } catch (Exception e11) {
                C6335d.m22919d().mo22908e("Resource", (String) null, e11);
            }
        }
        return null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.cataid);
        parcel.writeString(this.cataName);
        parcel.writeString(this.key);
        parcel.writeInt(this.topsign);
        parcel.writeString(this.content);
        parcel.writeString(this.owner);
        parcel.writeString(this.unitId);
        parcel.writeLong(this.cfid);
        parcel.writeInt(this.subscriberCnt);
        parcel.writeInt(this.praiseCnt);
        parcel.writeString(this.f76780id);
        parcel.writeInt(this.order);
        parcel.writeInt(this.status);
        parcel.writeString(this.dataId);
        parcel.writeDouble(this.orderId);
        parcel.writeString(this.dataName);
        parcel.writeByte(this.favoriteStatus ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.forbidDownload);
        parcel.writeString(this.personId);
        parcel.writeString(this.coverImg);
        parcel.writeString(this.courseId);
        parcel.writeString(this.rid);
        parcel.writeInt(this.showInHp);
        parcel.writeInt(this.speTop);
        parcel.writeInt(this.sourceType);
        parcel.writeString(this.sourceLogo);
        parcel.writeInt(this.f152693top);
        parcel.writeString(this.extInfo);
        parcel.writeString(this.pid);
        parcel.writeString(this.title);
        parcel.writeString(this.subtitle);
        parcel.writeString(this.img);
    }

    public void readFromParcel(Parcel source) {
        boolean z11;
        this.cataid = source.readString();
        this.cataName = source.readString();
        this.key = source.readString();
        this.topsign = source.readInt();
        this.content = source.readString();
        this.owner = source.readString();
        this.unitId = source.readString();
        this.cfid = source.readLong();
        this.subscriberCnt = source.readInt();
        this.praiseCnt = source.readInt();
        this.f76780id = source.readString();
        this.order = source.readInt();
        this.status = source.readInt();
        this.dataId = source.readString();
        this.orderId = source.readDouble();
        this.dataName = source.readString();
        if (source.readByte() != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.favoriteStatus = z11;
        this.forbidDownload = source.readInt();
        this.personId = source.readString();
        this.showInHp = source.readInt();
        this.sourceType = source.readInt();
        this.speTop = source.readInt();
        this.sourceLogo = source.readString();
        this.f152693top = source.readInt();
        this.extInfo = source.readString();
        this.pid = source.readString();
        this.title = source.readString();
        this.subtitle = source.readString();
        this.img = source.readString();
    }

    public Resource(Parcel in2) {
        this.analysisMap = new HashMap();
        this.cfid = -1L;
        this.cataid = in2.readString();
        this.cataName = in2.readString();
        this.key = in2.readString();
        this.topsign = in2.readInt();
        this.content = in2.readString();
        this.owner = in2.readString();
        this.unitId = in2.readString();
        this.cfid = in2.readLong();
        this.subscriberCnt = in2.readInt();
        this.praiseCnt = in2.readInt();
        this.f76780id = in2.readString();
        this.order = in2.readInt();
        this.status = in2.readInt();
        this.dataId = in2.readString();
        this.orderId = in2.readDouble();
        this.dataName = in2.readString();
        this.favoriteStatus = in2.readByte() != 0;
        this.forbidDownload = in2.readInt();
        this.personId = in2.readString();
        this.coverImg = in2.readString();
        this.courseId = in2.readString();
        this.rid = in2.readString();
        this.showInHp = in2.readInt();
        this.sourceType = in2.readInt();
        this.sourceLogo = in2.readString();
        this.f152693top = in2.readInt();
        this.extInfo = in2.readString();
        this.pid = in2.readString();
        this.title = in2.readString();
        this.subtitle = in2.readString();
        this.img = in2.readString();
    }
}
