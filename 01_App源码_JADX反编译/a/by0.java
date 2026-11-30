package a;

/* loaded from: classes.dex */
public final class by0 {
    public static dy0 a(ey0 ey0Var) {
        xk1.A(ey0Var, "state");
        int ordinal = ey0Var.ordinal();
        if (ordinal == 2) {
            return dy0.ON_DESTROY;
        }
        if (ordinal == 3) {
            return dy0.ON_STOP;
        }
        if (ordinal != 4) {
            return null;
        }
        return dy0.ON_PAUSE;
    }

    public static dy0 b(ey0 ey0Var) {
        xk1.A(ey0Var, "state");
        int ordinal = ey0Var.ordinal();
        if (ordinal == 1) {
            return dy0.ON_CREATE;
        }
        if (ordinal == 2) {
            return dy0.ON_START;
        }
        if (ordinal != 3) {
            return null;
        }
        return dy0.ON_RESUME;
    }

    public static dy0 c(ey0 ey0Var) {
        xk1.A(ey0Var, "state");
        int ordinal = ey0Var.ordinal();
        if (ordinal == 2) {
            return dy0.ON_CREATE;
        }
        if (ordinal == 3) {
            return dy0.ON_START;
        }
        if (ordinal != 4) {
            return null;
        }
        return dy0.ON_RESUME;
    }
}
