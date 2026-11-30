package a;

import android.content.Context;
import android.text.SpannableString;
import android.widget.Toast;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class iu0 extends ShellHandlerBase {

    /* renamed from: a, reason: collision with root package name */
    public final Context f260a;
    public final ArrayList b = new ArrayList();

    public iu0(Context context) {
        this.f260a = context;
    }

    @Override // com.omarea.krscript.model.ShellHandlerBase
    public final void onError(Object obj) {
        String obj2;
        xk1.z(this.f260a.getString(R.string.kr_script_task_has_error), "context.getString(R.stri…kr_script_task_has_error)");
        synchronized (this.b) {
            try {
                this.b.add(((obj == null || (obj2 = obj.toString()) == null) ? null : am1.D2(obj2).toString()));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.omarea.krscript.model.ShellHandlerBase
    public final void onExit(Object obj) {
        ArrayList arrayList = this.b;
        if (!arrayList.isEmpty()) {
            Context context = this.f260a;
            String string = context.getString(R.string.kr_script_task_has_error);
            ge1 ge1Var = new ge1(context);
            StringBuilder sb = new StringBuilder();
            Iterator it = arrayList.iterator();
            int i = 0;
            while (it.hasNext()) {
                String str = (String) it.next();
                if (i > 0) {
                    sb.append("\n");
                }
                sb.append(ge1Var.a(str, false));
                i++;
            }
            String sb2 = sb.toString();
            xk1.z(sb2, "builder.toString()");
            Toast.makeText(context, string + "；" + sb2, 1).show();
        }
    }

    @Override // com.omarea.krscript.model.ShellHandlerBase
    public final void onProgress(int i, int i2) {
    }

    @Override // com.omarea.krscript.model.ShellHandlerBase
    public final void onReader(Object obj) {
    }

    @Override // com.omarea.krscript.model.ShellHandlerBase
    public final void onStart(Object obj) {
    }

    @Override // com.omarea.krscript.model.ShellHandlerBase
    public final void onStart(Runnable runnable) {
    }

    @Override // com.omarea.krscript.model.ShellHandlerBase
    public final void onWrite(Object obj) {
    }

    @Override // com.omarea.krscript.model.ShellHandlerBase
    public final void updateLog(SpannableString spannableString) {
    }
}
