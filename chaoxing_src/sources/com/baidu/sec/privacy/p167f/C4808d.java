package com.baidu.sec.privacy.p167f;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Bundle;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.alibaba.fastjson2.InterfaceC3351j;
import com.alibaba.fastjson2.JSONReader;
import com.baidu.speech.utils.cuid.util.DeviceId;
import java.io.ByteArrayInputStream;
import java.io.CharArrayWriter;
import java.io.File;
import java.io.FileReader;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.sec.privacy.f.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4808d {

    /* renamed from: a */
    public static int f13677a;

    /* renamed from: b */
    public final Context f13678b;

    /* renamed from: c */
    public PublicKey f13679c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.sec.privacy.f.d$a */
    public class a implements Comparator<c> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            int i9 = cVar2.f13682c - cVar.f13682c;
            if (i9 == 0) {
                boolean z9 = cVar.f13681b;
                if (z9 && cVar2.f13681b) {
                    return 0;
                }
                if (z9) {
                    return -1;
                }
                if (cVar2.f13681b) {
                    return 1;
                }
            }
            return i9;
        }

        public a(C4808d c4808d) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.sec.privacy.f.d$b */
    public static class b {
        /* renamed from: a */
        public static byte[] m13616a(byte[] bArr) {
            return m13617a(bArr, bArr.length);
        }

        /* renamed from: a */
        public static byte[] m13617a(byte[] bArr, int i9) {
            byte b2;
            int i10;
            int i11 = (i9 / 4) * 3;
            if (i11 == 0) {
                return new byte[0];
            }
            byte[] bArr2 = new byte[i11];
            int i12 = i9;
            int i13 = 0;
            while (true) {
                byte b10 = bArr[i12 - 1];
                b2 = 10;
                if (b10 != 10 && b10 != 13 && b10 != 32 && b10 != 9) {
                    if (b10 != 61) {
                        break;
                    }
                    i13++;
                }
                i12--;
            }
            int i14 = 0;
            int i15 = 0;
            int i16 = 0;
            int i17 = 0;
            while (i14 < i12) {
                byte b11 = bArr[i14];
                if (b11 != b2 && b11 != 13 && b11 != 32 && b11 != 9) {
                    if (b11 >= 65 && b11 <= 90) {
                        i10 = b11 + InterfaceC3351j.a.f6075J;
                    } else if (b11 >= 97 && b11 <= 122) {
                        i10 = b11 + InterfaceC3351j.a.f6068D;
                    } else if (b11 >= 48 && b11 <= 57) {
                        i10 = b11 + 4;
                    } else if (b11 == 43) {
                        i10 = 62;
                    } else {
                        if (b11 != 47) {
                            return null;
                        }
                        i10 = 63;
                    }
                    i16 = ((byte) i10) | (i16 << 6);
                    if (i17 % 4 == 3) {
                        bArr2[i15] = (byte) ((16711680 & i16) >> 16);
                        int i18 = i15 + 2;
                        bArr2[i15 + 1] = (byte) ((65280 & i16) >> 8);
                        i15 += 3;
                        bArr2[i18] = (byte) (i16 & 255);
                    }
                    i17++;
                }
                i14++;
                b2 = 10;
            }
            if (i13 > 0) {
                int i19 = i16 << (i13 * 6);
                int i20 = i15 + 1;
                bArr2[i15] = (byte) ((i19 & 16711680) >> 16);
                if (i13 == 1) {
                    i15 += 2;
                    bArr2[i20] = (byte) ((i19 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8);
                } else {
                    i15 = i20;
                }
            }
            byte[] bArr3 = new byte[i15];
            System.arraycopy(bArr2, 0, bArr3, 0, i15);
            return bArr3;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.sec.privacy.f.d$c */
    public static class c {

        /* renamed from: a */
        public ApplicationInfo f13680a;

        /* renamed from: b */
        public boolean f13681b;

        /* renamed from: c */
        public int f13682c;

        /* renamed from: d */
        public boolean f13683d;

        public /* synthetic */ c(a aVar) {
            this();
        }

        public c() {
            this.f13682c = 0;
            this.f13683d = false;
            this.f13681b = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.sec.privacy.f.d$d */
    public static class d {

        /* renamed from: a */
        public String f13684a;

        /* renamed from: b */
        public String f13685b;

        /* renamed from: c */
        public int f13686c = 0;

        /* renamed from: a */
        public static boolean m13620a(int i9) {
            return i9 >= 14;
        }

        /* renamed from: b */
        public static boolean m13622b(String str) {
            return TextUtils.isEmpty(str);
        }

        /* renamed from: b */
        public boolean m13624b() {
            return m13620a(this.f13686c);
        }

        /* renamed from: c */
        public boolean m13625c() {
            return m13622b(this.f13685b);
        }

        /* renamed from: a */
        public static d m13618a(String str) throws JSONException {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                String str2 = "0";
                String strOptString = "0";
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!C4808d.m13604d("ZGV2aWNlaWQ=").equals(next) && !C4808d.m13604d("dmVy").equals(next)) {
                        strOptString = jSONObject.optString(next, "0");
                    }
                }
                String string = jSONObject.getString(C4808d.m13604d("ZGV2aWNlaWQ="));
                jSONObject.getInt(C4808d.m13604d("dmVy"));
                int length = TextUtils.isEmpty(strOptString) ? 0 : strOptString.length();
                if (!TextUtils.isEmpty(string)) {
                    d dVar = new d();
                    dVar.f13684a = string;
                    dVar.f13686c = length;
                    if (length >= 14) {
                        return dVar;
                    }
                    if (!TextUtils.isEmpty(strOptString)) {
                        str2 = strOptString;
                    }
                    dVar.f13685b = str2;
                    return dVar;
                }
            } catch (Exception e10) {
                C4807c.m13589a(e10);
            }
            return null;
        }

        /* renamed from: b */
        public static d m13621b(String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            d dVar = new d();
            dVar.f13684a = str;
            int length = TextUtils.isEmpty(str2) ? 0 : str2.length();
            dVar.f13686c = length;
            if (length >= 14) {
                return dVar;
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = "0";
            }
            dVar.f13685b = str2;
            return dVar;
        }

        /* renamed from: a */
        public String m13623a() {
            String str = this.f13685b;
            if (TextUtils.isEmpty(str)) {
                str = "0";
            }
            return this.f13684a + "|" + str;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.sec.privacy.f.d$e */
    public static final class e {
        /* renamed from: a */
        public static byte[] m13626a() {
            return new byte[]{InterfaceC3351j.a.f6099d0, -126, 3, 99, InterfaceC3351j.a.f6099d0, -126, 2, 75, -96, 3, 2, 1, 2, 2, 4, 106, InterfaceC3351j.a.f6106h, InterfaceC3351j.a.f6137w0, InterfaceC3351j.a.f6141y0, InterfaceC3351j.a.f6099d0, 13, 6, 9, 42, -122, InterfaceC3351j.a.f6111j0, -122, -9, 13, 1, 1, JSONReader.f5906I, 5, 0, InterfaceC3351j.a.f6099d0, 97, 49, JSONReader.f5906I, InterfaceC3351j.a.f6099d0, 9, 6, 3, 85, 4, 6, 19, 2, 99, 110, 49, InterfaceC3351j.a.f6093a0, InterfaceC3351j.a.f6099d0, 14, 6, 3, 85, 4, 8, 19, 7, 98, 101, InterfaceC3351j.a.f6129s0, 106, InterfaceC3351j.a.f6129s0, 110, 103, 49, InterfaceC3351j.a.f6093a0, InterfaceC3351j.a.f6099d0, 14, 6, 3, 85, 4, 7, 19, 7, 104, 97, InterfaceC3351j.a.f6129s0, 100, InterfaceC3351j.a.f6129s0, 97, 110, 49, 14, InterfaceC3351j.a.f6099d0, JSONReader.f5907J, 6, 3, 85, 4, 10, 19, 5, 98, 97, InterfaceC3351j.a.f6129s0, 100, 117, 49, 14, InterfaceC3351j.a.f6099d0, JSONReader.f5907J, 6, 3, 85, 4, JSONReader.f5906I, 19, 5, 98, 97, InterfaceC3351j.a.f6129s0, 100, 117, 49, 14, InterfaceC3351j.a.f6099d0, JSONReader.f5907J, 6, 3, 85, 4, 3, 19, 5, 98, 97, InterfaceC3351j.a.f6129s0, 100, 117, InterfaceC3351j.a.f6099d0, 32, 23, 13, 49, 53, 49, InterfaceC3351j.a.f6099d0, 50, 49, InterfaceC3351j.a.f6099d0, 52, 51, 54, 51, 55, 90, 24, 15, 50, InterfaceC3351j.a.f6099d0, 55, InterfaceC3351j.a.f6099d0, InterfaceC3351j.a.f6099d0, 55, 50, 52, InterfaceC3351j.a.f6099d0, 52, 51, 54, 51, 55, 90, InterfaceC3351j.a.f6099d0, 97, 49, JSONReader.f5906I, InterfaceC3351j.a.f6099d0, 9, 6, 3, 85, 4, 6, 19, 2, 99, 110, 49, InterfaceC3351j.a.f6093a0, InterfaceC3351j.a.f6099d0, 14, 6, 3, 85, 4, 8, 19, 7, 98, 101, InterfaceC3351j.a.f6129s0, 106, InterfaceC3351j.a.f6129s0, 110, 103, 49, InterfaceC3351j.a.f6093a0, InterfaceC3351j.a.f6099d0, 14, 6, 3, 85, 4, 7, 19, 7, 104, 97, InterfaceC3351j.a.f6129s0, 100, InterfaceC3351j.a.f6129s0, 97, 110, 49, 14, InterfaceC3351j.a.f6099d0, JSONReader.f5907J, 6, 3, 85, 4, 10, 19, 5, 98, 97, InterfaceC3351j.a.f6129s0, 100, 117, 49, 14, InterfaceC3351j.a.f6099d0, JSONReader.f5907J, 6, 3, 85, 4, JSONReader.f5906I, 19, 5, 98, 97, InterfaceC3351j.a.f6129s0, 100, 117, 49, 14, InterfaceC3351j.a.f6099d0, JSONReader.f5907J, 6, 3, 85, 4, 3, 19, 5, 98, 97, InterfaceC3351j.a.f6129s0, 100, 117, InterfaceC3351j.a.f6099d0, -126, 1, 34, InterfaceC3351j.a.f6099d0, 13, 6, 9, 42, -122, InterfaceC3351j.a.f6111j0, -122, -9, 13, 1, 1, 1, 5, 0, 3, -126, 1, 15, 0, InterfaceC3351j.a.f6099d0, -126, 1, 10, 2, -126, 1, 1, 0, InterfaceC3351j.a.f6120o, InterfaceC3351j.a.f6110j, -2, InterfaceC3351j.a.f6085T, InterfaceC3351j.a.f6069D0, 37, -25, -33, 93, 51, InterfaceC3351j.a.f6064B, 32, InterfaceC3351j.a.f6130t, 61, 108, 37, InterfaceC3351j.a.f6067C0, 14, -125, InterfaceC3351j.a.f6065B0, -55, -29, 34, InterfaceC3351j.a.f6081P, 84, InterfaceC3351j.a.f6073H, -46, InterfaceC3351j.a.f6065B0, InterfaceC3351j.a.f6106h, InterfaceC3351j.a.f6073H, -27, 97, 54, 35, 0, -6, 83, 67, -116, 43, -24, 26, 88, -5, 33, 27, -105, 49, 76, InterfaceC3351j.a.f6070E, -32, InterfaceC3351j.a.f6129s0, InterfaceC3351j.a.f6084S, 67, 69, 102, InterfaceC3351j.a.f6094b, InterfaceC3351j.a.f6130t, 93, -103, -18, 17, 55, 81, -34, InterfaceC3351j.a.f6132u, InterfaceC3351j.a.f6140y, -13, InterfaceC3351j.a.f6124q, 6, 91, 10, InterfaceC3351j.a.f6099d0, InterfaceC3351j.a.f6083R, -1, 45, 9, 23, 34, 6, 103, 35, -51, 29, 70, -19, -51, 20, -39, -43, -97, 75, 23, -124, -101, InterfaceC3351j.a.f6068D, InterfaceC3351j.a.f6142z, -107, InterfaceC3351j.a.f6116m, -13, InterfaceC3351j.a.f6068D, 80, 90, InterfaceC3351j.a.f6140y, -119, 51, InterfaceC3351j.a.f6132u, 118, Byte.MIN_VALUE, -12, -108, 98, -29, -27, 60, -119, InterfaceC3351j.a.f6062A, 110, 61, 51, -22, 53, 66, -99, -45, -25, 111, -121, 25, InterfaceC3351j.a.f6066C, InterfaceC3351j.a.f6069D0, 3, 51, -100, 57, InterfaceC3351j.a.f6112k, 116, -59, -117, InterfaceC3351j.a.f6123p0, InterfaceC3351j.a.f6068D, InterfaceC3351j.a.f6139x0, 59, 19, -8, InterfaceC3351j.a.f6098d, 33, -14, 76, -105, -127, -23, 5, 99, InterfaceC3351j.a.f6128s, 22, -99, 51, InterfaceC3351j.a.f6127r0, -26, InterfaceC3351j.a.f6125q0, -52, -29, InterfaceC3351j.a.f6139x0, 42, InterfaceC3351j.a.f6140y, 20, 2, 116, 111, InterfaceC3351j.a.f6140y, 2, InterfaceC3351j.a.f6136w, InterfaceC3351j.a.f6112k, -54, 81, 115, 82, 50, InterfaceC3351j.a.f6063A0, InterfaceC3351j.a.f6126r, 96, 20, InterfaceC3351j.a.f6086U, -118, InterfaceC3351j.a.f6129s0, 90, InterfaceC3351j.a.f6070E, InterfaceC3351j.a.f6137w0, -33, InterfaceC3351j.a.f6096c, JSONReader.f5907J, -15, 38, 34, -125, -116, 69, -54, -103, InterfaceC3351j.a.f6098d, -124, 26, 94, InterfaceC3351j.a.f6114l, -98, -11, InterfaceC3351j.a.f6074I, 89, InterfaceC3351j.a.f6099d0, InterfaceC3351j.a.f6072G, -51, 107, InterfaceC3351j.a.f6081P, JSONReader.f5907J, 114, InterfaceC3351j.a.f6068D, 119, 49, -31, InterfaceC3351j.a.f6075J, 113, -99, 3, InterfaceC3351j.a.f6112k, 79, InterfaceC3351j.a.f6116m, -38, InterfaceC3351j.a.f6118n, -25, -38, 41, 110, -25, 29, 49, InterfaceC3351j.a.f6063A0, InterfaceC3351j.a.f6140y, InterfaceC3351j.a.f6110j, InterfaceC3351j.a.f6125q0, -11, InterfaceC3351j.a.f6112k, 114, -63, 118, -22, -5, -124, 19, 22, InterfaceC3351j.a.f6062A, InterfaceC3351j.a.f6142z, InterfaceC3351j.a.f6127r0, 28, InterfaceC3351j.a.f6097c0, InterfaceC3351j.a.f6071F, 2, 3, 1, 0, 1, InterfaceC3351j.a.f6106h, 33, InterfaceC3351j.a.f6099d0, 31, InterfaceC3351j.a.f6099d0, 29, 6, 3, 85, 29, 14, 4, 22, 4, 20, InterfaceC3351j.a.f6085T, -108, 33, -126, -103, 35, 115, InterfaceC3351j.a.f6126r, 99, 110, -39, 110, -125, -118, InterfaceC3351j.a.f6071F, 87, -103, 30, JSONReader.f5907J, -53, InterfaceC3351j.a.f6099d0, 13, 6, 9, 42, -122, InterfaceC3351j.a.f6111j0, -122, -9, 13, 1, 1, JSONReader.f5906I, 5, 0, 3, -126, 1, 1, 0, 0, -117, 0, -28, 51, 26, -4, -15, 86, InterfaceC3351j.a.f6069D0, 14, -101, InterfaceC3351j.a.f6084S, InterfaceC3351j.a.f6139x0, 115, -53, InterfaceC3351j.a.f6066C, -22, 4, InterfaceC3351j.a.f6126r, 49, 106, -15, -44, -116, -105, 19, 65, -32, 65, 92, 21, 51, 61, -21, InterfaceC3351j.a.f6062A, InterfaceC3351j.a.f6109i0, 91, InterfaceC3351j.a.f6105g0, 75, InterfaceC3351j.a.f6066C, InterfaceC3351j.a.f6084S, 102, 17, -120, -23, InterfaceC3351j.a.f6072G, 51, 23, -104, 107, 65, -30, InterfaceC3351j.a.f6131t0, -6, 46, -44, -46, InterfaceC3351j.a.f6064B, -54, -55, InterfaceC3351j.a.f6103f0, InterfaceC3351j.a.f6125q0, -54, -11, -51, 27, -1, 114, 86, InterfaceC3351j.a.f6132u, 28, InterfaceC3351j.a.f6114l, 29, -20, 49, -8, 57, -7, -30, 61, -108, -6, InterfaceC3351j.a.f6081P, 113, 45, -32, InterfaceC3351j.a.f6106h, 19, -62, InterfaceC3351j.a.f6114l, 106, 91, 96, InterfaceC3351j.a.f6084S, 90, -59, 46, 104, 111, InterfaceC3351j.a.f6116m, 51, -39, 40, -36, -113, 86, InterfaceC3351j.a.f6108i, 25, 30, 94, -13, -15, InterfaceC3351j.a.f6082Q, 59, -21, InterfaceC3351j.a.f6094b, 104, -50, -3, -121, InterfaceC3351j.a.f6112k, -43, 61, InterfaceC3351j.a.f6129s0, -3, 57, 69, 51, -3, -31, InterfaceC3351j.a.f6129s0, -12, 19, InterfaceC3351j.a.f6125q0, InterfaceC3351j.a.f6128s, -120, InterfaceC3351j.a.f6139x0, 108, -63, -126, 46, -43, 14, InterfaceC3351j.a.f6083R, 21, InterfaceC3351j.a.f6097c0, InterfaceC3351j.a.f6103f0, -104, -7, 113, 57, 100, -9, -12, -101, 107, InterfaceC3351j.a.f6138x, InterfaceC3351j.a.f6080O, 91, -104, -61, 0, -7, InterfaceC3351j.a.f6066C, -19, 75, JSONReader.f5907J, 111, InterfaceC3351j.a.f6069D0, -115, -46, -99, InterfaceC3351j.a.f6094b, InterfaceC3351j.a.f6106h, InterfaceC3351j.a.f6073H, -42, InterfaceC3351j.a.f6074I, 32, 81, 70, InterfaceC3351j.a.f6131t0, InterfaceC3351j.a.f6082Q, 10, 19, -49, -44, 59, 21, 31, -61, -59, 83, -14, 43, 73, InterfaceC3351j.a.f6116m, InterfaceC3351j.a.f6137w0, -58, -46, 46, 66, 41, -2, InterfaceC3351j.a.f6070E, -6, -42, 103, 8, 4, 89, 110, -122, InterfaceC3351j.a.f6107h0, InterfaceC3351j.a.f6120o, 62, InterfaceC3351j.a.f6072G, 13, -117, 35, -52, -6, 106, InterfaceC3351j.a.f6110j, 91, -62, InterfaceC3351j.a.f6083R, -26, InterfaceC3351j.a.f6085T, InterfaceC3351j.a.f6098d, InterfaceC3351j.a.f6107h0, -102, -43, -29, 113, 43, -126, -127, InterfaceC3351j.a.f6141y0, -47, -30, -96, -2, InterfaceC3351j.a.f6127r0, 44, InterfaceC3351j.a.f6108i, -38, -124, -102, 73, -105, InterfaceC3351j.a.f6074I, 5, InterfaceC3351j.a.f6122p, -7, InterfaceC3351j.a.f6101e0};
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.sec.privacy.f.d$f */
    public static final class f {
        /* renamed from: a */
        public static byte[] m13627a(byte[] bArr) {
            try {
                return MessageDigest.getInstance("SHA-1").digest(bArr);
            } catch (Exception e10) {
                C4808d.m13602b(e10);
                return new byte[0];
            }
        }
    }

    /* renamed from: b */
    public static void m13602b(Throwable th) {
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m13612c() throws Throwable {
        Throwable th;
        ByteArrayInputStream byteArrayInputStream = null;
        try {
            try {
                ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(e.m13626a());
                try {
                    this.f13679c = CertificateFactory.getInstance("X.509").generateCertificate(byteArrayInputStream2).getPublicKey();
                    byteArrayInputStream2.close();
                } catch (Exception e10) {
                    e = e10;
                    byteArrayInputStream = byteArrayInputStream2;
                    try {
                        m13602b(e);
                        if (byteArrayInputStream != null) {
                            byteArrayInputStream.close();
                        }
                    } catch (Throwable th2) {
                        byteArrayInputStream2 = byteArrayInputStream;
                        th = th2;
                        ByteArrayInputStream byteArrayInputStream3 = byteArrayInputStream2;
                        th = th;
                        byteArrayInputStream = byteArrayInputStream3;
                        if (byteArrayInputStream != null) {
                            try {
                                byteArrayInputStream.close();
                            } catch (Exception e11) {
                                m13602b(e11);
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    ByteArrayInputStream byteArrayInputStream32 = byteArrayInputStream2;
                    th = th;
                    byteArrayInputStream = byteArrayInputStream32;
                    if (byteArrayInputStream != null) {
                    }
                    throw th;
                }
            } catch (Exception e12) {
                m13602b(e12);
            }
        } catch (Exception e13) {
            e = e13;
        } catch (Throwable th4) {
            th = th4;
            if (byteArrayInputStream != null) {
            }
            throw th;
        }
    }

    static {
        new String(b.m13616a(new byte[]{InterfaceC3351j.a.f6125q0, InterfaceC3351j.a.f6141y0, 65, InterfaceC3351j.a.f6139x0, InterfaceC3351j.a.f6125q0, 84, 73, InterfaceC3351j.a.f6137w0, InterfaceC3351j.a.f6125q0, InterfaceC3351j.a.f6107h0, 73, 61}));
        new String(b.m13616a(new byte[]{90, InterfaceC3351j.a.f6109i0, 108, 106, 100, 87, 82, 112, 89, 87, 73, 61}));
    }

    /* renamed from: b */
    public static String m13601b(Context context) {
        d dVarM13595a = m13595a(context);
        return dVarM13595a != null ? dVarM13595a.m13623a() : "";
    }

    /* renamed from: d */
    public static String m13604d(String str) {
        return new String(b.m13616a(str.getBytes()));
    }

    /* renamed from: e */
    public final String m13613e(String str) {
        return "0";
    }

    /* renamed from: f */
    public final String m13614f(String str) {
        try {
            return Settings.System.getString(this.f13678b.getContentResolver(), str);
        } catch (Exception e10) {
            m13602b(e10);
            return null;
        }
    }

    public C4808d(Context context) throws Throwable {
        this.f13678b = context.getApplicationContext();
        m13612c();
    }

    /* renamed from: a */
    public static String m13598a(byte[] bArr) {
        if (bArr != null) {
            String str = "";
            for (byte b2 : bArr) {
                String hexString = Integer.toHexString(b2 & 255);
                str = hexString.length() == 1 ? str + "0" + hexString : str + hexString;
            }
            return str.toLowerCase();
        }
        throw new IllegalArgumentException("Argument b ( byte array ) is null! ");
    }

    /* renamed from: b */
    public final boolean m13611b(String str) {
        return this.f13678b.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
    }

    /* renamed from: b */
    public final d m13610b() {
        return d.m13621b(m13614f("com.baidu.deviceid"), m13614f("bd_setting_i"));
    }

    /* renamed from: a */
    public final String[] m13609a(Signature[] signatureArr) {
        int length = signatureArr.length;
        String[] strArr = new String[length];
        for (int i9 = 0; i9 < length; i9++) {
            strArr[i9] = m13598a(f.m13627a(signatureArr[i9].toByteArray()));
        }
        return strArr;
    }

    /* renamed from: a */
    public static byte[] m13600a(byte[] bArr, PublicKey publicKey) throws Exception {
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(2, publicKey);
        return cipher.doFinal(bArr);
    }

    /* renamed from: c */
    public static String m13603c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return "";
    }

    /* renamed from: a */
    public final List<c> m13606a(Intent intent, boolean z9) throws JSONException, PackageManager.NameNotFoundException {
        byte[] bArrM13600a;
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = this.f13678b.getPackageManager();
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
        if (listQueryBroadcastReceivers != null) {
            for (ResolveInfo resolveInfo : listQueryBroadcastReceivers) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                if (activityInfo != null && activityInfo.applicationInfo != null) {
                    try {
                        ActivityInfo activityInfo2 = resolveInfo.activityInfo;
                        Bundle bundle = packageManager.getReceiverInfo(new ComponentName(activityInfo2.packageName, activityInfo2.name), 128).metaData;
                        if (bundle != null) {
                            String string = bundle.getString("galaxy_data");
                            if (!TextUtils.isEmpty(string)) {
                                byte[] bArrM13616a = b.m13616a(string.getBytes("utf-8"));
                                JSONObject jSONObject = new JSONObject(new String(bArrM13616a));
                                c cVar = new c(null);
                                cVar.f13682c = jSONObject.getInt("priority");
                                cVar.f13680a = resolveInfo.activityInfo.applicationInfo;
                                if (this.f13678b.getPackageName().equals(resolveInfo.activityInfo.applicationInfo.packageName)) {
                                    cVar.f13681b = true;
                                }
                                if (z9) {
                                    String string2 = bundle.getString("galaxy_sf");
                                    if (!TextUtils.isEmpty(string2)) {
                                        PackageInfo packageInfo = packageManager.getPackageInfo(resolveInfo.activityInfo.applicationInfo.packageName, 64);
                                        JSONArray jSONArray = jSONObject.getJSONArray("sigs");
                                        int length = jSONArray.length();
                                        String[] strArr = new String[length];
                                        for (int i9 = 0; i9 < length; i9++) {
                                            strArr[i9] = jSONArray.getString(i9);
                                        }
                                        if (m13608a(strArr, m13609a(packageInfo.signatures)) && (bArrM13600a = m13600a(b.m13616a(string2.getBytes()), this.f13679c)) != null && Arrays.equals(bArrM13600a, f.m13627a(bArrM13616a))) {
                                            cVar.f13683d = true;
                                        }
                                    }
                                }
                                arrayList.add(cVar);
                            }
                        }
                    } catch (Exception e10) {
                        m13602b(e10);
                    }
                }
            }
        }
        Collections.sort(arrayList, new a(this));
        return arrayList;
    }

    /* renamed from: a */
    public final boolean m13608a(String[] strArr, String[] strArr2) {
        if (strArr == null || strArr2 == null || strArr.length != strArr2.length) {
            return false;
        }
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            hashSet.add(str);
        }
        HashSet hashSet2 = new HashSet();
        for (String str2 : strArr2) {
            hashSet2.add(str2);
        }
        return hashSet.equals(hashSet2);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m13596a(File file) throws Throwable {
        FileReader fileReader;
        FileReader fileReader2 = null;
        try {
            fileReader = new FileReader(file);
            try {
                try {
                    char[] cArr = new char[8192];
                    CharArrayWriter charArrayWriter = new CharArrayWriter();
                    while (true) {
                        int i9 = fileReader.read(cArr);
                        if (i9 > 0) {
                            charArrayWriter.write(cArr, 0, i9);
                        } else {
                            String string = charArrayWriter.toString();
                            try {
                                fileReader.close();
                                return string;
                            } catch (Exception e10) {
                                m13602b(e10);
                                return string;
                            }
                        }
                    }
                } catch (Exception e11) {
                    e = e11;
                    m13602b(e);
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                        } catch (Exception e12) {
                            m13602b(e12);
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                fileReader2 = fileReader;
                if (fileReader2 != null) {
                    try {
                        fileReader2.close();
                    } catch (Exception e13) {
                        m13602b(e13);
                    }
                }
                throw th;
            }
        } catch (Exception e14) {
            e = e14;
            fileReader = null;
        } catch (Throwable th2) {
            th = th2;
            if (fileReader2 != null) {
            }
            throw th;
        }
    }

    /* renamed from: a */
    public static d m13595a(Context context) {
        return new C4808d(context).m13605a();
    }

    /* renamed from: a */
    public final d m13605a() throws JSONException, PackageManager.NameNotFoundException {
        List<c> listM13606a = m13606a(new Intent("com.baidu.intent.action.GALAXY").setPackage(this.f13678b.getPackageName()), true);
        boolean z9 = false;
        if (listM13606a == null || listM13606a.size() == 0) {
            for (int i9 = 0; i9 < 3; i9++) {
            }
        } else {
            boolean z10 = listM13606a.get(0).f13683d;
            if (!z10) {
                for (int i10 = 0; i10 < 3; i10++) {
                }
            }
            z9 = z10;
        }
        File file = new File(this.f13678b.getFilesDir(), "libcuid.so");
        d dVarM13618a = file.exists() ? d.m13618a(m13603c(m13596a(file))) : null;
        if (dVarM13618a == null) {
            f13677a |= 16;
            List<c> listM13606a2 = m13606a(new Intent("com.baidu.intent.action.GALAXY"), z9);
            if (listM13606a2 != null) {
                File filesDir = this.f13678b.getFilesDir();
                String name = "files".equals(filesDir.getName()) ? "files" : filesDir.getName();
                for (c cVar : listM13606a2) {
                    if (!cVar.f13681b) {
                        File file2 = new File(new File(cVar.f13680a.dataDir, name), "libcuid.so");
                        if (file2.exists() && (dVarM13618a = d.m13618a(m13603c(m13596a(file2)))) != null) {
                            break;
                        }
                    }
                }
            }
        }
        if (dVarM13618a == null) {
            dVarM13618a = d.m13618a(m13603c(m13614f("com.baidu.deviceid.v2")));
        }
        boolean zM13611b = m13611b("android.permission.READ_EXTERNAL_STORAGE");
        if (dVarM13618a == null && zM13611b) {
            f13677a |= 2;
        }
        if (dVarM13618a == null) {
            f13677a |= 8;
            dVarM13618a = m13610b();
        }
        if (dVarM13618a == null && zM13611b) {
            f13677a |= 1;
            m13613e("");
        }
        m13607a(dVarM13618a);
        return dVarM13618a;
    }

    /* renamed from: a */
    public final boolean m13607a(d dVar) {
        if (dVar == null) {
            return false;
        }
        if (dVar.m13624b()) {
            dVar.f13685b = DeviceId.CUIDInfo.I_FIXED;
            return true;
        }
        if (!dVar.m13625c()) {
            return false;
        }
        dVar.f13685b = "0";
        return true;
    }
}
