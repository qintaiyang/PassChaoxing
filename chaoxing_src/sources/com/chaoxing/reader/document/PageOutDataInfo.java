package com.chaoxing.reader.document;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PageOutDataInfo {
    public BitmapData bitmapData;
    public MultimediaPage[] mediaPages;
    public PageWordInfo pageWordsInfo;

    public MultimediaPage clickOnMultimediaPage(int x11, int y11) {
        MultimediaPage[] multimediaPageArr = this.mediaPages;
        if (multimediaPageArr == null) {
            return null;
        }
        for (MultimediaPage multimediaPage : multimediaPageArr) {
            if (x11 >= multimediaPage.getLeftTopX() && x11 <= multimediaPage.getRightBottomX() && y11 >= multimediaPage.getLeftTopY() && y11 <= multimediaPage.getRightBottomY()) {
                return multimediaPage;
            }
        }
        return null;
    }

    public PageWordInfo getPageWordsInfo() {
        if (this.pageWordsInfo == null) {
            this.pageWordsInfo = new PageWordInfo();
        }
        return this.pageWordsInfo;
    }
}
