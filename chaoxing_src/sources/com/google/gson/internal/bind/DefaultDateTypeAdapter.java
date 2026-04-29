package com.google.gson.internal.bind;

import com.google.gson.InterfaceC26948r;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.C26926d;
import com.google.gson.internal.C26930h;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import p052bx.C3031a;
import p052bx.C3033c;
import p1136yw.C41784a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class DefaultDateTypeAdapter<T extends Date> extends TypeAdapter<T> {

    /* renamed from: c */
    public static final String f101307c = "DefaultDateTypeAdapter";

    /* renamed from: a */
    public final AbstractC26878b<T> f101308a;

    /* renamed from: b */
    public final List<DateFormat> f101309b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.bind.DefaultDateTypeAdapter$b */
    public static abstract class AbstractC26878b<T extends Date> {

        /* renamed from: b */
        public static final AbstractC26878b<Date> f101310b = new a(Date.class);

        /* renamed from: a */
        public final Class<T> f101311a;

        /* renamed from: f */
        public abstract T mo108101f(Date date);

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.google.gson.internal.bind.DefaultDateTypeAdapter$b$a */
        public class a extends AbstractC26878b<Date> {
            public a(Class cls) {
                super(cls);
            }

            @Override // com.google.gson.internal.bind.DefaultDateTypeAdapter.AbstractC26878b
            /* renamed from: f */
            public Date mo108101f(Date date) {
                return date;
            }
        }

        /* renamed from: a */
        public final InterfaceC26948r m108096a(int i11) {
            return m108100e(new DefaultDateTypeAdapter<>(this, i11));
        }

        /* renamed from: b */
        public final InterfaceC26948r m108097b(int i11, int i12) {
            return m108100e(new DefaultDateTypeAdapter<>(this, i11, i12));
        }

        /* renamed from: c */
        public final InterfaceC26948r m108098c(String str) {
            return m108100e(new DefaultDateTypeAdapter<>(this, str));
        }

        /* renamed from: d */
        public final InterfaceC26948r m108099d() {
            int i11 = 2;
            return m108100e(new DefaultDateTypeAdapter<>(this, i11, i11));
        }

        /* renamed from: e */
        public final InterfaceC26948r m108100e(DefaultDateTypeAdapter<T> defaultDateTypeAdapter) {
            return TypeAdapters.m108138b(this.f101311a, defaultDateTypeAdapter);
        }

        public AbstractC26878b(Class<T> cls) {
            this.f101311a = cls;
        }
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public void mo18838i(C3033c c3033c, Date date) throws IOException {
        String str;
        if (date == null) {
            c3033c.mo4761o0();
            return;
        }
        DateFormat dateFormat = this.f101309b.get(0);
        synchronized (this.f101309b) {
            str = dateFormat.format(date);
        }
        c3033c.mo4749D0(str);
    }

    public String toString() {
        DateFormat dateFormat = this.f101309b.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }

    /* renamed from: j */
    private Date m108093j(C3031a c3031a) throws IOException {
        String strMo4739w0 = c3031a.mo4739w0();
        synchronized (this.f101309b) {
            try {
                Iterator<DateFormat> it = this.f101309b.iterator();
                while (it.hasNext()) {
                    try {
                        return it.next().parse(strMo4739w0);
                    } catch (ParseException unused) {
                    }
                }
                try {
                    return C41784a.m169046g(strMo4739w0, new ParsePosition(0));
                } catch (ParseException e11) {
                    throw new JsonSyntaxException("Failed parsing '" + strMo4739w0 + "' as Date; at path " + c3031a.mo4719f0(), e11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public T mo18837e(C3031a c3031a) throws IOException {
        if (c3031a.mo4741y0() == JsonToken.NULL) {
            c3031a.mo4736u0();
            return null;
        }
        return (T) this.f101308a.mo108101f(m108093j(c3031a));
    }

    public DefaultDateTypeAdapter(AbstractC26878b<T> abstractC26878b, String str) {
        ArrayList arrayList = new ArrayList();
        this.f101309b = arrayList;
        Objects.requireNonNull(abstractC26878b);
        this.f101308a = abstractC26878b;
        Locale locale = Locale.US;
        arrayList.add(new SimpleDateFormat(str, locale));
        if (Locale.getDefault().equals(locale)) {
            return;
        }
        arrayList.add(new SimpleDateFormat(str));
    }

    public DefaultDateTypeAdapter(AbstractC26878b<T> abstractC26878b, int i11) {
        ArrayList arrayList = new ArrayList();
        this.f101309b = arrayList;
        Objects.requireNonNull(abstractC26878b);
        this.f101308a = abstractC26878b;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateInstance(i11, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateInstance(i11));
        }
        if (C26926d.m108219e()) {
            arrayList.add(C26930h.m108225d(i11));
        }
    }

    public DefaultDateTypeAdapter(AbstractC26878b<T> abstractC26878b, int i11, int i12) {
        ArrayList arrayList = new ArrayList();
        this.f101309b = arrayList;
        Objects.requireNonNull(abstractC26878b);
        this.f101308a = abstractC26878b;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i11, i12, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i11, i12));
        }
        if (C26926d.m108219e()) {
            arrayList.add(C26930h.m108226e(i11, i12));
        }
    }
}
