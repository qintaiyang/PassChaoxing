package com.baidu.platform.comapi.basestruct;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ComplexPt {
    public static final int TEN_THOUSAND = 100000;
    public static final int TYPE_LINE = 2;
    public static final int TYPE_NONE = 0;
    public static final int TYPE_POINT = 1;
    public static final int TYPE_POLYGON = 3;
    public int eType;
    public ArrayList<ArrayList<Point>> mGeoPt;
    public Point mLL;
    public ArrayList<Point> mOriginPoints;
    public Point mRu;

    public static ComplexPt createComplexPt(List<? extends Number> list) {
        if (list == null || list.size() < 2) {
            return null;
        }
        ComplexPt complexPt = new ComplexPt();
        int size = list.size();
        if (size >= 5) {
            complexPt.mLL = new Point(list.get(0).doubleValue(), list.get(1).doubleValue());
            complexPt.mRu = new Point(list.get(2).doubleValue(), list.get(3).doubleValue());
            complexPt.eType = (int) list.get(4).doubleValue();
            complexPt.mGeoPt = new ArrayList<>();
            int i11 = 7;
            if (size >= 7) {
                ArrayList<Point> arrayList = new ArrayList<>();
                Point point = new Point(list.get(5).doubleValue(), list.get(6).doubleValue());
                arrayList.add(point);
                while (true) {
                    int i12 = i11 + 1;
                    if (i12 >= size) {
                        complexPt.mGeoPt.add(arrayList);
                        return complexPt;
                    }
                    Point point2 = new Point(point.getDoubleX() + list.get(i11).doubleValue(), point.getDoubleY() + list.get(i12).doubleValue());
                    arrayList.add(point2);
                    i11 += 2;
                    point = point2;
                }
            }
        } else if (size >= 2) {
            Point point3 = new Point(list.get(0).doubleValue(), list.get(1).doubleValue());
            ArrayList<Point> arrayList2 = new ArrayList<>();
            arrayList2.add(point3);
            complexPt.mLL = new Point(point3);
            complexPt.mRu = new Point(point3);
            complexPt.eType = 1;
            ArrayList<ArrayList<Point>> arrayList3 = new ArrayList<>();
            complexPt.mGeoPt = arrayList3;
            arrayList3.add(arrayList2);
        }
        return complexPt;
    }

    public String toString() {
        return "ComplexPt [eType=" + this.eType + ", mLL=" + this.mLL + ", mRu=" + this.mRu + ", mGeoPt=" + this.mGeoPt + "]";
    }
}
