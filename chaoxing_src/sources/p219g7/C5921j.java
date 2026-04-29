package p219g7;

import a4.f;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Size;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import p411z3.AbstractC7891e;
import p411z3.InterfaceC7902p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g7.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5921j {

    /* renamed from: b */
    public static volatile C5921j f18547b;

    /* renamed from: a */
    public final Map<String, InterfaceC7902p<?>> f18548a = new HashMap(2);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: g7.j$a */
    public class a extends AbstractC7891e<Drawable> {

        /* renamed from: d */
        public final /* synthetic */ String f18549d;

        /* renamed from: e */
        public final /* synthetic */ View f18550e;

        /* renamed from: f */
        public final /* synthetic */ b f18551f;

        /* renamed from: g */
        public final /* synthetic */ String f18552g;

        /* renamed from: h */
        public final /* synthetic */ Uri f18553h;

        public a(String str, View view, b bVar, String str2, Uri uri) {
            this.f18549d = str;
            this.f18550e = view;
            this.f18551f = bVar;
            this.f18552g = str2;
            this.f18553h = uri;
        }

        @Override // p411z3.InterfaceC7902p
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo2181b(@NonNull Drawable drawable, @Nullable f<? super Drawable> fVar) {
            b bVar;
            if (C5921j.this.f18548a.remove(this.f18549d) == null) {
                return;
            }
            if (Objects.equals(this.f18550e.getTag(), this.f18549d) && (bVar = this.f18551f) != null) {
                bVar.mo17263a(drawable);
            }
            C5915d.m19952c().mo1970a(this.f18552g, this.f18553h, new Size(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight()));
        }

        @Override // p411z3.AbstractC7891e, p411z3.InterfaceC7902p
        /* renamed from: o */
        public void mo2183o(@Nullable Drawable drawable) {
            C5921j.this.f18548a.remove(this.f18549d);
        }

        @Override // p411z3.InterfaceC7902p
        /* renamed from: f */
        public void mo14229f(@Nullable Drawable drawable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: g7.j$b */
    public interface b {
        /* renamed from: a */
        void mo17263a(Drawable drawable);
    }

    /* renamed from: d */
    public static C5921j m19974d() {
        if (f18547b == null) {
            synchronized (C5921j.class) {
                try {
                    if (f18547b == null) {
                        f18547b = new C5921j();
                    }
                } finally {
                }
            }
        }
        return f18547b;
    }

    /* renamed from: c */
    public void m19976c(Context context) {
        if (this.f18548a.isEmpty()) {
            return;
        }
        Iterator<String> it = this.f18548a.keySet().iterator();
        while (it.hasNext()) {
            m19975b(context, it.next());
        }
    }

    /* renamed from: e */
    public void m19977e(View view, String str, Uri uri, b bVar) {
        if (uri == null) {
            return;
        }
        String string = uri.toString();
        view.setTag(string);
        if (this.f18548a.get(string) != null) {
            return;
        }
        a aVar = new a(string, view, bVar, str, uri);
        this.f18548a.put(string, aVar);
        ComponentCallbacks2C4877c.m14084E(view.getContext().getApplicationContext()).m14323u().mo14239k(uri).m14274j1(aVar);
    }

    /* renamed from: b */
    public void m19975b(Context context, String str) {
        InterfaceC7902p<?> interfaceC7902pRemove;
        if (!TextUtils.isEmpty(str) && (interfaceC7902pRemove = this.f18548a.remove(str)) != null) {
            ComponentCallbacks2C4877c.m14084E(context.getApplicationContext()).m14327y(interfaceC7902pRemove);
        }
    }
}
