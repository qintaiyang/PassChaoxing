package com.chaoxing.aicommon.utils;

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
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiImageUrlBuilder {

    /* renamed from: g */
    public static final int f16810g = 120;

    /* renamed from: h */
    public static final int f16811h = 320;

    /* renamed from: i */
    public static final int f16812i = 720;

    /* renamed from: j */
    public static final int f16813j = 1080;

    /* renamed from: a */
    public final String f16814a;

    /* renamed from: b */
    public int f16815b;

    /* renamed from: c */
    public int f16816c;

    /* renamed from: d */
    public ResizeMode f16817d;

    /* renamed from: e */
    public boolean f16818e;

    /* renamed from: f */
    public Boolean f16819f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ResizeMode {
        NONE,
        C,
        F
    }

    /* renamed from: f */
    public AiImageUrlBuilder m18793f() {
        this.f16818e = true;
        return this;
    }

    /* renamed from: k */
    public static AiImageUrlBuilder m18787k(@NonNull String url) {
        return new AiImageUrlBuilder(url);
    }

    /* renamed from: a */
    public String m18788a() {
        String str = this.f16814a;
        if (str == null || str.trim().isEmpty()) {
            return this.f16814a;
        }
        if (this.f16814a.toLowerCase().contains(".gif")) {
            return this.f16814a;
        }
        String string = this.f16814a;
        try {
            Uri uriBuild = Uri.parse(string);
            if (uriBuild.getScheme() != null && uriBuild.getScheme().toLowerCase().startsWith("http")) {
                int iIndexOf = uriBuild.getPathSegments().indexOf("star3");
                String str2 = "origin";
                if (iIndexOf != -1) {
                    int i11 = iIndexOf + 1;
                    if (uriBuild.getPathSegments().size() > i11) {
                        if (!this.f16818e) {
                            int i12 = this.f16815b;
                            if (i12 > 0) {
                                int i13 = this.f16816c;
                                if (i13 <= 0) {
                                    i13 = i12;
                                }
                                ResizeMode resizeMode = this.f16817d;
                                if (resizeMode == null) {
                                    resizeMode = ResizeMode.NONE;
                                }
                                if (resizeMode == ResizeMode.C) {
                                    str2 = i12 + "_" + i13 + "cQ50";
                                } else if (resizeMode == ResizeMode.F) {
                                    str2 = i12 + "_" + i13 + "fQ50";
                                } else {
                                    str2 = i12 + "_" + i13 + "Q50";
                                }
                            } else {
                                str2 = null;
                            }
                        }
                        if (str2 != null) {
                            ArrayList arrayList = new ArrayList(uriBuild.getPathSegments());
                            arrayList.set(i11, str2);
                            StringBuilder sb2 = new StringBuilder();
                            for (int i14 = 0; i14 < arrayList.size(); i14++) {
                                sb2.append('/');
                                sb2.append((String) arrayList.get(i14));
                            }
                            uriBuild = uriBuild.buildUpon().encodedPath(sb2.toString()).build();
                            string = uriBuild.toString();
                        }
                    }
                    Boolean bool = this.f16819f;
                    if (bool != null ? bool.booleanValue() : true) {
                        ArrayList arrayList2 = new ArrayList(uriBuild.getPathSegments());
                        String str3 = (String) arrayList2.get(arrayList2.size() - 1);
                        int iIndexOf2 = str3.indexOf(C3734b.f7400h);
                        if (iIndexOf2 != -1) {
                            arrayList2.set(arrayList2.size() - 1, str3.substring(0, iIndexOf2) + ".webp");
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
                    if (!this.f16818e) {
                        int i16 = this.f16815b;
                        if (i16 > 0) {
                            int i17 = this.f16816c;
                            if (i17 <= 0) {
                                i17 = i16;
                            }
                            ResizeMode resizeMode2 = this.f16817d;
                            if (resizeMode2 == null) {
                                resizeMode2 = ResizeMode.C;
                            }
                            if (resizeMode2 == ResizeMode.C) {
                                str2 = i16 + "_" + i17 + "c";
                            } else if (resizeMode2 == ResizeMode.F) {
                                str2 = i16 + "_" + i17 + C39598f.f143720f;
                            } else {
                                str2 = i16 + "_" + i17;
                            }
                        } else {
                            str2 = null;
                        }
                    }
                    if (str2 != null) {
                        LinkedHashSet linkedHashSet = new LinkedHashSet(uriBuild.getQueryParameterNames());
                        StringBuilder sb4 = new StringBuilder();
                        Iterator it = linkedHashSet.iterator();
                        while (it.hasNext()) {
                            String str4 = (String) it.next();
                            if ("psize".equals(str4)) {
                                sb4.append(str4);
                                sb4.append("=");
                                sb4.append(str2);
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
                    Boolean bool2 = this.f16819f;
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
            return this.f16814a;
        } catch (Exception e11) {
            e11.printStackTrace();
            return string;
        }
    }

    /* renamed from: b */
    public final Size m18789b(int width, int height, int max) {
        return (max <= 0 || width <= max || height <= max) ? new Size(width, height) : width < height ? new Size(max, (int) Math.floor((height * max) / width)) : new Size((int) Math.floor((width * max) / height), max);
    }

    /* renamed from: c */
    public final int m18790c(int width, int height, int max) {
        if (width <= 0 || height <= 0) {
            return max;
        }
        int iMin = Math.min(width, height);
        return max > 0 ? Math.min(iMin, max) : iMin;
    }

    /* renamed from: d */
    public AiImageUrlBuilder m18791d(int height) {
        this.f16816c = height;
        return this;
    }

    /* renamed from: g */
    public AiImageUrlBuilder m18794g(ResizeMode mode) {
        this.f16817d = mode;
        return this;
    }

    /* renamed from: j */
    public AiImageUrlBuilder m18797j(int width) {
        this.f16815b = width;
        return this;
    }

    public AiImageUrlBuilder(String url) {
        this.f16814a = url;
    }

    /* renamed from: e */
    public AiImageUrlBuilder m18792e(int width, int height, int max) {
        Size sizeM18789b = m18789b(width, height, max);
        this.f16815b = sizeM18789b.getWidth();
        this.f16816c = sizeM18789b.getHeight();
        return this;
    }

    /* renamed from: h */
    public AiImageUrlBuilder m18795h(int width, int height, int max) {
        m18790c(width, height, max);
        this.f16815b = width;
        this.f16816c = height;
        return this;
    }

    /* renamed from: i */
    public AiImageUrlBuilder m18796i(boolean webp) {
        this.f16819f = Boolean.valueOf(webp);
        return this;
    }
}
