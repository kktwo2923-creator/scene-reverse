package a;

import java.util.Comparator;

/* loaded from: classes.dex */
public final class s41 implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public static final s41 f535a = new s41();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        xk1.A(comparable, "a");
        xk1.A(comparable2, "b");
        return comparable.compareTo(comparable2);
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        return ve1.f643a;
    }
}
