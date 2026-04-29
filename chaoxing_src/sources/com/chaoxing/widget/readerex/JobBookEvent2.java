package com.chaoxing.widget.readerex;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class JobBookEvent2 {
    private JobBook mJobBook;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class JobBook {
        private int curPageNo;
        private int curPageType;
        private int pages;
        private String ssid;

        public int getCurPageNo() {
            return this.curPageNo;
        }

        public int getCurPageType() {
            return this.curPageType;
        }

        public int getPages() {
            return this.pages;
        }

        public String getSsid() {
            return this.ssid;
        }

        public void setCurPageNo(int pageNo) {
            this.curPageNo = pageNo;
        }

        public void setCurPageType(int pageType) {
            this.curPageType = pageType;
        }

        public void setPages(int pages) {
            this.pages = pages;
        }

        public void setSsid(String ssid) {
            this.ssid = ssid;
        }
    }

    public JobBook getJobBook() {
        return this.mJobBook;
    }

    public JobBookEvent2(JobBook jobBook) {
        this.mJobBook = jobBook;
    }
}
