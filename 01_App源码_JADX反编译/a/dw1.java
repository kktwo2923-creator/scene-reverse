package a;

import android.content.Context;
import android.webkit.JavascriptInterface;
import android.widget.Toast;
import com.omarea.krscript.model.NodeInfoBase;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class dw1 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f121a;
    public final NodeInfoBase b = new NodeInfoBase("");
    public final /* synthetic */ ql c;

    public dw1(ql qlVar, Context context) {
        this.c = qlVar;
        this.f121a = context;
    }

    @JavascriptInterface
    public String executeShell(String str) {
        if (str == null || str.isEmpty()) {
            return "";
        }
        return q30.N(this.f121a, str, this.b);
    }

    @JavascriptInterface
    public boolean executeShellAsync(String str, String str2, String str3) {
        Process process;
        HashMap hashMap = new HashMap();
        int i = 0;
        Context context = this.f121a;
        if (str3 != null) {
            try {
                if (!str3.isEmpty()) {
                    jw0 jw0Var = new jw0(str3);
                    Iterator j = jw0Var.j();
                    while (j.hasNext()) {
                        String str4 = (String) j.next();
                        hashMap.put(str4, jw0Var.h(str4));
                    }
                }
            } catch (Exception e) {
                Toast.makeText(context, e.getMessage(), 0).show();
                process = null;
            }
        }
        process = q30.h0(q30.m0(false));
        if (process == null) {
            return false;
        }
        DataOutputStream dataOutputStream = new DataOutputStream(process.getOutputStream());
        nx nxVar = new nx(12, this);
        InputStream inputStream = process.getInputStream();
        InputStream errorStream = process.getErrorStream();
        Thread thread = new Thread(new bw1(this, inputStream, str2, i));
        Thread thread2 = new Thread(new bw1(this, errorStream, str2, 1));
        Thread thread3 = new Thread(new cw1(this, process, str2, thread, thread2, nxVar));
        thread.start();
        thread2.start();
        thread3.start();
        hashMap.put("PAGE_CONFIG_DIR", "");
        hashMap.put("PAGE_CONFIG_FILE", "");
        hashMap.put("PAGE_WORK_DIR", "");
        hashMap.put("PAGE_WORK_FILE", "");
        ArrayList q0 = q30.q0(hashMap);
        StringBuilder sb = new StringBuilder();
        if (q0.size() > 0) {
            Iterator it = q0.iterator();
            while (it.hasNext()) {
                String str5 = (String) it.next();
                sb.append("export ");
                sb.append(str5);
                sb.append("\n");
            }
        }
        try {
            String sb2 = sb.toString();
            Charset charset = StandardCharsets.UTF_8;
            dataOutputStream.write(sb2.getBytes(charset));
            dataOutputStream.write(q30.Y(context, str, null).getBytes(charset));
            dataOutputStream.writeBytes("\n\n");
            dataOutputStream.writeBytes("sleep 0.2;\n");
            dataOutputStream.writeBytes("exit\n");
            dataOutputStream.writeBytes("exit\n");
            dataOutputStream.flush();
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    @JavascriptInterface
    public String extractAssets(String str) {
        return new ye0(this.f121a).a(str);
    }

    @JavascriptInterface
    public boolean fileChooser(String str) {
        Object obj = this.c.f;
        if (((i71) obj) == null) {
            return false;
        }
        return ((y1) ((i71) obj)).c(new aw1(this, str));
    }

    @JavascriptInterface
    public boolean rootCheck() {
        f30 f30Var = f30.f142a;
        return f30.u().equals("root");
    }
}
