package com.chaoxing.reader.document;

import android.graphics.RectF;
import java.util.Arrays;
import java.util.Comparator;
import org.w3c.dom.Element;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class HighLightInfo implements Comparable<HighLightInfo> {
    public RectF[] boxes;
    public int color;
    public long dateTime;
    public float endX;
    public float endY;
    public int imgHeight;
    public int imgWidth;
    public Element mXmlParent;
    public Element mXmlSelf;
    public RectF noteTagRect;
    public String noteText;
    public int noteType;
    public int pageNo;
    public int pageType;
    public float startX;
    public float startY;
    public String tipText;

    @Override // java.lang.Comparable
    public int compareTo(HighLightInfo another) {
        return (int) (this.startY - another.startY);
    }

    public void sortBoxes() {
        if (this.boxes == null) {
            return;
        }
        Arrays.sort(this.boxes, new Comparator<RectF>() { // from class: com.chaoxing.reader.document.HighLightInfo.1
            @Override // java.util.Comparator
            public int compare(RectF lhs, RectF rhs) {
                if (lhs.bottom < rhs.top) {
                    return -1;
                }
                if (rhs.bottom > lhs.top) {
                    return 1;
                }
                return Float.compare(lhs.left, rhs.left);
            }
        });
    }

    public String toString() {
        return "HighLightInfo [pageType=" + this.pageType + ", pageNo=" + this.pageNo + ", noteType=" + this.noteType + ", startX=" + this.startX + ", startY=" + this.startY + ", endX=" + this.endX + ", endY=" + this.endY + ", color=" + this.color + ", noteText=" + this.noteText + ", imgWidth=" + this.imgWidth + ", imgHeight=" + this.imgHeight + ", mXmlSelf=" + this.mXmlSelf + ", mXmlParent=" + this.mXmlParent + ", boxes=" + Arrays.toString(this.boxes) + ", noteTagRect=" + this.noteTagRect + ", tipText=" + this.tipText + "]";
    }

    public RectF[] dealBoxesSpace(int border) {
        sortBoxes();
        RectF[] rectFArr = this.boxes;
        if (rectFArr != null && rectFArr.length >= 1) {
            if (border < 1) {
                border = 10;
            }
            rectFArr = new RectF[rectFArr.length];
            for (int i11 = 0; i11 < this.boxes.length; i11++) {
                RectF rectF = new RectF(this.boxes[i11]);
                rectFArr[i11] = rectF;
                float f11 = border;
                rectF.top -= f11;
                rectF.left -= f11;
                rectF.right += f11;
                rectF.bottom += f11;
            }
        }
        return rectFArr;
    }
}
