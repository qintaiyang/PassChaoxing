package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.app.LoaderManager;
import android.content.Context;
import android.content.Intent;
import android.content.Loader;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.C12277k;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerFragment;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.chaoxing.study.screencast.view.RockerView;
import com.chaoxing.study.screencast.view.ScreenCastImageController;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.loader.DataLoader;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.fort.andjni.JniLib;
import com.google.gson.C26863f;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import gi.C33360b;
import ie.C33960f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p045b9.C2929l;
import p045b9.InterfaceC2930m;
import p624he.C33627c;
import p968ts.C40349c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicImageViewerActivity extends BaseActivity implements InterfaceC2930m, TopicImageViewerFragment.InterfaceC15577j0 {

    /* renamed from: A */
    public static final int f54518A = 2;

    /* renamed from: B */
    public static final int f54519B = 3;

    /* renamed from: C */
    public static final int f54520C = 4;

    /* renamed from: D */
    public static final int f54521D = 0;

    /* renamed from: E */
    public static final int f54522E = 1;

    /* renamed from: F */
    public static int f54523F = 17432576;

    /* renamed from: G */
    public static int f54524G = 17432577;

    /* renamed from: u */
    public static final int f54525u = 35193;

    /* renamed from: v */
    public static final int f54526v = 35200;

    /* renamed from: w */
    public static final int f54527w = 35201;

    /* renamed from: x */
    public static final int f54528x = 35202;

    /* renamed from: y */
    public static final int f54529y = -1;

    /* renamed from: z */
    public static final int f54530z = 1;

    /* renamed from: a */
    public int f54531a;

    /* renamed from: b */
    public ArrayList<String> f54532b;

    /* renamed from: c */
    public ArrayList<TopicImage> f54533c;

    /* renamed from: d */
    public View f54534d;

    /* renamed from: e */
    public ImageViewPager f54535e;

    /* renamed from: f */
    public ScreenCastImageController f54536f;

    /* renamed from: h */
    public FragmentStatePagerAdapter f54538h;

    /* renamed from: i */
    public boolean f54539i;

    /* renamed from: j */
    public boolean f54540j;

    /* renamed from: m */
    public int f54543m;

    /* renamed from: p */
    public String f54546p;

    /* renamed from: q */
    public boolean f54547q;

    /* renamed from: g */
    public List<TopicImageViewerFragment> f54537g = new ArrayList();

    /* renamed from: k */
    public int f54541k = -1;

    /* renamed from: l */
    public int f54542l = 0;

    /* renamed from: n */
    public ArrayList<String> f54544n = new ArrayList<>();

    /* renamed from: o */
    public ArrayList<TopicImage> f54545o = new ArrayList<>();

    /* renamed from: r */
    public ScreenCastImageController.InterfaceC24796b f54548r = new C15552c();

    /* renamed from: s */
    public RockerView.InterfaceC24786d f54549s = new C15553d();

    /* renamed from: t */
    public DataLoader.OnCompleteListener f54550t = new C15554e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerActivity$a */
    public class C15550a implements Observer<InterfaceC2930m.a> {
        public C15550a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable InterfaceC2930m.a insets) {
            if (TopicImageViewerActivity.this.f54534d != null) {
                TopicImageViewerActivity.this.f54534d.setPadding(TopicImageViewerActivity.this.f54534d.getPaddingLeft(), TopicImageViewerActivity.this.f54534d.getPaddingTop(), TopicImageViewerActivity.this.f54534d.getPaddingRight(), insets.f2962a.bottom);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerActivity$b */
    public class C15551b implements ViewPager.OnPageChangeListener {
        public C15551b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int position) {
            if (TopicImageViewerActivity.this.f54541k == 1) {
                ArrayList arrayList = new ArrayList();
                TopicImageViewerFragment topicImageViewerFragment = TopicImageViewerActivity.this.f54537g.get(position);
                topicImageViewerFragment.m60284Ab();
                if (TopicImageViewerActivity.this.f54544n == null || TopicImageViewerActivity.this.f54544n.isEmpty() || TopicImageViewerActivity.this.f54544n.size() <= position) {
                    return;
                }
                arrayList.add((String) TopicImageViewerActivity.this.f54544n.get(position));
                TopicImageViewerActivity.this.m60158U5(1, 1, arrayList, position);
                if (position < 0 || position >= TopicImageViewerActivity.this.f54537g.size()) {
                    return;
                }
                topicImageViewerFragment.m60289Ib();
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int state) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerActivity$c */
    public class C15552c implements ScreenCastImageController.InterfaceC24796b {
        @Override // com.chaoxing.study.screencast.view.ScreenCastImageController.InterfaceC24796b
        /* renamed from: a */
        public void mo60177a(int clickMode) {
            if (clickMode == 2) {
                C40349c.m163836b().m163841g(1);
            } else {
                C40349c.m163836b().m163841g(0);
            }
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastImageController.InterfaceC24796b
        /* renamed from: c */
        public void mo60179c(int clickMode) {
            if (clickMode == 2) {
                C40349c.m163836b().m163841g(2);
            } else {
                C40349c.m163836b().m163841g(0);
            }
        }

        public C15552c() {
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastImageController.InterfaceC24796b
        /* renamed from: b */
        public void mo60178b() {
            TopicImageViewerActivity.this.m60164j5();
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastImageController.InterfaceC24796b
        /* renamed from: d */
        public void mo60180d() {
            TopicImageViewerActivity.this.m60173x5(1);
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastImageController.InterfaceC24796b
        /* renamed from: e */
        public void mo60181e() {
            TopicImageViewerActivity.this.m60171v5();
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastImageController.InterfaceC24796b
        /* renamed from: f */
        public void mo60182f() {
            TopicImageViewerActivity.this.m60173x5(0);
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastImageController.InterfaceC24796b
        /* renamed from: t */
        public void mo60183t() {
            C40349c.m163836b().m163841g(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerActivity$d */
    public class C15553d implements RockerView.InterfaceC24786d {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerActivity$d$a */
        public class a implements C12277k.b {
            public a() {
            }

            @Override // com.chaoxing.mobile.fanya.C12277k.b
            /* renamed from: a */
            public void mo47407a(int count) {
                TopicImageViewerActivity.this.m60169t5(1);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerActivity$d$b */
        public class b implements C12277k.b {
            public b() {
            }

            @Override // com.chaoxing.mobile.fanya.C12277k.b
            /* renamed from: a */
            public void mo47407a(int count) {
                TopicImageViewerActivity.this.m60169t5(2);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerActivity$d$c */
        public class c implements C12277k.b {
            public c() {
            }

            @Override // com.chaoxing.mobile.fanya.C12277k.b
            /* renamed from: a */
            public void mo47407a(int count) {
                TopicImageViewerActivity.this.m60169t5(3);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerActivity$d$d */
        public class d implements C12277k.b {
            public d() {
            }

            @Override // com.chaoxing.mobile.fanya.C12277k.b
            /* renamed from: a */
            public void mo47407a(int count) {
                TopicImageViewerActivity.this.m60169t5(4);
            }
        }

        public C15553d() {
        }

        @Override // com.chaoxing.study.screencast.view.RockerView.InterfaceC24786d
        /* renamed from: a */
        public void mo60184a(RockerView.Direction direction) {
            C12277k.m47402e().m47406i();
            if (direction == RockerView.Direction.DIRECTION_UP) {
                C12277k.m47402e().m47405h();
                C12277k.m47402e().m47404g(new a());
                return;
            }
            if (direction == RockerView.Direction.DIRECTION_DOWN) {
                C12277k.m47402e().m47405h();
                C12277k.m47402e().m47404g(new b());
                return;
            }
            if (direction == RockerView.Direction.DIRECTION_LEFT) {
                C12277k.m47402e().m47405h();
                C12277k.m47402e().m47404g(new c());
            } else if (direction == RockerView.Direction.DIRECTION_RIGHT) {
                C12277k.m47402e().m47405h();
                C12277k.m47402e().m47404g(new d());
            } else if (direction == RockerView.Direction.DIRECTION_CENTER) {
                TopicImageViewerActivity.this.m60169t5(-1);
            }
        }

        @Override // com.chaoxing.study.screencast.view.RockerView.InterfaceC24786d
        public void onFinish() {
        }

        @Override // com.chaoxing.study.screencast.view.RockerView.InterfaceC24786d
        public void onStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerActivity$e */
    public class C15554e implements DataLoader.OnCompleteListener {
        public C15554e() {
        }

        @Override // com.fanzhou.loader.DataLoader.OnCompleteListener
        public void onCompleteInBackground(int loaderId, Result result) {
            switch (loaderId) {
                case 35200:
                case 35201:
                case 35202:
                    DataParser.parseResultStatus(TopicImageViewerActivity.this.getApplicationContext(), result);
                    break;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerActivity$f */
    public class C15555f implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public HashMap<String, String> f54560a;

        /* renamed from: b */
        public int f54561b;

        public C15555f(HashMap<String, String> fields) {
            this.f54560a = fields;
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            TopicImageViewerActivity.this.getLoaderManager().destroyLoader(loader.getId());
            switch (loader.getId()) {
                case 35200:
                    TopicImageViewerActivity.this.m60174y5(data, this.f54561b);
                    break;
                case 35201:
                    TopicImageViewerActivity.this.m60172w5(data);
                    break;
                case 35202:
                    TopicImageViewerActivity.this.m60170u5(data, this.f54561b);
                    break;
            }
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            args.putSerializable("fieldsMap", this.f54560a);
            DataLoader dataLoader = new DataLoader(TopicImageViewerActivity.this, args);
            dataLoader.setOnCompleteListener(TopicImageViewerActivity.this.f54550t);
            return dataLoader;
        }

        public C15555f(HashMap<String, String> fields, int operationType) {
            this.f54560a = fields;
            this.f54561b = operationType;
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerActivity$g */
    public class C15556g extends FragmentStatePagerAdapter {
        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(Object object) {
            return -2;
        }

        public C15556g(FragmentManager fm2) {
            super(fm2);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return TopicImageViewerActivity.this.f54537g.size();
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        public Fragment getItem(int position) {
            return TopicImageViewerActivity.this.f54537g.get(position);
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup container, int position, Object object) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerActivity$h */
    public class RunnableC15557h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private RunnableC15557h() {
        }

        public /* synthetic */ RunnableC15557h(TopicImageViewerActivity topicImageViewerActivity, C15550a c15550a) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TopicImageViewerActivity.this.m60161W5();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: J5 */
    public static void m60138J5(Fragment fragment, List<TopicImage> imageList, int offset, boolean canCheckOriImg, int requestCode) {
        m60139K5(fragment, imageList, offset, canCheckOriImg, true, requestCode);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(TopicImageViewerActivity.class, this, savedInstanceState, 44);
    }

    /* renamed from: y5 */
    public final void m60174y5(Result data, int zoomType) {
        m60162Y5(zoomType, true);
        if (data.getStatus() == 1) {
            return;
        }
        C6518a.m23606k(this, data.getMessage()).m23623s();
    }

    /* renamed from: A5 */
    public static void m60131A5(Activity activity, TopicImage image, boolean canCheckOriImg, int requestCode) {
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        arrayList.add(image);
        bundle.putParcelableArrayList("imageItemList", new ArrayList<>(arrayList));
        bundle.putInt("offset", 0);
        bundle.putBoolean("canCheckOriImg", canCheckOriImg);
        Intent intent = new Intent(activity, (Class<?>) TopicImageViewerActivity.class);
        intent.putExtra("args", bundle);
        activity.startActivityForResult(intent, requestCode);
        activity.overridePendingTransition(f54523F, f54524G);
    }

    /* renamed from: C5 */
    public static void m60132C5(Context context, List<String> imageList, int offset) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (!C22766f.m91330a(imageList)) {
            arrayList.addAll(imageList);
        }
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("imageUrlList", arrayList);
        bundle.putInt("offset", offset);
        Intent intent = new Intent(context, (Class<?>) TopicImageViewerActivity.class);
        intent.putExtra("args", bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
        if (context instanceof Activity) {
            ((Activity) context).overridePendingTransition(f54523F, f54524G);
        }
    }

    /* renamed from: E5 */
    public static void m60133E5(Context context, List<String> imageList, int offset, boolean canCheckOriImg) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (!C22766f.m91330a(imageList)) {
            arrayList.addAll(imageList);
        }
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("imageUrlList", arrayList);
        bundle.putInt("offset", offset);
        bundle.putBoolean("canCheckOriImg", canCheckOriImg);
        Intent intent = new Intent(context, (Class<?>) TopicImageViewerActivity.class);
        intent.putExtra("args", bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
        if (context instanceof Activity) {
            ((Activity) context).overridePendingTransition(f54523F, f54524G);
        }
    }

    /* renamed from: F5 */
    public static void m60134F5(Context context, List<String> imageList, int offset, boolean canCheckOriImg, boolean canCompare) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (!C22766f.m91330a(imageList)) {
            arrayList.addAll(imageList);
        }
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("imageUrlList", arrayList);
        bundle.putInt("offset", offset);
        bundle.putBoolean("canCheckOriImg", canCheckOriImg);
        bundle.putBoolean("canCompare", canCompare);
        Intent intent = new Intent(context, (Class<?>) TopicImageViewerActivity.class);
        intent.putExtra("args", bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
        if (context instanceof Activity) {
            ((Activity) context).overridePendingTransition(f54523F, f54524G);
        }
    }

    /* renamed from: G5 */
    public static void m60135G5(Context context, List<TopicImage> imageList, int offset, boolean canCheckOriImg) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("imageItemList", new ArrayList<>(imageList));
        bundle.putInt("offset", offset);
        bundle.putBoolean("canCheckOriImg", canCheckOriImg);
        Intent intent = new Intent(context, (Class<?>) TopicImageViewerActivity.class);
        intent.putExtra("args", bundle);
        context.startActivity(intent);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        if (context instanceof Activity) {
            ((Activity) context).overridePendingTransition(f54523F, f54524G);
        }
    }

    /* renamed from: H5 */
    public static void m60136H5(Context context, List<TopicImage> imageList, int offset, boolean canCheckOriImg) {
        Bundle bundle = new Bundle();
        C12265d.m47318b().m47322e(C12265d.f42152c, imageList);
        bundle.putInt("offset", offset);
        bundle.putBoolean("canCheckOriImg", canCheckOriImg);
        Intent intent = new Intent(context, (Class<?>) TopicImageViewerActivity.class);
        intent.putExtra("args", bundle);
        context.startActivity(intent);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        if (context instanceof Activity) {
            ((Activity) context).overridePendingTransition(f54523F, f54524G);
        }
    }

    /* renamed from: I5 */
    public static void m60137I5(Activity activity, List<TopicImage> imageList, int offset, boolean canCheckOriImg, int requestCode) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("imageItemList", new ArrayList<>(imageList));
        bundle.putInt("offset", offset);
        bundle.putBoolean("canCheckOriImg", canCheckOriImg);
        Intent intent = new Intent(activity, (Class<?>) TopicImageViewerActivity.class);
        intent.putExtra("args", bundle);
        activity.startActivityForResult(intent, requestCode);
        activity.overridePendingTransition(f54523F, f54524G);
    }

    /* renamed from: K5 */
    public static void m60139K5(Fragment fragment, List<TopicImage> imageList, int offset, boolean canCheckOriImg, boolean webp, int requestCode) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("imageItemList", new ArrayList<>(imageList));
        bundle.putInt("offset", offset);
        bundle.putBoolean("canCheckOriImg", canCheckOriImg);
        bundle.putBoolean("webp", webp);
        Intent intent = new Intent(fragment.getContext(), (Class<?>) TopicImageViewerActivity.class);
        intent.putExtra("args", bundle);
        fragment.startActivityForResult(intent, requestCode);
        fragment.getActivity().overridePendingTransition(f54523F, f54524G);
    }

    /* renamed from: L5 */
    public static void m60140L5(Context context, List<TopicImage> imageList, int offset, boolean canCheckOriImg) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("imageItemList", new ArrayList<>(imageList));
        bundle.putInt("offset", offset);
        bundle.putBoolean("canCheckOriImg", canCheckOriImg);
        Intent intent = new Intent(context, (Class<?>) TopicImageViewerActivity.class);
        intent.putExtra("args", bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
        if (context instanceof Activity) {
            ((Activity) context).overridePendingTransition(0, 0);
        }
    }

    /* renamed from: O5 */
    public static void m60141O5(Activity activity, List<TopicImage> imageList, int offset, boolean canCheckOriImg, int from, int requestCode, String jsonSrt) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("imageItemList", new ArrayList<>(imageList));
        bundle.putInt("offset", offset);
        bundle.putBoolean("canCheckOriImg", canCheckOriImg);
        bundle.putInt(C10883e.f36843a, from);
        bundle.putString("jsonSrt", jsonSrt);
        Intent intent = new Intent(activity, (Class<?>) TopicImageViewerActivity.class);
        intent.putExtra("args", bundle);
        activity.startActivityForResult(intent, requestCode);
        activity.overridePendingTransition(f54523F, f54524G);
    }

    /* renamed from: P5 */
    public static void m60142P5(Context context, List<TopicImage> imageList, int offset, boolean canCheckOriImg, int from, String jsonSrt) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("imageItemList", new ArrayList<>(imageList));
        bundle.putInt("offset", offset);
        bundle.putBoolean("canCheckOriImg", canCheckOriImg);
        bundle.putInt(C10883e.f36843a, from);
        bundle.putString("jsonSrt", jsonSrt);
        Intent intent = new Intent(context, (Class<?>) TopicImageViewerActivity.class);
        intent.putExtra("args", bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
        if (context instanceof Activity) {
            ((Activity) context).overridePendingTransition(f54523F, f54524G);
        }
    }

    /* renamed from: T5 */
    private void m60144T5() {
        TopicImageViewerFragment topicImageViewerFragment;
        int currentItem = this.f54535e.getCurrentItem();
        if (currentItem < 0 || currentItem >= this.f54537g.size() || (topicImageViewerFragment = this.f54537g.get(currentItem)) == null || !topicImageViewerFragment.isAdded()) {
            return;
        }
        topicImageViewerFragment.m60291Jb();
    }

    /* renamed from: X5 */
    private void m60148X5() throws Resources.NotFoundException {
        C15556g c15556g = new C15556g(getSupportFragmentManager());
        this.f54538h = c15556g;
        this.f54535e.setAdapter(c15556g);
        this.f54535e.setOffscreenPageLimit(2);
        this.f54535e.addOnPageChangeListener(new C15551b());
        int i11 = this.f54531a;
        if (i11 < 0 || i11 >= this.f54537g.size()) {
            this.f54531a = 0;
        }
        this.f54535e.setCurrentItem(this.f54531a);
        int i12 = this.f54531a;
        if (i12 == 0) {
            m60158U5(1, 1, this.f54544n, i12);
        }
    }

    /* renamed from: R5 */
    public void m60157R5() {
        int i11 = this.f54541k;
        if (i11 == -1 || i11 != 1) {
            return;
        }
        this.f54536f.setVisibility(0);
    }

    @Override // com.chaoxing.mobile.group.p230ui.TopicImageViewerFragment.InterfaceC15577j0
    /* renamed from: V1 */
    public void mo60159V1(String filepath, int position) {
        Iterator<TopicImage> it = this.f54545o.iterator();
        while (it.hasNext()) {
            TopicImage next = it.next();
            if (next.getPosition() == position) {
                next.setLocalPath(filepath);
                return;
            }
        }
        TopicImage topicImage = new TopicImage();
        topicImage.setLocalPath(filepath);
        topicImage.setPosition(position);
        this.f54545o.add(topicImage);
    }

    /* renamed from: V5 */
    public final void m60160V5(int type, int opt) {
        this.f54544n.clear();
        ArrayList<String> arrayList = this.f54532b;
        if (arrayList == null) {
            ArrayList<TopicImage> arrayList2 = this.f54533c;
            if (arrayList2 == null) {
                return;
            }
            if (!arrayList2.isEmpty()) {
                Iterator<TopicImage> it = this.f54533c.iterator();
                while (it.hasNext()) {
                    TopicImage next = it.next();
                    String imgUrl = next.getImgUrl();
                    if (C33960f.m137129e(imgUrl)) {
                        imgUrl = next.getLitimg();
                    }
                    if (!C26117w.m106865q(imgUrl) && (imgUrl.startsWith("http") || imgUrl.startsWith("https"))) {
                        this.f54544n.add(next.getImgUrl());
                    }
                }
            }
        } else if (!arrayList.isEmpty()) {
            Iterator<String> it2 = this.f54532b.iterator();
            while (it2.hasNext()) {
                String next2 = it2.next();
                if (!C26117w.m106865q(next2) && (next2.startsWith("http") || next2.startsWith("https"))) {
                    this.f54544n.add(next2);
                }
            }
        }
        int iM101129m = ClassCastScreenManager.m101093h().m101129m();
        this.f54541k = iM101129m;
        if (iM101129m == -1 || iM101129m != 1 || this.f54544n.isEmpty()) {
            return;
        }
        this.f54536f.setVisibility(0);
    }

    /* renamed from: W5 */
    public final void m60161W5() {
        try {
            HashMap map = new HashMap();
            map.put("jsonData", m60167q5(1, 0, new ArrayList(), 0));
            C33627c.m135960h(C21883s.m87308w7(), map);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Z5 */
    public void m60163Z5(int zoomType) {
        if (zoomType == 0) {
            this.f54536f.getRockerView().setVisibility(8);
        } else {
            this.f54536f.getRockerView().setVisibility(0);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, android.app.Activity
    public void finish() {
        if (!this.f54545o.isEmpty()) {
            Intent intent = new Intent();
            intent.putExtra("editImageList", this.f54545o);
            setResult(-1, intent);
        }
        super.finish();
    }

    public void initData() {
        boolean z11 = this.f54539i;
        int i11 = this.f54541k;
        int i12 = 0;
        if (i11 != -1 && i11 == 1) {
            z11 = false;
        }
        ArrayList<String> arrayList = this.f54532b;
        if (arrayList == null || arrayList.isEmpty()) {
            ArrayList<TopicImage> arrayList2 = this.f54533c;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                return;
            }
            while (i12 < this.f54533c.size()) {
                TopicImage topicImage = this.f54533c.get(i12);
                Bundle bundle = new Bundle();
                bundle.putParcelable("imageItem", topicImage);
                bundle.putInt("offset", i12);
                bundle.putInt("totalCount", this.f54533c.size());
                bundle.putBoolean("canCheckOriImg", z11);
                bundle.putBoolean("webp", this.f54540j);
                bundle.putBoolean(TopicImageViewerFragment.f54577y1, true);
                bundle.putInt(C10883e.f36843a, this.f54543m);
                bundle.putString("jsonSrt", this.f54546p);
                TopicImageViewerFragment topicImageViewerFragmentM60283zb = TopicImageViewerFragment.m60283zb(bundle);
                topicImageViewerFragmentM60283zb.m60306Tb(this);
                this.f54537g.add(topicImageViewerFragmentM60283zb);
                i12++;
            }
            return;
        }
        while (i12 < this.f54532b.size()) {
            TopicImage topicImage2 = new TopicImage();
            PreviewConfig previewConfig = new PreviewConfig();
            previewConfig.setEdit(1);
            previewConfig.setShowOpt(1);
            topicImage2.setConfig(previewConfig);
            topicImage2.setImgUrl(this.f54532b.get(i12));
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable("imageItem", topicImage2);
            bundle2.putInt("offset", i12);
            bundle2.putInt("totalCount", this.f54532b.size());
            bundle2.putBoolean("canCheckOriImg", z11);
            bundle2.putBoolean("webp", this.f54540j);
            bundle2.putBoolean(TopicImageViewerFragment.f54577y1, true);
            bundle2.putInt(C10883e.f36843a, this.f54543m);
            bundle2.putString("jsonSrt", this.f54546p);
            TopicImageViewerFragment topicImageViewerFragmentM60283zb2 = TopicImageViewerFragment.m60283zb(bundle2);
            topicImageViewerFragmentM60283zb2.m60306Tb(this);
            this.f54537g.add(topicImageViewerFragmentM60283zb2);
            i12++;
        }
    }

    public void initView() {
        this.f54534d = findViewById(C8207R.id.rootView);
        this.f54535e = (ImageViewPager) findViewById(C8207R.id.vpImage);
        ScreenCastImageController screenCastImageController = (ScreenCastImageController) findViewById(C8207R.id.screen_control);
        this.f54536f = screenCastImageController;
        screenCastImageController.setOnOptionListener(this.f54548r);
        this.f54536f.setOnShakeListener(this.f54549s);
        if (this.f54547q) {
            return;
        }
        this.f54536f.setPreview(true);
        this.f54536f.m101391j();
    }

    /* renamed from: j5 */
    public final void m60164j5() {
        int currentItem = this.f54535e.getCurrentItem();
        C33360b.m135203b(this, C33360b.m135202a(this.f54532b, this.f54533c, currentItem), currentItem);
    }

    /* renamed from: l5 */
    public int m60165l5() {
        return C8207R.layout.activity_topic_image_viewer;
    }

    /* renamed from: n5 */
    public final String m60166n5() {
        int currentItem = this.f54535e.getCurrentItem();
        ArrayList<String> arrayList = this.f54532b;
        if (arrayList != null && !arrayList.isEmpty()) {
            return this.f54532b.get(currentItem);
        }
        ArrayList<TopicImage> arrayList2 = this.f54533c;
        return (arrayList2 == null || arrayList2.isEmpty()) ? "" : this.f54533c.get(currentItem).getImgUrl();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!this.f54545o.isEmpty()) {
            Intent intent = new Intent();
            intent.putExtra("editImageList", this.f54545o);
            setResult(-1, intent);
        }
        super.onBackPressed();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        new Thread(new RunnableC15557h(this, null)).start();
        super.onDestroy();
    }

    /* renamed from: q5 */
    public final String m60167q5(int type, int opt, List<String> imageList, int position) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", type);
            jSONObject.put("opt", opt);
            C26863f c26863f = new C26863f();
            if (!imageList.isEmpty()) {
                Iterator<String> it = imageList.iterator();
                while (it.hasNext()) {
                    c26863f.m108005G(it.next());
                }
                jSONObject.put("urls", c26863f);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("showIndex", position);
                jSONObject2.put("optNo", this.f54542l);
                jSONObject.put("imgPreviewInfo", jSONObject2);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: s5 */
    public TopicImage m60168s5() {
        try {
            ArrayList<TopicImage> arrayList = this.f54533c;
            if (arrayList != null) {
                return arrayList.get(this.f54531a);
            }
            return null;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    private void setSystemUI() {
        Window window = getWindow();
        window.clearFlags(67108864);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        mo4116Z1(window.getDecorView());
        window.getDecorView().setSystemUiVisibility(1792);
        mo4115L0().observe(this, new C15550a());
    }

    @Override // p045b9.InterfaceC2930m
    /* renamed from: L0 */
    public /* synthetic */ LiveData mo4115L0() {
        return C2929l.m4112a(this);
    }

    /* renamed from: U5 */
    public void m60158U5(int type, int opt, List<String> imageList, int position) {
        int i11;
        if (!imageList.isEmpty() && (i11 = this.f54541k) != -1 && i11 == 1) {
            getLoaderManager().destroyLoader(f54525u);
            try {
                HashMap map = new HashMap();
                map.put("jsonData", m60167q5(type, opt, imageList, position));
                Bundle bundle = new Bundle();
                bundle.putString("apiUrl", C21883s.m87308w7());
                getLoaderManager().initLoader(f54525u, bundle, new C15555f(map));
                this.f54542l++;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // p045b9.InterfaceC2930m
    /* renamed from: Z1 */
    public /* synthetic */ void mo4116Z1(View view) {
        C2929l.m4113b(this, view);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    /* renamed from: t5 */
    public final void m60169t5(int moveType) {
        String strM60166n5 = m60166n5();
        if (C26117w.m106867s(strM60166n5)) {
            return;
        }
        getLoaderManager().destroyLoader(35202);
        try {
            HashMap map = new HashMap();
            map.put("imgUrl", strM60166n5);
            map.put("moveType", moveType + "");
            map.put("controlMoveType ", "1");
            Bundle bundle = new Bundle();
            bundle.putString("apiUrl", C21883s.m86877T4());
            getLoaderManager().initLoader(35202, bundle, new C15555f(map, moveType));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: u5 */
    public final void m60170u5(Result data, int operationType) {
        if (data.getStatus() == 1) {
            return;
        }
        C6518a.m23606k(this, data.getMessage()).m23623s();
    }

    /* renamed from: v5 */
    public final void m60171v5() {
        String strM60166n5 = m60166n5();
        if (C26117w.m106867s(strM60166n5)) {
            return;
        }
        getLoaderManager().destroyLoader(35201);
        try {
            HashMap map = new HashMap();
            map.put("imgUrl", strM60166n5);
            Bundle bundle = new Bundle();
            bundle.putString("apiUrl", C21883s.m86905V4());
            getLoaderManager().initLoader(35201, bundle, new C15555f(map));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: w5 */
    public final void m60172w5(Result data) {
        if (data.getStatus() == 1) {
            m60144T5();
        } else {
            C6518a.m23606k(this, data.getMessage()).m23623s();
        }
    }

    /* renamed from: x5 */
    public final void m60173x5(int zoomType) {
        String strM60166n5 = m60166n5();
        if (C26117w.m106867s(strM60166n5)) {
            return;
        }
        getLoaderManager().destroyLoader(35200);
        try {
            HashMap map = new HashMap();
            map.put("imgUrl", strM60166n5);
            map.put("zoomType", zoomType + "");
            Bundle bundle = new Bundle();
            bundle.putString("apiUrl", C21883s.m86919W4());
            getLoaderManager().initLoader(35200, bundle, new C15555f(map, zoomType));
            m60162Y5(zoomType, false);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: z5 */
    public boolean m60175z5() {
        ArrayList<TopicImage> arrayList;
        Bundle bundleExtra = getIntent().getBundleExtra("args");
        if (bundleExtra == null) {
            C6518a.m23606k(this, "没有图片可以显示").m23623s();
            onBackPressed();
            return false;
        }
        this.f54531a = bundleExtra.getInt("offset");
        this.f54539i = bundleExtra.getBoolean("canCheckOriImg", false);
        this.f54540j = bundleExtra.getBoolean("webp", true);
        this.f54532b = bundleExtra.getStringArrayList("imageUrlList");
        this.f54533c = bundleExtra.getParcelableArrayList("imageItemList");
        ArrayList arrayList2 = (ArrayList) C12265d.m47318b().m47321d(C12265d.f42152c);
        if (arrayList2 != null) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Parcelable parcelable = (Parcelable) it.next();
                if (parcelable instanceof TopicImage) {
                    arrayList3.add((TopicImage) parcelable);
                }
            }
            ArrayList<TopicImage> arrayList4 = this.f54533c;
            if (arrayList4 != null && arrayList4.size() > 1) {
                this.f54533c.clear();
            }
            this.f54533c = new ArrayList<>(arrayList3);
            C12265d.m47318b().m47320c(C12265d.f42152c);
        }
        this.f54543m = bundleExtra.getInt(C10883e.f36843a);
        this.f54546p = bundleExtra.getString("jsonSrt", "");
        this.f54547q = bundleExtra.getBoolean("canCompare", true);
        ArrayList<String> arrayList5 = this.f54532b;
        if ((arrayList5 != null && !arrayList5.isEmpty()) || ((arrayList = this.f54533c) != null && !arrayList.isEmpty())) {
            return true;
        }
        C6518a.m23606k(this, "没有图片可以显示").m23623s();
        onBackPressed();
        return false;
    }

    /* renamed from: Y5 */
    public void m60162Y5(int zoomType, boolean enable) {
    }
}
