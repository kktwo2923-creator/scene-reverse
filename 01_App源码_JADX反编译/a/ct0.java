package a;

import com.omarea.krscript.model.ShellHandlerBase;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class ct0 implements sj1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f86a;
    public final wr0 b;
    public final Object c;

    public ct0(qd1 qd1Var) {
        rd1 rd1Var = rd1.k;
        this.f86a = 0;
        this.c = qd1Var;
        this.b = rd1Var;
    }

    public ct0(sj1 sj1Var, p20 p20Var) {
        this.f86a = 1;
        this.c = sj1Var;
        this.b = p20Var;
    }

    @Override // a.sj1
    public final Iterator iterator() {
        switch (this.f86a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return new bt0(this);
            default:
                return new nq1(this);
        }
    }
}
