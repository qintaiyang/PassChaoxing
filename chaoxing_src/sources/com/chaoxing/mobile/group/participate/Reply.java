package com.chaoxing.mobile.group.participate;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class Reply implements Serializable {
    private long create_id;
    private long create_puid;
    private long create_time;
    private String logo;
    private String name;
    private String rContent;
    private long rId;
    private String rUuid;

    public long getCreate_id() {
        return this.create_id;
    }

    public long getCreate_puid() {
        return this.create_puid;
    }

    public long getCreate_time() {
        return this.create_time;
    }

    public String getLogo() {
        return this.logo;
    }

    public String getName() {
        return this.name;
    }

    public String getrContent() {
        return this.rContent;
    }

    public long getrId() {
        return this.rId;
    }

    public String getrUuid() {
        return this.rUuid;
    }

    public void setCreate_id(long create_id) {
        this.create_id = create_id;
    }

    public void setCreate_puid(long create_puid) {
        this.create_puid = create_puid;
    }

    public void setCreate_time(long create_time) {
        this.create_time = create_time;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setrContent(String rContent) {
        this.rContent = rContent;
    }

    public void setrId(long rId) {
        this.rId = rId;
    }

    public void setrUuid(String rUuid) {
        this.rUuid = rUuid;
    }
}
