package cn.fly.commons.p045c;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.text.TextUtils;
import cn.fly.commons.BinderC2877t;
import cn.fly.commons.p043a.C2797l;
import cn.fly.commons.p045c.AbstractC2819h;
import cn.fly.tools.FlyLog;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* renamed from: cn.fly.commons.c.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2817f extends AbstractC2819h {
    @Override // cn.fly.commons.p045c.AbstractC2819h
    /* renamed from: a */
    public Intent mo3304a() {
        Intent intent = new Intent();
        intent.setAction(C2797l.m3050a("028dAelegem9i^ejCiAel*f)elekemejedemgl?fQhiJe;ffedfmOgNekeeejRdg"));
        intent.setPackage(C2797l.m3050a("014d_elegemIi<ejJi>elIfCelekemejed"));
        return intent;
    }

    public C2817f(Context context) {
        super(context);
    }

    @Override // cn.fly.commons.p045c.AbstractC2819h
    /* renamed from: a */
    public AbstractC2819h.b mo3305a(IBinder iBinder) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        BinderC2877t binderC2877t = new BinderC2877t();
        binderC2877t.m3651a(countDownLatch);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            try {
                parcelObtain.writeInterfaceToken(C2797l.m3050a("042dIelegem;iOejIiZel!fAelekemHdh?elehedgj+gFekeeej.dgEemel8eEejedemffhigeffgmfmEg-ekeeej<dg"));
                parcelObtain.writeStrongBinder(binderC2877t);
                iBinder.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                countDownLatch.await(2000L, TimeUnit.MILLISECONDS);
                parcelObtain.recycle();
            } catch (Throwable th) {
                try {
                    FlyLog.getInstance().m4629d(th);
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
        FlyLog.getInstance().m4628d("hord is null ? " + TextUtils.isEmpty(binderC2877t.m3652a()) + " cost " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
        if (TextUtils.isEmpty(binderC2877t.m3652a())) {
            return null;
        }
        AbstractC2819h.b bVar = new AbstractC2819h.b();
        bVar.f3218a = binderC2877t.m3652a();
        return bVar;
    }
}
