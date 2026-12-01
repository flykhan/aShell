package in.sunilpaulmathew.ashell.dialogs;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.textview.MaterialTextView;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import in.sunilpaulmathew.ashell.R;
import in.sunilpaulmathew.ashell.adapters.FileInfoAdapter;
import in.sunilpaulmathew.ashell.serializables.FilesEntry;

/*
 * Created by sunilpaulmathew <sunil.kde@gmail.com> on June 24, 2026
 */
public class FileInfoDialog extends BottomSheetDialog {

    public FileInfoDialog(FilesEntry filesEntry, Context context) {
        super(context);

        View root = View.inflate(context, R.layout.layout_file_info, null);
        AppCompatImageView image = root.findViewById(R.id.image);
        MaterialTextView title = root.findViewById(R.id.title);
        RecyclerView recyclerView = root.findViewById(R.id.recycler_view);

        if (filesEntry.isDirectory()) {
            image.setImageResource(R.drawable.ic_folder);
        } else {
            if (filesEntry.getAppIcon() != null) {
                image.setImageDrawable(filesEntry.getAppIcon());
            } else {
                image.setImageResource(filesEntry.getIcon());
            }
        }

        title.setText(filesEntry.getName());

        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.setItemAnimator(null);
        recyclerView.setAdapter(new FileInfoAdapter(getData(filesEntry, context)));

        root.post(() -> {
            FrameLayout bottomSheet = findViewById(com.google.android.material.R.id.design_bottom_sheet);
            if (bottomSheet != null) {
                bottomSheet.getLayoutParams().height = ViewGroup.LayoutParams.WRAP_CONTENT;

                BottomSheetBehavior<FrameLayout> behavior = BottomSheetBehavior.from(bottomSheet);
                behavior.setState(BottomSheetBehavior.STATE_EXPANDED);
                behavior.setSkipCollapsed(true);
                behavior.setFitToContents(true);
            }
        });

        setOnDismissListener(DialogInterface::dismiss);
        setContentView(root);
        show();
    }

    private List<String> getData(FilesEntry filesEntry, Context context) {
        List<String> data = new CopyOnWriteArrayList<>();
        if (filesEntry.getAppName() != null) {
            data.add(context.getString(R.string.name_application, filesEntry.getAppName()));
        }
        if (filesEntry.getPackageName() != null) {
            data.add(context.getString(R.string.name_package, filesEntry.getPackageName()));
        }
        data.add(context.getString(R.string.file_type, filesEntry.isDirectory() ? context.getString(R.string.file_type_directory) : filesEntry.getExtension() == null ? context.getString(R.string.file_type_unknown) : getFileExtDescription(filesEntry.getExtension(), context)));
        data.add(context.getString(R.string.file_path, filesEntry.getAbsolutePath()));
        data.add(context.getString(R.string.file_modified, filesEntry.lastModified()));
        if (!filesEntry.isDirectory()) {
            data.add(context.getString(R.string.file_size, filesEntry.getSize()));
        }
        data.add(context.getString(R.string.file_permissions, filesEntry.getPermissions()));
        data.add(context.getString(R.string.file_owner, filesEntry.getOwner()));
        data.add(context.getString(R.string.file_group, filesEntry.getGroup()));
        return data;
    }

    private static String getFileExtDescription(String ext, Context context) {
        switch (ext) {
            case "apk":
                return context.getString(R.string.ft_apk, ext);
            case "abb":
                return context.getString(R.string.ft_abb, ext);
            case "xapk":
            case "apkm":
            case "apks":
                return context.getString(R.string.ft_xapk, ext);
            case "jpg":
            case "jpeg":
                return context.getString(R.string.ft_jpg, ext);
            case "png":
                return context.getString(R.string.ft_png, ext);
            case "gif":
                return context.getString(R.string.ft_gif, ext);
            case "bmp":
                return context.getString(R.string.ft_bmp, ext);
            case "webp":
                return context.getString(R.string.ft_webp, ext);
            case "svg":
                return context.getString(R.string.ft_svg, ext);
            case "heic":
            case "heif":
                return context.getString(R.string.ft_heic, ext);
            case "mp4":
                return context.getString(R.string.ft_mp4, ext);
            case "avi":
                return context.getString(R.string.ft_avi, ext);
            case "mov":
                return context.getString(R.string.ft_mov, ext);
            case "mp3":
                return context.getString(R.string.ft_mp3, ext);
            case "wav":
                return context.getString(R.string.ft_wav, ext);
            case "pdf":
                return context.getString(R.string.ft_pdf, ext);
            case "doc":
            case "docx":
                return context.getString(R.string.ft_doc, ext);
            case "jks":
                return context.getString(R.string.ft_jks, ext);
            case "P12":
                return context.getString(R.string.ft_p12, ext);
            case "txt":
                return context.getString(R.string.ft_txt, ext);
            case "log":
                return context.getString(R.string.ft_log, ext);
            case "conf":
            case "cfg":
                return context.getString(R.string.ft_conf, ext);
            case "ini":
                return context.getString(R.string.ft_ini, ext);
            case "prop":
                return context.getString(R.string.ft_prop, ext);
            case "csv":
                return context.getString(R.string.ft_csv, ext);
            case "json":
                return context.getString(R.string.ft_json, ext);
            case "xml":
                return context.getString(R.string.ft_xml, ext);
            case "sh":
                return context.getString(R.string.ft_sh, ext);
            case "bat":
                return context.getString(R.string.ft_bat, ext);
            case "md":
                return context.getString(R.string.ft_md, ext);
            default:
                return context.getString(R.string.file_type_unknown) + " (" + ext + ")";
        }
    }

}