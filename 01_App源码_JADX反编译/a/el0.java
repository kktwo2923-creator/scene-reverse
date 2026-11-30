package a;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Handler;
import com.omarea.krscript.model.ShellHandlerBase;
import java.nio.MappedByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class el0 implements wc0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f132a;
    public final rm b;
    public final fc0 c;
    public final Object d;
    public Handler e;
    public Executor f;
    public ThreadPoolExecutor g;
    public xk1 h;
    public h10 i;

    public el0(Context context, rm rmVar) {
        fc0 fc0Var = fl0.d;
        this.d = new Object();
        if (context == null) {
            throw new NullPointerException("Context cannot be null");
        }
        this.f132a = context.getApplicationContext();
        this.b = rmVar;
        this.c = fc0Var;
    }

    @Override // a.wc0
    public final void a(xk1 xk1Var) {
        synchronized (this.d) {
            this.h = xk1Var;
        }
        c();
    }

    public final void b() {
        synchronized (this.d) {
            try {
                this.h = null;
                h10 h10Var = this.i;
                if (h10Var != null) {
                    fc0 fc0Var = this.c;
                    Context context = this.f132a;
                    fc0Var.getClass();
                    context.getContentResolver().unregisterContentObserver(h10Var);
                    this.i = null;
                }
                Handler handler = this.e;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.e = null;
                ThreadPoolExecutor threadPoolExecutor = this.g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f = null;
                this.g = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        synchronized (this.d) {
            try {
                if (this.h == null) {
                    return;
                }
                if (this.f == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new xx("emojiCompat"));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.g = threadPoolExecutor;
                    this.f = threadPoolExecutor;
                }
                final int i = 0;
                this.f.execute(new Runnable(this) { // from class: a.dl0
                    public final /* synthetic */ el0 d;

                    {
                        this.d = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                el0 el0Var = this.d;
                                synchronized (el0Var.d) {
                                    try {
                                        if (el0Var.h == null) {
                                            return;
                                        }
                                        try {
                                            pl0 d = el0Var.d();
                                            int i2 = d.e;
                                            if (i2 == 2) {
                                                synchronized (el0Var.d) {
                                                }
                                            }
                                            if (i2 != 0) {
                                                throw new RuntimeException("fetchFonts result is not OK. (" + i2 + ")");
                                            }
                                            try {
                                                int i3 = mq1.f386a;
                                                lq1.a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                                fc0 fc0Var = el0Var.c;
                                                Context context = el0Var.f132a;
                                                fc0Var.getClass();
                                                Typeface w = kr1.f326a.w(context, new pl0[]{d}, 0);
                                                MappedByteBuffer P0 = q30.P0(el0Var.f132a, d.f466a);
                                                if (P0 == null || w == null) {
                                                    throw new RuntimeException("Unable to open file.");
                                                }
                                                try {
                                                    lq1.a("EmojiCompat.MetadataRepo.create");
                                                    hm1 hm1Var = new hm1(w, q30.e1(P0));
                                                    lq1.b();
                                                    lq1.b();
                                                    synchronized (el0Var.d) {
                                                        try {
                                                            xk1 xk1Var = el0Var.h;
                                                            if (xk1Var != null) {
                                                                xk1Var.R0(hm1Var);
                                                            }
                                                        } finally {
                                                        }
                                                    }
                                                    el0Var.b();
                                                    return;
                                                } finally {
                                                    int i4 = mq1.f386a;
                                                    lq1.b();
                                                }
                                            } catch (Throwable th) {
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            synchronized (el0Var.d) {
                                                try {
                                                    xk1 xk1Var2 = el0Var.h;
                                                    if (xk1Var2 != null) {
                                                        xk1Var2.N0(th2);
                                                    }
                                                    el0Var.b();
                                                    return;
                                                } finally {
                                                }
                                            }
                                        }
                                    } finally {
                                    }
                                }
                            default:
                                this.d.c();
                                return;
                        }
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final pl0 d() {
        try {
            fc0 fc0Var = this.c;
            Context context = this.f132a;
            rm rmVar = this.b;
            fc0Var.getClass();
            wl Z = q30.Z(context, rmVar);
            if (Z.d != 0) {
                throw new RuntimeException("fetchFonts failed (" + Z.d + ")");
            }
            pl0[] pl0VarArr = (pl0[]) Z.e;
            if (pl0VarArr == null || pl0VarArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return pl0VarArr[0];
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException("provider not found", e);
        }
    }
}
