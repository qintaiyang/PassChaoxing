package com.chaoxing.mobile.office.utils;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class BusMutableLiveData<T> extends MutableLiveData<T> {
    /* renamed from: a */
    public final void m79101a(Observer<? super T> observer) throws Exception {
        Field declaredField = LiveData.class.getDeclaredField("mObservers");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(this);
        Method declaredMethod = obj.getClass().getDeclaredMethod(C40592d.f148095f, Object.class);
        declaredMethod.setAccessible(true);
        Object objInvoke = declaredMethod.invoke(obj, observer);
        Object value = objInvoke instanceof Map.Entry ? ((Map.Entry) objInvoke).getValue() : null;
        if (value == null) {
            throw new RuntimeException("objectWrapper is null");
        }
        Field declaredField2 = value.getClass().getSuperclass().getDeclaredField("mLastVersion");
        declaredField2.setAccessible(true);
        Field declaredField3 = LiveData.class.getDeclaredField("mVersion");
        declaredField3.setAccessible(true);
        declaredField2.set(value, declaredField3.get(this));
    }

    @Override // androidx.lifecycle.LiveData
    public void observe(@NonNull LifecycleOwner owner, @NonNull Observer<? super T> observer) {
        super.observe(owner, observer);
        try {
            m79101a(observer);
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e("BusMutableLiveData", (String) null, e11);
        }
    }
}
