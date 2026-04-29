package cn.fly;

import cn.fly.commons.C3322ae;
import cn.fly.tools.proguard.PublicMemberKeeper;
import cn.fly.tools.utils.AbstractRunnableC3524i;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class FlyStrategy implements PublicMemberKeeper {
    public static void setStrategy(final int i11) {
        new Thread(new AbstractRunnableC3524i() { // from class: cn.fly.FlyStrategy.1
            @Override // cn.fly.tools.utils.AbstractRunnableC3524i
            /* renamed from: a */
            public void mo6162a() {
                C3322ae.m6432b().m6438a(i11);
            }
        }).start();
    }
}
