package com.chaoxing.reader.epub.nativeapi;

import android.graphics.Rect;
import com.fort.andjni.JniLib;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PageMediaInfo {
    public static final int TYPE_IMAGE = 1;
    public static final int TYPE_LINK = 2;
    public static final int TYPE_VIDEO = 3;
    public int bottom;
    public String filePath;
    public String fileType;
    public int index;
    public int left;
    public int right;

    /* renamed from: top, reason: collision with root package name */
    public int f152695top;
    public int type;
    public String url;

    public PageMediaInfo() {
        JniLib.m107279cV(PageMediaInfo.class, this, 127);
    }

    public Rect rect() {
        Object objM107277cL = JniLib.m107277cL(PageMediaInfo.class, this, 126);
        if (objM107277cL == null) {
            return null;
        }
        return (Rect) objM107277cL;
    }

    public int getBottom() {
        return this.bottom;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public String getFileType() {
        return this.fileType;
    }

    public int getIndex() {
        return this.index;
    }

    public int getLeft() {
        return this.left;
    }

    public int getRight() {
        return this.right;
    }

    public int getTop() {
        return this.f152695top;
    }

    public int getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }

    public void setBottom(int bottom) {
        this.bottom = bottom;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public void setLeft(int left) {
        this.left = left;
    }

    public void setRight(int right) {
        this.right = right;
    }

    public void setTop(int top2) {
        this.f152695top = top2;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
