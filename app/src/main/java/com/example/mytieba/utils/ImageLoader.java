package com.example.mytieba.utils;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.widget.ImageView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.signature.ObjectKey;

import java.io.File;

public class ImageLoader {
    private ImageLoader() {}

    public static void load(Object model, ImageView view) {
        if (model == null || view == null) return;
        Context ctx = view.getContext();
        Glide.with(ctx).clear(view);
        if (model instanceof Integer) {
            Glide.with(ctx)
                    .load((Integer) model)
                    .into(view);
            return;
        }
        if (model instanceof File) {
            File f = (File) model;
            Key sig = new ObjectKey(f.lastModified());
            Glide.with(ctx)
                    .load(f)
                    .signature(sig)
                    .diskCacheStrategy(DiskCacheStrategy.AUTOMATIC)
                    .into(view);
            return;
        }
        if (model instanceof Uri) {
            Uri uri = (Uri) model;
            Key sig = new ObjectKey(queryLastModified(ctx, uri));
            Glide.with(ctx)
                    .load(uri)
                    .signature(sig)
                    .diskCacheStrategy(DiskCacheStrategy.AUTOMATIC)
                    .into(view);
            return;
        }
        if (model instanceof String) {
            String path = (String) model;
            File f = new File(path);
            if (f.exists()) {
                Key sig = new ObjectKey(f.lastModified());
                Glide.with(ctx)
                        .load(f)
                        .signature(sig)
                        .diskCacheStrategy(DiskCacheStrategy.AUTOMATIC)
                        .into(view);
            } else {
                Glide.with(ctx)
                        .load(path)
                        .diskCacheStrategy(DiskCacheStrategy.AUTOMATIC)
                        .into(view);
            }
            return;
        }
        Glide.with(ctx)
                .load(model)
                .diskCacheStrategy(DiskCacheStrategy.AUTOMATIC)
                .into(view);
    }

    private static long queryLastModified(Context ctx, Uri uri) {
        try {
            ContentResolver cr = ctx.getContentResolver();
            String[] proj = { MediaStore.MediaColumns.DATE_MODIFIED, MediaStore.MediaColumns.DATE_ADDED };
            try (Cursor c = cr.query(uri, proj, null, null, null)) {
                if (c != null && c.moveToFirst()) {
                    int idxMod = c.getColumnIndex(MediaStore.MediaColumns.DATE_MODIFIED);
                    int idxAdd = c.getColumnIndex(MediaStore.MediaColumns.DATE_ADDED);
                    long mod = idxMod >= 0 ? c.getLong(idxMod) : 0L;
                    long add = idxAdd >= 0 ? c.getLong(idxAdd) : 0L;
                    return mod > 0 ? mod : add;
                }
            }
        } catch (Throwable ignore) {}
        return 0L;
    }
}