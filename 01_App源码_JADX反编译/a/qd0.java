package a;

/* loaded from: classes.dex */
public final class qd0 implements yu0 {
    public final boolean c;

    public qd0(boolean z) {
        this.c = z;
    }

    @Override // a.yu0
    public final boolean a() {
        return this.c;
    }

    @Override // a.yu0
    public final d51 f() {
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.c ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
