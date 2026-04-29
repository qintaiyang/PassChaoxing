package p740le;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import androidx.annotation.StringRes;
import androidx.core.os.ConfigurationCompat;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.study.account.AccountManager;
import com.huawei.hms.feature.dynamic.p308f.C27341e;
import com.scwang.smart.refresh.header.CxClassicsHeader;
import ie.C33960f;
import ie.C33967m;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: le.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37446k {

    /* renamed from: a */
    public static String f138179a = "sp_set_language";

    /* renamed from: b */
    public static String f138180b = "sp_set_area";

    /* renamed from: c */
    public static final String f138181c = "active_data";

    /* renamed from: d */
    public static final String f138182d = "sp_course_task_";

    /* renamed from: e */
    public static final String f138183e = "sp_course_active_code";

    /* renamed from: f */
    public static final String f138184f = "chat_active_data";

    /* renamed from: g */
    public static final String f138185g = "sp_chat_course_task_";

    /* renamed from: h */
    public static Application.ActivityLifecycleCallbacks f138186h = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: le.k$a */
    public class a implements Application.ActivityLifecycleCallbacks {
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
            C37446k.m153824k(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        }
    }

    /* renamed from: b */
    public static void m153815b(Context context, Locale locale, boolean persistence) {
        if (context == null) {
            return;
        }
        Resources resources = context.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        Configuration configuration = resources.getConfiguration();
        m153828o(context, locale, configuration);
        resources.updateConfiguration(configuration, displayMetrics);
        if (persistence) {
            m153827n(context, locale);
        }
    }

    /* renamed from: c */
    public static void m153816c(Context context, String language, String area) {
        m153815b(context, new Locale(language, area), true);
        m153817d(context);
    }

    /* renamed from: e */
    public static Locale m153818e(Context context) {
        return Build.VERSION.SDK_INT >= 24 ? context.getResources().getConfiguration().getLocales().get(0) : context.getResources().getConfiguration().locale;
    }

    /* renamed from: f */
    public static String m153819f(String spKey) {
        return spKey + "_" + AccountManager.m97946E().m97969F().getPuid();
    }

    /* renamed from: g */
    public static Locale m153820g(Context context) {
        return new Locale(C33967m.m137207n(context, f138179a, ""), C33967m.m137207n(context, f138180b, ""));
    }

    /* renamed from: h */
    public static String m153821h(Context context, @StringRes int strId) {
        if (context == null) {
            C6335d.m22919d().mo22911w("LanguageUtils", "getStrByCN context is empty");
            return "";
        }
        Locale locale = new Locale("zh", C27341e.f103034e);
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocale(locale);
        return context.createConfigurationContext(configuration).getResources().getString(strId);
    }

    /* renamed from: j */
    public static void m153823j(Context context) {
        CxClassicsHeader.f114007I = context.getString(C8207R.string.srl_header_pulling);
        CxClassicsHeader.f114008J = context.getString(C8207R.string.srl_header_refreshing);
        CxClassicsHeader.f114009K = context.getString(C8207R.string.srl_header_loading);
        CxClassicsHeader.f114010L = context.getString(C8207R.string.srl_header_release);
        CxClassicsHeader.f114011M = context.getString(C8207R.string.srl_header_finish);
        CxClassicsHeader.f114012N = context.getString(C8207R.string.srl_header_failed);
        CxClassicsHeader.f114013O = context.getString(C8207R.string.srl_header_update);
        CxClassicsHeader.f114014P = context.getString(C8207R.string.srl_header_secondary);
    }

    /* renamed from: k */
    public static void m153824k(Context context) {
        if (context == null) {
            return;
        }
        Locale localeM153820g = m153820g(context);
        if (C33960f.m137127c(localeM153820g.getLanguage()) || C33960f.m137127c(localeM153820g.getCountry()) || m153826m(context)) {
            return;
        }
        m153815b(context, localeM153820g, false);
    }

    /* renamed from: n */
    public static void m153827n(Context context, Locale locale) {
        C33967m.m137219z(context, f138179a, locale.getLanguage());
        C33967m.m137219z(context, f138180b, locale.getCountry());
    }

    /* renamed from: o */
    public static void m153828o(Context context, Locale local, Configuration configuration) {
        if (Build.VERSION.SDK_INT < 24) {
            configuration.setLocale(local);
            return;
        }
        configuration.setLocale(local);
        C37445j.m153813a();
        configuration.setLocales(C37444i.m153812a(new Locale[]{local}));
        context.createConfigurationContext(configuration);
    }

    /* renamed from: a */
    public static Context m153814a(Context context) {
        Locale localeM153820g = m153820g(context);
        String language = localeM153820g.getLanguage();
        String country = localeM153820g.getCountry();
        Resources resources = context.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        Configuration configuration = resources.getConfiguration();
        m153818e(context);
        if (!TextUtils.isEmpty(language) && !TextUtils.isEmpty(country)) {
            Locale locale = new Locale(language, country);
            if (Build.VERSION.SDK_INT >= 24) {
                configuration.setLocale(locale);
                C37445j.m153813a();
                LocaleList localeListM153812a = C37444i.m153812a(new Locale[]{locale});
                LocaleList.setDefault(localeListM153812a);
                configuration.setLocales(localeListM153812a);
                context = context.createConfigurationContext(configuration);
            } else {
                configuration.setLocale(locale);
                context = context.createConfigurationContext(configuration);
            }
            resources.updateConfiguration(configuration, displayMetrics);
        }
        return context;
    }

    /* renamed from: d */
    public static void m153817d(Context context) {
        m153823j(context);
        C33967m.m137216w(context, "sp_course_task_", m153819f("sp_course_active_code"), 0);
        C33967m.m137187A(context, "sp_course_task_", m153819f("active_data"), "");
        C33967m.m137187A(context, "sp_chat_course_task_", "chat_active_data_" + AccountManager.m97946E().m97969F().getPuid(), "");
    }

    /* renamed from: i */
    public static Locale m153822i() {
        return ConfigurationCompat.getLocales(Resources.getSystem().getConfiguration()).get(0);
    }

    /* renamed from: l */
    public static boolean m153825l(Locale appLocale, String sp_language, String sp_country) {
        String language = appLocale.getLanguage();
        String country = appLocale.getCountry();
        if (language.equals(sp_language) && country.equals(sp_country)) {
            return true;
        }
        return false;
    }

    /* renamed from: m */
    public static boolean m153826m(Context context) {
        Locale localeM153818e = m153818e(context);
        String language = localeM153818e.getLanguage();
        String country = localeM153818e.getCountry();
        Locale localeM153820g = m153820g(context);
        if (language.equals(localeM153820g.getLanguage()) && country.equals(localeM153820g.getCountry())) {
            return true;
        }
        return false;
    }
}
