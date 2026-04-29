package cn.fly.commons.p078c;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.text.TextUtils;
import cn.fly.commons.BinderC3393t;
import cn.fly.commons.p076a.C3313l;
import cn.fly.commons.p078c.AbstractC3335h;
import cn.fly.tools.FlyLog;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* renamed from: cn.fly.commons.c.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3333f extends AbstractC3335h {
    @Override // cn.fly.commons.p078c.AbstractC3335h
    /* renamed from: a */
    public Intent mo6595a() {
        Intent intent = new Intent();
        intent.setAction(C3313l.m6341a("028dAelegem9i^ejCiAel*f)elekemejedemgl?fQhiJe;ffedfmOgNekeeejRdg"));
        intent.setPackage(C3313l.m6341a("014d_elegemIi<ejJi>elIfCelekemejed"));
        return intent;
    }

    public C3333f(Context context) {
        super(context);
    }

    @Override // cn.fly.commons.p078c.AbstractC3335h
    /* renamed from: a */
    public AbstractC3335h.b mo6596a(IBinder iBinder) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        BinderC3393t binderC3393t = new BinderC3393t();
        binderC3393t.m6942a(countDownLatch);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            try {
                parcelObtain.writeInterfaceToken(C3313l.m6341a("042dIelegem;iOejIiZel!fAelekemHdh?elehedgj+gFekeeej.dgEemel8eEejedemffhigeffgmfmEg-ekeeej<dg"));
                parcelObtain.writeStrongBinder(binderC3393t);
                iBinder.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                countDownLatch.await(C23470c.f86893b, TimeUnit.MILLISECONDS);
                parcelObtain.recycle();
            } catch (Throwable th2) {
                try {
                    FlyLog.getInstance().m7920d(th2);
                    parcelObtain.recycle();
                } catch (Throwable th3) {
                    try {
                        parcelObtain.recycle();
                        parcelObtain2.recycle();
                    } catch (Throwable unused) {
                    }
                    throw th3;
                }
            }
            parcelObtain2.recycle();
        } catch (Throwable unused2) {
        }
        FlyLog.getInstance().m7919d("hord is null ? " + TextUtils.isEmpty(binderC3393t.m6943a()) + " cost " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
        if (TextUtils.isEmpty(binderC3393t.m6943a())) {
            return null;
        }
        AbstractC3335h.b bVar = new AbstractC3335h.b();
        bVar.f4925a = binderC3393t.m6943a();
        return bVar;
    }
}
