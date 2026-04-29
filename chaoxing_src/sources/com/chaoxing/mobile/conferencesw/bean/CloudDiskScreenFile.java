package com.chaoxing.mobile.conferencesw.bean;

import android.os.Parcel;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CloudDiskScreenFile extends CloudDiskFile1 {
    private String thumbnailBase64;

    public CloudDiskScreenFile() {
    }

    public CloudDiskScreenFile(Parcel in2) {
        super(in2);
        this.thumbnailBase64 = in2.readString();
    }

    public static CloudDiskScreenFile convert(CloudDiskFile1 cloudDiskFile1) {
        CloudDiskScreenFile cloudDiskScreenFile = new CloudDiskScreenFile();
        cloudDiskScreenFile.setPuid(cloudDiskFile1.getPuid());
        cloudDiskScreenFile.setSize(cloudDiskFile1.getSize());
        cloudDiskScreenFile.setUploadDate(cloudDiskFile1.getUploadDate());
        cloudDiskScreenFile.setCrc(cloudDiskFile1.getCrc());
        cloudDiskScreenFile.setIsfile(cloudDiskFile1.isIsfile());
        cloudDiskScreenFile.setName(cloudDiskFile1.getName());
        cloudDiskScreenFile.setResid(cloudDiskFile1.getResid());
        cloudDiskScreenFile.setObjectId(cloudDiskFile1.getObjectId());
        cloudDiskScreenFile.setDownUrl(cloudDiskFile1.getDownUrl());
        cloudDiskScreenFile.setParentPath(cloudDiskFile1.getParentPath());
        cloudDiskScreenFile.setIsempty(cloudDiskFile1.isIsempty());
        cloudDiskScreenFile.setSuffix(cloudDiskFile1.getSuffix());
        cloudDiskScreenFile.setThumbnail(cloudDiskFile1.getThumbnail());
        cloudDiskScreenFile.setShareInfo(cloudDiskFile1.getShareInfo());
        cloudDiskScreenFile.setParentFolder(cloudDiskFile1.getParentFolder());
        cloudDiskScreenFile.setLocal_path(cloudDiskFile1.getLocal_path());
        cloudDiskScreenFile.setPreview(cloudDiskFile1.getPreview());
        cloudDiskScreenFile.setRestype(cloudDiskFile1.getRestype());
        cloudDiskScreenFile.setFiletype(cloudDiskFile1.getFiletype());
        cloudDiskScreenFile.setFilepath(cloudDiskFile1.getFilepath());
        cloudDiskScreenFile.setCfid(cloudDiskFile1.getCfid());
        cloudDiskScreenFile.setCloudUserId(cloudDiskFile1.getCloudUserId());
        cloudDiskScreenFile.setCloudType(cloudDiskFile1.getCloudType());
        cloudDiskScreenFile.setSort(cloudDiskFile1.getSort());
        cloudDiskScreenFile.setTopsort(cloudDiskFile1.getTopsort());
        cloudDiskScreenFile.setExtinfo(cloudDiskFile1.getExtinfo());
        cloudDiskScreenFile.setDuration(cloudDiskFile1.getDuration());
        cloudDiskScreenFile.setRestypevalue(cloudDiskFile1.getRestypevalue());
        cloudDiskScreenFile.setPreviewUrl(cloudDiskFile1.getPreviewUrl());
        cloudDiskScreenFile.setFid(cloudDiskFile1.getFid());
        cloudDiskScreenFile.setIsMirror(cloudDiskFile1.getIsMirror());
        cloudDiskScreenFile.setMirrorConfig(cloudDiskFile1.getMirrorConfig());
        cloudDiskScreenFile.setCreator(cloudDiskFile1.getCreator());
        cloudDiskScreenFile.setDeleteDate(cloudDiskFile1.getDeleteDate());
        cloudDiskScreenFile.setExpireDate(cloudDiskFile1.getExpireDate());
        return cloudDiskScreenFile;
    }

    public String getThumbnailBase64() {
        return this.thumbnailBase64;
    }

    public void setThumbnailBase64(String thumbnailBase64) {
        this.thumbnailBase64 = thumbnailBase64;
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeString(this.thumbnailBase64);
    }
}
