package com.alibaba.sdk.android.logger.p075a;

import android.util.Log;
import com.alibaba.sdk.android.logger.IObjectLogFormat;
import java.util.HashMap;

/* renamed from: com.alibaba.sdk.android.logger.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3878a {

    /* renamed from: a */
    private HashMap<Class, IObjectLogFormat> f7708a = new HashMap<>();

    /* renamed from: a */
    public String m8459a(Object obj) {
        if (obj == null) {
            return "null";
        }
        int i9 = 0;
        if (obj instanceof Object[]) {
            StringBuilder sb = new StringBuilder();
            Object[] objArr = (Object[]) obj;
            sb.append("[");
            while (i9 < objArr.length) {
                if (i9 != 0) {
                    sb.append(", ");
                }
                sb.append(m8459a(objArr[i9]));
                i9++;
            }
            sb.append("]");
            return sb.toString();
        }
        if (obj instanceof short[]) {
            StringBuilder sb2 = new StringBuilder();
            short[] sArr = (short[]) obj;
            sb2.append("[");
            while (i9 < sArr.length) {
                if (i9 != 0) {
                    sb2.append(", ");
                }
                sb2.append((int) sArr[i9]);
                i9++;
            }
            sb2.append("]");
            return sb2.toString();
        }
        if (obj instanceof int[]) {
            StringBuilder sb3 = new StringBuilder();
            int[] iArr = (int[]) obj;
            sb3.append("[");
            while (i9 < iArr.length) {
                if (i9 != 0) {
                    sb3.append(", ");
                }
                sb3.append(iArr[i9]);
                i9++;
            }
            sb3.append("]");
            return sb3.toString();
        }
        if (obj instanceof long[]) {
            StringBuilder sb4 = new StringBuilder();
            long[] jArr = (long[]) obj;
            sb4.append("[");
            while (i9 < jArr.length) {
                if (i9 != 0) {
                    sb4.append(", ");
                }
                sb4.append(jArr[i9]);
                i9++;
            }
            sb4.append("]");
            return sb4.toString();
        }
        if (obj instanceof boolean[]) {
            StringBuilder sb5 = new StringBuilder();
            boolean[] zArr = (boolean[]) obj;
            sb5.append("[");
            while (i9 < zArr.length) {
                if (i9 != 0) {
                    sb5.append(", ");
                }
                sb5.append(zArr[i9]);
                i9++;
            }
            sb5.append("]");
            return sb5.toString();
        }
        if (obj instanceof char[]) {
            StringBuilder sb6 = new StringBuilder();
            char[] cArr = (char[]) obj;
            sb6.append("[");
            while (i9 < cArr.length) {
                if (i9 != 0) {
                    sb6.append(", ");
                }
                sb6.append(cArr[i9]);
                i9++;
            }
            sb6.append("]");
            return sb6.toString();
        }
        if (obj instanceof float[]) {
            StringBuilder sb7 = new StringBuilder();
            float[] fArr = (float[]) obj;
            sb7.append("[");
            while (i9 < fArr.length) {
                if (i9 != 0) {
                    sb7.append(", ");
                }
                sb7.append(fArr[i9]);
                i9++;
            }
            sb7.append("]");
            return sb7.toString();
        }
        if (obj instanceof double[]) {
            StringBuilder sb8 = new StringBuilder();
            double[] dArr = (double[]) obj;
            sb8.append("[");
            while (i9 < dArr.length) {
                if (i9 != 0) {
                    sb8.append(", ");
                }
                sb8.append(dArr[i9]);
                i9++;
            }
            sb8.append("]");
            return sb8.toString();
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof Throwable) {
                return Log.getStackTraceString((Throwable) obj);
            }
            IObjectLogFormat iObjectLogFormat = this.f7708a.get(obj.getClass());
            return iObjectLogFormat != null ? iObjectLogFormat.format(obj) : obj.toString();
        }
        StringBuilder sb9 = new StringBuilder();
        byte[] bArr = (byte[]) obj;
        sb9.append("[");
        while (i9 < bArr.length) {
            if (i9 != 0) {
                sb9.append(", ");
            }
            sb9.append((int) bArr[i9]);
            i9++;
        }
        sb9.append("]");
        return sb9.toString();
    }

    /* renamed from: a */
    public <T> void m8460a(Class<T> cls, IObjectLogFormat<T> iObjectLogFormat) {
        this.f7708a.put(cls, iObjectLogFormat);
    }
}
