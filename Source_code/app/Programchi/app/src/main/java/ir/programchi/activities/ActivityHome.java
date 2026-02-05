package ir.programchi.activities;

import android.app.SearchManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.SearchView;
import android.support.v7.widget.Toolbar;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;

import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.google_material_typeface_library.GoogleMaterial;
import com.mikepenz.iconics.IconicsDrawable;
import com.mikepenz.materialdrawer.Drawer;
import com.mikepenz.materialdrawer.DrawerBuilder;
import com.mikepenz.materialdrawer.model.DividerDrawerItem;
import com.mikepenz.materialdrawer.model.PrimaryDrawerItem;
import com.mikepenz.materialdrawer.model.interfaces.IDrawerItem;
import ir.programchi.R;
import ir.programchi.fragments.FragmentArticles;
import ir.programchi.fragments.FragmentCategories;
import ir.programchi.utils.Utils;
import uk.co.chrisjenx.calligraphy.CalligraphyContextWrapper;

/**
 * Design and developed by pongodev.com
 *
 * ActivityHome is created to display main functions of this app with drawer menu.
 * Created using AppCompatActivity.
 */
public class ActivityHome extends AppCompatActivity {

    // Create tag for log
    private static final String TAG = ActivityHome.class.getSimpleName();

    // Create view objects
    private Toolbar mToolbar;
    private Fragment mFragment;
    private Drawer mDrawer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Connect view objects and view ids from xml
        mToolbar            = (Toolbar) findViewById(R.id.toolbar);

        // Set Toolbar title with "Recent News"
        mToolbar.setTitle(getString(R.string.recent_news));

        // Set toolbar as actionbar
        setSupportActionBar(mToolbar);

        // Create drawer
        mDrawer = new DrawerBuilder(this)
                .withRootView(R.id.drawer_container)
                .withToolbar(mToolbar)
                .withActionBarDrawerToggleAnimated(true)
                // Add menu items to the drawer
                .addDrawerItems(
                        new PrimaryDrawerItem()
                                .withName(getString(R.string.recent_news))
                                .withIcon(GoogleMaterial.Icon.gmd_assignment)
                                .withIdentifier(1)
                                .withSelectable(false),
                        new PrimaryDrawerItem()
                                .withName(getString(R.string.categories))
                                .withIcon(GoogleMaterial.Icon.gmd_list)
                                .withIdentifier(2)
                                .withSelectable(false),
                        new DividerDrawerItem(),
                        new PrimaryDrawerItem()
                                .withName(getString(R.string.about))
                                .withIcon(GoogleMaterial.Icon.gmd_info)
                                .withIdentifier(5)
                                .withSelectable(false)
                )
                .withOnDrawerItemClickListener(new Drawer.OnDrawerItemClickListener() {
                    @Override
                    public boolean onItemClick(View view, int position, IDrawerItem drawerItem) {
                        // Check if the drawerItem is set.
                        // There are different reasons for the drawerItem to be null
                        // --> click on the header
                        // --> click on the footer
                        // Those items don't contain a drawerItem
                        if (drawerItem != null) {
                            // Utils.PARAM_PREFERENCES_DRAWER) != drawerItem.getIdentifier()
                            // it means menu can't click again when in there
                            if (drawerItem.getIdentifier() == 1 &&
                                    Utils.loadIntPreferences(getApplicationContext(),
                                            Utils.ARG_DRAWER_PREFERENCE,
                                            Utils.ARG_PREFERENCES_DRAWER) != drawerItem.getIdentifier()) {

                                // Set toolbar title and selected drawer item
                                setToolbarAndSelectedDrawerItem(getString(R.string.recent_news), 1);

                                Bundle bundle = new Bundle();
                                bundle.putString(Utils.EXTRA_ACTIVITY, Utils.TAG_ACTIVITY_HOME);

                                // Create FragmentArticles object
                                mFragment = new FragmentArticles();
                                mFragment.setArguments(bundle);

                                // Replace fragment in fragment_container with FragmentArticles
                                getSupportFragmentManager().beginTransaction()
                                        .replace(R.id.fragment_container, mFragment)
                                        .commit();

                            } else if (drawerItem.getIdentifier() == 2 &&
                                    Utils.loadIntPreferences(getApplicationContext(),
                                            Utils.ARG_DRAWER_PREFERENCE,
                                            Utils.ARG_PREFERENCES_DRAWER) !=
                                            drawerItem.getIdentifier()) {

                                // Set toolbar title and selected drawer item
                                setToolbarAndSelectedDrawerItem(getString(R.string.categories), 2);

                                // Create FragmentCategories object
                                mFragment = new FragmentCategories();

                                // Replace fragment in fragment_container with FragmentCategories
                                getSupportFragmentManager().beginTransaction()
                                        .replace(R.id.fragment_container, mFragment)
                                        .addToBackStack(null)
                                        .commit();

                            } else if (drawerItem.getIdentifier() == 3 &&
                                    Utils.loadIntPreferences(getApplicationContext(),
                                            Utils.ARG_DRAWER_PREFERENCE,
                                            Utils.ARG_PREFERENCES_DRAWER) !=
                                            drawerItem.getIdentifier()) {

                                // Open ActivityBrowser to display Facebook page
                                Intent settingsIntent = new Intent(getApplicationContext(),
                                        ActivityBrowser.class);
                                settingsIntent.putExtra(Utils.EXTRA_SOCIAL_URL,
                                        getString(R.string.url_facebook));
                                settingsIntent.putExtra(Utils.EXTRA_TITLE,
                                        getString(R.string.facebook));
                                startActivity(settingsIntent);
                                overridePendingTransition(R.anim.open_next, R.anim.close_main);

                            } else if (drawerItem.getIdentifier() == 4 &&
                                    Utils.loadIntPreferences(getApplicationContext(),
                                            Utils.ARG_DRAWER_PREFERENCE,
                                            Utils.ARG_PREFERENCES_DRAWER) !=
                                            drawerItem.getIdentifier()) {

                                // Open ActivityBrowser to display Twitter page
                                Intent settingsIntent = new Intent(getApplicationContext(),
                                        ActivityBrowser.class);
                                settingsIntent.putExtra(Utils.EXTRA_SOCIAL_URL,
                                        getString(R.string.url_twitter));
                                settingsIntent.putExtra(Utils.EXTRA_TITLE,
                                        getString(R.string.twitter));
                                startActivity(settingsIntent);
                                overridePendingTransition(R.anim.open_next, R.anim.close_main);
                            } else if (drawerItem.getIdentifier() == 5 &&
                                    Utils.loadIntPreferences(getApplicationContext(),
                                            Utils.ARG_DRAWER_PREFERENCE,
                                            Utils.ARG_PREFERENCES_DRAWER) !=
                                            drawerItem.getIdentifier()) {

                                // Open ActivityAbout.java to display About page
                                Intent aboutIntent = new Intent(getApplicationContext(),
                                        About.class);
                                startActivity(aboutIntent);
                                overridePendingTransition(R.anim.open_next, R.anim.close_main);
                            }
                        }

                        return false;
                    }
                })
                .withSavedInstance(savedInstanceState)
                .withShowDrawerOnFirstLaunch(true)
                .build();

        // Display FragmentArticles by default
        Bundle bundle = new Bundle();
        bundle.putString(Utils.EXTRA_ACTIVITY, Utils.TAG_ACTIVITY_HOME);
        mFragment = new FragmentArticles();
        mFragment.setArguments(bundle);
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, mFragment)
                .commit();


        getSupportFragmentManager().addOnBackStackChangedListener(new FragmentManager.OnBackStackChangedListener() {

            @Override
            public void onBackStackChanged() {
                Fragment f = getSupportFragmentManager().findFragmentById(R.id.fragment_container);
                if (f != null) {
                    updateTitleAndDrawer(f);
                }

            }
        });

        // Only set the active selection or active profile if we do not recreate the activity
        if (savedInstanceState == null) {
            // Set the selection to the item with the identifier 10
            mDrawer.setSelection(1, false);
        }
    }

    // Method to set toolbar title and active drawer item base on selected drawer item
    private void setToolbarAndSelectedDrawerItem(String title, int selectedDrawerItem){
        mToolbar.setTitle(title);
        mDrawer.setSelection(selectedDrawerItem, false);
    }

    // Method to update toolbar title
    private void updateTitleAndDrawer (Fragment mFragment){
        String fragClassName = mFragment.getClass().getName();

        if (fragClassName.equals(FragmentArticles.class.getName())){
            setToolbarAndSelectedDrawerItem(getString(R.string.recent_news), 1);
        } else if (fragClassName.equals(FragmentCategories.class.getName())){
            setToolbarAndSelectedDrawerItem(getString(R.string.categories), 2);
        } else {
            Log.d(Utils.TAG_PONGODEV+TAG, "Fragment not available");
        }

    }

    @Override
    public void onBackPressed() {
        // Handle the back press :D close the drawer first and if the drawer is
        // closed close the activity
        if (mDrawer != null && mDrawer.isDrawerOpen()) {
            mDrawer.closeDrawer();
        } else {
            super.onBackPressed();
        }
    }


    @Override
    protected void onSaveInstanceState(Bundle outState) {
        // Add the values which need to be saved from the drawer to the bundle
        outState = mDrawer.saveInstanceState(outState);
        super.onSaveInstanceState(outState);
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_activity_home, menu);

        // Get the SearchView and set the searchable configuration.
        SearchManager searchManager = (SearchManager) getSystemService(Context.SEARCH_SERVICE);
        SearchView searchView = (SearchView) menu.findItem(R.id.menuSearch).setIcon(
                new IconicsDrawable(getApplicationContext())
                        .icon(GoogleMaterial.Icon.gmd_search)
                        .color(Color.WHITE)
                        .actionBar()
        ).getActionView();
        // Assumes current activity is the searchable activity.
        searchView.setSearchableInfo(searchManager.getSearchableInfo(getComponentName()));
        // Do not iconify the widget; expand it by default.
        searchView.setIconifiedByDefault(false);

        return super.onCreateOptionsMenu(menu);
    }
    protected void attachBaseContext(Context newBase)
    {
        super.attachBaseContext(CalligraphyContextWrapper.wrap(newBase));
    }

}
