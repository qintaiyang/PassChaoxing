package com.huawei.hms.hmsscankit;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.os.RemoteException;
import android.provider.MediaStore;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.huawei.hms.feature.dynamic.DeferredLifecycleHelper;
import com.huawei.hms.feature.dynamic.LifecycleDelegate;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.feature.dynamic.OnDelegateCreatedListener;
import com.huawei.hms.hmsscankit.api.IOnErrorCallback;
import com.huawei.hms.hmsscankit.api.IOnLightCallback;
import com.huawei.hms.hmsscankit.api.IOnResultCallback;
import com.huawei.hms.hmsscankit.api.IRemoteCreator;
import com.huawei.hms.hmsscankit.api.IRemoteViewDelegate;
import com.huawei.hms.p317ml.scan.HmsScan;
import com.huawei.hms.p317ml.scan.HmsScanAnalyzerOptions;
import com.huawei.hms.p317ml.scan.HmsScanBase;
import com.huawei.hms.scankit.p319p.C27718o4;
import com.huawei.hms.scankit.p319p.C27795w7;
import com.huawei.hms.scankit.p319p.C27809y3;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class RemoteView extends FrameLayout {
    private static final int MAX_BITMAP_SIZE = 52428800;
    public static final int REQUEST_CODE_PHOTO = 4371;
    private static final String TAG = "ScanKitRemoteView";
    private static boolean flagForGallery = false;
    private static boolean isOnStop = true;
    private Context mContext;
    private boolean mContinuouslyScan;
    private OnErrorCallback mOnErrorCallback;
    private C27471a mRemoteHelper;
    private boolean mReturnedBitmap;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Builder {
        Activity mContext;
        HmsScanAnalyzerOptions mFormat;
        Rect mRect;
        boolean mIsCustomed = true;
        boolean mContinuouslyScan = true;
        boolean mReturnedBitmap = false;

        public Builder enableReturnBitmap() {
            this.mReturnedBitmap = true;
            return this;
        }

        public RemoteView build() {
            Activity activity = this.mContext;
            boolean z11 = this.mIsCustomed;
            HmsScanAnalyzerOptions hmsScanAnalyzerOptions = this.mFormat;
            return new RemoteView(activity, z11, hmsScanAnalyzerOptions == null ? 0 : hmsScanAnalyzerOptions.mode, this.mRect).setContinuouslyScan(this.mContinuouslyScan).enableReturnBitmap(this.mReturnedBitmap);
        }

        public Builder setBoundingBox(Rect rect) {
            this.mRect = rect;
            return this;
        }

        public Builder setContext(Activity activity) {
            this.mContext = activity;
            return this;
        }

        public Builder setContinuouslyScan(boolean z11) {
            this.mContinuouslyScan = z11;
            return this;
        }

        public Builder setFormat(int i11, int... iArr) {
            this.mFormat = new HmsScanAnalyzerOptions.Creator().setHmsScanTypes(i11, iArr).create();
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.hmsscankit.RemoteView$a */
    public class C27471a extends DeferredLifecycleHelper<C27472b> {

        /* renamed from: a */
        private ViewGroup f103370a;

        /* renamed from: b */
        public Activity f103371b;

        /* renamed from: c */
        private OnDelegateCreatedListener<C27472b> f103372c;

        /* renamed from: d */
        private IRemoteViewDelegate f103373d;

        /* renamed from: e */
        private IOnResultCallback f103374e = null;

        /* renamed from: f */
        private boolean f103375f;

        /* renamed from: g */
        private boolean f103376g;

        /* renamed from: h */
        private int f103377h;

        /* renamed from: i */
        private IOnLightCallback f103378i;

        /* renamed from: j */
        private Rect f103379j;

        /* renamed from: k */
        private Bundle f103380k;

        /* renamed from: l */
        private boolean f103381l;

        /* renamed from: m */
        private boolean f103382m;

        /* renamed from: n */
        private int f103383n;

        /* renamed from: o */
        private boolean f103384o;

        /* renamed from: p */
        private boolean f103385p;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.huawei.hms.hmsscankit.RemoteView$a$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                C27471a c27471a = C27471a.this;
                Activity activity = c27471a.f103371b;
                if (activity != null) {
                    RemoteView.this.startPhotoCode(activity);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.huawei.hms.hmsscankit.RemoteView$a$b */
        public class b implements View.OnClickListener {
            public b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                C27471a c27471a = C27471a.this;
                Activity activity = c27471a.f103371b;
                if (activity != null) {
                    RemoteView.this.startPhotoCode(activity);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C27471a(Activity activity, ViewGroup viewGroup, boolean z11, int i11, Rect rect) {
            this.f103370a = viewGroup;
            this.f103371b = activity;
            this.f103375f = z11;
            this.f103377h = i11;
            this.f103379j = rect;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public void m110548d() {
            IRemoteViewDelegate iRemoteViewDelegate = this.f103373d;
            if (iRemoteViewDelegate != null) {
                try {
                    iRemoteViewDelegate.pauseContinuouslyScan();
                } catch (RemoteException unused) {
                    C27718o4.m111792b("exception", "RemoteException");
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public void m110550e() {
            IRemoteViewDelegate iRemoteViewDelegate = this.f103373d;
            if (iRemoteViewDelegate != null) {
                try {
                    iRemoteViewDelegate.resumeContinuouslyScan();
                } catch (RemoteException unused) {
                    C27718o4.m111792b("exception", "RemoteException");
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f */
        public boolean m110553f() {
            IRemoteViewDelegate iRemoteViewDelegate = this.f103373d;
            if (iRemoteViewDelegate == null) {
                return false;
            }
            try {
                iRemoteViewDelegate.turnOffLight();
                return true;
            } catch (RemoteException unused) {
                C27718o4.m111792b("exception", "RemoteException");
                return false;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: g */
        public boolean m110554g() {
            IRemoteViewDelegate iRemoteViewDelegate = this.f103373d;
            if (iRemoteViewDelegate == null) {
                return false;
            }
            try {
                iRemoteViewDelegate.turnOnLight();
                return true;
            } catch (RemoteException unused) {
                C27718o4.m111792b("exception", "RemoteException");
                return false;
            }
        }

        /* renamed from: b */
        public void m110555b(boolean z11) {
            this.f103381l = z11;
        }

        /* renamed from: c */
        public void m110556c(boolean z11) {
            this.f103382m = z11;
        }

        @Override // com.huawei.hms.feature.dynamic.DeferredLifecycleHelper
        public void createDelegate(OnDelegateCreatedListener<C27472b> onDelegateCreatedListener) throws IllegalAccessException, InstantiationException {
            Bundle bundle;
            IRemoteCreator iRemoteCreatorM110598d;
            this.f103372c = onDelegateCreatedListener;
            if (onDelegateCreatedListener == null || getDelegate() != null) {
                return;
            }
            this.f103373d = null;
            try {
                bundle = new Bundle();
                boolean z11 = this.f103375f;
                if (!z11 && this.f103377h == 0 && this.f103379j == null) {
                    C27718o4.m111794d(RemoteView.TAG, "!mCustomed && mFormatValue == 0 && mRect == null");
                } else {
                    bundle.putBoolean(DetailRect.CUSTOMED_FLAG, z11);
                    bundle.putInt(DetailRect.FORMAT_FLAG, this.f103377h);
                    Rect rect = this.f103379j;
                    if (rect != null) {
                        bundle.putParcelable(DetailRect.RECT_FLAG, rect);
                    }
                }
                boolean z12 = this.f103381l;
                if (z12) {
                    bundle.putBoolean(DetailRect.SCAN_OFFSCEEN_FLAG, z12);
                }
                boolean z13 = this.f103376g;
                if (z13) {
                    bundle.putBoolean(DetailRect.DEEPLINK_JUMP_FLAG, z13);
                    bundle.putAll(this.f103380k);
                }
                bundle.putInt(DetailRect.TYPE_TRANS, 3);
                bundle.putBoolean(DetailRect.RETURN_BITMAP, this.f103382m);
                bundle.putAll(C27809y3.m112416a(this.f103371b));
                bundle.putBoolean(DetailRect.SCAN_NEW_UI, true);
                bundle.putInt(DetailRect.SCAN_VIEWTYPE_FLAG, this.f103383n);
                bundle.putBoolean(DetailRect.SCAN_CAMERA_PERMISSION, this.f103384o);
                bundle.putBoolean(HmsScanBase.SCAN_GUIDE_FLAG, this.f103385p);
                iRemoteCreatorM110598d = C27486g.m110598d(this.f103371b);
            } catch (RemoteException unused) {
                C27718o4.m111792b("exception", "RemoteException");
            }
            if (iRemoteCreatorM110598d == null) {
                return;
            }
            this.f103373d = iRemoteCreatorM110598d.newRemoteViewDelegate(ObjectWrapper.wrap(this.f103371b), ObjectWrapper.wrap(bundle));
            IRemoteViewDelegate iRemoteViewDelegate = this.f103373d;
            if (iRemoteViewDelegate == null) {
                return;
            }
            try {
                IOnResultCallback iOnResultCallback = this.f103374e;
                if (iOnResultCallback != null) {
                    iRemoteViewDelegate.setOnResultCallback(iOnResultCallback);
                    this.f103373d.setOnClickListener(ObjectWrapper.wrap(new a()));
                }
                this.f103373d.setOnClickListener(ObjectWrapper.wrap(new b()));
                IOnLightCallback iOnLightCallback = this.f103378i;
                if (iOnLightCallback != null) {
                    this.f103373d.setOnLightVisbleCallBack(iOnLightCallback);
                }
            } catch (RemoteException unused2) {
                C27718o4.m111792b("exception", "RemoteException");
            }
            this.f103372c.onDelegateCreated(new C27472b(this.f103370a, this.f103373d));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m110544b() {
            if (this.f103371b != null) {
                this.f103371b = null;
            }
            if (this.f103370a != null) {
                this.f103370a = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public boolean m110547c() {
            IRemoteViewDelegate iRemoteViewDelegate = this.f103373d;
            if (iRemoteViewDelegate == null) {
                return false;
            }
            try {
                return iRemoteViewDelegate.getLightStatus();
            } catch (RemoteException unused) {
                C27718o4.m111792b("exception", "RemoteException");
                return false;
            }
        }

        public C27471a(Activity activity, ViewGroup viewGroup, boolean z11, int i11, Rect rect, int i12) {
            this.f103370a = viewGroup;
            this.f103371b = activity;
            this.f103375f = z11;
            this.f103377h = i11;
            this.f103379j = rect;
            this.f103383n = i12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m110543a(boolean z11) {
            this.f103376g = z11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m110532a(Bundle bundle) {
            this.f103380k = bundle;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m110542a(IOnResultCallback iOnResultCallback) {
            this.f103374e = iOnResultCallback;
            IRemoteViewDelegate iRemoteViewDelegate = this.f103373d;
            if (iRemoteViewDelegate != null) {
                try {
                    iRemoteViewDelegate.setOnResultCallback(iOnResultCallback);
                } catch (RemoteException unused) {
                    C27718o4.m111792b("exception", "RemoteException");
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m110540a(IOnErrorCallback iOnErrorCallback) {
            IRemoteViewDelegate iRemoteViewDelegate = this.f103373d;
            if (iRemoteViewDelegate != null) {
                try {
                    iRemoteViewDelegate.setOnErrorCallback(iOnErrorCallback);
                } catch (RemoteException unused) {
                    C27718o4.m111792b("exception", "RemoteException");
                }
            }
        }

        public C27471a(Activity activity, ViewGroup viewGroup, boolean z11, int i11, Rect rect, int i12, boolean z12, boolean z13) {
            this.f103370a = viewGroup;
            this.f103371b = activity;
            this.f103375f = z11;
            this.f103377h = i11;
            this.f103379j = rect;
            this.f103383n = i12;
            this.f103384o = z12;
            this.f103385p = z13;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m110541a(IOnLightCallback iOnLightCallback) {
            this.f103378i = iOnLightCallback;
            IRemoteViewDelegate iRemoteViewDelegate = this.f103373d;
            if (iRemoteViewDelegate != null) {
                try {
                    iRemoteViewDelegate.setOnLightVisbleCallBack(iOnLightCallback);
                } catch (RemoteException unused) {
                    C27718o4.m111792b("exception", "RemoteException");
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m110531a(int i11, int i12, Intent intent) {
            HmsScan[] hmsScanArrM110593a;
            if (i12 == -1 && intent != null && i11 == 4371) {
                try {
                    Bitmap bitmapM112291a = C27795w7.m112291a(RemoteView.this.mContext, intent);
                    if (bitmapM112291a != null && bitmapM112291a.getWidth() * bitmapM112291a.getHeight() <= 52428800) {
                        hmsScanArrM110593a = C27485f.m110593a(RemoteView.this.mContext, bitmapM112291a, new HmsScanAnalyzerOptions.Creator().setPhotoMode(true).create(), this.f103377h);
                    } else {
                        if (bitmapM112291a != null) {
                            C27718o4.m111795e("ScanUtil", "input image is too large:" + bitmapM112291a.getWidth());
                        }
                        hmsScanArrM110593a = new HmsScan[0];
                    }
                    IOnResultCallback iOnResultCallback = this.f103374e;
                    if (iOnResultCallback != null) {
                        iOnResultCallback.onResult(hmsScanArrM110593a);
                    }
                } catch (RemoteException unused) {
                    C27718o4.m111792b(RemoteView.TAG, "RemoteException in remoteview");
                } catch (Error unused2) {
                    C27718o4.m111792b(RemoteView.TAG, "Exception in error");
                } catch (IllegalStateException unused3) {
                    C27718o4.m111792b(RemoteView.TAG, "IllegalStateException in remoteview");
                } catch (Exception unused4) {
                    C27718o4.m111792b(RemoteView.TAG, "Exception in remoteview");
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.hmsscankit.RemoteView$b */
    public static class C27472b implements LifecycleDelegate {

        /* renamed from: a */
        private ViewGroup f103389a;

        /* renamed from: b */
        private View f103390b;

        /* renamed from: c */
        private IRemoteViewDelegate f103391c;

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public void onCreate(Bundle bundle) {
            try {
                this.f103391c.onCreate(bundle);
                this.f103390b = (View) ObjectWrapper.unwrap(this.f103391c.getView());
                this.f103389a.removeAllViews();
                this.f103389a.addView(this.f103390b);
            } catch (RemoteException unused) {
                C27718o4.m111792b("exception", "RemoteException");
            }
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public void onDestroy() {
            try {
                this.f103391c.onDestroy();
            } catch (RemoteException unused) {
                C27718o4.m111792b("exception", "RemoteException");
            }
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public void onPause() {
            try {
                this.f103391c.onPause();
            } catch (RemoteException unused) {
                C27718o4.m111792b("exception", "RemoteException");
            }
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public void onStop() {
            try {
                this.f103391c.onStop();
            } catch (RemoteException unused) {
                C27718o4.m111792b("exception", "RemoteException");
            }
        }

        public C27472b(ViewGroup viewGroup, IRemoteViewDelegate iRemoteViewDelegate) {
            this.f103389a = viewGroup;
            this.f103391c = iRemoteViewDelegate;
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
            NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
            View view = new View(null);
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return view;
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public void onResume() {
            NBSFragmentSession.fragmentResumeBegin(this);
            try {
                if (!RemoteView.isOnStop && RemoteView.flagForGallery) {
                    this.f103391c.onStart();
                } else {
                    this.f103391c.onResume();
                }
            } catch (RemoteException unused) {
                C27718o4.m111792b("exception", "RemoteException");
            }
            NBSFragmentSession.fragmentResumeEnd(this);
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public void onStart() {
            NBSFragmentSession.fragmentStartBegin(this);
            try {
                this.f103391c.onStart();
            } catch (RemoteException unused) {
                C27718o4.m111792b("exception", "RemoteException");
            }
            NBSFragmentSession.fragmentStartEnd(this);
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public void onDestroyView() {
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public void onLowMemory() {
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public void onSaveInstanceState(Bundle bundle) {
        }

        @Override // com.huawei.hms.feature.dynamic.LifecycleDelegate
        public void onInflate(Activity activity, Bundle bundle, Bundle bundle2) {
        }
    }

    public RemoteView(Activity activity, boolean z11, int i11, Rect rect) {
        super(activity);
        this.mContinuouslyScan = true;
        this.mReturnedBitmap = false;
        this.mOnErrorCallback = null;
        this.mContext = activity;
        this.mRemoteHelper = new C27471a(activity, this, z11, i11, rect);
    }

    private boolean checkPhotoPermission(Activity activity) {
        return Build.VERSION.SDK_INT >= 33 ? C27795w7.m112315b((Context) activity) || activity.checkPermission("android.permission.READ_MEDIA_IMAGES", Process.myPid(), Process.myUid()) == 0 : C27795w7.m112315b((Context) activity) || activity.checkPermission("android.permission.READ_EXTERNAL_STORAGE", Process.myPid(), Process.myUid()) == 0;
    }

    private void requestPhotoPermission(Activity activity) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 33) {
            activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES"}, REQUEST_CODE_PHOTO);
        } else if (i11 >= 23) {
            activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, REQUEST_CODE_PHOTO);
        }
    }

    private void startActivityForGallery(Activity activity) {
        try {
            Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            Intent intent = new Intent("android.intent.action.PICK", uri);
            if (C27795w7.m112325g(activity)) {
                if (C27795w7.m112290a(new Intent(), "com.android.gallery3d", activity) != null && C27795w7.m112302a("com.android.gallery3d", activity)) {
                    C27718o4.m111794d(TAG, "Start Gallery:com.android.gallery3d");
                    intent.setPackage("com.android.gallery3d");
                } else if (C27795w7.m112290a(new Intent(), "com.huawei.photos", activity) != null && C27795w7.m112302a("com.huawei.photos", activity)) {
                    intent.setPackage("com.huawei.photos");
                    C27718o4.m111794d(TAG, "Start Gallery:com.huawei.photos");
                }
            }
            intent.setDataAndType(uri, "image/*");
            flagForGallery = true;
            activity.startActivityForResult(intent, REQUEST_CODE_PHOTO);
        } catch (Exception unused) {
            C27718o4.m111792b(TAG, "startPhotoCode Exception");
        }
    }

    public RemoteView enableReturnBitmap(boolean z11) {
        this.mReturnedBitmap = z11;
        this.mRemoteHelper.m110556c(z11);
        return this;
    }

    public boolean getLightStatus() {
        C27471a c27471a = this.mRemoteHelper;
        if (c27471a != null) {
            return c27471a.m110547c();
        }
        return false;
    }

    public void onActivityResult(int i11, int i12, Intent intent) {
        Log.i(TAG, "onActivityResult: ");
        C27471a c27471a = this.mRemoteHelper;
        if (c27471a != null) {
            c27471a.m110531a(i11, i12, intent);
        }
    }

    public void onCreate(Bundle bundle) {
        Log.i(TAG, "onCreate:");
        Context context = this.mContext;
        if ((context instanceof Activity) && ((Activity) context).getWindow() != null) {
            ((Activity) this.mContext).getWindow().setFlags(16777216, 16777216);
        }
        this.mRemoteHelper.onCreate(bundle);
    }

    public final void onDestroy() {
        Log.i(TAG, "onDestroy: ");
        C27471a c27471a = this.mRemoteHelper;
        if (c27471a != null) {
            c27471a.onDestroy();
            this.mRemoteHelper.m110544b();
            this.mRemoteHelper = null;
        }
    }

    public final void onPause() {
        Log.i(TAG, "onPause: ");
        C27471a c27471a = this.mRemoteHelper;
        if (c27471a != null) {
            c27471a.onPause();
        }
        C27471a c27471a2 = this.mRemoteHelper;
        if (c27471a2 != null && flagForGallery) {
            c27471a2.onStop();
        }
        isOnStop = false;
    }

    public void onRequestPermissionsResult(int i11, String[] strArr, int[] iArr, Activity activity) {
        if (i11 == 4371 && iArr.length == 1 && iArr[0] == 0) {
            startPhotoCode(activity);
        }
    }

    public void onResume() {
        Log.i(TAG, "onResume: ");
        C27471a c27471a = this.mRemoteHelper;
        if (c27471a != null) {
            c27471a.onResume();
        }
        flagForGallery = false;
    }

    public void onStart() {
        Log.i(TAG, "onStart: ");
        C27471a c27471a = this.mRemoteHelper;
        if (c27471a != null) {
            c27471a.onStart();
        }
        flagForGallery = false;
    }

    public void onStop() {
        Log.i(TAG, "onStop: ");
        C27471a c27471a = this.mRemoteHelper;
        if (c27471a != null && !flagForGallery) {
            c27471a.onStop();
        }
        isOnStop = true;
    }

    public void pauseContinuouslyScan() {
        C27471a c27471a = this.mRemoteHelper;
        if (c27471a != null) {
            c27471a.m110548d();
        }
    }

    public void resumeContinuouslyScan() {
        C27471a c27471a = this.mRemoteHelper;
        if (c27471a != null) {
            c27471a.m110550e();
        }
    }

    public void selectPictureFromLocalFile() {
        startPhotoCode((Activity) this.mContext);
    }

    public RemoteView setContinuouslyScan(boolean z11) {
        this.mContinuouslyScan = z11;
        return this;
    }

    public void setOnErrorCallback(OnErrorCallback onErrorCallback) {
        this.mOnErrorCallback = onErrorCallback;
        C27471a c27471a = this.mRemoteHelper;
        if (c27471a != null) {
            c27471a.m110540a(new BinderC27482c(this.mOnErrorCallback));
        }
    }

    public void setOnLightVisibleCallback(OnLightVisibleCallBack onLightVisibleCallBack) {
        C27471a c27471a = this.mRemoteHelper;
        if (c27471a != null) {
            c27471a.m110541a(new BinderC27483d(onLightVisibleCallBack));
        }
    }

    public void setOnResultCallback(OnResultCallback onResultCallback) {
        C27471a c27471a = this.mRemoteHelper;
        if (c27471a != null) {
            c27471a.m110542a(new BinderC27484e(onResultCallback, this.mContinuouslyScan));
        }
    }

    public boolean switchLight() {
        if (this.mRemoteHelper != null) {
            return !getLightStatus() ? this.mRemoteHelper.m110554g() : this.mRemoteHelper.m110553f();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startPhotoCode(Activity activity) {
        if (checkPhotoPermission(activity)) {
            startActivityForGallery(activity);
            return;
        }
        C27718o4.m111794d(TAG, "no photo permission");
        if (this.mOnErrorCallback == null) {
            requestPhotoPermission(activity);
        } else {
            C27718o4.m111792b(TAG, "no photo permission, report error2");
            this.mOnErrorCallback.onError(2);
        }
    }

    public RemoteView(Activity activity, boolean z11, int i11, Rect rect, int i12) {
        super(activity);
        this.mContinuouslyScan = true;
        this.mReturnedBitmap = false;
        this.mOnErrorCallback = null;
        this.mContext = activity;
        this.mRemoteHelper = new C27471a(activity, this, z11, i11, rect, i12);
    }

    public RemoteView(Activity activity, boolean z11, int i11, Rect rect, int i12, boolean z12, boolean z13) {
        super(activity);
        this.mContinuouslyScan = true;
        this.mReturnedBitmap = false;
        this.mOnErrorCallback = null;
        this.mContext = activity;
        this.mRemoteHelper = new C27471a(activity, this, z11, i11, rect, i12, z12, z13);
    }

    public RemoteView(Activity activity, boolean z11, int i11, Rect rect, boolean z12) {
        super(activity);
        this.mContinuouslyScan = true;
        this.mReturnedBitmap = false;
        this.mOnErrorCallback = null;
        this.mContext = activity;
        C27471a c27471a = new C27471a(activity, this, z11, i11, rect);
        this.mRemoteHelper = c27471a;
        c27471a.m110555b(z12);
    }

    public RemoteView(Activity activity, boolean z11, Bundle bundle) {
        super(activity);
        this.mContinuouslyScan = true;
        this.mReturnedBitmap = false;
        this.mOnErrorCallback = null;
        this.mContext = activity;
        C27471a c27471a = new C27471a(activity, this, false, 0, null);
        this.mRemoteHelper = c27471a;
        c27471a.m110543a(z11);
        this.mRemoteHelper.m110532a(bundle);
    }
}
