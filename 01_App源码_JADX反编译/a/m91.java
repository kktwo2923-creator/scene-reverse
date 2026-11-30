package a;

/* loaded from: classes.dex */
public final class m91 implements Comparable {
    public el1 c;
    public final /* synthetic */ n91 d;

    public m91(n91 n91Var) {
        this.d = n91Var;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.c.b - ((el1) obj).b;
    }

    public final String toString() {
        String str = "[ ";
        if (this.c != null) {
            for (int i = 0; i < 9; i++) {
                str = str + this.c.h[i] + " ";
            }
        }
        return str + "] " + this.c;
    }
}
