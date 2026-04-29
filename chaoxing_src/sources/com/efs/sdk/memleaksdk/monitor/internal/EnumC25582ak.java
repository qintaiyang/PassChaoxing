package com.efs.sdk.memleaksdk.monitor.internal;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.efs.sdk.memleaksdk.monitor.internal.AbstractC25622bx;
import com.networkbench.agent.impl.kshark.AndroidReferenceMatchers;
import java.lang.ref.PhantomReference;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38930o;
import q50.InterfaceC39210l;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public enum EnumC25582ak {
    IREQUEST_FINISH_CALLBACK { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.af

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$af$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97503a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104481a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return receiver.f97421b == 29;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104481a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104545b("android.app.Activity$1", "this$0", "Android Q added a new android.app.IRequestFinishCallback$Stub class. android.app.Activity creates an implementation of that interface as an anonymous subclass. That anonymous subclass has a reference to the activity. Another process is keeping the android.app.IRequestFinishCallback$Stub reference alive long after Activity.onDestroyed() has been called, causing the activity to leak. Fix: You can \"fix\" this leak by overriding Activity.onBackPressed() and calling Activity.finishAfterTransition(); instead of super if the activity is task root and the fragment stack is empty. Tracked here: https://issuetracker.google.com/issues/139738913", a.f97503a));
        }
    },
    ACTIVITY_CLIENT_RECORD__NEXT_IDLE { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.f

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$f$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97541a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104519a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                int i11 = receiver.f97421b;
                return 19 <= i11 && 27 >= i11;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104519a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104545b("android.app.ActivityThread$ActivityClientRecord", "nextIdle", "Android AOSP sometimes keeps a reference to a destroyed activity as a nextIdle client record in the android.app.ActivityThread.mActivities map. Not sure what's going on there, input welcome.", a.f97541a));
        }
    },
    SPAN_CONTROLLER { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bc

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$bc$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97523a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104501a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return receiver.f97421b <= 19;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104501a(c25581aj));
            }
        }

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$bc$b */
        public static final class b extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final b f97524a = new b();

            public b() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104502a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return receiver.f97421b <= 19;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104502a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            List<AbstractC25621bw> list = references;
            v vVar = EnumC25582ak.f97464ao;
            list.add(vVar.m104545b("android.widget.Editor$SpanController", "this$0", "Editor inserts a special span, which has a reference to the EditText. That span is a NoCopySpan, which makes sure it gets dropped when creating a new SpannableStringBuilder from a given CharSequence. TextView.onSaveInstanceState() does a copy of its mText before saving it in the bundle. Prior to KitKat, that copy was done using the SpannableString constructor, instead of SpannableStringBuilder. The SpannableString constructor does not drop NoCopySpan spans. So we end up with a saved state that holds a reference to the textview and therefore the entire view hierarchy & activity context. Fix: https://github.com/android/platform_frameworks_base/commit/af7dcdf35a37d7a7dbaad7d9869c1c91bce2272b . To fix this, you could override TextView.onSaveInstanceState(), and then use reflection to access TextView.SavedState.mText and clear the NoCopySpan spans.", a.f97523a));
            list.add(vVar.m104545b("android.widget.Editor$EasyEditSpanController", "this$0", "Editor inserts a special span, which has a reference to the EditText. That span is a NoCopySpan, which makes sure it gets dropped when creating a new SpannableStringBuilder from a given CharSequence. TextView.onSaveInstanceState() does a copy of its mText before saving it in the bundle. Prior to KitKat, that copy was done using the SpannableString constructor, instead of SpannableStringBuilder. The SpannableString constructor does not drop NoCopySpan spans. So we end up with a saved state that holds a reference to the textview and therefore the entire view hierarchy & activity context. Fix: https://github.com/android/platform_frameworks_base/commit/af7dcdf35a37d7a7dbaad7d9869c1c91bce2272b . To fix this, you could override TextView.onSaveInstanceState(), and then use reflection to access TextView.SavedState.mText and clear the NoCopySpan spans.", b.f97524a));
        }
    },
    MEDIA_SESSION_LEGACY_HELPER__SINSTANCE { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.aq

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$aq$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97510a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104488a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return receiver.f97421b == 21;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104488a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104541a("android.media.session.MediaSessionLegacyHelper", "sInstance", "MediaSessionLegacyHelper is a static singleton that is lazily instantiated and keeps a reference to the context it's given the first time MediaSessionLegacyHelper.getHelper() is called. This leak was introduced in android-5.0.1_r1 and fixed in Android 5.1.0_r1 by calling context.getApplicationContext(). Fix: https://github.com/android/platform_frameworks_base/commit/9b5257c9c99c4cb541d8e8e78fb04f008b1a9091 To fix this, you could call MediaSessionLegacyHelper.getHelper() early in Application.onCreate() and pass it the application context.", a.f97510a));
        }
    },
    TEXT_LINE__SCACHED { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bj

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$bj$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97531a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104509a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return receiver.f97421b <= 22;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104509a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104541a("android.text.TextLine", "sCached", "TextLine.sCached is a pool of 3 TextLine instances. TextLine.recycle() has had at least two bugs that created memory leaks by not correctly clearing the recycled TextLine instances. The first was fixed in android-5.1.0_r1: https://github.com/android/platform_frameworks_base/commit/893d6fe48d37f71e683f722457bea646994a10 The second was fixed, not released yet: https://github.com/android/platform_frameworks_base/commit/b3a9bc038d3a218b1dbdf7b5668e3d6c12be5e To fix this, you could access TextLine.sCached and clear the pool every now and then (e.g. on activity destroy).", a.f97531a));
        }
    },
    BLOCKING_QUEUE { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.p
        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(v.m104538b(EnumC25582ak.f97464ao, "android.os.Message", MapBundleKey.MapObjKey.OBJ_SL_OBJ, "A thread waiting on a blocking queue will leak the last dequeued object as a stack local reference. So when a HandlerThread becomes idle, it keeps a local reference to the last message it received. That message then gets recycled and can be used again. As long as all messages are recycled after being used, this won't be a problem, because these references are cleared when being recycled. However, dialogs create template Message instances to be copied when a message needs to be sent. These Message templates holds references to the dialog listeners, which most likely leads to holding a reference onto the activity in some way. Dialogs never recycle their template Message, assuming these Message instances will get GCed when the dialog is GCed. The combination of these two things creates a high potential for memory leaks as soon as you use dialogs. These memory leaks might be temporary, but some handler threads sleep for a long time. To fix this, you could post empty messages to the idle handler threads from time to time. This won't be easy because you cannot access all handler threads, but a library that is widely used should consider doing this for its own handler threads. This leaks has been shown to happen in both Dalvik and ART.", null, 8));
        }
    },
    INPUT_METHOD_MANAGER_IS_TERRIBLE { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ad

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ad$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97495a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104473a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                int i11 = receiver.f97421b;
                return 15 <= i11 && 27 >= i11;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104473a(c25581aj));
            }
        }

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ad$b */
        public static final class b extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final b f97496a = new b();

            public b() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104474a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                int i11 = receiver.f97421b;
                return 15 <= i11 && 27 >= i11;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104474a(c25581aj));
            }
        }

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ad$c */
        public static final class c extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final c f97497a = new c();

            public c() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104475a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                int i11 = receiver.f97421b;
                return 15 <= i11 && 27 >= i11;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104475a(c25581aj));
            }
        }

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ad$d */
        public static final class d extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final d f97498a = new d();

            public d() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104476a(@NotNull C25581aj receiver) {
                int i11;
                C35645f0.m144276p(receiver, "$receiver");
                return C35645f0.m144267g(receiver.f97420a, "HUAWEI") && 23 <= (i11 = receiver.f97421b) && 28 >= i11;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104476a(c25581aj));
            }
        }

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ad$e */
        public static final class e extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final e f97499a = new e();

            public e() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104477a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                int i11 = receiver.f97421b;
                return 15 <= i11 && 28 >= i11;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104477a(c25581aj));
            }
        }

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ad$f */
        public static final class f extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final f f97500a = new f();

            public f() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104478a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return receiver.f97421b == 28;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104478a(c25581aj));
            }
        }

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ad$g */
        public static final class g extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final g f97501a = new g();

            public g() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104479a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                int i11 = receiver.f97421b;
                return 28 <= i11 && 29 >= i11;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104479a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            List<AbstractC25621bw> list = references;
            v vVar = EnumC25582ak.f97464ao;
            list.add(vVar.m104545b("android.view.inputmethod.InputMethodManager", "mNextServedView", "When we detach a view that receives keyboard input, the InputMethodManager leaks a reference to it until a new view asks for keyboard input. Tracked here: https://code.google.com/p/android/issues/detail?id=171190 Hack: https://gist.github.com/pyricau/4df64341cc978a7de414", a.f97495a));
            list.add(vVar.m104545b("android.view.inputmethod.InputMethodManager", "mServedView", "When we detach a view that receives keyboard input, the InputMethodManager leaks a reference to it until a new view asks for keyboard input. Tracked here: https://code.google.com/p/android/issues/detail?id=171190 Hack: https://gist.github.com/pyricau/4df64341cc978a7de414", b.f97496a));
            list.add(vVar.m104545b("android.view.inputmethod.InputMethodManager", "mServedInputConnection", "When we detach a view that receives keyboard input, the InputMethodManager leaks a reference to it until a new view asks for keyboard input. Tracked here: https://code.google.com/p/android/issues/detail?id=171190 Hack: https://gist.github.com/pyricau/4df64341cc978a7de414", c.f97497a));
            list.add(vVar.m104545b("android.view.inputmethod.InputMethodManager", "mLastSrvView", "HUAWEI added a mLastSrvView field to InputMethodManager that leaks a reference to the last served view.", d.f97498a));
            list.add(vVar.m104545b("android.view.inputmethod.InputMethodManager", "mCurRootView", "The singleton InputMethodManager is holding a reference to mCurRootView long after the activity has been destroyed. Observed on ICS MR1: https://github.com/square/leakcanary/issues/1#issuecomment-100579429 Hack: https://gist.github.com/pyricau/4df64341cc978a7de414", e.f97499a));
            list.add(vVar.m104545b("android.view.inputmethod.InputMethodManager", "mImeInsetsConsumer", "Android Q Beta has a leak where InputMethodManager.mImeInsetsConsumer isn't set to\nnull when the activity is destroyed.", f.f97500a));
            list.add(vVar.m104545b("android.view.inputmethod.InputMethodManager", "mCurrentInputConnection", "In Android Q Beta InputMethodManager keeps its EditableInputConnection after the\nactivity has been destroyed.", g.f97501a));
        }
    },
    LAYOUT_TRANSITION { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ag

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ag$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97504a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104482a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                int i11 = receiver.f97421b;
                return 14 <= i11 && 22 >= i11;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104482a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104545b("android.animation.LayoutTransition$1", "val$parent", "LayoutTransition leaks parent ViewGroup through ViewTreeObserver.OnPreDrawListener When triggered, this leaks stays until the window is destroyed. Tracked here: https://code.google.com/p/android/issues/detail?id=171830", a.f97504a));
        }
    },
    SPELL_CHECKER_SESSION { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bf

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$bf$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97527a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104505a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                int i11 = receiver.f97421b;
                return 16 <= i11 && 24 >= i11;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104505a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104545b("android.view.textservice.SpellCheckerSession$1", "this$0", "SpellCheckerSessionListenerImpl.mHandler is leaking destroyed Activity when the SpellCheckerSession is closed before the service is connected. Tracked here: https://code.google.com/p/android/issues/detail?id=172542", a.f97527a));
        }
    },
    SPELL_CHECKER { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.be

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$be$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97526a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104504a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return receiver.f97421b == 22;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104504a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104545b("android.widget.SpellChecker$1", "this$0", "SpellChecker holds on to a detached view that points to a destroyed activity. mSpellRunnable is being enqueued, and that callback should be removed when  closeSession() is called. Maybe closeSession() wasn't called, or maybe it was  called after the view was detached.", a.f97526a));
        }
    },
    ACTIVITY_CHOOSE_MODEL { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.e

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$e$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97540a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104518a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                int i11 = receiver.f97421b;
                return 15 <= i11 && 22 >= i11;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104518a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            List<AbstractC25621bw> list = references;
            v vVar = EnumC25582ak.f97464ao;
            list.add(vVar.m104545b("androidx.appcompat.internal.widget.ActivityChooserModel", "mActivityChoserModelPolicy", "ActivityChooserModel holds a static reference to the last set ActivityChooserModelPolicy which can be an activity context. Tracked here: https://code.google.com/p/android/issues/detail?id=172659 Hack: https://gist.github.com/andaag/b05ab66ed0f06167d6e0", a.f97540a));
            list.add(v.m104538b(vVar, "android.widget.ActivityChooserModel", "mActivityChoserModelPolicy", "ActivityChooserModel holds a static reference to the last set ActivityChooserModelPolicy which can be an activity context. Tracked here: https://code.google.com/p/android/issues/detail?id=172659 Hack: https://gist.github.com/andaag/b05ab66ed0f06167d6e0", null, 8));
        }
    },
    MEDIA_PROJECTION_CALLBACK { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ao

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ao$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97508a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104486a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                int i11 = receiver.f97421b;
                return 22 <= i11 && 28 >= i11;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104486a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104545b("android.media.projection.MediaProjection$MediaProjectionCallback", "this$0", "MediaProjectionCallback is held by another process, and holds on to MediaProjection\nwhich has an activity as its context.", a.f97508a));
        }
    },
    SPEECH_RECOGNIZER { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bd

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$bd$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97525a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104503a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return receiver.f97421b < 21;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104503a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104545b("android.speech.SpeechRecognizer$InternalListener", "this$0", "Prior to Android 5, SpeechRecognizer.InternalListener was a non static inner class and leaked the SpeechRecognizer which leaked an activity context. Fixed in AOSP: https://github.com/android/platform_frameworks_base/commit /b37866db469e81aca534ff6186bdafd44352329b", a.f97525a));
        }
    },
    ACCOUNT_MANAGER { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.d

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$d$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97539a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104517a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return receiver.f97421b <= 27;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104517a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104545b("android.accounts.AccountManager$AmsTask$Response", "this$1", "AccountManager$AmsTask$Response is a stub and is held in memory by native code, probably because the reference to the response in the other process hasn't been cleared. AccountManager$AmsTask is holding on to the activity reference to use for launching a new sub- Activity. Tracked here: https://code.google.com/p/android/issues/detail?id=173689 Fix: Pass a null activity reference to the AccountManager methods and then deal with the returned future to to get the result and correctly start an activity when it's available.", a.f97539a));
        }
    },
    MEDIA_SCANNER_CONNECTION { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ap

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ap$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97509a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104487a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return receiver.f97421b <= 22;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104487a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104545b("android.media.MediaScannerConnection", "mContext", "The static method MediaScannerConnection.scanFile() takes an activity context but the service might not disconnect after the activity has been destroyed. Tracked here: https://code.google.com/p/android/issues/detail?id=173788 Fix: Create an instance of MediaScannerConnection yourself and pass in the application context. Call connect() and disconnect() manually.", a.f97509a));
        }
    },
    USER_MANAGER__SINSTANCE { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bn

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$bn$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97535a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104513a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                int i11 = receiver.f97421b;
                return 18 <= i11 && 25 >= i11;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104513a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104545b("android.os.UserManager", "mContext", "UserManager has a static sInstance field that creates an instance and caches it the first time UserManager.get() is called. This instance is created with the outer context (which is an activity base context). Tracked here: https://code.google.com/p/android/issues/detail?id=173789 Introduced by: https://github.com/android/platform_frameworks_base/commit/27db46850b708070452c0ce49daf5f79503fbde6 Fix: trigger a call to UserManager.get() in Application.onCreate(), so that the UserManager instance gets cached with a reference to the application context.", a.f97535a));
        }
    },
    APP_WIDGET_HOST_CALLBACKS { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.i

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$i$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97544a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104522a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return receiver.f97421b < 22;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104522a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104545b("android.appwidget.AppWidgetHost$Callbacks", "this$0", "android.appwidget.AppWidgetHost$Callbacks is a stub and is held in memory native code. The reference to the `mContext` was not being cleared, which caused the Callbacks instance to retain this reference Fixed in AOSP: https://github.com/android/platform_frameworks_base/commit/7a96f3c917e0001ee739b65da37b2fadec7d7765", a.f97544a));
        }
    },
    AUDIO_MANAGER { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.k

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$k$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97546a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104524a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return receiver.f97421b <= 22;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104524a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104545b("android.media.AudioManager$1", "this$0", "Prior to Android M, VideoView required audio focus from AudioManager and never abandoned it, which leaks the Activity context through the AudioManager. The root of the problem is that AudioManager uses whichever context it receives, which in the case of the VideoView example is an Activity, even though it only needs the application's context. The issue is fixed in Android M, and the AudioManager now uses the application's context. Tracked here: https://code.google.com/p/android/issues/detail?id=152173 Fix: https://gist.github.com/jankovd/891d96f476f7a9ce24e2", a.f97546a));
        }
    },
    EDITTEXT_BLINK_MESSAGEQUEUE { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.y

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$y$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97560a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104548a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return receiver.f97421b <= 23;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104548a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104545b("android.widget.Editor$Blink", "this$0", "The EditText Blink of the Cursor is implemented using a callback and Messages, which trigger the display of the Cursor. If an AlertDialog or DialogFragment that contains a blinking cursor is detached, a message is posted with a delay after the dialog has been closed and as a result leaks the Activity. This can be fixed manually by calling TextView.setCursorVisible(false) in the dismiss() method of the dialog. Tracked here: https://code.google.com/p/android/issues/detail?id=188551 Fixed in AOSP: https://android.googlesource.com/platform/frameworks/base/+/5b734f2430e9f26c769d6af8ea5645e390fcf5af%5E%21/", a.f97560a));
        }
    },
    CONNECTIVITY_MANAGER__SINSTANCE { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.t

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$t$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97556a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104534a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return receiver.f97421b <= 23;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104534a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104545b("android.net.ConnectivityManager", "sInstance", "ConnectivityManager has a sInstance field that is set when the first ConnectivityManager instance is created. ConnectivityManager has a mContext field. When calling activity.getSystemService(Context.CONNECTIVITY_SERVICE) , the first ConnectivityManager instance is created with the activity context and stored in sInstance. That activity context then leaks forever. Until this is fixed, app developers can prevent this leak by making sure the ConnectivityManager is first created with an App Context. E.g. in some static init do: context.getApplicationContext().getSystemService(Context.CONNECTIVITY_SERVICE) Tracked here: https://code.google.com/p/android/issues/detail?id=198852 Introduced here: https://github.com/android/platform_frameworks_base/commit/e0bef71662d81caaaa0d7214fb0bef5d39996a69", a.f97556a));
        }
    },
    ACCESSIBILITY_NODE_INFO__MORIGINALTEXT { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.c

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$c$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97538a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104516a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                int i11 = receiver.f97421b;
                return 26 <= i11 && 27 >= i11;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104516a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104545b("android.view.accessibility.AccessibilityNodeInfo", "mOriginalText", "AccessibilityNodeInfo has a static sPool of AccessibilityNodeInfo. When AccessibilityNodeInfo instances are released back in the pool, AccessibilityNodeInfo.clear() does not clear the mOriginalText field, which causes spans to leak which in turns causes TextView.ChangeWatcher to leak and the whole view hierarchy. Introduced here: https://android.googlesource.com/platform/frameworks/base/+/193520e3dff5248ddcf8435203bf99d2ba667219%5E%21/core/java/android/view/accessibility/AccessibilityNodeInfo.java", a.f97538a));
        }
    },
    ASSIST_STRUCTURE { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.j

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$j$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97545a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104523a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                int i11 = receiver.f97421b;
                return 24 <= i11 && 29 >= i11;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104523a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104545b("android.app.assist.AssistStructure$ViewNodeText", "mText", "AssistStructure (google assistant / autofill) holds on to text spannables on the screen. TextView.ChangeWatcher and android.widget.Editor end up in spans and typically hold on to the view hierarchy", a.f97545a));
        }
    },
    ACCESSIBILITY_ITERATORS { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.a

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$a$a, reason: collision with other inner class name */
        public static final class C42188a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final C42188a f97492a = new C42188a();

            public C42188a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104470a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return receiver.f97421b == 27;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104470a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104545b("android.widget.AccessibilityIterators$LineTextSegmentIterator", "mLayout", "AccessibilityIterators holds on to text layouts which can hold on to spans TextView.ChangeWatcher and android.widget.Editor end up in spans and typically hold on to the view hierarchy", C42188a.f97492a));
        }
    },
    BIOMETRIC_PROMPT { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.o

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$o$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97550a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104528a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return receiver.f97421b == 28;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104528a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104545b("android.hardware.biometrics.BiometricPrompt", "mFingerprintManager", "BiometricPrompt holds on to a FingerprintManager which holds on to a destroyed activity.", a.f97550a));
        }
    },
    MAGNIFIER { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.al

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$al$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97506a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104484a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return receiver.f97421b == 28;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104484a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104545b("android.widget.Magnifier$InternalPopupWindow", "mCallback", "android.widget.Magnifier.InternalPopupWindow registers a frame callback on android.view.ThreadedRenderer.SimpleRenderer which holds it as a native reference. android.widget.Editor$InsertionHandleView registers an OnOperationCompleteCallback on Magnifier.InternalPopupWindow. These references are held after the activity has been destroyed.", a.f97506a));
        }
    },
    BACKDROP_FRAME_RENDERER__MDECORVIEW { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.n

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$n$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97549a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104527a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                int i11 = receiver.f97421b;
                return 24 <= i11 && 26 >= i11;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104527a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104545b("com.android.internal.policy.BackdropFrameRenderer", "mDecorView", "When BackdropFrameRenderer.releaseRenderer() is called, there's an unknown case where mRenderer becomes null but mChoreographer doesn't and the thread doesn't stop and ends up leaking mDecorView which itself holds on to a destroyed activity", a.f97549a));
        }
    },
    VIEWLOCATIONHOLDER_ROOT { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bo

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$bo$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97536a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104514a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return receiver.f97421b == 28;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104514a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104545b("android.view.ViewGroup$ViewLocationHolder", "mRoot", "In Android P, ViewLocationHolder has an mRoot field that is not cleared in its clear() method. Introduced in https://github.com/aosp-mirror/platform_frameworks_base/commit/86b326012813f09d8f1de7d6d26c986a909d Bug report: https://issuetracker.google.com/issues/112792715", a.f97536a));
        }
    },
    ACCESSIBILITY_NODE_ID_MANAGER { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.b

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$b$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97520a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104498a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                int i11 = receiver.f97421b;
                return 28 <= i11 && 29 >= i11;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104498a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104545b("android.view.accessibility.AccessibilityNodeIdManager", "mIdsToViews", "Android Q Beta added AccessibilityNodeIdManager which stores all views from their\nonAttachedToWindow() call, until detached. Unfortunately it's possible to trigger\nthe view framework to call detach before attach (by having a view removing itself\nfrom its parent in onAttach, which then causes AccessibilityNodeIdManager to keep\nchildren view forever. Future releases of Q will hold weak references.", a.f97520a));
        }
    },
    TEXT_TO_SPEECH { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bk

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$bk$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97532a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104510a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return receiver.f97421b == 24;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104510a(c25581aj));
            }
        }

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$bk$b */
        public static final class b extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final b f97533a = new b();

            public b() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104511a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return receiver.f97421b == 24;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104511a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            List<AbstractC25621bw> list = references;
            v vVar = EnumC25582ak.f97464ao;
            list.add(vVar.m104545b("android.speech.tts.TextToSpeech", "mContext", "TextToSpeech.shutdown() does not release its references to context objects. Furthermore, TextToSpeech instances cannot be garbage collected due to other process keeping the references, resulting the context objects leaked. Developers might be able to mitigate the issue by passing application context to TextToSpeech constructor. Tracked at: https://github.com/square/leakcanary/issues/1210 and https://issuetracker.google.com/issues/129250419", a.f97532a));
            list.add(vVar.m104545b("android.speech.tts.TtsEngines", "mContext", "TextToSpeech.shutdown() does not release its references to context objects. Furthermore, TextToSpeech instances cannot be garbage collected due to other process keeping the references, resulting the context objects leaked. Developers might be able to mitigate the issue by passing application context to TextToSpeech constructor. Tracked at: https://github.com/square/leakcanary/issues/1210 and https://issuetracker.google.com/issues/129250419", b.f97533a));
        }
    },
    CONTROLLED_INPUT_CONNECTION_WRAPPER { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.u
        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(v.m104536a(EnumC25582ak.f97464ao, "android.view.inputmethod.InputMethodManager$ControlledInputConnectionWrapper", "ControlledInputConnectionWrapper is held by a global variable in native code. ", null, 4));
        }
    },
    TOAST_TN { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bm
        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(v.m104536a(EnumC25582ak.f97464ao, "android.widget.Toast$TN", "Toast.TN is held by a global variable in native code due to an IPC call to show the toast.", null, 4));
        }
    },
    APPLICATION_PACKAGE_MANAGER__HAS_SYSTEM_FEATURE_QUERY { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.h

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$h$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97543a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104521a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return receiver.f97421b == 29;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104521a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104545b("android.app.ApplicationPackageManager$HasSystemFeatureQuery", "this$0", "In Android 11 DP 2 ApplicationPackageManager.HasSystemFeatureQuery was an inner class.\nIntroduced in https://cs.android.com/android/_/android/platform/frameworks/base/+/89608118192580ffca026b5dacafa637a556d578\nFixed in https://cs.android.com/android/_/android/platform/frameworks/base/+/1f771846c51148b7cb6283e6dc82a216ffaa5353\nRelated blog: https://dev.to/pyricau/beware-packagemanager-leaks-223g", a.f97543a));
        }
    },
    SPEN_GESTURE_MANAGER { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bg

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$bg$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97528a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104506a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return C35645f0.m144267g(receiver.f97420a, AndroidReferenceMatchers.SAMSUNG) && receiver.f97421b == 19;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104506a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104541a("com.samsung.android.smartclip.SpenGestureManager", "mContext", "SpenGestureManager has a static mContext field that leaks a reference to the activity. Yes, a STATIC mContext field.", a.f97528a));
        }
    },
    CLIPBOARD_UI_MANAGER__SINSTANCE { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.s

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$s$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97555a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104533a(@NotNull C25581aj receiver) {
                int i11;
                C35645f0.m144276p(receiver, "$receiver");
                return C35645f0.m144267g(receiver.f97420a, AndroidReferenceMatchers.SAMSUNG) && 19 <= (i11 = receiver.f97421b) && 21 >= i11;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104533a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104545b("android.sec.clipboard.ClipboardUIManager", "mContext", "ClipboardUIManager is a static singleton that leaks an activity context. Fix: trigger a call to ClipboardUIManager.getInstance() in Application.onCreate() , so that the ClipboardUIManager instance gets cached with a reference to the application context. Example: https://gist.github.com/cypressious/91c4fb1455470d803a602838dfcd5774", a.f97555a));
        }
    },
    SEM_CLIPBOARD_MANAGER__MCONTEXT { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ay

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ay$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97517a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104495a(@NotNull C25581aj receiver) {
                int i11;
                C35645f0.m144276p(receiver, "$receiver");
                return C35645f0.m144267g(receiver.f97420a, AndroidReferenceMatchers.SAMSUNG) && 19 <= (i11 = receiver.f97421b) && 28 >= i11;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104495a(c25581aj));
            }
        }

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ay$b */
        public static final class b extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final b f97518a = new b();

            public b() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104496a(@NotNull C25581aj receiver) {
                int i11;
                C35645f0.m144276p(receiver, "$receiver");
                return C35645f0.m144267g(receiver.f97420a, AndroidReferenceMatchers.SAMSUNG) && 19 <= (i11 = receiver.f97421b) && 28 >= i11;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104496a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            List<AbstractC25621bw> list = references;
            v vVar = EnumC25582ak.f97464ao;
            list.add(vVar.m104542a("com.samsung.android.content.clipboard.SemClipboardManager$1", "SemClipboardManager inner classes are held by native references due to IPC calls ", a.f97517a));
            list.add(vVar.m104542a("com.samsung.android.content.clipboard.SemClipboardManager$3", "SemClipboardManager inner classes are held by native references due to IPC calls ", b.f97518a));
        }
    },
    CLIPBOARD_EX_MANAGER { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.r

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$r$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97552a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104530a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return C35645f0.m144267g(receiver.f97420a, AndroidReferenceMatchers.SAMSUNG) && receiver.f97421b == 23;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104530a(c25581aj));
            }
        }

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$r$b */
        public static final class b extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final b f97553a = new b();

            public b() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104531a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return C35645f0.m144267g(receiver.f97420a, AndroidReferenceMatchers.SAMSUNG) && receiver.f97421b == 23;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104531a(c25581aj));
            }
        }

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$r$c */
        public static final class c extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final c f97554a = new c();

            public c() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104532a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return C35645f0.m144267g(receiver.f97420a, AndroidReferenceMatchers.SAMSUNG) && receiver.f97421b == 22;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104532a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            List<AbstractC25621bw> list = references;
            v vVar = EnumC25582ak.f97464ao;
            list.add(vVar.m104545b("android.sec.clipboard.ClipboardExManager", "mContext", "android.sec.clipboard.ClipboardExManager$IClipboardDataPasteEventImpl$1 is a native callback that holds IClipboardDataPasteEventImpl which holds ClipboardExManager which has a destroyed activity as mContext", a.f97552a));
            list.add(vVar.m104545b("android.sec.clipboard.ClipboardExManager", "mPersonaManager", "android.sec.clipboard.ClipboardExManager$IClipboardDataPasteEventImpl$1 is a native callback that holds IClipboardDataPasteEventImpl which holds ClipboardExManager which holds PersonaManager which has a destroyed activity as mContext", b.f97553a));
            list.add(vVar.m104545b("android.widget.TextView$IClipboardDataPasteEventImpl", "this$0", "TextView$IClipboardDataPasteEventImpl$1 is held by a native ref, and IClipboardDataPasteEventImpl ends up leaking a detached textview", c.f97554a));
        }
    },
    SEM_EMERGENCY_MANAGER__MCONTEXT { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.az

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$az$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97519a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104497a(@NotNull C25581aj receiver) {
                int i11;
                C35645f0.m144276p(receiver, "$receiver");
                return C35645f0.m144267g(receiver.f97420a, AndroidReferenceMatchers.SAMSUNG) && 19 <= (i11 = receiver.f97421b) && 24 >= i11;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104497a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104545b("com.samsung.android.emergencymode.SemEmergencyManager", "mContext", "SemEmergencyManager is a static singleton that leaks a DecorContext. Fix: https://gist.github.com/jankovd/a210460b814c04d500eb12025902d60d", a.f97519a));
        }
    },
    SEM_PERSONA_MANAGER { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ba

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ba$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97521a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104499a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return C35645f0.m144267g(receiver.f97420a, AndroidReferenceMatchers.SAMSUNG) && receiver.f97421b == 24;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104499a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(v.m104538b(EnumC25582ak.f97464ao, "com.samsung.android.knox.SemPersonaManager", "mContext", null, a.f97521a, 4));
        }
    },
    SEM_APP_ICON_SOLUTION { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ax

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ax$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97516a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104494a(@NotNull C25581aj receiver) {
                int i11;
                C35645f0.m144276p(receiver, "$receiver");
                return C35645f0.m144267g(receiver.f97420a, AndroidReferenceMatchers.SAMSUNG) && 28 <= (i11 = receiver.f97421b) && 29 >= i11;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104494a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(v.m104538b(EnumC25582ak.f97464ao, "android.app.SemAppIconSolution", "mContext", null, a.f97516a, 4));
        }
    },
    AW_RESOURCE__SRESOURCES { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.m

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$m$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97548a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104526a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return C35645f0.m144267g(receiver.f97420a, AndroidReferenceMatchers.SAMSUNG) && receiver.f97421b == 19;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104526a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(v.m104535a(EnumC25582ak.f97464ao, "com.android.org.chromium.android_webview.AwResource", "sResources", null, a.f97548a, 4));
        }
    },
    TEXT_VIEW__MLAST_HOVERED_VIEW { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bl

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$bl$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97534a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104512a(@NotNull C25581aj receiver) {
                int i11;
                C35645f0.m144276p(receiver, "$receiver");
                return C35645f0.m144267g(receiver.f97420a, AndroidReferenceMatchers.SAMSUNG) && 19 <= (i11 = receiver.f97421b) && 29 >= i11;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104512a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104541a("android.widget.TextView", "mLastHoveredView", "mLastHoveredView is a static field in TextView that leaks the last hovered view.", a.f97534a));
        }
    },
    PERSONA_MANAGER { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.at

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$at$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97513a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104491a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return C35645f0.m144267g(receiver.f97420a, AndroidReferenceMatchers.SAMSUNG) && receiver.f97421b == 19;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104491a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104545b("android.os.PersonaManager", "mContext", "android.app.LoadedApk.mResources has a reference to android.content.res.Resources.mPersonaManager which has a reference to android.os.PersonaManager.mContext which is an activity.", a.f97513a));
        }
    },
    RESOURCES__MCONTEXT { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.aw

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$aw$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97515a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104493a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return C35645f0.m144267g(receiver.f97420a, AndroidReferenceMatchers.SAMSUNG) && receiver.f97421b == 19;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104493a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104545b("android.content.res.Resources", "mContext", "In AOSP the Resources class does not have a context. Here we have ZygoteInit.mResources (static field) holding on to a Resources instance that has a context that is the activity. Observed here: https://github.com/square/leakcanary/issues/1#issue-74450184", a.f97515a));
        }
    },
    VIEW_CONFIGURATION__MCONTEXT { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bp

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$bp$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97537a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104515a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return C35645f0.m144267g(receiver.f97420a, AndroidReferenceMatchers.SAMSUNG) && receiver.f97421b == 19;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104515a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104545b("android.view.ViewConfiguration", "mContext", "In AOSP the ViewConfiguration class does not have a context. Here we have ViewConfiguration.sConfigurations (static field) holding on to a ViewConfiguration instance that has a context that is the activity. Observed here: https://github.com/square/leakcanary/issues/1#issuecomment-100324683", a.f97537a));
        }
    },
    AUDIO_MANAGER__MCONTEXT_STATIC { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.l

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$l$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97547a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104525a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return C35645f0.m144267g(receiver.f97420a, AndroidReferenceMatchers.SAMSUNG) && receiver.f97421b == 19;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104525a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104541a("android.media.AudioManager", "mContext_static", "Samsung added a static mContext_static field to AudioManager, holds a reference to the activity. Observed here: https://github.com/square/leakcanary/issues/32", a.f97547a));
        }
    },
    ACTIVITY_MANAGER_MCONTEXT { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.g

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$g$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97542a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104520a(@NotNull C25581aj receiver) {
                int i11;
                C35645f0.m144276p(receiver, "$receiver");
                return C35645f0.m144267g(receiver.f97420a, AndroidReferenceMatchers.SAMSUNG) && 22 <= (i11 = receiver.f97421b) && 23 >= i11;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104520a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104541a("android.app.ActivityManager", "mContext", "Samsung added a static mContext field to ActivityManager, holds a reference to the activity. Observed here: https://github.com/square/leakcanary/issues/177 Fix in comment: https://github.com/square/leakcanary/issues/177#issuecomment-222724283", a.f97542a));
        }
    },
    STATIC_MTARGET_VIEW { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bh

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$bh$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97529a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104507a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return C35645f0.m144267g(receiver.f97420a, AndroidReferenceMatchers.SAMSUNG) && receiver.f97421b == 27;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104507a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104541a("android.widget.TextView", "mTargetView", "Samsung added a static mTargetView field to TextView which holds on to detached views.", a.f97529a));
        }
    },
    MULTI_WINDOW_DECOR_SUPPORT__MWINDOW { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ar

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ar$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97511a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104489a(@NotNull C25581aj receiver) {
                int i11;
                C35645f0.m144276p(receiver, "$receiver");
                return C35645f0.m144267g(receiver.f97420a, AndroidReferenceMatchers.SAMSUNG) && 26 <= (i11 = receiver.f97421b) && 29 >= i11;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104489a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104545b("com.android.internal.policy.MultiWindowDecorSupport", "mWindow", "DecorView isn't leaking but its mDecorViewSupport field holds\na MultiWindowDecorSupport which has a mWindow field which holds a leaking PhoneWindow.\nDecorView.mDecorViewSupport doesn't exist in AOSP.\nFiled here: https://github.com/square/leakcanary/issues/1819", a.f97511a));
        }
    },
    GESTURE_BOOST_MANAGER { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ac

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ac$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97494a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104472a(@NotNull C25581aj receiver) {
                int i11;
                C35645f0.m144276p(receiver, "$receiver");
                return C35645f0.m144267g(receiver.f97420a, "HUAWEI") && 24 <= (i11 = receiver.f97421b) && 25 >= i11;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104472a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104541a("android.gestureboost.GestureBoostManager", "mContext", "GestureBoostManager is a static singleton that leaks an activity context. Fix: https://github.com/square/leakcanary/issues/696#issuecomment-296420756", a.f97494a));
        }
    },
    BUBBLE_POPUP_HELPER__SHELPER { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.q

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$q$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97551a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104529a(@NotNull C25581aj receiver) {
                int i11;
                C35645f0.m144276p(receiver, "$receiver");
                return C35645f0.m144267g(receiver.f97420a, AndroidReferenceMatchers.f111286LG) && 19 <= (i11 = receiver.f97421b) && 22 >= i11;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104529a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104541a("android.widget.BubblePopupHelper", "sHelper", "A static helper for EditText bubble popups leaks a reference to the latest focused view.", a.f97551a));
        }
    },
    LGCONTEXT__MCONTEXT { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ak

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ak$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97505a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104483a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return C35645f0.m144267g(receiver.f97420a, AndroidReferenceMatchers.f111286LG) && receiver.f97421b == 21;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104483a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104545b("com.lge.systemservice.core.LGContext", "mContext", "LGContext is a static singleton that leaks an activity context.", a.f97505a));
        }
    },
    SMART_COVER_MANAGER { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bb

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$bb$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97522a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104500a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return C35645f0.m144267g(receiver.f97420a, AndroidReferenceMatchers.f111286LG) && receiver.f97421b == 27;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104500a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104545b("com.lge.systemservice.core.SmartCoverManager", "mContext", "SmartCoverManager$CallbackRegister is a callback held by a native ref, and SmartCoverManager ends up leaking an activity context.", a.f97522a));
        }
    },
    MAPPER_CLIENT { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.an

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$an$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97507a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104485a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return C35645f0.m144267g(receiver.f97420a, AndroidReferenceMatchers.NVIDIA) && receiver.f97421b == 19;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104485a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104545b("com.nvidia.ControllerMapper.MapperClient$ServiceClient", "this$0", "Not sure exactly what ControllerMapper is about, but there is an anonymous Handler in ControllerMapper.MapperClient.ServiceClient, which leaks ControllerMapper.MapperClient which leaks the activity context.", a.f97507a));
        }
    },
    SYSTEM_SENSOR_MANAGER__MAPPCONTEXTIMPL { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bi

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$bi$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97530a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104508a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                if (C35645f0.m144267g(receiver.f97420a, "LENOVO") && receiver.f97421b == 19) {
                    return true;
                }
                return C35645f0.m144267g(receiver.f97420a, "vivo") && receiver.f97421b == 22;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104508a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104541a("android.hardware.SystemSensorManager", "mAppContextImpl", "SystemSensorManager stores a reference to context in a static field in its constructor. Fix: use application context to get SensorManager", a.f97530a));
        }
    },
    INSTRUMENTATION_RECOMMEND_ACTIVITY { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ae

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ae$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97502a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104480a(@NotNull C25581aj receiver) {
                int i11;
                C35645f0.m144276p(receiver, "$receiver");
                return C35645f0.m144267g(receiver.f97420a, AndroidReferenceMatchers.MEIZU) && 21 <= (i11 = receiver.f97421b) && 22 >= i11;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104480a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104541a("android.app.Instrumentation", "mRecommendActivity", "Instrumentation would leak com.android.internal.app.RecommendActivity (in framework.jar) in Meizu FlymeOS 4.5 and above, which is based on Android 5.0 and  above", a.f97502a));
        }
    },
    DEVICE_POLICY_MANAGER__SETTINGS_OBSERVER { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.x

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$x$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97559a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104547a(@NotNull C25581aj receiver) {
                int i11;
                C35645f0.m144276p(receiver, "$receiver");
                return C35645f0.m144267g(receiver.f97420a, AndroidReferenceMatchers.MOTOROLA) && 19 <= (i11 = receiver.f97421b) && 22 >= i11;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104547a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104545b("android.app.admin.DevicePolicyManager$SettingsObserver", "this$0", "DevicePolicyManager keeps a reference to the context it has been created with instead of extracting the application context. In this Motorola build, DevicePolicyManager has an inner SettingsObserver class that is a content observer, which is held into memory by a binder transport object.", a.f97559a));
        }
    },
    EXTENDED_STATUS_BAR_MANAGER { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.aa

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$aa$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97493a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104471a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return C35645f0.m144267g(receiver.f97420a, AndroidReferenceMatchers.SHARP) && receiver.f97421b == 29;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104471a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104541a("android.app.ExtendedStatusBarManager", "sInstance", "ExtendedStatusBarManager is held in a static sInstance field and has a mContext\nfield which references a decor context which references a destroyed activity.", a.f97493a));
        }
    },
    OEM_SCENE_CALL_BLOCKER { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.as

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$as$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97512a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104490a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return C35645f0.m144267g(receiver.f97420a, AndroidReferenceMatchers.ONE_PLUS) && receiver.f97421b == 28;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104490a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104541a("com.oneplus.util.OemSceneCallBlocker", "sContext", "OemSceneCallBlocker has a sContext static field which holds on to an activity instance.", a.f97512a));
        }
    },
    RAZER_TEXT_KEY_LISTENER__MCONTEXT { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.au

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$au$a */
        public static final class a extends Lambda implements InterfaceC39210l<C25581aj, Boolean> {

            /* renamed from: a */
            public static final a f97514a = new a();

            public a() {
                super(1);
            }

            /* renamed from: a */
            public final boolean m104492a(@NotNull C25581aj receiver) {
                C35645f0.m144276p(receiver, "$receiver");
                return C35645f0.m144267g(receiver.f97420a, AndroidReferenceMatchers.RAZER) && receiver.f97421b == 28;
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
                return Boolean.valueOf(m104492a(c25581aj));
            }
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104545b("android.text.method.TextKeyListener", "mContext", "In AOSP, TextKeyListener instances are held in a TextKeyListener.sInstances static\narray. The Razer implementation added a mContext field, creating activity leaks.", a.f97514a));
        }
    },
    REFERENCES { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.av
        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            List<AbstractC25621bw> list = references;
            v vVar = EnumC25582ak.f97464ao;
            String name = WeakReference.class.getName();
            C35645f0.m144275o(name, "WeakReference::class.java.name");
            list.add(vVar.m104540a(name, "referent"));
            list.add(vVar.m104540a("leakcanary.KeyedWeakReference", "referent"));
            String name2 = SoftReference.class.getName();
            C35645f0.m144275o(name2, "SoftReference::class.java.name");
            list.add(vVar.m104540a(name2, "referent"));
            String name3 = PhantomReference.class.getName();
            C35645f0.m144275o(name3, "PhantomReference::class.java.name");
            list.add(vVar.m104540a(name3, "referent"));
            list.add(vVar.m104540a("java.lang.ref.Finalizer", "prev"));
            list.add(vVar.m104540a("java.lang.ref.Finalizer", "element"));
            list.add(vVar.m104540a("java.lang.ref.Finalizer", "next"));
            list.add(vVar.m104540a("java.lang.ref.FinalizerReference", "prev"));
            list.add(vVar.m104540a("java.lang.ref.FinalizerReference", "element"));
            list.add(vVar.m104540a("java.lang.ref.FinalizerReference", "next"));
            list.add(vVar.m104540a("sun.misc.Cleaner", "prev"));
            list.add(vVar.m104540a("sun.misc.Cleaner", "next"));
        }
    },
    FINALIZER_WATCHDOG_DAEMON { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ab
        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104539a("FinalizerWatchdogDaemon"));
        }
    },
    MAIN { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.am
        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104539a("main"));
        }
    },
    LEAK_CANARY_THREAD { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.aj
        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104539a("LeakCanary-Heap-Dump"));
        }
    },
    LEAK_CANARY_HEAP_DUMPER { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ah
        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104540a("leakcanary.internal.AndroidHeapDumper", "resumedActivity"));
        }
    },
    LEAK_CANARY_INTERNAL { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ai
        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104540a("leakcanary.internal.InternalLeakCanary", "application"));
        }
    },
    EVENT_RECEIVER__MMESSAGE_QUEUE { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.z
        @Override // com.efs.sdk.memleaksdk.monitor.internal.EnumC25582ak
        /* renamed from: a */
        public void mo104469a(@NotNull List<AbstractC25621bw> references) {
            C35645f0.m144276p(references, "references");
            references.add(EnumC25582ak.f97464ao.m104540a("android.view.Choreographer$FrameDisplayEventReceiver", "mMessageQueue"));
        }
    };


    /* renamed from: ao */
    @NotNull
    public static final v f97464ao = new v(0);

    /* renamed from: aq */
    private static final InterfaceC39210l<C25581aj, Boolean> f97466aq = new InterfaceC39210l<C25581aj, Boolean>() { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.w
        @Override // q50.InterfaceC39210l
        public /* synthetic */ Boolean invoke(C25581aj c25581aj) {
            C25581aj receiver = c25581aj;
            C35645f0.m144276p(receiver, "$receiver");
            return Boolean.TRUE;
        }
    };

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$v */
    public static final class v {

        /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$v$a */
        public static final class a extends Lambda implements InterfaceC39210l<InterfaceC25592au, Boolean> {

            /* renamed from: a */
            final /* synthetic */ InterfaceC39210l f97557a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC39210l interfaceC39210l) {
                super(1);
                this.f97557a = interfaceC39210l;
            }

            /* renamed from: a */
            public final boolean m104546a(@NotNull InterfaceC25592au graph) {
                C35645f0.m144276p(graph, "graph");
                return ((Boolean) this.f97557a.invoke(C25581aj.f97419c.m104465a(graph))).booleanValue();
            }

            @Override // q50.InterfaceC39210l
            public /* synthetic */ Boolean invoke(InterfaceC25592au interfaceC25592au) {
                return Boolean.valueOf(m104546a(interfaceC25592au));
            }
        }

        private v() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        public static /* synthetic */ C25612bn m104538b(v vVar, String str, String str2, String str3, InterfaceC39210l interfaceC39210l, int i11) {
            if ((i11 & 4) != 0) {
                str3 = "";
            }
            if ((i11 & 8) != 0) {
                interfaceC39210l = EnumC25582ak.f97466aq;
            }
            return vVar.m104545b(str, str2, str3, interfaceC39210l);
        }

        @NotNull
        /* renamed from: a */
        public final List<AbstractC25621bw> m104543a() {
            v vVar = EnumC25582ak.f97464ao;
            EnumSet enumSetAllOf = EnumSet.allOf(EnumC25582ak.class);
            C35645f0.m144275o(enumSetAllOf, "EnumSet.allOf(AndroidRef…enceMatchers::class.java)");
            return vVar.m104544a(enumSetAllOf);
        }

        public /* synthetic */ v(byte b11) {
            this();
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: a */
        public final List<AbstractC25621bw> m104544a(@NotNull Set<? extends EnumC25582ak> referenceMatchers) {
            C35645f0.m144276p(referenceMatchers, "referenceMatchers");
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = referenceMatchers.iterator();
            while (it.hasNext()) {
                ((EnumC25582ak) it.next()).mo104469a(arrayList);
            }
            return arrayList;
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: b */
        public final C25612bn m104545b(@NotNull String className, @NotNull String fieldName, @NotNull String description, @NotNull InterfaceC39210l<? super C25581aj, Boolean> patternApplies) {
            C35645f0.m144276p(className, "className");
            C35645f0.m144276p(fieldName, "fieldName");
            C35645f0.m144276p(description, "description");
            C35645f0.m144276p(patternApplies, "patternApplies");
            return m104537a(new AbstractC25622bx.b(className, fieldName), description, patternApplies);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public static /* synthetic */ C25612bn m104535a(v vVar, String str, String str2, String str3, InterfaceC39210l interfaceC39210l, int i11) {
            if ((i11 & 4) != 0) {
                str3 = "";
            }
            if ((i11 & 8) != 0) {
                interfaceC39210l = EnumC25582ak.f97466aq;
            }
            return vVar.m104541a(str, str2, str3, interfaceC39210l);
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: a */
        public final C25612bn m104541a(@NotNull String className, @NotNull String fieldName, @NotNull String description, @NotNull InterfaceC39210l<? super C25581aj, Boolean> patternApplies) {
            C35645f0.m144276p(className, "className");
            C35645f0.m144276p(fieldName, "fieldName");
            C35645f0.m144276p(description, "description");
            C35645f0.m144276p(patternApplies, "patternApplies");
            return m104537a(new AbstractC25622bx.e(className, fieldName), description, patternApplies);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public static /* synthetic */ C25612bn m104536a(v vVar, String str, String str2, InterfaceC39210l interfaceC39210l, int i11) {
            if ((i11 & 2) != 0) {
                str2 = "";
            }
            if ((i11 & 4) != 0) {
                interfaceC39210l = EnumC25582ak.f97466aq;
            }
            return vVar.m104542a(str, str2, (InterfaceC39210l<? super C25581aj, Boolean>) interfaceC39210l);
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: a */
        public final C25612bn m104542a(@NotNull String className, @NotNull String description, @NotNull InterfaceC39210l<? super C25581aj, Boolean> patternApplies) {
            C35645f0.m144276p(className, "className");
            C35645f0.m144276p(description, "description");
            C35645f0.m144276p(patternApplies, "patternApplies");
            return m104537a(new AbstractC25622bx.d(className), description, patternApplies);
        }

        /* renamed from: a */
        private final C25612bn m104537a(AbstractC25622bx abstractC25622bx, String str, InterfaceC39210l<? super C25581aj, Boolean> interfaceC39210l) {
            return new C25612bn(abstractC25622bx, str, new a(interfaceC39210l));
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: a */
        public final C25603be m104540a(@NotNull String className, @NotNull String fieldName) {
            C35645f0.m144276p(className, "className");
            C35645f0.m144276p(fieldName, "fieldName");
            return new C25603be(new AbstractC25622bx.b(className, fieldName));
        }

        @InterfaceC38930o
        @NotNull
        /* renamed from: a */
        public final C25603be m104539a(@NotNull String threadName) {
            C35645f0.m144276p(threadName, "threadName");
            return new C25603be(new AbstractC25622bx.c(threadName));
        }
    }

    /* renamed from: a */
    public abstract void mo104469a(@NotNull List<AbstractC25621bw> list);

    /* synthetic */ EnumC25582ak(byte b11) {
        this();
    }

    @NotNull
    /* renamed from: b */
    public static final List<AbstractC25621bw> m104468b() {
        return f97464ao.m104543a();
    }
}
