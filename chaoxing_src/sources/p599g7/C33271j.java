package p599g7;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Size;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import p005a4.InterfaceC0070f;
import p1144z3.AbstractC41852e;
import p1144z3.InterfaceC41863p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g7.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33271j {

    /* renamed from: b */
    public static volatile C33271j f127724b;

    /* renamed from: a */
    public final Map<String, InterfaceC41863p<?>> f127725a = new HashMap(2);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: g7.j$a */
    public class a extends AbstractC41852e<Drawable> {

        /* renamed from: d */
        public final /* synthetic */ String f127726d;

        /* renamed from: e */
        public final /* synthetic */ View f127727e;

        /* renamed from: f */
        public final /* synthetic */ b f127728f;

        /* renamed from: g */
        public final /* synthetic */ String f127729g;

        /* renamed from: h */
        public final /* synthetic */ Uri f127730h;

        public a(String str, View view, b bVar, String str2, Uri uri) {
            this.f127726d = str;
            this.f127727e = view;
            this.f127728f = bVar;
            this.f127729g = str2;
            this.f127730h = uri;
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo5112b(@NonNull Drawable drawable, @Nullable InterfaceC0070f<? super Drawable> interfaceC0070f) {
            b bVar;
            if (C33271j.this.f127725a.remove(this.f127726d) == null) {
                return;
            }
            if (Objects.equals(this.f127727e.getTag(), this.f127726d) && (bVar = this.f127728f) != null) {
                bVar.mo20522a(drawable);
            }
            C33265d.m135031c().mo4007a(this.f127729g, this.f127730h, new Size(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight()));
        }

        @Override // p1144z3.AbstractC41852e, p1144z3.InterfaceC41863p
        /* renamed from: o */
        public void mo5114o(@Nullable Drawable drawable) {
            C33271j.this.f127725a.remove(this.f127726d);
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: f */
        public void mo17499f(@Nullable Drawable drawable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: g7.j$b */
    public interface b {
        /* renamed from: a */
        void mo20522a(Drawable drawable);
    }

    /* renamed from: d */
    public static C33271j m135051d() {
        if (f127724b == null) {
            synchronized (C33271j.class) {
                try {
                    if (f127724b == null) {
                        f127724b = new C33271j();
                    }
                } finally {
                }
            }
        }
        return f127724b;
    }

    /* renamed from: c */
    public void m135053c(Context context) {
        if (this.f127725a.isEmpty()) {
            return;
        }
        Iterator<String> it = this.f127725a.keySet().iterator();
        while (it.hasNext()) {
            m135052b(context, it.next());
        }
    }

    /* renamed from: e */
    public void m135054e(View view, String str, Uri uri, b bVar) {
        if (uri == null) {
            return;
        }
        String string = uri.toString();
        view.setTag(string);
        if (this.f127725a.get(string) != null) {
            return;
        }
        a aVar = new a(string, view, bVar, str, uri);
        this.f127725a.put(string, aVar);
        ComponentCallbacks2C5403c.m17354E(view.getContext().getApplicationContext()).mo17593u().mo17509k(uri).m17544j1(aVar);
    }

    /* renamed from: b */
    public void m135052b(Context context, String str) {
        InterfaceC41863p<?> interfaceC41863pRemove;
        if (!TextUtils.isEmpty(str) && (interfaceC41863pRemove = this.f127725a.remove(str)) != null) {
            ComponentCallbacks2C5403c.m17354E(context.getApplicationContext()).m17597y(interfaceC41863pRemove);
        }
    }
}
