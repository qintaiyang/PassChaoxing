package gq;

import com.chaoxing.ocr.core.bean.ImageOcrData;
import com.chaoxing.ocr.core.bean.ImageOcrItem;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gq.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33380b {
    /* renamed from: a */
    public static String m135243a(ImageOcrData imageOcrData) {
        if (imageOcrData == null || imageOcrData.getItemList() == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < imageOcrData.getItemList().size(); i11++) {
            ImageOcrItem imageOcrItem = imageOcrData.getItemList().get(i11);
            if (C33960f.m137139o(imageOcrItem.getText())) {
                sb2.append(imageOcrItem.getText());
                if (i11 < imageOcrData.getItemList().size() - 1) {
                    sb2.append("<br>");
                }
            }
        }
        return sb2.toString();
    }

    /* renamed from: b */
    public static String m135244b(ImageOcrData imageOcrData) {
        if (imageOcrData == null || imageOcrData.getItemList() == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < imageOcrData.getItemList().size(); i11++) {
            ImageOcrItem imageOcrItem = imageOcrData.getItemList().get(i11);
            if (C33960f.m137139o(imageOcrItem.getText())) {
                sb2.append(imageOcrItem.getText());
                if (i11 < imageOcrData.getItemList().size() - 1) {
                    sb2.append("\n");
                }
            }
        }
        return sb2.toString();
    }
}
