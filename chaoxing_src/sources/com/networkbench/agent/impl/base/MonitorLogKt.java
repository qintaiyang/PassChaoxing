package com.networkbench.agent.impl.base;

import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class MonitorLogKt {
    public static final int runIfDebug(@NotNull InterfaceC39199a<Integer> block) {
        C35645f0.m144276p(block, "block");
        if (MonitorBuildConfig.getDEBUG()) {
            return block.invoke().intValue();
        }
        return -1;
    }

    public static final int runIfDebugReal(@NotNull String tag, @NotNull String msg, int i11) {
        C35645f0.m144276p(tag, "tag");
        C35645f0.m144276p(msg, "msg");
        if (!MonitorBuildConfig.getDEBUG()) {
            return -1;
        }
        int i12 = 4;
        if (msg.length() <= 4000) {
            if (i11 == 1) {
                android.util.Log.v(tag, msg);
                return 0;
            }
            if (i11 == 2) {
                android.util.Log.i(tag, msg);
                return 0;
            }
            if (i11 == 3) {
                android.util.Log.d(tag, msg);
                return 0;
            }
            if (i11 == 4) {
                android.util.Log.w(tag, msg);
                return 0;
            }
            if (i11 != 5) {
                return 0;
            }
            android.util.Log.e(tag, msg);
            return 0;
        }
        int length = msg.length() / 4000;
        if (length < 0) {
            return 0;
        }
        int i13 = 0;
        while (true) {
            int i14 = i13 + 1;
            int i15 = i14 * 4000;
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 != i12) {
                            if (i11 == 5) {
                                if (i15 >= msg.length()) {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append("chunk ");
                                    sb2.append(i13);
                                    sb2.append(" of ");
                                    sb2.append(length);
                                    sb2.append(Constants.COLON_SEPARATOR);
                                    String strSubstring = msg.substring(i13 * 4000);
                                    C35645f0.m144275o(strSubstring, "(this as java.lang.String).substring(startIndex)");
                                    sb2.append(strSubstring);
                                    android.util.Log.e(tag, sb2.toString());
                                } else {
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append("chunk ");
                                    sb3.append(i13);
                                    sb3.append(" of ");
                                    sb3.append(length);
                                    sb3.append(Constants.COLON_SEPARATOR);
                                    String strSubstring2 = msg.substring(i13 * 4000, i15);
                                    C35645f0.m144275o(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                    sb3.append(strSubstring2);
                                    android.util.Log.e(tag, sb3.toString());
                                }
                            }
                        } else if (i15 >= msg.length()) {
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append("chunk ");
                            sb4.append(i13);
                            sb4.append(" of ");
                            sb4.append(length);
                            sb4.append(Constants.COLON_SEPARATOR);
                            String strSubstring3 = msg.substring(i13 * 4000);
                            C35645f0.m144275o(strSubstring3, "(this as java.lang.String).substring(startIndex)");
                            sb4.append(strSubstring3);
                            android.util.Log.w(tag, sb4.toString());
                        } else {
                            StringBuilder sb5 = new StringBuilder();
                            sb5.append("chunk ");
                            sb5.append(i13);
                            sb5.append(" of ");
                            sb5.append(length);
                            sb5.append(Constants.COLON_SEPARATOR);
                            String strSubstring4 = msg.substring(i13 * 4000, i15);
                            C35645f0.m144275o(strSubstring4, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                            sb5.append(strSubstring4);
                            android.util.Log.w(tag, sb5.toString());
                        }
                    } else if (i15 >= msg.length()) {
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append("chunk ");
                        sb6.append(i13);
                        sb6.append(" of ");
                        sb6.append(length);
                        sb6.append(Constants.COLON_SEPARATOR);
                        String strSubstring5 = msg.substring(i13 * 4000);
                        C35645f0.m144275o(strSubstring5, "(this as java.lang.String).substring(startIndex)");
                        sb6.append(strSubstring5);
                        android.util.Log.d(tag, sb6.toString());
                    } else {
                        StringBuilder sb7 = new StringBuilder();
                        sb7.append("chunk ");
                        sb7.append(i13);
                        sb7.append(" of ");
                        sb7.append(length);
                        sb7.append(Constants.COLON_SEPARATOR);
                        String strSubstring6 = msg.substring(i13 * 4000, i15);
                        C35645f0.m144275o(strSubstring6, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        sb7.append(strSubstring6);
                        android.util.Log.d(tag, sb7.toString());
                    }
                } else if (i15 >= msg.length()) {
                    StringBuilder sb8 = new StringBuilder();
                    sb8.append("chunk ");
                    sb8.append(i13);
                    sb8.append(" of ");
                    sb8.append(length);
                    sb8.append(Constants.COLON_SEPARATOR);
                    String strSubstring7 = msg.substring(i13 * 4000);
                    C35645f0.m144275o(strSubstring7, "(this as java.lang.String).substring(startIndex)");
                    sb8.append(strSubstring7);
                    android.util.Log.i(tag, sb8.toString());
                } else {
                    StringBuilder sb9 = new StringBuilder();
                    sb9.append("chunk ");
                    sb9.append(i13);
                    sb9.append(" of ");
                    sb9.append(length);
                    sb9.append(Constants.COLON_SEPARATOR);
                    String strSubstring8 = msg.substring(i13 * 4000, i15);
                    C35645f0.m144275o(strSubstring8, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    sb9.append(strSubstring8);
                    android.util.Log.i(tag, sb9.toString());
                }
            } else if (i15 >= msg.length()) {
                StringBuilder sb10 = new StringBuilder();
                sb10.append("chunk ");
                sb10.append(i13);
                sb10.append(" of ");
                sb10.append(length);
                sb10.append(Constants.COLON_SEPARATOR);
                String strSubstring9 = msg.substring(i13 * 4000);
                C35645f0.m144275o(strSubstring9, "(this as java.lang.String).substring(startIndex)");
                sb10.append(strSubstring9);
                android.util.Log.v(tag, sb10.toString());
            } else {
                StringBuilder sb11 = new StringBuilder();
                sb11.append("chunk ");
                sb11.append(i13);
                sb11.append(" of ");
                sb11.append(length);
                sb11.append(Constants.COLON_SEPARATOR);
                String strSubstring10 = msg.substring(i13 * 4000, i15);
                C35645f0.m144275o(strSubstring10, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                sb11.append(strSubstring10);
                android.util.Log.v(tag, sb11.toString());
            }
            if (i13 == length) {
                return 0;
            }
            i13 = i14;
            i12 = 4;
        }
    }
}
