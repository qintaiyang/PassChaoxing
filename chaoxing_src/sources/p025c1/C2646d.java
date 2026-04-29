package p025c1;

import androidx.exifinterface.media.ExifInterface;
import com.alibaba.fastjson2.JSONException;
import com.baidu.entity.p099pb.PoiResult;
import java.util.function.Function;
import p179d1.InterfaceC5687r;
import p347t.C7227a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c1.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2646d implements Function {

    /* renamed from: a */
    public final Boolean f2062a;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002d  */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // java.util.function.Function
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object apply(Object obj) {
        if (obj == null) {
            return this.f2062a;
        }
        if (obj instanceof Boolean) {
            return obj;
        }
        ?? r12 = 0;
        if (obj instanceof Number) {
            return Boolean.valueOf(((Number) obj).intValue() == 1);
        }
        if (obj instanceof String) {
            String str = (String) obj;
            switch (str.hashCode()) {
                case 70:
                    if (!str.equals("F")) {
                        r12 = -1;
                        break;
                    }
                    break;
                case PoiResult.Contents.ADVERTISE_INFO_FIELD_NUMBER /* 78 */:
                    if (str.equals("N")) {
                        r12 = 1;
                        break;
                    }
                    break;
                case 84:
                    if (str.equals(ExifInterface.GPS_DIRECTION_TRUE)) {
                        r12 = 2;
                        break;
                    }
                    break;
                case InterfaceC5687r.f17507Q /* 89 */:
                    if (str.equals("Y")) {
                        r12 = 3;
                        break;
                    }
                    break;
                case 2497:
                    if (str.equals("NO")) {
                        r12 = 4;
                        break;
                    }
                    break;
                case 2529:
                    if (str.equals("No")) {
                        r12 = 5;
                        break;
                    }
                    break;
                case 3521:
                    if (str.equals("no")) {
                        r12 = 6;
                        break;
                    }
                    break;
                case 87751:
                    if (str.equals("YES")) {
                        r12 = 7;
                        break;
                    }
                    break;
                case 88775:
                    if (str.equals("Yes")) {
                        r12 = 8;
                        break;
                    }
                    break;
                case 119527:
                    if (str.equals("yes")) {
                        r12 = 9;
                        break;
                    }
                    break;
                case 2583950:
                    if (str.equals("TRUE")) {
                        r12 = 10;
                        break;
                    }
                    break;
                case 2615726:
                    if (str.equals("True")) {
                        r12 = 11;
                        break;
                    }
                    break;
                case 3392903:
                    if (str.equals("null")) {
                        r12 = 12;
                        break;
                    }
                    break;
                case 3569038:
                    if (str.equals(C7227a.f22670j)) {
                        r12 = 13;
                        break;
                    }
                    break;
                case 66658563:
                    if (str.equals("FALSE")) {
                        r12 = 14;
                        break;
                    }
                    break;
                case 67643651:
                    if (str.equals("False")) {
                        r12 = 15;
                        break;
                    }
                    break;
                case 97196323:
                    if (str.equals(C7227a.f22671k)) {
                        r12 = 16;
                        break;
                    }
                    break;
            }
            switch (r12) {
                case 0:
                case 1:
                case 4:
                case 5:
                case 6:
                case 14:
                case 15:
                case 16:
                    return Boolean.FALSE;
                case 2:
                case 3:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 13:
                    return Boolean.TRUE;
                case 12:
                    return this.f2062a;
            }
        }
        throw new JSONException("can not cast to Byte " + obj.getClass());
    }

    public C2646d(Boolean bool) {
        this.f2062a = bool;
    }
}
