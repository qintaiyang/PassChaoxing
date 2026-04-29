package com.google.gson.internal.bind;

import ax.C2815a;
import com.google.gson.Gson;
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
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p052bx.C3031a;
import p052bx.C3033c;
import p1136yw.C41784a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class DateTypeAdapter extends TypeAdapter<Date> {

    /* renamed from: b */
    public static final InterfaceC26948r f101305b = new InterfaceC26948r() { // from class: com.google.gson.internal.bind.DateTypeAdapter.1
        @Override // com.google.gson.InterfaceC26948r
        /* renamed from: a */
        public <T> TypeAdapter<T> mo108057a(Gson gson, C2815a<T> c2815a) {
            if (c2815a.m2968f() == Date.class) {
                return new DateTypeAdapter();
            }
            return null;
        }
    };

    /* renamed from: a */
    public final List<DateFormat> f101306a;

    @Override // com.google.gson.TypeAdapter
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public void mo18838i(C3033c c3033c, Date date) throws IOException {
        String str;
        if (date == null) {
            c3033c.mo4761o0();
            return;
        }
        DateFormat dateFormat = this.f101306a.get(0);
        synchronized (this.f101306a) {
            str = dateFormat.format(date);
        }
        c3033c.mo4749D0(str);
    }

    public DateTypeAdapter() {
        ArrayList arrayList = new ArrayList();
        this.f101306a = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (C26926d.m108219e()) {
            arrayList.add(C26930h.m108226e(2, 2));
        }
    }

    /* renamed from: j */
    public final Date m108090j(C3031a c3031a) throws IOException {
        String strMo4739w0 = c3031a.mo4739w0();
        synchronized (this.f101306a) {
            try {
                Iterator<DateFormat> it = this.f101306a.iterator();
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
    public Date mo18837e(C3031a c3031a) throws IOException {
        if (c3031a.mo4741y0() == JsonToken.NULL) {
            c3031a.mo4736u0();
            return null;
        }
        return m108090j(c3031a);
    }
}
