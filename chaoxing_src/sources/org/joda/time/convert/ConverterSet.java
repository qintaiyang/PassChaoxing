package org.joda.time.convert;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
class ConverterSet {
    private final Converter[] iConverters;
    private Entry[] iSelectEntries = new Entry[16];

    public ConverterSet remove(Converter converter, Converter[] converterArr) {
        Converter[] converterArr2 = this.iConverters;
        int length = converterArr2.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (converter.equals(converterArr2[i11])) {
                return remove(i11, converterArr);
            }
        }
        if (converterArr != null) {
            converterArr[0] = null;
        }
        return this;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Entry {
        final Converter iConverter;
        final Class<?> iType;

        public Entry(Class<?> cls, Converter converter) {
            this.iType = cls;
            this.iConverter = converter;
        }
    }

    private static Converter selectSlow(ConverterSet converterSet, Class<?> cls) {
        Converter[] converterArr = converterSet.iConverters;
        int length = converterArr.length;
        int length2 = length;
        while (true) {
            length--;
            if (length < 0) {
                if (cls == null || length2 == 0) {
                    return null;
                }
                if (length2 == 1) {
                    return converterArr[0];
                }
                int i11 = length2;
                while (true) {
                    length2--;
                    if (length2 < 0) {
                        break;
                    }
                    Class<?> supportedType = converterArr[length2].getSupportedType();
                    int length3 = i11;
                    while (true) {
                        i11--;
                        if (i11 >= 0) {
                            if (i11 != length2 && converterArr[i11].getSupportedType().isAssignableFrom(supportedType)) {
                                converterSet = converterSet.remove(i11, (Converter[]) null);
                                converterArr = converterSet.iConverters;
                                length3 = converterArr.length;
                                length2 = length3 - 1;
                            }
                        }
                    }
                    i11 = length3;
                }
                if (i11 == 1) {
                    return converterArr[0];
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Unable to find best converter for type \"");
                sb2.append(cls.getName());
                sb2.append("\" from remaining set: ");
                for (int i12 = 0; i12 < i11; i12++) {
                    Converter converter = converterArr[i12];
                    Class<?> supportedType2 = converter.getSupportedType();
                    sb2.append(converter.getClass().getName());
                    sb2.append('[');
                    sb2.append(supportedType2 == null ? null : supportedType2.getName());
                    sb2.append("], ");
                }
                throw new IllegalStateException(sb2.toString());
            }
            Converter converter2 = converterArr[length];
            Class<?> supportedType3 = converter2.getSupportedType();
            if (supportedType3 == cls) {
                return converter2;
            }
            if (supportedType3 == null || (cls != null && !supportedType3.isAssignableFrom(cls))) {
                converterSet = converterSet.remove(length, (Converter[]) null);
                converterArr = converterSet.iConverters;
                length2 = converterArr.length;
            }
        }
    }

    public ConverterSet add(Converter converter, Converter[] converterArr) {
        Converter[] converterArr2 = this.iConverters;
        int length = converterArr2.length;
        for (int i11 = 0; i11 < length; i11++) {
            Converter converter2 = converterArr2[i11];
            if (converter.equals(converter2)) {
                if (converterArr != null) {
                    converterArr[0] = null;
                }
                return this;
            }
            if (converter.getSupportedType() == converter2.getSupportedType()) {
                Converter[] converterArr3 = new Converter[length];
                for (int i12 = 0; i12 < length; i12++) {
                    if (i12 != i11) {
                        converterArr3[i12] = converterArr2[i12];
                    } else {
                        converterArr3[i12] = converter;
                    }
                }
                if (converterArr != null) {
                    converterArr[0] = converter2;
                }
                return new ConverterSet(converterArr3);
            }
        }
        Converter[] converterArr4 = new Converter[length + 1];
        System.arraycopy(converterArr2, 0, converterArr4, 0, length);
        converterArr4[length] = converter;
        if (converterArr != null) {
            converterArr[0] = null;
        }
        return new ConverterSet(converterArr4);
    }

    public void copyInto(Converter[] converterArr) {
        Converter[] converterArr2 = this.iConverters;
        System.arraycopy(converterArr2, 0, converterArr, 0, converterArr2.length);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x000e, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0052, code lost:
    
        r7 = 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Converter select(Class<?> cls) throws IllegalStateException {
        int iHashCode;
        int iHashCode2;
        Entry[] entryArr = this.iSelectEntries;
        int length = entryArr.length;
        if (cls != null) {
            iHashCode = cls.hashCode() & (length - 1);
            while (true) {
                Entry entry = entryArr[iHashCode];
                if (entry == null) {
                    Converter converterSelectSlow = selectSlow(this, cls);
                    Entry entry2 = new Entry(cls, converterSelectSlow);
                    Entry[] entryArr2 = (Entry[]) entryArr.clone();
                    entryArr2[iHashCode] = entry2;
                    for (int i11 = 0; i11 < length; i11++) {
                        if (entryArr2[i11] == null) {
                            this.iSelectEntries = entryArr2;
                            return converterSelectSlow;
                        }
                    }
                    int i12 = length << 1;
                    Entry[] entryArr3 = new Entry[i12];
                    for (int i13 = 0; i13 < length; i13++) {
                        Entry entry3 = entryArr2[i13];
                        Class<?> cls2 = entry3.iType;
                        if (cls2 != null) {
                            iHashCode2 = cls2.hashCode() & (i12 - 1);
                            while (entryArr3[iHashCode2] != null) {
                                iHashCode2++;
                                if (iHashCode2 >= i12) {
                                }
                            }
                            entryArr3[iHashCode2] = entry3;
                        }
                        iHashCode2 = 0;
                    }
                    this.iSelectEntries = entryArr3;
                    return converterSelectSlow;
                }
                if (entry.iType == cls) {
                    return entry.iConverter;
                }
                iHashCode++;
                if (iHashCode >= length) {
                }
            }
        }
        iHashCode = 0;
    }

    public int size() {
        return this.iConverters.length;
    }

    public ConverterSet(Converter[] converterArr) {
        this.iConverters = converterArr;
    }

    public ConverterSet remove(int i11, Converter[] converterArr) {
        Converter[] converterArr2 = this.iConverters;
        int length = converterArr2.length;
        if (i11 < length) {
            if (converterArr != null) {
                converterArr[0] = converterArr2[i11];
            }
            Converter[] converterArr3 = new Converter[length - 1];
            int i12 = 0;
            for (int i13 = 0; i13 < length; i13++) {
                if (i13 != i11) {
                    converterArr3[i12] = converterArr2[i13];
                    i12++;
                }
            }
            return new ConverterSet(converterArr3);
        }
        throw new IndexOutOfBoundsException();
    }
}
