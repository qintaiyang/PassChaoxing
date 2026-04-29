package cn.fly.commons.p046cc;

import com.alibaba.fastjson2.InterfaceC3351j;

/* renamed from: cn.fly.commons.cc.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2856z {

    /* renamed from: a */
    private a f3307a;

    /* renamed from: cn.fly.commons.cc.z$a */
    public static class a {

        /* renamed from: a */
        private Number f3308a;

        /* renamed from: b */
        private Number f3309b;

        /* renamed from: c */
        private Number f3310c;

        /* renamed from: d */
        private Number f3311d;

        /* renamed from: e */
        private boolean f3312e;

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
            char c10;
            ?? ValueOf;
            Number numberValueOf;
            Number[] numberArr = {number, number2, number3};
            int[] iArr = new int[3];
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            for (int i9 = 0; i9 < 3; i9++) {
                Number number4 = numberArr[i9];
                if (number4 != null) {
                    if (number4 instanceof Byte) {
                        iArr[i9] = 1;
                    } else if (number4 instanceof Short) {
                        iArr[i9] = 2;
                    } else if (number4 instanceof Integer) {
                        iArr[i9] = 3;
                    } else if (number4 instanceof Long) {
                        iArr[i9] = 4;
                    } else if (number4 instanceof Float) {
                        iArr[i9] = 5;
                    } else if (number4 instanceof Double) {
                        iArr[i9] = 6;
                    }
                }
            }
            int i10 = 0;
            for (int i11 = 0; i11 < 3; i11++) {
                int i12 = iArr[i11];
                if (i10 < i12) {
                    i10 = i12;
                }
            }
            if (number != null) {
                c10 = 3;
                switch (i10) {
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
                c10 = 3;
                ValueOf = new Number[]{Integer.MIN_VALUE, Byte.MIN_VALUE, Short.MIN_VALUE, Integer.MIN_VALUE, Long.MIN_VALUE, Float.valueOf(Float.MIN_VALUE), Double.valueOf(Double.MIN_VALUE)}[i10];
            }
            if (number2 != null) {
                switch (i10) {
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
                Byte bValueOf = Byte.valueOf(InterfaceC3351j.a.f6069D0);
                Float fValueOf = Float.valueOf(Float.MAX_VALUE);
                Double dValueOf = Double.valueOf(Double.MAX_VALUE);
                Number[] numberArr2 = new Number[7];
                numberArr2[0] = Integer.MAX_VALUE;
                numberArr2[1] = bValueOf;
                numberArr2[2] = Short.MAX_VALUE;
                numberArr2[c10] = Integer.MAX_VALUE;
                numberArr2[4] = Long.MAX_VALUE;
                numberArr2[5] = fValueOf;
                numberArr2[6] = dValueOf;
                numberValueOf = numberArr2[i10];
            }
            this.f3308a = ValueOf;
            this.f3309b = numberValueOf;
            this.f3310c = number3;
            boolean z9 = ((Comparable) ValueOf).compareTo(numberValueOf) > 0;
            this.f3312e = z9;
            if (this.f3310c == null) {
                this.f3310c = Integer.valueOf(z9 ? -1 : 1);
            }
        }

        /* renamed from: a */
        public boolean m3474a() {
            Object obj = this.f3311d;
            if (obj == null) {
                obj = this.f3308a;
            }
            return this.f3312e ? ((Comparable) obj).compareTo(this.f3309b) >= 0 : ((Comparable) obj).compareTo(this.f3309b) <= 0;
        }

        /* renamed from: b */
        public Number m3475b() {
            if (this.f3311d == null) {
                this.f3311d = this.f3308a;
            }
            Number number = this.f3311d;
            Number number2 = this.f3310c;
            if (number2 instanceof Double) {
                this.f3311d = Double.valueOf(number.doubleValue() + this.f3310c.doubleValue());
                return number;
            }
            if (number2 instanceof Float) {
                this.f3311d = Float.valueOf(number.floatValue() + this.f3310c.floatValue());
                return number;
            }
            if (number2 instanceof Long) {
                this.f3311d = Long.valueOf(number.longValue() + this.f3310c.longValue());
                return number;
            }
            if (number2 instanceof Integer) {
                this.f3311d = Integer.valueOf(number.intValue() + this.f3310c.intValue());
                return number;
            }
            if (number2 instanceof Short) {
                this.f3311d = Integer.valueOf(number.shortValue() + this.f3310c.shortValue());
                return number;
            }
            this.f3311d = Integer.valueOf(number.byteValue() + this.f3310c.byteValue());
            return number;
        }
    }

    /* renamed from: a */
    public a m3468a() {
        return this.f3307a;
    }

    /* renamed from: b */
    public boolean m3470b(Number number) {
        return m3469a(number);
    }

    /* renamed from: a */
    public boolean m3469a(Number number) {
        return ((Comparable) this.f3307a.f3308a).compareTo(number) <= 0 && ((Comparable) this.f3307a.f3309b).compareTo(number) >= 0;
    }

    /* renamed from: b */
    public Number[] m3471b() {
        return new Number[]{this.f3307a.f3308a, this.f3307a.f3309b};
    }

    public C2856z(Number number, Number number2, Number number3) {
        this.f3307a = new a(number, number2, number3);
    }
}
