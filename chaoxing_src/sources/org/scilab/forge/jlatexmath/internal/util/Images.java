package org.scilab.forge.jlatexmath.internal.util;

import w80.C41157c;
import z80.C41904a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class Images {
    public static double DISTANCE_THRESHOLD = 40.0d;

    private static double sqr(double d11) {
        return d11 * d11;
    }

    private Images() {
    }

    public static double distance(C41904a c41904a, C41904a c41904a2) {
        if (c41904a.m169438d() == c41904a2.m169438d() && c41904a.m169436b() == c41904a2.m169436b()) {
            int iM169438d = c41904a.m169438d();
            int iM169436b = c41904a.m169436b();
            double dSqr = 0.0d;
            for (int i11 = 0; i11 < iM169436b; i11++) {
                for (int i12 = 0; i12 < iM169438d; i12++) {
                    C41157c c41157c = new C41157c(c41904a.m169437c(i12, i11));
                    C41157c c41157c2 = new C41157c(c41904a2.m169437c(i12, i11));
                    dSqr += sqr(c41157c.m166540f() - c41157c2.m166540f()) + sqr(c41157c.m166537c() - c41157c2.m166537c()) + sqr(c41157c.m166539e() - c41157c2.m166539e()) + sqr(c41157c.m166536b() - c41157c2.m166536b());
                }
            }
            return Math.sqrt((dSqr / iM169436b) / iM169438d);
        }
        return -1.0d;
    }
}
