package a;

import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.widget.Toast;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class gb0 extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public static gb0 f176a;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null || !"android.intent.action.DOWNLOAD_COMPLETE".equals(intent.getAction())) {
            return;
        }
        try {
            long longExtra = intent.getLongExtra("extra_download_id", -1L);
            DownloadManager downloadManager = (DownloadManager) context.getSystemService("download");
            TextUtils.isEmpty(downloadManager.getMimeTypeForDownloadedFile(longExtra));
            String C = nv1.C(context, downloadManager.getUriForDownloadedFile(longExtra));
            if (C == null || C.isEmpty()) {
                return;
            }
            new fb0(context).b(longExtra, C);
            try {
                int i = w80.f674a;
                nv1.G(context, context.getString(R.string.kr_download_completed), C, null);
            } catch (Exception unused) {
                Toast.makeText(context, context.getString(R.string.kr_download_completed) + "\n" + C, 1).show();
            }
        } catch (Exception unused2) {
        }
    }
}
