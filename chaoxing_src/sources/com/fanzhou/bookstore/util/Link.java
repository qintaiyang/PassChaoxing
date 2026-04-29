package com.fanzhou.bookstore.util;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class Link implements Serializable {
    public String linkhref;
    public String linkrel;
    public String linktype;
    public String title;

    public Link() {
        this.linktype = " ";
        this.linkhref = " ";
        this.linkrel = " ";
        this.title = " ";
    }

    public String getLinkhref() {
        return this.linkhref;
    }

    public String getLinkrel() {
        return this.linkrel;
    }

    public String getLinktype() {
        return this.linktype;
    }

    public String getTitle() {
        return this.title;
    }

    public void setLinkhref(String linkhref) {
        this.linkhref = linkhref;
    }

    public void setLinkrel(String linkrel) {
        this.linkrel = linkrel;
    }

    public void setLinktype(String linktype) {
        this.linktype = linktype;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Link(String href, String type) {
        this.linkhref = href;
        this.linktype = type;
    }

    public Link(String href, String type, String rel) {
        this.linkhref = href;
        this.linktype = type;
        this.linkrel = rel;
    }
}
