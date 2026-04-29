package org.joda.time.p831tz;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.joda.time.DateTimeUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class DefaultNameProvider implements NameProvider {
    private HashMap<Locale, Map<String, Map<String, Object>>> iByLocaleCache = createCache();
    private HashMap<Locale, Map<String, Map<Boolean, Object>>> iByLocaleCache2 = createCache();

    private synchronized String[] getNameSet(Locale locale, String str, String str2) {
        String[] strArr;
        String[] strArr2 = null;
        if (locale == null || str == null || str2 == null) {
            return null;
        }
        try {
            Map map = this.iByLocaleCache.get(locale);
            if (map == null) {
                HashMap<Locale, Map<String, Map<String, Object>>> map2 = this.iByLocaleCache;
                HashMap mapCreateCache = createCache();
                map2.put(locale, mapCreateCache);
                map = mapCreateCache;
            }
            Map mapCreateCache2 = (Map) map.get(str);
            if (mapCreateCache2 == null) {
                mapCreateCache2 = createCache();
                map.put(str, mapCreateCache2);
                String[][] zoneStrings = DateTimeUtils.getDateFormatSymbols(Locale.ENGLISH).getZoneStrings();
                int length = zoneStrings.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        strArr = null;
                        break;
                    }
                    strArr = zoneStrings[i11];
                    if (strArr != null && strArr.length >= 5 && str.equals(strArr[0])) {
                        break;
                    }
                    i11++;
                }
                String[][] zoneStrings2 = DateTimeUtils.getDateFormatSymbols(locale).getZoneStrings();
                int length2 = zoneStrings2.length;
                int i12 = 0;
                while (true) {
                    if (i12 < length2) {
                        String[] strArr3 = zoneStrings2[i12];
                        if (strArr3 != null && strArr3.length >= 5 && str.equals(strArr3[0])) {
                            strArr2 = strArr3;
                            break;
                        }
                        i12++;
                    } else {
                        break;
                    }
                }
                if (strArr != null && strArr2 != null) {
                    mapCreateCache2.put(strArr[2], new String[]{strArr2[2], strArr2[1]});
                    if (strArr[2].equals(strArr[4])) {
                        mapCreateCache2.put(strArr[4] + "-Summer", new String[]{strArr2[4], strArr2[3]});
                    } else {
                        mapCreateCache2.put(strArr[4], new String[]{strArr2[4], strArr2[3]});
                    }
                }
            }
            return (String[]) mapCreateCache2.get(str2);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // org.joda.time.p831tz.NameProvider
    public String getName(Locale locale, String str, String str2) {
        String[] nameSet = getNameSet(locale, str, str2);
        if (nameSet == null) {
            return null;
        }
        return nameSet[1];
    }

    @Override // org.joda.time.p831tz.NameProvider
    public String getShortName(Locale locale, String str, String str2) {
        String[] nameSet = getNameSet(locale, str, str2);
        if (nameSet == null) {
            return null;
        }
        return nameSet[0];
    }

    private HashMap createCache() {
        return new HashMap(7);
    }

    public String getName(Locale locale, String str, String str2, boolean z11) {
        String[] nameSet = getNameSet(locale, str, str2, z11);
        if (nameSet == null) {
            return null;
        }
        return nameSet[1];
    }

    public String getShortName(Locale locale, String str, String str2, boolean z11) {
        String[] nameSet = getNameSet(locale, str, str2, z11);
        if (nameSet == null) {
            return null;
        }
        return nameSet[0];
    }

    private synchronized String[] getNameSet(Locale locale, String str, String str2, boolean z11) {
        String[] strArr;
        String[] strArr2 = null;
        if (locale == null || str == null || str2 == null) {
            return null;
        }
        try {
            if (str.startsWith("Etc/")) {
                str = str.substring(4);
            }
            Map<String, Map<Boolean, Object>> map = this.iByLocaleCache2.get(locale);
            if (map == null) {
                HashMap<Locale, Map<String, Map<Boolean, Object>>> map2 = this.iByLocaleCache2;
                HashMap mapCreateCache = createCache();
                map2.put(locale, mapCreateCache);
                map = mapCreateCache;
            }
            Map<Boolean, Object> mapCreateCache2 = map.get(str);
            if (mapCreateCache2 == null) {
                mapCreateCache2 = createCache();
                map.put(str, mapCreateCache2);
                String[][] zoneStrings = DateTimeUtils.getDateFormatSymbols(Locale.ENGLISH).getZoneStrings();
                int length = zoneStrings.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        strArr = null;
                        break;
                    }
                    strArr = zoneStrings[i11];
                    if (strArr != null && strArr.length >= 5 && str.equals(strArr[0])) {
                        break;
                    }
                    i11++;
                }
                String[][] zoneStrings2 = DateTimeUtils.getDateFormatSymbols(locale).getZoneStrings();
                int length2 = zoneStrings2.length;
                int i12 = 0;
                while (true) {
                    if (i12 < length2) {
                        String[] strArr3 = zoneStrings2[i12];
                        if (strArr3 != null && strArr3.length >= 5 && str.equals(strArr3[0])) {
                            strArr2 = strArr3;
                            break;
                        }
                        i12++;
                    } else {
                        break;
                    }
                }
                if (strArr != null && strArr2 != null) {
                    mapCreateCache2.put(Boolean.TRUE, new String[]{strArr2[2], strArr2[1]});
                    mapCreateCache2.put(Boolean.FALSE, new String[]{strArr2[4], strArr2[3]});
                }
            }
            return (String[]) mapCreateCache2.get(Boolean.valueOf(z11));
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
