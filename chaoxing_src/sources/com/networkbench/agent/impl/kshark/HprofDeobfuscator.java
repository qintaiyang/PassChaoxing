package com.networkbench.agent.impl.kshark;

import com.networkbench.agent.impl.kshark.HprofRecord;
import com.networkbench.agent.impl.kshark.StreamingHprofReader;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.C35384i0;
import kotlin.collections.C35421u1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.Ref;
import kotlin.p721io.C35493b;
import kotlin.text.C36670g0;
import org.jetbrains.annotations.NotNull;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class HprofDeobfuscator {
    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<List<HprofRecord>, Long> createDeobfuscatedClassDumpRecord(HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord classDumpRecord, ProguardMapping proguardMapping, Map<Long, String> map, Map<Long, Long> map2, long j11) {
        ArrayList arrayList = new ArrayList();
        List<HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord.FieldRecord> fields = classDumpRecord.getFields();
        ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(fields, 10));
        long j12 = j11;
        for (HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord.FieldRecord fieldRecord : fields) {
            String str = map.get(map2.get(Long.valueOf(classDumpRecord.getId())));
            if (str == null) {
                C35645f0.m144253L();
            }
            String str2 = str;
            String str3 = map.get(Long.valueOf(fieldRecord.getNameStringId()));
            if (str3 == null) {
                C35645f0.m144253L();
            }
            HprofRecord.StringRecord stringRecord = new HprofRecord.StringRecord(j12, proguardMapping.deobfuscateFieldName(str2, str3));
            arrayList.add(stringRecord);
            arrayList2.add(new HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord.FieldRecord(stringRecord.getId(), fieldRecord.getType()));
            j12 = 1 + j12;
        }
        List<HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord.StaticFieldRecord> staticFields = classDumpRecord.getStaticFields();
        ArrayList arrayList3 = new ArrayList(C35384i0.m142570d0(staticFields, 10));
        long j13 = j12;
        for (HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord.StaticFieldRecord staticFieldRecord : staticFields) {
            String str4 = map.get(map2.get(Long.valueOf(classDumpRecord.getId())));
            if (str4 == null) {
                C35645f0.m144253L();
            }
            String str5 = str4;
            String str6 = map.get(Long.valueOf(staticFieldRecord.getNameStringId()));
            if (str6 == null) {
                C35645f0.m144253L();
            }
            HprofRecord.StringRecord stringRecord2 = new HprofRecord.StringRecord(j13, proguardMapping.deobfuscateFieldName(str5, str6));
            arrayList.add(stringRecord2);
            arrayList3.add(new HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord.StaticFieldRecord(stringRecord2.getId(), staticFieldRecord.getType(), staticFieldRecord.getValue()));
            j13++;
        }
        long j14 = j13;
        arrayList.add(new HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord(classDumpRecord.getId(), classDumpRecord.getStackTraceSerialNumber(), classDumpRecord.getSuperclassId(), classDumpRecord.getClassLoaderId(), classDumpRecord.getSignersId(), classDumpRecord.getProtectionDomainId(), classDumpRecord.getInstanceSize(), arrayList3, arrayList2));
        return new Pair<>(arrayList, Long.valueOf(j14));
    }

    public static /* synthetic */ File deobfuscate$default(HprofDeobfuscator hprofDeobfuscator, ProguardMapping proguardMapping, File file, File file2, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            String parent = file.getParent();
            String name = file.getName();
            C35645f0.m144268h(name, "inputHprofFile.name");
            String strM149948z2 = C36670g0.m149948z2(name, ".hprof", "-deobfuscated.hprof", false, 4, null);
            if (C35645f0.m144267g(strM149948z2, file.getName())) {
                strM149948z2 = file.getName() + "-deobfuscated";
            }
            file2 = new File(parent, strM149948z2);
        }
        return hprofDeobfuscator.deobfuscate(proguardMapping, file, file2);
    }

    private final Triple<Map<Long, String>, Map<Long, Long>, Long> readHprofRecords(File file) {
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        final LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = 0L;
        StreamingRecordReaderAdapter.Companion.asStreamingRecordReader(StreamingHprofReader.Companion.readerFor$default(StreamingHprofReader.Companion, file, (HprofHeader) null, 2, (Object) null)).readRecords(C35421u1.m143431f(C35661n0.m144339d(HprofRecord.class)), new OnHprofRecordListener() { // from class: com.networkbench.agent.impl.kshark.HprofDeobfuscator.readHprofRecords.1
            @Override // com.networkbench.agent.impl.kshark.OnHprofRecordListener
            public final void onHprofRecord(long j11, @NotNull HprofRecord record) {
                long jM168388v;
                C35645f0.m144277q(record, "record");
                if (record instanceof HprofRecord.StringRecord) {
                    Ref.LongRef longRef2 = longRef;
                    HprofRecord.StringRecord stringRecord = (HprofRecord.StringRecord) record;
                    longRef2.element = C41577u.m168388v(longRef2.element, stringRecord.getId());
                    linkedHashMap.put(Long.valueOf(stringRecord.getId()), stringRecord.getString());
                    return;
                }
                if (record instanceof HprofRecord.LoadClassRecord) {
                    Ref.LongRef longRef3 = longRef;
                    HprofRecord.LoadClassRecord loadClassRecord = (HprofRecord.LoadClassRecord) record;
                    longRef3.element = C41577u.m168388v(longRef3.element, loadClassRecord.getId());
                    linkedHashMap2.put(Long.valueOf(loadClassRecord.getId()), Long.valueOf(loadClassRecord.getClassNameStringId()));
                    return;
                }
                if (record instanceof HprofRecord.StackFrameRecord) {
                    Ref.LongRef longRef4 = longRef;
                    longRef4.element = C41577u.m168388v(longRef4.element, ((HprofRecord.StackFrameRecord) record).getId());
                    return;
                }
                if (record instanceof HprofRecord.HeapDumpRecord.ObjectRecord) {
                    Ref.LongRef longRef5 = longRef;
                    if (record instanceof HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord) {
                        jM168388v = C41577u.m168388v(longRef5.element, ((HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord) record).getId());
                    } else if (record instanceof HprofRecord.HeapDumpRecord.ObjectRecord.InstanceDumpRecord) {
                        jM168388v = C41577u.m168388v(longRef5.element, ((HprofRecord.HeapDumpRecord.ObjectRecord.InstanceDumpRecord) record).getId());
                    } else if (record instanceof HprofRecord.HeapDumpRecord.ObjectRecord.ObjectArrayDumpRecord) {
                        jM168388v = C41577u.m168388v(longRef5.element, ((HprofRecord.HeapDumpRecord.ObjectRecord.ObjectArrayDumpRecord) record).getId());
                    } else {
                        if (!(record instanceof HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        jM168388v = C41577u.m168388v(longRef5.element, ((HprofRecord.HeapDumpRecord.ObjectRecord.PrimitiveArrayDumpRecord) record).getId());
                    }
                    longRef5.element = jM168388v;
                }
            }
        });
        return new Triple<>(linkedHashMap, linkedHashMap2, Long.valueOf(longRef.element));
    }

    private final File writeHprofRecords(File file, File file2, final ProguardMapping proguardMapping, final Map<Long, String> map, final Map<Long, Long> map2, long j11) {
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = j11;
        HprofHeader headerOf = HprofHeader.Companion.parseHeaderOf(file);
        final StreamingRecordReaderAdapter streamingRecordReaderAdapterAsStreamingRecordReader = StreamingRecordReaderAdapter.Companion.asStreamingRecordReader(StreamingHprofReader.Companion.readerFor(file, headerOf));
        final HprofWriter hprofWriterOpenWriterFor = HprofWriter.Companion.openWriterFor(file2, new HprofHeader(0L, headerOf.getVersion(), headerOf.getIdentifierByteSize(), 1, null));
        try {
            streamingRecordReaderAdapterAsStreamingRecordReader.readRecords(C35421u1.m143431f(C35661n0.m144339d(HprofRecord.class)), new OnHprofRecordListener() { // from class: com.networkbench.agent.impl.kshark.HprofDeobfuscator$writeHprofRecords$$inlined$use$lambda$1
                @Override // com.networkbench.agent.impl.kshark.OnHprofRecordListener
                public final void onHprofRecord(long j12, @NotNull HprofRecord record) throws IOException {
                    C35645f0.m144277q(record, "record");
                    if (record instanceof HprofRecord.HeapDumpEndRecord) {
                        return;
                    }
                    if (record instanceof HprofRecord.StringRecord) {
                        hprofWriterOpenWriterFor.write(this.createDeobfuscatedStringRecord((HprofRecord.StringRecord) record, proguardMapping, map));
                        return;
                    }
                    if (!(record instanceof HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord)) {
                        hprofWriterOpenWriterFor.write(record);
                        return;
                    }
                    Pair pairCreateDeobfuscatedClassDumpRecord = this.createDeobfuscatedClassDumpRecord((HprofRecord.HeapDumpRecord.ObjectRecord.ClassDumpRecord) record, proguardMapping, map, map2, longRef.element);
                    List list = (List) pairCreateDeobfuscatedClassDumpRecord.component1();
                    longRef.element = ((Number) pairCreateDeobfuscatedClassDumpRecord.component2()).longValue();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        hprofWriterOpenWriterFor.write((HprofRecord) it.next());
                    }
                }
            });
            C35493b.m143717a(hprofWriterOpenWriterFor, null);
            return file2;
        } finally {
        }
    }

    @NotNull
    public final File deobfuscate(@NotNull ProguardMapping proguardMapping, @NotNull File inputHprofFile, @NotNull File outputHprofFile) {
        C35645f0.m144277q(proguardMapping, "proguardMapping");
        C35645f0.m144277q(inputHprofFile, "inputHprofFile");
        C35645f0.m144277q(outputHprofFile, "outputHprofFile");
        Triple<Map<Long, String>, Map<Long, Long>, Long> hprofRecords = readHprofRecords(inputHprofFile);
        return writeHprofRecords(inputHprofFile, outputHprofFile, proguardMapping, hprofRecords.component1(), hprofRecords.component2(), hprofRecords.component3().longValue() + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HprofRecord.StringRecord createDeobfuscatedStringRecord(HprofRecord.StringRecord stringRecord, ProguardMapping proguardMapping, Map<Long, String> map) {
        String str = map.get(Long.valueOf(stringRecord.getId()));
        if (str == null) {
            C35645f0.m144253L();
        }
        return new HprofRecord.StringRecord(stringRecord.getId(), proguardMapping.deobfuscateClassName(str));
    }
}
