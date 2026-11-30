package a;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class ax implements c00, Serializable {
    public final c00 c;
    public final a00 d;

    public ax(a00 a00Var, c00 c00Var) {
        xk1.A(c00Var, "left");
        xk1.A(a00Var, "element");
        this.c = c00Var;
        this.d = a00Var;
    }

    @Override // a.c00
    public final c00 c(c00 c00Var) {
        return xk1.T0(this, c00Var);
    }

    @Override // a.c00
    public final c00 d(b00 b00Var) {
        xk1.A(b00Var, "key");
        a00 a00Var = this.d;
        a00 g = a00Var.g(b00Var);
        c00 c00Var = this.c;
        if (g != null) {
            return c00Var;
        }
        c00 d = c00Var.d(b00Var);
        return d == c00Var ? this : d == sd0.c ? a00Var : new ax(a00Var, d);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ax) {
                ax axVar = (ax) obj;
                axVar.getClass();
                int i = 2;
                ax axVar2 = axVar;
                int i2 = 2;
                while (true) {
                    c00 c00Var = axVar2.c;
                    axVar2 = c00Var instanceof ax ? (ax) c00Var : null;
                    if (axVar2 == null) {
                        break;
                    }
                    i2++;
                }
                ax axVar3 = this;
                while (true) {
                    c00 c00Var2 = axVar3.c;
                    axVar3 = c00Var2 instanceof ax ? (ax) c00Var2 : null;
                    if (axVar3 == null) {
                        break;
                    }
                    i++;
                }
                if (i2 == i) {
                    ax axVar4 = this;
                    while (true) {
                        a00 a00Var = axVar4.d;
                        if (!xk1.g(axVar.g(a00Var.getKey()), a00Var)) {
                            break;
                        }
                        c00 c00Var3 = axVar4.c;
                        if (c00Var3 instanceof ax) {
                            axVar4 = (ax) c00Var3;
                        } else {
                            xk1.y(c00Var3, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                            a00 a00Var2 = (a00) c00Var3;
                            if (xk1.g(axVar.g(a00Var2.getKey()), a00Var2)) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // a.c00
    public final a00 g(b00 b00Var) {
        xk1.A(b00Var, "key");
        ax axVar = this;
        while (true) {
            a00 g = axVar.d.g(b00Var);
            if (g != null) {
                return g;
            }
            c00 c00Var = axVar.c;
            if (!(c00Var instanceof ax)) {
                return c00Var.g(b00Var);
            }
            axVar = (ax) c00Var;
        }
    }

    public final int hashCode() {
        return this.d.hashCode() + this.c.hashCode();
    }

    @Override // a.c00
    public final Object k(Object obj, as0 as0Var) {
        return as0Var.g(this.c.k(obj, as0Var), this.d);
    }

    public final String toString() {
        return "[" + ((String) k("", zw.e)) + ']';
    }
}
