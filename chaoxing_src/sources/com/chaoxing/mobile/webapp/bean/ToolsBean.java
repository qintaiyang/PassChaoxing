package com.chaoxing.mobile.webapp.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.webapp.BottomTool;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ToolsBean implements Parcelable {
    public static final Parcelable.Creator<ToolsBean> CREATOR = new C22885a();
    private String enTitle;
    private List<BottomTool> subTools;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.bean.ToolsBean$a */
    public class C22885a implements Parcelable.Creator<ToolsBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ToolsBean createFromParcel(Parcel source) {
            return new ToolsBean(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ToolsBean[] newArray(int size) {
            return new ToolsBean[size];
        }
    }

    public ToolsBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ToolsBean(Parcel in2) {
        this.title = in2.readString();
        this.enTitle = in2.readString();
        this.subTools = in2.createTypedArrayList(BottomTool.CREATOR);
    }

    public String getEnTitle() {
        return this.enTitle;
    }

    public List<BottomTool> getSubTools() {
        return this.subTools;
    }

    public String getTitle() {
        return this.title;
    }

    public void setEnTitle(String enTitle) {
        this.enTitle = enTitle;
    }

    public void setSubTools(List<BottomTool> subTools) {
        this.subTools = subTools;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.title);
        dest.writeString(this.enTitle);
        dest.writeTypedList(this.subTools);
    }
}
