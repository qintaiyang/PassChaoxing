package com.chaoxing.mobile.study.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import ie.C33968n;
import ie.InterfaceC33958d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.util.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22674c {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.util.c$a */
    public class a implements InterfaceC33958d {

        /* renamed from: a */
        public final /* synthetic */ Object f83784a;

        /* renamed from: b */
        public final /* synthetic */ String f83785b;

        /* renamed from: c */
        public final /* synthetic */ String f83786c;

        public a(final Object val$host, final String val$title, final String val$url) {
            this.f83784a = val$host;
            this.f83785b = val$title;
            this.f83786c = val$url;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v0 */
        /* JADX WARN: Type inference failed for: r3v2 */
        /* JADX WARN: Type inference failed for: r3v5, types: [android.app.Fragment] */
        /* JADX WARN: Type inference failed for: r3v6 */
        /* JADX WARN: Type inference failed for: r3v7 */
        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            Activity activity;
            Fragment fragment;
            ?? r32;
            Context context;
            Activity activity2;
            Object obj = this.f83784a;
            Context context2 = null;
            if (obj instanceof Activity) {
                Activity activity3 = (Activity) obj;
                activity = (Activity) obj;
                r32 = 0;
                context2 = activity3;
                fragment = null;
            } else {
                if (obj instanceof Fragment) {
                    context = ((Fragment) obj).getContext();
                    fragment = (Fragment) this.f83784a;
                    activity2 = null;
                } else if (obj instanceof android.app.Fragment) {
                    Activity activity4 = ((android.app.Fragment) obj).getActivity();
                    r32 = (android.app.Fragment) this.f83784a;
                    fragment = null;
                    context2 = activity4;
                    activity = null;
                } else if (obj instanceof Context) {
                    context = (Context) obj;
                    fragment = null;
                    activity2 = null;
                } else {
                    activity = null;
                    fragment = null;
                    r32 = 0;
                }
                context2 = context;
                activity = activity2;
                r32 = activity2;
            }
            if (context2 != null) {
                Intent intent = new Intent(context2, (Class<?>) WebAppCommonViewer.class);
                WebViewerParams webViewerParams = new WebViewerParams();
                webViewerParams.setUseClientTool(1);
                webViewerParams.setToolbarType(2);
                webViewerParams.setTitle(this.f83785b);
                webViewerParams.setUrl(this.f83786c);
                intent.putExtra("webViewerParams", webViewerParams);
                if (activity != null) {
                    activity.startActivity(intent);
                    return;
                }
                if (fragment != null) {
                    fragment.startActivity(intent);
                } else if (r32 != 0) {
                    r32.startActivity(intent);
                } else {
                    intent.addFlags(268435456);
                    context2.startActivity(intent);
                }
            }
        }
    }

    /* renamed from: a */
    public static void m90870a(final Object host, final String title, final String url) {
        C33968n.m137221b(new a(host, title, url));
    }

    /* renamed from: b */
    public static void m90871b(Activity activity, String title, String url) {
        m90870a(activity, title, url);
    }

    /* renamed from: c */
    public static void m90872c(Context context, String title, String url) {
        m90870a(context, title, url);
    }

    /* renamed from: d */
    public static void m90873d(Fragment fragment, String title, String url) {
        m90870a(fragment, title, url);
    }
}
