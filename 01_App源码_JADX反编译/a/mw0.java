package a;

import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class mw0 extends CancellationException {
    public final transient lw0 c;

    public mw0(String str, Throwable th, lw0 lw0Var) {
        super(str);
        this.c = lw0Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof mw0) {
                mw0 mw0Var = (mw0) obj;
                if (!xk1.g(mw0Var.getMessage(), getMessage()) || !xk1.g(mw0Var.c, this.c) || !xk1.g(mw0Var.getCause(), getCause())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        xk1.x(message);
        int hashCode = (this.c.hashCode() + (message.hashCode() * 31)) * 31;
        Throwable cause = getCause();
        return hashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return super.toString() + "; job=" + this.c;
    }
}
