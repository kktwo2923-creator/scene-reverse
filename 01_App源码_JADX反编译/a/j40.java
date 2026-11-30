package a;

/* loaded from: classes.dex */
public final class j40 extends ki1 {
    public static final j40 f = new j40(sn1.c, sn1.d, sn1.e, sn1.f552a);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // a.g00
    public final String toString() {
        return "Dispatchers.Default";
    }
}
