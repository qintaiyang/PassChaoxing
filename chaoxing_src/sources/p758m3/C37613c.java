package p758m3;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.InterfaceC5482s;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m3.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37613c<T> implements InterfaceC37618h<T> {

    /* renamed from: c */
    public final Collection<? extends InterfaceC37618h<T>> f138637c;

    @SafeVarargs
    public C37613c(@NonNull InterfaceC37618h<T>... interfaceC37618hArr) {
        if (interfaceC37618hArr.length == 0) {
            throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
        }
        this.f138637c = Arrays.asList(interfaceC37618hArr);
    }

    @Override // p758m3.InterfaceC37618h
    @NonNull
    /* renamed from: a */
    public InterfaceC5482s<T> mo17987a(@NonNull Context context, @NonNull InterfaceC5482s<T> interfaceC5482s, int i11, int i12) {
        Iterator<? extends InterfaceC37618h<T>> it = this.f138637c.iterator();
        InterfaceC5482s<T> interfaceC5482s2 = interfaceC5482s;
        while (it.hasNext()) {
            InterfaceC5482s<T> interfaceC5482sMo17987a = it.next().mo17987a(context, interfaceC5482s2, i11, i12);
            if (interfaceC5482s2 != null && !interfaceC5482s2.equals(interfaceC5482s) && !interfaceC5482s2.equals(interfaceC5482sMo17987a)) {
                interfaceC5482s2.recycle();
            }
            interfaceC5482s2 = interfaceC5482sMo17987a;
        }
        return interfaceC5482s2;
    }

    @Override // p758m3.InterfaceC37612b
    /* renamed from: b */
    public void mo3184b(@NonNull MessageDigest messageDigest) {
        Iterator<? extends InterfaceC37618h<T>> it = this.f138637c.iterator();
        while (it.hasNext()) {
            it.next().mo3184b(messageDigest);
        }
    }

    @Override // p758m3.InterfaceC37612b
    public boolean equals(Object obj) {
        if (obj instanceof C37613c) {
            return this.f138637c.equals(((C37613c) obj).f138637c);
        }
        return false;
    }

    @Override // p758m3.InterfaceC37612b
    public int hashCode() {
        return this.f138637c.hashCode();
    }

    public C37613c(@NonNull Collection<? extends InterfaceC37618h<T>> collection) {
        if (!collection.isEmpty()) {
            this.f138637c = collection;
            return;
        }
        throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
    }
}
