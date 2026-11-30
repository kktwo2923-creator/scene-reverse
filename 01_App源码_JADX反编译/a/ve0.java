package a;

import android.widget.TextView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.sysmbol.PerfOptionsRender;

/* loaded from: classes.dex */
public final /* synthetic */ class ve0 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ TextView d;
    public final /* synthetic */ String e;

    public /* synthetic */ ve0(TextView textView, String str, int i) {
        this.c = i;
        this.d = textView;
        this.e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        TextView textView = this.d;
        String str = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(textView, "$this_appendText");
                xk1.A(str, "$text");
                textView.append(str);
                break;
            default:
                int i2 = PerfOptionsRender.d;
                xk1.A(str, "$nameList");
                textView.setText(str);
                break;
        }
    }
}
