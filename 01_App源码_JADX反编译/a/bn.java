package a;

import com.omarea.krscript.model.ShellHandlerBase;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class bn implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ nn d;

    public /* synthetic */ bn(nn nnVar, int i) {
        this.c = i;
        this.d = nnVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
    
        if (a.bt1.c(r1) != false) goto L15;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z = true;
        int i = this.c;
        int i2 = 0;
        nn nnVar = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if ((1 & nnVar.b0) != 0) {
                    nnVar.y(0);
                }
                if ((nnVar.b0 & 4096) != 0) {
                    nnVar.y(108);
                }
                nnVar.a0 = false;
                nnVar.b0 = 0;
                break;
            default:
                nnVar.y.showAtLocation(nnVar.x, 55, 0, 0);
                av1 av1Var = nnVar.A;
                if (av1Var != null) {
                    av1Var.b();
                }
                if (nnVar.B && (r1 = nnVar.C) != null) {
                    WeakHashMap weakHashMap = qt1.f501a;
                    break;
                }
                z = false;
                if (!z) {
                    nnVar.x.setAlpha(1.0f);
                    nnVar.x.setVisibility(0);
                    break;
                } else {
                    nnVar.x.setAlpha(0.0f);
                    av1 a2 = qt1.a(nnVar.x);
                    a2.a(1.0f);
                    nnVar.A = a2;
                    a2.d(new dn(i2, this));
                    break;
                }
                break;
        }
    }
}
