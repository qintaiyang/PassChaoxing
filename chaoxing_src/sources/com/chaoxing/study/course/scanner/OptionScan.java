package com.chaoxing.study.course.scanner;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.C1715c;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class OptionScan {

    /* renamed from: e */
    public static final Map<String, OptionScan> f93493e = new HashMap();

    /* renamed from: a */
    public final String f93494a;

    /* renamed from: b */
    public final String f93495b;

    /* renamed from: c */
    public final Question f93496c;

    /* renamed from: d */
    public final MutableLiveData<C24568c> f93497d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Builder {

        /* renamed from: a */
        public final String f93498a;

        /* renamed from: b */
        public final Question f93499b;

        /* renamed from: c */
        public String f93500c;

        public Builder(@NonNull Question question) {
            this.f93498a = UUID.randomUUID().toString();
            this.f93499b = question;
        }

        /* renamed from: e */
        public OptionScan m100443e(@NonNull Context context) {
            OptionScan optionScan = new OptionScan(this);
            Intent intent = new Intent(context, (Class<?>) OptionScannerActivity.class);
            intent.putExtra("id", this.f93498a);
            context.startActivity(intent);
            OptionScan.f93493e.put(this.f93498a, optionScan);
            return optionScan;
        }

        /* renamed from: f */
        public Builder m100444f(String str) {
            this.f93500c = str;
            return this;
        }

        /* renamed from: d */
        public Builder m100442d(@NonNull LifecycleOwner lifecycleOwner) {
            lifecycleOwner.getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: com.chaoxing.study.course.scanner.OptionScan.Builder.1
                @Override // androidx.lifecycle.DefaultLifecycleObserver
                public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner2) {
                    C1715c.m2023a(this, lifecycleOwner2);
                }

                @Override // androidx.lifecycle.DefaultLifecycleObserver
                public void onDestroy(@NonNull LifecycleOwner lifecycleOwner2) {
                    OptionScan.f93493e.remove(Builder.this.f93498a);
                }

                @Override // androidx.lifecycle.DefaultLifecycleObserver
                public /* synthetic */ void onPause(LifecycleOwner lifecycleOwner2) {
                    C1715c.m2025c(this, lifecycleOwner2);
                }

                @Override // androidx.lifecycle.DefaultLifecycleObserver
                public /* synthetic */ void onResume(LifecycleOwner lifecycleOwner2) {
                    C1715c.m2026d(this, lifecycleOwner2);
                }

                @Override // androidx.lifecycle.DefaultLifecycleObserver
                public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner2) {
                    C1715c.m2027e(this, lifecycleOwner2);
                }

                @Override // androidx.lifecycle.DefaultLifecycleObserver
                public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner2) {
                    C1715c.m2028f(this, lifecycleOwner2);
                }
            });
            return this;
        }
    }

    public OptionScan(Builder builder) {
        this.f93497d = new MutableLiveData<>();
        this.f93494a = builder.f93498a;
        this.f93495b = builder.f93500c;
        this.f93496c = builder.f93499b;
    }

    @Nullable
    /* renamed from: c */
    public static OptionScan m100432c(String str) {
        return f93493e.get(str);
    }

    /* renamed from: h */
    public static Builder m100433h(@NonNull Question question) {
        return new Builder(question);
    }

    /* renamed from: b */
    public void m100434b() {
        f93493e.remove(this.f93494a);
    }

    @NonNull
    /* renamed from: d */
    public Question m100435d() {
        return this.f93496c;
    }

    @NonNull
    /* renamed from: e */
    public MutableLiveData<C24568c> m100436e() {
        return this.f93497d;
    }

    @Nullable
    /* renamed from: f */
    public String m100437f() {
        return this.f93495b;
    }

    /* renamed from: g */
    public boolean m100438g() {
        return f93493e.containsKey(this.f93494a);
    }
}
