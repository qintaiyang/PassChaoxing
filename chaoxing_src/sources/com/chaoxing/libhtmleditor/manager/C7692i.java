package com.chaoxing.libhtmleditor.manager;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.fanzhou.p294to.TData;
import de.C32518b;
import de.C32535s;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.libhtmleditor.manager.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7692i {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.manager.i$a */
    public class a implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f25052a;

        public a(Observer observer) {
            this.f25052a = observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> c32518b) {
            Observer observer = this.f25052a;
            if (observer != null) {
                observer.onChanged(c32518b);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static void m29265a(Context context, String str, Observer<C32518b<TData<String>>> observer) {
        ((InterfaceC7691h) C32535s.m132432d("https://mobilelearn.chaoxing.com/", true).m160426g(InterfaceC7691h.class)).m29264a(str).observe((LifecycleOwner) context, new a(observer));
    }
}
