package org.threeten.p836bp.zone;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StreamCorruptedException;
import java.net.URL;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.NavigableMap;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicReferenceArray;
import org.threeten.p836bp.jdk8.Jdk8Methods;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class TzdbZoneRulesProvider extends ZoneRulesProvider {
    private List<String> regionIds;
    private final ConcurrentNavigableMap<String, Version> versions = new ConcurrentSkipListMap();
    private Set<String> loadedUrls = new CopyOnWriteArraySet();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Version {
        private final String[] regionArray;
        private final AtomicReferenceArray<Object> ruleData;
        private final short[] ruleIndices;
        private final String versionId;

        public ZoneRules createRule(short s11) throws Exception {
            Object obj = this.ruleData.get(s11);
            if (obj instanceof byte[]) {
                obj = Ser.read(new DataInputStream(new ByteArrayInputStream((byte[]) obj)));
                this.ruleData.set(s11, obj);
            }
            return (ZoneRules) obj;
        }

        public ZoneRules getRules(String str) {
            int iBinarySearch = Arrays.binarySearch(this.regionArray, str);
            if (iBinarySearch < 0) {
                return null;
            }
            try {
                return createRule(this.ruleIndices[iBinarySearch]);
            } catch (Exception e11) {
                throw new ZoneRulesException("Invalid binary time-zone data: TZDB:" + str + ", version: " + this.versionId, e11);
            }
        }

        public String toString() {
            return this.versionId;
        }

        public Version(String str, String[] strArr, short[] sArr, AtomicReferenceArray<Object> atomicReferenceArray) {
            this.ruleData = atomicReferenceArray;
            this.versionId = str;
            this.regionArray = strArr;
            this.ruleIndices = sArr;
        }
    }

    public TzdbZoneRulesProvider() {
        if (!load(ZoneRulesProvider.class.getClassLoader())) {
            throw new ZoneRulesException("No time-zone rules found for 'TZDB'");
        }
    }

    private boolean load(ClassLoader classLoader) throws IOException {
        URL url = null;
        try {
            Enumeration<URL> resources = classLoader.getResources("org/threeten/bp/TZDB.dat");
            boolean zLoad = false;
            while (resources.hasMoreElements()) {
                URL urlNextElement = resources.nextElement();
                try {
                    zLoad |= load(urlNextElement);
                    url = urlNextElement;
                } catch (Exception e11) {
                    e = e11;
                    url = urlNextElement;
                    throw new ZoneRulesException("Unable to load TZDB time-zone rules: " + url, e);
                }
            }
            return zLoad;
        } catch (Exception e12) {
            e = e12;
        }
    }

    private Iterable<Version> loadData(InputStream inputStream) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        if (dataInputStream.readByte() != 1) {
            throw new StreamCorruptedException("File format not recognised");
        }
        if (!"TZDB".equals(dataInputStream.readUTF())) {
            throw new StreamCorruptedException("File format not recognised");
        }
        int i11 = dataInputStream.readShort();
        String[] strArr = new String[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            strArr[i12] = dataInputStream.readUTF();
        }
        int i13 = dataInputStream.readShort();
        String[] strArr2 = new String[i13];
        for (int i14 = 0; i14 < i13; i14++) {
            strArr2[i14] = dataInputStream.readUTF();
        }
        this.regionIds = Arrays.asList(strArr2);
        int i15 = dataInputStream.readShort();
        Object[] objArr = new Object[i15];
        for (int i16 = 0; i16 < i15; i16++) {
            byte[] bArr = new byte[dataInputStream.readShort()];
            dataInputStream.readFully(bArr);
            objArr[i16] = bArr;
        }
        AtomicReferenceArray atomicReferenceArray = new AtomicReferenceArray(objArr);
        HashSet hashSet = new HashSet(i11);
        for (int i17 = 0; i17 < i11; i17++) {
            int i18 = dataInputStream.readShort();
            String[] strArr3 = new String[i18];
            short[] sArr = new short[i18];
            for (int i19 = 0; i19 < i18; i19++) {
                strArr3[i19] = strArr2[dataInputStream.readShort()];
                sArr[i19] = dataInputStream.readShort();
            }
            hashSet.add(new Version(strArr[i17], strArr3, sArr, atomicReferenceArray));
        }
        return hashSet;
    }

    @Override // org.threeten.p836bp.zone.ZoneRulesProvider
    public ZoneRules provideRules(String str, boolean z11) {
        Jdk8Methods.requireNonNull(str, "zoneId");
        ZoneRules rules = this.versions.lastEntry().getValue().getRules(str);
        if (rules != null) {
            return rules;
        }
        throw new ZoneRulesException("Unknown time-zone ID: " + str);
    }

    @Override // org.threeten.p836bp.zone.ZoneRulesProvider
    public NavigableMap<String, ZoneRules> provideVersions(String str) {
        TreeMap treeMap = new TreeMap();
        for (Version version : this.versions.values()) {
            ZoneRules rules = version.getRules(str);
            if (rules != null) {
                treeMap.put(version.versionId, rules);
            }
        }
        return treeMap;
    }

    @Override // org.threeten.p836bp.zone.ZoneRulesProvider
    public Set<String> provideZoneIds() {
        return new HashSet(this.regionIds);
    }

    public String toString() {
        return "TZDB";
    }

    public TzdbZoneRulesProvider(URL url) {
        try {
            if (load(url)) {
                return;
            }
            throw new ZoneRulesException("No time-zone rules found: " + url);
        } catch (Exception e11) {
            throw new ZoneRulesException("Unable to load TZDB time-zone rules: " + url, e11);
        }
    }

    private boolean load(URL url) throws Throwable {
        InputStream inputStreamOpenStream;
        if (!this.loadedUrls.add(url.toExternalForm())) {
            return false;
        }
        try {
            inputStreamOpenStream = url.openStream();
            try {
                boolean zLoad = load(inputStreamOpenStream);
                if (inputStreamOpenStream != null) {
                    inputStreamOpenStream.close();
                }
                return zLoad;
            } catch (Throwable th2) {
                th = th2;
                if (inputStreamOpenStream != null) {
                    inputStreamOpenStream.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            inputStreamOpenStream = null;
        }
    }

    private boolean load(InputStream inputStream) throws IOException {
        boolean z11 = false;
        for (Version version : loadData(inputStream)) {
            Version versionPutIfAbsent = this.versions.putIfAbsent(version.versionId, version);
            if (versionPutIfAbsent != null && !versionPutIfAbsent.versionId.equals(version.versionId)) {
                throw new ZoneRulesException("Data already loaded for TZDB time-zone rules version: " + version.versionId);
            }
            z11 = true;
        }
        return z11;
    }

    public TzdbZoneRulesProvider(InputStream inputStream) {
        try {
            load(inputStream);
        } catch (Exception e11) {
            throw new ZoneRulesException("Unable to load TZDB time-zone rules", e11);
        }
    }
}
