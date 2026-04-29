package cn.fly.commons.p079cc;

import kotlin.jvm.internal.C35669r0;

/* renamed from: cn.fly.commons.cc.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3372z {

    /* renamed from: a */
    private a f5014a;

    /* renamed from: cn.fly.commons.cc.z$a */
    public static class a {

        /* renamed from: a */
        private Number f5015a;

        /* renamed from: b */
        private Number f5016b;

        /* renamed from: c */
        private Number f5017c;

        /* renamed from: d */
        private Number f5018d;

        /* renamed from: e */
        private boolean f5019e;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v24 */
        /* JADX WARN: Type inference failed for: r3v25, types: [java.lang.Number] */
        /* JADX WARN: Type inference failed for: r3v28 */
        /* JADX WARN: Type inference failed for: r3v29 */
        /* JADX WARN: Type inference failed for: r3v30 */
        /* JADX WARN: Type inference failed for: r3v31 */
        /* JADX WARN: Type inference failed for: r3v32 */
        /* JADX WARN: Type inference failed for: r3v33 */
        /* JADX WARN: Type inference failed for: r3v34 */
        public a(Number number, Number number2, Number number3) throws NumberFormatException {
            char c11;
            ?? ValueOf;
            Number numberValueOf;
            Number[] numberArr = {number, number2, number3};
            int[] iArr = new int[3];
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            for (int i11 = 0; i11 < 3; i11++) {
                Number number4 = numberArr[i11];
                if (number4 != null) {
                    if (number4 instanceof Byte) {
                        iArr[i11] = 1;
                    } else if (number4 instanceof Short) {
                        iArr[i11] = 2;
                    } else if (number4 instanceof Integer) {
                        iArr[i11] = 3;
                    } else if (number4 instanceof Long) {
                        iArr[i11] = 4;
                    } else if (number4 instanceof Float) {
                        iArr[i11] = 5;
                    } else if (number4 instanceof Double) {
                        iArr[i11] = 6;
                    }
                }
            }
            int i12 = 0;
            for (int i13 = 0; i13 < 3; i13++) {
                int i14 = iArr[i13];
                if (i12 < i14) {
                    i12 = i14;
                }
            }
            if (number != null) {
                c11 = 3;
                switch (i12) {
                    case 1:
                        ValueOf = Byte.valueOf(Double.valueOf(String.valueOf(number)).byteValue());
                        break;
                    case 2:
                        ValueOf = Short.valueOf(Double.valueOf(String.valueOf(number)).shortValue());
                        break;
                    case 3:
                        ValueOf = Integer.valueOf(Double.valueOf(String.valueOf(number)).intValue());
                        break;
                    case 4:
                        ValueOf = Long.valueOf(Double.valueOf(String.valueOf(number)).longValue());
                        break;
                    case 5:
                        ValueOf = Float.valueOf(Double.valueOf(String.valueOf(number)).floatValue());
                        break;
                    case 6:
                        ValueOf = Double.valueOf(String.valueOf(number));
                        break;
                    default:
                        ValueOf = number;
                        break;
                }
            } else {
                c11 = 3;
                ValueOf = new Number[]{Integer.MIN_VALUE, Byte.MIN_VALUE, Short.valueOf(C35669r0.f133701b), Integer.MIN_VALUE, Long.MIN_VALUE, Float.valueOf(Float.MIN_VALUE), Double.valueOf(Double.MIN_VALUE)}[i12];
            }
            if (number2 != null) {
                switch (i12) {
                    case 1:
                        numberValueOf = Byte.valueOf(Double.valueOf(String.valueOf(number2)).byteValue());
                        break;
                    case 2:
                        numberValueOf = Short.valueOf(Double.valueOf(String.valueOf(number2)).shortValue());
                        break;
                    case 3:
                        numberValueOf = Integer.valueOf(Double.valueOf(String.valueOf(number2)).intValue());
                        break;
                    case 4:
                        numberValueOf = Long.valueOf(Double.valueOf(String.valueOf(number2)).longValue());
                        break;
                    case 5:
                        numberValueOf = Float.valueOf(Double.valueOf(String.valueOf(number2)).floatValue());
                        break;
                    case 6:
                        numberValueOf = Double.valueOf(String.valueOf(number2));
                        break;
                    default:
                        numberValueOf = number2;
                        break;
                }
            } else {
                Short shValueOf = Short.valueOf(C35669r0.f133702c);
                Float fValueOf = Float.valueOf(Float.MAX_VALUE);
                Double dValueOf = Double.valueOf(Double.MAX_VALUE);
                Number[] numberArr2 = new Number[7];
                numberArr2[0] = Integer.MAX_VALUE;
                numberArr2[1] = Byte.MAX_VALUE;
                numberArr2[2] = shValueOf;
                numberArr2[c11] = Integer.MAX_VALUE;
                numberArr2[4] = Long.MAX_VALUE;
                numberArr2[5] = fValueOf;
                numberArr2[6] = dValueOf;
                numberValueOf = numberArr2[i12];
            }
            this.f5015a = ValueOf;
            this.f5016b = numberValueOf;
            this.f5017c = number3;
            boolean z11 = ((Comparable) ValueOf).compareTo(numberValueOf) > 0;
            this.f5019e = z11;
            if (this.f5017c == null) {
                this.f5017c = Integer.valueOf(z11 ? -1 : 1);
            }
        }

        /* renamed from: a */
        public boolean m6765a() {
            Object obj = this.f5018d;
            if (obj == null) {
                obj = this.f5015a;
            }
            return this.f5019e ? ((Comparable) obj).compareTo(this.f5016b) >= 0 : ((Comparable) obj).compareTo(this.f5016b) <= 0;
        }

        /* renamed from: b */
        public Number m6766b() {
            if (this.f5018d == null) {
                this.f5018d = this.f5015a;
            }
            Number number = this.f5018d;
            Number number2 = this.f5017c;
            if (number2 instanceof Double) {
                this.f5018d = Double.valueOf(number.doubleValue() + this.f5017c.doubleValue());
                return number;
            }
            if (number2 instanceof Float) {
                this.f5018d = Float.valueOf(number.floatValue() + this.f5017c.floatValue());
                return number;
            }
            if (number2 instanceof Long) {
                this.f5018d = Long.valueOf(number.longValue() + this.f5017c.longValue());
                return number;
            }
            if (number2 instanceof Integer) {
                this.f5018d = Integer.valueOf(number.intValue() + this.f5017c.intValue());
                return number;
            }
            if (number2 instanceof Short) {
                this.f5018d = Integer.valueOf(number.shortValue() + this.f5017c.shortValue());
                return number;
            }
            this.f5018d = Integer.valueOf(number.byteValue() + this.f5017c.byteValue());
            return number;
        }
    }

    /* renamed from: a */
    public a m6759a() {
        return this.f5014a;
    }

    /* renamed from: b */
    public boolean m6761b(Number number) {
        return m6760a(number);
    }

    /* renamed from: a */
    public boolean m6760a(Number number) {
        return ((Comparable) this.f5014a.f5015a).compareTo(number) <= 0 && ((Comparable) this.f5014a.f5016b).compareTo(number) >= 0;
    }

    /* renamed from: b */
    public Number[] m6762b() {
        return new Number[]{this.f5014a.f5015a, this.f5014a.f5016b};
    }

    public C3372z(Number number, Number number2, Number number3) {
        this.f5014a = new a(number, number2, number3);
    }
}
