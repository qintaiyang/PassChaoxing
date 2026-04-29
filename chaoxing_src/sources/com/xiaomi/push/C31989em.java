package com.xiaomi.push;

import com.xiaomi.mipush.sdk.Constants;
import java.net.UnknownHostException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.em */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C31989em {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.em$a */
    public static class a {

        /* renamed from: a */
        EnumC31985ei f122606a;

        /* renamed from: a */
        String f122607a;
    }

    /* renamed from: a */
    private static void m129527a(Exception exc) {
        exc.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Throwable] */
    /* renamed from: a */
    public static a m129526a(Exception exc) {
        m129527a(exc);
        boolean z11 = exc instanceof C32012fi;
        Exception excM129695a = exc;
        if (z11) {
            C32012fi c32012fi = (C32012fi) exc;
            excM129695a = exc;
            if (c32012fi.m129695a() != null) {
                excM129695a = c32012fi.m129695a();
            }
        }
        a aVar = new a();
        String message = excM129695a.getMessage();
        if (excM129695a.getCause() != null) {
            message = excM129695a.getCause().getMessage();
        }
        String str = excM129695a.getClass().getSimpleName() + Constants.COLON_SEPARATOR + message;
        int iM129676a = C32006fc.m129676a(excM129695a);
        if (iM129676a != 0) {
            aVar.f122606a = EnumC31985ei.m129480a(EnumC31985ei.GSLB_REQUEST_SUCCESS.m129481a() + iM129676a);
        }
        if (aVar.f122606a == null) {
            aVar.f122606a = EnumC31985ei.GSLB_TCP_ERR_OTHER;
        }
        if (aVar.f122606a == EnumC31985ei.GSLB_TCP_ERR_OTHER) {
            aVar.f122607a = str;
        }
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Throwable] */
    /* renamed from: b */
    public static a m129528b(Exception exc) {
        Throwable cause;
        m129527a(exc);
        boolean z11 = exc instanceof C32012fi;
        Exception excM129695a = exc;
        if (z11) {
            C32012fi c32012fi = (C32012fi) exc;
            excM129695a = exc;
            if (c32012fi.m129695a() != null) {
                excM129695a = c32012fi.m129695a();
            }
        }
        a aVar = new a();
        String message = excM129695a.getMessage();
        if (excM129695a.getCause() != null) {
            message = excM129695a.getCause().getMessage();
        }
        int iM129676a = C32006fc.m129676a(excM129695a);
        String str = excM129695a.getClass().getSimpleName() + Constants.COLON_SEPARATOR + message;
        if (iM129676a != 0) {
            EnumC31985ei enumC31985eiM129480a = EnumC31985ei.m129480a(EnumC31985ei.CONN_SUCCESS.m129481a() + iM129676a);
            aVar.f122606a = enumC31985eiM129480a;
            if (enumC31985eiM129480a == EnumC31985ei.CONN_BOSH_ERR && (cause = excM129695a.getCause()) != null && (cause instanceof UnknownHostException)) {
                aVar.f122606a = EnumC31985ei.CONN_BOSH_UNKNOWNHOST;
            }
        } else {
            aVar.f122606a = EnumC31985ei.CONN_XMPP_ERR;
        }
        EnumC31985ei enumC31985ei = aVar.f122606a;
        if (enumC31985ei != EnumC31985ei.CONN_TCP_ERR_OTHER && enumC31985ei != EnumC31985ei.CONN_XMPP_ERR && enumC31985ei != EnumC31985ei.CONN_BOSH_ERR) {
            return aVar;
        }
        aVar.f122607a = str;
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Throwable] */
    /* renamed from: c */
    public static a m129529c(Exception exc) {
        m129527a(exc);
        boolean z11 = exc instanceof C32012fi;
        Exception excM129695a = exc;
        if (z11) {
            C32012fi c32012fi = (C32012fi) exc;
            excM129695a = exc;
            if (c32012fi.m129695a() != null) {
                excM129695a = c32012fi.m129695a();
            }
        }
        a aVar = new a();
        String message = excM129695a.getMessage();
        if (excM129695a.getCause() != null) {
            message = excM129695a.getCause().getMessage();
        }
        int iM129676a = C32006fc.m129676a(excM129695a);
        String str = excM129695a.getClass().getSimpleName() + Constants.COLON_SEPARATOR + message;
        if (iM129676a != 105) {
            if (iM129676a != 199) {
                if (iM129676a != 499) {
                    if (iM129676a != 109) {
                        if (iM129676a != 110) {
                            aVar.f122606a = EnumC31985ei.BIND_XMPP_ERR;
                        } else {
                            aVar.f122606a = EnumC31985ei.BIND_TCP_BROKEN_PIPE;
                        }
                    } else {
                        aVar.f122606a = EnumC31985ei.BIND_TCP_CONNRESET;
                    }
                } else {
                    aVar.f122606a = EnumC31985ei.BIND_BOSH_ERR;
                    if (message.startsWith("Terminal binding condition encountered: item-not-found")) {
                        aVar.f122606a = EnumC31985ei.BIND_BOSH_ITEM_NOT_FOUND;
                    }
                }
            } else {
                aVar.f122606a = EnumC31985ei.BIND_TCP_ERR;
            }
        } else {
            aVar.f122606a = EnumC31985ei.BIND_TCP_READ_TIMEOUT;
        }
        EnumC31985ei enumC31985ei = aVar.f122606a;
        if (enumC31985ei != EnumC31985ei.BIND_TCP_ERR && enumC31985ei != EnumC31985ei.BIND_XMPP_ERR && enumC31985ei != EnumC31985ei.BIND_BOSH_ERR) {
            return aVar;
        }
        aVar.f122607a = str;
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Throwable] */
    /* renamed from: d */
    public static a m129530d(Exception exc) {
        m129527a(exc);
        boolean z11 = exc instanceof C32012fi;
        Exception excM129695a = exc;
        if (z11) {
            C32012fi c32012fi = (C32012fi) exc;
            excM129695a = exc;
            if (c32012fi.m129695a() != null) {
                excM129695a = c32012fi.m129695a();
            }
        }
        a aVar = new a();
        String message = excM129695a.getMessage();
        int iM129676a = C32006fc.m129676a(excM129695a);
        String str = excM129695a.getClass().getSimpleName() + Constants.COLON_SEPARATOR + message;
        if (iM129676a != 105) {
            if (iM129676a != 199) {
                if (iM129676a != 499) {
                    if (iM129676a != 109) {
                        if (iM129676a != 110) {
                            aVar.f122606a = EnumC31985ei.CHANNEL_XMPPEXCEPTION;
                        } else {
                            aVar.f122606a = EnumC31985ei.CHANNEL_TCP_BROKEN_PIPE;
                        }
                    } else {
                        aVar.f122606a = EnumC31985ei.CHANNEL_TCP_CONNRESET;
                    }
                } else {
                    aVar.f122606a = EnumC31985ei.CHANNEL_BOSH_EXCEPTION;
                    if (message.startsWith("Terminal binding condition encountered: item-not-found")) {
                        aVar.f122606a = EnumC31985ei.CHANNEL_BOSH_ITEMNOTFIND;
                    }
                }
            } else {
                aVar.f122606a = EnumC31985ei.CHANNEL_TCP_ERR;
            }
        } else {
            aVar.f122606a = EnumC31985ei.CHANNEL_TCP_READTIMEOUT;
        }
        EnumC31985ei enumC31985ei = aVar.f122606a;
        if (enumC31985ei != EnumC31985ei.CHANNEL_TCP_ERR && enumC31985ei != EnumC31985ei.CHANNEL_XMPPEXCEPTION && enumC31985ei != EnumC31985ei.CHANNEL_BOSH_EXCEPTION) {
            return aVar;
        }
        aVar.f122607a = str;
        return aVar;
    }
}
