package ir.programchi.utils;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;

import com.github.mrengineer13.snackbar.SnackBar;
import com.google.android.gms.ads.AdView;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Design and developed by progracmhi.ir
 *
 * Utils is created to set application configuration, API url, ad visibility, etc. xD
 */
public class Utils {

    // Key for value that passed between activities / fragments
    public static final String EXTRA_ACTIVITY                       = "activity";
    public static final String EXTRA_ARTICLE_ID                     = "articleId";
    public static final String EXTRA_SOCIAL_URL                     = "socialUrl";
    public static final String EXTRA_TITLE                          = "title";
    public static final String EXTRA_KEYWORD                        = "keyword";
    public static final String EXTRA_CATEGORY_NAME                  = "categoryName";
    public static final String EXTRA_CATEGORY_ID   	                = "category_id";

    // Tag for Activity file name, use for parent activity handling
    public static final String TAG_ACTIVITY_HOME                    = "activities.ActivityHome";
    public static final String TAG_ACTIVITY_SEARCH                  = "activities.ActivitySearch";
    public static final String TAG_ACTIVITY_ARTICLES_BY_CATEGORY    = "activities.ActivityArticlesByCategory";
    public static final String TAG_ACTIVITY_COMMENTS                = "activities.ActivityComments";

    public static final String WORDPRESS_URL                        = "http://programchi.ir/";
    public static final String API_BASE                             = "api/";

    // JSON API plugin url parameters
    public static final String PARAM_COUNT                          = "count=";
    public static final String PARAM_SEARCH                         = "search=";
    public static final String PARAM_STATUS                         = "status=published";
    public static final String PARAM_OFFSET                         = "offset=";
    public static final String PARAM_POST_TYPE                      = "post_type=";
    public static final String PARAM_CATEGORIES                     = "cat=";
    public static final String PARAM_POST_ID	                     = "post_id=";
    public static final String PARAM_PAGE                           = "page=";
    public static final String PARAM_NAME                           = "name=";
    public static final String PARAM_EMAIL                          = "email=";
    public static final String PARAM_CONTENT                        = "content=";

    // Key objects of JSON API plugin
    public static final String KEY_ID                               = "id";
    public static final String KEY_TITLE                            = "title";
    public static final String KEY_DATE                             = "date";
    public static final String KEY_URL                              = "url";
    public static final String KEY_IMAGE_FULL_URL                   = "urlFull";
    public static final String KEY_IMAGE_THUMBNAIL_URL              = "urlThumb";
    public static final String KEY_PAGES                            = "pages";
    public static final String KEY_STATUS                           = "status";
    public static final String KEY_AUTHOR		                     = "author";
    public static final String KEY_NAME	                            = "name";
    public static final String KEY_NEWS_IMAGE		                = "images";
    public static final String KEY_NEWS_FULL_THUMB	                = "full";
    public static final String KEY_NEWS_URL		                    = "url";
    public static final String KEY_CONTENT		                    = "content";
    public static final String KEY_CATEGORY		                    = "category";

    // JSON API plugin value parameters
    public static final int VALUE_PER_PAGE   	                    = 6;
    public static final int VALUE_SLIDESHOW                         = 3;
    public static final int VALUE_NUMBER_OF_COMMENT                 = 5;
    public static final String VALUE_IMAGE_DEFAULT                  = "blank";
    public static final String VALUE_POST   	                    = "post";
    public static final String VALUE_GET_POSTS   	                = "get_posts/?";
    public static final String VALUE_GET_RECENT_POSTS   	        = "get_recent_posts/?";
    public static final String VALUE_GET_SEARCH_RESULTS             = "get_search_results?";
    public static final String VALUE_GET_POST                       = "get_post/";
    public static final String VALUE_JSON_CATEGORY                  = "get_category_index/";
    public static final String VALUE_RESPOND                        = "respond/";
    public static final String VALUE_SUBMIT_COMMENT                 = "submit_comment/";

    // Array objects of JSON API plugin
    public static final String ARRAY_POSTS                          = "posts";
    public static final String ARRAY_ATTACHMENTS                    = "attachments";
    public static final String ARRAY_CATEGORIES                     = "categories";
    public static final String ARRAY_COMMENTS                       = "comments";

    // Objects of JSON API plugin
    public static final String OBJECT_IMAGES                        = "images";
    public static final String OBJECT_IMAGES_FULL                   = "full";
    public static final String OBJECT_IMAGES_THUMBNAIL              = "thumbnail";
    public static final String OBJECT_NEWS_POST		                = "post";
    
    
    public static final Integer ARG_TIMEOUT_MS                      = 4000;

    // Debugging tag for the application
    public static final String TAG_PONGODEV                         = "Pongodev:";

    // Preference keys
    public static final String ARG_DRAWER_PREFERENCE  = "drawerPreference";
    public static final String ARG_ADMOB_PREFERENCE   = "admobPreference";
    public static final String ARG_PREFERENCES_DRAWER = "viewDrawerPreference";

    public static final String ARG_TRIGGER = "trigger";
    public static final int ARG_TRIGGER_VALUE = 3;
    public static final boolean IS_ADMOB_VISIBLE = true;
    public static final boolean IS_ADMOB_IN_DEBUG = false;

    public static boolean admobVisibility(AdView ad, boolean isInDebugMode){
        if(isInDebugMode) {
            ad.setVisibility(View.VISIBLE);
            return true;
        }else {
            ad.setVisibility(View.GONE);
            return false;
        }
    }
    public static void saveIntPreferences(Context ctx, String key, String param, int value){
        SharedPreferences sharedPreferences = ctx.getSharedPreferences(key, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putInt(param, value);
        editor.apply();
    }

    public static int loadIntPreferences(Context ctx, String key, String param){
        SharedPreferences sharedPreferences = ctx.getSharedPreferences(key, Context.MODE_PRIVATE);
        if(key.equals(ARG_ADMOB_PREFERENCE)){
            return sharedPreferences.getInt(param, 1);
        }else {
            return sharedPreferences.getInt(param, 1000);
        }
    }

    public static String formattedDate(String date){
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date newDate = null;
        try {
            newDate = format.parse(date);
        } catch (ParseException e) {
            e.printStackTrace();
        }

        format = new SimpleDateFormat("MMM dd, yyyy hh:mm a");
        return format.format(newDate);
    }

    public static void showSnackBar(Activity activity, String message){
        new SnackBar.Builder(activity)
                .withMessage(message)
                .show();
    }


}
