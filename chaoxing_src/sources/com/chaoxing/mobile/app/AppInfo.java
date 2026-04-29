package com.chaoxing.mobile.app;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.IResourceInfo;
import com.chaoxing.mobile.resource.WfwUnitConfig;
import com.fanzhou.util.C26117w;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AppInfo implements IResourceInfo, Parcelable {
    public static final int AVAILABLE_NOT = 0;
    public static final int AVAILABLE_OPEN = 1;
    public static final int AVAILABLE_OPEN_IN_LIST = 12;
    public static final int AVAILABLE_OPEN_WITH_MSG = 2;
    public static final Parcelable.Creator<AppInfo> CREATOR = new C8261a();
    private String accountKey;
    private String aid;
    private String appId;
    private String author;
    private int available;
    private String cataId;
    private String description;
    private int focus;

    /* renamed from: id */
    private String f26979id;
    private boolean isAdded;
    private String jsonStr;
    private int level;
    private int loginId;
    private String loginUrl;
    private String logoUrl;
    private String msg;
    private String name;
    private int needLogin;
    private int order;
    private String otherConfig;
    private transient C8262b otherConfigs;
    private String owner;
    private String properties;
    private int resourceType;
    private long subCount;
    private String unit;
    private String unitId;
    private long updateTime;
    private String url;
    private String usable;
    private int useClientTool;
    private WfwUnitConfig wfwUnitConfig;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.app.AppInfo$a */
    public class C8261a implements Parcelable.Creator<AppInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AppInfo createFromParcel(Parcel source) {
            return new AppInfo(source, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AppInfo[] newArray(int size) {
            return new AppInfo[size];
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.app.AppInfo$b */
    public class C8262b {

        /* renamed from: a */
        public String f26980a;

        public C8262b() {
        }

        /* renamed from: a */
        public String m31654a() {
            return this.f26980a;
        }

        /* renamed from: b */
        public void m31655b(String puid) {
            this.f26980a = puid;
        }
    }

    public /* synthetic */ AppInfo(Parcel parcel, C8261a c8261a) {
        this(parcel);
    }

    private boolean stringEqual(String str1, String str2) {
        if (str1 == null || str2 == null || !str1.equals(str2)) {
            return str1 == null && str2 == null;
        }
        return true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o11) {
        if (o11 == null) {
            return false;
        }
        AppInfo appInfo = (AppInfo) o11;
        return stringEqual(this.f26979id, appInfo.f26979id) && stringEqual(this.aid, appInfo.aid) && stringEqual(this.cataId, appInfo.cataId) && stringEqual(this.name, appInfo.name) && stringEqual(this.url, appInfo.url) && stringEqual(this.logoUrl, appInfo.logoUrl) && this.available == appInfo.available && stringEqual(this.loginUrl, appInfo.loginUrl) && this.needLogin == appInfo.needLogin && this.useClientTool == appInfo.useClientTool && stringEqual(this.msg, appInfo.msg) && stringEqual(this.usable, appInfo.usable);
    }

    public AppInfo() {
    }

    @Override // com.chaoxing.mobile.IResourceInfo
    public boolean canCancelSub() {
        return this.focus == 0;
    }

    public String getAccountKey() {
        return this.accountKey;
    }

    public String getAid() {
        return this.aid;
    }

    public String getAppId() {
        return this.appId;
    }

    public String getAuthor() {
        return this.author;
    }

    public int getAvailable() {
        return this.available;
    }

    public String getCataId() {
        return this.cataId;
    }

    public String getDescription() {
        return this.description;
    }

    public int getFocus() {
        return this.focus;
    }

    public String getId() {
        return this.f26979id;
    }

    public String getJsonStr() {
        return this.jsonStr;
    }

    public int getLevel() {
        return this.level;
    }

    public int getLoginId() {
        return this.loginId;
    }

    public String getLoginUrl() {
        return this.loginUrl;
    }

    public String getLogoUrl() {
        return this.logoUrl;
    }

    public String getMsg() {
        return this.msg;
    }

    public String getName() {
        return this.name;
    }

    public int getNeedLogin() {
        return this.needLogin;
    }

    public int getOrder() {
        return this.order;
    }

    public String getOtherConfig() {
        return this.otherConfig;
    }

    public C8262b getOtherConfigs() {
        if (this.otherConfigs == null && !C26117w.m106865q(this.otherConfig)) {
            this.otherConfigs = new C8262b();
            try {
                this.otherConfigs.m31655b(new JSONObject(this.otherConfig).optString("authorPuid"));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return this.otherConfigs;
    }

    public String getOwner() {
        return this.owner;
    }

    public String getProperties() {
        return this.properties;
    }

    public int getResourceType() {
        return this.resourceType;
    }

    public long getSubCount() {
        return this.subCount;
    }

    public String getUnit() {
        return this.unit;
    }

    public String getUnitId() {
        return this.unitId;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public String getUrl() {
        return this.url;
    }

    public String getUsable() {
        return this.usable;
    }

    public int getUseClientTool() {
        return this.useClientTool;
    }

    public WfwUnitConfig getWfwUnitConfig() {
        return this.wfwUnitConfig;
    }

    public boolean isAdded() {
        return this.isAdded;
    }

    @Override // com.chaoxing.mobile.IResourceInfo
    public int myResourceType() {
        return this.resourceType;
    }

    @Override // com.chaoxing.mobile.IResourceInfo
    public String mySiteId() {
        return this.appId;
    }

    public void setAccountKey(String accountKey) {
        this.accountKey = accountKey;
    }

    public void setAdded(boolean isAdded) {
        this.isAdded = isAdded;
    }

    public void setAid(String aid) {
        this.aid = aid;
    }

    public void setAppId(String appId) {
        this.appId = appId;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setAvailable(int available) {
        this.available = available;
    }

    public void setCataId(String cataId) {
        this.cataId = cataId;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setFocus(int focus) {
        this.focus = focus;
    }

    public void setId(String id2) {
        this.f26979id = id2;
    }

    public void setJsonStr(String jsonStr) {
        this.jsonStr = jsonStr;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public void setLoginId(int loginId) {
        this.loginId = loginId;
    }

    public void setLoginUrl(String loginUrl) {
        this.loginUrl = loginUrl;
    }

    public void setLogoUrl(String logoUrl) {
        this.logoUrl = logoUrl;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNeedLogin(int needLogin) {
        this.needLogin = needLogin;
    }

    public void setOrder(int order) {
        this.order = order;
    }

    public void setOtherConfig(String otherConfig) {
        this.otherConfig = otherConfig;
        setOtherConfigs(null);
    }

    public void setOtherConfigs(C8262b configs) {
        this.otherConfigs = configs;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public void setProperties(String properties) {
        this.properties = properties;
    }

    public void setResourceType(int resourceType) {
        this.resourceType = resourceType;
    }

    public void setSubCount(long subCount) {
        this.subCount = subCount;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public void setUnitId(String unitId) {
        this.unitId = unitId;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setUsable(String usable) {
        this.usable = usable;
    }

    public void setUseClientTool(int useClientTool) {
        this.useClientTool = useClientTool;
    }

    public void setWfwUnitConfig(WfwUnitConfig wfwUnitConfig) {
        this.wfwUnitConfig = wfwUnitConfig;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.aid);
        parcel.writeString(this.appId);
        parcel.writeString(this.f26979id);
        parcel.writeString(this.name);
        parcel.writeString(this.cataId);
        parcel.writeString(this.description);
        parcel.writeString(this.logoUrl);
        parcel.writeString(this.url);
        parcel.writeString(this.loginUrl);
        parcel.writeString(this.properties);
        parcel.writeString(this.msg);
        parcel.writeString(this.accountKey);
        parcel.writeInt(this.loginId);
        parcel.writeInt(this.available);
        parcel.writeInt(this.needLogin);
        parcel.writeInt(this.focus);
        parcel.writeInt(this.useClientTool);
        parcel.writeInt(this.order);
        parcel.writeString(this.usable);
        parcel.writeByte(this.isAdded ? (byte) 1 : (byte) 0);
        parcel.writeString(this.owner);
        parcel.writeString(this.unitId);
        parcel.writeInt(this.resourceType);
        parcel.writeString(this.otherConfig);
        parcel.writeLong(this.updateTime);
        parcel.writeString(this.jsonStr);
        parcel.writeString(this.author);
        parcel.writeString(this.unit);
        parcel.writeInt(this.level);
        parcel.writeParcelable(this.wfwUnitConfig, i11);
        parcel.writeLong(this.subCount);
    }

    private AppInfo(Parcel in2) {
        this.aid = in2.readString();
        this.appId = in2.readString();
        this.f26979id = in2.readString();
        this.name = in2.readString();
        this.cataId = in2.readString();
        this.description = in2.readString();
        this.logoUrl = in2.readString();
        this.url = in2.readString();
        this.loginUrl = in2.readString();
        this.properties = in2.readString();
        this.msg = in2.readString();
        this.accountKey = in2.readString();
        this.loginId = in2.readInt();
        this.available = in2.readInt();
        this.needLogin = in2.readInt();
        this.focus = in2.readInt();
        this.useClientTool = in2.readInt();
        this.order = in2.readInt();
        this.usable = in2.readString();
        this.isAdded = in2.readByte() != 0;
        this.owner = in2.readString();
        this.unitId = in2.readString();
        this.resourceType = in2.readInt();
        this.otherConfig = in2.readString();
        this.updateTime = in2.readLong();
        this.jsonStr = in2.readString();
        this.author = in2.readString();
        this.unit = in2.readString();
        this.level = in2.readInt();
        this.wfwUnitConfig = (WfwUnitConfig) in2.readParcelable(WfwUnitConfig.class.getClassLoader());
        this.subCount = in2.readLong();
    }
}
