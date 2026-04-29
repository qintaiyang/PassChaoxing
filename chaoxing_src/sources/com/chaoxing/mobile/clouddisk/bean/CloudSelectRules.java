package com.chaoxing.mobile.clouddisk.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.library.data.C8160b;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudSelectRules extends C8160b implements Parcelable {
    public static final Parcelable.Creator<CloudSelectRules> CREATOR = new C10318a();
    private int addRec;
    private int aspectX;
    private int aspectY;
    private int chooseResource;
    private int chooseSuKe;
    private int containZTChapter;
    private int cutImage;
    private String fid;
    private String filterType;
    private int folderEnable;
    private int isMirror;
    private String mirrorConfig;
    private int needOriginalData;
    private boolean resourceFolderSelectable;
    private int selectDataMode;
    private List<String> subscribeCloudSupportExp;
    private List<String> subscribeSupportExp;
    private List<String> supportExp;
    public boolean supportFitScreenWidth;
    private int titleClickAble;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.CloudSelectRules$a */
    public class C10318a implements Parcelable.Creator<CloudSelectRules> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CloudSelectRules createFromParcel(Parcel in2) {
            return new CloudSelectRules(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CloudSelectRules[] newArray(int size) {
            return new CloudSelectRules[size];
        }
    }

    public CloudSelectRules() {
        this.addRec = 0;
        this.chooseResource = 1;
        this.supportFitScreenWidth = true;
        this.selectDataMode = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAddRec() {
        return this.addRec;
    }

    public int getAspectX() {
        return this.aspectX;
    }

    public int getAspectY() {
        return this.aspectY;
    }

    public int getChooseResource() {
        return this.chooseResource;
    }

    public int getChooseSuKe() {
        return this.chooseSuKe;
    }

    public int getContainZTChapter() {
        return this.containZTChapter;
    }

    public int getCutImage() {
        return this.cutImage;
    }

    public String getFid() {
        return this.fid;
    }

    public String getFilterType() {
        return this.filterType;
    }

    public int getFolderEnable() {
        return this.folderEnable;
    }

    public int getIsMirror() {
        return this.isMirror;
    }

    public String getMirrorConfig() {
        return this.mirrorConfig;
    }

    public int getNeedOriginalData() {
        return this.needOriginalData;
    }

    public int getSelectDataMode() {
        return this.selectDataMode;
    }

    public List<String> getSubscribeCloudSupportExp() {
        return this.subscribeCloudSupportExp;
    }

    public List<String> getSubscribeSupportExp() {
        return this.subscribeSupportExp;
    }

    public List<String> getSupportExp() {
        return this.supportExp;
    }

    public int getTitleClickAble() {
        return this.titleClickAble;
    }

    public boolean isResourceFolderSelectable() {
        return this.resourceFolderSelectable;
    }

    public boolean isSupportFitScreenWidth() {
        return this.supportFitScreenWidth;
    }

    public void setAddRec(int addRec) {
        this.addRec = addRec;
    }

    public void setAspectX(int aspectX) {
        this.aspectX = aspectX;
    }

    public void setAspectY(int aspectY) {
        this.aspectY = aspectY;
    }

    public void setChooseResource(int chooseResource) {
        this.chooseResource = chooseResource;
    }

    public void setChooseSuKe(int chooseSuKe) {
        this.chooseSuKe = chooseSuKe;
    }

    public void setContainZTChapter(int containZTChapter) {
        this.containZTChapter = containZTChapter;
    }

    public void setCutImage(int cutImage) {
        this.cutImage = cutImage;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }

    public void setFilterType(String filterType) {
        this.filterType = filterType;
    }

    public void setFolderEnable(int folderEnable) {
        this.folderEnable = folderEnable;
    }

    public void setIsMirror(int isMirror) {
        this.isMirror = isMirror;
    }

    public void setMirrorConfig(String mirrorConfig) {
        this.mirrorConfig = mirrorConfig;
    }

    public void setNeedOriginalData(int needOriginalData) {
        this.needOriginalData = needOriginalData;
    }

    public void setResourceFolderSelectable(boolean resourceFolderSelectable) {
        this.resourceFolderSelectable = resourceFolderSelectable;
    }

    public void setSelectDataMode(int selectDataMode) {
        this.selectDataMode = selectDataMode;
    }

    public void setSubscribeCloudSupportExp(List<String> subscribeCloudSupportExp) {
        this.subscribeCloudSupportExp = subscribeCloudSupportExp;
    }

    public void setSubscribeSupportExp(List<String> subscribeSupportExp) {
        this.subscribeSupportExp = subscribeSupportExp;
    }

    public void setSupportExp(List<String> supportExp) {
        this.supportExp = supportExp;
    }

    public void setSupportFitScreenWidth(boolean supportFitScreenWidth) {
        this.supportFitScreenWidth = supportFitScreenWidth;
    }

    public void setTitleClickAble(int titleClickAble) {
        this.titleClickAble = titleClickAble;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeStringList(this.supportExp);
        parcel.writeStringList(this.subscribeSupportExp);
        parcel.writeByte(this.resourceFolderSelectable ? (byte) 1 : (byte) 0);
        parcel.writeStringList(this.subscribeCloudSupportExp);
        parcel.writeInt(this.addRec);
        parcel.writeInt(this.folderEnable);
        parcel.writeInt(this.titleClickAble);
        parcel.writeInt(this.chooseResource);
        parcel.writeInt(this.containZTChapter);
        parcel.writeInt(this.chooseSuKe);
        parcel.writeInt(this.needOriginalData);
        parcel.writeString(this.filterType);
        parcel.writeInt(this.cutImage);
        parcel.writeInt(this.aspectX);
        parcel.writeInt(this.aspectY);
        parcel.writeByte(this.supportFitScreenWidth ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.selectDataMode);
        parcel.writeInt(this.isMirror);
        parcel.writeString(this.fid);
        parcel.writeString(this.mirrorConfig);
    }

    public CloudSelectRules(Parcel in2) {
        this.addRec = 0;
        this.chooseResource = 1;
        this.supportFitScreenWidth = true;
        this.selectDataMode = 0;
        this.supportExp = in2.createStringArrayList();
        this.subscribeSupportExp = in2.createStringArrayList();
        this.resourceFolderSelectable = in2.readByte() != 0;
        this.subscribeCloudSupportExp = in2.createStringArrayList();
        this.addRec = in2.readInt();
        this.folderEnable = in2.readInt();
        this.titleClickAble = in2.readInt();
        this.chooseResource = in2.readInt();
        this.containZTChapter = in2.readInt();
        this.chooseSuKe = in2.readInt();
        this.needOriginalData = in2.readInt();
        this.filterType = in2.readString();
        this.cutImage = in2.readInt();
        this.aspectX = in2.readInt();
        this.aspectY = in2.readInt();
        this.supportFitScreenWidth = in2.readByte() != 0;
        this.selectDataMode = in2.readInt();
        this.isMirror = in2.readInt();
        this.fid = in2.readString();
        this.mirrorConfig = in2.readString();
    }
}
