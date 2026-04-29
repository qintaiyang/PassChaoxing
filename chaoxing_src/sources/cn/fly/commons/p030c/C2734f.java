package cn.fly.commons.p030c;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.text.TextUtils;
import cn.fly.commons.BinderC2794t;
import cn.fly.commons.p028a.C2714l;
import cn.fly.commons.p030c.AbstractC2736h;
import cn.fly.tools.FlyLog;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* renamed from: cn.fly.commons.c.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2734f extends AbstractC2736h {
    @Override // cn.fly.commons.p030c.AbstractC2736h
    /* renamed from: a */
    public Intent mo3024a() {
        Intent intent = new Intent();
        intent.setAction(C2714l.m2750a("028dAelegem9i^ejCiAel*f)elekemejedemgl?fQhiJe;ffedfmOgNekeeejRdg"));
        intent.setPackage(C2714l.m2750a("014d_elegemIi<ejJi>elIfCelekemejed"));
        return intent;
    }

    public C2734f(Context context) {
        super(context);
    }

    @Override // cn.fly.commons.p030c.AbstractC2736h
    /* renamed from: a */
    public AbstractC2736h.b mo3025a(IBinder iBinder) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        BinderC2794t binderC2794t = new BinderC2794t();
        binderC2794t.m3380a(countDownLatch);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            try {
                parcelObtain.writeInterfaceToken(C2714l.m2750a("042dIelegem;iOejIiZel!fAelekemHdh?elehedgj+gFekeeej.dgEemel8eEejedemffhigeffgmfmEg-ekeeej<dg"));
                parcelObtain.writeStrongBinder(binderC2794t);
                iBinder.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                countDownLatch.await(2000L, TimeUnit.MILLISECONDS);
                parcelObtain.recycle();
            } catch (Throwable th) {
                try {
                    FlyLog.getInstance().d(th);
                    parcelObtain.recycle();
                } catch (Throwable th2) {
                    try {
                        parcelObtain.recycle();
                        parcelObtain2.recycle();
                    } catch (Throwable unused) {
                    }
                    throw th2;
                }
            }
            parcelObtain2.recycle();
        } catch (Throwable unused2) {
        }
        FlyLog.getInstance().d("hord is null ? " + TextUtils.isEmpty(binderC2794t.m3381a()) + " cost " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
        if (TextUtils.isEmpty(binderC2794t.m3381a())) {
            return null;
        }
        AbstractC2736h.b bVar = new AbstractC2736h.b();
        bVar.f2976a = binderC2794t.m3381a();
        return bVar;
    }
}
