package top.zimang.testglide.adapter;

import static android.view.View.GONE;
import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.Target;

import java.util.List;

import top.zimang.testglide.R;
import top.zimang.testglide.bean.Fairy;
import top.zimang.testglide.constants.Constants;
import top.zimang.testglide.utils.PathUtils;

public class FairyPicAdapter extends RecyclerView.Adapter<FairyPicAdapter.FairyPicViewHolder> {
    private static final String TAG = "FairyPicAdapter";
    private Context mContext;
//    private FairyPicViewHolder mHolder;

    private List<Fairy> fairies;
    private Fairy lastFairy;


    public FairyPicAdapter(Context context) {
        mContext = context;
    }

    public void updateFairyList(List<Fairy> fairyList){
        fairies=fairyList;
        notifyDataSetChanged();
    }


    @NonNull
    @Override
    public FairyPicViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View mView = LayoutInflater.from(mContext).inflate(R.layout.fairy_pic_item_layout, parent, false);
        final FairyPicViewHolder viewHolder = new FairyPicViewHolder(mView);
//        mHolder = viewHolder;
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull FairyPicViewHolder holder, int position) {
        Fairy fairy=fairies.get(position);
        Glide.with(holder.imageView).clear(holder.imageView);
        Log.d(TAG, "onBindViewHolder: fairy = " + fairy);
        RequestOptions option = RequestOptions
                .bitmapTransform(new RoundedCorners(24))
                .placeholder(holder.imageView.getDrawable())
                .diskCacheStrategy(DiskCacheStrategy.AUTOMATIC)
                .error(R.mipmap.icon_logo);
        String path=fairy.getFairyId()==Constants.TARGET1 ? PathUtils.getPath(Constants.STRING_TARGET1): PathUtils.getPath(fairy.getFairyId());
        Glide.with(holder.imageView).load(path)
                .override(Target.SIZE_ORIGINAL, Target.SIZE_ORIGINAL)
                .dontAnimate()
                .apply(option)
                .into(holder.imageView);
        if (fairy.getFairyId()== Constants.TARGET){
            holder.pointer.setVisibility(VISIBLE);
        }else {
            holder.pointer.setVisibility(INVISIBLE);
        }
    }

    @Override
    public int getItemCount() {
        return fairies == null ? 0 : fairies.size();
    }

    static class FairyPicViewHolder extends RecyclerView.ViewHolder {
        View view;
        TextView fairyId;
        ImageView imageView;
        ImageView pointer;
        public FairyPicViewHolder(@NonNull View itemView) {
            super(itemView);
            view=itemView;
            imageView=itemView.findViewById(R.id.ivItemIcon);
            fairyId=itemView.findViewById(R.id.title);
            pointer=itemView.findViewById(R.id.pointer);
        }
    }
}
