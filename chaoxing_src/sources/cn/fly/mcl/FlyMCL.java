package cn.fly.mcl;

import android.os.Bundle;
import cn.fly.commons.C3320ac;
import cn.fly.mcl.p082b.C3405a;
import cn.fly.mcl.tcp.C3418h;
import cn.fly.mgs.OnIdChangeListener;
import cn.fly.mgs.p084a.C3421c;
import cn.fly.tools.FlyLog;
import cn.fly.tools.proguard.EverythingKeeper;
import cn.fly.tools.utils.AbstractC3519d;
import cn.fly.tools.utils.AbstractRunnableC3524i;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class FlyMCL implements EverythingKeeper {
    public static final String SDK_TAG = "FlyMCL";

    public interface ELPMessageListener extends EverythingKeeper {
        boolean messageReceived(Bundle bundle);
    }

    public static String getSuid() {
        return C3405a.m7033a();
    }

    public static void getSuid(OnIdChangeListener onIdChangeListener) {
        C3405a.m7043a(onIdChangeListener);
    }

    private static HashMap<String, Object> invokeGd(final int i11, final String str) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final HashMap<String, Object>[] mapArr = {null};
        C3320ac.f4787a.execute(new AbstractRunnableC3524i() { // from class: cn.fly.mcl.FlyMCL.1
            @Override // cn.fly.tools.utils.AbstractRunnableC3524i
            /* renamed from: a */
            public void mo6162a() throws Throwable {
                C3421c.m7200a().m7228a(i11, str, new AbstractC3519d<HashMap<String, Object>>() { // from class: cn.fly.mcl.FlyMCL.1.1
                    @Override // cn.fly.tools.utils.AbstractC3519d
                    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public void mo6292a(HashMap<String, Object> map) {
                        C34011 c34011 = C34011.this;
                        mapArr[0] = map;
                        countDownLatch.countDown();
                    }
                });
            }
        });
        try {
            countDownLatch.await(3000L, TimeUnit.MILLISECONDS);
            if (mapArr[0] == null) {
                mapArr[0] = new HashMap<>();
            }
            return mapArr[0];
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return new HashMap<>();
        }
    }

    public static void addBusinessMessageListener(int i11, BusinessMessageListener businessMessageListener) {
        C3405a.m7039a(i11, businessMessageListener);
    }

    public static void deleteMsg(String str) {
        C3418h.m7130b().m7155a(str);
    }

    public static void getClientTcpStatus(BusinessCallBack<Boolean> businessCallBack) {
        C3418h.m7130b().m7149a(businessCallBack);
    }

    public static long getCreateSuidTime() {
        return C3405a.m7048b();
    }

    public static void getTcpStatus(BusinessCallBack<Boolean> businessCallBack) {
        C3418h.m7130b().m7161b(businessCallBack);
    }

    public static void registerTcpStatusListener(TcpStatusListener tcpStatusListener) {
        C3418h.m7130b().m7152a(tcpStatusListener);
    }

    public static void unregisterTcpStatusListener(TcpStatusListener tcpStatusListener) {
        C3418h.m7130b().m7163b(tcpStatusListener);
    }
}
