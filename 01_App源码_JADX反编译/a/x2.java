package a;

import android.app.DownloadManager;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.widget.ProgressBar;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActionPageOnline;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes.dex */
public final class x2 extends TimerTask {
    public static final /* synthetic */ int k = 0;
    public final /* synthetic */ DownloadManager c;
    public final /* synthetic */ DownloadManager.Query d;
    public final /* synthetic */ ActionPageOnline e;
    public final /* synthetic */ Handler f;
    public final /* synthetic */ fb0 g;
    public final /* synthetic */ long h;
    public final /* synthetic */ String i;
    public final /* synthetic */ boolean j;

    public x2(DownloadManager downloadManager, DownloadManager.Query query, ActionPageOnline actionPageOnline, Handler handler, fb0 fb0Var, long j, String str, boolean z) {
        this.c = downloadManager;
        this.d = query;
        this.e = actionPageOnline;
        this.f = handler;
        this.g = fb0Var;
        this.h = j;
        this.i = str;
        this.j = z;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        Cursor query = this.c.query(this.d);
        ed1 ed1Var = new ed1();
        ed1Var.c = "";
        final ed1 ed1Var2 = new ed1();
        ed1Var2.c = "";
        if (query.moveToFirst()) {
            int i = (int) ((query.getLong(query.getColumnIndexOrThrow("bytes_so_far")) * 100) / query.getLong(query.getColumnIndexOrThrow("total_size")));
            int length = ((CharSequence) ed1Var.c).length();
            final ActionPageOnline actionPageOnline = this.e;
            if (length == 0) {
                try {
                    String string = query.getString(query.getColumnIndexOrThrow("local_uri"));
                    xk1.z(string, "cursor.getString(nameColumn)");
                    ed1Var.c = string;
                    String C = nv1.C(actionPageOnline, Uri.parse(string));
                    xk1.z(C, "FilePathResolver().getPa…ine, Uri.parse(fileName))");
                    ed1Var2.c = C;
                    if (C.length() != 0) {
                        ed1Var.c = ed1Var2.c;
                    }
                } catch (Exception unused) {
                }
            }
            ai1 ai1Var = new ai1(this.e, ed1Var, i, this.g, this.i, 1);
            Handler handler = this.f;
            handler.post(ai1Var);
            if (i >= 100) {
                this.g.b(this.h, (String) ed1Var2.c);
                final boolean z = this.j;
                handler.post(new Runnable() { // from class: a.w2
                    @Override // java.lang.Runnable
                    public final void run() {
                        ActionPageOnline actionPageOnline2 = ActionPageOnline.this;
                        xk1.A(actionPageOnline2, "this$0");
                        ed1 ed1Var3 = ed1Var2;
                        xk1.A(ed1Var3, "$absPath");
                        actionPageOnline2.setTitle(R.string.kr_download_completed);
                        ((ProgressBar) actionPageOnline2.f.a(ActionPageOnline.p[2])).setVisibility(8);
                        Timer timer = actionPageOnline2.o;
                        if (timer != null) {
                            timer.cancel();
                            actionPageOnline2.o = null;
                        }
                        Intent intent = new Intent();
                        intent.putExtra("absPath", (String) ed1Var3.c);
                        actionPageOnline2.setResult(0, intent);
                        if (z) {
                            actionPageOnline2.finish();
                        }
                    }
                });
            }
        }
    }
}
