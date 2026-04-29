package p1088xj;

import android.app.Application;
import android.content.Context;
import android.net.ConnectivityManager;
import android.telephony.TelephonyManager;
import com.chaoxing.library.app.C8104e;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xj.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C41412d {
    /* renamed from: c */
    public static boolean m167713c(Context context) {
        try {
            Method declaredMethod = ConnectivityManager.class.getDeclaredMethod("getMobileDataEnabled", null);
            declaredMethod.setAccessible(true);
            return ((Boolean) declaredMethod.invoke((ConnectivityManager) context.getSystemService("connectivity"), null)).booleanValue();
        } catch (Throwable th2) {
            th2.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    public static int m167711a() {
        if (!m167712b()) {
            return -1;
        }
        Application applicationM30979m = C8104e.m30969l().m30979m();
        if (!m167713c(applicationM30979m)) {
            return -2;
        }
        String simOperator = ((TelephonyManager) applicationM30979m.getSystemService("phone")).getSimOperator();
        if (!"46001".equals(simOperator) && !"46006".equals(simOperator) && !"46009".equals(simOperator)) {
            if (!"46000".equals(simOperator) && !"46002".equals(simOperator) && !"46004".equals(simOperator) && !"46007".equals(simOperator)) {
                if (!"46003".equals(simOperator) && !"46005".equals(simOperator) && !"46011".equals(simOperator)) {
                    return 0;
                }
                return 3;
            }
            return 1;
        }
        return 2;
    }

    /* renamed from: b */
    public static boolean m167712b() {
        if (((TelephonyManager) C8104e.m30969l().m30979m().getSystemService("phone")).getSimState() == 5) {
            return true;
        }
        return false;
    }
}
