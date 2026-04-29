package com.chaoxing.mobile.webapp.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.webapp.RightConfig;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CourseBottomPanel implements Parcelable {
    public static final Parcelable.Creator<CourseBottomPanel> CREATOR = new C22882a();
    private String fid;
    private int isMirror;
    private RightConfig menuButton;
    private String mirrorConfig;
    private int show;
    private List<ToolsBean> tools;
    private String uploadConfig;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.bean.CourseBottomPanel$a */
    public class C22882a implements Parcelable.Creator<CourseBottomPanel> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CourseBottomPanel createFromParcel(Parcel in2) {
            return new CourseBottomPanel(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CourseBottomPanel[] newArray(int size) {
            return new CourseBottomPanel[size];
        }
    }

    public CourseBottomPanel() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CourseBottomPanel(Parcel in2) {
        this.show = in2.readInt();
        this.menuButton = (RightConfig) in2.readParcelable(RightConfig.class.getClassLoader());
        this.tools = in2.createTypedArrayList(ToolsBean.CREATOR);
        this.uploadConfig = in2.readString();
        this.isMirror = in2.readInt();
        this.fid = in2.readString();
        this.mirrorConfig = in2.readString();
    }

    public String getFid() {
        return this.fid;
    }

    public int getIsMirror() {
        return this.isMirror;
    }

    public RightConfig getMenuButton() {
        return this.menuButton;
    }

    public String getMirrorConfig() {
        return this.mirrorConfig;
    }

    public int getShow() {
        return this.show;
    }

    public List<ToolsBean> getTools() {
        return this.tools;
    }

    public String getUploadConfig() {
        return this.uploadConfig;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }

    public void setIsMirror(int isMirror) {
        this.isMirror = isMirror;
    }

    public void setMenuButton(RightConfig menuButton) {
        this.menuButton = menuButton;
    }

    public void setMirrorConfig(String mirrorConfig) {
        this.mirrorConfig = mirrorConfig;
    }

    public void setShow(int show) {
        this.show = show;
    }

    public void setTools(List<ToolsBean> tools) {
        this.tools = tools;
    }

    public void setUploadConfig(String uploadConfig) {
        this.uploadConfig = uploadConfig;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.show);
        dest.writeParcelable(this.menuButton, flags);
        dest.writeTypedList(this.tools);
        dest.writeString(this.uploadConfig);
        dest.writeInt(this.isMirror);
        dest.writeString(this.fid);
        dest.writeString(this.mirrorConfig);
    }
}
