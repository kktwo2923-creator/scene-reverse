package a;

/* loaded from: classes.dex */
public final class hx implements kz {
    public static final hx c = new hx();

    @Override // a.kz
    public final c00 h() {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    @Override // a.kz
    public final void j(Object obj) {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    public final String toString() {
        return "This continuation is already complete";
    }
}
