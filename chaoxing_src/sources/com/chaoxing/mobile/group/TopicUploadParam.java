package com.chaoxing.mobile.group;

import com.fanzhou.common.AlbumItem;
import java.io.Serializable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicUploadParam implements Serializable {
    private String attachment;
    private String circleId;
    private String content;
    private List<AlbumItem> files;
    private String filesUrl;
    private String folderId;
    private String folder_uuid;
    private String groupBBSId;
    private int maxW;
    private String puid;
    private int remind;
    private String tags;
    private String title;

    /* renamed from: top, reason: collision with root package name */
    private int f152680top;
    private String topicId;
    private String uid;
    private String uuid;

    public String getAttachment() {
        return this.attachment;
    }

    public String getCircleId() {
        return this.circleId;
    }

    public String getContent() {
        return this.content;
    }

    public List<AlbumItem> getFiles() {
        return this.files;
    }

    public String getFilesUrl() {
        return this.filesUrl;
    }

    public String getFolderId() {
        return this.folderId;
    }

    public String getFolder_uuid() {
        return this.folder_uuid;
    }

    public String getGroupBBSId() {
        return this.groupBBSId;
    }

    public int getMaxW() {
        return this.maxW;
    }

    public String getPuid() {
        return this.puid;
    }

    public int getRemind() {
        return this.remind;
    }

    public String getTags() {
        return this.tags;
    }

    public String getTitle() {
        return this.title;
    }

    public int getTop() {
        return this.f152680top;
    }

    public String getTopicId() {
        return this.topicId;
    }

    public String getUid() {
        return this.uid;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setAttachment(String attachment) {
        this.attachment = attachment;
    }

    public void setCircleId(String circleId) {
        this.circleId = circleId;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setFiles(List<AlbumItem> files) {
        this.files = files;
    }

    public void setFilesUrl(String filesUrl) {
        this.filesUrl = filesUrl;
    }

    public void setFolderId(String folderId) {
        this.folderId = folderId;
    }

    public void setFolder_uuid(String pFolder_uuid) {
        this.folder_uuid = pFolder_uuid;
    }

    public void setGroupBBSId(String groupBBSId) {
        this.groupBBSId = groupBBSId;
    }

    public void setMaxW(int maxW) {
        this.maxW = maxW;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setRemind(int remind) {
        this.remind = remind;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setTop(int top2) {
        this.f152680top = top2;
    }

    public void setTopicId(String topicId) {
        this.topicId = topicId;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }
}
