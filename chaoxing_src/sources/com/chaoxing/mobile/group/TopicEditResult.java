package com.chaoxing.mobile.group;

import com.chaoxing.mobile.attachment.Attachment;
import java.io.Serializable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicEditResult implements Serializable {
    private List<Attachment> attachments;
    private long create_time;
    private String createrFacility;
    private List<TopicImage> img_data;
    private String photo;
    private String shareUrl;
    private long topicId;
    private String updateText;

    public String getUpdateText() {
        return this.updateText;
    }

    public List<Attachment> getAttachments() {
        return this.attachments;
    }

    public long getCreate_time() {
        return this.create_time;
    }

    public String getCreaterFacility() {
        return this.createrFacility;
    }

    public List<TopicImage> getImg_data() {
        return this.img_data;
    }

    public String getPhoto() {
        return this.photo;
    }

    public String getShareUrl() {
        return this.shareUrl;
    }

    public long getTopicId() {
        return this.topicId;
    }

    public void getUpdateText(String updateText) {
        this.updateText = updateText;
    }

    public void setAttachments(List<Attachment> attachments) {
        this.attachments = attachments;
    }

    public void setCreate_time(long create_time) {
        this.create_time = create_time;
    }

    public void setCreaterFacility(String createrFacility) {
        this.createrFacility = createrFacility;
    }

    public void setImg_data(List<TopicImage> img_data) {
        this.img_data = img_data;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public void setShareUrl(String shareUrl) {
        this.shareUrl = shareUrl;
    }

    public void setTopicId(long topicId) {
        this.topicId = topicId;
    }

    public void setUpdateText(String updateText) {
        this.updateText = updateText;
    }
}
