package com.alibaba.sdk.android.logger.p108a;

import android.util.Log;
import com.alibaba.sdk.android.logger.IObjectLogFormat;
import java.util.HashMap;

/* renamed from: com.alibaba.sdk.android.logger.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4404a {

    /* renamed from: a */
    private HashMap<Class, IObjectLogFormat> f9435a = new HashMap<>();

    /* renamed from: a */
    public String m11741a(Object obj) {
        if (obj == null) {
            return "null";
        }
        int i11 = 0;
        if (obj instanceof Object[]) {
            StringBuilder sb2 = new StringBuilder();
            Object[] objArr = (Object[]) obj;
            sb2.append("[");
            while (i11 < objArr.length) {
                if (i11 != 0) {
                    sb2.append(", ");
                }
                sb2.append(m11741a(objArr[i11]));
                i11++;
            }
            sb2.append("]");
            return sb2.toString();
        }
        if (obj instanceof short[]) {
            StringBuilder sb3 = new StringBuilder();
            short[] sArr = (short[]) obj;
            sb3.append("[");
            while (i11 < sArr.length) {
                if (i11 != 0) {
                    sb3.append(", ");
                }
                sb3.append((int) sArr[i11]);
                i11++;
            }
            sb3.append("]");
            return sb3.toString();
        }
        if (obj instanceof int[]) {
            StringBuilder sb4 = new StringBuilder();
            int[] iArr = (int[]) obj;
            sb4.append("[");
            while (i11 < iArr.length) {
                if (i11 != 0) {
                    sb4.append(", ");
                }
                sb4.append(iArr[i11]);
                i11++;
            }
            sb4.append("]");
            return sb4.toString();
        }
        if (obj instanceof long[]) {
            StringBuilder sb5 = new StringBuilder();
            long[] jArr = (long[]) obj;
            sb5.append("[");
            while (i11 < jArr.length) {
                if (i11 != 0) {
                    sb5.append(", ");
                }
                sb5.append(jArr[i11]);
                i11++;
            }
            sb5.append("]");
            return sb5.toString();
        }
        if (obj instanceof boolean[]) {
            StringBuilder sb6 = new StringBuilder();
            boolean[] zArr = (boolean[]) obj;
            sb6.append("[");
            while (i11 < zArr.length) {
                if (i11 != 0) {
                    sb6.append(", ");
                }
                sb6.append(zArr[i11]);
                i11++;
            }
            sb6.append("]");
            return sb6.toString();
        }
        if (obj instanceof char[]) {
            StringBuilder sb7 = new StringBuilder();
            char[] cArr = (char[]) obj;
            sb7.append("[");
            while (i11 < cArr.length) {
                if (i11 != 0) {
                    sb7.append(", ");
                }
                sb7.append(cArr[i11]);
                i11++;
            }
            sb7.append("]");
            return sb7.toString();
        }
        if (obj instanceof float[]) {
            StringBuilder sb8 = new StringBuilder();
            float[] fArr = (float[]) obj;
            sb8.append("[");
            while (i11 < fArr.length) {
                if (i11 != 0) {
                    sb8.append(", ");
                }
                sb8.append(fArr[i11]);
                i11++;
            }
            sb8.append("]");
            return sb8.toString();
        }
        if (obj instanceof double[]) {
            StringBuilder sb9 = new StringBuilder();
            double[] dArr = (double[]) obj;
            sb9.append("[");
            while (i11 < dArr.length) {
                if (i11 != 0) {
                    sb9.append(", ");
                }
                sb9.append(dArr[i11]);
                i11++;
            }
            sb9.append("]");
            return sb9.toString();
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof Throwable) {
                return Log.getStackTraceString((Throwable) obj);
            }
            IObjectLogFormat iObjectLogFormat = this.f9435a.get(obj.getClass());
            return iObjectLogFormat != null ? iObjectLogFormat.format(obj) : obj.toString();
        }
        StringBuilder sb10 = new StringBuilder();
        byte[] bArr = (byte[]) obj;
        sb10.append("[");
        while (i11 < bArr.length) {
            if (i11 != 0) {
                sb10.append(", ");
            }
            sb10.append((int) bArr[i11]);
            i11++;
        }
        sb10.append("]");
        return sb10.toString();
    }

    /* renamed from: a */
    public <T> void m11742a(Class<T> cls, IObjectLogFormat<T> iObjectLogFormat) {
        this.f9435a.put(cls, iObjectLogFormat);
    }
}
