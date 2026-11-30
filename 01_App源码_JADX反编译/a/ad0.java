package a;

import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class ad0 implements Runnable {
    public final /* synthetic */ int c;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                try {
                    int i = mq1.f386a;
                    lq1.a("EmojiCompat.EmojiCompatInitializer.run");
                    if (xc0.j != null) {
                        xc0.a().c();
                    }
                    lq1.b();
                    return;
                } catch (Throwable th) {
                    int i2 = mq1.f386a;
                    lq1.b();
                    throw th;
                }
            default:
                return;
        }
    }
}
