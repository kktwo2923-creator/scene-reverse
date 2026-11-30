package a;

import com.omarea.krscript.model.ShellHandlerBase;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class qf1 extends rf1 implements Iterator {
    public of1 c;
    public of1 d;

    @Override // a.rf1
    public final void a(of1 of1Var) {
        of1 of1Var2;
        of1 of1Var3;
        of1 of1Var4 = null;
        if (this.c == of1Var && of1Var == this.d) {
            this.d = null;
            this.c = null;
        }
        of1 of1Var5 = this.c;
        if (of1Var5 == of1Var) {
            switch (((nf1) this).e) {
                case ShellHandlerBase.EVENT_START /* 0 */:
                    of1Var3 = of1Var5.f;
                    break;
                default:
                    of1Var3 = of1Var5.e;
                    break;
            }
            this.c = of1Var3;
        }
        of1 of1Var6 = this.d;
        if (of1Var6 == of1Var) {
            of1 of1Var7 = this.c;
            if (of1Var6 != of1Var7 && of1Var7 != null) {
                switch (((nf1) this).e) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        of1Var2 = of1Var6.e;
                        break;
                    default:
                        of1Var2 = of1Var6.f;
                        break;
                }
                of1Var4 = of1Var2;
            }
            this.d = of1Var4;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.d != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        of1 of1Var;
        of1 of1Var2 = this.d;
        of1 of1Var3 = this.c;
        if (of1Var2 != of1Var3 && of1Var3 != null) {
            switch (((nf1) this).e) {
                case ShellHandlerBase.EVENT_START /* 0 */:
                    of1Var = of1Var2.e;
                    break;
                default:
                    of1Var = of1Var2.f;
                    break;
            }
        } else {
            of1Var = null;
        }
        this.d = of1Var;
        return of1Var2;
    }
}
