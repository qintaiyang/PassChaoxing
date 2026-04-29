package com.chaoxing.reader.document;

import com.chaoxing.reader.bookreader.C23508a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PageInfo {
    public BookPagesInfo bookPagesInfo;
    public String filePath;
    public C23508a mBookPageInfo;
    public int pageNo;
    public int pageType;

    public PageInfo() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PageInfo pageInfo = (PageInfo) obj;
        return this.pageNo == pageInfo.pageNo && this.pageType == pageInfo.pageType;
    }

    public PageInfo(int type, int page) {
        this.pageType = type;
        this.pageNo = page;
    }

    public C23508a getBookPageInfo() {
        if (this.mBookPageInfo == null) {
            this.mBookPageInfo = new C23508a();
        }
        return this.mBookPageInfo;
    }

    public int hashCode() {
        return ((this.pageNo + 31) * 31) + this.pageType;
    }

    public String toString() {
        return "PageInfo [pageType=" + this.pageType + ", pageNo=" + this.pageNo + ", filePath=" + this.filePath + ", bookPagesInfo=" + this.bookPagesInfo + "]";
    }
}
