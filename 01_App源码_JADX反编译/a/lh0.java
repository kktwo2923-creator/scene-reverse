package a;

import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class lh0 extends tx0 implements lr0 {
    public static final lh0 e = new lh0(0);
    public static final lh0 f = new lh0(1);
    public static final lh0 g = new lh0(2);
    public static final lh0 h = new lh0(3);
    public static final lh0 i = new lh0(4);
    public static final lh0 j = new lh0(5);
    public static final lh0 k = new lh0(6);
    public static final lh0 l = new lh0(7);
    public static final lh0 m = new lh0(8);
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lh0(int i2) {
        super(0);
        this.d = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0039, code lost:
    
        if (a.mz.I() != false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Boolean a() {
        boolean z = true;
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                fq fqVar = Scene.e;
                return Boolean.valueOf(nv1.E().getBoolean("kernel_mem", true));
            case 1:
                f30 f30Var = f30.f142a;
                return Boolean.valueOf(!xk1.g(f30.u(), "basic"));
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                f30 f30Var2 = f30.f142a;
                if (xk1.g(f30.u(), "root")) {
                    new rt();
                    break;
                }
                z = false;
                return Boolean.valueOf(z);
            case 3:
                fq fqVar2 = Scene.e;
                return Boolean.valueOf(nv1.E().getBoolean("kernel_mem", true));
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
            case 5:
            default:
                return Boolean.TRUE;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                return Boolean.valueOf(!bk0.i);
        }
    }

    @Override // a.lr0
    public final Object b() {
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return a();
            case 1:
                return a();
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                return a();
            case 3:
                return a();
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                return new k21();
            case 5:
                return jt0.j;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                return a();
            case 7:
                uh0 uh0Var = bk0.g;
                bk0.k = System.currentTimeMillis();
                return ur1.f627a;
            default:
                return a();
        }
    }
}
