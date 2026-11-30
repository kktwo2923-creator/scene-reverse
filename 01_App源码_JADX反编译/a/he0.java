package a;

/* loaded from: classes.dex */
public final class he0 extends je0 {
    public final fu e;
    public final /* synthetic */ le0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public he0(le0 le0Var, long j, gu guVar) {
        super(j);
        this.f = le0Var;
        this.e = guVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((gu) this.e).x(this.f);
    }

    @Override // a.je0
    public final String toString() {
        return super.toString() + this.e;
    }
}
