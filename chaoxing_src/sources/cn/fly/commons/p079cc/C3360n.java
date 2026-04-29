package cn.fly.commons.p079cc;

import android.os.Parcelable;
import cn.fly.commons.p076a.C3313l;
import cn.fly.tools.utils.C3522g;
import java.util.List;
import java.util.Map;
import p996uq.C40559g;

/* renamed from: cn.fly.commons.cc.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3360n implements InterfaceC3365s<C3360n> {
    @Override // cn.fly.commons.p079cc.InterfaceC3365s
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo6648a(C3360n c3360n, Class<C3360n> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        if (objArr == null) {
            return false;
        }
        if (C3313l.m6341a("002kAgj").equals(str)) {
            if (objArr.length == 2) {
                C3522g.m8272a().m8295a((String) objArr[0], (String) objArr[1]);
            } else if (objArr.length == 3) {
                C3522g.m8272a().m8296a((String) objArr[0], (String) objArr[1], ((Long) objArr[2]).longValue());
            }
        } else if ("pbl".equals(str)) {
            if (objArr.length == 2) {
                C3522g.m8272a().m8285a((String) objArr[0], (Boolean) objArr[1]);
            } else if (objArr.length == 3) {
                C3522g.m8272a().m8286a((String) objArr[0], (Boolean) objArr[1], ((Long) objArr[2]).longValue());
            }
        } else if (C3313l.m6341a("002kh").equals(str)) {
            if (objArr.length == 2) {
                C3522g.m8272a().m8291a((String) objArr[0], (Long) objArr[1]);
            } else if (objArr.length == 3) {
                C3522g.m8272a().m8292a((String) objArr[0], (Long) objArr[1], ((Long) objArr[2]).longValue());
            }
        } else if ("pin".equals(str)) {
            if (objArr.length == 2) {
                C3522g.m8272a().m8289a((String) objArr[0], (Integer) objArr[1]);
            } else if (objArr.length == 3) {
                C3522g.m8272a().m8290a((String) objArr[0], (Integer) objArr[1], ((Long) objArr[2]).longValue());
            }
        } else if ("pdou".equals(str)) {
            if (objArr.length == 2) {
                C3522g.m8272a().m8287a((String) objArr[0], (Double) objArr[1]);
            } else if (objArr.length == 3) {
                C3522g.m8272a().m8288a((String) objArr[0], (Double) objArr[1], ((Long) objArr[2]).longValue());
            }
        } else if ("pparm".equals(str)) {
            if (objArr.length == 2) {
                C3522g.m8272a().m8299a((String) objArr[0], (Map) objArr[1]);
            } else if (objArr.length == 3) {
                C3522g.m8272a().m8300a((String) objArr[0], (Map) objArr[1], ((Long) objArr[2]).longValue());
            }
        } else if ("ppar".equals(str)) {
            if (objArr.length == 2) {
                C3522g.m8272a().m8283a((String) objArr[0], (Parcelable) objArr[1]);
            } else if (objArr.length == 3) {
                C3522g.m8272a().m8284a((String) objArr[0], (Parcelable) objArr[1], ((Long) objArr[2]).longValue());
            }
        } else if ("pparl".equals(str)) {
            if (objArr.length == 2) {
                C3522g.m8272a().m8297a((String) objArr[0], (List) objArr[1]);
            } else if (objArr.length == 3) {
                C3522g.m8272a().m8298a((String) objArr[0], (List) objArr[1], ((Long) objArr[2]).longValue());
            }
        } else if ("ppararr".equals(str)) {
            if (objArr.length == 2) {
                C3522g.m8272a().m8301a((String) objArr[0], (Parcelable[]) objArr[1]);
            } else if (objArr.length == 3) {
                C3522g.m8272a().m8302a((String) objArr[0], (Parcelable[]) objArr[1], ((Long) objArr[2]).longValue());
            }
        } else if ("p".equals(str)) {
            if (objArr.length == 2) {
                C3522g.m8272a().m8293a((String) objArr[0], objArr[1]);
            } else if (objArr.length == 3) {
                C3522g.m8272a().m8294a((String) objArr[0], objArr[1], ((Long) objArr[2]).longValue());
            }
        } else if (C40559g.f147957g.equals(str)) {
            try {
                if (objArr.length == 1) {
                    objArr2[0] = C3522g.m8272a().m8318h((String) objArr[0]);
                } else if (objArr.length == 2) {
                    objArr2[0] = C3522g.m8272a().m8306b((String) objArr[0], objArr[1]);
                }
            } catch (Throwable th2) {
                thArr[0] = th2;
            }
        } else if ("gs".equals(str)) {
            try {
                if (objArr.length == 1) {
                    objArr2[0] = C3522g.m8272a().m8307b((String) objArr[0]);
                } else if (objArr.length == 2) {
                    objArr2[0] = C3522g.m8272a().m8310c((String) objArr[0], (String) objArr[1]);
                }
            } catch (Throwable th3) {
                thArr[0] = th3;
            }
        } else if ("gbl".equals(str)) {
            try {
                if (objArr.length == 1) {
                    objArr2[0] = Boolean.valueOf(C3522g.m8272a().m8312c((String) objArr[0]));
                } else if (objArr.length == 2) {
                    objArr2[0] = Boolean.valueOf(C3522g.m8272a().m8303a((String) objArr[0], ((Boolean) objArr[1]).booleanValue()));
                }
            } catch (Throwable th4) {
                thArr[0] = th4;
            }
        } else if ("gl".equals(str)) {
            try {
                if (objArr.length == 1) {
                    objArr2[0] = Long.valueOf(C3522g.m8272a().m8315e((String) objArr[0]));
                } else if (objArr.length == 2) {
                    objArr2[0] = Long.valueOf(C3522g.m8272a().m8277a((String) objArr[0], ((Long) objArr[1]).longValue()));
                }
            } catch (Throwable th5) {
                thArr[0] = th5;
            }
        } else if ("gin".equals(str)) {
            try {
                if (objArr.length == 1) {
                    objArr2[0] = Integer.valueOf(C3522g.m8272a().m8316f((String) objArr[0]));
                } else if (objArr.length == 2) {
                    objArr2[0] = Integer.valueOf(C3522g.m8272a().m8276a((String) objArr[0], ((Integer) objArr[1]).intValue()));
                }
            } catch (Throwable th6) {
                thArr[0] = th6;
            }
        } else if ("gdou".equals(str)) {
            try {
                if (objArr.length == 1) {
                    objArr2[0] = Double.valueOf(C3522g.m8272a().m8317g((String) objArr[0]));
                } else if (objArr.length == 2) {
                    objArr2[0] = Double.valueOf(C3522g.m8272a().m8275a((String) objArr[0], ((Double) objArr[1]).doubleValue()));
                }
            } catch (Throwable th7) {
                thArr[0] = th7;
            }
        } else if ("gpar".equals(str)) {
            try {
                if (objArr.length == 2) {
                    objArr2[0] = C3522g.m8272a().m8278a((String) objArr[0], (Class) objArr[1]);
                } else if (objArr.length == 3) {
                    objArr2[0] = C3522g.m8272a().m8279a((String) objArr[0], (Class<Class>) objArr[1], (Class) objArr[2]);
                }
            } catch (Throwable th8) {
                thArr[0] = th8;
            }
        } else if ("gparm".equals(str)) {
            try {
                if (objArr.length == 2) {
                    objArr2[0] = C3522g.m8272a().m8309b((String) objArr[0], (Class) objArr[1]);
                } else if (objArr.length == 3) {
                    objArr2[0] = C3522g.m8272a().m8282a((String) objArr[0], (Class) objArr[1], (Map) objArr[2]);
                }
            } catch (Throwable th9) {
                thArr[0] = th9;
            }
        } else if ("gparl".equals(str)) {
            try {
                if (objArr.length == 2) {
                    objArr2[0] = C3522g.m8272a().m8311c((String) objArr[0], (Class) objArr[1]);
                } else if (objArr.length == 3) {
                    objArr2[0] = C3522g.m8272a().m8281a((String) objArr[0], (Class) objArr[1], (List) objArr[2]);
                }
            } catch (Throwable th10) {
                thArr[0] = th10;
            }
        } else if ("gpararr".equals(str)) {
            try {
                if (objArr.length == 2) {
                    objArr2[0] = C3522g.m8272a().m8314d((String) objArr[0], (Class) objArr[1]);
                } else if (objArr.length == 3) {
                    objArr2[0] = C3522g.m8272a().m8304a((String) objArr[0], (Class) objArr[1], (Parcelable[]) objArr[2]);
                }
            } catch (Throwable th11) {
                thArr[0] = th11;
            }
        } else if ("rv".equals(str) && objArr.length == 1) {
            C3522g.m8272a().m8319i((String) objArr[0]);
        } else {
            thArr[0] = new IllegalArgumentException("wrp");
        }
        return true;
    }
}
