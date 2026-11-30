package a;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import com.omarea.krscript.model.ShellHandlerBase;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final /* synthetic */ class xm implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ Context d;

    public /* synthetic */ xm(Context context, int i) {
        this.c = i;
        this.d = context;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0088, code lost:
    
        if (r5 != null) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0099  */
    /* JADX WARN: Type inference failed for: r0v4, types: [a.gq] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        g01 g01Var;
        Object obj;
        Context context;
        int i = this.c;
        Context context2 = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (Build.VERSION.SDK_INT >= 33) {
                    ComponentName componentName = new ComponentName(context2, "androidx.appcompat.app.AppLocalesMetadataHolderService");
                    if (context2.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                        if (!kt.a()) {
                            g01Var = an.e;
                            break;
                        } else {
                            Iterator it = an.i.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    an anVar = (an) ((WeakReference) it.next()).get();
                                    if (anVar != null && (context = ((nn) anVar).m) != null) {
                                        obj = context.getSystemService("locale");
                                    }
                                } else {
                                    obj = null;
                                }
                            }
                            if (obj != null) {
                                g01Var = new g01(new i01(zm.a(obj)));
                                if (((i01) g01Var.f168a).f232a.isEmpty()) {
                                    String i1 = q30.i1(context2);
                                    Object systemService = context2.getSystemService("locale");
                                    if (systemService != null) {
                                        zm.b(systemService, ym.a(i1));
                                    }
                                }
                                context2.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                            }
                            g01Var = g01.b;
                            if (((i01) g01Var.f168a).f232a.isEmpty()) {
                            }
                            context2.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                        }
                    }
                }
                an.h = true;
                break;
            case 1:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new xm(context2, 2));
                break;
            default:
                final int i2 = 5;
                q30.O1(context2, new Executor() { // from class: a.gq
                    @Override // java.util.concurrent.Executor
                    public final void execute(Runnable runnable) {
                        int i3 = i2;
                        runnable.run();
                    }
                }, q30.t, false);
                break;
        }
    }
}
