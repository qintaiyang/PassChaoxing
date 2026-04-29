package com.chaoxing.mobile.mobileoa.schedule;

import p584ft.C33154n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.mobileoa.schedule.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17271w {

    /* renamed from: a */
    public static final String f61809a = "i_z8%h4C&j";

    /* renamed from: b */
    public static final String f61810b = "[";

    /* renamed from: c */
    public static final String f61811c = "]";

    /* renamed from: a */
    public static String m66935a(String todo_time, String todo_acount) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[");
        stringBuffer.append("todo_acount=");
        stringBuffer.append(todo_acount);
        stringBuffer.append("]");
        stringBuffer.append("[");
        stringBuffer.append("todo_time=");
        stringBuffer.append(todo_time);
        stringBuffer.append("]");
        return C33154n.m134641f(stringBuffer.toString() + "[" + f61809a + "]");
    }
}
