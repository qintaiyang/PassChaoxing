package com.efs.sdk.p290pa.p291a;

import android.util.Log;
import com.efs.sdk.p290pa.C25721b;
import com.efs.sdk.p290pa.PAMsgListener;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedOutputStream;
import java.io.IOException;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.pa.a.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
final class C25719f implements InterfaceC25717d {

    /* renamed from: a */
    PAMsgListener f98417a;

    /* renamed from: b */
    boolean f98418b;

    /* renamed from: c */
    String f98419c;

    /* renamed from: d */
    BufferedOutputStream f98420d;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0087  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static C25721b m105125b(String str, long j11, long j12) {
        String strSubstring;
        int i11;
        String strSubstring2;
        int iLastIndexOf;
        int i12;
        int i13;
        if (str == null) {
            return null;
        }
        C25721b c25721b = new C25721b();
        try {
            int iIndexOf = str.indexOf(Constants.COLON_SEPARATOR);
            String strSubstring3 = "";
            if (iIndexOf != -1) {
                int i14 = iIndexOf + 2;
                strSubstring = i14 < str.length() ? str.substring(i14, str.length()) : "";
            }
            c25721b.f98424a = strSubstring;
            if (str.contains("(") && str.contains(")")) {
                int iIndexOf2 = str.indexOf("(");
                int iIndexOf3 = str.indexOf(")");
                if (iIndexOf2 != -1 && iIndexOf3 != -1 && (i13 = iIndexOf2 + 1) < str.length() && iIndexOf3 > i13) {
                    strSubstring2 = str.substring(i13, iIndexOf3);
                }
            } else if (str.contains("{") && str.contains(C37850f.f139769d)) {
                int iIndexOf4 = str.indexOf("{");
                int iIndexOf5 = str.indexOf(C37850f.f139769d);
                if (iIndexOf4 != -1 && iIndexOf5 != -1 && (i11 = iIndexOf4 + 1) < str.length() && iIndexOf5 > i11) {
                    strSubstring2 = str.substring(i11, iIndexOf5);
                }
            } else {
                strSubstring2 = "";
            }
            c25721b.f98425b = strSubstring2;
            if (!str.contains("null") && str.contains(C37850f.f139769d) && (iLastIndexOf = str.lastIndexOf(C37850f.f139769d)) != -1 && (i12 = iLastIndexOf + 1) < str.length()) {
                strSubstring3 = str.substring(i12, str.length());
            }
            c25721b.f98426c = strSubstring3;
            c25721b.f98427d = j11;
            c25721b.f98428e = j12;
            return c25721b;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    @Override // com.efs.sdk.p290pa.p291a.InterfaceC25717d
    /* renamed from: a */
    public final void mo105124a(String str, long j11, long j12) throws IOException {
        C25721b c25721bM105125b = m105125b(str, j11, j12);
        if (c25721bM105125b != null) {
            if (this.f98418b) {
                Log.e("PerformanceAnalyze", c25721bM105125b.toString());
            }
            if (this.f98419c != null) {
                try {
                    this.f98420d.write((c25721bM105125b.toString() + "\n").getBytes());
                } catch (Exception unused) {
                }
            }
            this.f98417a.msg(c25721bM105125b);
        }
    }
}
