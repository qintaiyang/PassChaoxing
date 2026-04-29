package com.p457uc.crashsdk.p458a;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.p457uc.crashsdk.C30702a;
import com.p457uc.crashsdk.C30711b;
import com.p457uc.crashsdk.C30714e;
import com.p457uc.crashsdk.C30715f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.uc.crashsdk.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RunnableC30707e implements Runnable {

    /* renamed from: a */
    static final /* synthetic */ boolean f117426a = true;

    /* renamed from: b */
    private final int f117427b;

    /* renamed from: c */
    private final Object[] f117428c;
    public transient NBSRunnableInspect nbsHandler;

    public RunnableC30707e(int i11) {
        this.nbsHandler = new NBSRunnableInspect();
        this.f117427b = i11;
        this.f117428c = null;
    }

    /* renamed from: a */
    public final boolean m124578a() {
        int i11 = this.f117427b;
        if (i11 == 451 || i11 == 452) {
            return C30714e.m124828b(i11, this.f117428c);
        }
        switch (i11) {
            case 351:
            case 352:
            case 353:
            case 354:
                return C30710h.m124646b(i11, this.f117428c);
            default:
                switch (i11) {
                    case 751:
                    case 752:
                    case 753:
                    case 754:
                    case 755:
                    case 756:
                        return C30715f.m124911a(i11, this.f117428c);
                    default:
                        C30703a.m124550d("crashsdk", "Unknown sync runnable: " + toString());
                        if (f117426a) {
                            return false;
                        }
                        throw new AssertionError();
                }
        }
    }

    public String toString() {
        return super.toString() + "@action_" + this.f117427b;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        int i11 = this.f117427b;
        if (i11 != 10) {
            if (i11 != 500) {
                if (i11 != 700) {
                    if (i11 != 800) {
                        if (i11 != 201 && i11 != 202) {
                            switch (i11) {
                                case 100:
                                case 101:
                                case 102:
                                case 103:
                                case 104:
                                    C30711b.m124702a(i11);
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                    return;
                                default:
                                    switch (i11) {
                                        case 301:
                                        case 302:
                                        case 303:
                                            C30710h.m124630a(i11, this.f117428c);
                                            NBSRunnableInstrumentation.sufRunMethod(this);
                                            return;
                                        default:
                                            switch (i11) {
                                                case 401:
                                                case 402:
                                                case 403:
                                                    break;
                                                default:
                                                    switch (i11) {
                                                        case 405:
                                                        case 406:
                                                        case 407:
                                                        case 408:
                                                        case 409:
                                                        case 410:
                                                        case 411:
                                                        case 412:
                                                        case 413:
                                                        case 414:
                                                        case 415:
                                                        case 416:
                                                            break;
                                                        default:
                                                            C30703a.m124550d("crashsdk", "Unknown async runnable: " + toString());
                                                            if (f117426a) {
                                                                NBSRunnableInstrumentation.sufRunMethod(this);
                                                                return;
                                                            } else {
                                                                AssertionError assertionError = new AssertionError();
                                                                NBSRunnableInstrumentation.sufRunMethod(this);
                                                                throw assertionError;
                                                            }
                                                    }
                                            }
                                            C30714e.m124794a(i11, this.f117428c);
                                            NBSRunnableInstrumentation.sufRunMethod(this);
                                            return;
                                    }
                            }
                        }
                        C30702a.m124515a(i11);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    C30709g.m124593a(i11);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                C30715f.m124918b(i11);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            C30706d.m124570a(i11);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        C30708f.m124581a(i11, this.f117428c);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    public RunnableC30707e(int i11, Object[] objArr) {
        this.nbsHandler = new NBSRunnableInspect();
        this.f117427b = i11;
        this.f117428c = objArr;
    }
}
