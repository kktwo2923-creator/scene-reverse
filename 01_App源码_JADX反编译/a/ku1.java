package a;

/* loaded from: classes.dex */
public interface ku1 {
    default hu1 b(Class cls) {
        throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
    }

    default hu1 d(Class cls, q41 q41Var) {
        return b(cls);
    }
}
