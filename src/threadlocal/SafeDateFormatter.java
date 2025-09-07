package threadlocal;

import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;

class SafeDateFormatter {
    private static final WeakReference<ThreadLocal<SimpleDateFormat>> sdf =
            new WeakReference<>(ThreadLocal.withInitial(() -> new SimpleDateFormat("yyyy-MM-dd")));

    public static String format(Date date) {
        return sdf.get().get().format(date);
    }
}

