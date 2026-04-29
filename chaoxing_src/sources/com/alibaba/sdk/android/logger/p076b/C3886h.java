package com.alibaba.sdk.android.logger.p076b;

import com.alibaba.sdk.android.logger.ILogger;
import com.alibaba.sdk.android.logger.LogLevel;
import com.alibaba.sdk.android.logger.interceptor.InterfaceC3890d;
import com.alibaba.sdk.android.logger.p075a.C3878a;
import java.util.ArrayList;

/* renamed from: com.alibaba.sdk.android.logger.b.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3886h implements InterfaceC3890d {

    /* renamed from: a */
    private static final String[] f7721a = {"null"};

    /* renamed from: b */
    private static final String[] f7722b = {"[]"};

    /* renamed from: c */
    private C3878a f7723c;

    @Override // com.alibaba.sdk.android.logger.interceptor.InterfaceC3890d
    /* renamed from: a */
    public void mo8474a(LogLevel logLevel, String str, Object[] objArr, ILogger iLogger) {
        for (String str2 : m8473a(m8472a(objArr))) {
            iLogger.print(logLevel, str, str2);
        }
    }

    /* renamed from: a */
    private String[] m8472a(Object[] objArr) {
        if (objArr == null) {
            return f7721a;
        }
        if (objArr.length == 0) {
            return f7722b;
        }
        String[] strArr = new String[objArr.length];
        for (int i9 = 0; i9 < objArr.length; i9++) {
            strArr[i9] = this.f7723c.m8459a(objArr[i9]);
        }
        return strArr;
    }

    public C3886h(C3878a c3878a) {
        this.f7723c = c3878a;
    }

    /* renamed from: a */
    private String[] m8473a(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        boolean z9 = true;
        for (String str : strArr) {
            if (str == null) {
                str = "";
            }
            if (z9) {
                z9 = false;
            } else {
                sb.append(" ");
            }
            if (str.contains("\n")) {
                String[] strArrSplit = str.split("\n");
                for (int i9 = 0; i9 < strArrSplit.length; i9++) {
                    sb.append(strArrSplit[i9]);
                    if (i9 < strArrSplit.length - 1) {
                        arrayList.add(sb.toString());
                        sb = new StringBuilder();
                    } else if (i9 == strArrSplit.length - 1 && str.endsWith("\n")) {
                        arrayList.add(sb.toString());
                        sb = new StringBuilder();
                        z9 = true;
                    }
                }
            } else {
                sb.append(str);
            }
        }
        arrayList.add(sb.toString());
        return (String[]) arrayList.toArray(new String[0]);
    }
}
