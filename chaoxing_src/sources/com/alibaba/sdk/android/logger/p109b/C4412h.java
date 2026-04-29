package com.alibaba.sdk.android.logger.p109b;

import com.alibaba.sdk.android.logger.ILogger;
import com.alibaba.sdk.android.logger.LogLevel;
import com.alibaba.sdk.android.logger.interceptor.InterfaceC4416d;
import com.alibaba.sdk.android.logger.p108a.C4404a;
import java.util.ArrayList;
import okhttp3.HttpUrl;

/* renamed from: com.alibaba.sdk.android.logger.b.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4412h implements InterfaceC4416d {

    /* renamed from: a */
    private static final String[] f9448a = {"null"};

    /* renamed from: b */
    private static final String[] f9449b = {HttpUrl.PATH_SEGMENT_ENCODE_SET_URI};

    /* renamed from: c */
    private C4404a f9450c;

    @Override // com.alibaba.sdk.android.logger.interceptor.InterfaceC4416d
    /* renamed from: a */
    public void mo11756a(LogLevel logLevel, String str, Object[] objArr, ILogger iLogger) {
        for (String str2 : m11755a(m11754a(objArr))) {
            iLogger.print(logLevel, str, str2);
        }
    }

    /* renamed from: a */
    private String[] m11754a(Object[] objArr) {
        if (objArr == null) {
            return f9448a;
        }
        if (objArr.length == 0) {
            return f9449b;
        }
        String[] strArr = new String[objArr.length];
        for (int i11 = 0; i11 < objArr.length; i11++) {
            strArr[i11] = this.f9450c.m11741a(objArr[i11]);
        }
        return strArr;
    }

    public C4412h(C4404a c4404a) {
        this.f9450c = c4404a;
    }

    /* renamed from: a */
    private String[] m11755a(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        boolean z11 = true;
        for (String str : strArr) {
            if (str == null) {
                str = "";
            }
            if (z11) {
                z11 = false;
            } else {
                sb2.append(" ");
            }
            if (str.contains("\n")) {
                String[] strArrSplit = str.split("\n");
                for (int i11 = 0; i11 < strArrSplit.length; i11++) {
                    sb2.append(strArrSplit[i11]);
                    if (i11 < strArrSplit.length - 1) {
                        arrayList.add(sb2.toString());
                        sb2 = new StringBuilder();
                    } else if (i11 == strArrSplit.length - 1 && str.endsWith("\n")) {
                        arrayList.add(sb2.toString());
                        sb2 = new StringBuilder();
                        z11 = true;
                    }
                }
            } else {
                sb2.append(str);
            }
        }
        arrayList.add(sb2.toString());
        return (String[]) arrayList.toArray(new String[0]);
    }
}
