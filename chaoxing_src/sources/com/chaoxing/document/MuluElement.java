package com.chaoxing.document;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MuluElement {
    private int catelogIndex = -1;
    private boolean expanded;

    /* renamed from: id */
    private String f21424id;
    private int level;
    private boolean mhasChild;
    private boolean mhasParent;
    private String outlineTitle;
    private int pageNo;
    private int pageType;
    private String parentId;

    public int getCatelogIndex() {
        return this.catelogIndex;
    }

    public String getId() {
        return this.f21424id;
    }

    public int getLevel() {
        return this.level;
    }

    public String getOutlineTitle() {
        return this.outlineTitle;
    }

    public int getPageNo() {
        return this.pageNo;
    }

    public int getPageType() {
        return this.pageType;
    }

    public String getParentId() {
        return this.parentId;
    }

    public boolean isExpanded() {
        return this.expanded;
    }

    public boolean isMhasChild() {
        return this.mhasChild;
    }

    public boolean isMhasParent() {
        return this.mhasParent;
    }

    public void setCatelogIndex(int catelogIndex) {
        this.catelogIndex = catelogIndex;
    }

    public void setExpanded(boolean expanded) {
        this.expanded = expanded;
    }

    public void setId(String id2) {
        this.f21424id = id2;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public void setMhasChild(boolean mhasChild) {
        this.mhasChild = mhasChild;
    }

    public void setMhasParent(boolean mhasParent) {
        this.mhasParent = mhasParent;
    }

    public void setOutlineTitle(String outlineTitle) {
        this.outlineTitle = outlineTitle;
    }

    public void setPageNo(int pageNo) {
        this.pageNo = pageNo;
    }

    public void setParent(String parentId) {
        this.parentId = parentId;
    }

    public void setpageType(int pageType) {
        this.pageType = pageType;
    }

    public MuluElement(String id2, String outlineTitle, boolean mhasParent, boolean mhasChild, String parentId, int level, int pageNo, int pageType, boolean expanded) {
        this.f21424id = id2;
        this.outlineTitle = outlineTitle;
        this.mhasParent = mhasParent;
        this.mhasChild = mhasChild;
        this.parentId = parentId;
        this.level = level;
        this.pageNo = pageNo;
        this.pageType = pageType;
        this.expanded = expanded;
    }
}
