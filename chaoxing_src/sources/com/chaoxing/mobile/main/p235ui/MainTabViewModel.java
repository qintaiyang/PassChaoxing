package com.chaoxing.mobile.main.p235ui;

import android.app.Activity;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import com.chaoxing.mobile.resource.flower.C21120c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MainTabViewModel extends AndroidViewModel {

    /* renamed from: a */
    public int f60824a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.MainTabViewModel$a */
    public class C17061a implements C21120c.c {

        /* renamed from: a */
        public final /* synthetic */ Activity f60825a;

        public C17061a(final Activity val$activity) {
            this.f60825a = val$activity;
        }

        @Override // com.chaoxing.mobile.resource.flower.C21120c.c
        /* renamed from: a */
        public void mo53090a(int loadResult) {
            MainTabViewModel.this.m66122a(this.f60825a);
        }

        @Override // com.chaoxing.mobile.resource.flower.C21120c.c
        /* renamed from: b */
        public void mo53091b() {
            if (!this.f60825a.isFinishing() && MainTabViewModel.this.f60824a < 2) {
                MainTabViewModel.this.m66125g(this.f60825a);
                MainTabViewModel.m66121d(MainTabViewModel.this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.MainTabViewModel$b */
    public class C17062b extends Thread {
        public C17062b() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
        }
    }

    /* renamed from: d */
    public static /* synthetic */ int m66121d(MainTabViewModel mainTabViewModel) {
        int i11 = mainTabViewModel.f60824a;
        mainTabViewModel.f60824a = i11 + 1;
        return i11;
    }

    /* renamed from: a */
    public final void m66122a(Activity activity) {
        new C17062b().start();
    }

    /* renamed from: f */
    public String m66124f(int num) {
        if (num <= 0) {
            return "";
        }
        if (num > 99) {
            return "99+";
        }
        return num + "";
    }

    public MainTabViewModel(@NonNull Application application) {
        super(application);
        this.f60824a = 0;
    }

    /* renamed from: e */
    public void m66123e(Activity context) {
        if (!C21120c.m83426a().m83427b(context.getApplicationContext())) {
            m66125g(context);
        }
    }

    /* renamed from: g */
    public void m66125g(Activity activity) {
        C21120c.m83426a().m83428c(activity, new C17061a(activity));
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
