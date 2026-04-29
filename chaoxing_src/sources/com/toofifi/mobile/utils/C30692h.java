package com.toofifi.mobile.utils;

import android.content.Context;
import android.database.Cursor;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import com.alibaba.android.arouter.utils.C3734b;
import com.toofifi.mobile.base.C30496d;
import com.toofifi.mobile.p456ui.activity.VideoAudioListActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import t20.C40134e;
import t20.C40137h;
import u20.InterfaceC40426f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.utils.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30692h {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.utils.h$a */
    public static class a {

        /* renamed from: a */
        public int f117357a = 0;
    }

    /* renamed from: a */
    public static int m124482a(int i11, byte[] bArr, a aVar) {
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i12 <<= 1;
            int i14 = aVar.f117357a;
            if ((bArr[i14 / 8] & (128 >> (i14 % 8))) != 0) {
                i12++;
            }
            aVar.f117357a = i14 + 1;
        }
        return i12;
    }

    /* renamed from: e */
    public static int m124486e(byte[] bArr, int[] iArr, int[] iArr2, int[] iArr3) {
        try {
            return m124485d(bArr, 0, iArr, iArr2, iArr3);
        } catch (Exception e11) {
            if (!Log.isLoggable("analyzeSps", 2)) {
                return -1;
            }
            e11.printStackTrace();
            return -1;
        }
    }

    /* renamed from: i */
    public static int m124490i(byte[] bArr, int i11, a aVar) {
        int i12;
        int i13 = 0;
        while (true) {
            i12 = aVar.f117357a;
            if (i12 >= i11 * 8 || (bArr[i12 / 8] & (128 >> (i12 % 8))) != 0) {
                break;
            }
            i13++;
            aVar.f117357a = i12 + 1;
        }
        aVar.f117357a = i12 + 1;
        int i14 = 0;
        for (int i15 = 0; i15 < i13; i15++) {
            i14 <<= 1;
            int i16 = aVar.f117357a;
            if ((bArr[i16 / 8] & (128 >> (i16 % 8))) != 0) {
                i14++;
            }
            aVar.f117357a = i16 + 1;
        }
        return ((1 << i13) - 1) + i14;
    }

    /* renamed from: b */
    public static int m124483b(byte[] bArr, int i11) {
        if (i11 + 4 < bArr.length && bArr[i11] == 0 && bArr[i11 + 1] == 0 && bArr[i11 + 2] == 0 && bArr[i11 + 3] == 1) {
            return 4;
        }
        return (i11 + 3 < bArr.length && bArr[i11] == 0 && bArr[i11 + 1] == 0 && bArr[i11 + 2] == 1) ? 3 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0152  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m124485d(byte[] bArr, int i11, int[] iArr, int[] iArr2, int[] iArr3) {
        int i12;
        int iM124490i;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int iM124483b = m124483b(bArr, i11) + i11;
        int i18 = iM124483b == i11 ? 0 : bArr[iM124483b] & 31;
        if (i18 != 7) {
            return i18;
        }
        int i19 = iM124483b;
        while (true) {
            if (i19 >= bArr.length) {
                i12 = 0;
                break;
            }
            if (m124483b(bArr, i19) > 0) {
                i12 = i19 - 1;
                break;
            }
            i19++;
        }
        if (i12 == 0) {
            return 0;
        }
        a aVar = new a();
        int i21 = (i12 - iM124483b) + 1;
        byte[] bArr2 = new byte[i21];
        System.arraycopy(bArr, iM124483b, bArr2, 0, i21);
        m124482a(1, bArr2, aVar);
        m124482a(2, bArr2, aVar);
        if (m124482a(5, bArr2, aVar) != 7) {
            return 0;
        }
        int iM124482a = m124482a(8, bArr2, aVar);
        m124482a(1, bArr2, aVar);
        m124482a(1, bArr2, aVar);
        m124482a(1, bArr2, aVar);
        m124482a(1, bArr2, aVar);
        m124482a(4, bArr2, aVar);
        m124482a(8, bArr2, aVar);
        m124490i(bArr2, i21, aVar);
        if (iM124482a == 100 || iM124482a == 110 || iM124482a == 122 || iM124482a == 144) {
            iM124490i = m124490i(bArr2, i21, aVar);
            if (iM124490i == 3) {
                m124482a(1, bArr2, aVar);
            }
            m124490i(bArr2, i21, aVar);
            m124490i(bArr2, i21, aVar);
            m124482a(1, bArr2, aVar);
            int[] iArr4 = new int[8];
            if (m124482a(1, bArr2, aVar) > 0) {
                for (int i22 = 0; i22 < 8; i22++) {
                    iArr4[i22] = m124482a(1, bArr2, aVar);
                }
            }
        } else {
            iM124490i = 0;
        }
        m124490i(bArr2, i21, aVar);
        int iM124490i2 = m124490i(bArr2, i21, aVar);
        if (iM124490i2 == 0) {
            m124490i(bArr2, i21, aVar);
        } else if (iM124490i2 == 1) {
            m124482a(1, bArr2, aVar);
            m124484c(bArr2, i21, aVar);
            m124484c(bArr2, i21, aVar);
            int iM124490i3 = m124490i(bArr2, i21, aVar);
            int[] iArr5 = new int[iM124490i3];
            for (int i23 = 0; i23 < iM124490i3; i23++) {
                iArr5[i23] = m124484c(bArr2, i21, aVar);
            }
        }
        m124490i(bArr2, i21, aVar);
        m124482a(1, bArr2, aVar);
        int iM124490i4 = m124490i(bArr2, i21, aVar);
        int iM124490i5 = m124490i(bArr2, i21, aVar);
        int i24 = (iM124490i4 + 1) * 16;
        iArr[0] = i24;
        int i25 = (iM124490i5 + 1) * 16;
        iArr[1] = i25;
        if (iArr3 != null && iArr3.length > 1) {
            iArr3[0] = i24;
            iArr3[1] = i25;
        }
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iM124482a2 = m124482a(1, bArr2, aVar);
        if (iM124482a2 == 0) {
            m124482a(1, bArr2, aVar);
        }
        m124482a(1, bArr2, aVar);
        if (m124482a(1, bArr2, aVar) > 0) {
            int iM124490i6 = m124490i(bArr2, i21, aVar);
            int iM124490i7 = m124490i(bArr2, i21, aVar);
            int iM124490i8 = m124490i(bArr2, i21, aVar);
            int iM124490i9 = m124490i(bArr2, i21, aVar);
            i13 = 7;
            if (iArr2.length > 3) {
                iArr2[0] = iM124490i6 * 2;
                iArr2[1] = iM124490i7 * 2;
                iArr2[2] = iM124490i8 * 2;
                iArr2[3] = iM124490i9 * 2;
            }
            if (iM124490i != 0) {
                if (1 == iM124490i) {
                    i14 = (2 - iM124482a2) * 2;
                } else {
                    if (2 == iM124490i) {
                        i14 = 2 - iM124482a2;
                    }
                    i14 = 2 - iM124482a2;
                    i15 = 1;
                    i16 = iArr[0] - (i15 * (iM124490i6 + iM124490i7));
                    iArr[0] = i16;
                    i17 = iArr[1] - (i14 * (iM124490i8 + iM124490i9));
                    iArr[1] = i17;
                    if (iArr3 != null && iArr3.length > 3) {
                        iArr3[2] = i16;
                        iArr3[3] = i17;
                    }
                    iArr[0] = i16 - (i16 % 16);
                    iArr[1] = i17 - (i17 % 2);
                }
                i15 = 2;
                i16 = iArr[0] - (i15 * (iM124490i6 + iM124490i7));
                iArr[0] = i16;
                i17 = iArr[1] - (i14 * (iM124490i8 + iM124490i9));
                iArr[1] = i17;
                if (iArr3 != null) {
                    iArr3[2] = i16;
                    iArr3[3] = i17;
                }
                iArr[0] = i16 - (i16 % 16);
                iArr[1] = i17 - (i17 % 2);
            } else {
                i14 = 2 - iM124482a2;
                i15 = 1;
                i16 = iArr[0] - (i15 * (iM124490i6 + iM124490i7));
                iArr[0] = i16;
                i17 = iArr[1] - (i14 * (iM124490i8 + iM124490i9));
                iArr[1] = i17;
                if (iArr3 != null) {
                }
                iArr[0] = i16 - (i16 % 16);
                iArr[1] = i17 - (i17 % 2);
            }
        } else {
            i13 = 7;
        }
        if (m124482a(1, bArr2, aVar) > 0) {
            if (m124482a(1, bArr2, aVar) > 0 && m124482a(8, bArr2, aVar) == 255) {
                m124482a(16, bArr2, aVar);
                m124482a(16, bArr2, aVar);
            }
            if (m124482a(1, bArr2, aVar) > 0) {
                m124482a(1, bArr2, aVar);
            }
            if (m124482a(1, bArr2, aVar) > 0) {
                m124482a(3, bArr2, aVar);
                m124482a(1, bArr2, aVar);
                if (m124482a(1, bArr2, aVar) > 0) {
                    m124482a(8, bArr2, aVar);
                    m124482a(8, bArr2, aVar);
                    m124482a(8, bArr2, aVar);
                }
            }
            if (m124482a(1, bArr2, aVar) > 0) {
                m124490i(bArr2, i21, aVar);
                m124490i(bArr2, i21, aVar);
            }
            if (m124482a(1, bArr2, aVar) > 0) {
                int iM124482a3 = m124482a(32, bArr2, aVar) / m124482a(32, bArr2, aVar);
                if (m124482a(1, bArr2, aVar) > 0) {
                    iM124482a3 /= 2;
                }
                if (iArr3 != null && iArr3.length > 4) {
                    iArr3[4] = iM124482a3;
                }
            }
        }
        return i13;
    }

    /* renamed from: f */
    public static List<C40134e> m124487f(Context context) {
        int i11;
        long j11;
        int iLastIndexOf;
        int i12;
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = context.getContentResolver().query(MediaStore.Files.getContentUri("external"), new String[]{"_id", "_data", "_size", "date_modified"}, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        cursorQuery.getColumnIndex("_data");
        int columnIndex = cursorQuery.getColumnIndex("_size");
        int columnIndex2 = cursorQuery.getColumnIndex("_data");
        int columnIndex3 = cursorQuery.getColumnIndex("_id");
        int columnIndex4 = cursorQuery.getColumnIndex("date_modified");
        cursorQuery.getCount();
        while (cursorQuery.moveToNext()) {
            String string = cursorQuery.getString(columnIndex2);
            if (C30690f.m124479g(string)) {
                try {
                    j11 = cursorQuery.getLong(columnIndex);
                    iLastIndexOf = string.lastIndexOf(C3734b.f7400h);
                } catch (Exception e11) {
                    e = e11;
                    i11 = columnIndex;
                }
                if (iLastIndexOf != -1) {
                    String strSubstring = string.substring(iLastIndexOf + 1, string.length());
                    if (strSubstring.contains("doc")) {
                        i12 = 1;
                    } else if (strSubstring.contains("xls")) {
                        i12 = 2;
                    } else if (strSubstring.contains("ppt")) {
                        i12 = 3;
                    } else if (strSubstring.contains("pdf")) {
                        i12 = 4;
                    } else if (strSubstring.contains("txt")) {
                        i12 = 5;
                    }
                    int iLastIndexOf2 = string.lastIndexOf(File.separator);
                    if (iLastIndexOf2 != -1) {
                        String strSubstring2 = string.substring(iLastIndexOf2 + 1, string.length());
                        int i13 = cursorQuery.getInt(columnIndex3);
                        i11 = columnIndex;
                        try {
                            long j12 = cursorQuery.getLong(columnIndex4);
                            Log.e("ThumbUtils", "id = " + i13 + " , size = " + j11 + " , displayName = " + strSubstring2 + " , path = " + string + " , modified_date = " + j12);
                            arrayList.add(new C40134e(i13, strSubstring2, "", string, j11, j12, i12));
                        } catch (Exception e12) {
                            e = e12;
                        }
                        try {
                            Collections.sort(arrayList, new C30699o(null));
                        } catch (Exception e13) {
                            e = e13;
                            e.printStackTrace();
                            columnIndex = i11;
                        }
                        columnIndex = i11;
                    }
                }
            }
        }
        cursorQuery.close();
        Log.e("ThumbUtils", "after getFilesByType files.size = " + arrayList.size());
        return arrayList;
    }

    /* renamed from: g */
    public static void m124488g(Context context, HashMap<String, C40137h> map) {
        if (map == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        map.clear();
        if (!Environment.getExternalStorageState().equals("mounted")) {
            Log.e("ThumbUtils", "have no videos !!!");
        } else {
            C30496d.m123640d().m123647h(VideoAudioListActivity.class.hashCode(), InterfaceC40426f.f147481Y);
            new Thread(new RunnableC30698n(applicationContext, map)).start();
        }
    }

    /* renamed from: h */
    public static void m124489h(Context context, LinkedHashMap<String, C40137h> linkedHashMap) {
        if (linkedHashMap == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        linkedHashMap.clear();
        if (!Environment.getExternalStorageState().equals("mounted")) {
            Log.e("ThumbUtils", "have no pictures !!!");
        } else {
            C30496d.m123640d().m123646g(InterfaceC40426f.f147481Y);
            new Thread(new RunnableC30696l(applicationContext, linkedHashMap)).start();
        }
    }

    /* renamed from: j */
    public static void m124491j(Context context, HashMap<String, C40137h> map) {
        if (map == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        map.clear();
        if (!Environment.getExternalStorageState().equals("mounted")) {
            Log.e("ThumbUtils", "have no videos !!!");
        } else {
            C30496d.m123640d().m123647h(VideoAudioListActivity.class.hashCode(), InterfaceC40426f.f147481Y);
            new Thread(new RunnableC30697m(applicationContext, map)).start();
        }
    }

    /* renamed from: c */
    public static int m124484c(byte[] bArr, int i11, a aVar) {
        int iM124490i = m124490i(bArr, i11, aVar);
        int iCeil = (int) Math.ceil(iM124490i / 2.0f);
        if (iM124490i % 2 == 0) {
            return -iCeil;
        }
        return iCeil;
    }
}
