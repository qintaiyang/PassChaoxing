package com.chaoxing.facedetection;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.facedetection.bean.CollectConfig;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class FaceCollector {

    /* renamed from: a */
    public InterfaceC6870a f21549a;

    /* renamed from: b */
    public InterfaceC6871b f21550b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.facedetection.FaceCollector$a */
    public static final class C6866a {

        /* renamed from: a */
        public static final FaceCollector f21553a = new FaceCollector();
    }

    /* renamed from: e */
    public void m25177e(AppCompatActivity appCompatActivity, InterfaceC6870a interfaceC6870a, InterfaceC6871b interfaceC6871b) {
        m25175c(appCompatActivity, appCompatActivity, null, interfaceC6870a, interfaceC6871b);
    }

    public FaceCollector() {
    }

    /* renamed from: g */
    public static FaceCollector m25174g() {
        return C6866a.f21553a;
    }

    @SuppressLint({"RestrictedApi"})
    /* renamed from: c */
    public void m25175c(Context context, LifecycleOwner lifecycleOwner, Class<? extends AppCompatActivity> cls, InterfaceC6870a interfaceC6870a, InterfaceC6871b interfaceC6871b) {
        if (lifecycleOwner == null || lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        this.f21549a = interfaceC6870a;
        this.f21550b = interfaceC6871b;
        lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.chaoxing.facedetection.FaceCollector.1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(@NonNull LifecycleOwner lifecycleOwner2, @NonNull Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    lifecycleOwner2.getLifecycle().removeObserver(this);
                    FaceCollector.this.f21549a = null;
                    FaceCollector.this.f21550b = null;
                }
            }
        });
        context.startActivity(new Intent(context, cls));
    }

    @SuppressLint({"RestrictedApi"})
    /* renamed from: d */
    public void m25176d(Context context, LifecycleOwner lifecycleOwner, Class<? extends AppCompatActivity> cls, CollectConfig collectConfig, InterfaceC6870a interfaceC6870a, InterfaceC6871b interfaceC6871b) {
        if (lifecycleOwner == null || lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        this.f21549a = interfaceC6870a;
        this.f21550b = interfaceC6871b;
        lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.chaoxing.facedetection.FaceCollector.2
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(@NonNull LifecycleOwner lifecycleOwner2, @NonNull Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    lifecycleOwner2.getLifecycle().removeObserver(this);
                    FaceCollector.this.f21549a = null;
                    FaceCollector.this.f21550b = null;
                }
            }
        });
        Intent intent = new Intent(context, cls);
        if (collectConfig != null) {
            intent.putExtra(CollectConfig.TAG, collectConfig);
        }
        context.startActivity(intent);
    }

    /* renamed from: h */
    public InterfaceC6871b m25179h() {
        return this.f21550b;
    }

    /* renamed from: i */
    public void m25180i(CollectResult collectResult) {
        InterfaceC6870a interfaceC6870a = this.f21549a;
        if (interfaceC6870a != null) {
            interfaceC6870a.mo25185a(collectResult);
        }
    }

    /* renamed from: f */
    public void m25178f(Fragment fragment, InterfaceC6870a interfaceC6870a, InterfaceC6871b interfaceC6871b) {
        m25175c(fragment.getContext(), fragment, null, interfaceC6870a, interfaceC6871b);
    }
}
