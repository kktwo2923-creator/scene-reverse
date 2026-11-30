package a;

/* loaded from: classes.dex */
public abstract class me0 extends g00 {
    public static final /* synthetic */ int h = 0;
    public long e;
    public boolean f;
    public kq g;

    public final void l(boolean z) {
        long j = this.e - (z ? 4294967296L : 1L);
        this.e = j;
        if (j <= 0 && this.f) {
            r();
        }
    }

    public abstract Thread m();

    public final void n(boolean z) {
        this.e = (z ? 4294967296L : 1L) + this.e;
        if (z) {
            return;
        }
        this.f = true;
    }

    public abstract long o();

    public final boolean p() {
        kq kqVar = this.g;
        if (kqVar == null) {
            return false;
        }
        ya0 ya0Var = (ya0) (kqVar.isEmpty() ? null : kqVar.removeFirst());
        if (ya0Var == null) {
            return false;
        }
        ya0Var.run();
        return true;
    }

    public void q(long j, je0 je0Var) {
        w30.l.v(j, je0Var);
    }

    public abstract void r();
}
