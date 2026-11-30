package a;

import android.webkit.WebView;
import com.omarea.krscript.model.ShellHandlerBase;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

/* loaded from: classes.dex */
public final class bw1 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ InputStream d;
    public final /* synthetic */ String e;
    public final /* synthetic */ dw1 f;

    public /* synthetic */ bw1(dw1 dw1Var, InputStream inputStream, String str, int i) {
        this.c = i;
        this.f = dw1Var;
        this.d = inputStream;
        this.e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        dw1 dw1Var = this.f;
        InputStream inputStream = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                    while (true) {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        } else {
                            try {
                                jw0 jw0Var = new jw0();
                                jw0Var.p("type", 2);
                                jw0Var.o(readLine + "\n", "message");
                                ((WebView) dw1Var.c.d).post(new i2(this, 8, jw0Var));
                            } catch (Exception unused) {
                            }
                        }
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            default:
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                    while (true) {
                        String readLine2 = bufferedReader2.readLine();
                        if (readLine2 == null) {
                            break;
                        } else {
                            try {
                                jw0 jw0Var2 = new jw0();
                                jw0Var2.p("type", 4);
                                jw0Var2.o(readLine2 + "\n", "message");
                                ((WebView) dw1Var.c.d).post(new i2(this, 9, jw0Var2));
                            } catch (Exception unused2) {
                            }
                        }
                    }
                } catch (IOException e2) {
                    e2.printStackTrace();
                    return;
                }
        }
    }
}
