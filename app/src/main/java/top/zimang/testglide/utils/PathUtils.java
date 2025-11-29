package top.zimang.testglide.utils;

import android.util.Log;

import top.zimang.testglide.constants.Constants;

public class PathUtils {
    public static final String TAG = "PathUtils";

    public static String getPath(int id) {
        Log.d(TAG, "getPath: id " + id);
        StringBuilder sb = new StringBuilder();
        sb.append(Constants.RESOURCE_PREFIX)
                .append(Constants.DEFAULT_DIR)
                .append(id)
                .append(Constants.RESOURCE_SUFFIX);
        Log.d(TAG, "getPath: path " + sb);
        return sb.toString();
    }
    public static String getPath(String id) {
        Log.d(TAG, "getPath: id " + id);
        StringBuilder sb = new StringBuilder();
        sb.append(Constants.RESOURCE_PREFIX)
                .append(Constants.DEFAULT_DIR)
                .append(id)
                .append(Constants.RESOURCE_SUFFIX);
        Log.d(TAG, "getPath: path " + sb);
        return sb.toString();
    }
}
