package com.chaoxing.mobile.clouddisk;

import com.chaoxing.android.file.UriFile;
import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class UploadFile implements Serializable {
    private long duration;
    private UriFile file;
    private long height;
    private int mediaType;
    private int progress;
    private String speed;
    private int type;
    private int upload;
    private String uploadString;
    private long width;

    public long getDuration() {
        return this.duration;
    }

    public UriFile getFile() {
        return this.file;
    }

    public long getHeight() {
        return this.height;
    }

    public int getMediaType() {
        return this.mediaType;
    }

    public int getProgress() {
        return this.progress;
    }

    public String getSpeed() {
        return this.speed;
    }

    public int getType() {
        return this.type;
    }

    public int getUpload() {
        return this.upload;
    }

    public String getUploadString() {
        return this.uploadString;
    }

    public long getWidth() {
        return this.width;
    }

    public void setDuration(long duration) {
        this.duration = duration;
    }

    public void setFile(UriFile file) {
        this.file = file;
    }

    public void setHeight(long height) {
        this.height = height;
    }

    public void setMediaType(int mediaType) {
        this.mediaType = mediaType;
    }

    public void setProgress(int progress) {
        this.progress = progress;
    }

    public void setSpeed(String speed) {
        this.speed = speed;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUpload(int upload) {
        this.upload = upload;
    }

    public void setUploadString(String uploadString) {
        this.uploadString = uploadString;
    }

    public void setWidth(long width) {
        this.width = width;
    }
}
