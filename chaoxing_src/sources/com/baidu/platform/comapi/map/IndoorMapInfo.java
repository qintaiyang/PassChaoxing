package com.baidu.platform.comapi.map;

import android.text.TextUtils;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class IndoorMapInfo implements Serializable {

    /* renamed from: a */
    private String f14804a;

    /* renamed from: b */
    private String f14805b;

    /* renamed from: c */
    private String[] f14806c;

    /* renamed from: d */
    private int[] f14807d;

    /* renamed from: e */
    private int f14808e;

    /* renamed from: f */
    private int f14809f;

    /* renamed from: g */
    private String f14810g;

    public IndoorMapInfo(String str, String str2) {
        this.f14804a = str;
        this.f14805b = str2;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof IndoorMapInfo)) {
            return false;
        }
        IndoorMapInfo indoorMapInfo = (IndoorMapInfo) obj;
        if (TextUtils.equals(this.f14804a, indoorMapInfo.f14804a) && TextUtils.equals(this.f14805b, indoorMapInfo.f14805b) && Arrays.equals(this.f14806c, indoorMapInfo.f14806c)) {
            return Arrays.equals(this.f14807d, indoorMapInfo.f14807d);
        }
        return false;
    }

    public String getBuildingId() {
        return this.f14804a;
    }

    public final int[] getFloorAttribute() {
        return this.f14807d;
    }

    public String getFloorId() {
        return this.f14805b;
    }

    public final String[] getFloorList() {
        return this.f14806c;
    }

    public String getIdrSearch() {
        return this.f14810g;
    }

    public int getIdrguide() {
        return this.f14809f;
    }

    public int getIndoorType() {
        return this.f14808e;
    }

    public String toString() {
        return "IndoorMapInfo:building_id:" + this.f14804a + ";floor_id:" + this.f14805b + ";indoor_type:" + this.f14808e + ";floor_list:" + Arrays.toString(this.f14806c) + ";floor_attribute:" + Arrays.toString(this.f14807d);
    }

    public IndoorMapInfo(String str, String str2, String[] strArr, int[] iArr, int i11) {
        this(str, str2, strArr, iArr, i11, 0, "");
    }

    public IndoorMapInfo(String str, String str2, String[] strArr, int[] iArr, int i11, int i12) {
        this(str, str2, strArr, iArr, i11, i12, "");
    }

    public IndoorMapInfo(String str, String str2, String[] strArr, int[] iArr, int i11, int i12, String str3) {
        this.f14804a = str;
        this.f14805b = str2;
        this.f14808e = i11;
        this.f14809f = i12;
        if (strArr != null) {
            String[] strArr2 = (String[]) Array.newInstance((Class<?>) String.class, strArr.length);
            this.f14806c = strArr2;
            System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        }
        if (iArr != null) {
            int[] iArr2 = new int[iArr.length];
            this.f14807d = iArr2;
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        }
        this.f14810g = str3;
    }
}
