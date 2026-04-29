package com.chaoxing.mobile.webapp.bean;

import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class Segment implements Serializable {
    private WebAppViewerFragment fragment;
    private int index;
    private String option;
    private String title;

    public WebAppViewerFragment getFragment() {
        return this.fragment;
    }

    public int getIndex() {
        return this.index;
    }

    public String getOption() {
        return this.option;
    }

    public String getTitle() {
        return this.title;
    }

    public void setFragment(WebAppViewerFragment fragment) {
        this.fragment = fragment;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public void setOption(String option) {
        this.option = option;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
