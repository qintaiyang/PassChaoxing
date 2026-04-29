package p275m3;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.InterfaceC4956s;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m3.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6224c<T> implements InterfaceC6229h<T> {

    /* renamed from: c */
    public final Collection<? extends InterfaceC6229h<T>> f19140c;

    @SafeVarargs
    public C6224c(@NonNull InterfaceC6229h<T>... interfaceC6229hArr) {
        if (interfaceC6229hArr.length == 0) {
            throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
        }
        this.f19140c = Arrays.asList(interfaceC6229hArr);
    }

    @Override // p275m3.InterfaceC6229h
    @NonNull
    /* renamed from: a */
    public InterfaceC4956s<T> mo14717a(@NonNull Context context, @NonNull InterfaceC4956s<T> interfaceC4956s, int i9, int i10) {
        Iterator<? extends InterfaceC6229h<T>> it = this.f19140c.iterator();
        InterfaceC4956s<T> interfaceC4956s2 = interfaceC4956s;
        while (it.hasNext()) {
            InterfaceC4956s<T> interfaceC4956sMo14717a = it.next().mo14717a(context, interfaceC4956s2, i9, i10);
            if (interfaceC4956s2 != null && !interfaceC4956s2.equals(interfaceC4956s) && !interfaceC4956s2.equals(interfaceC4956sMo14717a)) {
                interfaceC4956s2.recycle();
            }
            interfaceC4956s2 = interfaceC4956sMo14717a;
        }
        return interfaceC4956s2;
    }

    @Override // p275m3.InterfaceC6223b
    /* renamed from: b */
    public void mo1932b(@NonNull MessageDigest messageDigest) {
        Iterator<? extends InterfaceC6229h<T>> it = this.f19140c.iterator();
        while (it.hasNext()) {
            it.next().mo1932b(messageDigest);
        }
    }

    @Override // p275m3.InterfaceC6223b
    public boolean equals(Object obj) {
        if (obj instanceof C6224c) {
            return this.f19140c.equals(((C6224c) obj).f19140c);
        }
        return false;
    }

    @Override // p275m3.InterfaceC6223b
    public int hashCode() {
        return this.f19140c.hashCode();
    }

    public C6224c(@NonNull Collection<? extends InterfaceC6229h<T>> collection) {
        if (!collection.isEmpty()) {
            this.f19140c = collection;
            return;
        }
        throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
    }
}
