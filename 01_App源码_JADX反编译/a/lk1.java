package a;

import android.content.Context;
import com.omarea.krscript.model.RunnableNode;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class lk1 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f350a = false;
    public final String b = "pio_" + System.currentTimeMillis();

    public final void a(Context context, RunnableNode runnableNode, String str, Runnable runnable, HashMap hashMap, ShellHandlerBase shellHandlerBase) {
        boolean z;
        if (this.f350a) {
            return;
        }
        boolean z2 = runnableNode.getInterruptable() || runnableNode.getShell().equals(RunnableNode.Companion.getShellModeBgTask());
        kk1 kk1Var = new kk1();
        kk1Var.d = -1;
        kk1Var.f318a = shellHandlerBase;
        kk1Var.b = runnable;
        kk1Var.c = z2;
        String str2 = this.b;
        if (hashMap == null) {
            hashMap = new HashMap();
        }
        String pageConfigDir = runnableNode.getPageConfigDir();
        String currentPageConfigPath = runnableNode.getCurrentPageConfigPath();
        hashMap.put("PAGE_CONFIG_DIR", pageConfigDir);
        hashMap.put("PAGE_CONFIG_FILE", currentPageConfigPath);
        if (currentPageConfigPath.startsWith("file:///android_asset/")) {
            hashMap.put("PAGE_WORK_DIR", new ye0(context).d(pageConfigDir));
            hashMap.put("PAGE_WORK_FILE", new ye0(context).d(currentPageConfigPath));
        } else {
            hashMap.put("PAGE_WORK_DIR", pageConfigDir);
            hashMap.put("PAGE_WORK_FILE", currentPageConfigPath);
        }
        ArrayList q0 = q30.q0(hashMap);
        StringBuilder sb = new StringBuilder();
        if (q0.size() > 0) {
            Iterator it = q0.iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                sb.append("export ");
                sb.append(str3);
                sb.append("\n");
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) sb);
        sb2.append(q30.Y(context, str, str2));
        sb2.append("\nexit\nexit\n");
        boolean[] zArr = new boolean[1];
        new Thread(new zt(zArr, sb2, kk1Var, 5, 0)).start();
        synchronized (kk1Var) {
            try {
                kk1Var.wait();
            } catch (Exception unused) {
            }
            z = zArr[0];
        }
        this.f350a = z;
    }
}
