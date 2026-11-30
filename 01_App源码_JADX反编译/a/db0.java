package a;

import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class db0 extends cu {
    public final /* synthetic */ int c;
    public final Object d;

    public db0(int i, Object obj) {
        this.c = i;
        this.d = obj;
    }

    @Override // a.cu
    public final void a(Throwable th) {
        int i = this.c;
        Object obj = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ((cb0) obj).c();
                break;
            default:
                ((wr0) obj).i(th);
                break;
        }
    }

    @Override // a.wr0
    public final /* bridge */ /* synthetic */ Object i(Object obj) {
        ur1 ur1Var = ur1.f627a;
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                a((Throwable) obj);
                break;
            default:
                a((Throwable) obj);
                break;
        }
        return ur1Var;
    }

    public final String toString() {
        int i = this.c;
        Object obj = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return "DisposeOnCancel[" + ((cb0) obj) + ']';
            default:
                return "InvokeOnCancel[" + ((wr0) obj).getClass().getSimpleName() + '@' + q30.a0(this) + ']';
        }
    }
}
