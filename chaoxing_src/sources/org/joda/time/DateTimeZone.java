package org.joda.time;

import androidx.camera.view.C0959k;
import com.alibaba.fastjson2.util.C4281z;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.convert.FromString;
import org.joda.convert.ToString;
import org.joda.time.chrono.BaseChronology;
import org.joda.time.field.FieldUtils;
import org.joda.time.format.DateTimeFormatter;
import org.joda.time.format.DateTimeFormatterBuilder;
import org.joda.time.format.FormatUtils;
import org.joda.time.p831tz.DefaultNameProvider;
import org.joda.time.p831tz.FixedDateTimeZone;
import org.joda.time.p831tz.NameProvider;
import org.joda.time.p831tz.Provider;
import org.joda.time.p831tz.UTCProvider;
import org.joda.time.p831tz.ZoneInfoProvider;
import p1136yw.C41784a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class DateTimeZone implements Serializable {
    public static final String DEFAULT_TZ_DATA_PATH = "org/joda/time/tz/data";
    private static final int MAX_MILLIS = 86399999;
    private static final long serialVersionUID = 5546345482340108586L;
    private final String iID;
    public static final DateTimeZone UTC = UTCDateTimeZone.INSTANCE;
    private static final AtomicReference<Provider> cProvider = new AtomicReference<>();
    private static final AtomicReference<NameProvider> cNameProvider = new AtomicReference<>();
    private static final AtomicReference<DateTimeZone> cDefault = new AtomicReference<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class LazyInit {
        static final Map<String, String> CONVERSION_MAP = buildMap();
        static final DateTimeFormatter OFFSET_FORMATTER = buildFormatter();

        private static DateTimeFormatter buildFormatter() {
            return new DateTimeFormatterBuilder().appendTimeZoneOffset(null, true, 2, 4).toFormatter().withChronology(new BaseChronology() { // from class: org.joda.time.DateTimeZone.LazyInit.1
                private static final long serialVersionUID = -3128740902654445468L;

                @Override // org.joda.time.chrono.BaseChronology, org.joda.time.Chronology
                public DateTimeZone getZone() {
                    return null;
                }

                @Override // org.joda.time.chrono.BaseChronology, org.joda.time.Chronology
                public String toString() {
                    return C384221.class.getName();
                }

                @Override // org.joda.time.chrono.BaseChronology, org.joda.time.Chronology
                public Chronology withUTC() {
                    return this;
                }

                @Override // org.joda.time.chrono.BaseChronology, org.joda.time.Chronology
                public Chronology withZone(DateTimeZone dateTimeZone) {
                    return this;
                }
            });
        }

        private static Map<String, String> buildMap() {
            HashMap map = new HashMap();
            map.put("GMT", C41784a.f151568a);
            map.put("WET", "WET");
            map.put("CET", "CET");
            map.put("MET", "CET");
            map.put("ECT", "CET");
            map.put("EET", "EET");
            map.put("MIT", "Pacific/Apia");
            map.put("HST", "Pacific/Honolulu");
            map.put("AST", "America/Anchorage");
            map.put("PST", "America/Los_Angeles");
            map.put("MST", "America/Denver");
            map.put("PNT", "America/Phoenix");
            map.put("CST", "America/Chicago");
            map.put("EST", "America/New_York");
            map.put("IET", "America/Indiana/Indianapolis");
            map.put("PRT", "America/Puerto_Rico");
            map.put("CNT", "America/St_Johns");
            map.put("AGT", "America/Argentina/Buenos_Aires");
            map.put("BET", "America/Sao_Paulo");
            map.put("ART", "Africa/Cairo");
            map.put("CAT", "Africa/Harare");
            map.put("EAT", "Africa/Addis_Ababa");
            map.put("NET", "Asia/Yerevan");
            map.put("PLT", "Asia/Karachi");
            map.put("IST", "Asia/Kolkata");
            map.put("BST", "Asia/Dhaka");
            map.put("VST", "Asia/Ho_Chi_Minh");
            map.put("CTT", C4281z.f8982g);
            map.put("JST", "Asia/Tokyo");
            map.put("ACT", "Australia/Darwin");
            map.put("AET", "Australia/Sydney");
            map.put("SST", "Pacific/Guadalcanal");
            map.put("NST", "Pacific/Auckland");
            return Collections.unmodifiableMap(map);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Stub implements Serializable {
        private static final long serialVersionUID = -6471952376487863581L;
        private transient String iID;

        private Object readResolve() throws ObjectStreamException {
            return DateTimeZone.forID(this.iID);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.writeUTF(this.iID);
        }

        public Stub(String str) {
            this.iID = str;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException {
            this.iID = objectInputStream.readUTF();
        }
    }

    public static DateTimeZone forOffsetHours(int i11) throws IllegalArgumentException {
        return forOffsetHoursMinutes(i11, 0);
    }

    public long convertLocalToUTC(long j11, boolean z11, long j12) {
        int offset = getOffset(j12);
        long j13 = j11 - offset;
        return getOffset(j13) == offset ? j13 : convertLocalToUTC(j11, z11);
    }

    public abstract boolean equals(Object obj);

    public final String getName(long j11) {
        return getName(j11, null);
    }

    public abstract String getNameKey(long j11);

    public abstract int getOffset(long j11);

    public final int getOffset(ReadableInstant readableInstant) {
        return readableInstant == null ? getOffset(DateTimeUtils.currentTimeMillis()) : getOffset(readableInstant.getMillis());
    }

    public final String getShortName(long j11) {
        return getShortName(j11, null);
    }

    public abstract int getStandardOffset(long j11);

    public abstract boolean isFixed();

    public abstract long nextTransition(long j11);

    public abstract long previousTransition(long j11);

    private static String convertToAsciiNumber(String str) {
        StringBuilder sb2 = new StringBuilder(str);
        for (int i11 = 0; i11 < sb2.length(); i11++) {
            int iDigit = Character.digit(sb2.charAt(i11), 10);
            if (iDigit >= 0) {
                sb2.setCharAt(i11, (char) (iDigit + 48));
            }
        }
        return sb2.toString();
    }

    private static DateTimeZone fixedOffsetZone(String str, int i11) {
        return i11 == 0 ? UTC : new FixedDateTimeZone(str, null, i11, i11);
    }

    @FromString
    public static DateTimeZone forID(String str) {
        if (str == null) {
            return getDefault();
        }
        if (str.equals(C41784a.f151568a)) {
            return UTC;
        }
        DateTimeZone zone = getProvider().getZone(str);
        if (zone != null) {
            return zone;
        }
        if (str.startsWith("+") || str.startsWith(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) {
            int offset = parseOffset(str);
            return ((long) offset) == 0 ? UTC : fixedOffsetZone(printOffset(offset), offset);
        }
        throw new IllegalArgumentException("The datetime zone id '" + str + "' is not recognised");
    }

    public static DateTimeZone forOffsetHoursMinutes(int i11, int i12) throws IllegalArgumentException {
        if (i11 == 0 && i12 == 0) {
            return UTC;
        }
        if (i11 < -23 || i11 > 23) {
            throw new IllegalArgumentException("Hours out of range: " + i11);
        }
        if (i12 < -59 || i12 > 59) {
            throw new IllegalArgumentException("Minutes out of range: " + i12);
        }
        if (i11 <= 0 || i12 >= 0) {
            int i13 = i11 * 60;
            try {
                return forOffsetMillis(FieldUtils.safeMultiply(i13 < 0 ? i13 - Math.abs(i12) : i13 + i12, 60000));
            } catch (ArithmeticException unused) {
                throw new IllegalArgumentException("Offset is too large");
            }
        }
        throw new IllegalArgumentException("Positive hours must not have negative minutes: " + i12);
    }

    public static DateTimeZone forTimeZone(TimeZone timeZone) throws ClassNotFoundException {
        char cCharAt;
        if (timeZone == null) {
            return getDefault();
        }
        String id2 = timeZone.getID();
        if (id2 == null) {
            throw new IllegalArgumentException("The TimeZone id must not be null");
        }
        if (id2.equals(C41784a.f151568a)) {
            return UTC;
        }
        String convertedId = getConvertedId(id2);
        Provider provider = getProvider();
        DateTimeZone zone = convertedId != null ? provider.getZone(convertedId) : null;
        if (zone == null) {
            zone = provider.getZone(id2);
        }
        if (zone != null) {
            return zone;
        }
        if (convertedId != null || (!id2.startsWith("GMT+") && !id2.startsWith("GMT-"))) {
            throw new IllegalArgumentException("The datetime zone id '" + id2 + "' is not recognised");
        }
        String strSubstring = id2.substring(3);
        if (strSubstring.length() > 2 && (cCharAt = strSubstring.charAt(1)) > '9' && Character.isDigit(cCharAt)) {
            strSubstring = convertToAsciiNumber(strSubstring);
        }
        int offset = parseOffset(strSubstring);
        return ((long) offset) == 0 ? UTC : fixedOffsetZone(printOffset(offset), offset);
    }

    private static String getConvertedId(String str) {
        return LazyInit.CONVERSION_MAP.get(str);
    }

    public static DateTimeZone getDefault() throws ClassNotFoundException {
        DateTimeZone dateTimeZoneForTimeZone = cDefault.get();
        if (dateTimeZoneForTimeZone != null) {
            return dateTimeZoneForTimeZone;
        }
        try {
            String property = System.getProperty("org.joda.time.DateTimeZone.Timezone");
            if (property != null) {
                dateTimeZoneForTimeZone = forID(property);
            }
        } catch (RuntimeException unused) {
        }
        if (dateTimeZoneForTimeZone == null) {
            try {
                dateTimeZoneForTimeZone = forTimeZone(TimeZone.getDefault());
            } catch (IllegalArgumentException unused2) {
            }
        }
        if (dateTimeZoneForTimeZone == null) {
            dateTimeZoneForTimeZone = UTC;
        }
        AtomicReference<DateTimeZone> atomicReference = cDefault;
        return !C0959k.m1530a(atomicReference, null, dateTimeZoneForTimeZone) ? atomicReference.get() : dateTimeZoneForTimeZone;
    }

    private static NameProvider getDefaultNameProvider() throws ClassNotFoundException {
        NameProvider nameProvider = null;
        try {
            String property = System.getProperty("org.joda.time.DateTimeZone.NameProvider");
            if (property != null) {
                try {
                    Class<?> cls = Class.forName(property, false, DateTimeZone.class.getClassLoader());
                    if (!NameProvider.class.isAssignableFrom(cls)) {
                        throw new IllegalArgumentException("System property referred to class that does not implement " + NameProvider.class);
                    }
                    nameProvider = (NameProvider) cls.asSubclass(NameProvider.class).getConstructor(null).newInstance(null);
                } catch (Exception e11) {
                    throw new RuntimeException(e11);
                }
            }
        } catch (SecurityException unused) {
        }
        return nameProvider == null ? new DefaultNameProvider() : nameProvider;
    }

    private static Provider getDefaultProvider() throws ClassNotFoundException {
        try {
            String property = System.getProperty("org.joda.time.DateTimeZone.Provider");
            if (property != null) {
                try {
                    Class<?> cls = Class.forName(property, false, DateTimeZone.class.getClassLoader());
                    if (Provider.class.isAssignableFrom(cls)) {
                        return validateProvider((Provider) cls.asSubclass(Provider.class).getConstructor(null).newInstance(null));
                    }
                    throw new IllegalArgumentException("System property referred to class that does not implement " + Provider.class);
                } catch (Exception e11) {
                    throw new RuntimeException(e11);
                }
            }
        } catch (SecurityException unused) {
        }
        try {
            String property2 = System.getProperty("org.joda.time.DateTimeZone.Folder");
            if (property2 != null) {
                try {
                    return validateProvider(new ZoneInfoProvider(new File(property2)));
                } catch (Exception e12) {
                    throw new RuntimeException(e12);
                }
            }
        } catch (SecurityException unused2) {
        }
        try {
            return validateProvider(new ZoneInfoProvider(DEFAULT_TZ_DATA_PATH));
        } catch (Exception e13) {
            e13.printStackTrace();
            return new UTCProvider();
        }
    }

    public static NameProvider getNameProvider() throws ClassNotFoundException {
        AtomicReference<NameProvider> atomicReference = cNameProvider;
        NameProvider defaultNameProvider = atomicReference.get();
        if (defaultNameProvider == null) {
            defaultNameProvider = getDefaultNameProvider();
            if (!C0959k.m1530a(atomicReference, null, defaultNameProvider)) {
                return atomicReference.get();
            }
        }
        return defaultNameProvider;
    }

    public static Provider getProvider() throws ClassNotFoundException {
        AtomicReference<Provider> atomicReference = cProvider;
        Provider defaultProvider = atomicReference.get();
        if (defaultProvider == null) {
            defaultProvider = getDefaultProvider();
            if (!C0959k.m1530a(atomicReference, null, defaultProvider)) {
                return atomicReference.get();
            }
        }
        return defaultProvider;
    }

    private static int parseOffset(String str) {
        return -((int) LazyInit.OFFSET_FORMATTER.parseMillis(str));
    }

    private static String printOffset(int i11) {
        StringBuffer stringBuffer = new StringBuffer();
        if (i11 >= 0) {
            stringBuffer.append('+');
        } else {
            stringBuffer.append('-');
            i11 = -i11;
        }
        int i12 = i11 / DateTimeConstants.MILLIS_PER_HOUR;
        FormatUtils.appendPaddedInteger(stringBuffer, i12, 2);
        int i13 = i11 - (i12 * DateTimeConstants.MILLIS_PER_HOUR);
        int i14 = i13 / 60000;
        stringBuffer.append(':');
        FormatUtils.appendPaddedInteger(stringBuffer, i14, 2);
        int i15 = i13 - (i14 * 60000);
        if (i15 == 0) {
            return stringBuffer.toString();
        }
        int i16 = i15 / 1000;
        stringBuffer.append(':');
        FormatUtils.appendPaddedInteger(stringBuffer, i16, 2);
        int i17 = i15 - (i16 * 1000);
        if (i17 == 0) {
            return stringBuffer.toString();
        }
        stringBuffer.append('.');
        FormatUtils.appendPaddedInteger(stringBuffer, i17, 3);
        return stringBuffer.toString();
    }

    @ToString
    public final String getID() {
        return this.iID;
    }

    public long getMillisKeepLocal(DateTimeZone dateTimeZone, long j11) {
        if (dateTimeZone == null) {
            dateTimeZone = getDefault();
        }
        DateTimeZone dateTimeZone2 = dateTimeZone;
        return dateTimeZone2 == this ? j11 : dateTimeZone2.convertLocalToUTC(convertUTCToLocal(j11), false, j11);
    }

    public String getName(long j11, Locale locale) throws ClassNotFoundException {
        if (locale == null) {
            locale = Locale.getDefault();
        }
        String nameKey = getNameKey(j11);
        if (nameKey == null) {
            return this.iID;
        }
        NameProvider nameProvider = getNameProvider();
        String name = nameProvider instanceof DefaultNameProvider ? ((DefaultNameProvider) nameProvider).getName(locale, this.iID, nameKey, isStandardOffset(j11)) : nameProvider.getName(locale, this.iID, nameKey);
        return name != null ? name : printOffset(getOffset(j11));
    }

    public String getShortName(long j11, Locale locale) throws ClassNotFoundException {
        if (locale == null) {
            locale = Locale.getDefault();
        }
        String nameKey = getNameKey(j11);
        if (nameKey == null) {
            return this.iID;
        }
        NameProvider nameProvider = getNameProvider();
        String shortName = nameProvider instanceof DefaultNameProvider ? ((DefaultNameProvider) nameProvider).getShortName(locale, this.iID, nameKey, isStandardOffset(j11)) : nameProvider.getShortName(locale, this.iID, nameKey);
        return shortName != null ? shortName : printOffset(getOffset(j11));
    }

    public TimeZone toTimeZone() {
        return TimeZone.getTimeZone(this.iID);
    }

    public Object writeReplace() throws ObjectStreamException {
        return new Stub(this.iID);
    }

    public DateTimeZone(String str) {
        if (str != null) {
            this.iID = str;
            return;
        }
        throw new IllegalArgumentException("Id must not be null");
    }

    public static DateTimeZone forOffsetMillis(int i11) {
        if (i11 >= -86399999 && i11 <= MAX_MILLIS) {
            return fixedOffsetZone(printOffset(i11), i11);
        }
        throw new IllegalArgumentException("Millis out of range: " + i11);
    }

    public static Set<String> getAvailableIDs() {
        return getProvider().getAvailableIDs();
    }

    public static void setDefault(DateTimeZone dateTimeZone) throws SecurityException {
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            securityManager.checkPermission(new JodaTimePermission("DateTimeZone.setDefault"));
        }
        if (dateTimeZone != null) {
            cDefault.set(dateTimeZone);
            return;
        }
        throw new IllegalArgumentException("The datetime zone must not be null");
    }

    public static void setNameProvider(NameProvider nameProvider) throws ClassNotFoundException, SecurityException {
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            securityManager.checkPermission(new JodaTimePermission("DateTimeZone.setNameProvider"));
        }
        if (nameProvider == null) {
            nameProvider = getDefaultNameProvider();
        }
        cNameProvider.set(nameProvider);
    }

    public static void setProvider(Provider provider) throws ClassNotFoundException, SecurityException {
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            securityManager.checkPermission(new JodaTimePermission("DateTimeZone.setProvider"));
        }
        if (provider == null) {
            provider = getDefaultProvider();
        } else {
            validateProvider(provider);
        }
        cProvider.set(provider);
    }

    private static Provider validateProvider(Provider provider) {
        Set<String> availableIDs = provider.getAvailableIDs();
        if (availableIDs != null && availableIDs.size() != 0) {
            if (availableIDs.contains(C41784a.f151568a)) {
                if (UTC.equals(provider.getZone(C41784a.f151568a))) {
                    return provider;
                }
                throw new IllegalArgumentException("Invalid UTC zone provided");
            }
            throw new IllegalArgumentException("The provider doesn't support UTC");
        }
        throw new IllegalArgumentException("The provider doesn't have any available ids");
    }

    public long adjustOffset(long j11, boolean z11) {
        long j12 = j11 - 10800000;
        long offset = getOffset(j12);
        long offset2 = getOffset(10800000 + j11);
        if (offset > offset2) {
            long j13 = offset - offset2;
            long jNextTransition = nextTransition(j12);
            long j14 = jNextTransition - j13;
            long j15 = jNextTransition + j13;
            if (j11 >= j14 && j11 < j15) {
                if (j11 - j14 >= j13) {
                    if (!z11) {
                        return j11 - j13;
                    }
                    return j11;
                }
                if (z11) {
                    return j11 + j13;
                }
                return j11;
            }
            return j11;
        }
        return j11;
    }

    public long convertUTCToLocal(long j11) {
        long offset = getOffset(j11);
        long j12 = j11 + offset;
        if ((j11 ^ j12) < 0 && (j11 ^ offset) >= 0) {
            throw new ArithmeticException("Adding time zone offset caused overflow");
        }
        return j12;
    }

    public int getOffsetFromLocal(long j11) {
        int offset = getOffset(j11);
        long j12 = j11 - offset;
        int offset2 = getOffset(j12);
        if (offset != offset2) {
            if (offset - offset2 < 0) {
                long jNextTransition = nextTransition(j12);
                long j13 = Long.MAX_VALUE;
                if (jNextTransition == j12) {
                    jNextTransition = Long.MAX_VALUE;
                }
                long j14 = j11 - offset2;
                long jNextTransition2 = nextTransition(j14);
                if (jNextTransition2 != j14) {
                    j13 = jNextTransition2;
                }
                if (jNextTransition != j13) {
                    return offset;
                }
            }
        } else if (offset >= 0) {
            long jPreviousTransition = previousTransition(j12);
            if (jPreviousTransition < j12) {
                int offset3 = getOffset(jPreviousTransition);
                if (j12 - jPreviousTransition <= offset3 - offset) {
                    return offset3;
                }
            }
        }
        return offset2;
    }

    public int hashCode() {
        return getID().hashCode() + 57;
    }

    public boolean isLocalDateTimeGap(LocalDateTime localDateTime) {
        if (isFixed()) {
            return false;
        }
        try {
            localDateTime.toDateTime(this);
            return false;
        } catch (IllegalInstantException unused) {
            return true;
        }
    }

    public boolean isStandardOffset(long j11) {
        if (getOffset(j11) == getStandardOffset(j11)) {
            return true;
        }
        return false;
    }

    public String toString() {
        return getID();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long convertLocalToUTC(long j11, boolean z11) {
        int offset = getOffset(j11);
        long j12 = j11 - offset;
        int offset2 = getOffset(j12);
        if (offset == offset2 || (!z11 && offset >= 0)) {
            offset = offset2;
        } else {
            long jNextTransition = nextTransition(j12);
            if (jNextTransition == j12) {
                jNextTransition = Long.MAX_VALUE;
            }
            long j13 = j11 - offset2;
            long jNextTransition2 = nextTransition(j13);
            if (jNextTransition != (jNextTransition2 != j13 ? jNextTransition2 : Long.MAX_VALUE)) {
                if (z11) {
                    throw new IllegalInstantException(j11, getID());
                }
            }
        }
        long j14 = offset;
        long j15 = j11 - j14;
        if ((j11 ^ j15) >= 0 || (j11 ^ j14) >= 0) {
            return j15;
        }
        throw new ArithmeticException("Subtracting time zone offset caused overflow");
    }
}
