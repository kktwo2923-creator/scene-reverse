package a;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class f70 {

    /* renamed from: a, reason: collision with root package name */
    public final List f146a;
    public final List b;
    public final List c;

    public f70(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.f146a = arrayList;
        this.b = arrayList2;
        this.c = arrayList3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f70)) {
            return false;
        }
        f70 f70Var = (f70) obj;
        return xk1.g(this.f146a, f70Var.f146a) && xk1.g(this.b, f70Var.b) && xk1.g(this.c, f70Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.f146a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "BatchMoveResult(existingFiles=" + this.f146a + ", operableFiles=" + this.b + ", missedFiles=" + this.c + ")";
    }
}
