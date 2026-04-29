package com.chaoxing.mobile.study.home.mainpage.bean;

import android.os.Parcel;
import android.os.Parcelable;
import ax.C2815a;
import com.chaoxing.mobile.resource.Resource;
import ie.C33960f;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ColumnData implements Parcelable {
    public static final Parcelable.Creator<ColumnData> CREATOR = new C22237a();
    public static int STATUS_NO = 0;
    public static int STATUS_YES = 1;
    private transient Resource cResource;
    private int columnId;

    /* renamed from: id */
    private int f81994id;
    private ColumnInfo info;
    private String sourceData;
    private int status;
    private TagInfo tagInfo;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.bean.ColumnData$a */
    public class C22237a implements Parcelable.Creator<ColumnData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ColumnData createFromParcel(Parcel in2) {
            return new ColumnData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ColumnData[] newArray(int size) {
            return new ColumnData[size];
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.bean.ColumnData$b */
    public class C22238b extends C2815a<Resource> {
        public C22238b() {
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getColumnId() {
        return this.columnId;
    }

    public int getId() {
        return this.f81994id;
    }

    public ColumnInfo getInfo() {
        return this.info;
    }

    public Resource getResource() {
        if (this.cResource == null && C33960f.m137137m(this.sourceData)) {
            try {
                this.cResource = (Resource) C41243d.m166798a().m107936s(this.sourceData, new C22238b().m2969g());
            } catch (Exception unused) {
            }
        }
        return this.cResource;
    }

    public String getSourceData() {
        return this.sourceData;
    }

    public int getStatus() {
        return this.status;
    }

    public TagInfo getTagInfo() {
        return this.tagInfo;
    }

    public String getUrl() {
        return this.url;
    }

    public void setColumnId(int columnId) {
        this.columnId = columnId;
    }

    public void setId(int id2) {
        this.f81994id = id2;
    }

    public void setInfo(ColumnInfo info) {
        this.info = info;
    }

    public void setSourceData(String sourceData) {
        this.sourceData = sourceData;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setTagInfo(TagInfo tagInfo) {
        this.tagInfo = tagInfo;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.columnId);
        dest.writeInt(this.f81994id);
        dest.writeString(this.sourceData);
        dest.writeString(this.url);
        dest.writeParcelable(this.info, flags);
        dest.writeInt(this.status);
        dest.writeParcelable(this.tagInfo, flags);
    }

    public ColumnData(Parcel in2) {
        this.status = 0;
        this.columnId = in2.readInt();
        this.f81994id = in2.readInt();
        this.sourceData = in2.readString();
        this.url = in2.readString();
        this.info = (ColumnInfo) in2.readParcelable(ColumnInfo.class.getClassLoader());
        this.status = in2.readInt();
        this.tagInfo = (TagInfo) in2.readParcelable(TagInfo.class.getClassLoader());
    }
}
