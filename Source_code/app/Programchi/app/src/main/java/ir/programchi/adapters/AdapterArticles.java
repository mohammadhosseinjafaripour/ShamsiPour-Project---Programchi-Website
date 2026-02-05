package ir.programchi.adapters;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.android.volley.toolbox.ImageLoader;
import com.makeramen.roundedimageview.RoundedImageView;
import com.marshalchen.ultimaterecyclerview.UltimateRecyclerviewViewHolder;
import com.marshalchen.ultimaterecyclerview.UltimateViewAdapter;
import com.marshalchen.ultimaterecyclerview.animators.internal.ViewHelper;
import ir.programchi.R;
import ir.programchi.libs.MySingleton;
import ir.programchi.utils.Utils;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Design and developed by pongodev.com
 *
 * AdapterArticles is created to article list item.
 * Created using UltimateViewAdapter.
 */
public class AdapterArticles extends UltimateViewAdapter<RecyclerView.ViewHolder> {

    // Create arraylist variable to store data
    private final ArrayList<HashMap<String,String>> DATA;
    // Create ImageLoader object
    private final ImageLoader IMAGE_LOADER;
    // Create variable to store category id
    private String mCategoryId, mKeyword;
    // Create context object
    private Context mContext;

    public AdapterArticles(String categoryId, String keyword, Context context, ArrayList<HashMap<String, String>> list){
        IMAGE_LOADER = MySingleton.getInstance(context).getImageLoader();
        DATA = list;
        mCategoryId = categoryId;
        mKeyword = keyword;
        mContext = context;
    }

    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent) {
        // Connect with adapter layout
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.adapter_articles, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {

        if (position < getItemCount() && (customHeaderView != null ?
                position <= DATA.size() : position < DATA.size()) &&
                (customHeaderView == null || position > 0)) {
            HashMap<String, String> item;
            item = DATA.get(customHeaderView != null ? position - 1 : position);
            // Format string first
            String authorAndDate = mContext.getString(R.string.by)+" "+ item.get(Utils.KEY_AUTHOR) +
                    " " + mContext.getString(R.string.published_at)+
                    "  " + item.get(Utils.KEY_DATE);
            String categoryName = item.get(Utils.KEY_CATEGORY).toUpperCase();

            // Set data to the view
            ((ViewHolder) holder).txtTitle.setText(item.get(Utils.KEY_TITLE));
            ((ViewHolder) holder).txtAuthorAndDate.setText(authorAndDate);
            // Check sCategoryId value
            if((mCategoryId != null) && (mKeyword == null)) {
                // If sCategoryId is not empty then hide category view as we do not need it
                ((ViewHolder) holder).txtCategoryName.setVisibility(View.GONE);
            }else{
                // If sCategoryId is empty then show category view
                ((ViewHolder) holder).txtCategoryName.setVisibility(View.VISIBLE);
                ((ViewHolder) holder).txtCategoryName.setText(categoryName);
            }

            // check whether image is default value
            if(!item.get(Utils.KEY_IMAGE_THUMBNAIL_URL).equals(Utils.VALUE_IMAGE_DEFAULT)){
                // If image is not default value display image
                // with ImageLoader object
                IMAGE_LOADER.get(item.get(Utils.KEY_IMAGE_THUMBNAIL_URL),
                        ImageLoader.getImageListener(((ViewHolder) holder).imgThumbnail,
                                R.mipmap.empty_photo, R.mipmap.empty_photo));
            } else {
                // If image is default value set image
                // background color with empty_photo.png
                ((ViewHolder) holder).imgThumbnail.setImageResource(R.mipmap.empty_photo);
            }

        }

        ViewHelper.clear(holder.itemView);
    }

    @Override
    public int getAdapterItemCount() {
        return DATA.size();
    }

    @Override
    public RecyclerView.ViewHolder getViewHolder(View view) {
        return new UltimateRecyclerviewViewHolder(view);
    }

    @Override
    public long generateHeaderId(int i) {
        return 0;
    }

    @Override
    public RecyclerView.ViewHolder onCreateHeaderViewHolder(ViewGroup viewGroup) {
        return null;
    }

    @Override
    public void onBindHeaderViewHolder(RecyclerView.ViewHolder viewHolder, int i) {

    }

    public static class ViewHolder extends UltimateRecyclerviewViewHolder {
        // Create view objects
        final TextView txtTitle, txtCategoryName, txtAuthorAndDate;
        final RoundedImageView imgThumbnail;

        public ViewHolder(View v) {
            super(v);
            // Connect view objects with view ids in xml
            txtTitle        = (TextView) v.findViewById(R.id.txtTitle);
            txtAuthorAndDate   = (TextView) v.findViewById(R.id.txtAuthorAndDate);
            txtCategoryName = (TextView) v.findViewById(R.id.txtCategoryName);
            imgThumbnail    = (RoundedImageView) v.findViewById(R.id.imgThumbnail);
        }
    }

}
