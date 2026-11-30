package a;

/* loaded from: classes.dex */
public final class ie0 extends je0 {
    public final Runnable e;

    public ie0(Runnable runnable, long j) {
        super(j);
        this.e = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.e.run();
    }

    @Override // a.je0
    public final String toString() {
        return super.toString() + this.e;
    }
}
