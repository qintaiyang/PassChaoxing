package okhttp3.internal.cache;

import com.bumptech.glide.disklrucache.C5406b;
import io.noties.markwon.ext.latex.C34207e;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.C35487h2;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.p721io.C35493b;
import kotlin.text.C36670g0;
import kotlin.text.C36680l0;
import kotlin.text.C36700v0;
import kotlin.text.Regex;
import okhttp3.internal.Util;
import okhttp3.internal.cache.DiskLruCache;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.p818io.FileSystem;
import okhttp3.internal.platform.Platform;
import okio.AbstractC38244v;
import okio.BufferedSource;
import okio.C38239s0;
import okio.InterfaceC38192e1;
import okio.InterfaceC38198g1;
import okio.InterfaceC38226m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import p50.InterfaceC38926k;
import q50.InterfaceC39210l;
import r50.InterfaceC39455d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDiskLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiskLruCache.kt\nokhttp3/internal/cache/DiskLruCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Util.kt\nokhttp3/internal/Util\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,1065:1\n1#2:1066\n608#3,4:1067\n37#4,2:1071\n37#4,2:1073\n*S KotlinDebug\n*F\n+ 1 DiskLruCache.kt\nokhttp3/internal/cache/DiskLruCache\n*L\n215#1:1067,4\n672#1:1071,2\n721#1:1073,2\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class DiskLruCache implements Closeable, Flushable {
    private final int appVersion;
    private boolean civilizedFileSystem;

    @NotNull
    private final TaskQueue cleanupQueue;

    @NotNull
    private final DiskLruCache$cleanupTask$1 cleanupTask;
    private boolean closed;

    @NotNull
    private final File directory;

    @NotNull
    private final FileSystem fileSystem;
    private boolean hasJournalErrors;
    private boolean initialized;

    @NotNull
    private final File journalFile;

    @NotNull
    private final File journalFileBackup;

    @NotNull
    private final File journalFileTmp;

    @Nullable
    private InterfaceC38226m journalWriter;

    @NotNull
    private final LinkedHashMap<String, Entry> lruEntries;
    private long maxSize;
    private boolean mostRecentRebuildFailed;
    private boolean mostRecentTrimFailed;
    private long nextSequenceNumber;
    private int redundantOpCount;
    private long size;
    private final int valueCount;

    @NotNull
    public static final Companion Companion = new Companion(null);

    @InterfaceC38922g
    @NotNull
    public static final String JOURNAL_FILE = C5406b.f15673o;

    @InterfaceC38922g
    @NotNull
    public static final String JOURNAL_FILE_TEMP = C5406b.f15674p;

    @InterfaceC38922g
    @NotNull
    public static final String JOURNAL_FILE_BACKUP = C5406b.f15675q;

    @InterfaceC38922g
    @NotNull
    public static final String MAGIC = C5406b.f15676r;

    @InterfaceC38922g
    @NotNull
    public static final String VERSION_1 = "1";

    @InterfaceC38922g
    public static final long ANY_SEQUENCE_NUMBER = -1;

    @InterfaceC38922g
    @NotNull
    public static final Regex LEGAL_KEY_PATTERN = new Regex("[a-z0-9_-]{1,120}");

    @InterfaceC38922g
    @NotNull
    public static final String CLEAN = C5406b.f15679u;

    @InterfaceC38922g
    @NotNull
    public static final String DIRTY = C5406b.f15680v;

    @InterfaceC38922g
    @NotNull
    public static final String REMOVE = C5406b.f15681w;

    @InterfaceC38922g
    @NotNull
    public static final String READ = C5406b.f15682x;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public final class Editor {
        private boolean done;

        @NotNull
        private final Entry entry;
        final /* synthetic */ DiskLruCache this$0;

        @Nullable
        private final boolean[] written;

        public Editor(@NotNull DiskLruCache diskLruCache, Entry entry) {
            C35645f0.m144276p(entry, "entry");
            this.this$0 = diskLruCache;
            this.entry = entry;
            this.written = entry.getReadable$okhttp() ? null : new boolean[diskLruCache.getValueCount$okhttp()];
        }

        public final void abort() throws IOException {
            DiskLruCache diskLruCache = this.this$0;
            synchronized (diskLruCache) {
                try {
                    if (this.done) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (C35645f0.m144267g(this.entry.getCurrentEditor$okhttp(), this)) {
                        diskLruCache.completeEdit$okhttp(this, false);
                    }
                    this.done = true;
                    C35487h2 c35487h2 = C35487h2.f133515a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final void commit() throws IOException {
            DiskLruCache diskLruCache = this.this$0;
            synchronized (diskLruCache) {
                try {
                    if (this.done) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (C35645f0.m144267g(this.entry.getCurrentEditor$okhttp(), this)) {
                        diskLruCache.completeEdit$okhttp(this, true);
                    }
                    this.done = true;
                    C35487h2 c35487h2 = C35487h2.f133515a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final void detach$okhttp() throws IOException {
            if (C35645f0.m144267g(this.entry.getCurrentEditor$okhttp(), this)) {
                if (this.this$0.civilizedFileSystem) {
                    this.this$0.completeEdit$okhttp(this, false);
                } else {
                    this.entry.setZombie$okhttp(true);
                }
            }
        }

        @NotNull
        public final Entry getEntry$okhttp() {
            return this.entry;
        }

        @Nullable
        public final boolean[] getWritten$okhttp() {
            return this.written;
        }

        @NotNull
        public final InterfaceC38192e1 newSink(int i11) {
            final DiskLruCache diskLruCache = this.this$0;
            synchronized (diskLruCache) {
                if (this.done) {
                    throw new IllegalStateException("Check failed.");
                }
                if (!C35645f0.m144267g(this.entry.getCurrentEditor$okhttp(), this)) {
                    return C38239s0.m157768c();
                }
                if (!this.entry.getReadable$okhttp()) {
                    boolean[] zArr = this.written;
                    C35645f0.m144273m(zArr);
                    zArr[i11] = true;
                }
                try {
                    return new FaultHidingSink(diskLruCache.getFileSystem$okhttp().sink(this.entry.getDirtyFiles$okhttp().get(i11)), new InterfaceC39210l<IOException, C35487h2>() { // from class: okhttp3.internal.cache.DiskLruCache$Editor$newSink$1$1
                        @Override // q50.InterfaceC39210l
                        public /* bridge */ /* synthetic */ C35487h2 invoke(IOException iOException) {
                            invoke2(iOException);
                            return C35487h2.f133515a;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull IOException it) {
                            C35645f0.m144276p(it, "it");
                            DiskLruCache diskLruCache2 = diskLruCache;
                            DiskLruCache.Editor editor = this;
                            synchronized (diskLruCache2) {
                                editor.detach$okhttp();
                                C35487h2 c35487h2 = C35487h2.f133515a;
                            }
                        }
                    });
                } catch (FileNotFoundException unused) {
                    return C38239s0.m157768c();
                }
            }
        }

        @Nullable
        public final InterfaceC38198g1 newSource(int i11) {
            DiskLruCache diskLruCache = this.this$0;
            synchronized (diskLruCache) {
                if (this.done) {
                    throw new IllegalStateException("Check failed.");
                }
                InterfaceC38198g1 interfaceC38198g1Source = null;
                if (!this.entry.getReadable$okhttp() || !C35645f0.m144267g(this.entry.getCurrentEditor$okhttp(), this) || this.entry.getZombie$okhttp()) {
                    return null;
                }
                try {
                    interfaceC38198g1Source = diskLruCache.getFileSystem$okhttp().source(this.entry.getCleanFiles$okhttp().get(i11));
                } catch (FileNotFoundException unused) {
                }
                return interfaceC38198g1Source;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nDiskLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiskLruCache.kt\nokhttp3/internal/cache/DiskLruCache$Entry\n+ 2 Util.kt\nokhttp3/internal/Util\n*L\n1#1,1065:1\n608#2,4:1066\n*S KotlinDebug\n*F\n+ 1 DiskLruCache.kt\nokhttp3/internal/cache/DiskLruCache$Entry\n*L\n1001#1:1066,4\n*E\n"})
    public final class Entry {

        @NotNull
        private final List<File> cleanFiles;

        @Nullable
        private Editor currentEditor;

        @NotNull
        private final List<File> dirtyFiles;

        @NotNull
        private final String key;

        @NotNull
        private final long[] lengths;
        private int lockingSourceCount;
        private boolean readable;
        private long sequenceNumber;
        final /* synthetic */ DiskLruCache this$0;
        private boolean zombie;

        public Entry(@NotNull DiskLruCache diskLruCache, String key) {
            C35645f0.m144276p(key, "key");
            this.this$0 = diskLruCache;
            this.key = key;
            this.lengths = new long[diskLruCache.getValueCount$okhttp()];
            this.cleanFiles = new ArrayList();
            this.dirtyFiles = new ArrayList();
            StringBuilder sb2 = new StringBuilder(key);
            sb2.append('.');
            int length = sb2.length();
            int valueCount$okhttp = diskLruCache.getValueCount$okhttp();
            for (int i11 = 0; i11 < valueCount$okhttp; i11++) {
                sb2.append(i11);
                this.cleanFiles.add(new File(this.this$0.getDirectory(), sb2.toString()));
                sb2.append(".tmp");
                this.dirtyFiles.add(new File(this.this$0.getDirectory(), sb2.toString()));
                sb2.setLength(length);
            }
        }

        private final Void invalidLengths(List<String> list) throws IOException {
            throw new IOException("unexpected journal line: " + list);
        }

        private final InterfaceC38198g1 newSource(int i11) throws FileNotFoundException {
            final InterfaceC38198g1 interfaceC38198g1Source = this.this$0.getFileSystem$okhttp().source(this.cleanFiles.get(i11));
            if (this.this$0.civilizedFileSystem) {
                return interfaceC38198g1Source;
            }
            this.lockingSourceCount++;
            final DiskLruCache diskLruCache = this.this$0;
            return new AbstractC38244v(interfaceC38198g1Source) { // from class: okhttp3.internal.cache.DiskLruCache$Entry$newSource$1
                private boolean closed;

                @Override // okio.AbstractC38244v, okio.InterfaceC38198g1, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    super.close();
                    if (!this.closed) {
                        this.closed = true;
                        DiskLruCache diskLruCache2 = diskLruCache;
                        DiskLruCache.Entry entry = this;
                        synchronized (diskLruCache2) {
                            try {
                                entry.setLockingSourceCount$okhttp(entry.getLockingSourceCount$okhttp() - 1);
                                if (entry.getLockingSourceCount$okhttp() == 0 && entry.getZombie$okhttp()) {
                                    diskLruCache2.removeEntry$okhttp(entry);
                                }
                                C35487h2 c35487h2 = C35487h2.f133515a;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                }
            };
        }

        @NotNull
        public final List<File> getCleanFiles$okhttp() {
            return this.cleanFiles;
        }

        @Nullable
        public final Editor getCurrentEditor$okhttp() {
            return this.currentEditor;
        }

        @NotNull
        public final List<File> getDirtyFiles$okhttp() {
            return this.dirtyFiles;
        }

        @NotNull
        public final String getKey$okhttp() {
            return this.key;
        }

        @NotNull
        public final long[] getLengths$okhttp() {
            return this.lengths;
        }

        public final int getLockingSourceCount$okhttp() {
            return this.lockingSourceCount;
        }

        public final boolean getReadable$okhttp() {
            return this.readable;
        }

        public final long getSequenceNumber$okhttp() {
            return this.sequenceNumber;
        }

        public final boolean getZombie$okhttp() {
            return this.zombie;
        }

        public final void setCurrentEditor$okhttp(@Nullable Editor editor) {
            this.currentEditor = editor;
        }

        public final void setLengths$okhttp(@NotNull List<String> strings) throws IOException {
            C35645f0.m144276p(strings, "strings");
            if (strings.size() != this.this$0.getValueCount$okhttp()) {
                invalidLengths(strings);
                throw new KotlinNothingValueException();
            }
            try {
                int size = strings.size();
                for (int i11 = 0; i11 < size; i11++) {
                    this.lengths[i11] = Long.parseLong(strings.get(i11));
                }
            } catch (NumberFormatException unused) {
                invalidLengths(strings);
                throw new KotlinNothingValueException();
            }
        }

        public final void setLockingSourceCount$okhttp(int i11) {
            this.lockingSourceCount = i11;
        }

        public final void setReadable$okhttp(boolean z11) {
            this.readable = z11;
        }

        public final void setSequenceNumber$okhttp(long j11) {
            this.sequenceNumber = j11;
        }

        public final void setZombie$okhttp(boolean z11) {
            this.zombie = z11;
        }

        @Nullable
        public final Snapshot snapshot$okhttp() throws IOException {
            DiskLruCache diskLruCache = this.this$0;
            if (Util.assertionsEnabled && !Thread.holdsLock(diskLruCache)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + diskLruCache);
            }
            if (!this.readable) {
                return null;
            }
            if (!this.this$0.civilizedFileSystem && (this.currentEditor != null || this.zombie)) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            long[] jArr = (long[]) this.lengths.clone();
            try {
                int valueCount$okhttp = this.this$0.getValueCount$okhttp();
                for (int i11 = 0; i11 < valueCount$okhttp; i11++) {
                    arrayList.add(newSource(i11));
                }
                return new Snapshot(this.this$0, this.key, this.sequenceNumber, arrayList, jArr);
            } catch (FileNotFoundException unused) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Util.closeQuietly((InterfaceC38198g1) it.next());
                }
                try {
                    this.this$0.removeEntry$okhttp(this);
                } catch (IOException unused2) {
                }
                return null;
            }
        }

        public final void writeLengths$okhttp(@NotNull InterfaceC38226m writer) throws IOException {
            C35645f0.m144276p(writer, "writer");
            for (long j11 : this.lengths) {
                writer.writeByte(32).mo157246w(j11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public final class Snapshot implements Closeable {

        @NotNull
        private final String key;

        @NotNull
        private final long[] lengths;
        private final long sequenceNumber;

        @NotNull
        private final List<InterfaceC38198g1> sources;
        final /* synthetic */ DiskLruCache this$0;

        /* JADX WARN: Multi-variable type inference failed */
        public Snapshot(@NotNull DiskLruCache diskLruCache, String key, @NotNull long j11, @NotNull List<? extends InterfaceC38198g1> sources, long[] lengths) {
            C35645f0.m144276p(key, "key");
            C35645f0.m144276p(sources, "sources");
            C35645f0.m144276p(lengths, "lengths");
            this.this$0 = diskLruCache;
            this.key = key;
            this.sequenceNumber = j11;
            this.sources = sources;
            this.lengths = lengths;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            Iterator<InterfaceC38198g1> it = this.sources.iterator();
            while (it.hasNext()) {
                Util.closeQuietly(it.next());
            }
        }

        @Nullable
        public final Editor edit() throws IOException {
            return this.this$0.edit(this.key, this.sequenceNumber);
        }

        public final long getLength(int i11) {
            return this.lengths[i11];
        }

        @NotNull
        public final InterfaceC38198g1 getSource(int i11) {
            return this.sources.get(i11);
        }

        @NotNull
        public final String key() {
            return this.key;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nDiskLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiskLruCache.kt\nokhttp3/internal/cache/DiskLruCache$snapshots$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1065:1\n1#2:1066\n*E\n"})
    /* renamed from: okhttp3.internal.cache.DiskLruCache$snapshots$1 */
    public static final class C381611 implements Iterator<Snapshot>, InterfaceC39455d {

        @NotNull
        private final Iterator<Entry> delegate;

        @Nullable
        private Snapshot nextSnapshot;

        @Nullable
        private Snapshot removeSnapshot;

        public C381611() {
            Iterator<Entry> it = new ArrayList(DiskLruCache.this.getLruEntries$okhttp().values()).iterator();
            C35645f0.m144275o(it, "ArrayList(lruEntries.values).iterator()");
            this.delegate = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            Snapshot snapshotSnapshot$okhttp;
            if (this.nextSnapshot != null) {
                return true;
            }
            DiskLruCache diskLruCache = DiskLruCache.this;
            synchronized (diskLruCache) {
                if (diskLruCache.getClosed$okhttp()) {
                    return false;
                }
                while (this.delegate.hasNext()) {
                    Entry next = this.delegate.next();
                    if (next != null && (snapshotSnapshot$okhttp = next.snapshot$okhttp()) != null) {
                        this.nextSnapshot = snapshotSnapshot$okhttp;
                        return true;
                    }
                }
                C35487h2 c35487h2 = C35487h2.f133515a;
                return false;
            }
        }

        @Override // java.util.Iterator
        @NotNull
        public Snapshot next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Snapshot snapshot = this.nextSnapshot;
            this.removeSnapshot = snapshot;
            this.nextSnapshot = null;
            C35645f0.m144273m(snapshot);
            return snapshot;
        }

        @Override // java.util.Iterator
        public void remove() {
            Snapshot snapshot = this.removeSnapshot;
            if (snapshot == null) {
                throw new IllegalStateException("remove() before next()");
            }
            try {
                DiskLruCache.this.remove(snapshot.key());
            } catch (IOException unused) {
            } finally {
                this.removeSnapshot = null;
            }
        }
    }

    private final synchronized void checkNotClosed() {
        if (this.closed) {
            throw new IllegalStateException("cache is closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        Editor currentEditor$okhttp;
        try {
            if (this.initialized && !this.closed) {
                Collection<Entry> collectionValues = this.lruEntries.values();
                C35645f0.m144275o(collectionValues, "lruEntries.values");
                for (Entry entry : (Entry[]) collectionValues.toArray(new Entry[0])) {
                    if (entry.getCurrentEditor$okhttp() != null && (currentEditor$okhttp = entry.getCurrentEditor$okhttp()) != null) {
                        currentEditor$okhttp.detach$okhttp();
                    }
                }
                trimToSize();
                InterfaceC38226m interfaceC38226m = this.journalWriter;
                C35645f0.m144273m(interfaceC38226m);
                interfaceC38226m.close();
                this.journalWriter = null;
                this.closed = true;
                return;
            }
            this.closed = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void completeEdit$okhttp(@NotNull Editor editor, boolean z11) throws IOException {
        C35645f0.m144276p(editor, "editor");
        Entry entry$okhttp = editor.getEntry$okhttp();
        if (!C35645f0.m144267g(entry$okhttp.getCurrentEditor$okhttp(), editor)) {
            throw new IllegalStateException("Check failed.");
        }
        if (z11 && !entry$okhttp.getReadable$okhttp()) {
            int i11 = this.valueCount;
            for (int i12 = 0; i12 < i11; i12++) {
                boolean[] written$okhttp = editor.getWritten$okhttp();
                C35645f0.m144273m(written$okhttp);
                if (!written$okhttp[i12]) {
                    editor.abort();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i12);
                }
                if (!this.fileSystem.exists(entry$okhttp.getDirtyFiles$okhttp().get(i12))) {
                    editor.abort();
                    return;
                }
            }
        }
        int i13 = this.valueCount;
        for (int i14 = 0; i14 < i13; i14++) {
            File file = entry$okhttp.getDirtyFiles$okhttp().get(i14);
            if (!z11 || entry$okhttp.getZombie$okhttp()) {
                this.fileSystem.delete(file);
            } else if (this.fileSystem.exists(file)) {
                File file2 = entry$okhttp.getCleanFiles$okhttp().get(i14);
                this.fileSystem.rename(file, file2);
                long j11 = entry$okhttp.getLengths$okhttp()[i14];
                long size = this.fileSystem.size(file2);
                entry$okhttp.getLengths$okhttp()[i14] = size;
                this.size = (this.size - j11) + size;
            }
        }
        entry$okhttp.setCurrentEditor$okhttp(null);
        if (entry$okhttp.getZombie$okhttp()) {
            removeEntry$okhttp(entry$okhttp);
            return;
        }
        this.redundantOpCount++;
        InterfaceC38226m interfaceC38226m = this.journalWriter;
        C35645f0.m144273m(interfaceC38226m);
        if (entry$okhttp.getReadable$okhttp() || z11) {
            entry$okhttp.setReadable$okhttp(true);
            interfaceC38226m.mo157238V(CLEAN).writeByte(32);
            interfaceC38226m.mo157238V(entry$okhttp.getKey$okhttp());
            entry$okhttp.writeLengths$okhttp(interfaceC38226m);
            interfaceC38226m.writeByte(10);
            if (z11) {
                long j12 = this.nextSequenceNumber;
                this.nextSequenceNumber = 1 + j12;
                entry$okhttp.setSequenceNumber$okhttp(j12);
            }
        } else {
            this.lruEntries.remove(entry$okhttp.getKey$okhttp());
            interfaceC38226m.mo157238V(REMOVE).writeByte(32);
            interfaceC38226m.mo157238V(entry$okhttp.getKey$okhttp());
            interfaceC38226m.writeByte(10);
        }
        interfaceC38226m.flush();
        if (this.size > this.maxSize || journalRebuildRequired()) {
            TaskQueue.schedule$default(this.cleanupQueue, this.cleanupTask, 0L, 2, null);
        }
    }

    @InterfaceC38926k
    @Nullable
    public final Editor edit(@NotNull String key) throws IOException {
        C35645f0.m144276p(key, "key");
        return edit$default(this, key, 0L, 2, null);
    }

    public final synchronized void evictAll() throws IOException {
        try {
            initialize();
            Collection<Entry> collectionValues = this.lruEntries.values();
            C35645f0.m144275o(collectionValues, "lruEntries.values");
            for (Entry entry : (Entry[]) collectionValues.toArray(new Entry[0])) {
                C35645f0.m144275o(entry, "entry");
                removeEntry$okhttp(entry);
            }
            this.mostRecentTrimFailed = false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.io.Flushable
    public synchronized void flush() throws IOException {
        if (this.initialized) {
            checkNotClosed();
            trimToSize();
            InterfaceC38226m interfaceC38226m = this.journalWriter;
            C35645f0.m144273m(interfaceC38226m);
            interfaceC38226m.flush();
        }
    }

    @Nullable
    public final synchronized Snapshot get(@NotNull String key) throws IOException {
        C35645f0.m144276p(key, "key");
        initialize();
        checkNotClosed();
        validateKey(key);
        Entry entry = this.lruEntries.get(key);
        if (entry == null) {
            return null;
        }
        Snapshot snapshotSnapshot$okhttp = entry.snapshot$okhttp();
        if (snapshotSnapshot$okhttp == null) {
            return null;
        }
        this.redundantOpCount++;
        InterfaceC38226m interfaceC38226m = this.journalWriter;
        C35645f0.m144273m(interfaceC38226m);
        interfaceC38226m.mo157238V(READ).writeByte(32).mo157238V(key).writeByte(10);
        if (journalRebuildRequired()) {
            TaskQueue.schedule$default(this.cleanupQueue, this.cleanupTask, 0L, 2, null);
        }
        return snapshotSnapshot$okhttp;
    }

    public final synchronized long getMaxSize() {
        return this.maxSize;
    }

    public final synchronized void initialize() throws IOException {
        try {
            if (Util.assertionsEnabled && !Thread.holdsLock(this)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
            }
            if (this.initialized) {
                return;
            }
            if (this.fileSystem.exists(this.journalFileBackup)) {
                if (this.fileSystem.exists(this.journalFile)) {
                    this.fileSystem.delete(this.journalFileBackup);
                } else {
                    this.fileSystem.rename(this.journalFileBackup, this.journalFile);
                }
            }
            this.civilizedFileSystem = Util.isCivilized(this.fileSystem, this.journalFileBackup);
            if (this.fileSystem.exists(this.journalFile)) {
                try {
                    readJournal();
                    processJournal();
                    this.initialized = true;
                    return;
                } catch (IOException e11) {
                    Platform.Companion.get().log("DiskLruCache " + this.directory + " is corrupt: " + e11.getMessage() + ", removing", 5, e11);
                    try {
                        delete();
                        this.closed = false;
                    } catch (Throwable th2) {
                        this.closed = false;
                        throw th2;
                    }
                }
            }
            rebuildJournal$okhttp();
            this.initialized = true;
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public final synchronized boolean isClosed() {
        return this.closed;
    }

    public final synchronized void rebuildJournal$okhttp() throws IOException {
        try {
            InterfaceC38226m interfaceC38226m = this.journalWriter;
            if (interfaceC38226m != null) {
                interfaceC38226m.close();
            }
            InterfaceC38226m interfaceC38226mM157769d = C38239s0.m157769d(this.fileSystem.sink(this.journalFileTmp));
            try {
                interfaceC38226mM157769d.mo157238V(MAGIC).writeByte(10);
                interfaceC38226mM157769d.mo157238V(VERSION_1).writeByte(10);
                interfaceC38226mM157769d.mo157246w(this.appVersion).writeByte(10);
                interfaceC38226mM157769d.mo157246w(this.valueCount).writeByte(10);
                interfaceC38226mM157769d.writeByte(10);
                for (Entry entry : this.lruEntries.values()) {
                    if (entry.getCurrentEditor$okhttp() != null) {
                        interfaceC38226mM157769d.mo157238V(DIRTY).writeByte(32);
                        interfaceC38226mM157769d.mo157238V(entry.getKey$okhttp());
                        interfaceC38226mM157769d.writeByte(10);
                    } else {
                        interfaceC38226mM157769d.mo157238V(CLEAN).writeByte(32);
                        interfaceC38226mM157769d.mo157238V(entry.getKey$okhttp());
                        entry.writeLengths$okhttp(interfaceC38226mM157769d);
                        interfaceC38226mM157769d.writeByte(10);
                    }
                }
                C35487h2 c35487h2 = C35487h2.f133515a;
                C35493b.m143717a(interfaceC38226mM157769d, null);
                if (this.fileSystem.exists(this.journalFile)) {
                    this.fileSystem.rename(this.journalFile, this.journalFileBackup);
                }
                this.fileSystem.rename(this.journalFileTmp, this.journalFile);
                this.fileSystem.delete(this.journalFileBackup);
                this.journalWriter = newJournalWriter();
                this.hasJournalErrors = false;
                this.mostRecentRebuildFailed = false;
            } finally {
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized boolean remove(@NotNull String key) throws IOException {
        C35645f0.m144276p(key, "key");
        initialize();
        checkNotClosed();
        validateKey(key);
        Entry entry = this.lruEntries.get(key);
        if (entry == null) {
            return false;
        }
        boolean zRemoveEntry$okhttp = removeEntry$okhttp(entry);
        if (zRemoveEntry$okhttp && this.size <= this.maxSize) {
            this.mostRecentTrimFailed = false;
        }
        return zRemoveEntry$okhttp;
    }

    public final synchronized void setMaxSize(long j11) {
        this.maxSize = j11;
        if (this.initialized) {
            TaskQueue.schedule$default(this.cleanupQueue, this.cleanupTask, 0L, 2, null);
        }
    }

    public final synchronized long size() throws IOException {
        initialize();
        return this.size;
    }

    @NotNull
    public final synchronized Iterator<Snapshot> snapshots() throws IOException {
        initialize();
        return new C381611();
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [okhttp3.internal.cache.DiskLruCache$cleanupTask$1] */
    public DiskLruCache(@NotNull FileSystem fileSystem, @NotNull File directory, int i11, int i12, long j11, @NotNull TaskRunner taskRunner) {
        C35645f0.m144276p(fileSystem, "fileSystem");
        C35645f0.m144276p(directory, "directory");
        C35645f0.m144276p(taskRunner, "taskRunner");
        this.fileSystem = fileSystem;
        this.directory = directory;
        this.appVersion = i11;
        this.valueCount = i12;
        this.maxSize = j11;
        this.lruEntries = new LinkedHashMap<>(0, 0.75f, true);
        this.cleanupQueue = taskRunner.newQueue();
        final String str = Util.okHttpName + " Cache";
        this.cleanupTask = new Task(str) { // from class: okhttp3.internal.cache.DiskLruCache$cleanupTask$1
            @Override // okhttp3.internal.concurrent.Task
            public long runOnce() {
                DiskLruCache diskLruCache = this.this$0;
                synchronized (diskLruCache) {
                    if (!diskLruCache.initialized || diskLruCache.getClosed$okhttp()) {
                        return -1L;
                    }
                    try {
                        diskLruCache.trimToSize();
                    } catch (IOException unused) {
                        diskLruCache.mostRecentTrimFailed = true;
                    }
                    try {
                        if (diskLruCache.journalRebuildRequired()) {
                            diskLruCache.rebuildJournal$okhttp();
                            diskLruCache.redundantOpCount = 0;
                        }
                    } catch (IOException unused2) {
                        diskLruCache.mostRecentRebuildFailed = true;
                        diskLruCache.journalWriter = C38239s0.m157769d(C38239s0.m157768c());
                    }
                    return -1L;
                }
            }
        };
        if (j11 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i12 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        this.journalFile = new File(directory, JOURNAL_FILE);
        this.journalFileTmp = new File(directory, JOURNAL_FILE_TEMP);
        this.journalFileBackup = new File(directory, JOURNAL_FILE_BACKUP);
    }

    public static /* synthetic */ Editor edit$default(DiskLruCache diskLruCache, String str, long j11, int i11, Object obj) throws IOException {
        if ((i11 & 2) != 0) {
            j11 = ANY_SEQUENCE_NUMBER;
        }
        return diskLruCache.edit(str, j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean journalRebuildRequired() {
        int i11 = this.redundantOpCount;
        return i11 >= 2000 && i11 >= this.lruEntries.size();
    }

    private final InterfaceC38226m newJournalWriter() throws FileNotFoundException {
        return C38239s0.m157769d(new FaultHidingSink(this.fileSystem.appendingSink(this.journalFile), new InterfaceC39210l<IOException, C35487h2>() { // from class: okhttp3.internal.cache.DiskLruCache$newJournalWriter$faultHidingSink$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(IOException iOException) {
                invoke2(iOException);
                return C35487h2.f133515a;
            }

            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull IOException it) {
                C35645f0.m144276p(it, "it");
                DiskLruCache diskLruCache = this.this$0;
                if (!Util.assertionsEnabled || Thread.holdsLock(diskLruCache)) {
                    this.this$0.hasJournalErrors = true;
                    return;
                }
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + diskLruCache);
            }
        }));
    }

    private final void processJournal() throws IOException {
        this.fileSystem.delete(this.journalFileTmp);
        Iterator<Entry> it = this.lruEntries.values().iterator();
        while (it.hasNext()) {
            Entry next = it.next();
            C35645f0.m144275o(next, "i.next()");
            Entry entry = next;
            int i11 = 0;
            if (entry.getCurrentEditor$okhttp() == null) {
                int i12 = this.valueCount;
                while (i11 < i12) {
                    this.size += entry.getLengths$okhttp()[i11];
                    i11++;
                }
            } else {
                entry.setCurrentEditor$okhttp(null);
                int i13 = this.valueCount;
                while (i11 < i13) {
                    this.fileSystem.delete(entry.getCleanFiles$okhttp().get(i11));
                    this.fileSystem.delete(entry.getDirtyFiles$okhttp().get(i11));
                    i11++;
                }
                it.remove();
            }
        }
    }

    private final void readJournal() throws IOException {
        BufferedSource bufferedSourceM157770e = C38239s0.m157770e(this.fileSystem.source(this.journalFile));
        try {
            String strMo157147Y = bufferedSourceM157770e.mo157147Y();
            String strMo157147Y2 = bufferedSourceM157770e.mo157147Y();
            String strMo157147Y3 = bufferedSourceM157770e.mo157147Y();
            String strMo157147Y4 = bufferedSourceM157770e.mo157147Y();
            String strMo157147Y5 = bufferedSourceM157770e.mo157147Y();
            if (!C35645f0.m144267g(MAGIC, strMo157147Y) || !C35645f0.m144267g(VERSION_1, strMo157147Y2) || !C35645f0.m144267g(String.valueOf(this.appVersion), strMo157147Y3) || !C35645f0.m144267g(String.valueOf(this.valueCount), strMo157147Y4) || strMo157147Y5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strMo157147Y + ", " + strMo157147Y2 + ", " + strMo157147Y4 + ", " + strMo157147Y5 + ']');
            }
            int i11 = 0;
            while (true) {
                try {
                    readJournalLine(bufferedSourceM157770e.mo157147Y());
                    i11++;
                } catch (EOFException unused) {
                    this.redundantOpCount = i11 - this.lruEntries.size();
                    if (bufferedSourceM157770e.mo157153d0()) {
                        this.journalWriter = newJournalWriter();
                    } else {
                        rebuildJournal$okhttp();
                    }
                    C35487h2 c35487h2 = C35487h2.f133515a;
                    C35493b.m143717a(bufferedSourceM157770e, null);
                    return;
                }
            }
        } finally {
        }
    }

    private final void readJournalLine(String str) throws IOException {
        String strSubstring;
        int iM150104I3 = C36680l0.m150104I3(str, C34207e.f129636e, 0, false, 6, null);
        if (iM150104I3 == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i11 = iM150104I3 + 1;
        int iM150104I32 = C36680l0.m150104I3(str, C34207e.f129636e, i11, false, 4, null);
        if (iM150104I32 == -1) {
            strSubstring = str.substring(i11);
            C35645f0.m144275o(strSubstring, "this as java.lang.String).substring(startIndex)");
            String str2 = REMOVE;
            if (iM150104I3 == str2.length() && C36670g0.m149884J2(str, str2, false, 2, null)) {
                this.lruEntries.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i11, iM150104I32);
            C35645f0.m144275o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        Entry entry = this.lruEntries.get(strSubstring);
        if (entry == null) {
            entry = new Entry(this, strSubstring);
            this.lruEntries.put(strSubstring, entry);
        }
        if (iM150104I32 != -1) {
            String str3 = CLEAN;
            if (iM150104I3 == str3.length() && C36670g0.m149884J2(str, str3, false, 2, null)) {
                String strSubstring2 = str.substring(iM150104I32 + 1);
                C35645f0.m144275o(strSubstring2, "this as java.lang.String).substring(startIndex)");
                List<String> listM150211n5 = C36680l0.m150211n5(strSubstring2, new char[]{C34207e.f129636e}, false, 0, 6, null);
                entry.setReadable$okhttp(true);
                entry.setCurrentEditor$okhttp(null);
                entry.setLengths$okhttp(listM150211n5);
                return;
            }
        }
        if (iM150104I32 == -1) {
            String str4 = DIRTY;
            if (iM150104I3 == str4.length() && C36670g0.m149884J2(str, str4, false, 2, null)) {
                entry.setCurrentEditor$okhttp(new Editor(this, entry));
                return;
            }
        }
        if (iM150104I32 == -1) {
            String str5 = READ;
            if (iM150104I3 == str5.length() && C36670g0.m149884J2(str, str5, false, 2, null)) {
                return;
            }
        }
        throw new IOException("unexpected journal line: " + str);
    }

    private final boolean removeOldestEntry() throws IOException {
        for (Entry toEvict : this.lruEntries.values()) {
            if (!toEvict.getZombie$okhttp()) {
                C35645f0.m144275o(toEvict, "toEvict");
                removeEntry$okhttp(toEvict);
                return true;
            }
        }
        return false;
    }

    private final void validateKey(String str) {
        if (LEGAL_KEY_PATTERN.matches(str)) {
            return;
        }
        throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + str + C36700v0.f136558b).toString());
    }

    @InterfaceC38926k
    @Nullable
    public final synchronized Editor edit(@NotNull String key, long j11) throws IOException {
        C35645f0.m144276p(key, "key");
        initialize();
        checkNotClosed();
        validateKey(key);
        Entry entry = this.lruEntries.get(key);
        if (j11 != ANY_SEQUENCE_NUMBER && (entry == null || entry.getSequenceNumber$okhttp() != j11)) {
            return null;
        }
        if ((entry != null ? entry.getCurrentEditor$okhttp() : null) != null) {
            return null;
        }
        if (entry != null && entry.getLockingSourceCount$okhttp() != 0) {
            return null;
        }
        if (!this.mostRecentTrimFailed && !this.mostRecentRebuildFailed) {
            InterfaceC38226m interfaceC38226m = this.journalWriter;
            C35645f0.m144273m(interfaceC38226m);
            interfaceC38226m.mo157238V(DIRTY).writeByte(32).mo157238V(key).writeByte(10);
            interfaceC38226m.flush();
            if (this.hasJournalErrors) {
                return null;
            }
            if (entry == null) {
                entry = new Entry(this, key);
                this.lruEntries.put(key, entry);
            }
            Editor editor = new Editor(this, entry);
            entry.setCurrentEditor$okhttp(editor);
            return editor;
        }
        TaskQueue.schedule$default(this.cleanupQueue, this.cleanupTask, 0L, 2, null);
        return null;
    }

    public final boolean getClosed$okhttp() {
        return this.closed;
    }

    @NotNull
    public final File getDirectory() {
        return this.directory;
    }

    @NotNull
    public final FileSystem getFileSystem$okhttp() {
        return this.fileSystem;
    }

    @NotNull
    public final LinkedHashMap<String, Entry> getLruEntries$okhttp() {
        return this.lruEntries;
    }

    public final int getValueCount$okhttp() {
        return this.valueCount;
    }

    public final boolean removeEntry$okhttp(@NotNull Entry entry) throws IOException {
        InterfaceC38226m interfaceC38226m;
        C35645f0.m144276p(entry, "entry");
        if (!this.civilizedFileSystem) {
            if (entry.getLockingSourceCount$okhttp() > 0 && (interfaceC38226m = this.journalWriter) != null) {
                interfaceC38226m.mo157238V(DIRTY);
                interfaceC38226m.writeByte(32);
                interfaceC38226m.mo157238V(entry.getKey$okhttp());
                interfaceC38226m.writeByte(10);
                interfaceC38226m.flush();
            }
            if (entry.getLockingSourceCount$okhttp() > 0 || entry.getCurrentEditor$okhttp() != null) {
                entry.setZombie$okhttp(true);
                return true;
            }
        }
        Editor currentEditor$okhttp = entry.getCurrentEditor$okhttp();
        if (currentEditor$okhttp != null) {
            currentEditor$okhttp.detach$okhttp();
        }
        int i11 = this.valueCount;
        for (int i12 = 0; i12 < i11; i12++) {
            this.fileSystem.delete(entry.getCleanFiles$okhttp().get(i12));
            this.size -= entry.getLengths$okhttp()[i12];
            entry.getLengths$okhttp()[i12] = 0;
        }
        this.redundantOpCount++;
        InterfaceC38226m interfaceC38226m2 = this.journalWriter;
        if (interfaceC38226m2 != null) {
            interfaceC38226m2.mo157238V(REMOVE);
            interfaceC38226m2.writeByte(32);
            interfaceC38226m2.mo157238V(entry.getKey$okhttp());
            interfaceC38226m2.writeByte(10);
        }
        this.lruEntries.remove(entry.getKey$okhttp());
        if (journalRebuildRequired()) {
            TaskQueue.schedule$default(this.cleanupQueue, this.cleanupTask, 0L, 2, null);
        }
        return true;
    }

    public final void setClosed$okhttp(boolean z11) {
        this.closed = z11;
    }

    public final void trimToSize() throws IOException {
        while (this.size > this.maxSize) {
            if (!removeOldestEntry()) {
                return;
            }
        }
        this.mostRecentTrimFailed = false;
    }

    public final void delete() throws IOException {
        close();
        this.fileSystem.deleteContents(this.directory);
    }
}
