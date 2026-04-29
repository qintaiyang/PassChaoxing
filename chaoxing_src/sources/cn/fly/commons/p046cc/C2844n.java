package cn.fly.commons.p046cc;

import android.os.Parcelable;
import cn.fly.commons.p043a.C2797l;
import cn.fly.tools.utils.C3006g;
import java.util.List;
import java.util.Map;

/* renamed from: cn.fly.commons.cc.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2844n implements InterfaceC2849s<C2844n> {
    @Override // cn.fly.commons.p046cc.InterfaceC2849s
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo3357a(C2844n c2844n, Class<C2844n> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        if (objArr == null) {
            return false;
        }
        if (C2797l.m3050a("002kAgj").equals(str)) {
            if (objArr.length == 2) {
                C3006g.m4981a().m5004a((String) objArr[0], (String) objArr[1]);
            } else if (objArr.length == 3) {
                C3006g.m4981a().m5005a((String) objArr[0], (String) objArr[1], ((Long) objArr[2]).longValue());
            }
        } else if ("pbl".equals(str)) {
            if (objArr.length == 2) {
                C3006g.m4981a().m4994a((String) objArr[0], (Boolean) objArr[1]);
            } else if (objArr.length == 3) {
                C3006g.m4981a().m4995a((String) objArr[0], (Boolean) objArr[1], ((Long) objArr[2]).longValue());
            }
        } else if (C2797l.m3050a("002kh").equals(str)) {
            if (objArr.length == 2) {
                C3006g.m4981a().m5000a((String) objArr[0], (Long) objArr[1]);
            } else if (objArr.length == 3) {
                C3006g.m4981a().m5001a((String) objArr[0], (Long) objArr[1], ((Long) objArr[2]).longValue());
            }
        } else if ("pin".equals(str)) {
            if (objArr.length == 2) {
                C3006g.m4981a().m4998a((String) objArr[0], (Integer) objArr[1]);
            } else if (objArr.length == 3) {
                C3006g.m4981a().m4999a((String) objArr[0], (Integer) objArr[1], ((Long) objArr[2]).longValue());
            }
        } else if ("pdou".equals(str)) {
            if (objArr.length == 2) {
                C3006g.m4981a().m4996a((String) objArr[0], (Double) objArr[1]);
            } else if (objArr.length == 3) {
                C3006g.m4981a().m4997a((String) objArr[0], (Double) objArr[1], ((Long) objArr[2]).longValue());
            }
        } else if ("pparm".equals(str)) {
            if (objArr.length == 2) {
                C3006g.m4981a().m5008a((String) objArr[0], (Map) objArr[1]);
            } else if (objArr.length == 3) {
                C3006g.m4981a().m5009a((String) objArr[0], (Map) objArr[1], ((Long) objArr[2]).longValue());
            }
        } else if ("ppar".equals(str)) {
            if (objArr.length == 2) {
                C3006g.m4981a().m4992a((String) objArr[0], (Parcelable) objArr[1]);
            } else if (objArr.length == 3) {
                C3006g.m4981a().m4993a((String) objArr[0], (Parcelable) objArr[1], ((Long) objArr[2]).longValue());
            }
        } else if ("pparl".equals(str)) {
            if (objArr.length == 2) {
                C3006g.m4981a().m5006a((String) objArr[0], (List) objArr[1]);
            } else if (objArr.length == 3) {
                C3006g.m4981a().m5007a((String) objArr[0], (List) objArr[1], ((Long) objArr[2]).longValue());
            }
        } else if ("ppararr".equals(str)) {
            if (objArr.length == 2) {
                C3006g.m4981a().m5010a((String) objArr[0], (Parcelable[]) objArr[1]);
            } else if (objArr.length == 3) {
                C3006g.m4981a().m5011a((String) objArr[0], (Parcelable[]) objArr[1], ((Long) objArr[2]).longValue());
            }
        } else if ("p".equals(str)) {
            if (objArr.length == 2) {
                C3006g.m4981a().m5002a((String) objArr[0], objArr[1]);
            } else if (objArr.length == 3) {
                C3006g.m4981a().m5003a((String) objArr[0], objArr[1], ((Long) objArr[2]).longValue());
            }
        } else if ("g".equals(str)) {
            try {
                if (objArr.length == 1) {
                    objArr2[0] = C3006g.m4981a().m5027h((String) objArr[0]);
                } else if (objArr.length == 2) {
                    objArr2[0] = C3006g.m4981a().m5015b((String) objArr[0], objArr[1]);
                }
            } catch (Throwable th) {
                thArr[0] = th;
            }
        } else if ("gs".equals(str)) {
            try {
                if (objArr.length == 1) {
                    objArr2[0] = C3006g.m4981a().m5016b((String) objArr[0]);
                } else if (objArr.length == 2) {
                    objArr2[0] = C3006g.m4981a().m5019c((String) objArr[0], (String) objArr[1]);
                }
            } catch (Throwable th2) {
                thArr[0] = th2;
            }
        } else if ("gbl".equals(str)) {
            try {
                if (objArr.length == 1) {
                    objArr2[0] = Boolean.valueOf(C3006g.m4981a().m5021c((String) objArr[0]));
                } else if (objArr.length == 2) {
                    objArr2[0] = Boolean.valueOf(C3006g.m4981a().m5012a((String) objArr[0], ((Boolean) objArr[1]).booleanValue()));
                }
            } catch (Throwable th3) {
                thArr[0] = th3;
            }
        } else if ("gl".equals(str)) {
            try {
                if (objArr.length == 1) {
                    objArr2[0] = Long.valueOf(C3006g.m4981a().m5024e((String) objArr[0]));
                } else if (objArr.length == 2) {
                    objArr2[0] = Long.valueOf(C3006g.m4981a().m4986a((String) objArr[0], ((Long) objArr[1]).longValue()));
                }
            } catch (Throwable th4) {
                thArr[0] = th4;
            }
        } else if ("gin".equals(str)) {
            try {
                if (objArr.length == 1) {
                    objArr2[0] = Integer.valueOf(C3006g.m4981a().m5025f((String) objArr[0]));
                } else if (objArr.length == 2) {
                    objArr2[0] = Integer.valueOf(C3006g.m4981a().m4985a((String) objArr[0], ((Integer) objArr[1]).intValue()));
                }
            } catch (Throwable th5) {
                thArr[0] = th5;
            }
        } else if ("gdou".equals(str)) {
            try {
                if (objArr.length == 1) {
                    objArr2[0] = Double.valueOf(C3006g.m4981a().m5026g((String) objArr[0]));
                } else if (objArr.length == 2) {
                    objArr2[0] = Double.valueOf(C3006g.m4981a().m4984a((String) objArr[0], ((Double) objArr[1]).doubleValue()));
                }
            } catch (Throwable th6) {
                thArr[0] = th6;
            }
        } else if ("gpar".equals(str)) {
            try {
                if (objArr.length == 2) {
                    objArr2[0] = C3006g.m4981a().m4987a((String) objArr[0], (Class) objArr[1]);
                } else if (objArr.length == 3) {
                    objArr2[0] = C3006g.m4981a().m4988a((String) objArr[0], (Class<Class>) objArr[1], (Class) objArr[2]);
                }
            } catch (Throwable th7) {
                thArr[0] = th7;
            }
        } else if ("gparm".equals(str)) {
            try {
                if (objArr.length == 2) {
                    objArr2[0] = C3006g.m4981a().m5018b((String) objArr[0], (Class) objArr[1]);
                } else if (objArr.length == 3) {
                    objArr2[0] = C3006g.m4981a().m4991a((String) objArr[0], (Class) objArr[1], (Map) objArr[2]);
                }
            } catch (Throwable th8) {
                thArr[0] = th8;
            }
        } else if ("gparl".equals(str)) {
            try {
                if (objArr.length == 2) {
                    objArr2[0] = C3006g.m4981a().m5020c((String) objArr[0], (Class) objArr[1]);
                } else if (objArr.length == 3) {
                    objArr2[0] = C3006g.m4981a().m4990a((String) objArr[0], (Class) objArr[1], (List) objArr[2]);
                }
            } catch (Throwable th9) {
                thArr[0] = th9;
            }
        } else if ("gpararr".equals(str)) {
            try {
                if (objArr.length == 2) {
                    objArr2[0] = C3006g.m4981a().m5023d((String) objArr[0], (Class) objArr[1]);
                } else if (objArr.length == 3) {
                    objArr2[0] = C3006g.m4981a().m5013a((String) objArr[0], (Class) objArr[1], (Parcelable[]) objArr[2]);
                }
            } catch (Throwable th10) {
                thArr[0] = th10;
            }
        } else if ("rv".equals(str) && objArr.length == 1) {
            C3006g.m4981a().m5028i((String) objArr[0]);
        } else {
            thArr[0] = new IllegalArgumentException("wrp");
        }
        return true;
    }
}
