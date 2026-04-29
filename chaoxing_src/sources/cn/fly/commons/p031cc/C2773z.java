package cn.fly.commons.p031cc;

import androidx.core.location.LocationRequestCompat;

/* renamed from: cn.fly.commons.cc.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2773z {

    /* renamed from: a */
    private a f3065a;

    /* renamed from: cn.fly.commons.cc.z$a */
    public static class a {

        /* renamed from: a */
        private Number f3066a;

        /* renamed from: b */
        private Number f3067b;

        /* renamed from: c */
        private Number f3068c;

        /* renamed from: d */
        private Number f3069d;

        /* renamed from: e */
        private boolean f3070e;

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
            char c2;
            ?? ValueOf;
            Number numberValueOf;
            Number[] numberArr = {number, number2, number3};
            int[] iArr = new int[3];
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            for (int i2 = 0; i2 < 3; i2++) {
                Number number4 = numberArr[i2];
                if (number4 != null) {
                    if (number4 instanceof Byte) {
                        iArr[i2] = 1;
                    } else if (number4 instanceof Short) {
                        iArr[i2] = 2;
                    } else if (number4 instanceof Integer) {
                        iArr[i2] = 3;
                    } else if (number4 instanceof Long) {
                        iArr[i2] = 4;
                    } else if (number4 instanceof Float) {
                        iArr[i2] = 5;
                    } else if (number4 instanceof Double) {
                        iArr[i2] = 6;
                    }
                }
            }
            int i3 = 0;
            for (int i4 = 0; i4 < 3; i4++) {
                int i5 = iArr[i4];
                if (i3 < i5) {
                    i3 = i5;
                }
            }
            if (number != null) {
                c2 = 3;
                switch (i3) {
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
                c2 = 3;
                ValueOf = new Number[]{Integer.MIN_VALUE, Byte.MIN_VALUE, Short.MIN_VALUE, Integer.MIN_VALUE, Long.MIN_VALUE, Float.valueOf(Float.MIN_VALUE), Double.valueOf(Double.MIN_VALUE)}[i3];
            }
            if (number2 != null) {
                switch (i3) {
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
                Long lValueOf = Long.valueOf(LocationRequestCompat.PASSIVE_INTERVAL);
                Float fValueOf = Float.valueOf(Float.MAX_VALUE);
                Double dValueOf = Double.valueOf(Double.MAX_VALUE);
                Number[] numberArr2 = new Number[7];
                numberArr2[0] = Integer.MAX_VALUE;
                numberArr2[1] = Byte.MAX_VALUE;
                numberArr2[2] = Short.MAX_VALUE;
                numberArr2[c2] = Integer.MAX_VALUE;
                numberArr2[4] = lValueOf;
                numberArr2[5] = fValueOf;
                numberArr2[6] = dValueOf;
                numberValueOf = numberArr2[i3];
            }
            this.f3066a = ValueOf;
            this.f3067b = numberValueOf;
            this.f3068c = number3;
            boolean z = ((Comparable) ValueOf).compareTo(numberValueOf) > 0;
            this.f3070e = z;
            if (this.f3068c == null) {
                this.f3068c = Integer.valueOf(z ? -1 : 1);
            }
        }

        /* renamed from: a */
        public boolean m3195a() {
            Object obj = this.f3069d;
            if (obj == null) {
                obj = this.f3066a;
            }
            return this.f3070e ? ((Comparable) obj).compareTo(this.f3067b) >= 0 : ((Comparable) obj).compareTo(this.f3067b) <= 0;
        }

        /* renamed from: b */
        public Number m3196b() {
            if (this.f3069d == null) {
                this.f3069d = this.f3066a;
            }
            Number number = this.f3069d;
            Number number2 = this.f3068c;
            if (number2 instanceof Double) {
                this.f3069d = Double.valueOf(number.doubleValue() + this.f3068c.doubleValue());
                return number;
            }
            if (number2 instanceof Float) {
                this.f3069d = Float.valueOf(number.floatValue() + this.f3068c.floatValue());
                return number;
            }
            if (number2 instanceof Long) {
                this.f3069d = Long.valueOf(number.longValue() + this.f3068c.longValue());
                return number;
            }
            if (number2 instanceof Integer) {
                this.f3069d = Integer.valueOf(number.intValue() + this.f3068c.intValue());
                return number;
            }
            if (number2 instanceof Short) {
                this.f3069d = Integer.valueOf(number.shortValue() + this.f3068c.shortValue());
                return number;
            }
            this.f3069d = Integer.valueOf(number.byteValue() + this.f3068c.byteValue());
            return number;
        }
    }

    /* renamed from: a */
    public a m3189a() {
        return this.f3065a;
    }

    /* renamed from: b */
    public boolean m3191b(Number number) {
        return m3190a(number);
    }

    /* renamed from: a */
    public boolean m3190a(Number number) {
        return ((Comparable) this.f3065a.f3066a).compareTo(number) <= 0 && ((Comparable) this.f3065a.f3067b).compareTo(number) >= 0;
    }

    /* renamed from: b */
    public Number[] m3192b() {
        return new Number[]{this.f3065a.f3066a, this.f3065a.f3067b};
    }

    public C2773z(Number number, Number number2, Number number3) {
        this.f3065a = new a(number, number2, number3);
    }
}
