package com.chaoxing.mobile.study.account;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.miaoyan.MobManager;
import com.chaoxing.mobile.study.util.C22674c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class QuickLoginSelector {

    /* renamed from: a */
    public QuickLoginType f81506a;

    /* renamed from: b */
    public InterfaceC22079a f81507b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum QuickLoginType {
        DEFAULT,
        SHANYAN
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.QuickLoginSelector$a */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
    public interface InterfaceC22079a {
        /* renamed from: a */
        void mo87916a(boolean isRequestLogin);

        /* renamed from: b */
        void mo87917b(boolean isRequestLogin);

        /* renamed from: c */
        void mo87918c(boolean isRequestLogin);
    }

    /* renamed from: h */
    public final void m88001h(Context context) {
        C22674c.m90872c(context, null, C21883s.m86699Gd());
    }

    /* renamed from: a */
    public static QuickLoginSelector m87994a() {
        return new QuickLoginSelector(QuickLoginType.DEFAULT);
    }

    /* renamed from: b */
    public static QuickLoginSelector m87995b(QuickLoginType quickLoginType) {
        return new QuickLoginSelector(quickLoginType);
    }

    /* renamed from: c */
    public QuickLoginSelector m87996c(InterfaceC22079a listener) {
        this.f81507b = listener;
        return this;
    }

    /* renamed from: d */
    public final void m87997d(Context context) {
        Intent intent = new Intent(context, (Class<?>) LoginByCodeActivity.class);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: e */
    public final void m87998e(Context context, boolean isRequestLogin) {
        if (this.f81506a == QuickLoginType.SHANYAN) {
            MobManager.m66607e().m66614k(context, isRequestLogin, this.f81507b);
        }
    }

    /* renamed from: f */
    public void m87999f(Context context) {
        if (this.f81506a == QuickLoginType.DEFAULT) {
            m87997d(context);
        } else {
            m87998e(context, true);
        }
    }

    /* renamed from: g */
    public void m88000g(Context context) {
        if (this.f81506a == QuickLoginType.DEFAULT) {
            m88001h(context);
        } else {
            m87998e(context, false);
        }
    }

    public QuickLoginSelector(QuickLoginType quickLoginType) {
        this.f81506a = quickLoginType;
    }
}
