package com.meizu.p369v;

import com.meizu.p365r.C29014b;
import com.meizu.p365r.C29015c;
import com.meizu.p365r.EnumC29017e;
import com.meizu.p366s.C29018a;
import com.meizu.p367t.C29029k;
import com.meizu.p372y.C29053a;
import com.meizu.p372y.C29054b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.v.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C29035c {
    /* renamed from: c */
    private static <T> C29015c<T> m116419c(C29014b c29014b) {
        try {
            try {
                C29029k c29029kM116412b = C29033a.m116412b(c29014b);
                if (c29029kM116412b == null) {
                    C29015c<T> c29015c = new C29015c<>(C29054b.m116490a(new C29018a()));
                    C29053a.m116486a(c29029kM116412b, c29014b);
                    return c29015c;
                }
                if (c29014b.m116193m() == EnumC29017e.OK_HTTP_RESPONSE) {
                    C29015c<T> c29015c2 = new C29015c<>(c29029kM116412b);
                    c29015c2.m116262a(c29029kM116412b);
                    C29053a.m116486a(c29029kM116412b, c29014b);
                    return c29015c2;
                }
                if (c29029kM116412b.m116385b() >= 400) {
                    C29015c<T> c29015c3 = new C29015c<>(C29054b.m116491a(new C29018a(c29029kM116412b), c29014b, c29029kM116412b.m116385b()));
                    c29015c3.m116262a(c29029kM116412b);
                    C29053a.m116486a(c29029kM116412b, c29014b);
                    return c29015c3;
                }
                C29015c<T> c29015cM116178a = c29014b.m116178a(c29029kM116412b);
                c29015cM116178a.m116262a(c29029kM116412b);
                C29053a.m116486a(c29029kM116412b, c29014b);
                return c29015cM116178a;
            } catch (C29018a e11) {
                C29015c<T> c29015c4 = new C29015c<>(C29054b.m116490a(new C29018a(e11)));
                C29053a.m116486a(null, c29014b);
                return c29015c4;
            } catch (Exception e12) {
                C29015c<T> c29015c5 = new C29015c<>(C29054b.m116492a(e12));
                C29053a.m116486a(null, c29014b);
                return c29015c5;
            }
        } catch (Throwable th2) {
            C29053a.m116486a(null, c29014b);
            throw th2;
        }
    }

    /* renamed from: d */
    private static <T> C29015c<T> m116420d(C29014b c29014b) {
        try {
            try {
                C29029k c29029kM116413c = C29033a.m116413c(c29014b);
                if (c29029kM116413c == null) {
                    C29015c<T> c29015c = new C29015c<>(C29054b.m116490a(new C29018a()));
                    C29053a.m116486a(c29029kM116413c, c29014b);
                    return c29015c;
                }
                if (c29014b.m116193m() == EnumC29017e.OK_HTTP_RESPONSE) {
                    C29015c<T> c29015c2 = new C29015c<>(c29029kM116413c);
                    c29015c2.m116262a(c29029kM116413c);
                    C29053a.m116486a(c29029kM116413c, c29014b);
                    return c29015c2;
                }
                if (c29029kM116413c.m116385b() >= 400) {
                    C29015c<T> c29015c3 = new C29015c<>(C29054b.m116491a(new C29018a(c29029kM116413c), c29014b, c29029kM116413c.m116385b()));
                    c29015c3.m116262a(c29029kM116413c);
                    C29053a.m116486a(c29029kM116413c, c29014b);
                    return c29015c3;
                }
                C29015c<T> c29015cM116178a = c29014b.m116178a(c29029kM116413c);
                c29015cM116178a.m116262a(c29029kM116413c);
                C29053a.m116486a(c29029kM116413c, c29014b);
                return c29015cM116178a;
            } catch (C29018a e11) {
                C29015c<T> c29015c4 = new C29015c<>(C29054b.m116490a(e11));
                C29053a.m116486a(null, c29014b);
                return c29015c4;
            } catch (Exception e12) {
                C29015c<T> c29015c5 = new C29015c<>(C29054b.m116492a(e12));
                C29053a.m116486a(null, c29014b);
                return c29015c5;
            }
        } catch (Throwable th2) {
            C29053a.m116486a(null, c29014b);
            throw th2;
        }
    }

    /* renamed from: a */
    public static <T> C29015c<T> m116417a(C29014b c29014b) {
        int iM116192l = c29014b.m116192l();
        if (iM116192l != 0) {
            if (iM116192l != 1) {
                if (iM116192l != 2) {
                    return new C29015c<>(new C29018a());
                }
                return m116420d(c29014b);
            }
            return m116418b(c29014b);
        }
        return m116419c(c29014b);
    }

    /* renamed from: b */
    private static <T> C29015c<T> m116418b(C29014b c29014b) {
        try {
            C29029k c29029kM116410a = C29033a.m116410a(c29014b);
            if (c29029kM116410a == null) {
                return new C29015c<>(C29054b.m116490a(new C29018a()));
            }
            if (c29029kM116410a.m116385b() >= 400) {
                C29015c<T> c29015c = new C29015c<>(C29054b.m116491a(new C29018a(c29029kM116410a), c29014b, c29029kM116410a.m116385b()));
                c29015c.m116262a(c29029kM116410a);
                return c29015c;
            }
            C29015c<T> c29015c2 = new C29015c<>("success");
            c29015c2.m116262a(c29029kM116410a);
            return c29015c2;
        } catch (C29018a e11) {
            return new C29015c<>(C29054b.m116490a(new C29018a(e11)));
        } catch (Exception e12) {
            return new C29015c<>(C29054b.m116492a(e12));
        }
    }
}
