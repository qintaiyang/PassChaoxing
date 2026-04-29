package com.chaoxing.bookshelf.imports;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AudioItem implements Serializable {
    private static final long serialVersionUID = 1;
    private String album;
    private String arrtist;
    private long duration;

    /* renamed from: id */
    private long f20526id;
    private String name;
    private long size;
    private String title;
    private String url;

    public String getAlbum() {
        return this.album;
    }

    public String getArrtist() {
        return this.arrtist;
    }

    public long getDuration() {
        return this.duration;
    }

    public long getId() {
        return this.f20526id;
    }

    public String getName() {
        return this.name;
    }

    public long getSize() {
        return this.size;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUrl() {
        return this.url;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public void setArrtist(String arrtist) {
        this.arrtist = arrtist;
    }

    public void setDuration(long duration) {
        this.duration = duration;
    }

    public void setId(long id2) {
        this.f20526id = id2;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSize(long size) {
        this.size = size;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
