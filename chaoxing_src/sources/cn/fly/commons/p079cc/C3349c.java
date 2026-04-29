package cn.fly.commons.p079cc;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import cn.fly.commons.C3388o;

/* renamed from: cn.fly.commons.cc.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3349c implements InterfaceC3365s<Context> {
    @Override // cn.fly.commons.p079cc.InterfaceC3365s
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo6648a(Context context, Class<Context> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        if (C3388o.m6899a("016LejXfiOelecfi*if+dfelTf=djdddiIcf").equals(str) && objArr.length == 1) {
            Object obj = objArr[0];
            if (obj instanceof String) {
                try {
                    objArr2[0] = context.getSystemService((String) obj);
                } catch (Throwable th2) {
                    objArr2[0] = null;
                    thArr[0] = th2;
                }
                return true;
            }
        }
        if ("getApplicationInfo".equals(str) && objArr.length == 0) {
            objArr2[0] = context.getApplicationInfo();
            return true;
        }
        if (C3388o.m6899a("018Sej2fiZeddk@eifei?gj9f,fidk@g4ddYf dj").equals(str) && objArr.length == 0) {
            objArr2[0] = context.getContentResolver();
            return true;
        }
        if (C3388o.m6899a("014=ej3fiFglXdc2ehJdNej3f(eg-dOdf9f").equals(str) && objArr.length == 0) {
            objArr2[0] = context.getPackageName();
            return true;
        }
        if (C3388o.m6899a("0174ej,fiJgl_dc:eh$d8ej!fChcZded+ej6fJdj").equals(str) && objArr.length == 0) {
            objArr2[0] = context.getPackageManager();
            return true;
        }
        if (C3388o.m6899a("013Gfi2id@djPi^fdGci'didddi0iCec").equals(str) && objArr.length == 1) {
            Object obj2 = objArr[0];
            if (obj2 instanceof Intent) {
                context.startActivity((Intent) obj2);
                return true;
            }
        }
        if (C3388o.m6899a("011GejFfi-gcdi%gfGfifldidj").equals(str)) {
            objArr2[0] = context.getFilesDir();
            return true;
        }
        if (C3388o.m6899a("009Nej5fiPfdfifi]fi=fi").equals(str)) {
            objArr2[0] = context.getAssets();
            return true;
        }
        if (C3388o.m6899a("019chfc6ehelUfg=efglZfRdjdfdififididkLe").equals(str) && objArr.length == 1) {
            Object obj3 = objArr[0];
            if (obj3 instanceof String) {
                if (Build.VERSION.SDK_INT >= 23) {
                    objArr2[0] = Integer.valueOf(context.checkSelfPermission((String) obj3));
                } else {
                    objArr2[0] = Integer.valueOf(context.getPackageManager().checkPermission((String) objArr[0], context.getPackageName()));
                }
                return true;
            }
        }
        if (C3388o.m6899a("011Fffdi(e-dcelIf6djdddi2cf").equals(str) && objArr.length == 3) {
            objArr2[0] = Boolean.valueOf(context.bindService((Intent) objArr[0], (ServiceConnection) objArr[1], ((Integer) objArr[2]).intValue()));
            return true;
        }
        if (C3388o.m6899a("013Jdg+e0ffdi4e=dcel=fDdjdddiQcf").equals(str) && objArr.length == 1) {
            Object obj4 = objArr[0];
            if (obj4 instanceof ServiceConnection) {
                context.unbindService((ServiceConnection) obj4);
                return true;
            }
        }
        return false;
    }
}
