package com.chaoxing.aicore.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.aicore.platform.robot.model.RobotRefSource;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiSearchTextResult implements Parcelable {
    public static final Parcelable.Creator<AiSearchTextResult> CREATOR = new C5743a();
    private String fieldId;
    private String icon;
    private int index;
    private List<RobotRefSource> refSourceList;
    private String site_name;
    private String title;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.data.AiSearchTextResult$a */
    public class C5743a implements Parcelable.Creator<AiSearchTextResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiSearchTextResult createFromParcel(Parcel in2) {
            return new AiSearchTextResult(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiSearchTextResult[] newArray(int size) {
            return new AiSearchTextResult[size];
        }
    }

    public AiSearchTextResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AiSearchTextResult(Parcel in2) {
        this.site_name = in2.readString();
        this.icon = in2.readString();
        this.index = in2.readInt();
        this.title = in2.readString();
        this.url = in2.readString();
        this.fieldId = in2.readString();
        this.refSourceList = in2.createTypedArrayList(RobotRefSource.CREATOR);
    }

    public String getFieldId() {
        return this.fieldId;
    }

    public String getIcon() {
        return this.icon;
    }

    public int getIndex() {
        return this.index;
    }

    public List<RobotRefSource> getRefSourceList() {
        return this.refSourceList;
    }

    public String getSite_name() {
        return this.site_name;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUrl() {
        return this.url;
    }

    public void setFieldId(String fieldId) {
        this.fieldId = fieldId;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public void setRefSourceList(List<RobotRefSource> refSourceList) {
        this.refSourceList = refSourceList;
    }

    public void setSite_name(String site_name) {
        this.site_name = site_name;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.site_name);
        dest.writeString(this.icon);
        dest.writeInt(this.index);
        dest.writeString(this.title);
        dest.writeString(this.url);
        dest.writeString(this.fieldId);
        dest.writeTypedList(this.refSourceList);
    }
}
