package com.chaoxing.mobile.clouddisk.bean;

import java.io.File;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ImportFileInfo extends File {
    private static final long serialVersionUID = 8244583004983384890L;
    private int childCount;
    private List<ImportFileInfo> childs;

    /* renamed from: id */
    private int f34963id;
    private boolean imported;
    private int mediaType;
    private int progress;
    private String speed;
    private int type;
    private int upload;
    private String uploadString;

    public ImportFileInfo(File dir, String name) {
        super(dir, name);
        this.childs = new ArrayList();
    }

    public void addChild(ImportFileInfo file) {
        this.childs.add(file);
        this.childCount++;
    }

    public int getChildCount() {
        return this.childCount;
    }

    public List<ImportFileInfo> getChilds() {
        return this.childs;
    }

    public int getId() {
        return this.f34963id;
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

    public boolean isImported() {
        return this.imported;
    }

    public void setChildCount(int childCount) {
        this.childCount = childCount;
    }

    public void setId(int id2) {
        this.f34963id = id2;
    }

    public void setImported(boolean imported) {
        this.imported = imported;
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

    public ImportFileInfo(String dirPath, String name) {
        super(dirPath, name);
        this.childs = new ArrayList();
    }

    public ImportFileInfo(String path) {
        super(path);
        this.childs = new ArrayList();
    }

    public ImportFileInfo(URI uri) {
        super(uri);
        this.childs = new ArrayList();
    }
}
