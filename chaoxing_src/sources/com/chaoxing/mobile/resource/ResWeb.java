package com.chaoxing.mobile.resource;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.bean.SourceConfig;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResWeb implements Parcelable {
    public static final Parcelable.Creator<ResWeb> CREATOR = new C20917a();
    private String _source_;
    private List<String> imgs;
    private String resContent;
    private String resLogo;
    private String resTitle;
    private int resType;
    private String resUid;
    private String resUrl;
    private SourceConfig sourceConfig;
    private String summary;
    private int toolbarType;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ResType {
        TYPE_WEB_DEFAULT,
        TYPE_WEB_BOOK
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResWeb$a */
    public class C20917a implements Parcelable.Creator<ResWeb> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResWeb createFromParcel(Parcel source) {
            return new ResWeb(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResWeb[] newArray(int size) {
            return new ResWeb[size];
        }
    }

    public ResWeb() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ResWeb(Parcel in2) {
        this.toolbarType = in2.readInt();
        this.resTitle = in2.readString();
        this.resUrl = in2.readString();
        this.resUid = in2.readString();
        this.resLogo = in2.readString();
        this._source_ = in2.readString();
        this.sourceConfig = (SourceConfig) in2.readParcelable(SourceConfig.class.getClassLoader());
        this.summary = in2.readString();
        this.imgs = in2.createStringArrayList();
        this.resContent = in2.readString();
        this.resType = in2.readInt();
    }

    public static ResWeb parse(String json) {
        ResWeb resWeb = new ResWeb();
        try {
            JSONObject jSONObject = new JSONObject(json);
            int iOptInt = jSONObject.optInt("toolbarType");
            String strOptString = jSONObject.optString("resTitle");
            String strOptString2 = jSONObject.optString("resUrl");
            String strOptString3 = jSONObject.optString("resUid");
            String strOptString4 = jSONObject.optString("resLogo");
            String strOptString5 = jSONObject.optString("_source_");
            String strOptString6 = jSONObject.optString("summary");
            String strOptString7 = jSONObject.optString("resContent");
            int iOptInt2 = jSONObject.optInt("resType", 0);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("imgs");
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    arrayList.add((String) jSONArrayOptJSONArray.get(i11));
                }
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("sourceConfig");
            SourceConfig sourceConfig = new SourceConfig();
            if (jSONObjectOptJSONObject != null) {
                sourceConfig = (SourceConfig) C41243d.m166798a().m107935r(jSONObjectOptJSONObject.toString(), SourceConfig.class);
            }
            resWeb.setResContent(strOptString7);
            resWeb.setToolbarType(iOptInt);
            resWeb.setResTitle(strOptString);
            resWeb.setResUrl(strOptString2);
            resWeb.setResUid(strOptString3);
            resWeb.setResLogo(strOptString4);
            resWeb.set_source_(strOptString5);
            resWeb.setResType(iOptInt2);
            resWeb.setSummary(strOptString6);
            resWeb.setSourceConfig(sourceConfig);
            return resWeb;
        } catch (Exception e11) {
            e11.printStackTrace();
            return resWeb;
        }
    }

    public List<String> getImgs() {
        return this.imgs;
    }

    public String getResContent() {
        return this.resContent;
    }

    public String getResLogo() {
        return this.resLogo;
    }

    public String getResTitle() {
        return this.resTitle;
    }

    public int getResType() {
        return this.resType;
    }

    public String getResUid() {
        return this.resUid;
    }

    public String getResUrl() {
        return this.resUrl;
    }

    public SourceConfig getSourceConfig() {
        return this.sourceConfig;
    }

    public String getSummary() {
        return this.summary;
    }

    public int getToolbarType() {
        return this.toolbarType;
    }

    public String get_source_() {
        return this._source_;
    }

    public void setImgs(List<String> imgs) {
        this.imgs = imgs;
    }

    public void setResContent(String resContent) {
        this.resContent = resContent;
    }

    public void setResLogo(String resLogo) {
        this.resLogo = resLogo;
    }

    public void setResTitle(String resTitle) {
        this.resTitle = resTitle;
    }

    public void setResType(int resType) {
        this.resType = resType;
    }

    public void setResUid(String resUid) {
        this.resUid = resUid;
    }

    public void setResUrl(String resUrl) {
        this.resUrl = resUrl;
    }

    public void setSourceConfig(SourceConfig sourceConfig) {
        this.sourceConfig = sourceConfig;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public void setToolbarType(int toolbarType) {
        this.toolbarType = toolbarType;
    }

    public void set_source_(String _source_) {
        this._source_ = _source_;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.toolbarType);
        dest.writeString(this.resTitle);
        dest.writeString(this.resUrl);
        dest.writeString(this.resUid);
        dest.writeString(this.resLogo);
        dest.writeString(this._source_);
        dest.writeParcelable(this.sourceConfig, flags);
        dest.writeString(this.summary);
        dest.writeStringList(this.imgs);
        dest.writeString(this.resContent);
        dest.writeInt(this.resType);
    }
}
