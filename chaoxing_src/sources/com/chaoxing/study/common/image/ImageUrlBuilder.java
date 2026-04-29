package com.chaoxing.study.common.image;

import android.net.Uri;
import android.util.Size;
import androidx.annotation.NonNull;
import com.alibaba.android.arouter.utils.C3734b;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p929rq.C39598f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ImageUrlBuilder {

    /* renamed from: g */
    public static final int f90717g = 120;

    /* renamed from: h */
    public static final int f90718h = 320;

    /* renamed from: i */
    public static final int f90719i = 720;

    /* renamed from: j */
    public static final int f90720j = 1080;

    /* renamed from: a */
    public final String f90721a;

    /* renamed from: b */
    public int f90722b;

    /* renamed from: c */
    public int f90723c;

    /* renamed from: d */
    public ResizeMode f90724d;

    /* renamed from: e */
    public boolean f90725e;

    /* renamed from: f */
    public Boolean f90726f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ResizeMode {
        NONE,
        C,
        F
    }

    /* renamed from: g */
    public ImageUrlBuilder m98176g() {
        this.f90725e = true;
        return this;
    }

    /* renamed from: l */
    public static ImageUrlBuilder m98169l(@NonNull String str) {
        return new ImageUrlBuilder(str);
    }

    /* renamed from: a */
    public final String m98170a(String str, String str2) {
        int iLastIndexOf = str2.lastIndexOf(46);
        if (iLastIndexOf == -1) {
            return str;
        }
        return str + str2.substring(iLastIndexOf);
    }

    /* renamed from: b */
    public String m98171b() {
        int i11;
        String str = this.f90721a;
        if (str == null || str.trim().isEmpty()) {
            return this.f90721a;
        }
        if (this.f90721a.toLowerCase().contains(".gif")) {
            return this.f90721a;
        }
        String string = this.f90721a;
        try {
            Uri uriBuild = Uri.parse(string);
            if (uriBuild.getScheme() != null && uriBuild.getScheme().toLowerCase().startsWith("http")) {
                int iIndexOf = uriBuild.getPathSegments().indexOf("star3");
                if (iIndexOf != -1) {
                    i11 = iIndexOf + 1;
                } else {
                    int iIndexOf2 = uriBuild.getPathSegments().indexOf("star4");
                    i11 = iIndexOf2 != -1 ? iIndexOf2 + 2 : -1;
                }
                String strM98170a = "origin";
                if (i11 != -1) {
                    if (i11 < uriBuild.getPathSegments().size()) {
                        String str2 = uriBuild.getPathSegments().get(i11);
                        if (!this.f90725e) {
                            int i12 = this.f90722b;
                            if (i12 > 0) {
                                int i13 = this.f90723c;
                                if (i13 <= 0) {
                                    i13 = i12;
                                }
                                ResizeMode resizeMode = this.f90724d;
                                if (resizeMode == null) {
                                    resizeMode = ResizeMode.NONE;
                                }
                                if (resizeMode == ResizeMode.C) {
                                    strM98170a = i12 + "_" + i13 + "cQ50";
                                } else if (resizeMode == ResizeMode.F) {
                                    strM98170a = i12 + "_" + i13 + "fQ50";
                                } else {
                                    strM98170a = i12 + "_" + i13 + "Q50";
                                }
                            } else {
                                strM98170a = null;
                            }
                        }
                        if (strM98170a != null) {
                            ArrayList arrayList = new ArrayList(uriBuild.getPathSegments());
                            if (i11 == arrayList.size() - 1) {
                                strM98170a = m98170a(strM98170a, str2);
                            }
                            arrayList.set(i11, strM98170a);
                            StringBuilder sb2 = new StringBuilder();
                            for (int i14 = 0; i14 < arrayList.size(); i14++) {
                                sb2.append('/');
                                sb2.append((String) arrayList.get(i14));
                            }
                            uriBuild = uriBuild.buildUpon().encodedPath(sb2.toString()).build();
                            string = uriBuild.toString();
                        }
                    }
                    Boolean bool = this.f90726f;
                    if (bool != null ? bool.booleanValue() : true) {
                        ArrayList arrayList2 = new ArrayList(uriBuild.getPathSegments());
                        String str3 = (String) arrayList2.get(arrayList2.size() - 1);
                        int iIndexOf3 = str3.indexOf(C3734b.f7400h);
                        if (iIndexOf3 != -1) {
                            arrayList2.set(arrayList2.size() - 1, str3.substring(0, iIndexOf3) + ".webp");
                            StringBuilder sb3 = new StringBuilder();
                            for (int i15 = 0; i15 < arrayList2.size(); i15++) {
                                sb3.append('/');
                                sb3.append((String) arrayList2.get(i15));
                            }
                            return uriBuild.buildUpon().encodedPath(sb3.toString()).build().toString();
                        }
                    }
                    return string;
                }
                if (uriBuild.getQueryParameterNames().contains("psize")) {
                    if (!this.f90725e) {
                        int i16 = this.f90722b;
                        if (i16 > 0) {
                            int i17 = this.f90723c;
                            if (i17 <= 0) {
                                i17 = i16;
                            }
                            ResizeMode resizeMode2 = this.f90724d;
                            if (resizeMode2 == null) {
                                resizeMode2 = ResizeMode.C;
                            }
                            if (resizeMode2 == ResizeMode.C) {
                                strM98170a = i16 + "_" + i17 + "c";
                            } else if (resizeMode2 == ResizeMode.F) {
                                strM98170a = i16 + "_" + i17 + C39598f.f143720f;
                            } else {
                                strM98170a = i16 + "_" + i17;
                            }
                        } else {
                            strM98170a = null;
                        }
                    }
                    if (strM98170a != null) {
                        LinkedHashSet linkedHashSet = new LinkedHashSet(uriBuild.getQueryParameterNames());
                        StringBuilder sb4 = new StringBuilder();
                        Iterator it = linkedHashSet.iterator();
                        while (it.hasNext()) {
                            String str4 = (String) it.next();
                            if ("psize".equals(str4)) {
                                sb4.append(str4);
                                sb4.append("=");
                                sb4.append(strM98170a);
                                sb4.append(it.hasNext() ? "&" : "");
                            } else {
                                String queryParameter = uriBuild.getQueryParameter(str4);
                                sb4.append(str4);
                                sb4.append("=");
                                sb4.append(queryParameter);
                                sb4.append(it.hasNext() ? "&" : "");
                            }
                        }
                        uriBuild = uriBuild.buildUpon().encodedQuery(sb4.toString()).build();
                        string = uriBuild.toString();
                    }
                    Boolean bool2 = this.f90726f;
                    if ((bool2 != null ? bool2.booleanValue() : true) && uriBuild.getQueryParameterNames().contains(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND)) {
                        LinkedHashSet linkedHashSet2 = new LinkedHashSet(uriBuild.getQueryParameterNames());
                        StringBuilder sb5 = new StringBuilder();
                        Iterator it2 = linkedHashSet2.iterator();
                        while (it2.hasNext()) {
                            String str5 = (String) it2.next();
                            if (SocializeProtocolConstants.PROTOCOL_KEY_EXTEND.equals(str5)) {
                                sb5.append(str5);
                                sb5.append("=");
                                sb5.append("webp");
                                sb5.append(it2.hasNext() ? "&" : "");
                            } else {
                                String queryParameter2 = uriBuild.getQueryParameter(str5);
                                sb5.append(str5);
                                sb5.append("=");
                                sb5.append(queryParameter2);
                                sb5.append(it2.hasNext() ? "&" : "");
                            }
                        }
                        return uriBuild.buildUpon().encodedQuery(sb5.toString()).build().toString();
                    }
                }
                return string;
            }
            return this.f90721a;
        } catch (Exception e11) {
            e11.printStackTrace();
            return string;
        }
    }

    /* renamed from: c */
    public final Size m98172c(int i11, int i12, int i13) {
        return (i13 <= 0 || i11 <= i13 || i12 <= i13) ? new Size(i11, i12) : i11 < i12 ? new Size(i13, (int) Math.floor((i12 * i13) / i11)) : new Size((int) Math.floor((i11 * i13) / i12), i13);
    }

    /* renamed from: d */
    public final int m98173d(int i11, int i12, int i13) {
        if (i11 <= 0 || i12 <= 0) {
            return i13;
        }
        int iMin = Math.min(i11, i12);
        return i13 > 0 ? Math.min(iMin, i13) : iMin;
    }

    /* renamed from: e */
    public ImageUrlBuilder m98174e(int i11) {
        this.f90723c = i11;
        return this;
    }

    /* renamed from: h */
    public ImageUrlBuilder m98177h(ResizeMode resizeMode) {
        this.f90724d = resizeMode;
        return this;
    }

    /* renamed from: k */
    public ImageUrlBuilder m98180k(int i11) {
        this.f90722b = i11;
        return this;
    }

    public ImageUrlBuilder(String str) {
        this.f90721a = str;
    }

    /* renamed from: f */
    public ImageUrlBuilder m98175f(int i11, int i12, int i13) {
        Size sizeM98172c = m98172c(i11, i12, i13);
        this.f90722b = sizeM98172c.getWidth();
        this.f90723c = sizeM98172c.getHeight();
        return this;
    }

    /* renamed from: i */
    public ImageUrlBuilder m98178i(int i11, int i12, int i13) {
        int iM98173d = m98173d(i11, i12, i13);
        this.f90722b = iM98173d;
        this.f90723c = iM98173d;
        return this;
    }

    /* renamed from: j */
    public ImageUrlBuilder m98179j(boolean z11) {
        this.f90726f = Boolean.valueOf(z11);
        return this;
    }
}
