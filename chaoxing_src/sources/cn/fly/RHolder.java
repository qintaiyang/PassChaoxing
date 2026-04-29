package cn.fly;

import cn.fly.tools.proguard.PublicMemberKeeper;

@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class RHolder implements PublicMemberKeeper {

    /* renamed from: d */
    private static volatile RHolder f4611d;

    /* renamed from: a */
    protected int f4612a;

    /* renamed from: b */
    protected int f4613b;

    /* renamed from: c */
    protected int f4614c;

    public static RHolder getInstance() {
        if (f4611d == null) {
            synchronized (RHolder.class) {
                try {
                    if (f4611d == null) {
                        f4611d = new RHolder();
                    }
                } finally {
                }
            }
        }
        return f4611d;
    }

    public int getActivityThemeId() {
        return this.f4612a;
    }

    public int getDialogLayoutId() {
        return this.f4613b;
    }

    public int getDialogThemeId() {
        return this.f4614c;
    }

    public RHolder setActivityThemeId(int i11) {
        this.f4612a = i11;
        return f4611d;
    }

    public RHolder setDialogLayoutId(int i11) {
        this.f4613b = i11;
        return f4611d;
    }

    public RHolder setDialogThemeId(int i11) {
        this.f4614c = i11;
        return f4611d;
    }
}
