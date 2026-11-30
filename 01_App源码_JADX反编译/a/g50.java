package a;

/* loaded from: classes.dex */
public final class g50 extends RuntimeException {
    public final transient c00 c;

    public g50(c00 c00Var) {
        this.c = c00Var;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return this.c.toString();
    }
}
