package a;

/* loaded from: classes.dex */
public final class d01 extends b01 {

    /* renamed from: a, reason: collision with root package name */
    public final ly0 f95a;

    public d01(ly0 ly0Var, mu1 mu1Var) {
        this.f95a = ly0Var;
        ql qlVar = new ql(mu1Var, c01.e, 0);
        String canonicalName = c01.class.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
    }

    public final String toString() {
        int lastIndexOf;
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        ly0 ly0Var = this.f95a;
        if (ly0Var == null) {
            sb.append("null");
        } else {
            String simpleName = ly0Var.getClass().getSimpleName();
            if (simpleName.length() <= 0 && (lastIndexOf = (simpleName = ly0Var.getClass().getName()).lastIndexOf(46)) > 0) {
                simpleName = simpleName.substring(lastIndexOf + 1);
            }
            sb.append(simpleName);
            sb.append('{');
            sb.append(Integer.toHexString(System.identityHashCode(ly0Var)));
        }
        sb.append("}}");
        return sb.toString();
    }
}
