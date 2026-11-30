package a;

import com.omarea.krscript.model.ShellHandlerBase;
import java.nio.channels.SocketChannel;

/* loaded from: classes.dex */
public final class kk1 implements j30 {

    /* renamed from: a, reason: collision with root package name */
    public ShellHandlerBase f318a;
    public Runnable b;
    public boolean c;
    public int d;

    @Override // a.j30
    public final void a(SocketChannel socketChannel) {
    }

    @Override // a.j30
    public final void b(String str, String str2) {
        String str3 = str2 + "\n";
        ShellHandlerBase shellHandlerBase = this.f318a;
        shellHandlerBase.sendMessage(shellHandlerBase.obtainMessage(2, str3));
    }

    @Override // a.j30
    public final void c(SocketChannel socketChannel, a20 a20Var) {
        i2 i2Var = this.c ? new i2(this, 12, a20Var) : null;
        ShellHandlerBase shellHandlerBase = this.f318a;
        shellHandlerBase.onStart((Runnable) i2Var);
        shellHandlerBase.obtainMessage(0, "shell@daemon:\n");
    }

    @Override // a.j30
    public final void d(SocketChannel socketChannel) {
        Integer valueOf = Integer.valueOf(this.d);
        ShellHandlerBase shellHandlerBase = this.f318a;
        shellHandlerBase.sendMessage(shellHandlerBase.obtainMessage(-2, valueOf));
        Runnable runnable = this.b;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // a.j30
    public final void e(String str, String str2) {
        String str3 = str2 + "\n";
        ShellHandlerBase shellHandlerBase = this.f318a;
        shellHandlerBase.sendMessage(shellHandlerBase.obtainMessage(4, str3));
    }

    @Override // a.j30
    public final void f(int i) {
        this.d = i;
    }
}
