package tz;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import android.view.animation.AnimationUtils;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tz.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C40390b {

    /* renamed from: b */
    public static final int f147154b = 0;

    /* renamed from: d */
    public static final int f147156d = 0;

    /* renamed from: f */
    public static final int f147158f = 0;

    /* renamed from: g */
    public static final int f147159g = 1;

    /* renamed from: h */
    public static final int f147160h = 2;

    /* renamed from: i */
    public static final int f147161i = 3;

    /* renamed from: j */
    public static final int f147162j = 4;

    /* renamed from: k */
    public static final int f147163k = 5;

    /* renamed from: l */
    public static final int f147164l = 6;

    /* renamed from: m */
    public static final int f147165m = 7;

    /* renamed from: n */
    public static final int f147166n = 0;

    /* renamed from: o */
    public static final int f147167o = 0;

    /* renamed from: a */
    public static final int[] f147153a = {R.attr.ordering};

    /* renamed from: c */
    public static final int[] f147155c = {R.attr.propertyName};

    /* renamed from: e */
    public static final int[] f147157e = {R.attr.interpolator, R.attr.duration, R.attr.startOffset, R.attr.repeatCount, R.attr.repeatMode, R.attr.valueFrom, R.attr.valueTo, R.attr.valueType};

    /* renamed from: c */
    public static AbstractC40389a m164045c(Context context, int i11) throws Resources.NotFoundException {
        XmlResourceParser animation = null;
        try {
            try {
                animation = context.getResources().getAnimation(i11);
                return m164043a(context, animation);
            } catch (IOException e11) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i11));
                notFoundException.initCause(e11);
                throw notFoundException;
            } catch (XmlPullParserException e12) {
                Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i11));
                notFoundException2.initCause(e12);
                throw notFoundException2;
            }
        } finally {
            if (animation != null) {
                animation.close();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0143  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C40405q m164046d(Context context, AttributeSet attributeSet, C40405q c40405q) throws Resources.NotFoundException {
        int i11;
        int color;
        int i12;
        int color2;
        int resourceId;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f147157e);
        long j11 = typedArrayObtainStyledAttributes.getInt(1, 0);
        long j12 = typedArrayObtainStyledAttributes.getInt(2, 0);
        int i13 = typedArrayObtainStyledAttributes.getInt(7, 0);
        C40405q c40405q2 = c40405q == null ? new C40405q() : c40405q;
        boolean z11 = i13 == 0;
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(5);
        boolean z12 = typedValuePeekValue != null;
        int i14 = z12 ? typedValuePeekValue.type : 0;
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(6);
        boolean z13 = typedValuePeekValue2 != null;
        int i15 = z13 ? typedValuePeekValue2.type : 0;
        if ((z12 && i14 >= 28 && i14 <= 31) || (z13 && i15 >= 28 && i15 <= 31)) {
            c40405q2.m164222f0(new C40393e());
            z11 = false;
        }
        if (z11) {
            if (z12) {
                float dimension = i14 == 5 ? typedArrayObtainStyledAttributes.getDimension(5, 0.0f) : typedArrayObtainStyledAttributes.getFloat(5, 0.0f);
                if (z13) {
                    c40405q2.mo164115g0(dimension, i15 == 5 ? typedArrayObtainStyledAttributes.getDimension(6, 0.0f) : typedArrayObtainStyledAttributes.getFloat(6, 0.0f));
                } else {
                    c40405q2.mo164115g0(dimension);
                }
            } else {
                c40405q2.mo164115g0(i15 == 5 ? typedArrayObtainStyledAttributes.getDimension(6, 0.0f) : typedArrayObtainStyledAttributes.getFloat(6, 0.0f));
            }
        } else {
            if (!z12) {
                if (z13) {
                    if (i15 == 5) {
                        color = (int) typedArrayObtainStyledAttributes.getDimension(6, 0.0f);
                        i11 = 0;
                    } else if (i15 < 28 || i15 > 31) {
                        i11 = 0;
                        color = typedArrayObtainStyledAttributes.getInt(6, 0);
                    } else {
                        i11 = 0;
                        color = typedArrayObtainStyledAttributes.getColor(6, 0);
                    }
                    c40405q2.mo164116i0(color);
                }
                c40405q2.mo164036m(j11);
                c40405q2.mo164038o(j12);
                if (typedArrayObtainStyledAttributes.hasValue(3)) {
                    c40405q2.m164223k0(typedArrayObtainStyledAttributes.getInt(3, i11));
                }
                if (typedArrayObtainStyledAttributes.hasValue(4)) {
                    c40405q2.m164224l0(typedArrayObtainStyledAttributes.getInt(4, 1));
                }
                resourceId = typedArrayObtainStyledAttributes.getResourceId(i11, i11);
                if (resourceId > 0) {
                    c40405q2.mo164037n(AnimationUtils.loadInterpolator(context, resourceId));
                }
                typedArrayObtainStyledAttributes.recycle();
                return c40405q2;
            }
            if (i14 == 5) {
                color2 = (int) typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
                i12 = 0;
            } else if (i14 < 28 || i14 > 31) {
                i12 = 0;
                color2 = typedArrayObtainStyledAttributes.getInt(5, 0);
            } else {
                i12 = 0;
                color2 = typedArrayObtainStyledAttributes.getColor(5, 0);
            }
            if (z13) {
                c40405q2.mo164116i0(color2, i15 == 5 ? (int) typedArrayObtainStyledAttributes.getDimension(6, 0.0f) : (i15 < 28 || i15 > 31) ? typedArrayObtainStyledAttributes.getInt(6, i12) : typedArrayObtainStyledAttributes.getColor(6, i12));
            } else {
                c40405q2.mo164116i0(color2);
            }
        }
        i11 = 0;
        c40405q2.mo164036m(j11);
        c40405q2.mo164038o(j12);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
        }
        if (typedArrayObtainStyledAttributes.hasValue(4)) {
        }
        resourceId = typedArrayObtainStyledAttributes.getResourceId(i11, i11);
        if (resourceId > 0) {
        }
        typedArrayObtainStyledAttributes.recycle();
        return c40405q2;
    }

    /* renamed from: e */
    public static C40400l m164047e(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        C40400l c40400l = new C40400l();
        m164046d(context, attributeSet, c40400l);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f147155c);
        c40400l.m164110B0(typedArrayObtainStyledAttributes.getString(0));
        typedArrayObtainStyledAttributes.recycle();
        return c40400l;
    }

    /* renamed from: a */
    public static AbstractC40389a m164043a(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        return m164044b(context, xmlPullParser, Xml.asAttributeSet(xmlPullParser), null, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x008f, code lost:
    
        if (r12 == null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0091, code lost:
    
        if (r2 == null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0093, code lost:
    
        r9 = new tz.AbstractC40389a[r2.size()];
        r10 = r2.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a1, code lost:
    
        if (r10.hasNext() == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a3, code lost:
    
        r9[r6] = (tz.AbstractC40389a) r10.next();
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00af, code lost:
    
        if (r13 != 0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b1, code lost:
    
        r12.m164057E(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b4, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b5, code lost:
    
        r12.m164055C(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b8, code lost:
    
        return r3;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AbstractC40389a m164044b(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, C40392d c40392d, int i11) throws XmlPullParserException, Resources.NotFoundException, IOException {
        int depth = xmlPullParser.getDepth();
        ArrayList arrayList = null;
        AbstractC40389a abstractC40389aM164046d = null;
        while (true) {
            int next = xmlPullParser.next();
            int i12 = 0;
            if ((next == 3 && xmlPullParser.getDepth() <= depth) || next == 1) {
                break;
            }
            if (next == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("objectAnimator")) {
                    abstractC40389aM164046d = m164047e(context, attributeSet);
                } else if (name.equals("animator")) {
                    abstractC40389aM164046d = m164046d(context, attributeSet, null);
                } else if (name.equals(C40592d.f148097h)) {
                    C40392d c40392d2 = new C40392d();
                    TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f147153a);
                    TypedValue typedValue = new TypedValue();
                    typedArrayObtainStyledAttributes.getValue(0, typedValue);
                    if (typedValue.type == 16) {
                        i12 = typedValue.data;
                    }
                    m164044b(context, xmlPullParser, attributeSet, c40392d2, i12);
                    typedArrayObtainStyledAttributes.recycle();
                    abstractC40389aM164046d = c40392d2;
                } else {
                    throw new RuntimeException("Unknown animator name: " + xmlPullParser.getName());
                }
                if (c40392d != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(abstractC40389aM164046d);
                }
            }
        }
    }
}
