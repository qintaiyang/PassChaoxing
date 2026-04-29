package com.chaoxing.mobile.feedback;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class FeedbackMessage implements Serializable {
    public static final int MEDIA_TYPE_IMG = 0;
    public static final int MEDIA_TYPE_TEXT = 1;
    public static final int MSG_SIGN_DOWNLOAD_BOOK_ERROR = 1;
    public static final int MSG_SIGN_NORMAL = 0;
    public static final int MSG_TYPE_CUSTOMER = 1;
    public static final int MSG_TYPE_SERVICE = 2;
    private static final long serialVersionUID = 1;
    private int _id;
    private String content;

    /* renamed from: id */
    private int f45637id;
    private String imageName;
    private String imagePath;
    private String imageUrl;
    private String info;
    private int mediaType;
    private int messageType;
    private String owner;
    private String schoolId;
    private int sign;
    private int state;
    private long time;

    public String getContent() {
        return this.content;
    }

    public int getId() {
        return this.f45637id;
    }

    public String getImageName() {
        return this.imageName;
    }

    public String getImagePath() {
        return this.imagePath;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getInfo() {
        return this.info;
    }

    public int getMediaType() {
        return this.mediaType;
    }

    public int getMessageType() {
        return this.messageType;
    }

    public String getOwner() {
        return this.owner;
    }

    public String getSchoolId() {
        return this.schoolId;
    }

    public int getSign() {
        return this.sign;
    }

    public int getState() {
        return this.state;
    }

    public long getTime() {
        return this.time;
    }

    public int get_id() {
        return this._id;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setId(int id2) {
        this.f45637id = id2;
    }

    public void setImageName(String imageName) {
        this.imageName = imageName;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public void setInfo(String info) {
        this.info = info;
    }

    public void setMediaType(int mediaType) {
        this.mediaType = mediaType;
    }

    public void setMessageType(int messageType) {
        this.messageType = messageType;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public void setSchoolId(String schoolId) {
        this.schoolId = schoolId;
    }

    public void setSign(int sign) {
        this.sign = sign;
    }

    public void setState(int state) {
        this.state = state;
    }

    public void setTime(long time) {
        this.time = time;
    }

    public void set_id(int _id) {
        this._id = _id;
    }

    public String toString() {
        return "FeedbackMessage [_id=" + this._id + ", id=" + this.f45637id + ", messageType=" + this.messageType + ", mediaType=" + this.mediaType + ", content=" + this.content + ", imageUrl=" + this.imageUrl + ", imagePath=" + this.imagePath + ", imageName=" + this.imageName + ", owner=" + this.owner + ", schoolId=" + this.schoolId + ", time=" + this.time + ", state=" + this.state + ", sign=" + this.sign + ", info=" + this.info + "]";
    }
}
