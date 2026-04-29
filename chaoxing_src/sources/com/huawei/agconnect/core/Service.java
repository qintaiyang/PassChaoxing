package com.huawei.agconnect.core;

import com.huawei.agconnect.annotation.AutoCreated;
import com.huawei.agconnect.annotation.SharedInstance;
import com.huawei.agconnect.annotation.Singleton;
import java.lang.reflect.Modifier;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class Service {

    /* renamed from: a */
    private final Class<?> f102433a;

    /* renamed from: b */
    private final Class<?> f102434b;

    /* renamed from: c */
    private final Object f102435c;

    /* renamed from: d */
    private boolean f102436d;

    /* renamed from: e */
    private boolean f102437e;

    /* renamed from: f */
    private boolean f102438f;

    public static class Builder {

        /* renamed from: a */
        Class<?> f102439a;

        /* renamed from: b */
        Class<?> f102440b;

        /* renamed from: c */
        Object f102441c;

        /* renamed from: d */
        private boolean f102442d;

        /* renamed from: e */
        private boolean f102443e;

        /* renamed from: f */
        private boolean f102444f;

        public Service build() {
            Class<?> cls = this.f102439a;
            if (cls == null) {
                throw new IllegalArgumentException("the interface parameter cannot be NULL");
            }
            Class<?> cls2 = this.f102440b;
            if (cls2 == null) {
                Object obj = this.f102441c;
                if (obj == null) {
                    throw new IllegalArgumentException("the clazz or object parameter must set one");
                }
                Service service = new Service(cls, obj);
                service.f102436d = this.f102442d;
                return service;
            }
            if (cls2.isInterface() || !Modifier.isPublic(this.f102440b.getModifiers())) {
                throw new IllegalArgumentException("the clazz parameter cant be interface type or not public");
            }
            Service service2 = new Service((Class) this.f102439a, (Class) this.f102440b);
            service2.f102436d = this.f102442d;
            service2.f102437e = this.f102443e;
            service2.f102438f = this.f102444f;
            return service2;
        }

        public Builder isAutoCreated(boolean z11) {
            this.f102444f = z11;
            return this;
        }

        public Builder isSharedInstance(boolean z11) {
            this.f102443e = z11;
            return this;
        }

        public Builder isSingleton(boolean z11) {
            this.f102442d = z11;
            return this;
        }

        public Builder setClass(Class<?> cls) {
            this.f102440b = cls;
            return this;
        }

        public Builder setInterface(Class<?> cls) {
            this.f102439a = cls;
            return this;
        }

        public Builder setObject(Object obj) {
            this.f102441c = obj;
            return this;
        }
    }

    private Service(Class<?> cls, Class<?> cls2) {
        this.f102433a = cls;
        this.f102434b = cls2;
        this.f102435c = null;
    }

    public static Builder builder(Class<?> cls) {
        return new Builder().setInterface(cls).setClass(cls).isSingleton(cls.isAnnotationPresent(Singleton.class)).isSharedInstance(cls.isAnnotationPresent(SharedInstance.class)).isAutoCreated(cls.isAnnotationPresent(AutoCreated.class));
    }

    public static Builder builder(Class<?> cls, Class<?> cls2) {
        return new Builder().setInterface(cls).setClass(cls2).isSingleton(cls2.isAnnotationPresent(Singleton.class)).isSharedInstance(cls2.isAnnotationPresent(SharedInstance.class)).isAutoCreated(cls2.isAnnotationPresent(AutoCreated.class));
    }

    public Object getInstance() {
        return this.f102435c;
    }

    public Class<?> getInterface() {
        return this.f102433a;
    }

    public Class<?> getType() {
        return this.f102434b;
    }

    public boolean isAutoCreated() {
        return this.f102438f;
    }

    public boolean isSharedInstance() {
        return this.f102437e;
    }

    public boolean isSingleton() {
        return this.f102436d;
    }

    private Service(Class<?> cls, Object obj) {
        this.f102433a = cls;
        this.f102434b = null;
        this.f102435c = obj;
    }

    public static Builder builder(Class<?> cls, Object obj) {
        return new Builder().setInterface(cls).setObject(obj).isSingleton(true).isSharedInstance(cls.isAnnotationPresent(SharedInstance.class)).isAutoCreated(cls.isAnnotationPresent(AutoCreated.class));
    }
}
